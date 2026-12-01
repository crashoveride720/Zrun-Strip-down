package p368hc;

import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11759a0;
import p456ld.C15678a;
import p456ld.C15681b0;
import p640tb.C18822o1;
import p679vb.C19293e0;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.t */
/* JADX INFO: loaded from: classes3.dex */
public final class C14234t implements InterfaceC14227m {

    /* JADX INFO: renamed from: a */
    public final C15681b0 f78662a;

    /* JADX INFO: renamed from: b */
    public final C19293e0.a f78663b;

    /* JADX INFO: renamed from: c */
    public final String f78664c;

    /* JADX INFO: renamed from: d */
    public InterfaceC20606y f78665d;

    /* JADX INFO: renamed from: e */
    public String f78666e;

    /* JADX INFO: renamed from: f */
    public int f78667f;

    /* JADX INFO: renamed from: g */
    public int f78668g;

    /* JADX INFO: renamed from: h */
    public boolean f78669h;

    /* JADX INFO: renamed from: i */
    public boolean f78670i;

    /* JADX INFO: renamed from: j */
    public long f78671j;

    /* JADX INFO: renamed from: k */
    public int f78672k;

    /* JADX INFO: renamed from: l */
    public long f78673l;

    public C14234t(String str) {
        this.f78667f = 0;
        C15681b0 c15681b0 = new C15681b0(4);
        this.f78662a = c15681b0;
        c15681b0.m80439d()[0] = -1;
        this.f78663b = new C19293e0.a();
        this.f78673l = -9223372036854775807L;
        this.f78664c = str;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: a */
    public void mo74707a() {
        this.f78667f = 0;
        this.f78668g = 0;
        this.f78670i = false;
        this.f78673l = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public final void m74853b(C15681b0 c15681b0) {
        byte[] bArrM80439d = c15681b0.m80439d();
        int iM80441f = c15681b0.m80441f();
        for (int iM80440e = c15681b0.m80440e(); iM80440e < iM80441f; iM80440e++) {
            byte b10 = bArrM80439d[iM80440e];
            boolean z10 = (b10 & 255) == 255;
            boolean z11 = this.f78670i && (b10 & CommandCode.COMMAND_RET_CHATAI) == 224;
            this.f78670i = z10;
            if (z11) {
                c15681b0.m80434P(iM80440e + 1);
                this.f78670i = false;
                this.f78662a.m80439d()[1] = bArrM80439d[iM80440e];
                this.f78668g = 2;
                this.f78667f = 1;
                return;
            }
        }
        c15681b0.m80434P(iM80441f);
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: c */
    public void mo74709c(C15681b0 c15681b0) {
        C15678a.m80396h(this.f78665d);
        while (c15681b0.m80436a() > 0) {
            int i10 = this.f78667f;
            if (i10 == 0) {
                m74853b(c15681b0);
            } else if (i10 == 1) {
                m74855h(c15681b0);
            } else {
                if (i10 != 2) {
                    C11759a0.m64510a();
                    return;
                }
                m74854g(c15681b0);
            }
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: d */
    public void mo74710d(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f78673l = j10;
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
        this.f78666e = dVar.m74784b();
        this.f78665d = interfaceC20591j.mo9215l(dVar.m74785c(), 1);
    }

    /* JADX INFO: renamed from: g */
    public final void m74854g(C15681b0 c15681b0) {
        int iMin = Math.min(c15681b0.m80436a(), this.f78672k - this.f78668g);
        this.f78665d.m97150a(c15681b0, iMin);
        int i10 = this.f78668g + iMin;
        this.f78668g = i10;
        int i11 = this.f78672k;
        if (i10 < i11) {
            return;
        }
        long j10 = this.f78673l;
        if (j10 != -9223372036854775807L) {
            this.f78665d.mo88146b(j10, 1, i11, 0, null);
            this.f78673l += this.f78671j;
        }
        this.f78668g = 0;
        this.f78667f = 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m74855h(C15681b0 c15681b0) {
        int iMin = Math.min(c15681b0.m80436a(), 4 - this.f78668g);
        c15681b0.m80445j(this.f78662a.m80439d(), this.f78668g, iMin);
        int i10 = this.f78668g + iMin;
        this.f78668g = i10;
        if (i10 < 4) {
            return;
        }
        this.f78662a.m80434P(0);
        if (!this.f78663b.m93223a(this.f78662a.m80449n())) {
            this.f78668g = 0;
            this.f78667f = 1;
            return;
        }
        C19293e0.a aVar = this.f78663b;
        this.f78672k = aVar.f97486c;
        if (!this.f78669h) {
            this.f78671j = (((long) aVar.f97490g) * 1000000) / ((long) aVar.f97487d);
            this.f78665d.mo88149e(new C18822o1.b().m91462S(this.f78666e).m91474e0(this.f78663b.f97485b).m91466W(4096).m91451H(this.f78663b.f97488e).m91475f0(this.f78663b.f97487d).m91465V(this.f78664c).m91448E());
            this.f78669h = true;
        }
        this.f78662a.m80434P(0);
        this.f78665d.m97150a(this.f78662a, 4);
        this.f78667f = 2;
    }

    public C14234t() {
        this(null);
    }
}
