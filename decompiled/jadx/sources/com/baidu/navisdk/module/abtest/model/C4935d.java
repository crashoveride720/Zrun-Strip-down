package com.baidu.navisdk.module.abtest.model;

import android.os.Bundle;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4672a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.statistics.abtest.AbstractC5337a;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.model.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4935d extends AbstractC4942k {
    public C4935d(AbstractC5337a abstractC5337a) {
        super(abstractC5337a);
    }

    /* JADX INFO: renamed from: s */
    public static C4935d m22596s() {
        InterfaceC4672a interfaceC4672aM21148a = C4678c.m21147p().m21148a();
        if (interfaceC4672aM21148a == null) {
            return null;
        }
        return (C4935d) interfaceC4672aM21148a.mo21133h(5);
    }

    /* JADX INFO: renamed from: t */
    private void m22597t() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABCommuteData", "init");
        }
        AbstractC5337a abstractC5337a = this.f23696j;
        if (abstractC5337a != null) {
            m22621a(abstractC5337a.mo21132f(5));
        }
    }

    /* JADX INFO: renamed from: u */
    public static boolean m22598u() {
        C4935d c4935dM22596s = m22596s();
        if (c4935dM22596s == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Statistics-ABCommuteData", "isEnable,true");
            }
            return true;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABCommuteData", "isEnable,abCommuteData.getPlan():" + c4935dM22596s.mo22593o());
        }
        return c4935dM22596s.mo22593o() == 1;
    }

    /* JADX INFO: renamed from: a */
    public void m22599a(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABCommuteData", "abStatisticsOnGuideStart,source:" + i10 + ",type:" + i11 + ",this:" + this);
        }
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getRemainRouteInfo(bundle);
        int i12 = bundle.getInt("remainDis");
        int i13 = bundle.getInt("remainTime");
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABCommuteData", "abStatisticsOnGuideStart,totalPlanDisMeter:" + i12 + ",totalPlanTimeS:" + i13);
        }
        m22624e("type", Long.toString(i11));
        m22624e("source", Long.toString(i10));
        m22624e("plan_time", Long.toString(i13));
        m22624e("plan_dis", Long.toString(i12));
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k, com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABCommuteData", "onEvent");
            LogUtil.printCallStack();
        }
        super.mo20600b(i10);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-ABCommuteData";
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: n */
    public int mo22592n() {
        return 5;
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    @Deprecated
    /* JADX INFO: renamed from: o */
    public int mo22593o() {
        int iMo22593o = super.mo22593o();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABCommuteData", "plan_real:" + iMo22593o);
        }
        if (iMo22593o != 1 && iMo22593o != 2) {
            iMo22593o = 1;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABCommuteData", "plan_user:" + iMo22593o);
        }
        return iMo22593o;
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: r */
    public void mo22594r() {
        super.mo22594r();
        m22597t();
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: b */
    public void mo22591b(Bundle bundle) {
    }

    /* JADX INFO: renamed from: a */
    public void m22600a(int i10, long j10) {
        m22597t();
        long trajectoryLength = JNITrajectoryControl.sInstance.getTrajectoryLength(JNITrajectoryControl.sInstance.getCurrentUUID());
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABCommuteData", "abStatisticsOnGuideEnd,totalRealDisMeter:" + trajectoryLength + ",type:" + i10 + ",totalRealTimeMs:" + j10 + ",this:" + this);
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ABCommuteData", "onEvent,totalRealTimeMs=" + j10);
        }
        m22624e("real_time", Long.toString(j10 / 1000));
        m22624e("real_dis", Long.toString(trajectoryLength));
    }
}
