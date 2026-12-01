package p368hc;

import com.umeng.analytics.pro.C11759a0;
import p456ld.C15678a;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p456ld.C15697j0;
import p456ld.C15710s;
import p640tb.C18798j2;
import p754yb.InterfaceC20591j;

/* JADX INFO: renamed from: hc.w */
/* JADX INFO: loaded from: classes3.dex */
public final class C14237w implements InterfaceC14221i0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14227m f78682a;

    /* JADX INFO: renamed from: b */
    public final C15679a0 f78683b = new C15679a0(new byte[10]);

    /* JADX INFO: renamed from: c */
    public int f78684c = 0;

    /* JADX INFO: renamed from: d */
    public int f78685d;

    /* JADX INFO: renamed from: e */
    public C15697j0 f78686e;

    /* JADX INFO: renamed from: f */
    public boolean f78687f;

    /* JADX INFO: renamed from: g */
    public boolean f78688g;

    /* JADX INFO: renamed from: h */
    public boolean f78689h;

    /* JADX INFO: renamed from: i */
    public int f78690i;

    /* JADX INFO: renamed from: j */
    public int f78691j;

    /* JADX INFO: renamed from: k */
    public boolean f78692k;

    /* JADX INFO: renamed from: l */
    public long f78693l;

    public C14237w(InterfaceC14227m interfaceC14227m) {
        this.f78682a = interfaceC14227m;
    }

    @Override // p368hc.InterfaceC14221i0
    /* JADX INFO: renamed from: a */
    public final void mo74715a() {
        this.f78684c = 0;
        this.f78685d = 0;
        this.f78689h = false;
        this.f78682a.mo74707a();
    }

    @Override // p368hc.InterfaceC14221i0
    /* JADX INFO: renamed from: b */
    public void mo74716b(C15697j0 c15697j0, InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        this.f78686e = c15697j0;
        this.f78682a.mo74712f(interfaceC20591j, dVar);
    }

    @Override // p368hc.InterfaceC14221i0
    /* JADX INFO: renamed from: c */
    public final void mo74717c(C15681b0 c15681b0, int i10) throws C18798j2 {
        C15678a.m80396h(this.f78686e);
        if ((i10 & 1) != 0) {
            int i11 = this.f78684c;
            if (i11 != 0 && i11 != 1) {
                if (i11 == 2) {
                    C15710s.m80717i("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i11 != 3) {
                        C11759a0.m64510a();
                        return;
                    }
                    int i12 = this.f78691j;
                    if (i12 != -1) {
                        StringBuilder sb2 = new StringBuilder(59);
                        sb2.append("Unexpected start indicator: expected ");
                        sb2.append(i12);
                        sb2.append(" more bytes");
                        C15710s.m80717i("PesReader", sb2.toString());
                    }
                    this.f78682a.mo74711e();
                }
            }
            m74865g(1);
        }
        while (c15681b0.m80436a() > 0) {
            int i13 = this.f78684c;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 == 2) {
                        if (m74862d(c15681b0, this.f78683b.f83766a, Math.min(10, this.f78690i)) && m74862d(c15681b0, null, this.f78690i)) {
                            m74864f();
                            i10 |= this.f78692k ? 4 : 0;
                            this.f78682a.mo74710d(this.f78693l, i10);
                            m74865g(3);
                        }
                    } else {
                        if (i13 != 3) {
                            C11759a0.m64510a();
                            return;
                        }
                        int iM80436a = c15681b0.m80436a();
                        int i14 = this.f78691j;
                        int i15 = i14 != -1 ? iM80436a - i14 : 0;
                        if (i15 > 0) {
                            iM80436a -= i15;
                            c15681b0.m80433O(c15681b0.m80440e() + iM80436a);
                        }
                        this.f78682a.mo74709c(c15681b0);
                        int i16 = this.f78691j;
                        if (i16 != -1) {
                            int i17 = i16 - iM80436a;
                            this.f78691j = i17;
                            if (i17 == 0) {
                                this.f78682a.mo74711e();
                                m74865g(1);
                            }
                        }
                    }
                } else if (m74862d(c15681b0, this.f78683b.f83766a, 9)) {
                    m74865g(m74863e() ? 2 : 0);
                }
            } else {
                c15681b0.m80435Q(c15681b0.m80436a());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m74862d(C15681b0 c15681b0, byte[] bArr, int i10) {
        int iMin = Math.min(c15681b0.m80436a(), i10 - this.f78685d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            c15681b0.m80435Q(iMin);
        } else {
            c15681b0.m80445j(bArr, this.f78685d, iMin);
        }
        int i11 = this.f78685d + iMin;
        this.f78685d = i11;
        return i11 == i10;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m74863e() {
        this.f78683b.m80413p(0);
        int iM80405h = this.f78683b.m80405h(24);
        if (iM80405h != 1) {
            StringBuilder sb2 = new StringBuilder(41);
            sb2.append("Unexpected start code prefix: ");
            sb2.append(iM80405h);
            C15710s.m80717i("PesReader", sb2.toString());
            this.f78691j = -1;
            return false;
        }
        this.f78683b.m80415r(8);
        int iM80405h2 = this.f78683b.m80405h(16);
        this.f78683b.m80415r(5);
        this.f78692k = this.f78683b.m80404g();
        this.f78683b.m80415r(2);
        this.f78687f = this.f78683b.m80404g();
        this.f78688g = this.f78683b.m80404g();
        this.f78683b.m80415r(6);
        int iM80405h3 = this.f78683b.m80405h(8);
        this.f78690i = iM80405h3;
        if (iM80405h2 == 0) {
            this.f78691j = -1;
        } else {
            int i10 = (iM80405h2 - 3) - iM80405h3;
            this.f78691j = i10;
            if (i10 < 0) {
                StringBuilder sb3 = new StringBuilder(47);
                sb3.append("Found negative packet payload size: ");
                sb3.append(i10);
                C15710s.m80717i("PesReader", sb3.toString());
                this.f78691j = -1;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m74864f() {
        this.f78683b.m80413p(0);
        this.f78693l = -9223372036854775807L;
        if (this.f78687f) {
            this.f78683b.m80415r(4);
            long jM80405h = ((long) this.f78683b.m80405h(3)) << 30;
            this.f78683b.m80415r(1);
            long jM80405h2 = jM80405h | ((long) (this.f78683b.m80405h(15) << 15));
            this.f78683b.m80415r(1);
            long jM80405h3 = jM80405h2 | ((long) this.f78683b.m80405h(15));
            this.f78683b.m80415r(1);
            if (!this.f78689h && this.f78688g) {
                this.f78683b.m80415r(4);
                long jM80405h4 = ((long) this.f78683b.m80405h(3)) << 30;
                this.f78683b.m80415r(1);
                long jM80405h5 = jM80405h4 | ((long) (this.f78683b.m80405h(15) << 15));
                this.f78683b.m80415r(1);
                long jM80405h6 = jM80405h5 | ((long) this.f78683b.m80405h(15));
                this.f78683b.m80415r(1);
                this.f78686e.m80554b(jM80405h6);
                this.f78689h = true;
            }
            this.f78693l = this.f78686e.m80554b(jM80405h3);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m74865g(int i10) {
        this.f78684c = i10;
        this.f78685d = 0;
    }
}
