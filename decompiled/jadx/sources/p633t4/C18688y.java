package p633t4;

import com.umeng.analytics.pro.C11759a0;
import p472m3.InterfaceC15893r;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18627o0;
import p631t2.C18642w;

/* JADX INFO: renamed from: t4.y */
/* JADX INFO: loaded from: classes.dex */
public final class C18688y implements InterfaceC18672l0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18673m f94982a;

    /* JADX INFO: renamed from: b */
    public final C18613h0 f94983b = new C18613h0(new byte[10]);

    /* JADX INFO: renamed from: c */
    public int f94984c = 0;

    /* JADX INFO: renamed from: d */
    public int f94985d;

    /* JADX INFO: renamed from: e */
    public C18627o0 f94986e;

    /* JADX INFO: renamed from: f */
    public boolean f94987f;

    /* JADX INFO: renamed from: g */
    public boolean f94988g;

    /* JADX INFO: renamed from: h */
    public boolean f94989h;

    /* JADX INFO: renamed from: i */
    public int f94990i;

    /* JADX INFO: renamed from: j */
    public int f94991j;

    /* JADX INFO: renamed from: k */
    public boolean f94992k;

    /* JADX INFO: renamed from: l */
    public long f94993l;

    public C18688y(InterfaceC18673m interfaceC18673m) {
        this.f94982a = interfaceC18673m;
    }

    @Override // p633t4.InterfaceC18672l0
    /* JADX INFO: renamed from: a */
    public void mo90530a() {
        this.f94984c = 0;
        this.f94985d = 0;
        this.f94989h = false;
        this.f94982a.mo90513a();
    }

    @Override // p633t4.InterfaceC18672l0
    /* JADX INFO: renamed from: b */
    public void mo90531b(C18627o0 c18627o0, InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        this.f94986e = c18627o0;
        this.f94982a.mo90518f(interfaceC15893r, dVar);
    }

    @Override // p633t4.InterfaceC18672l0
    /* JADX INFO: renamed from: c */
    public void mo90532c(C18615i0 c18615i0, int i10) throws C17555d0 {
        C18598a.m90020i(this.f94986e);
        if ((i10 & 1) != 0) {
            int i11 = this.f94984c;
            if (i11 != 0 && i11 != 1) {
                if (i11 == 2) {
                    C18642w.m90344i("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i11 != 3) {
                        C11759a0.m64510a();
                        return;
                    }
                    if (this.f94991j != -1) {
                        C18642w.m90344i("PesReader", "Unexpected start indicator: expected " + this.f94991j + " more bytes");
                    }
                    this.f94982a.mo90517e(c18615i0.m90121j() == 0);
                }
            }
            m90710h(1);
        }
        while (c18615i0.m90111a() > 0) {
            int i12 = this.f94984c;
            if (i12 == 0) {
                c18615i0.m90114b0(c18615i0.m90111a());
            } else if (i12 != 1) {
                if (i12 == 2) {
                    if (m90707e(c18615i0, this.f94983b.f94447a, Math.min(10, this.f94990i)) && m90707e(c18615i0, null, this.f94990i)) {
                        m90709g();
                        i10 |= this.f94992k ? 4 : 0;
                        this.f94982a.mo90516d(this.f94993l, i10);
                        m90710h(3);
                    }
                } else {
                    if (i12 != 3) {
                        C11759a0.m64510a();
                        return;
                    }
                    int iM90111a = c18615i0.m90111a();
                    int i13 = this.f94991j;
                    int i14 = i13 == -1 ? 0 : iM90111a - i13;
                    if (i14 > 0) {
                        iM90111a -= i14;
                        c18615i0.m90110Z(c18615i0.m90120g() + iM90111a);
                    }
                    this.f94982a.mo90515c(c18615i0);
                    int i15 = this.f94991j;
                    if (i15 != -1) {
                        int i16 = i15 - iM90111a;
                        this.f94991j = i16;
                        if (i16 == 0) {
                            this.f94982a.mo90517e(false);
                            m90710h(1);
                        }
                    }
                }
            } else if (m90707e(c18615i0, this.f94983b.f94447a, 9)) {
                m90710h(m90708f() ? 2 : 0);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m90706d(boolean z10) {
        return this.f94984c == 3 && this.f94991j == -1 && !(z10 && (this.f94982a instanceof C18675n)) && (!z10 || m90708f());
    }

    /* JADX INFO: renamed from: e */
    public final boolean m90707e(C18615i0 c18615i0, byte[] bArr, int i10) {
        int iMin = Math.min(c18615i0.m90111a(), i10 - this.f94985d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            c18615i0.m90114b0(iMin);
        } else {
            c18615i0.m90128q(bArr, this.f94985d, iMin);
        }
        int i11 = this.f94985d + iMin;
        this.f94985d = i11;
        return i11 == i10;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m90708f() {
        this.f94983b.m90073p(0);
        int iM90065h = this.f94983b.m90065h(24);
        if (iM90065h != 1) {
            C18642w.m90344i("PesReader", "Unexpected start code prefix: " + iM90065h);
            this.f94991j = -1;
            return false;
        }
        this.f94983b.m90075r(8);
        int iM90065h2 = this.f94983b.m90065h(16);
        this.f94983b.m90075r(5);
        this.f94992k = this.f94983b.m90064g();
        this.f94983b.m90075r(2);
        this.f94987f = this.f94983b.m90064g();
        this.f94988g = this.f94983b.m90064g();
        this.f94983b.m90075r(6);
        int iM90065h3 = this.f94983b.m90065h(8);
        this.f94990i = iM90065h3;
        if (iM90065h2 == 0) {
            this.f94991j = -1;
        } else {
            int i10 = (iM90065h2 - 3) - iM90065h3;
            this.f94991j = i10;
            if (i10 < 0) {
                C18642w.m90344i("PesReader", "Found negative packet payload size: " + this.f94991j);
                this.f94991j = -1;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m90709g() {
        this.f94983b.m90073p(0);
        this.f94993l = -9223372036854775807L;
        if (this.f94987f) {
            this.f94983b.m90075r(4);
            long jM90065h = ((long) this.f94983b.m90065h(3)) << 30;
            this.f94983b.m90075r(1);
            long jM90065h2 = jM90065h | ((long) (this.f94983b.m90065h(15) << 15));
            this.f94983b.m90075r(1);
            long jM90065h3 = jM90065h2 | ((long) this.f94983b.m90065h(15));
            this.f94983b.m90075r(1);
            if (!this.f94989h && this.f94988g) {
                this.f94983b.m90075r(4);
                long jM90065h4 = ((long) this.f94983b.m90065h(3)) << 30;
                this.f94983b.m90075r(1);
                long jM90065h5 = jM90065h4 | ((long) (this.f94983b.m90065h(15) << 15));
                this.f94983b.m90075r(1);
                long jM90065h6 = jM90065h5 | ((long) this.f94983b.m90065h(15));
                this.f94983b.m90075r(1);
                this.f94986e.m90226b(jM90065h6);
                this.f94989h = true;
            }
            this.f94993l = this.f94986e.m90226b(jM90065h3);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m90710h(int i10) {
        this.f94984c = i10;
        this.f94985d = 0;
    }
}
