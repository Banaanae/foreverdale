console.log('hi')
console.log(Process.getModuleByName('libg.so').base)

const base = Process.getModuleByName('libg.so').base
const strCtor = new NativeFunction(base.add(0xA130F8), "pointer", ["pointer", "pointer"]); // Done

let ip = "192.168.1.36"
let port = "3074"
Interceptor.attach(base.add(0x920CF4), {
  onEnter(args) {
    strCtor(args[1], Memory.allocUtf8String(ip));
    strCtor(args[2], Memory.allocUtf8String(port));
    console.log(`Redirected host to ${ip}:${port}`)
  }
})

Interceptor.attach(base.add(0x58E20C), { // Debugger::warning
  onEnter(args) {
    let warning = args[0].readCString();
    console.log("[Warning]", warning);
  }
});

const CLIENT_SECRET_KEY = [0xBA, 0x22, 0x74, 0xFF, 0x20, 0x26, 0xA9, 0x77, 0x67, 0x02, 0x03, 0x63, 0xB8, 0x94, 0xFA, 0xBB, 0xE6, 0x03, 0xFA, 0xCF, 0x54, 0x74, 0x9C, 0x8B, 0x2F, 0xFE, 0x7D, 0xA3, 0x08, 0x8C, 0xD5, 0x03];

Interceptor.attach(base.add(0x5C8D40), { //  randombytes
  onEnter(args) {
    this.buffer = args[0];
  },
  onLeave(retval) {
    console.log(this.buffer);
    console.log(this.buffer.readByteArray(32));
    this.buffer.writeByteArray(CLIENT_SECRET_KEY);
    console.log("client secret replaced");
  }
});
/*
const patch1 = base.add(0x34342C);
Memory.protect(patch1, 8, 'rwx');
patch1.writeByteArray([
  0xF5, 0x0F, 0x1D, 0xF8,
  0xF4, 0x4F, 0x01, 0xA9
]);

const patch2 = base.add(0x6976AA);
Memory.protect(patch2, 1, 'rwx');
patch2.writeByteArray([0x08]);

// Optional: restore protections
Memory.protect(patch1, 8, 'r-x');
Memory.protect(patch2, 1, 'r-x');
*/

/*
Interceptor.attach(base.add(0x48CCA4), {
  onEnter(args) {
    this.messaging = args[0];
    console.log(args[0].add(24).readU32())
    args[0].add(24).writeU32(4);
    args[1] = args[2];
    console.log(args[1], args[2])
  },
  onLeave(re) {
    this.messaging.add(24).writeU32(4);
  }
});

Interceptor.replace(base.add(0x8E76A4), new NativeCallback(function (a, b, c, d) { // PepperCrypto::encrypt
      c = b;
      return 0
    }, "int", ["pointer", "pointer", "pointer", "int"])
);*/

Interceptor.attach(base.add(0x555D1C), { // Debugger::error
  onEnter(args) {
    let error = args[0].readCString();
    console.log("[Error]", error + "\n" + Thread.backtrace(this.context, Backtracer.ACCURATE)
      .map(DebugSymbol.fromAddress)
      .join("\n"));
  }
});


Interceptor.attach(base.add(0x7FC368), { //Application::getDeviceVerificationResult
  onLeave: function (retval) {
    retval.writeU32(1);
  }
});

Interceptor.replace(base.add(0x601A44), new NativeCallback(function () { // PepperCrypto::box_open
  return 0
}, "int", ["pointer", "int", "pointer", "int", "pointer", "pointer"])
);

Interceptor.replace(base.add(0xA6C798), new NativeCallback(function () {
  return -1
}, "int", []))


Interceptor.attach(base.add(0x46D87C), {
  onEnter(a) {
    const result = base.add(0x1261F20).readPointer()
    let r1 = result.add(384).readPointer()
    console.log(r1)
    let r2 = r1.add(104).readPointer()
    console.log(r2)
    let r3 = r2.add(176).readPointer()
    console.log(r3.add(80).readInt())
    console.log(r3, r3.readPointer())
    let r4 = r3.add(88).readPointer();
    console.log(r4)
    console.log(new NativeFunction(r4, "pointer", ["pointer"])(r3))
    //if (a[0].isNull())
    //  a[0] = ptr(3)
  }
})

let logging = false
/*Interceptor.attach(base.add(0x99BAD8), {
  onEnter(a) {
    a[3] = ptr(1);
  },
  onLeave() {
    //logging = false
    //console.log("99BAD8 done")
  }
})*/

const hooks = [
  /*[0x41EE04, "JSON reflectObject", 1, null],
  [0x992CDC, "JSON reflectOptionalObject", 1, null],
  [0x8001AC, "JSON reflectExitObject", null, null],
  [0xA7AF54, "JSON reflectInt", 2, 3],
  [0xA06470, "JSON reflectBool", 2, 3],
  [0x71AA10, "JSON reflectLong", 2, 3],
  [0x57D684, "JSON reflectLogicLong", null, null],
  [0x4529C8, "JSON reflectFloat", 2, 3],
  [0x7A67D4, "JSON reflectString", 2, 3],
  [0x51E30C, "JSON reflectStringPtr", 2, null],
  [0x8DF6CC, "JSON reflectCompressedString", 2, null],
  [0x4F0E8C, "JSON reflectJSONPtr", 2, null],
  [0x5A89DC, "JSON reflectRandom", 2, null],
  [0x5D0E74, "JSON reflectIntArray", 2, null],
  [0x3A78BC, "JSON reflectLongArray", 2, null],
  [0x813E7C, "JSON reflectSimpleByteArray", 2, null],
  [0x7C64D8, "JSON reflectSimpleIntArray", 2, null],
  [0x7F4274, "JSON reflectSimpleLongArray", 2, null],
  [0x8E7768, "JSON reflectReflectablePointerBase", 2, 3],
  [0x5FB834, "JSON reflectArray", 2, null],
  [0x685958, "JSON reflectExitArray", null, null],
  [0x87F0F4, "JSON reflectNextObject", null, null],
  [0xA1ED7C, "JSON reflectNextOptionalObject", null, null],
  [0x699348, "JSON reflectNextInt", null, null],
  [0x9099C4, "JSON reflectNextBool", null, null],
  [0x5FC504, "JSON reflectNextLong", null, null],
  [0xA81C90, "JSON reflectNextFloat", null, null],
  [0x9943BC, "JSON reflectNextString", null, null],
  [0x7B85A0, "JSON reflectNextReflectablePointer", 1, 2],
  [0x40F5D8, "JSON reflectNextReflectableReferenceBase", null, null],
  [0x5D43F0, "JSON reflectNextReflectable", null, null],
  [0x8C2658, "JSON reflectReflectableReferenceBase", 2, 3],
  [0x8CA87C, "JSON fixReferences", null, null],
  [0x43AB28, "JSON reflectReflectableReferenceArrayInternal", null, 4],*/

  /*[0x8221C0, "RAW reflectObject", 1, null],
  [0x5D6B9C, "RAW reflectObjectOptional", 1, null],
  [0x4705B8, "RAW reflectExitObject", null, null],
  [0x328728, "RAW reflectInt", 2, 3],
  [0x7A844C, "RAW reflectBool", 2, 3],
  [0x8269C8, "RAW reflectLong", 2, 3],
  [0x97F768, "RAW reflectFloat", 2, 3],
  [0x5615C0, "RAW reflectString", 2, 3],
  [0xA8E91C, "RAW reflectStringPtr", 2, null],
  [0x9075AC, "RAW reflectCompressedString", 2, null],
  [0x747B34, "RAW reflectStringBuilder", 2, null],
  [0x4F891C, "RAW reflectJSONPtr", 2, null],
  [0x68A7EC, "RAW reflectRandom", 2, null],
  [0x32801C, "RAW reflectIntArray", 2, null],
  [0x79DD8C, "RAW reflectLongArray", 2, null],
  [0x8EA838, "0x8EA838, RAW LogicLongArray", 2, null],
  [0xAE24F4, "RAW reflectSimpleByteArray", 2, null],
  [0x7ACF2C, "RAW reflectSimpleIntArray", 2, null],
  [0x8CC294, "RAW reflectSimpleLongArray", 2, null],
  [0x7DD5DC, "RAW reflectReflectablePointerBase", 2, 3],
  [0xA62700, "RAW reflectArray", 2, null],
  [0x752C84, "RAW reflectExitArray", null, null],
  [0x86B2E0, "RAW reflectNextObject", null, null],
  [0x3BB284, "RAW reflectNextObjectOptional", null, null],
  [0x828488, "RAW reflectNextInt", null, null],
  [0x777A78, "RAW reflectNextBool", null, null],
  [0xAB7354, "RAW reflectNextLong", null, null],
  [0x8707EC, "RAW reflectNextFloat", null, null],
  [0x33C6C4, "RAW reflectNextString", null, null],
  [0x5473B4, "RAW reflectNextReflectablePointer", 1, 2],
  [0xA5B310, "RAW reflectNextReflectableReference", null, null],
  [0x9B2634, "RAW reflectNextReflectable", null, null],
  [0x50934C, "RAW reflectReflectableReferenceBase", 2, 3],
  [0x3505BC, "RAW fixReferences", null, null],
  [0x3ADB98, "RAW reflectReflectableReferenceArrayInternal", null, null],*/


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
  [0x, "ByteStream__writeShort", null, null],*/
  //[0xA21CD0, "ByteStream__writeVInt", null, 1],
  /*[0x, "ByteStream__writeVLong", null, null],
  [0x, "ByteStream__writeLongLong", null, null],
  [0x, "ChecksumEncoder__writeLong", null, null],*/
  /*[0x7D8FA4, "ByteStream__readStringReference", null, null],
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
  [0x76429C, "ByteStream__readShort", null, null],*/


  //[0x4CE6A0, "LogicReflectableContainerBase::reflect", null, null]
];

for (let [off, label, nameIdx, defaultIdx] of hooks) {
  Interceptor.attach(base.add(off), {
    onEnter(a) {
      if (!logging) return;

      let defVal = ""
      if (defaultIdx !== null) {
        let val;
        try { val = a[defaultIdx] } catch { console.error(label) }
        try {
          if (val > 0x1000000) // 2^24, 16777216
            defVal = val.readCString()
        } catch { }
        try {
          defVal = "default: " + val
        } catch (e) {
          console.error("An error occured reading", label, "default value, maybe the arg index is wrong?\n", e.stack);
        }
      }

      if (nameIdx === null) {
        console.log(label);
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