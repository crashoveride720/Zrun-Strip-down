package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class cy2 {

    /* JADX INFO: renamed from: a */
    public final int f45595a;

    /* JADX INFO: renamed from: b */
    public Object f45596b;

    /* JADX INFO: renamed from: c */
    public int f45597c;

    /* JADX INFO: renamed from: d */
    public int f45598d;

    /* JADX INFO: renamed from: e */
    public boolean f45599e;

    /* JADX INFO: renamed from: f */
    public long f45600f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ e03 f45601g;

    public cy2(e03 e03Var, int i10) {
        Objects.requireNonNull(e03Var);
        this.f45601g = e03Var;
        this.f45595a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m47982a() {
        long jMo52889Q0;
        e03 e03Var = this.f45601g;
        AbstractC9653xv abstractC9653xvMo52883N0 = e03Var.m48464d().mo52883N0();
        Object objMo47406f = abstractC9653xvMo52883N0.m57992g() ? null : abstractC9653xvMo52883N0.mo47406f(e03Var.m48464d().mo52917l());
        InterfaceC9425rr interfaceC9425rrM48464d = e03Var.m48464d();
        InterfaceC9425rr interfaceC9425rrM48464d2 = e03Var.m48464d();
        InterfaceC9425rr interfaceC9425rrM48464d3 = e03Var.m48464d();
        int iMo52926t = interfaceC9425rrM48464d.mo52926t();
        int iMo52923q = interfaceC9425rrM48464d2.mo52923q();
        long jMo52919m = interfaceC9425rrM48464d3.mo52919m();
        if (objMo47406f == null || iMo52926t != -1) {
            jMo52889Q0 = iMo52926t != -1 ? e03Var.m48464d().mo52889Q0() : -9223372036854775807L;
        } else {
            abstractC9653xvMo52883N0.mo57868o(objMo47406f, e03Var.m48466f());
            jMo52919m -= m93.m52698S(0L);
            jMo52889Q0 = m93.m52698S(e03Var.m48466f().f58077d);
            iMo52926t = -1;
        }
        boolean zMo55286k = e03Var.m48464d().mo55286k();
        if (!zMo55286k || jMo52889Q0 == -9223372036854775807L || jMo52919m < jMo52889Q0) {
            e03Var.m48467g().mo50584S0(3);
            if (zMo55286k && jMo52889Q0 != -9223372036854775807L) {
                e03Var.m48467g().mo50592h(3, (int) Math.ceil((jMo52889Q0 - jMo52919m) / e03Var.m48464d().mo52885O0().f47644a));
            }
            this.f45599e = false;
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f45599e && Objects.equals(objMo47406f, this.f45596b) && iMo52926t == this.f45597c && iMo52923q == this.f45598d) {
            long j10 = jElapsedRealtime - this.f45600f;
            int i10 = this.f45595a;
            if (j10 >= i10) {
                e03Var.m48465e().mo49352a(new f13(3, i10));
                return;
            }
            return;
        }
        this.f45599e = true;
        this.f45600f = jElapsedRealtime;
        this.f45596b = objMo47406f;
        this.f45597c = iMo52926t;
        this.f45598d = iMo52923q;
        e03Var.m48467g().mo50584S0(3);
        e03Var.m48467g().mo50592h(3, this.f45595a);
    }
}
