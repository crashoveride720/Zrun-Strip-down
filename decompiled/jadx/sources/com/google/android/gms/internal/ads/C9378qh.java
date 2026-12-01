package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9378qh {

    /* JADX INFO: renamed from: a */
    public final List f54979a;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9293o7[] f54981c;

    /* JADX INFO: renamed from: b */
    public final String f54980b = "video/mp2t";

    /* JADX INFO: renamed from: d */
    public final dh4 f54982d = new dh4(new cg4() { // from class: com.google.android.gms.internal.ads.ph
        @Override // com.google.android.gms.internal.ads.cg4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void mo47778a(long j10, rq2 rq2Var) {
            this.f54480a.m54700f(j10, rq2Var);
        }
    });

    public C9378qh(List list, String str) {
        this.f54979a = list;
        this.f54981c = new InterfaceC9293o7[list.size()];
    }

    /* JADX INFO: renamed from: a */
    public final void m54695a(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        int i10 = 0;
        while (true) {
            InterfaceC9293o7[] interfaceC9293o7Arr = this.f54981c;
            if (i10 >= interfaceC9293o7Arr.length) {
                return;
            }
            c8857ci.m47787a();
            InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 3);
            lv5 lv5Var = (lv5) this.f54979a.get(i10);
            String str = lv5Var.f52281p;
            boolean z10 = true;
            if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                z10 = false;
            }
            g64.m49635f(z10, "Invalid closed caption MIME type provided: %s", str);
            String strM47789c = lv5Var.f52266a;
            if (strM47789c == null) {
                strM47789c = c8857ci.m47789c();
            }
            gt5 gt5Var = new gt5();
            gt5Var.m49949A(strM47789c);
            gt5Var.m50020t0(this.f54980b);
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
    public final void m54696b(int i10) {
        this.f54982d.m48220a(i10);
    }

    /* JADX INFO: renamed from: c */
    public final void m54697c(long j10, rq2 rq2Var) {
        this.f54982d.m48222c(j10, rq2Var);
    }

    /* JADX INFO: renamed from: d */
    public final void m54698d() {
        this.f54982d.m48224e();
    }

    /* JADX INFO: renamed from: e */
    public final void m54699e() {
        this.f54982d.m48224e();
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m54700f(long j10, rq2 rq2Var) {
        C9291o5.m53731a(j10, rq2Var, this.f54981c);
    }
}
