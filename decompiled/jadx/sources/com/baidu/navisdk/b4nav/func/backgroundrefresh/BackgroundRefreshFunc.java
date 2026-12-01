package com.baidu.navisdk.b4nav.func.backgroundrefresh;

import android.os.SystemClock;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BackgroundRefreshFunc extends CoreFunc<C4370a> {

    /* JADX INFO: renamed from: m */
    private long f21406m;

    /* JADX INFO: renamed from: n */
    private long f21407n;

    /* JADX INFO: renamed from: o */
    private boolean f21408o;

    /* JADX INFO: renamed from: v */
    private void m19493v() {
        m19484u().m19141e("CalcRouteFunc").m19123a(0).m19126a();
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        super.mo19494f();
        this.f21408o = true;
        this.f21407n = SystemClock.elapsedRealtime();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f22318g, "onResume: needStartRecord = " + this.f21408o);
        }
        if (this.f21408o) {
            this.f21406m = SystemClock.elapsedRealtime();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(this.f22318g, "onResume: resumeTime = " + this.f21406m + "pauseTime = " + this.f21407n);
            }
            if (this.f21406m - this.f21407n >= 10800000) {
                m19493v();
            }
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        super.mo19429i();
        this.f21408o = false;
        this.f21406m = 0L;
        this.f21407n = 0L;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BackgroundRefreshFunc";
    }
}
