package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class bx2 {

    /* JADX INFO: renamed from: a */
    public final int f44782a;

    /* JADX INFO: renamed from: b */
    public Object f44783b;

    /* JADX INFO: renamed from: c */
    public int f44784c;

    /* JADX INFO: renamed from: d */
    public int f44785d;

    /* JADX INFO: renamed from: e */
    public long f44786e;

    /* JADX INFO: renamed from: f */
    public boolean f44787f;

    /* JADX INFO: renamed from: g */
    public long f44788g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ e03 f44789h;

    public bx2(e03 e03Var, int i10) {
        Objects.requireNonNull(e03Var);
        this.f44789h = e03Var;
        this.f44782a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m47387a() {
        e03 e03Var = this.f44789h;
        if (!e03Var.m48464d().mo55286k()) {
            if (this.f44787f) {
                e03Var.m48467g().mo50584S0(2);
            }
            this.f44787f = false;
            return;
        }
        AbstractC9653xv abstractC9653xvMo52883N0 = e03Var.m48464d().mo52883N0();
        Object objMo47406f = abstractC9653xvMo52883N0.m57992g() ? null : abstractC9653xvMo52883N0.mo47406f(e03Var.m48464d().mo52917l());
        InterfaceC9425rr interfaceC9425rrM48464d = e03Var.m48464d();
        InterfaceC9425rr interfaceC9425rrM48464d2 = e03Var.m48464d();
        InterfaceC9425rr interfaceC9425rrM48464d3 = e03Var.m48464d();
        int iMo52926t = interfaceC9425rrM48464d.mo52926t();
        int iMo52923q = interfaceC9425rrM48464d2.mo52923q();
        long jMo52919m = interfaceC9425rrM48464d3.mo52919m();
        if (objMo47406f != null && iMo52926t == -1) {
            abstractC9653xvMo52883N0.mo57868o(objMo47406f, e03Var.m48466f());
            jMo52919m -= m93.m52698S(0L);
            iMo52926t = -1;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f44787f && Objects.equals(objMo47406f, this.f44783b) && iMo52926t == this.f44784c && iMo52923q == this.f44785d && jMo52919m == this.f44786e) {
            long j10 = jElapsedRealtime - this.f44788g;
            int i10 = this.f44782a;
            if (j10 >= i10) {
                e03Var.m48465e().mo49352a(new f13(2, i10));
                return;
            }
            return;
        }
        this.f44787f = true;
        this.f44788g = jElapsedRealtime;
        this.f44783b = objMo47406f;
        this.f44784c = iMo52926t;
        this.f44785d = iMo52923q;
        this.f44786e = jMo52919m;
        e03Var.m48467g().mo50584S0(2);
        e03Var.m48467g().mo50592h(2, this.f44782a);
    }
}
