const logExceptions = false
const dev = true
const doTempTests = false // dev must be true

function exceptionHandler() {
    console.log("Enabling exception handler")
    Process.setExceptionHandler(function (e) {
        console.log("=== CRASH DETECTED ===");

        console.log("Type:", e.type);
        console.log("Address:", e.address);

        if (e.context) {
            let pc = Process.findModuleByAddress(e.context.pc)
            let lr = Process.findModuleByAddress(e.context.lr)
            let sp = Process.findModuleByAddress(e.context.sp)
            console.log("PC:", e.context.pc, pc?.name ?? "null");
            console.log("LR:", e.context.lr, lr?.name ?? "null");
            console.log("SP:", e.context.sp, sp?.name ?? "null");

            console.log("\nBacktrace:");
            console.log(
                Thread.backtrace(e.context, Backtracer.ACCURATE)
                    .map(DebugSymbol.fromAddress)
                    .join("\n")
            );
        }

        return false; // allow crash after logging
    });
    console.log("Done")
}

const module = Process.getModuleByName("libg.so");
const base = module.base;
Memory.protect(base, module.size, "rwx");
console.log("libg loaded at:", base)

const strCtor = new NativeFunction(base.add(0xA130F8), "pointer", ["pointer", "pointer"]); // Done

const Armceptor = {
    nop: function(addr) {
        Memory.patchCode(addr, Process.pageSize, function(code) {
            var writer = new Arm64Writer(code, { pc: addr });
            writer.putNop();
            writer.flush();
        });
    },
    ret: function(addr) {
        Memory.patchCode(addr, Process.pageSize, function(code) {
            var writer = new Arm64Writer(code, { pc: addr });
            writer.putRet();
            writer.flush();
        });
    },
    jumpOffset: function(addr, target) {
        Memory.patchCode(addr, Process.pageSize, function(code) {
            var writer = new Arm64Writer(code, { pc: addr });
            writer.putBImm(target);
            writer.flush();
        });
    },
    jumpout: function(addr, target) {
        Memory.patchCode(addr, Process.pageSize, function(code) {
            var writer = new Arm64Writer(code, { pc: addr });
            writer.putBranchAddress(target);
            writer.flush();
        });
    },
};

function killArxan() {
    console.log("Killing Arxan")

    Interceptor.replace(Module.findExportByName('libc.so', 'openat'), new NativeCallback(function(dirfd, pathname) {
        return -1;
    }, 'int', ['int', 'pointer']));
    console.log("Killed openat")

	Armceptor.jumpout(base.add(0x5A5080), base.add(0x5A5EE8));
    Armceptor.jumpout(base.add(0x9805CC), base.add(0x98153C)); // LoginMessage::encode
    console.log("Cleaned jumps")
	
    Memory.protect(base.add(0x34A828), 4, 'rwx');
	base.add(0x34A828).writeByteArray([0x08, 0x00, 0x80, 0xD2]); // MOV X8, #0
	Memory.protect(base.add(0x34A830), 4, 'rwx');
	base.add(0x34A830).writeByteArray([0x08, 0x00, 0x80, 0xD2]);
    console.log("Removed crash jumps")

	Armceptor.ret(base.add(0x438A1C)); // 70% OG 0x8760EC
	Armceptor.ret(base.add(0x95594C)); // 90% sure
	Armceptor.ret(base.add(0x686F9C)); // Same deal as #1 og 0x831108
	Armceptor.ret(base.add(0x341D98)); // 60% og 0x71DE00
	Armceptor.ret(base.add(0x9AA32C)); // 80%
    console.log("Ret anticheat calls")

    Armceptor.ret(base.add(0x2A6738)); // AntiCheat::guard_callback
    console.log("Killed AntiCheat")

    console.log("Killed Arxan successfully")
}

function setupHost(ip, port) {
    ip = ip || "127.0.0.1"
    port = port || "3074"
    Interceptor.attach(base.add(0x920CF4), {
        onEnter(args) {
            strCtor(args[1], Memory.allocUtf8String(ip));
			strCtor(args[2], Memory.allocUtf8String(port));
            console.log(`Redirected host to ${ip}:${port}`)
        }
    })
}

function killCrypto() {
    console.log("Killing crypto")

    // Messaging::decryptData
    Interceptor.replace(base.add(0x34342C), new NativeCallback(function (a1, a2, a3, a4) {
        return 1
    }, 'int64', ['int64', 'int64', 'int', 'pointer']));

    Interceptor.attach(base.add(0x3E9D84), { // Messaging::sendPepperAuthentication
        onEnter(args) {
            console.log("PepperState is", args[0].add(16).readU32())
            this.messaging = args[0];
            args[0].add(16).writeU32(5);
            args[1] = args[2];
        },
        onLeave() {
            this.messaging.add(16).writeU32(5);
        }
    });

    // Messaging::encryptAndWrite
    Memory.protect(base.add(0x6976A0), 4, 'rwx');
    base.add(0x6976A0).writeByteArray([0x80, 0xEE, 0x84, 0xD2]) // MOV X0, #0x2774

    Interceptor.attach(base.add(0x7FC368), { //Application::getDeviceVerificationResult
        onLeave: function (retval) {
            Memory.writeU32(retval, 1);
        }
    });

    Interceptor.replace(base.add(0x601A44), new NativeCallback(function () { // PepperCrypto::box_open
            return 0
        }, "int", ["pointer", "int", "pointer", "int", "pointer", "pointer"])
    );

    console.log("Done")
}

function tempTests() {
    console.log("Loading temp tests")

    const abortPtr = Module.findExportByName(null, "abort");

    Interceptor.attach(abortPtr, {
        onEnter(args) {
            const bt = Thread.backtrace(this.context, Backtracer.ACCURATE)
                .map(DebugSymbol.fromAddress)
                .join("\n");

            console.log("=== abort() called ===\n" + bt);
        }
    });



    //forwardTrace(0xA771E8, false)
    let logging = false
    Interceptor.attach(base.add(0x99BAD8), {
        onEnter() {
            logging = true
        },
        onLeave() {
            logging = false
            console.log("99BAD8 done")
        }
    })
    Interceptor.attach(base.add(0x47FB94), {
        onEnter() {
            logging = true
        },
        onLeave() {
            logging = false
            console.log("47FB94 done")
        }
    })

    //forwardTrace(0x8E7768, true)

    const hooks = [
        [0x41EE04,   "JSON reflectObject",                   1,    null],
        [0x992CDC,   "JSON reflectOptionalObject",           1,    null],
        [0x8001AC,   "JSON reflectExitObject",               null, null],
        [0xA7AF54,   "JSON reflectInt",                      2,    3],
        [0xA06470,   "JSON reflectBool",                     2,    3],
        [0x71AA10,   "JSON reflectLong",                     2,    3],
        [0x57D684,   "JSON reflectLogicLong",                null, null],
        [0x4529C8,   "JSON reflectFloat",                    2,    3],
        [0x7A67D4,   "JSON reflectString",                   2,    3],
        [0x51E30C,   "JSON reflectStringPtr",                2,    null],
        [0x8DF6CC,   "JSON reflectCompressedString",         2,    null],
        [0x4F0E8C,   "JSON reflectJSONPtr",                  2,    null],
        [0x5A89DC,   "JSON reflectRandom",                   2,    null],
        [0x5D0E74,   "JSON reflectIntArray",                 2,    null],
        [0x3A78BC,   "JSON reflectLongArray",                2,    null],
        [0x813E7C,   "JSON reflectSimpleByteArray",          2,    null],
        [0x7C64D8,   "JSON reflectSimpleIntArray",           2,    null],
        [0x7F4274,   "JSON reflectSimpleLongArray",          2,    null],
        [0x8E7768,   "JSON reflectReflectablePointerBase",   2,    3],
        [0x5FB834,   "JSON reflectArray",                    2,    null],
        [0x685958,   "JSON reflectExitArray",                null, null],
        [0x87F0F4,   "JSON reflectNextObject",               null, null],
        [0xA1ED7C,   "JSON reflectNextOptionalObject",       null, null],
        [0x699348,   "JSON reflectNextInt",                  null, null],
        [0x9099C4,   "JSON reflectNextBool",                 null, null],
        [0x5FC504,   "JSON reflectNextLong",                 null, null],
        [0xA81C90,   "JSON reflectNextFloat",                null, null],
        [0x9943BC,   "JSON reflectNextString",               null, null],
        [0x7B85A0,   "JSON reflectNextReflectablePointer",   null, 2],
        [0x40F5D8,   "JSON reflectNextReflectableReferenceBase", null, null],
        [0x5D43F0,   "JSON reflectNextReflectable",          null, null],
        [0x8C2658,   "JSON reflectReflectableReferenceBase", 2, 3],
        [0x8CA87C,   "JSON fixReferences",                   null, null],
        [0x43AB28,   "JSON reflectReflectableReferenceArrayInternal", 3, 4],

        [0x8221C0, "RAW reflectObject", null, null],
        [0x5D6B9C, "RAW reflectObjectOptional", 1, null],
        [0x4705B8, "RAW reflectExitObject", null, null],
        [0x328728, "RAW reflectInt", null, 2],
        [0x7A844C, "RAW reflectBool", null, null],
        [0x8269C8, "RAW reflectLong", null, null],
        [0x97F768, "RAW reflectFloat", null, null],
        [0x5615C0, "RAW reflectString", null, null],
        [0xA8E91C, "RAW reflectStringPtr", null, null],
        [0x9075AC, "RAW reflectCompressedString", null, null],
        [0x747B34, "RAW reflectStringBuilder", null, null],
        [0x4F891C, "RAW reflectJSONPtr", null, null],
        [0x68A7EC, "RAW reflectRandom", null, null],
        [0x32801C, "RAW reflectIntArray", null, null],
        [0x79DD8C, "RAW reflectLongArray", null, null],
        [0x8EA838, "0x8EA838, RAW LogicLongArray", null, null],
        [0xAE24F4, "RAW reflectSimpleByteArray", null, null],
        [0x7ACF2C, "RAW reflectSimpleIntArray", null, null],
        [0x8CC294, "RAW reflectSimpleLongArray", null, null],
        [0x7DD5DC, "RAW reflectReflectablePointerBase", null, null],
        [0xA62700, "RAW reflectArray", null, null],
        [0x752C84, "RAW reflectExitArray", null, null],
        [0x86B2E0, "RAW reflectNextObject", null, null],
        [0x3BB284, "RAW reflectNextObjectOptional", null, null],
        [0x828488, "RAW reflectNextInt", null, null],
        [0x777A78, "RAW reflectNextBool", null, null],
        [0xAB7354, "RAW reflectNextLong", null, null],
        [0x8707EC, "RAW reflectNextFloat", null, null],
        [0x33C6C4, "RAW reflectNextString", null, null],
        [0x5473B4, "RAW reflectNextReflectablePointer", null, 2],
        [0xA5B310, "RAW reflectNextReflectableReference", null, 2],
        [0x9B2634, "RAW reflectNextReflectable", null, 2],
        [0x50934C, "RAW reflectReflectableReferenceBase", null, 3],
        [0x3505BC, "RAW fixReferences", null, null],
        [0x3ADB98, "RAW reflectReflectableReferenceArrayInternal", null, 4],


        /*[0x, "ByteStream__writeStringReference", null, null],
        [0x, "ByteStream__writeFilteredStringReference", null, null],
        [0x, "ByteStream__writeFilteredString", null, null],
        [0x, "ByteStream__writeString", null, null],
        [0x, "ByteStream__writeBoolean", null, null],
        [0x, "ByteStream__writeReflectableBool", null, null],
        [0x, "ByteStream__writeInt", null, null],
        [0x, "ByteStream__writeInt8", null, null],
        [0x, "ByteStream__writeInt16", null, null],
        [0x, "ByteStream__writeInt24", null, null],
        [0x, "ByteStream__writeBytes", null, null],
        [0x, "ByteStream__writeByte", null, null],
        [0x, "ByteStream__writeShort", null, null],
        [0x, "ByteStream__writeVInt", null, null],
        [0x, "ByteStream__writeVLong", null, null],
        [0x, "ByteStream__writeLongLong", null, null],
        [0x, "ChecksumEncoder__writeLong", null, null],*/
        [0x7D8FA4, "ByteStream__readStringReference", null, null],
        [0xA1E3CC, "ByteStream__readString", null, null],
        [0x4466C8, "ByteStream__readString", null, null],
        [0x3FF868, "ByteStream__readFilteredString", null, null],
        [0xA80184, "ByteStream__readFilteredStringReference", null, null],
        [0x45CB34, "ByteStream__readBoolean", null, null],
        [0x815208, "BitStream__readBoolean", null, null],
        [0x3F3D74, "ByteStream__readInt", null, null],
        [0x5BF5E8, "ByteStream__readInt8", null, null],
        [0x4D09C0, "ByteStream__readInt16", null, null],
        [0x33603C, "ByteStream__readInt24", null, null],
        [0xA83448, "ByteStream__readVInt", null, null],
        [0x69DDC4, "ByteStream__readVLong", null, null],
        [0x430BF4, "ByteStream__readLongLong", null, null],
        [0x3A9DD4, "ByteStream__readLong", null, null],
        [0x536700, "ByteStream::readLong(LogicLong *)", null, null],
        //[0x, "ByteStream__writeBytesWithoutLength", null, null],
        [0x5A43C0, "ByteStream__readBytesLength", null, null],
        [0x5E9240, "ByteStream__readBytes", null, null],
        [0x8B7EB8, "ByteStream__readByte", null, null],
        [0x76429C, "ByteStream__readShort", null, null],


        [0x4CE6A0,   "LogicReflectableContainerBase::reflect", null, null]
    ];

    for (let [off, label, nameIdx, defaultIdx] of hooks) {
        Interceptor.attach(base.add(off), {
            onEnter(a) {
                if (!logging) return;

                let defVal = ""
                if (defaultIdx !== null) {
                    let val;
                    try {val = a[defaultIdx]} catch {console.error(label)}
                    try {
                        if (val > 0x1000000) // 2^24, 16777216
                            defVal = val.readCString()
                    } catch {}
                    try {
                        defVal = "default: " + val
                    } catch (e) {
                        console.error("An error occured reading", label, "default value, maybe the arg index is wrong?\n", e.stack);
                    }
                }
                
                if (nameIdx === null) {
                    console.log(label, defVal);
                } else {
                    try {
                        console.log(label, a[nameIdx].readCString(), defVal);
                    } catch (e) {
                        console.error("An error occured reading", label, ", maybe the arg index is wrong?\n", e.stack);
                    }
                }
            }
        });
    }


    // 442918 debug
    Interceptor.attach(base.add(0x442918), {
        onEnter(a) {
            console.log("0x442918: Enter")
        },
        onLeave() {
            console.log("0x442918: Leave")
        }
    })
    Interceptor.attach(base.add(0x5C4D80), {
        onEnter(a) {
            console.log("0x5C4D80:", a[1])
        }
    })
    Interceptor.attach(base.add(0xA6FD6C), {
        onEnter() {
            console.log("0xA6FD6C")
        }
    })
    //end

Interceptor.replace(base.add(0x81EA70), new NativeCallback(function (a0, a2, a3) {
    let Debugger_error = new NativeFunction(base.add(0x555D1C), "void", ["char"])
    console.log("checkReflectableIdRequiredType", a2, a3);
    if (a2 / 0x186A0 != a3 && a2 >= 1 && a3 != -1 )
        Debugger_error("checkReflectableIdRequiredType: required type mismatch");
}, 'void', ['pointer', 'int', 'int']));

    Interceptor.attach(base.add(0x4CE6A0), {
        onEnter(args) {
            this.v3 = args[0]; // container (result)
        },

        onLeave(retval) {
            try {
                const expectedType = this.v3.add(2 * 4).readU32(); // v3[2]

                console.log("=== TYPE CHECK CONTEXT ===");
                console.log("Expected (loaded) type:", expectedType);
            } catch (e) {
                console.log("Error reading expected type:", e);
            }
        }
    });

        Interceptor.attach(base.add(0x35BBB0), {
        onEnter(a) {
            // Read the function pointer at offset 40
            const funcPtr = a[1].readPointer().add(40).readPointer()
            //console.error(a[1].readPointer().sub(base), a[1].readPointer().add(40).readPointer())
            
            // Create a NativeFunction from that pointer
            const getId = new NativeFunction(funcPtr, "uint", [])
            
            // Now call it with a[1] (a2) as 'this'
            this.id = getId.call()
            
            console.log("[MessageManager::receiveMessage] Id is", this.id)
        },
        onLeave() {
            console.log("Finished", this.id)
        }
    })

    Interceptor.attach(base.add(0x442918), {
        onEnter(a) {
            console.log("FIX RANDOM STUFF")
        }
    })

    let count = 0
    let p;
    Interceptor.attach(base.add(0x4E6488), { onEnter() { console.log("0x4E6488 run number", count); count++ } })

    Interceptor.attach(base.add(0x7A64AC), {
        onEnter(args) {
            const obj = args[0];

            const ptr80 = Memory.readPointer(obj.add(80));
            const ptr112 = Memory.readPointer(obj.add(112));
            let id92 = Memory.readU32(obj.add(92));

            /*if (id92 === 0 && count === 7) {
                obj.add(92).writeU32(100100012)
            } else if (id92 === 0 && count === 8) {
                obj.add(92).writeU32(100100013)
            }*/

            id92 = Memory.readU32(obj.add(92));

            console.log("sub_7A64AC:");
            console.log("  obj:", obj, obj.readPointer());
            console.log("  +80:", ptr80, ptr80.readPointer());
            console.log("  +112:", ptr112);
            console.log("  id92:", id92);
        },
        onLeave(r) {
            console.log(r)
            /*if (r == 0)
                return p
            else
                p = ptr(r.readPointer())
            return r*/
        }
    });


    console.log("Temp tests applied")
}

    Interceptor.replace(base.add(0xA6C798), new NativeCallback(function () {
        return -1
    }, "int", []))

function hookDebugger() {
    console.log("Hooking debugger")

    Interceptor.attach(base.add(0x58E20C), { // Debugger::warning
        onEnter(args) {
            let warning = args[0].readCString();
            console.log("[Warning]", warning);
        }
    });

    Interceptor.attach(base.add(0x555D1C), { // Debugger::error
        onEnter(args) {
            let error = args[0].readCString();
            console.log("[Error]", error + "\n" + Thread.backtrace(this.context, Backtracer.ACCURATE)
                .map(DebugSymbol.fromAddress)
                .join("\n"));
        }
    });

    console.log("Done")
}

function forwardTrace(address, stopAtFuncEnd = true, doDepth = false) {
    const end = base.add(module.size);
    let active = true
    Interceptor.attach(base.add(address), {
        onEnter() {
            console.log("Stalking address ", address)
            const tid = Process.getCurrentThreadId();

            Stalker.follow(tid, {
                transform(iterator) {

                    let insn, depth = 0;

                    while ((insn = iterator.next()) !== null && active) {

                        const mnemonic = insn.mnemonic;

                        // --- direct call BL ---
                        if (mnemonic === "bl") {

                            let targetAddr = 0;
                            try { targetAddr = insn.operands[0].value; } catch(e) {}

                            if (targetAddr !== 0) {

                                const targetPtr = ptr(targetAddr);
                                iterator.putCallout(function () {
                                    depth++
                                    try {
                                        if (targetPtr.compare(base) >= 0 &&
                                            targetPtr.compare(end) < 0) {

                                            const offset = targetPtr.sub(base);
                                            console.log((doDepth ? " ".repeat(2 * depth) : ""), "BL -> 0x" + offset.toString(16));
                                        }
                                    } catch(e) {}
                                });
                            }
                        }

                        // --- indirect call BLR ---
                        if (mnemonic === "blr") {

                            let reg = null;
                            try { reg = insn.operands[0].value; } catch(e) {}

                            if (reg) {
                                const regName = reg; // copy to closure
                                iterator.putCallout(function(context) {
                                    depth++
                                    try {
                                        const target = context[regName];
                                        if (!target) return;

                                        if (target.compare(base) >= 0 &&
                                            target.compare(end) < 0) {

                                            const offset = target.sub(base);
                                            console.log((doDepth ? " ".repeat(2 * depth) : ""), "BLR -> 0x" + offset.toString(16));
                                        }
                                    } catch(e) {}
                                });
                            }
                        }

                        if (mnemonic === "ret") {
                            iterator.putCallout(function () {
                                depth--;
                            });
                        }

                        iterator.keep();
                    }
                }
            });
        },
        onLeave() {
            active = false || !stopAtFuncEnd
            console.log("Function has ended")
        }
    });
}

rpc.exports = {
    init: function(stage, parameters) {
        console.log("Started")
        if (logExceptions)
            exceptionHandler()
        killArxan();
        setupHost(parameters.ip, parameters.port);
        killCrypto();
        if (dev) {
            console.log("Dev mode enabled")
            hookDebugger()
            if (doTempTests) {
                try {
                    tempTests()
                } catch (e) {
                    console.error(e.stack)
                }
            }
        }
    }
};