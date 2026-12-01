package p368hc;

import p456ld.C15681b0;
import p456ld.C15697j0;
import p456ld.C15703m0;
import p754yb.InterfaceC20591j;

/* JADX INFO: renamed from: hc.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14209c0 implements InterfaceC14221i0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14207b0 f78378a;

    /* JADX INFO: renamed from: b */
    public final C15681b0 f78379b = new C15681b0(32);

    /* JADX INFO: renamed from: c */
    public int f78380c;

    /* JADX INFO: renamed from: d */
    public int f78381d;

    /* JADX INFO: renamed from: e */
    public boolean f78382e;

    /* JADX INFO: renamed from: f */
    public boolean f78383f;

    public C14209c0(InterfaceC14207b0 interfaceC14207b0) {
        this.f78378a = interfaceC14207b0;
    }

    @Override // p368hc.InterfaceC14221i0
    /* JADX INFO: renamed from: a */
    public void mo74715a() {
        this.f78383f = true;
    }

    @Override // p368hc.InterfaceC14221i0
    /* JADX INFO: renamed from: b */
    public void mo74716b(C15697j0 c15697j0, InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        this.f78378a.mo74705b(c15697j0, interfaceC20591j, dVar);
        this.f78383f = true;
    }

    @Override // p368hc.InterfaceC14221i0
    /* JADX INFO: renamed from: c */
    public void mo74717c(C15681b0 c15681b0, int i10) {
        int iM80440e;
        boolean z10 = (i10 & 1) != 0;
        if (z10) {
            iM80440e = c15681b0.m80440e() + c15681b0.m80422D();
        } else {
            iM80440e = -1;
        }
        if (this.f78383f) {
            if (!z10) {
                return;
            }
            this.f78383f = false;
            c15681b0.m80434P(iM80440e);
            this.f78381d = 0;
        }
        while (c15681b0.m80436a() > 0) {
            int i11 = this.f78381d;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iM80422D = c15681b0.m80422D();
                    c15681b0.m80434P(c15681b0.m80440e() - 1);
                    if (iM80422D == 255) {
                        this.f78383f = true;
                        return;
                    }
                }
                int iMin = Math.min(c15681b0.m80436a(), 3 - this.f78381d);
                c15681b0.m80445j(this.f78379b.m80439d(), this.f78381d, iMin);
                int i12 = this.f78381d + iMin;
                this.f78381d = i12;
                if (i12 == 3) {
                    this.f78379b.m80434P(0);
                    this.f78379b.m80433O(3);
                    this.f78379b.m80435Q(1);
                    int iM80422D2 = this.f78379b.m80422D();
                    int iM80422D3 = this.f78379b.m80422D();
                    this.f78382e = (iM80422D2 & 128) != 0;
                    this.f78380c = (((iM80422D2 & 15) << 8) | iM80422D3) + 3;
                    int iM80437b = this.f78379b.m80437b();
                    int i13 = this.f78380c;
                    if (iM80437b < i13) {
                        this.f78379b.m80438c(Math.min(4098, Math.max(i13, this.f78379b.m80437b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(c15681b0.m80436a(), this.f78380c - this.f78381d);
                c15681b0.m80445j(this.f78379b.m80439d(), this.f78381d, iMin2);
                int i14 = this.f78381d + iMin2;
                this.f78381d = i14;
                int i15 = this.f78380c;
                if (i14 == i15) {
                    boolean z11 = this.f78382e;
                    C15681b0 c15681b1 = this.f78379b;
                    if (!z11) {
                        c15681b1.m80433O(i15);
                    } else {
                        if (C15703m0.m80650r(c15681b1.m80439d(), 0, this.f78380c, -1) != 0) {
                            this.f78383f = true;
                            return;
                        }
                        this.f78379b.m80433O(this.f78380c - 4);
                    }
                    this.f78379b.m80434P(0);
                    this.f78378a.mo74706c(this.f78379b);
                    this.f78381d = 0;
                } else {
                    continue;
                }
            }
        }
    }
}
