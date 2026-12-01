package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Set;
import jo.C15099c;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bz */
/* JADX INFO: loaded from: classes3.dex */
public final class C8401bz {

    /* JADX INFO: renamed from: a */
    public static final a f40875a = new a(0);

    /* JADX INFO: renamed from: b */
    private final InterfaceC8403ca f40876b;

    /* JADX INFO: renamed from: c */
    private final C8371ax f40877c;

    private C8401bz(InterfaceC8403ca interfaceC8403ca, C8371ax c8371ax) {
        this.f40876b = interfaceC8403ca;
        this.f40877c = c8371ax;
    }

    /* JADX INFO: renamed from: a */
    public final long m44425a(Set<? extends EnumC8378bc> set, InterfaceC8392bq interfaceC8392bq) throws IllegalAccessException, IOException, InvocationTargetException {
        int i10;
        set.getClass();
        interfaceC8392bq.getClass();
        InterfaceC8445n interfaceC8445nMo44222a = this.f40876b.mo44222a();
        try {
            C8377bb c8377bb = new C8377bb(this.f40877c, interfaceC8445nMo44222a);
            c8377bb.m44358a(this.f40877c.f40625a);
            int i11 = EnumC8393br.INT.f40856j;
            int i12 = c8377bb.f40715b[2];
            while (!interfaceC8445nMo44222a.mo44670b()) {
                int iM44345E = c8377bb.m44345E();
                c8377bb.m44358a(i11);
                long jM44344D = c8377bb.m44344D();
                EnumC8378bc enumC8378bc = EnumC8378bc.STRING_IN_UTF8;
                if (iM44345E != enumC8378bc.f40757K) {
                    EnumC8378bc enumC8378bc2 = EnumC8378bc.LOAD_CLASS;
                    if (iM44345E != enumC8378bc2.f40757K) {
                        EnumC8378bc enumC8378bc3 = EnumC8378bc.STACK_FRAME;
                        if (iM44345E != enumC8378bc3.f40757K) {
                            EnumC8378bc enumC8378bc4 = EnumC8378bc.STACK_TRACE;
                            if (iM44345E != enumC8378bc4.f40757K) {
                                if (iM44345E == EnumC8378bc.HEAP_DUMP.f40757K || iM44345E == EnumC8378bc.HEAP_DUMP_SEGMENT.f40757K) {
                                    long j10 = c8377bb.f40714a;
                                    int i13 = 0;
                                    long j11 = 0;
                                    while (true) {
                                        long j12 = c8377bb.f40714a;
                                        if (j12 - j10 >= jM44344D) {
                                            break;
                                        }
                                        int iM44345E2 = c8377bb.m44345E();
                                        int i14 = i11;
                                        EnumC8378bc enumC8378bc5 = EnumC8378bc.ROOT_UNKNOWN;
                                        int i15 = i13;
                                        long j13 = jM44344D;
                                        if (iM44345E2 != enumC8378bc5.f40757K) {
                                            EnumC8378bc enumC8378bc6 = EnumC8378bc.ROOT_JNI_GLOBAL;
                                            if (iM44345E2 != enumC8378bc6.f40757K) {
                                                EnumC8378bc enumC8378bc7 = EnumC8378bc.ROOT_JNI_LOCAL;
                                                if (iM44345E2 != enumC8378bc7.f40757K) {
                                                    EnumC8378bc enumC8378bc8 = EnumC8378bc.ROOT_JAVA_FRAME;
                                                    if (iM44345E2 != enumC8378bc8.f40757K) {
                                                        EnumC8378bc enumC8378bc9 = EnumC8378bc.ROOT_NATIVE_STACK;
                                                        if (iM44345E2 != enumC8378bc9.f40757K) {
                                                            EnumC8378bc enumC8378bc10 = EnumC8378bc.ROOT_STICKY_CLASS;
                                                            if (iM44345E2 != enumC8378bc10.f40757K) {
                                                                EnumC8378bc enumC8378bc11 = EnumC8378bc.ROOT_THREAD_BLOCK;
                                                                if (iM44345E2 != enumC8378bc11.f40757K) {
                                                                    EnumC8378bc enumC8378bc12 = EnumC8378bc.ROOT_MONITOR_USED;
                                                                    if (iM44345E2 != enumC8378bc12.f40757K) {
                                                                        EnumC8378bc enumC8378bc13 = EnumC8378bc.ROOT_THREAD_OBJECT;
                                                                        if (iM44345E2 != enumC8378bc13.f40757K) {
                                                                            EnumC8378bc enumC8378bc14 = EnumC8378bc.ROOT_INTERNED_STRING;
                                                                            if (iM44345E2 != enumC8378bc14.f40757K) {
                                                                                EnumC8378bc enumC8378bc15 = EnumC8378bc.ROOT_FINALIZING;
                                                                                if (iM44345E2 != enumC8378bc15.f40757K) {
                                                                                    EnumC8378bc enumC8378bc16 = EnumC8378bc.ROOT_DEBUGGER;
                                                                                    if (iM44345E2 != enumC8378bc16.f40757K) {
                                                                                        EnumC8378bc enumC8378bc17 = EnumC8378bc.ROOT_REFERENCE_CLEANUP;
                                                                                        if (iM44345E2 != enumC8378bc17.f40757K) {
                                                                                            EnumC8378bc enumC8378bc18 = EnumC8378bc.ROOT_VM_INTERNAL;
                                                                                            if (iM44345E2 != enumC8378bc18.f40757K) {
                                                                                                EnumC8378bc enumC8378bc19 = EnumC8378bc.ROOT_JNI_MONITOR;
                                                                                                if (iM44345E2 != enumC8378bc19.f40757K) {
                                                                                                    EnumC8378bc enumC8378bc20 = EnumC8378bc.ROOT_UNREACHABLE;
                                                                                                    if (iM44345E2 != enumC8378bc20.f40757K) {
                                                                                                        EnumC8378bc enumC8378bc21 = EnumC8378bc.CLASS_DUMP;
                                                                                                        if (iM44345E2 != enumC8378bc21.f40757K) {
                                                                                                            EnumC8378bc enumC8378bc22 = EnumC8378bc.INSTANCE_DUMP;
                                                                                                            if (iM44345E2 != enumC8378bc22.f40757K) {
                                                                                                                EnumC8378bc enumC8378bc23 = EnumC8378bc.OBJECT_ARRAY_DUMP;
                                                                                                                if (iM44345E2 != enumC8378bc23.f40757K) {
                                                                                                                    EnumC8378bc enumC8378bc24 = EnumC8378bc.PRIMITIVE_ARRAY_DUMP;
                                                                                                                    if (iM44345E2 != enumC8378bc24.f40757K) {
                                                                                                                        EnumC8378bc enumC8378bc25 = EnumC8378bc.PRIMITIVE_ARRAY_NODATA;
                                                                                                                        if (iM44345E2 == enumC8378bc25.f40757K) {
                                                                                                                            throw new UnsupportedOperationException(enumC8378bc25 + " cannot be parsed");
                                                                                                                        }
                                                                                                                        EnumC8378bc enumC8378bc26 = EnumC8378bc.HEAP_DUMP_INFO;
                                                                                                                        if (iM44345E2 != enumC8378bc26.f40757K) {
                                                                                                                            throw new IllegalStateException("Unknown tag " + String.format("0x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(iM44345E2)}, 1)) + " at " + j12 + " after " + String.format("0x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(i15)}, 1)) + " at " + j11);
                                                                                                                        }
                                                                                                                        if (set.contains(enumC8378bc26)) {
                                                                                                                            interfaceC8392bq.mo44418a(enumC8378bc26, -1L, c8377bb);
                                                                                                                        } else {
                                                                                                                            c8377bb.m44343C();
                                                                                                                        }
                                                                                                                    } else if (set.contains(enumC8378bc24)) {
                                                                                                                        interfaceC8392bq.mo44418a(enumC8378bc24, -1L, c8377bb);
                                                                                                                    } else {
                                                                                                                        c8377bb.m44342B();
                                                                                                                    }
                                                                                                                } else if (set.contains(enumC8378bc23)) {
                                                                                                                    interfaceC8392bq.mo44418a(enumC8378bc23, -1L, c8377bb);
                                                                                                                } else {
                                                                                                                    c8377bb.m44341A();
                                                                                                                }
                                                                                                            } else if (set.contains(enumC8378bc22)) {
                                                                                                                interfaceC8392bq.mo44418a(enumC8378bc22, -1L, c8377bb);
                                                                                                            } else {
                                                                                                                c8377bb.m44394y();
                                                                                                            }
                                                                                                        } else if (set.contains(enumC8378bc21)) {
                                                                                                            interfaceC8392bq.mo44418a(enumC8378bc21, -1L, c8377bb);
                                                                                                        } else {
                                                                                                            c8377bb.m44395z();
                                                                                                        }
                                                                                                    } else if (set.contains(enumC8378bc20)) {
                                                                                                        interfaceC8392bq.mo44418a(enumC8378bc20, -1L, c8377bb);
                                                                                                    } else {
                                                                                                        c8377bb.m44358a(i12);
                                                                                                    }
                                                                                                } else if (set.contains(enumC8378bc19)) {
                                                                                                    interfaceC8392bq.mo44418a(enumC8378bc19, -1L, c8377bb);
                                                                                                } else {
                                                                                                    c8377bb.m44358a(i12 + i14 + i14);
                                                                                                }
                                                                                            } else if (set.contains(enumC8378bc18)) {
                                                                                                interfaceC8392bq.mo44418a(enumC8378bc18, -1L, c8377bb);
                                                                                            } else {
                                                                                                c8377bb.m44358a(i12);
                                                                                            }
                                                                                        } else if (set.contains(enumC8378bc17)) {
                                                                                            interfaceC8392bq.mo44418a(enumC8378bc17, -1L, c8377bb);
                                                                                        } else {
                                                                                            c8377bb.m44358a(i12);
                                                                                        }
                                                                                    } else if (set.contains(enumC8378bc16)) {
                                                                                        interfaceC8392bq.mo44418a(enumC8378bc16, -1L, c8377bb);
                                                                                    } else {
                                                                                        c8377bb.m44358a(i12);
                                                                                    }
                                                                                } else if (set.contains(enumC8378bc15)) {
                                                                                    interfaceC8392bq.mo44418a(enumC8378bc15, -1L, c8377bb);
                                                                                } else {
                                                                                    c8377bb.m44358a(i12);
                                                                                }
                                                                            } else if (set.contains(enumC8378bc14)) {
                                                                                interfaceC8392bq.mo44418a(enumC8378bc14, -1L, c8377bb);
                                                                            } else {
                                                                                c8377bb.m44358a(i12);
                                                                            }
                                                                        } else if (set.contains(enumC8378bc13)) {
                                                                            interfaceC8392bq.mo44418a(enumC8378bc13, -1L, c8377bb);
                                                                        } else {
                                                                            c8377bb.m44358a(i12 + i14 + i14);
                                                                        }
                                                                    } else if (set.contains(enumC8378bc12)) {
                                                                        interfaceC8392bq.mo44418a(enumC8378bc12, -1L, c8377bb);
                                                                    } else {
                                                                        c8377bb.m44358a(i12);
                                                                    }
                                                                } else if (set.contains(enumC8378bc11)) {
                                                                    interfaceC8392bq.mo44418a(enumC8378bc11, -1L, c8377bb);
                                                                } else {
                                                                    c8377bb.m44358a(i12 + i14);
                                                                }
                                                            } else if (set.contains(enumC8378bc10)) {
                                                                interfaceC8392bq.mo44418a(enumC8378bc10, -1L, c8377bb);
                                                            } else {
                                                                c8377bb.m44358a(i12);
                                                            }
                                                        } else if (set.contains(enumC8378bc9)) {
                                                            interfaceC8392bq.mo44418a(enumC8378bc9, -1L, c8377bb);
                                                        } else {
                                                            c8377bb.m44358a(i12 + i14);
                                                        }
                                                    } else if (set.contains(enumC8378bc8)) {
                                                        interfaceC8392bq.mo44418a(enumC8378bc8, -1L, c8377bb);
                                                    } else {
                                                        c8377bb.m44358a(i12 + i14 + i14);
                                                    }
                                                } else if (set.contains(enumC8378bc7)) {
                                                    interfaceC8392bq.mo44418a(enumC8378bc7, -1L, c8377bb);
                                                } else {
                                                    c8377bb.m44358a(i12 + i14 + i14);
                                                }
                                            } else if (set.contains(enumC8378bc6)) {
                                                interfaceC8392bq.mo44418a(enumC8378bc6, -1L, c8377bb);
                                            } else {
                                                c8377bb.m44358a(i12 + i12);
                                            }
                                        } else if (set.contains(enumC8378bc5)) {
                                            interfaceC8392bq.mo44418a(enumC8378bc5, -1L, c8377bb);
                                        } else {
                                            c8377bb.m44358a(i12);
                                        }
                                        i13 = iM44345E2;
                                        j11 = j12;
                                        i11 = i14;
                                        jM44344D = j13;
                                    }
                                } else {
                                    i10 = i11;
                                    EnumC8378bc enumC8378bc27 = EnumC8378bc.HEAP_DUMP_END;
                                    if (iM44345E != enumC8378bc27.f40757K) {
                                        c8377bb.m44359a(jM44344D);
                                    } else if (set.contains(enumC8378bc27)) {
                                        interfaceC8392bq.mo44418a(enumC8378bc27, jM44344D, c8377bb);
                                    }
                                }
                                i11 = i10;
                            } else if (set.contains(enumC8378bc4)) {
                                interfaceC8392bq.mo44418a(enumC8378bc4, jM44344D, c8377bb);
                            } else {
                                c8377bb.m44359a(jM44344D);
                            }
                        } else if (set.contains(enumC8378bc3)) {
                            interfaceC8392bq.mo44418a(enumC8378bc3, jM44344D, c8377bb);
                        } else {
                            c8377bb.m44359a(jM44344D);
                        }
                    } else if (set.contains(enumC8378bc2)) {
                        interfaceC8392bq.mo44418a(enumC8378bc2, jM44344D, c8377bb);
                    } else {
                        c8377bb.m44359a(jM44344D);
                    }
                } else if (set.contains(enumC8378bc)) {
                    interfaceC8392bq.mo44418a(enumC8378bc, jM44344D, c8377bb);
                } else {
                    c8377bb.m44359a(jM44344D);
                }
                i10 = i11;
                i11 = i10;
            }
            long j14 = c8377bb.f40714a;
            C15099c.m78093a(interfaceC8445nMo44222a, null);
            return j14;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(interfaceC8445nMo44222a, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bz$a */
    public static final class a {
        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final C8401bz m44426a(InterfaceC8403ca interfaceC8403ca, C8371ax c8371ax) {
            interfaceC8403ca.getClass();
            c8371ax.getClass();
            return new C8401bz(interfaceC8403ca, c8371ax, (byte) 0);
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    public /* synthetic */ C8401bz(InterfaceC8403ca interfaceC8403ca, C8371ax c8371ax, byte b10) {
        this(interfaceC8403ca, c8371ax);
    }
}
