package p633t4;

import p472m3.InterfaceC15893r;
import p631t2.C18615i0;
import p631t2.C18627o0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: t4.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18658e0 implements InterfaceC18672l0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18656d0 f94623a;

    /* JADX INFO: renamed from: b */
    public final C18615i0 f94624b = new C18615i0(32);

    /* JADX INFO: renamed from: c */
    public int f94625c;

    /* JADX INFO: renamed from: d */
    public int f94626d;

    /* JADX INFO: renamed from: e */
    public boolean f94627e;

    /* JADX INFO: renamed from: f */
    public boolean f94628f;

    public C18658e0(InterfaceC18656d0 interfaceC18656d0) {
        this.f94623a = interfaceC18656d0;
    }

    @Override // p633t4.InterfaceC18672l0
    /* JADX INFO: renamed from: a */
    public void mo90530a() {
        this.f94628f = true;
    }

    @Override // p633t4.InterfaceC18672l0
    /* JADX INFO: renamed from: b */
    public void mo90531b(C18627o0 c18627o0, InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        this.f94623a.mo90527b(c18627o0, interfaceC15893r, dVar);
        this.f94628f = true;
    }

    @Override // p633t4.InterfaceC18672l0
    /* JADX INFO: renamed from: c */
    public void mo90532c(C18615i0 c18615i0, int i10) {
        int iM90120g;
        boolean z10 = (i10 & 1) != 0;
        if (z10) {
            iM90120g = c18615i0.m90120g() + c18615i0.m90096L();
        } else {
            iM90120g = -1;
        }
        if (this.f94628f) {
            if (!z10) {
                return;
            }
            this.f94628f = false;
            c18615i0.m90112a0(iM90120g);
            this.f94626d = 0;
        }
        while (c18615i0.m90111a() > 0) {
            int i11 = this.f94626d;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iM90096L = c18615i0.m90096L();
                    c18615i0.m90112a0(c18615i0.m90120g() - 1);
                    if (iM90096L == 255) {
                        this.f94628f = true;
                        return;
                    }
                }
                int iMin = Math.min(c18615i0.m90111a(), 3 - this.f94626d);
                c18615i0.m90128q(this.f94624b.m90119f(), this.f94626d, iMin);
                int i12 = this.f94626d + iMin;
                this.f94626d = i12;
                if (i12 == 3) {
                    this.f94624b.m90112a0(0);
                    this.f94624b.m90110Z(3);
                    this.f94624b.m90114b0(1);
                    int iM90096L2 = this.f94624b.m90096L();
                    int iM90096L3 = this.f94624b.m90096L();
                    this.f94627e = (iM90096L2 & 128) != 0;
                    this.f94625c = (((iM90096L2 & 15) << 8) | iM90096L3) + 3;
                    int iM90113b = this.f94624b.m90113b();
                    int i13 = this.f94625c;
                    if (iM90113b < i13) {
                        this.f94624b.m90116d(Math.min(4098, Math.max(i13, this.f94624b.m90113b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(c18615i0.m90111a(), this.f94625c - this.f94626d);
                c18615i0.m90128q(this.f94624b.m90119f(), this.f94626d, iMin2);
                int i14 = this.f94626d + iMin2;
                this.f94626d = i14;
                int i15 = this.f94625c;
                if (i14 == i15) {
                    boolean z11 = this.f94627e;
                    C18615i0 c18615i1 = this.f94624b;
                    if (!z11) {
                        c18615i1.m90110Z(i15);
                    } else {
                        if (C18643w0.m90452v(c18615i1.m90119f(), 0, this.f94625c, -1) != 0) {
                            this.f94628f = true;
                            return;
                        }
                        this.f94624b.m90110Z(this.f94625c - 4);
                    }
                    this.f94624b.m90112a0(0);
                    this.f94623a.mo90528c(this.f94624b);
                    this.f94626d = 0;
                } else {
                    continue;
                }
            }
        }
    }
}
