package com.baidu.navisdk.comapi.trajectory;

import android.os.Bundle;
import com.baidu.mapframework.location.LocationChangeListener;
import com.baidu.mapframework.location.LocationManager;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.jni.model.TrajectoryRecordConfig;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.UUID;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.h */
/* JADX INFO: loaded from: classes2.dex */
public class C4604h extends AbstractC4597a {

    /* JADX INFO: renamed from: i */
    private final C4601e f22018i = new C4601e();

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.h$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f22019a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ EnumC4608l f22020b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, boolean z10, EnumC4608l enumC4608l) {
            super(str, str2);
            this.f22019a = z10;
            this.f22020b = enumC4608l;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            try {
                int iM20670a = C4604h.this.m20670a(this.f22019a, this.f22020b);
                C7411b c7411bM39083r = C7411b.m39083r();
                c7411bM39083r.m39086a("8.2.3", "" + this.f22020b.m20687a(), "" + iM20670a);
                EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
                if (!enumC7268i.m38120d()) {
                    return null;
                }
                enumC7268i.m38122e(C4604h.this.mo20631b(), "startRecordCarNavi ret:" + iM20670a);
                return null;
            } catch (Throwable th2) {
                EnumC7268i enumC7268i2 = EnumC7268i.TRAJECTORY;
                if (!enumC7268i2.m38120d()) {
                    return null;
                }
                enumC7268i2.m38122e(C4604h.this.mo20631b(), "startRecordCarNavi-->inner task exception:" + th2);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.h$b */
    public class b implements LocationChangeListener {
        public b(C4604h c4604h) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.h$c */
    public class c extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ EnumC4608l f22022a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, EnumC4608l enumC4608l) {
            super(str, str2);
            this.f22022a = enumC4608l;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            try {
                int iM20671c = C4604h.this.m20671c(this.f22022a);
                C7411b c7411bM39083r = C7411b.m39083r();
                c7411bM39083r.m39086a("8.2.4", "" + this.f22022a.m20687a(), "" + iM20671c);
                EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
                if (!enumC7268i.m38120d()) {
                    return null;
                }
                enumC7268i.m38122e(C4604h.this.mo20631b(), "endRecordCarNavi,ret:" + iM20671c);
                return null;
            } catch (Throwable th2) {
                EnumC7268i enumC7268i2 = EnumC7268i.TRAJECTORY;
                if (!enumC7268i2.m38117c()) {
                    return null;
                }
                enumC7268i2.m38116c(C4604h.this.mo20631b(), "endRecordCarNavi,e:" + th2);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m20670a(boolean z10, EnumC4608l enumC4608l) {
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo20631b(), "startRecordCarNaviInner() --> selfRegisterLocation = " + z10 + " trajectoryType = " + enumC4608l);
        }
        if (!this.f21974d) {
            return -17;
        }
        if (this.f21975e) {
            return -16;
        }
        if (this.f21976f) {
            return -15;
        }
        if (this.f21977g) {
            return -14;
        }
        if (!this.f22018i.m20646a()) {
            return -13;
        }
        this.f22018i.m20649c(false);
        if (this.f22018i.m20648b()) {
            enumC7268i.m38122e(mo20631b(), "startRecordCarNaviInner isRecordStart failed");
            return -12;
        }
        boolean z11 = C5044f.m23195c().f24119c.f24283c;
        C4927f c4927fM20502h = BNRoutePlaner.getInstance().m20502h();
        RoutePlanNode routePlanNodeM22523o = c4927fM20502h == null ? null : c4927fM20502h.m22523o();
        String strMo20631b = mo20631b();
        StringBuilder sb2 = new StringBuilder("startNodeName=");
        sb2.append(routePlanNodeM22523o != null ? routePlanNodeM22523o.mName : null);
        enumC7268i.m38122e(strMo20631b, sb2.toString());
        int iStartRecordCarNavi = -1;
        if (routePlanNodeM22523o != null) {
            try {
                iStartRecordCarNavi = JNITrajectoryControl.sInstance.startRecordCarNavi(new TrajectoryRecordConfig(UUID.randomUUID().toString(), "", routePlanNodeM22523o.mName, enumC4608l.m20687a(), false, "", z11));
                enumC7268i.m38122e(mo20631b(), "startRecordCarNaviInner " + routePlanNodeM22523o.mName + SystemInfoUtil.COMMA);
            } catch (Exception e10) {
                EnumC7268i enumC7268i2 = EnumC7268i.TRAJECTORY;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(mo20631b(), "startRecordCarNaviInner e:" + e10);
                }
            }
        }
        this.f21977g = true;
        this.f22018i.m20650d(true);
        boolean z12 = C5044f.m23195c().f24119c.f24281b;
        EnumC7268i.TRAJECTORY.m38122e(mo20631b(), "startRecordCarNaviInner,recordopen = " + z12);
        if (z10 && z12 && this.f21973c == null) {
            this.f21973c = new b(this);
            LocationManager.getInstance().addLocationChangeLister(this.f21973c);
        }
        return iStartRecordCarNavi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public int m20671c(EnumC4608l enumC4608l) {
        String str;
        String str2;
        int iEndRecordCarNavi;
        if (!this.f21977g) {
            return -13;
        }
        if (!this.f21974d) {
            return -10;
        }
        if (this.f21975e) {
            return -11;
        }
        if (this.f21973c != null) {
            LocationManager.getInstance().removeLocationChangeLister(this.f21973c);
            this.f21973c = null;
        }
        C4927f c4927fM20502h = BNRoutePlaner.getInstance().m20502h();
        RoutePlanNode routePlanNodeM22508g = c4927fM20502h != null ? c4927fM20502h.m22508g() : null;
        if (BNRoutePlaner.getInstance().m20494d() == 20) {
            str = "1";
        } else if (BNRoutePlaner.getInstance().m20494d() == 21) {
            str = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        } else {
            str = (routePlanNodeM22508g == null || (str2 = routePlanNodeM22508g.mUID) == null || str2.length() <= 0) ? "" : routePlanNodeM22508g.mUID;
        }
        try {
            iEndRecordCarNavi = JNITrajectoryControl.sInstance.endRecordCarNavi(routePlanNodeM22508g != null ? routePlanNodeM22508g.mName : "未知", str, C5255k.f25693c, new Bundle());
        } catch (Exception unused) {
            iEndRecordCarNavi = -1;
        }
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo20631b(), "endRecordCarNavi,engine-ret" + iEndRecordCarNavi);
        }
        this.f21977g = false;
        this.f22018i.m20650d(false);
        this.f21971a = iEndRecordCarNavi;
        return iEndRecordCarNavi;
    }

    /* JADX INFO: renamed from: b */
    public void m20675b(EnumC4608l enumC4608l) {
        m20673a(enumC4608l, true, true);
    }

    /* JADX INFO: renamed from: e */
    public C4601e m20676e() {
        return this.f22018i;
    }

    @Override // com.baidu.navisdk.comapi.trajectory.AbstractC4597a
    /* JADX INFO: renamed from: b */
    public String mo20631b() {
        return "BNTrajectoryRecordOutNaviLogicController";
    }

    /* JADX INFO: renamed from: a */
    public void m20673a(EnumC4608l enumC4608l, boolean z10, boolean z11) {
        this.f21974d = z10;
        this.f21976f = m20633c();
        this.f21975e = m20634d();
        this.f21971a = -1;
        C7418c.m39119a().mo18734b(new a("startRecord-out-navi", null, z11, enumC4608l), new C7420e(1, 0));
    }

    /* JADX INFO: renamed from: a */
    public void m20672a(EnumC4608l enumC4608l) {
        m20674a("", enumC4608l);
    }

    /* JADX INFO: renamed from: a */
    public void m20674a(String str, EnumC4608l enumC4608l) {
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo20631b(), "endRecordCarNavi,source:" + str + ",trajectoryType:" + enumC4608l);
        }
        C7418c.m39119a().mo18734b(new c("endRecord-out-navi", null, enumC4608l), new C7420e(1, 0));
    }
}
