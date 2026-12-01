package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.EnumSet;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bc */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8378bc {
    STRING_IN_UTF8(1),
    LOAD_CLASS(2),
    UNLOAD_CLASS(3),
    STACK_FRAME(4),
    STACK_TRACE(5),
    ALLOC_SITES(6),
    HEAP_SUMMARY(7),
    START_THREAD(10),
    END_THREAD(11),
    HEAP_DUMP(12),
    HEAP_DUMP_SEGMENT(28),
    HEAP_DUMP_END(44),
    CPU_SAMPLES(13),
    CONTROL_SETTINGS(14),
    ROOT_UNKNOWN(255),
    ROOT_JNI_GLOBAL(1),
    ROOT_JNI_LOCAL(2),
    ROOT_JAVA_FRAME(3),
    ROOT_NATIVE_STACK(4),
    ROOT_STICKY_CLASS(5),
    ROOT_THREAD_BLOCK(6),
    ROOT_MONITOR_USED(7),
    ROOT_THREAD_OBJECT(8),
    HEAP_DUMP_INFO(254),
    ROOT_INTERNED_STRING(137),
    ROOT_FINALIZING(138),
    ROOT_DEBUGGER(139),
    ROOT_REFERENCE_CLEANUP(140),
    ROOT_VM_INTERNAL(141),
    ROOT_JNI_MONITOR(142),
    ROOT_UNREACHABLE(144),
    PRIMITIVE_ARRAY_NODATA(195),
    CLASS_DUMP(32),
    INSTANCE_DUMP(33),
    OBJECT_ARRAY_DUMP(34),
    PRIMITIVE_ARRAY_DUMP(35);


    /* JADX INFO: renamed from: L */
    public static final a f40728L;

    /* JADX INFO: renamed from: N */
    private static final EnumSet<EnumC8378bc> f40730N;

    /* JADX INFO: renamed from: K */
    final int f40757K;

    static {
        EnumC8378bc enumC8378bc = ROOT_UNKNOWN;
        EnumC8378bc enumC8378bc2 = ROOT_JNI_GLOBAL;
        EnumC8378bc enumC8378bc3 = ROOT_JNI_LOCAL;
        EnumC8378bc enumC8378bc4 = ROOT_JAVA_FRAME;
        EnumC8378bc enumC8378bc5 = ROOT_NATIVE_STACK;
        EnumC8378bc enumC8378bc6 = ROOT_STICKY_CLASS;
        EnumC8378bc enumC8378bc7 = ROOT_THREAD_BLOCK;
        EnumC8378bc enumC8378bc8 = ROOT_MONITOR_USED;
        EnumC8378bc enumC8378bc9 = ROOT_THREAD_OBJECT;
        EnumC8378bc enumC8378bc10 = ROOT_INTERNED_STRING;
        EnumC8378bc enumC8378bc11 = ROOT_FINALIZING;
        EnumC8378bc enumC8378bc12 = ROOT_DEBUGGER;
        EnumC8378bc enumC8378bc13 = ROOT_REFERENCE_CLEANUP;
        EnumC8378bc enumC8378bc14 = ROOT_VM_INTERNAL;
        EnumC8378bc enumC8378bc15 = ROOT_JNI_MONITOR;
        EnumC8378bc enumC8378bc16 = ROOT_UNREACHABLE;
        f40728L = new a((byte) 0);
        EnumSet<EnumC8378bc> enumSetOf = EnumSet.of(enumC8378bc, enumC8378bc2, enumC8378bc3, enumC8378bc4, enumC8378bc5, enumC8378bc6, enumC8378bc7, enumC8378bc8, enumC8378bc9, enumC8378bc10, enumC8378bc11, enumC8378bc12, enumC8378bc13, enumC8378bc14, enumC8378bc15, enumC8378bc16);
        enumSetOf.getClass();
        f40730N = enumSetOf;
    }

    EnumC8378bc(int i10) {
        this.f40757K = i10;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bc$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }
}
