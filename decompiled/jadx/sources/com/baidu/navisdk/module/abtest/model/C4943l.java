package com.baidu.navisdk.module.abtest.model;

import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import com.baidu.mapframework.location.LocationChangeListener;
import com.baidu.mapframework.location.LocationManager;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.module.statistics.abtest.AbstractC5337a;
import com.baidu.navisdk.util.common.C7282p;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.C7299x0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.C7396i;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.model.l */
/* JADX INFO: loaded from: classes2.dex */
public class C4943l extends AbstractC4942k {

    /* JADX INFO: renamed from: p */
    private int f23702p;

    /* JADX INFO: renamed from: q */
    private double f23703q;

    /* JADX INFO: renamed from: r */
    private boolean f23704r;

    /* JADX INFO: renamed from: s */
    private C7282p.b f23705s;

    /* JADX INFO: renamed from: t */
    private volatile boolean f23706t;

    /* JADX INFO: renamed from: u */
    private RoutePlanNode f23707u;

    public C4943l(AbstractC5337a abstractC5337a) {
        super(abstractC5337a);
        this.f23702p = 0;
        this.f23703q = 0.0d;
        this.f23704r = false;
        this.f23706t = false;
    }

    /* JADX INFO: renamed from: A */
    private void m22628A() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("StatisticsABVdrData", "resetHandler: " + this.f23705s);
        }
        C7282p.m38198d().m38200a(602);
        C7282p.m38198d().m38204b(this.f23705s);
        this.f23705s = null;
    }

    /* JADX INFO: renamed from: u */
    private void m22631u() {
        if (this.f23704r || this.f23703q <= 1000.0d) {
            return;
        }
        this.f23704r = true;
        C7411b.m39083r().m39087a("3.14", C7299x0.m38325b(C4665a.m20958c().m20959a()) ? "1" : "0", null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public void m22632v() {
        m22636z();
        double dM22635y = m22635y();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("StatisticsABVdrData", "calCompletionRate totalDistanceDriving: " + this.f23703q + ", distToDestLine:" + dM22635y + ", " + hashCode());
        }
        m22631u();
        double d10 = this.f23703q;
        if (d10 < 0.0d) {
            m22624e("nav_ctn_rt", "0");
            return;
        }
        if (dM22635y < 0.0d) {
            return;
        }
        double d11 = d10 + dM22635y;
        if (d11 <= 0.0d) {
            return;
        }
        int iRound = (int) Math.round((d10 / d11) * 100.0d);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("StatisticsABVdrData", "calCompletionRate totalDistanceDriving: " + this.f23703q + ", distToDestLine:" + dM22635y + ", totalDistance: " + d11 + ",rate: " + iRound + ",isDestArrived: " + this.f23706t);
        }
        if (this.f23706t && iRound > 90) {
            iRound = 100;
        }
        m22624e("nav_ctn_rt", Integer.toString(iRound));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m22633w() {
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - C7396i.f35451a) / 1000;
        if (jElapsedRealtime > 0) {
            m22624e("na_dtn", Long.toString(jElapsedRealtime));
        }
    }

    /* JADX INFO: renamed from: x */
    public static C4943l m22634x() {
        C4943l c4943l = (C4943l) C4678c.m21147p().m21148a().mo21133h(4);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("StatisticsABVdrData", "getInstance: " + c4943l.hashCode());
        }
        return c4943l;
    }

    /* JADX INFO: renamed from: y */
    private double m22635y() {
        RoutePlanNode routePlanNode = this.f23707u;
        if (routePlanNode == null) {
            return -1.0d;
        }
        Bundle bundleM38262c = C7286r.m38262c(routePlanNode.getLongitudeE6(), this.f23707u.getLatitudeE6());
        int i10 = bundleM38262c.getInt("MCx");
        int i11 = bundleM38262c.getInt("MCy");
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("StatisticsABVdrData", "getResidualLinearDistance(), bundle = " + bundleM38262c);
        }
        if (i10 == 0 && i11 == 0) {
            return -1.0d;
        }
        return C7286r.m38254a(LocationManager.getInstance().getCurLocation((LocationChangeListener.CoordType) null).longitude, LocationManager.getInstance().getCurLocation((LocationChangeListener.CoordType) null).latitude, i10, i11);
    }

    /* JADX INFO: renamed from: z */
    private void m22636z() {
        String currentUUID = JNITrajectoryControl.sInstance.getCurrentUUID();
        if (!C7283p0.m38228d(currentUUID)) {
            this.f23703q = JNITrajectoryControl.sInstance.getTrajectoryLength(currentUUID);
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("StatisticsABVdrData", "getTotalDistance: " + this.f23703q);
        }
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k, com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        if (C4820j.m21710e()) {
            m22628A();
            m22633w();
            m22632v();
            m22624e("yaw_cnt", Integer.toString(this.f23702p));
            super.mo20600b(i10);
            this.f23702p = 0;
            this.f23703q = 0.0d;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m22638c(boolean z10) {
        m22624e("for_vdr_abtest", z10 ? "1" : "0");
    }

    /* JADX INFO: renamed from: d */
    public void m22639d(int i10) {
        if (C4820j.m21710e()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("StatisticsABVdrData", "init: " + hashCode());
            }
            this.f23706t = false;
            this.f23702p = 0;
            this.f23703q = 0.0d;
            this.f23704r = false;
            m22621a(this.f23696j.mo21132f(4));
            m22628A();
            m22642f(false);
            m22640d(false);
            m22641e(false);
            m22638c(false);
            this.f23705s = new a();
            C7282p.m38198d().m38201a(this.f23705s);
            C7282p.m38198d().m38202a(602, 0, 0, null, 60000L);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m22641e(boolean z10) {
        m22624e("vdr_occurs_startpt", z10 ? "1" : "0");
    }

    /* JADX INFO: renamed from: f */
    public void m22642f(boolean z10) {
        m22624e("is_2_vdr", z10 ? "1" : "0");
    }

    /* JADX INFO: renamed from: g */
    public void m22643g(boolean z10) {
        this.f23706t = !z10;
        m22624e("nul_et", z10 ? "1" : "0");
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "StatisticsABVdrData";
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: n */
    public int mo22592n() {
        return 4;
    }

    /* JADX INFO: renamed from: s */
    public void m22644s() {
        int i10 = this.f23702p + 1;
        this.f23702p = i10;
        m22624e("yaw_cnt", Integer.toString(i10));
    }

    /* JADX INFO: renamed from: t */
    public void m22645t() {
        m22643g(true);
    }

    /* JADX INFO: renamed from: a */
    public void m22637a(RoutePlanNode routePlanNode) {
        this.f23707u = routePlanNode;
    }

    @Override // com.baidu.navisdk.module.abtest.model.AbstractC4942k
    /* JADX INFO: renamed from: b */
    public void mo22591b(Bundle bundle) {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.model.l$a */
    public class a extends C7282p.b {
        public a() {
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: a */
        public void mo20556a(Message message) {
            if (message.what != 602) {
                return;
            }
            C7282p.m38198d().m38200a(602);
            C4943l.this.m22633w();
            C4943l.this.m22632v();
            C7282p.m38198d().m38202a(602, 0, 0, null, 10000L);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("StatisticsABVdrData", "vdr abtest execute: " + hashCode());
            }
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: b */
        public String mo22646b() {
            return "StatisticsABVdrData";
        }

        @Override // com.baidu.navisdk.util.common.C7282p.b
        /* JADX INFO: renamed from: a */
        public void mo20555a() {
            m38206a(602);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m22640d(boolean z10) {
        m22624e("vdr_occurs_nav", z10 ? "1" : "0");
    }
}
