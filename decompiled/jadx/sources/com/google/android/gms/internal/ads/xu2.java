package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class xu2 {

    /* JADX INFO: renamed from: a */
    public final int f59893a;

    /* JADX INFO: renamed from: b */
    public Object f59894b;

    /* JADX INFO: renamed from: c */
    public int f59895c;

    /* JADX INFO: renamed from: d */
    public int f59896d;

    /* JADX INFO: renamed from: e */
    public long f59897e;

    /* JADX INFO: renamed from: f */
    public long f59898f;

    /* JADX INFO: renamed from: g */
    public boolean f59899g;

    /* JADX INFO: renamed from: h */
    public long f59900h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ e03 f59901i;

    public xu2(e03 e03Var, int i10) {
        Objects.requireNonNull(e03Var);
        this.f59901i = e03Var;
        this.f59893a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m57982a() {
        e03 e03Var = this.f59901i;
        if (e03Var.m48464d().mo52872H0() != 2 || !e03Var.m48464d().mo52875J0() || e03Var.m48464d().mo52879L0() != 0) {
            if (this.f59899g) {
                e03Var.m48467g().mo50584S0(1);
            }
            this.f59899g = false;
            return;
        }
        AbstractC9653xv abstractC9653xvMo52883N0 = e03Var.m48464d().mo52883N0();
        Object objMo47406f = abstractC9653xvMo52883N0.m57992g() ? null : abstractC9653xvMo52883N0.mo47406f(e03Var.m48464d().mo52917l());
        InterfaceC9425rr interfaceC9425rrM48464d = e03Var.m48464d();
        InterfaceC9425rr interfaceC9425rrM48464d2 = e03Var.m48464d();
        InterfaceC9425rr interfaceC9425rrM48464d3 = e03Var.m48464d();
        InterfaceC9425rr interfaceC9425rrM48464d4 = e03Var.m48464d();
        int iMo52926t = interfaceC9425rrM48464d.mo52926t();
        int iMo52923q = interfaceC9425rrM48464d2.mo52923q();
        long jMo52932z = interfaceC9425rrM48464d3.mo52932z();
        long jMax = Math.max(0L, e03Var.m48464d().mo52929w() - Math.max(0L, jMo52932z - interfaceC9425rrM48464d4.mo52919m()));
        if (objMo47406f != null && iMo52926t == -1) {
            abstractC9653xvMo52883N0.mo57868o(objMo47406f, e03Var.m48466f());
            jMo52932z -= m93.m52698S(0L);
            iMo52926t = -1;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f59899g && Objects.equals(objMo47406f, this.f59894b) && iMo52926t == this.f59895c && iMo52923q == this.f59896d && jMo52932z == this.f59897e && jMax == this.f59898f) {
            long j10 = jElapsedRealtime - this.f59900h;
            int i10 = this.f59893a;
            if (j10 >= i10) {
                e03Var.m48465e().mo49352a(new f13(1, i10));
                return;
            }
            return;
        }
        this.f59899g = true;
        this.f59900h = jElapsedRealtime;
        this.f59894b = objMo47406f;
        this.f59895c = iMo52926t;
        this.f59896d = iMo52923q;
        this.f59897e = jMo52932z;
        this.f59898f = jMax;
        e03Var.m48467g().mo50584S0(1);
        e03Var.m48467g().mo50592h(1, this.f59893a);
    }
}
