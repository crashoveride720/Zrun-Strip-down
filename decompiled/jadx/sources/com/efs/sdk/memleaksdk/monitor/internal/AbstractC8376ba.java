package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8376ba {
    private AbstractC8376ba() {
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a */
    public static abstract class a extends AbstractC8376ba {
        private a() {
            super((byte) 0);
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC21549a extends a {

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$a, reason: collision with other inner class name */
            public static final class C21550a extends AbstractC21549a {

                /* JADX INFO: renamed from: a */
                private final long f40653a;

                /* JADX INFO: renamed from: b */
                private final int f40654b;

                /* JADX INFO: renamed from: c */
                private final long f40655c;

                /* JADX INFO: renamed from: d */
                private final long f40656d;

                /* JADX INFO: renamed from: e */
                private final long f40657e;

                /* JADX INFO: renamed from: f */
                private final long f40658f;

                /* JADX INFO: renamed from: g */
                private final int f40659g;

                /* JADX INFO: renamed from: h */
                private final List<b> f40660h;

                /* JADX INFO: renamed from: i */
                private final List<C21551a> f40661i;

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$a$a, reason: collision with other inner class name */
                public static final class C21551a {

                    /* JADX INFO: renamed from: a */
                    final long f40662a;

                    /* JADX INFO: renamed from: b */
                    public final int f40663b;

                    public C21551a(long j10, int i10) {
                        this.f40662a = j10;
                        this.f40663b = i10;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C21551a)) {
                            return false;
                        }
                        C21551a c21551a = (C21551a) obj;
                        return this.f40662a == c21551a.f40662a && this.f40663b == c21551a.f40663b;
                    }

                    public int hashCode() {
                        return (Long.hashCode(this.f40662a) * 31) + Integer.hashCode(this.f40663b);
                    }

                    public String toString() {
                        return "FieldRecord(nameStringId=" + this.f40662a + ", type=" + this.f40663b + ")";
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$a$b */
                public static final class b {

                    /* JADX INFO: renamed from: a */
                    final long f40664a;

                    /* JADX INFO: renamed from: b */
                    final AbstractC8404cb f40665b;

                    /* JADX INFO: renamed from: c */
                    private final int f40666c;

                    public b(long j10, int i10, AbstractC8404cb abstractC8404cb) {
                        abstractC8404cb.getClass();
                        this.f40664a = j10;
                        this.f40666c = i10;
                        this.f40665b = abstractC8404cb;
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof b)) {
                            return false;
                        }
                        b bVar = (b) obj;
                        return this.f40664a == bVar.f40664a && this.f40666c == bVar.f40666c && C15526s.m79938b(this.f40665b, bVar.f40665b);
                    }

                    public int hashCode() {
                        int iHashCode = ((Long.hashCode(this.f40664a) * 31) + Integer.hashCode(this.f40666c)) * 31;
                        AbstractC8404cb abstractC8404cb = this.f40665b;
                        return iHashCode + (abstractC8404cb != null ? abstractC8404cb.hashCode() : 0);
                    }

                    public String toString() {
                        return "StaticFieldRecord(nameStringId=" + this.f40664a + ", type=" + this.f40666c + ", value=" + this.f40665b + ")";
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21550a(long j10, int i10, long j11, long j12, long j13, long j14, int i11, List<b> list, List<C21551a> list2) {
                    super((byte) 0);
                    list.getClass();
                    list2.getClass();
                    this.f40653a = j10;
                    this.f40654b = i10;
                    this.f40655c = j11;
                    this.f40656d = j12;
                    this.f40657e = j13;
                    this.f40658f = j14;
                    this.f40659g = i11;
                    this.f40660h = list;
                    this.f40661i = list2;
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$b */
            public static final class b extends AbstractC21549a {

                /* JADX INFO: renamed from: a */
                public final byte[] f40667a;

                /* JADX INFO: renamed from: b */
                private final long f40668b;

                /* JADX INFO: renamed from: c */
                private final int f40669c;

                /* JADX INFO: renamed from: d */
                private final long f40670d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(long j10, int i10, long j11, byte[] bArr) {
                    super((byte) 0);
                    bArr.getClass();
                    this.f40668b = j10;
                    this.f40669c = i10;
                    this.f40670d = j11;
                    this.f40667a = bArr;
                }
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$c */
            public static final class c extends AbstractC21549a {

                /* JADX INFO: renamed from: a */
                public final long[] f40671a;

                /* JADX INFO: renamed from: b */
                private final long f40672b;

                /* JADX INFO: renamed from: c */
                private final int f40673c;

                /* JADX INFO: renamed from: d */
                private final long f40674d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(long j10, int i10, long j11, long[] jArr) {
                    super((byte) 0);
                    jArr.getClass();
                    this.f40672b = j10;
                    this.f40673c = i10;
                    this.f40674d = j11;
                    this.f40671a = jArr;
                }
            }

            private AbstractC21549a() {
                super((byte) 0);
            }

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d */
            public static abstract class d extends AbstractC21549a {

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$a, reason: collision with other inner class name */
                public static final class C21552a extends d {

                    /* JADX INFO: renamed from: a */
                    final boolean[] f40675a;

                    /* JADX INFO: renamed from: b */
                    private final long f40676b;

                    /* JADX INFO: renamed from: c */
                    private final int f40677c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C21552a(long j10, int i10, boolean[] zArr) {
                        super((byte) 0);
                        zArr.getClass();
                        this.f40676b = j10;
                        this.f40677c = i10;
                        this.f40675a = zArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$b */
                public static final class b extends d {

                    /* JADX INFO: renamed from: a */
                    final byte[] f40678a;

                    /* JADX INFO: renamed from: b */
                    private final long f40679b;

                    /* JADX INFO: renamed from: c */
                    private final int f40680c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(long j10, int i10, byte[] bArr) {
                        super((byte) 0);
                        bArr.getClass();
                        this.f40679b = j10;
                        this.f40680c = i10;
                        this.f40678a = bArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$c */
                public static final class c extends d {

                    /* JADX INFO: renamed from: a */
                    final char[] f40681a;

                    /* JADX INFO: renamed from: b */
                    private final long f40682b;

                    /* JADX INFO: renamed from: c */
                    private final int f40683c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(long j10, int i10, char[] cArr) {
                        super((byte) 0);
                        cArr.getClass();
                        this.f40682b = j10;
                        this.f40683c = i10;
                        this.f40681a = cArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$d, reason: collision with other inner class name */
                public static final class C21553d extends d {

                    /* JADX INFO: renamed from: a */
                    final double[] f40684a;

                    /* JADX INFO: renamed from: b */
                    private final long f40685b;

                    /* JADX INFO: renamed from: c */
                    private final int f40686c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C21553d(long j10, int i10, double[] dArr) {
                        super((byte) 0);
                        dArr.getClass();
                        this.f40685b = j10;
                        this.f40686c = i10;
                        this.f40684a = dArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$e */
                public static final class e extends d {

                    /* JADX INFO: renamed from: a */
                    final float[] f40687a;

                    /* JADX INFO: renamed from: b */
                    private final long f40688b;

                    /* JADX INFO: renamed from: c */
                    private final int f40689c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public e(long j10, int i10, float[] fArr) {
                        super((byte) 0);
                        fArr.getClass();
                        this.f40688b = j10;
                        this.f40689c = i10;
                        this.f40687a = fArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$f */
                public static final class f extends d {

                    /* JADX INFO: renamed from: a */
                    final int[] f40690a;

                    /* JADX INFO: renamed from: b */
                    private final long f40691b;

                    /* JADX INFO: renamed from: c */
                    private final int f40692c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public f(long j10, int i10, int[] iArr) {
                        super((byte) 0);
                        iArr.getClass();
                        this.f40691b = j10;
                        this.f40692c = i10;
                        this.f40690a = iArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$g */
                public static final class g extends d {

                    /* JADX INFO: renamed from: a */
                    final long[] f40693a;

                    /* JADX INFO: renamed from: b */
                    private final long f40694b;

                    /* JADX INFO: renamed from: c */
                    private final int f40695c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public g(long j10, int i10, long[] jArr) {
                        super((byte) 0);
                        jArr.getClass();
                        this.f40694b = j10;
                        this.f40695c = i10;
                        this.f40693a = jArr;
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ba$a$a$d$h */
                public static final class h extends d {

                    /* JADX INFO: renamed from: a */
                    final short[] f40696a;

                    /* JADX INFO: renamed from: b */
                    private final long f40697b;

                    /* JADX INFO: renamed from: c */
                    private final int f40698c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public h(long j10, int i10, short[] sArr) {
                        super((byte) 0);
                        sArr.getClass();
                        this.f40697b = j10;
                        this.f40698c = i10;
                        this.f40696a = sArr;
                    }
                }

                private d() {
                    super((byte) 0);
                }

                public /* synthetic */ d(byte b10) {
                    this();
                }
            }

            public /* synthetic */ AbstractC21549a(byte b10) {
                this();
            }
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    public /* synthetic */ AbstractC8376ba(byte b10) {
        this();
    }
}
