package com.baidu.navisdk.naviresult;

import android.os.SystemClock;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7365g;

/* JADX INFO: renamed from: com.baidu.navisdk.naviresult.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5389b {

    /* JADX INFO: renamed from: k */
    private static final String f26363k = "b";

    /* JADX INFO: renamed from: a */
    private int f26364a = 0;

    /* JADX INFO: renamed from: b */
    private boolean f26365b = false;

    /* JADX INFO: renamed from: c */
    public int f26366c = 0;

    /* JADX INFO: renamed from: d */
    public int f26367d = 0;

    /* JADX INFO: renamed from: e */
    public int f26368e = 0;

    /* JADX INFO: renamed from: f */
    private boolean f26369f = false;

    /* JADX INFO: renamed from: g */
    private long f26370g = -1;

    /* JADX INFO: renamed from: h */
    private int f26371h = 0;

    /* JADX INFO: renamed from: i */
    private long f26372i = 0;

    /* JADX INFO: renamed from: j */
    private RoutePlanNode f26373j = null;

    /* JADX INFO: renamed from: a */
    public C5389b m25919a(boolean z10, long j10, long j11) {
        if (this.f26370g >= 0) {
            LogUtil.m37974e(f26363k, "setNormalRemainTimeMillies: normalArriveTimeMillies already set --> " + this.f26370g);
            return this;
        }
        LogUtil.m37974e(f26363k, "setNormalRemainTimeMillies: isMyLoc --> " + z10 + ", currentRemainTimeMillies: " + j10 + ", normalRemainTimeMillies: " + j11);
        if (!z10 || j10 >= j11) {
            this.f26370g = 0L;
            return this;
        }
        this.f26370g = SystemClock.elapsedRealtime() + j11;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C5389b m25923b(boolean z10) {
        this.f26365b = z10;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public int m25924c() {
        return this.f26368e;
    }

    /* JADX INFO: renamed from: d */
    public long m25927d() {
        return this.f26370g;
    }

    /* JADX INFO: renamed from: e */
    public RoutePlanNode m25928e() {
        return this.f26373j;
    }

    /* JADX INFO: renamed from: f */
    public int m25929f() {
        return this.f26371h;
    }

    /* JADX INFO: renamed from: g */
    public int m25930g() {
        return this.f26366c;
    }

    /* JADX INFO: renamed from: h */
    public C5389b m25931h() {
        this.f26367d++;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C5389b m25932i() {
        C4906l c4906lM38704a = C7365g.m38703j().m38713h() ? C7365g.m38703j().m38704a() : null;
        if (BNRoutePlaner.getInstance().m20336a(c4906lM38704a, true) > 100 && BNRoutePlaner.getInstance().m20336a(c4906lM38704a, false) > 100) {
            this.f26366c++;
        }
        return this;
    }

    /* JADX INFO: renamed from: j */
    public boolean m25933j() {
        return this.f26365b;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0038  */
    /* JADX INFO: renamed from: k */
    public void m25934k() {
        this.f26372i = SystemClock.elapsedRealtime();
        String str = f26363k;
        LogUtil.m37974e(str, "quitNaviGuide: exitNaviTimeMillies --> " + this.f26372i);
        long j10 = this.f26370g;
        if (j10 <= 0 || !this.f26369f) {
            this.f26371h = 0;
        } else {
            long j11 = this.f26372i;
            if (j11 < j10) {
                this.f26371h = (int) (((j10 - j11) / 1000) / 60);
            } else {
                this.f26371h = 0;
            }
        }
        LogUtil.m37974e(str, "quitNaviGuide: savedTimeMins --> " + this.f26371h);
    }

    /* JADX INFO: renamed from: l */
    public void m25935l() {
        this.f26364a = 0;
        this.f26365b = false;
        this.f26366c = 0;
        this.f26367d = 0;
        this.f26368e = 0;
        this.f26369f = false;
        this.f26370g = -1L;
        this.f26371h = 0;
        this.f26372i = 0L;
        this.f26373j = null;
    }

    /* JADX INFO: renamed from: b */
    public int m25921b() {
        return this.f26367d;
    }

    /* JADX INFO: renamed from: c */
    public C5389b m25926c(boolean z10) {
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C5389b m25922b(int i10) {
        this.f26368e = i10;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C5389b m25925c(int i10) {
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C5389b m25918a(boolean z10) {
        return this;
    }

    /* JADX INFO: renamed from: a */
    public int m25915a() {
        return this.f26364a;
    }

    /* JADX INFO: renamed from: a */
    public C5389b m25916a(int i10) {
        this.f26364a = i10;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C5389b m25917a(long j10) {
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m25920a(RoutePlanNode routePlanNode) {
        this.f26373j = routePlanNode;
    }
}
