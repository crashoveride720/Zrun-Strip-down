package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gi */
/* JADX INFO: loaded from: classes4.dex */
public final class C9007gi {

    /* JADX INFO: renamed from: a */
    public final List f48343a;

    /* JADX INFO: renamed from: b */
    public final String f48344b = "video/mp2t";

    /* JADX INFO: renamed from: c */
    public final InterfaceC9293o7[] f48345c;

    /* JADX INFO: renamed from: d */
    public final dh4 f48346d;

    public C9007gi(List list, String str) {
        this.f48343a = list;
        this.f48345c = new InterfaceC9293o7[list.size()];
        dh4 dh4Var = new dh4(new cg4() { // from class: com.google.android.gms.internal.ads.fi
            @Override // com.google.android.gms.internal.ads.cg4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo47778a(long j10, rq2 rq2Var) {
                this.f47582a.m49728c(j10, rq2Var);
            }
        });
        this.f48346d = dh4Var;
        dh4Var.m48220a(3);
    }

    /* JADX INFO: renamed from: a */
    public final void m49726a(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        int i10 = 0;
        while (true) {
            InterfaceC9293o7[] interfaceC9293o7Arr = this.f48345c;
            if (i10 >= interfaceC9293o7Arr.length) {
                return;
            }
            c8857ci.m47787a();
            InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 3);
            lv5 lv5Var = (lv5) this.f48343a.get(i10);
            String str = lv5Var.f52281p;
            boolean z10 = true;
            if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                z10 = false;
            }
            g64.m49635f(z10, "Invalid closed caption MIME type provided: %s", str);
            gt5 gt5Var = new gt5();
            gt5Var.m49949A(c8857ci.m47789c());
            gt5Var.m50020t0(this.f48344b);
            gt5Var.m50022u0(str);
            gt5Var.m50004l0(lv5Var.f52270e);
            gt5Var.m50002k0(lv5Var.f52269d);
            gt5Var.m50007n(lv5Var.f52262O);
            gt5Var.m50028x0(lv5Var.f52284s);
            interfaceC9293o7Mo46052y.mo47478b(gt5Var.m50013q());
            interfaceC9293o7Arr[i10] = interfaceC9293o7Mo46052y;
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m49727b(long j10, rq2 rq2Var) {
        if (rq2Var.m55234C() < 9) {
            return;
        }
        int iM55258b = rq2Var.m55258b();
        int iM55258b2 = rq2Var.m55258b();
        int iM55249R = rq2Var.m55249R();
        if (iM55258b == 434 && iM55258b2 == 1195456820 && iM55249R == 3) {
            this.f48346d.m48222c(j10, rq2Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m49728c(long j10, rq2 rq2Var) {
        C9291o5.m53732b(j10, rq2Var, this.f48345c);
    }
}
