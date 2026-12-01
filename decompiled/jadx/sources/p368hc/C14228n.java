package p368hc;

import android.util.Pair;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.Arrays;
import java.util.Collections;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15715x;
import p640tb.C18822o1;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C14228n implements InterfaceC14227m {

    /* JADX INFO: renamed from: q */
    public static final double[] f78511q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a */
    public String f78512a;

    /* JADX INFO: renamed from: b */
    public InterfaceC20606y f78513b;

    /* JADX INFO: renamed from: c */
    public final C14225k0 f78514c;

    /* JADX INFO: renamed from: d */
    public final C15681b0 f78515d;

    /* JADX INFO: renamed from: e */
    public final C14235u f78516e;

    /* JADX INFO: renamed from: f */
    public final boolean[] f78517f;

    /* JADX INFO: renamed from: g */
    public final a f78518g;

    /* JADX INFO: renamed from: h */
    public long f78519h;

    /* JADX INFO: renamed from: i */
    public boolean f78520i;

    /* JADX INFO: renamed from: j */
    public boolean f78521j;

    /* JADX INFO: renamed from: k */
    public long f78522k;

    /* JADX INFO: renamed from: l */
    public long f78523l;

    /* JADX INFO: renamed from: m */
    public long f78524m;

    /* JADX INFO: renamed from: n */
    public long f78525n;

    /* JADX INFO: renamed from: o */
    public boolean f78526o;

    /* JADX INFO: renamed from: p */
    public boolean f78527p;

    /* JADX INFO: renamed from: hc.n$a */
    public static final class a {

        /* JADX INFO: renamed from: e */
        public static final byte[] f78528e = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        public boolean f78529a;

        /* JADX INFO: renamed from: b */
        public int f78530b;

        /* JADX INFO: renamed from: c */
        public int f78531c;

        /* JADX INFO: renamed from: d */
        public byte[] f78532d;

        public a(int i10) {
            this.f78532d = new byte[i10];
        }

        /* JADX INFO: renamed from: a */
        public void m74802a(byte[] bArr, int i10, int i11) {
            if (this.f78529a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f78532d;
                int length = bArr2.length;
                int i13 = this.f78530b;
                if (length < i13 + i12) {
                    this.f78532d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f78532d, this.f78530b, i12);
                this.f78530b += i12;
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m74803b(int i10, int i11) {
            if (this.f78529a) {
                int i12 = this.f78530b - i11;
                this.f78530b = i12;
                if (this.f78531c != 0 || i10 != 181) {
                    this.f78529a = false;
                    return true;
                }
                this.f78531c = i12;
            } else if (i10 == 179) {
                this.f78529a = true;
            }
            byte[] bArr = f78528e;
            m74802a(bArr, 0, bArr.length);
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m74804c() {
            this.f78529a = false;
            this.f78530b = 0;
            this.f78531c = 0;
        }
    }

    public C14228n(C14225k0 c14225k0) {
        this.f78514c = c14225k0;
        this.f78517f = new boolean[4];
        this.f78518g = new a(128);
        if (c14225k0 != null) {
            this.f78516e = new C14235u(178, 128);
            this.f78515d = new C15681b0();
        } else {
            this.f78516e = null;
            this.f78515d = null;
        }
        this.f78523l = -9223372036854775807L;
        this.f78525n = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    /* JADX INFO: renamed from: b */
    public static Pair<C18822o1, Long> m74801b(a aVar, String str) {
        float f10;
        int i10;
        float f11;
        int i11;
        long j10;
        double[] dArr;
        double d10;
        int i12;
        int i13;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f78532d, aVar.f78530b);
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
                C18822o1 c18822o1M91448E = new C18822o1.b().m91462S(str).m91474e0("video/mpeg2").m91479j0(i15).m91460Q(i16).m91470a0(f11).m91463T(Collections.singletonList(bArrCopyOf)).m91448E();
                i11 = (bArrCopyOf[7] & 15) - 1;
                if (i11 >= 0) {
                    dArr = f78511q;
                    if (i11 < dArr.length) {
                        d10 = dArr[i11];
                        byte b11 = bArrCopyOf[aVar.f78531c + 9];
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
                return Pair.create(c18822o1M91448E, Long.valueOf(j10));
            }
            f10 = i16 * 16;
            i10 = i15 * 9;
        }
        f11 = f10 / i10;
        C18822o1 c18822o1M91448E2 = new C18822o1.b().m91462S(str).m91474e0("video/mpeg2").m91479j0(i15).m91460Q(i16).m91470a0(f11).m91463T(Collections.singletonList(bArrCopyOf)).m91448E();
        i11 = (bArrCopyOf[7] & 15) - 1;
        if (i11 >= 0) {
            dArr = f78511q;
            if (i11 < dArr.length) {
                d10 = dArr[i11];
                byte b12 = bArrCopyOf[aVar.f78531c + 9];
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
        return Pair.create(c18822o1M91448E2, Long.valueOf(j10));
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: a */
    public void mo74707a() {
        C15715x.m80745a(this.f78517f);
        this.f78518g.m74804c();
        C14235u c14235u = this.f78516e;
        if (c14235u != null) {
            c14235u.m74859d();
        }
        this.f78519h = 0L;
        this.f78520i = false;
        this.f78523l = -9223372036854775807L;
        this.f78525n = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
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
    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: c */
    public void mo74709c(C15681b0 c15681b0) {
        boolean z10;
        int i10;
        C15678a.m80396h(this.f78513b);
        int iM80440e = c15681b0.m80440e();
        int iM80441f = c15681b0.m80441f();
        byte[] bArrM80439d = c15681b0.m80439d();
        this.f78519h += (long) c15681b0.m80436a();
        this.f78513b.m97150a(c15681b0, c15681b0.m80436a());
        while (true) {
            int iM80747c = C15715x.m80747c(bArrM80439d, iM80440e, iM80441f, this.f78517f);
            if (iM80747c == iM80441f) {
                break;
            }
            int i11 = iM80747c + 3;
            int i12 = c15681b0.m80439d()[i11] & 255;
            int i13 = iM80747c - iM80440e;
            if (!this.f78521j) {
                if (i13 > 0) {
                    this.f78518g.m74802a(bArrM80439d, iM80440e, iM80747c);
                }
                if (this.f78518g.m74803b(i12, i13 < 0 ? -i13 : 0)) {
                    Pair<C18822o1, Long> pairM74801b = m74801b(this.f78518g, (String) C15678a.m80393e(this.f78512a));
                    this.f78513b.mo88149e((C18822o1) pairM74801b.first);
                    this.f78522k = ((Long) pairM74801b.second).longValue();
                    this.f78521j = true;
                }
            }
            C14235u c14235u = this.f78516e;
            if (c14235u != null) {
                if (i13 > 0) {
                    c14235u.m74856a(bArrM80439d, iM80440e, iM80747c);
                    i10 = 0;
                } else {
                    i10 = -i13;
                }
                if (this.f78516e.m74857b(i10)) {
                    C14235u c14235u2 = this.f78516e;
                    ((C15681b0) C15703m0.m80634j(this.f78515d)).m80432N(this.f78516e.f78677d, C15715x.m80761q(c14235u2.f78677d, c14235u2.f78678e));
                    ((C14225k0) C15703m0.m80634j(this.f78514c)).m74798a(this.f78525n, this.f78515d);
                }
                if (i12 == 178 && c15681b0.m80439d()[iM80747c + 2] == 1) {
                    this.f78516e.m74860e(i12);
                }
            }
            if (i12 == 0 || i12 == 179) {
                int i14 = iM80441f - iM80747c;
                if (this.f78527p && this.f78521j) {
                    long j10 = this.f78525n;
                    if (j10 != -9223372036854775807L) {
                        this.f78513b.mo88146b(j10, this.f78526o ? 1 : 0, ((int) (this.f78519h - this.f78524m)) - i14, i14, null);
                    }
                }
                if (!this.f78520i || this.f78527p) {
                    this.f78524m = this.f78519h - ((long) i14);
                    long j11 = this.f78523l;
                    if (j11 == -9223372036854775807L) {
                        long j12 = this.f78525n;
                        j11 = j12 != -9223372036854775807L ? j12 + this.f78522k : -9223372036854775807L;
                    }
                    this.f78525n = j11;
                    this.f78526o = false;
                    this.f78523l = -9223372036854775807L;
                    z10 = true;
                    this.f78520i = true;
                } else {
                    z10 = true;
                }
                this.f78527p = i12 == 0 ? z10 : false;
            } else {
                if (i12 == 184) {
                    this.f78526o = true;
                }
                iM80441f = iM80441f;
            }
            iM80441f = iM80441f;
            iM80440e = i11;
        }
        if (!this.f78521j) {
            this.f78518g.m74802a(bArrM80439d, iM80440e, iM80441f);
        }
        C14235u c14235u3 = this.f78516e;
        if (c14235u3 != null) {
            c14235u3.m74856a(bArrM80439d, iM80440e, iM80441f);
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: d */
    public void mo74710d(long j10, int i10) {
        this.f78523l = j10;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: e */
    public void mo74711e() {
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: f */
    public void mo74712f(InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        dVar.m74783a();
        this.f78512a = dVar.m74784b();
        this.f78513b = interfaceC20591j.mo9215l(dVar.m74785c(), 2);
        C14225k0 c14225k0 = this.f78514c;
        if (c14225k0 != null) {
            c14225k0.m74799b(interfaceC20591j, dVar);
        }
    }

    public C14228n() {
        this(null);
    }
}
