package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ck */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C8413ck {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f40975a;

    static {
        int[] iArr = new int[EnumC8378bc.values().length];
        f40975a = iArr;
        iArr[EnumC8378bc.STRING_IN_UTF8.ordinal()] = 1;
        iArr[EnumC8378bc.LOAD_CLASS.ordinal()] = 2;
        iArr[EnumC8378bc.ROOT_UNKNOWN.ordinal()] = 3;
        iArr[EnumC8378bc.ROOT_JNI_GLOBAL.ordinal()] = 4;
        iArr[EnumC8378bc.ROOT_JNI_LOCAL.ordinal()] = 5;
        iArr[EnumC8378bc.ROOT_JAVA_FRAME.ordinal()] = 6;
        iArr[EnumC8378bc.ROOT_NATIVE_STACK.ordinal()] = 7;
        iArr[EnumC8378bc.ROOT_STICKY_CLASS.ordinal()] = 8;
        iArr[EnumC8378bc.ROOT_THREAD_BLOCK.ordinal()] = 9;
        iArr[EnumC8378bc.ROOT_MONITOR_USED.ordinal()] = 10;
        iArr[EnumC8378bc.ROOT_THREAD_OBJECT.ordinal()] = 11;
        iArr[EnumC8378bc.ROOT_INTERNED_STRING.ordinal()] = 12;
        iArr[EnumC8378bc.ROOT_FINALIZING.ordinal()] = 13;
        iArr[EnumC8378bc.ROOT_DEBUGGER.ordinal()] = 14;
        iArr[EnumC8378bc.ROOT_REFERENCE_CLEANUP.ordinal()] = 15;
        iArr[EnumC8378bc.ROOT_VM_INTERNAL.ordinal()] = 16;
        iArr[EnumC8378bc.ROOT_JNI_MONITOR.ordinal()] = 17;
        iArr[EnumC8378bc.ROOT_UNREACHABLE.ordinal()] = 18;
        iArr[EnumC8378bc.CLASS_DUMP.ordinal()] = 19;
        iArr[EnumC8378bc.INSTANCE_DUMP.ordinal()] = 20;
        iArr[EnumC8378bc.OBJECT_ARRAY_DUMP.ordinal()] = 21;
        iArr[EnumC8378bc.PRIMITIVE_ARRAY_DUMP.ordinal()] = 22;
    }
}
