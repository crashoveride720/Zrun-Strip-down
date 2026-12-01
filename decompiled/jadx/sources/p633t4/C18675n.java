package p633t4;

import android.util.Pair;
import androidx.media3.common.C1072a;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.Arrays;
import java.util.Collections;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18643w0;
import p647u2.C18949g;

/* JADX INFO: renamed from: t4.n */
/* JADX INFO: loaded from: classes.dex */
public final class C18675n implements InterfaceC18673m {

    /* JADX INFO: renamed from: r */
    public static final double[] f94767r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a */
    public String f94768a;

    /* JADX INFO: renamed from: b */
    public InterfaceC15888o0 f94769b;

    /* JADX INFO: renamed from: c */
    public final C18678o0 f94770c;

    /* JADX INFO: renamed from: d */
    public final String f94771d;

    /* JADX INFO: renamed from: e */
    public final C18615i0 f94772e;

    /* JADX INFO: renamed from: f */
    public final C18686w f94773f;

    /* JADX INFO: renamed from: g */
    public final boolean[] f94774g;

    /* JADX INFO: renamed from: h */
    public final a f94775h;

    /* JADX INFO: renamed from: i */
    public long f94776i;

    /* JADX INFO: renamed from: j */
    public boolean f94777j;

    /* JADX INFO: renamed from: k */
    public boolean f94778k;

    /* JADX INFO: renamed from: l */
    public long f94779l;

    /* JADX INFO: renamed from: m */
    public long f94780m;

    /* JADX INFO: renamed from: n */
    public long f94781n;

    /* JADX INFO: renamed from: o */
    public long f94782o;

    /* JADX INFO: renamed from: p */
    public boolean f94783p;

    /* JADX INFO: renamed from: q */
    public boolean f94784q;

    /* JADX INFO: renamed from: t4.n$a */
    public static final class a {

        /* JADX INFO: renamed from: e */
        public static final byte[] f94785e = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        public boolean f94786a;

        /* JADX INFO: renamed from: b */
        public int f94787b;

        /* JADX INFO: renamed from: c */
        public int f94788c;

        /* JADX INFO: renamed from: d */
        public byte[] f94789d;

        public a(int i10) {
            this.f94789d = new byte[i10];
        }

        /* JADX INFO: renamed from: a */
        public void m90621a(byte[] bArr, int i10, int i11) {
            if (this.f94786a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f94789d;
                int length = bArr2.length;
                int i13 = this.f94787b;
                if (length < i13 + i12) {
                    this.f94789d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f94789d, this.f94787b, i12);
                this.f94787b += i12;
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m90622b(int i10, int i11) {
            if (this.f94786a) {
                int i12 = this.f94787b - i11;
                this.f94787b = i12;
                if (this.f94788c != 0 || i10 != 181) {
                    this.f94786a = false;
                    return true;
                }
                this.f94788c = i12;
            } else if (i10 == 179) {
                this.f94786a = true;
            }
            byte[] bArr = f94785e;
            m90621a(bArr, 0, bArr.length);
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m90623c() {
            this.f94786a = false;
            this.f94787b = 0;
            this.f94788c = 0;
        }
    }

    public C18675n(C18678o0 c18678o0, String str) {
        this.f94770c = c18678o0;
        this.f94771d = str;
        this.f94774g = new boolean[4];
        this.f94775h = new a(128);
        if (c18678o0 != null) {
            this.f94773f = new C18686w(178, 128);
            this.f94772e = new C18615i0();
        } else {
            this.f94773f = null;
            this.f94772e = null;
        }
        this.f94780m = -9223372036854775807L;
        this.f94782o = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x007c  */
    /* JADX WARN: Code duplicated, block: B:18:0x008b  */
    /* JADX WARN: Code duplicated, block: B:20:0x009c  */
    /* JADX INFO: renamed from: b */
    public static Pair<C1072a, Long> m90620b(a aVar, String str, String str2) {
        float f10;
        int i10;
        float f11;
        int i11;
        long j10;
        double[] dArr;
        double d10;
        int i12;
        int i13;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f94789d, aVar.f94787b);
        int i14 = bArrCopyOf[4] & 255;
        byte b10 = bArrCopyOf[5];
        int i15 = (i14 << 4) | ((b10 & 255) >> 4);
        int i16 = ((b10 & 15) << 8) | (bArrCopyOf[6] & 255);
        int i17 = (bArrCopyOf[7] & 240) >> 4;
        if (i17 == 2) {
            f10 = i16 * 4;
            i10 = i15 * 3;
        } else {
            if (i17 != 3) {
                if (i17 != 4) {
                    f11 = 1.0f;
                } else {
                    f10 = i16 * UMErrorCode.E_UM_BE_EMPTY_URL_PATH;
                    i10 = i15 * 100;
                }
                C1072a c1072aM5454P = new C1072a.b().m5474j0(str).m5461W(str2).m5489y0("video/mpeg2").m5453D0(i15).m5472h0(i16).m5485u0(f11).m5475k0(Collections.singletonList(bArrCopyOf)).m5454P();
                i11 = (bArrCopyOf[7] & 15) - 1;
                if (i11 >= 0) {
                    dArr = f94767r;
                    if (i11 < dArr.length) {
                        d10 = dArr[i11];
                        byte b11 = bArrCopyOf[aVar.f94788c + 9];
                        i12 = (b11 & CommandCode.COMMAND_REQ_BIND) >> 5;
                        i13 = b11 & BTConstants.NOTIFY_TYPE_OTHER;
                        if (i12 != i13) {
                            d10 *= (((double) i12) + 1.0d) / ((double) (i13 + 1));
                        }
                        j10 = (long) (1000000.0d / d10);
                    } else {
                        j10 = 0;
                    }
                } else {
                    j10 = 0;
                }
                return Pair.create(c1072aM5454P, Long.valueOf(j10));
            }
            f10 = i16 * 16;
            i10 = i15 * 9;
        }
        f11 = f10 / i10;
        C1072a c1072aM5454P2 = new C1072a.b().m5474j0(str).m5461W(str2).m5489y0("video/mpeg2").m5453D0(i15).m5472h0(i16).m5485u0(f11).m5475k0(Collections.singletonList(bArrCopyOf)).m5454P();
        i11 = (bArrCopyOf[7] & 15) - 1;
        if (i11 >= 0) {
            dArr = f94767r;
            if (i11 < dArr.length) {
                d10 = dArr[i11];
                byte b12 = bArrCopyOf[aVar.f94788c + 9];
                i12 = (b12 & CommandCode.COMMAND_REQ_BIND) >> 5;
                i13 = b12 & BTConstants.NOTIFY_TYPE_OTHER;
                if (i12 != i13) {
                    d10 *= (((double) i12) + 1.0d) / ((double) (i13 + 1));
                }
                j10 = (long) (1000000.0d / d10);
            } else {
                j10 = 0;
            }
        } else {
            j10 = 0;
        }
        return Pair.create(c1072aM5454P2, Long.valueOf(j10));
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        C18949g.m92071c(this.f94774g);
        this.f94775h.m90623c();
        C18686w c18686w = this.f94773f;
        if (c18686w != null) {
            c18686w.m90703d();
        }
        this.f94776i = 0L;
        this.f94777j = false;
        this.f94780m = -9223372036854775807L;
        this.f94782o = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0114  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) {
        boolean z10;
        int i10;
        C18598a.m90020i(this.f94769b);
        int iM90120g = c18615i0.m90120g();
        int iM90121j = c18615i0.m90121j();
        byte[] bArrM90119f = c18615i0.m90119f();
        this.f94776i += (long) c18615i0.m90111a();
        this.f94769b.m81268f(c18615i0, c18615i0.m90111a());
        while (true) {
            int iM92073e = C18949g.m92073e(bArrM90119f, iM90120g, iM90121j, this.f94774g);
            if (iM92073e == iM90121j) {
                break;
            }
            int i11 = iM92073e + 3;
            int i12 = c18615i0.m90119f()[i11] & 255;
            int i13 = iM92073e - iM90120g;
            if (!this.f94778k) {
                if (i13 > 0) {
                    this.f94775h.m90621a(bArrM90119f, iM90120g, iM92073e);
                }
                if (this.f94775h.m90622b(i12, i13 < 0 ? -i13 : 0)) {
                    Pair<C1072a, Long> pairM90620b = m90620b(this.f94775h, (String) C18598a.m90016e(this.f94768a), this.f94771d);
                    this.f94769b.mo72592a((C1072a) pairM90620b.first);
                    this.f94779l = ((Long) pairM90620b.second).longValue();
                    this.f94778k = true;
                }
            }
            C18686w c18686w = this.f94773f;
            if (c18686w != null) {
                if (i13 > 0) {
                    c18686w.m90700a(bArrM90119f, iM90120g, iM92073e);
                    i10 = 0;
                } else {
                    i10 = -i13;
                }
                if (this.f94773f.m90701b(i10)) {
                    C18686w c18686w2 = this.f94773f;
                    ((C18615i0) C18643w0.m90423h(this.f94772e)).m90109Y(this.f94773f.f94977d, C18949g.m92068L(c18686w2.f94977d, c18686w2.f94978e));
                    ((C18678o0) C18643w0.m90423h(this.f94770c)).m90633b(this.f94782o, this.f94772e);
                }
                if (i12 == 178 && c18615i0.m90119f()[iM92073e + 2] == 1) {
                    this.f94773f.m90704e(i12);
                }
            }
            if (i12 == 0 || i12 == 179) {
                int i14 = iM90121j - iM92073e;
                if (this.f94784q && this.f94778k) {
                    long j10 = this.f94782o;
                    if (j10 != -9223372036854775807L) {
                        this.f94769b.mo72593b(j10, this.f94783p ? 1 : 0, ((int) (this.f94776i - this.f94781n)) - i14, i14, null);
                    }
                }
                if (!this.f94777j || this.f94784q) {
                    this.f94781n = this.f94776i - ((long) i14);
                    long j11 = this.f94780m;
                    if (j11 == -9223372036854775807L) {
                        long j12 = this.f94782o;
                        j11 = j12 != -9223372036854775807L ? j12 + this.f94779l : -9223372036854775807L;
                    }
                    this.f94782o = j11;
                    this.f94783p = false;
                    this.f94780m = -9223372036854775807L;
                    z10 = true;
                    this.f94777j = true;
                } else {
                    z10 = true;
                }
                this.f94784q = i12 == 0 ? z10 : false;
            } else {
                if (i12 == 184) {
                    this.f94783p = true;
                }
                iM90121j = iM90121j;
            }
            iM90121j = iM90121j;
            iM90120g = i11;
        }
        if (!this.f94778k) {
            this.f94775h.m90621a(bArrM90119f, iM90120g, iM90121j);
        }
        C18686w c18686w3 = this.f94773f;
        if (c18686w3 != null) {
            c18686w3.m90700a(bArrM90119f, iM90120g, iM90121j);
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        this.f94780m = j10;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
        C18598a.m90020i(this.f94769b);
        if (z10) {
            boolean z11 = this.f94783p;
            this.f94769b.mo72593b(this.f94782o, z11 ? 1 : 0, (int) (this.f94776i - this.f94781n), 0, null);
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        dVar.m90612a();
        this.f94768a = dVar.m90613b();
        this.f94769b = interfaceC15893r.mo72503l(dVar.m90614c(), 2);
        C18678o0 c18678o0 = this.f94770c;
        if (c18678o0 != null) {
            c18678o0.m90634c(interfaceC15893r, dVar);
        }
    }

    public C18675n(String str) {
        this(null, str);
    }
}
