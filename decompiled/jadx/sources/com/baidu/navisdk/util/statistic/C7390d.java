package com.baidu.navisdk.util.statistic;

import android.os.SystemClock;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7390d extends AbstractC4595f {

    /* JADX INFO: renamed from: p */
    private static C7390d f35434p;

    /* JADX INFO: renamed from: j */
    public String f35435j;

    /* JADX INFO: renamed from: k */
    public long f35436k;

    /* JADX INFO: renamed from: l */
    public long f35437l;

    /* JADX INFO: renamed from: m */
    public long f35438m;

    /* JADX INFO: renamed from: n */
    public int f35439n;

    /* JADX INFO: renamed from: o */
    public long f35440o;

    public C7390d(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
        this.f35436k = -1L;
        this.f35437l = -1L;
        this.f35438m = 0L;
        this.f35439n = 0;
        this.f35440o = -1L;
        mo20615l();
    }

    /* JADX INFO: renamed from: n */
    public static synchronized C7390d m38969n() {
        try {
            if (f35434p == null) {
                f35434p = new C7390d(C4591b.m20535f());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f35434p;
    }

    /* JADX INFO: renamed from: o */
    private void m38970o() {
        m20605c("real_time", (this.f35437l > 0 ? Long.valueOf((SystemClock.elapsedRealtime() - this.f35437l) / 1000) : 0L).toString());
        m20605c("real_dis", Long.toString(this.f35438m));
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        long j10 = this.f35437l;
        if (j10 > 0) {
            this.f35440o = (j10 - this.f35436k) / 1000;
        }
        m20605c("st_route", this.f35435j);
        m38970o();
        m20605c("loc_time", Long.toString(this.f35440o));
        if (this.f35437l > 0) {
            m20605c("lost_times", Integer.toString(this.f35439n));
        }
        super.mo20600b(i10);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "50004";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-CruiseStatItem";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: l */
    public void mo20615l() {
        super.mo20615l();
        this.f35435j = "1";
        this.f35436k = -1L;
        this.f35437l = -1L;
        this.f35440o = -1L;
        this.f35438m = 0L;
        this.f35439n = 0;
    }
}
