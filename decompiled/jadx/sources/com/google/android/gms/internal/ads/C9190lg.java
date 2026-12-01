package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.lg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9190lg implements InterfaceC9227mg {

    /* JADX INFO: renamed from: a */
    public final List f51966a;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9293o7[] f51968c;

    /* JADX INFO: renamed from: d */
    public boolean f51969d;

    /* JADX INFO: renamed from: e */
    public int f51970e;

    /* JADX INFO: renamed from: f */
    public int f51971f;

    /* JADX INFO: renamed from: b */
    public final String f51967b = "video/mp2t";

    /* JADX INFO: renamed from: g */
    public long f51972g = -9223372036854775807L;

    public C9190lg(List list, String str) {
        this.f51966a = list;
        this.f51968c = new InterfaceC9293o7[list.size()];
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: G0 */
    public final void mo52281G0() {
        if (this.f51969d) {
            g64.m49637h(this.f51972g != -9223372036854775807L);
            for (InterfaceC9293o7 interfaceC9293o7 : this.f51968c) {
                interfaceC9293o7.mo47479e(this.f51972g, 1, this.f51971f, 0, null);
            }
            this.f51969d = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) {
        if (this.f51969d) {
            if (this.f51970e != 2 || m52282d(rq2Var, 32)) {
                if (this.f51970e != 1 || m52282d(rq2Var, 0)) {
                    int iM55237F = rq2Var.m55237F();
                    int iM55234C = rq2Var.m55234C();
                    for (InterfaceC9293o7 interfaceC9293o7 : this.f51968c) {
                        rq2Var.m55238G(iM55237F);
                        interfaceC9293o7.mo49521a(rq2Var, iM55234C);
                    }
                    this.f51971f += iM55234C;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f51969d = true;
        this.f51972g = j10;
        this.f51971f = 0;
        this.f51970e = 2;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        int i10 = 0;
        while (true) {
            InterfaceC9293o7[] interfaceC9293o7Arr = this.f51968c;
            if (i10 >= interfaceC9293o7Arr.length) {
                return;
            }
            C9713zh c9713zh = (C9713zh) this.f51966a.get(i10);
            c8857ci.m47787a();
            InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 3);
            gt5 gt5Var = new gt5();
            gt5Var.m49949A(c8857ci.m47789c());
            gt5Var.m50020t0(this.f51967b);
            gt5Var.m50022u0("application/dvbsubs");
            gt5Var.m50028x0(Collections.singletonList(c9713zh.f61081b));
            gt5Var.m50002k0(c9713zh.f61080a);
            interfaceC9293o7Mo46052y.mo47478b(gt5Var.m50013q());
            interfaceC9293o7Arr[i10] = interfaceC9293o7Mo46052y;
            i10++;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m52282d(rq2 rq2Var, int i10) {
        if (rq2Var.m55234C() == 0) {
            return false;
        }
        if (rq2Var.m55249R() != i10) {
            this.f51969d = false;
        }
        this.f51970e--;
        return this.f51969d;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        this.f51969d = false;
        this.f51972g = -9223372036854775807L;
    }
}
