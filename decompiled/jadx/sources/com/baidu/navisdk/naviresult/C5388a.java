package com.baidu.navisdk.naviresult;

import android.os.Message;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.comapi.trajectory.C4600d;
import com.baidu.navisdk.comapi.trajectory.EnumC4607k;
import com.baidu.navisdk.comapi.trajectory.EnumC4608l;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;

/* JADX INFO: renamed from: com.baidu.navisdk.naviresult.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5388a {

    /* JADX INFO: renamed from: a */
    private final C5389b f26355a;

    /* JADX INFO: renamed from: b */
    private boolean f26356b;

    /* JADX INFO: renamed from: c */
    private boolean f26357c;

    /* JADX INFO: renamed from: d */
    private boolean f26358d;

    /* JADX INFO: renamed from: e */
    private final AbstractHandlerC4544d f26359e;

    /* JADX INFO: renamed from: com.baidu.navisdk.naviresult.a$a */
    public class a extends AbstractHandlerC7427b {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4107);
            observe(4116);
            observe(4153);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNNaviResultController", "handleMessage,msg.what:" + message.what + ",msg.arg1:" + message.arg1 + ",msg.arg2:" + message.arg2 + ",msg.obj:" + message.obj);
            }
            int i10 = message.what;
            if (i10 == 4107) {
                if (!C5388a.this.f26356b || C5388a.this.f26357c) {
                    return;
                }
                C5388a.this.f26357c = true;
                C5388a.this.f26355a.m25916a(message.arg1);
                C5388a.this.f26355a.m25917a(message.arg2 * 1000);
                return;
            }
            if (i10 != 4116) {
                if (i10 != 4153) {
                    return;
                }
                C5388a.this.f26356b = true;
            } else if (message.arg1 == 1) {
                C5388a.this.f26356b = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.naviresult.a$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f26361a;

        static {
            int[] iArr = new int[EnumC4608l.values().length];
            f26361a = iArr;
            try {
                iArr[EnumC4608l.TRAJECTORY_FROM_COMMUTE_GUIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26361a[EnumC4608l.TRAJECTORY_FROM_EDOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26361a[EnumC4608l.TRAJECTORY_FROM_EDOG_TRUCK_CHALLENGE_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.naviresult.a$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private static final C5388a f26362a = new C5388a(null);
    }

    private C5388a() {
        this.f26356b = false;
        this.f26357c = false;
        this.f26358d = false;
        this.f26359e = new a("NRC");
        this.f26355a = new C5389b();
    }

    /* JADX INFO: renamed from: a */
    private static int m25895a(C4906l c4906l, RoutePlanNode routePlanNode) {
        if (c4906l == null || routePlanNode == null) {
            return -1;
        }
        return (int) C7283p0.m38208a(c4906l.f23359b * 100000.0d, c4906l.f23358a * 100000.0d, routePlanNode.getLongitudeE6(), routePlanNode.getLatitudeE6());
    }

    /* JADX INFO: renamed from: b */
    private boolean m25901b(EnumC4607k enumC4607k) {
        if (!EnumC4802b.FUNC_ENTER_NAVI_RESULT_PAGE.m21675b()) {
            EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNNaviResultController", "checkShouldEnterNaviResultPage FUNC_ENTER_NAVI_RESULT_PAGE");
            }
            return false;
        }
        if (!m25907f().m25909a().m25933j()) {
            return m25906e();
        }
        long trajectoryLength = JNITrajectoryControl.sInstance.getTrajectoryLength(JNITrajectoryControl.sInstance.getCurrentUUID());
        EnumC7268i enumC7268i2 = EnumC7268i.TRAJECTORY;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BNNaviResultController", "checkShouldEnterNaviResultPage isDestArrived curMilea " + trajectoryLength);
        }
        return trajectoryLength > 200;
    }

    /* JADX INFO: renamed from: e */
    private boolean m25906e() {
        long trajectoryLength = JNITrajectoryControl.sInstance.getTrajectoryLength(JNITrajectoryControl.sInstance.getCurrentUUID());
        int iM25915a = m25907f().m25909a().m25915a();
        double d10 = iM25915a == 0 ? 0.0d : trajectoryLength / ((double) iM25915a);
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNNaviResultController", "checkPastDistance,curMilea: " + trajectoryLength + ", planedDist: " + iM25915a + ", percentage: " + d10);
        }
        if (trajectoryLength > 500) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNNaviResultController", "checkPastDistance,true(距离大于10KM)");
            }
            return true;
        }
        if (trajectoryLength <= 200 || d10 <= 0.1d) {
            return false;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNNaviResultController", "checkPastDistance,true(距离大于200m 且超过全程的10%)");
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static C5388a m25907f() {
        return c.f26362a;
    }

    /* JADX INFO: renamed from: g */
    public static int m25908g() {
        C4906l c4906lM38704a = C7365g.m38703j().m38704a();
        RoutePlanNode routePlanNodeM22508g = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g();
        RoutePlanNode routePlanNodeM25928e = m25907f().f26355a.m25928e();
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNNaviResultController", "getWalkNaviRemainDist,originalEndNode: " + routePlanNodeM25928e);
        }
        if (routePlanNodeM25928e != null) {
            routePlanNodeM22508g = routePlanNodeM25928e;
        }
        if (routePlanNodeM22508g == null || routePlanNodeM22508g.getLatitudeE6() == 0 || routePlanNodeM22508g.getLongitudeE6() == 0 || c4906lM38704a == null || c4906lM38704a.f23359b == -1.0d || c4906lM38704a.f23358a == -1.0d) {
            return -1;
        }
        int iM25895a = m25895a(c4906lM38704a, routePlanNodeM22508g);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNNaviResultController", "getWalkNaviRemainDist,sphereDist: " + iM25895a);
        }
        return iM25895a;
    }

    /* JADX INFO: renamed from: c */
    public void m25912c() {
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNNaviResultController", "reset");
        }
        this.f26356b = false;
        this.f26357c = false;
        this.f26355a.m25935l();
        C4929a.m22560i().m22579d();
        C7439b.m39159b(this.f26359e);
    }

    /* JADX INFO: renamed from: d */
    public C5388a m25913d() {
        this.f26358d = false;
        return this;
    }

    public /* synthetic */ C5388a(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public C5389b m25909a() {
        return this.f26355a;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m25896a(int i10) {
        return i10 >= 50 && i10 <= 1000;
    }

    /* JADX INFO: renamed from: a */
    public boolean m25910a(EnumC4608l enumC4608l, EnumC4607k enumC4607k) {
        return m25902b(enumC4608l, enumC4607k);
    }

    /* JADX INFO: renamed from: a */
    private boolean m25897a(EnumC4607k enumC4607k) {
        if (EnumC4607k.END_RECORD_REASON_ARRIVE_DEST == enumC4607k) {
            return true;
        }
        return m25906e();
    }

    /* JADX INFO: renamed from: b */
    public void m25911b() {
        C7439b.m39156a(this.f26359e);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m25900b(int i10) {
        return m25896a(i10) && (C5232a.f25532j != 2);
    }

    /* JADX INFO: renamed from: b */
    private boolean m25902b(EnumC4608l enumC4608l, EnumC4607k enumC4607k) {
        if (C4600d.m20641c().m20643a().m20633c()) {
            this.f26358d = false;
        } else {
            int i10 = b.f26361a[enumC4608l.ordinal()];
            if (i10 == 1) {
                this.f26358d = m25897a(enumC4607k);
            } else if (i10 != 2 && i10 != 3) {
                this.f26358d = m25901b(enumC4607k);
            } else {
                this.f26358d = false;
            }
        }
        return this.f26358d;
    }
}
