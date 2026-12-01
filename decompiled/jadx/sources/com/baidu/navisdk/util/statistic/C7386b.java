package com.baidu.navisdk.util.statistic;

import android.os.SystemClock;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.module.statistics.InterfaceC5338b;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7386b extends AbstractC4595f implements InterfaceC5338b {

    /* JADX INFO: renamed from: n */
    private static C7386b f35407n;

    /* JADX INFO: renamed from: j */
    public HashMap<String, Object> f35408j;

    /* JADX INFO: renamed from: k */
    private long f35409k;

    /* JADX INFO: renamed from: l */
    private long f35410l;

    /* JADX INFO: renamed from: m */
    private long f35411m;

    private C7386b(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
        this.f35408j = null;
        this.f35409k = 0L;
        this.f35410l = 0L;
        this.f35411m = 0L;
    }

    /* JADX INFO: renamed from: o */
    public static synchronized C7386b m38934o() {
        try {
            if (f35407n == null) {
                synchronized (C7386b.class) {
                    try {
                        if (f35407n == null) {
                            f35407n = new C7386b(C4591b.m20535f());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return f35407n;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        if (this.f35408j == null) {
            this.f35408j = new HashMap<>();
        }
        this.f35409k = SystemClock.elapsedRealtime() - this.f35410l;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-CommuteStatItem", "onEvent,mDurationMs=" + this.f35409k);
        }
        m20605c("moss_real_time", (this.f35409k / 1000) + "");
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-CommuteStatItem", "onEvent,mDistanceMeter=" + this.f35411m);
        }
        m20605c("moss_real_dis", this.f35411m + "");
        super.mo20600b(i10);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "50020";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-CommuteStatItem";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: l */
    public void mo20615l() {
        super.mo20615l();
        this.f35409k = 0L;
        this.f35410l = 0L;
        this.f35411m = 0L;
    }

    /* JADX INFO: renamed from: n */
    public void m38935n() {
        this.f35410l = SystemClock.elapsedRealtime();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-CommuteStatItem", "startStat,mStartTimeMs=" + this.f35410l);
        }
    }
}
