package p368hc;

import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11759a0;
import java.util.Arrays;
import java.util.Collections;
import p456ld.C15678a;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15715x;
import p640tb.C18822o1;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.o */
/* JADX INFO: loaded from: classes3.dex */
public final class C14229o implements InterfaceC14227m {

    /* JADX INFO: renamed from: l */
    public static final float[] f78533l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a */
    public final C14225k0 f78534a;

    /* JADX INFO: renamed from: b */
    public final C15681b0 f78535b;

    /* JADX INFO: renamed from: e */
    public final C14235u f78538e;

    /* JADX INFO: renamed from: f */
    public b f78539f;

    /* JADX INFO: renamed from: g */
    public long f78540g;

    /* JADX INFO: renamed from: h */
    public String f78541h;

    /* JADX INFO: renamed from: i */
    public InterfaceC20606y f78542i;

    /* JADX INFO: renamed from: j */
    public boolean f78543j;

    /* JADX INFO: renamed from: c */
    public final boolean[] f78536c = new boolean[4];

    /* JADX INFO: renamed from: d */
    public final a f78537d = new a(128);

    /* JADX INFO: renamed from: k */
    public long f78544k = -9223372036854775807L;

    /* JADX INFO: renamed from: hc.o$a */
    public static final class a {

        /* JADX INFO: renamed from: f */
        public static final byte[] f78545f = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        public boolean f78546a;

        /* JADX INFO: renamed from: b */
        public int f78547b;

        /* JADX INFO: renamed from: c */
        public int f78548c;

        /* JADX INFO: renamed from: d */
        public int f78549d;

        /* JADX INFO: renamed from: e */
        public byte[] f78550e;

        public a(int i10) {
            this.f78550e = new byte[i10];
        }

        /* JADX INFO: renamed from: a */
        public void m74806a(byte[] bArr, int i10, int i11) {
            if (this.f78546a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f78550e;
                int length = bArr2.length;
                int i13 = this.f78548c;
                if (length < i13 + i12) {
                    this.f78550e = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f78550e, this.f78548c, i12);
                this.f78548c += i12;
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m74807b(int i10, int i11) {
            int i12 = this.f78547b;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                C11759a0.m64510a();
                                return false;
                            }
                            if (i10 == 179 || i10 == 181) {
                                this.f78548c -= i11;
                                this.f78546a = false;
                                return true;
                            }
                        } else if ((i10 & 240) != 32) {
                            C15710s.m80717i("H263Reader", "Unexpected start code value");
                            m74808c();
                        } else {
                            this.f78549d = this.f78548c;
                            this.f78547b = 4;
                        }
                    } else if (i10 > 31) {
                        C15710s.m80717i("H263Reader", "Unexpected start code value");
                        m74808c();
                    } else {
                        this.f78547b = 3;
                    }
                } else if (i10 != 181) {
                    C15710s.m80717i("H263Reader", "Unexpected start code value");
                    m74808c();
                } else {
                    this.f78547b = 2;
                }
            } else if (i10 == 176) {
                this.f78547b = 1;
                this.f78546a = true;
            }
            byte[] bArr = f78545f;
            m74806a(bArr, 0, bArr.length);
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m74808c() {
            this.f78546a = false;
            this.f78548c = 0;
            this.f78547b = 0;
        }
    }

    /* JADX INFO: renamed from: hc.o$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC20606y f78551a;

        /* JADX INFO: renamed from: b */
        public boolean f78552b;

        /* JADX INFO: renamed from: c */
        public boolean f78553c;

        /* JADX INFO: renamed from: d */
        public boolean f78554d;

        /* JADX INFO: renamed from: e */
        public int f78555e;

        /* JADX INFO: renamed from: f */
        public int f78556f;

        /* JADX INFO: renamed from: g */
        public long f78557g;

        /* JADX INFO: renamed from: h */
        public long f78558h;

        public b(InterfaceC20606y interfaceC20606y) {
            this.f78551a = interfaceC20606y;
        }

        /* JADX INFO: renamed from: a */
        public void m74809a(byte[] bArr, int i10, int i11) {
            if (this.f78553c) {
                int i12 = this.f78556f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f78556f = i12 + (i11 - i10);
                } else {
                    this.f78554d = ((bArr[i13] & CommandCode.COMMAND_REQ_UPDATE) >> 6) == 0;
                    this.f78553c = false;
                }
            }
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
        /* JADX INFO: renamed from: b */
        public void m74810b(long j10, int i10, boolean z10) {
            if (this.f78555e == 182 && z10 && this.f78552b) {
                long j11 = this.f78558h;
                if (j11 != -9223372036854775807L) {
                    this.f78551a.mo88146b(j11, this.f78554d ? 1 : 0, (int) (j10 - this.f78557g), i10, null);
                }
            }
            if (this.f78555e != 179) {
                this.f78557g = j10;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m74811c(int i10, long j10) {
            this.f78555e = i10;
            this.f78554d = false;
            this.f78552b = i10 == 182 || i10 == 179;
            this.f78553c = i10 == 182;
            this.f78556f = 0;
            this.f78558h = j10;
        }

        /* JADX INFO: renamed from: d */
        public void m74812d() {
            this.f78552b = false;
            this.f78553c = false;
            this.f78554d = false;
            this.f78555e = -1;
        }
    }

    public C14229o(C14225k0 c14225k0) {
        this.f78534a = c14225k0;
        if (c14225k0 != null) {
            this.f78538e = new C14235u(178, 128);
            this.f78535b = new C15681b0();
        } else {
            this.f78538e = null;
            this.f78535b = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C18822o1 m74805b(a aVar, int i10, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f78550e, aVar.f78548c);
        C15679a0 c15679a0 = new C15679a0(bArrCopyOf);
        c15679a0.m80416s(i10);
        c15679a0.m80416s(4);
        c15679a0.m80414q();
        c15679a0.m80415r(8);
        if (c15679a0.m80404g()) {
            c15679a0.m80415r(4);
            c15679a0.m80415r(3);
        }
        int iM80405h = c15679a0.m80405h(4);
        float f10 = 1.0f;
        if (iM80405h == 15) {
            int iM80405h2 = c15679a0.m80405h(8);
            int iM80405h3 = c15679a0.m80405h(8);
            if (iM80405h3 == 0) {
                C15710s.m80717i("H263Reader", "Invalid aspect ratio");
            } else {
                f10 = iM80405h2 / iM80405h3;
            }
        } else {
            float[] fArr = f78533l;
            if (iM80405h < fArr.length) {
                f10 = fArr[iM80405h];
            } else {
                C15710s.m80717i("H263Reader", "Invalid aspect ratio");
            }
        }
        if (c15679a0.m80404g()) {
            c15679a0.m80415r(2);
            c15679a0.m80415r(1);
            if (c15679a0.m80404g()) {
                c15679a0.m80415r(15);
                c15679a0.m80414q();
                c15679a0.m80415r(15);
                c15679a0.m80414q();
                c15679a0.m80415r(15);
                c15679a0.m80414q();
                c15679a0.m80415r(3);
                c15679a0.m80415r(11);
                c15679a0.m80414q();
                c15679a0.m80415r(15);
                c15679a0.m80414q();
            }
        }
        if (c15679a0.m80405h(2) != 0) {
            C15710s.m80717i("H263Reader", "Unhandled video object layer shape");
        }
        c15679a0.m80414q();
        int iM80405h4 = c15679a0.m80405h(16);
        c15679a0.m80414q();
        if (c15679a0.m80404g()) {
            if (iM80405h4 == 0) {
                C15710s.m80717i("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i11 = 0;
                for (int i12 = iM80405h4 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                c15679a0.m80415r(i11);
            }
        }
        c15679a0.m80414q();
        int iM80405h5 = c15679a0.m80405h(13);
        c15679a0.m80414q();
        int iM80405h6 = c15679a0.m80405h(13);
        c15679a0.m80414q();
        c15679a0.m80414q();
        return new C18822o1.b().m91462S(str).m91474e0("video/mp4v-es").m91479j0(iM80405h5).m91460Q(iM80405h6).m91470a0(f10).m91463T(Collections.singletonList(bArrCopyOf)).m91448E();
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: a */
    public void mo74707a() {
        C15715x.m80745a(this.f78536c);
        this.f78537d.m74808c();
        b bVar = this.f78539f;
        if (bVar != null) {
            bVar.m74812d();
        }
        C14235u c14235u = this.f78538e;
        if (c14235u != null) {
            c14235u.m74859d();
        }
        this.f78540g = 0L;
        this.f78544k = -9223372036854775807L;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: c */
    public void mo74709c(C15681b0 c15681b0) {
        C15678a.m80396h(this.f78539f);
        C15678a.m80396h(this.f78542i);
        int iM80440e = c15681b0.m80440e();
        int iM80441f = c15681b0.m80441f();
        byte[] bArrM80439d = c15681b0.m80439d();
        this.f78540g += (long) c15681b0.m80436a();
        this.f78542i.m97150a(c15681b0, c15681b0.m80436a());
        while (true) {
            int iM80747c = C15715x.m80747c(bArrM80439d, iM80440e, iM80441f, this.f78536c);
            if (iM80747c == iM80441f) {
                break;
            }
            int i10 = iM80747c + 3;
            int i11 = c15681b0.m80439d()[i10] & 255;
            int i12 = iM80747c - iM80440e;
            int i13 = 0;
            if (!this.f78543j) {
                if (i12 > 0) {
                    this.f78537d.m74806a(bArrM80439d, iM80440e, iM80747c);
                }
                if (this.f78537d.m74807b(i11, i12 < 0 ? -i12 : 0)) {
                    InterfaceC20606y interfaceC20606y = this.f78542i;
                    a aVar = this.f78537d;
                    interfaceC20606y.mo88149e(m74805b(aVar, aVar.f78549d, (String) C15678a.m80393e(this.f78541h)));
                    this.f78543j = true;
                }
            }
            this.f78539f.m74809a(bArrM80439d, iM80440e, iM80747c);
            C14235u c14235u = this.f78538e;
            if (c14235u != null) {
                if (i12 > 0) {
                    c14235u.m74856a(bArrM80439d, iM80440e, iM80747c);
                } else {
                    i13 = -i12;
                }
                if (this.f78538e.m74857b(i13)) {
                    C14235u c14235u2 = this.f78538e;
                    ((C15681b0) C15703m0.m80634j(this.f78535b)).m80432N(this.f78538e.f78677d, C15715x.m80761q(c14235u2.f78677d, c14235u2.f78678e));
                    ((C14225k0) C15703m0.m80634j(this.f78534a)).m74798a(this.f78544k, this.f78535b);
                }
                if (i11 == 178 && c15681b0.m80439d()[iM80747c + 2] == 1) {
                    this.f78538e.m74860e(i11);
                }
            }
            int i14 = iM80441f - iM80747c;
            this.f78539f.m74810b(this.f78540g - ((long) i14), i14, this.f78543j);
            this.f78539f.m74811c(i11, this.f78544k);
            iM80440e = i10;
        }
        if (!this.f78543j) {
            this.f78537d.m74806a(bArrM80439d, iM80440e, iM80441f);
        }
        this.f78539f.m74809a(bArrM80439d, iM80440e, iM80441f);
        C14235u c14235u3 = this.f78538e;
        if (c14235u3 != null) {
            c14235u3.m74856a(bArrM80439d, iM80440e, iM80441f);
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: d */
    public void mo74710d(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f78544k = j10;
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: e */
    public void mo74711e() {
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: f */
    public void mo74712f(InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        dVar.m74783a();
        this.f78541h = dVar.m74784b();
        InterfaceC20606y interfaceC20606yMo9215l = interfaceC20591j.mo9215l(dVar.m74785c(), 2);
        this.f78542i = interfaceC20606yMo9215l;
        this.f78539f = new b(interfaceC20606yMo9215l);
        C14225k0 c14225k0 = this.f78534a;
        if (c14225k0 != null) {
            c14225k0.m74799b(interfaceC20591j, dVar);
        }
    }
}
