package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class dz2 {

    /* JADX INFO: renamed from: a */
    public final int f46284a;

    /* JADX INFO: renamed from: b */
    public int f46285b;

    /* JADX INFO: renamed from: c */
    public boolean f46286c;

    /* JADX INFO: renamed from: d */
    public long f46287d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ e03 f46288e;

    public dz2(e03 e03Var, int i10) {
        Objects.requireNonNull(e03Var);
        this.f46288e = e03Var;
        this.f46284a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m48447a() {
        e03 e03Var = this.f46288e;
        int iMo52879L0 = e03Var.m48464d().mo52879L0();
        if (!e03Var.m48464d().mo52875J0() || e03Var.m48464d().mo52872H0() == 1 || e03Var.m48464d().mo52872H0() == 4 || iMo52879L0 == 0 || iMo52879L0 == 1) {
            if (this.f46286c) {
                e03Var.m48467g().mo50584S0(4);
            }
            this.f46286c = false;
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f46286c && this.f46285b == iMo52879L0) {
            long j10 = jElapsedRealtime - this.f46287d;
            int i10 = this.f46284a;
            if (j10 >= i10) {
                e03Var.m48465e().mo49352a(new f13(4, i10));
                return;
            }
            return;
        }
        this.f46286c = true;
        this.f46287d = jElapsedRealtime;
        this.f46285b = iMo52879L0;
        e03Var.m48467g().mo50584S0(4);
        e03Var.m48467g().mo50592h(4, this.f46284a);
    }
}
