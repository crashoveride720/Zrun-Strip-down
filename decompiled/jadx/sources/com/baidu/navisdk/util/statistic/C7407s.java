package com.baidu.navisdk.util.statistic;

import android.os.SystemClock;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.s */
/* JADX INFO: loaded from: classes3.dex */
public class C7407s extends AbstractC4595f {

    /* JADX INFO: renamed from: j */
    public long f35488j;

    /* JADX INFO: renamed from: k */
    public long f35489k;

    /* JADX INFO: renamed from: l */
    public long f35490l;

    /* JADX INFO: renamed from: m */
    public long f35491m;

    /* JADX INFO: renamed from: n */
    public long f35492n;

    /* JADX INFO: renamed from: o */
    public long f35493o;

    /* JADX INFO: renamed from: p */
    private boolean f35494p;

    /* JADX INFO: renamed from: q */
    private boolean f35495q;

    /* JADX INFO: renamed from: r */
    private boolean f35496r;

    /* JADX INFO: renamed from: s */
    private boolean f35497s;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.s$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static C7407s f35498a = new C7407s(C4591b.m20535f());
    }

    public C7407s(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
        this.f35492n = -1L;
        this.f35494p = false;
        this.f35495q = false;
        this.f35496r = false;
        this.f35497s = false;
    }

    /* JADX INFO: renamed from: s */
    public static C7407s m39037s() {
        return a.f35498a;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public synchronized void mo20600b(int i10) {
        try {
            if (this.f35494p) {
                return;
            }
            m20605c("sdk_time", Long.toString(this.f35489k));
            long j10 = this.f35491m;
            m20605c("loc_time", Long.toString(j10 > 0 ? j10 - this.f35490l : -1L));
            m20605c("eng_time", Long.toString(this.f35493o));
            super.mo20600b(i10);
            this.f35494p = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "50015";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-RespTimeStatItem";
    }

    /* JADX INFO: renamed from: n */
    public void m39038n() {
        this.f35489k += SystemClock.elapsedRealtime() - this.f35488j;
        this.f35495q = true;
        if (this.f35496r && this.f35497s) {
            m20614k();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m39039o() {
        this.f35497s = true;
        if (this.f35492n <= -1) {
            this.f35493o = -1L;
        } else {
            this.f35493o = SystemClock.elapsedRealtime() - this.f35492n;
        }
        if (this.f35495q && this.f35496r && this.f35497s) {
            m20614k();
        }
    }

    /* JADX INFO: renamed from: p */
    public void m39040p() {
        this.f35490l = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: q */
    public void m39041q() {
        this.f35492n = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: r */
    public void m39042r() {
        this.f35488j = SystemClock.elapsedRealtime();
    }
}
