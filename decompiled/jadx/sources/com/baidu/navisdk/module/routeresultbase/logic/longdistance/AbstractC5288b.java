package com.baidu.navisdk.module.routeresultbase.logic.longdistance;

import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.C3590g;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5288b {

    /* JADX INFO: renamed from: a */
    protected C5294d f25797a;

    public AbstractC5288b(C5294d c5294d) {
        this.f25797a = c5294d;
    }

    /* JADX INFO: renamed from: a */
    public void m25132a(ArrayList<C3590g> arrayList) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LongDistanceNaviModel", "showLongDistanceLayerInner --> passItems = " + arrayList + ", mTapListener = " + this.f25797a.m25211k());
        }
        try {
            C3588e.m15545k().m15553a(arrayList, this.f25797a.m25211k());
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("LongDistanceNaviModel", "showLongDistanceLayerInner --> exception = " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int m25131a(long j10, double d10) {
        double dM15562d = d10 * C3588e.m15545k().m15562d();
        if (dM15562d != 0.0d) {
            return (int) (j10 / dM15562d);
        }
        return 0;
    }
}
