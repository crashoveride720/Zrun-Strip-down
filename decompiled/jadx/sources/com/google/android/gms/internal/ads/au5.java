package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class au5 implements gr5 {

    /* JADX INFO: renamed from: a */
    public final rr5 f43034a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ku5 f43035b;

    public /* synthetic */ au5(ku5 ku5Var, rr5 rr5Var, byte[] bArr) {
        Objects.requireNonNull(ku5Var);
        this.f43035b = ku5Var;
        this.f43034a = rr5Var;
    }

    @Override // com.google.android.gms.internal.ads.gr5
    /* JADX INFO: renamed from: a */
    public final void mo46584a(long j10) {
        ku5 ku5Var = this.f43035b;
        if (equals(ku5Var.m52042w()) && ku5Var.m52046z() != null) {
            qu5 qu5Var = ((pu5) ku5Var.m52046z()).f54659a;
            qu5Var.m54855K1(true);
            qu5Var.m54852H1().m50876f(j10);
        }
    }

    @Override // com.google.android.gms.internal.ads.gr5
    /* JADX INFO: renamed from: i */
    public final void mo46585i() {
        ku5 ku5Var = this.f43035b;
        if (ku5Var.m52046z() != null) {
            rr5 rr5Var = this.f43034a;
            ((pu5) ku5Var.m52046z()).f54659a.m54852H1().m50884n(new ms5(rr5Var.f55770a, rr5Var.f55771b, rr5Var.f55772c, false, false, rr5Var.f55774e));
        }
    }

    @Override // com.google.android.gms.internal.ads.gr5
    /* JADX INFO: renamed from: j */
    public final void mo46586j() {
        long jM52700U;
        ku5 ku5Var = this.f43035b;
        if (equals(ku5Var.m52042w()) && ku5Var.m52046z() != null) {
            if (ku5Var.m51991B().m48378i() != -1) {
                long jM48378i = ku5Var.m51991B().m48379j().f55774e / ku5Var.m51991B().m48378i();
                ir5 ir5VarM51992C = ku5Var.m51992C();
                ir5VarM51992C.getClass();
                jM52700U = m93.m52700U(jM48378i, ir5VarM51992C.mo50835L0());
            } else {
                jM52700U = -9223372036854775807L;
            }
            ((pu5) ku5Var.m52046z()).f54659a.m54852H1().m50877g(ku5Var.m51991B().m48379j().f55774e, m93.m52698S(jM52700U), SystemClock.elapsedRealtime() - ku5Var.m51996G());
        }
    }

    @Override // com.google.android.gms.internal.ads.gr5
    /* JADX INFO: renamed from: p */
    public final void mo46587p() {
        hn5 hn5VarM56773l1;
        ku5 ku5Var = this.f43035b;
        if (equals(ku5Var.m52042w()) && ku5Var.m52046z() != null && ku5Var.m51995F() && (hn5VarM56773l1 = ((pu5) ku5Var.m52046z()).f54659a.m56773l1()) != null) {
            hn5VarM56773l1.mo50399k();
        }
    }

    @Override // com.google.android.gms.internal.ads.gr5
    public final void zzc() {
        ku5 ku5Var = this.f43035b;
        if (equals(ku5Var.m52042w()) && ku5Var.m51993D()) {
            ku5Var.m51994E(true);
        }
    }
}
