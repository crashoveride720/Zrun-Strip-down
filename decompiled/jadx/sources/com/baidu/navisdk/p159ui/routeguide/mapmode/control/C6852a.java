package com.baidu.navisdk.p159ui.routeguide.mapmode.control;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.C4540a;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4585b;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4667c;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.abtest.model.C4943l;
import com.baidu.navisdk.module.pronavi.constant.C5236a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.data.model.C5482w;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.func.routeplan.InterfaceC5785a;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.control.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6852a implements InterfaceC6853a {

    /* JADX INFO: renamed from: b */
    private AbstractC7421f<String, String> f32598b;

    /* JADX INFO: renamed from: f */
    private boolean f32602f;

    /* JADX INFO: renamed from: g */
    private C4667c.e f32603g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC5785a f32604h;

    /* JADX INFO: renamed from: i */
    private C5482w f32605i;

    /* JADX INFO: renamed from: a */
    private boolean f32597a = false;

    /* JADX INFO: renamed from: c */
    private boolean f32599c = false;

    /* JADX INFO: renamed from: d */
    private boolean f32600d = false;

    /* JADX INFO: renamed from: e */
    private boolean f32601e = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.control.a$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C6852a.this.m35408j();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.control.a$b */
    public class b implements InterfaceC5785a {
        public b() {
        }

        @Override // com.baidu.navisdk.pronavi.logic.func.routeplan.InterfaceC5785a
        /* JADX INFO: renamed from: a */
        public boolean mo28263a(C4585b c4585b) {
            if (!C6852a.this.f32597a) {
                return false;
            }
            EnumC7268i.PRO_NAV.m38104a("calcRoute isInterceptRecalRouteOnVdrGuide ");
            BNRoutePlaner.getInstance().m20486a(new C4587d(c4585b), 3, 5300);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.control.a$c */
    public class c implements AbstractC6919t.d {
        public c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.d
        public void onDismiss() {
            C6852a.this.f32600d = false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.control.a$d */
    public class d extends C6920u.l {
        public d(C6852a c6852a) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.control.a$e */
    public class e extends AbstractC7421f<String, String> {
        public e(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C6852a.this.m35393x();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.control.a$f */
    public class f implements C4667c.e {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.control.a$f$a */
        public class a extends C4667c.a {
            public a() {
            }

            @Override // com.baidu.navisdk.framework.C4667c.a
            /* JADX INFO: renamed from: a */
            public boolean mo21101a(C4667c.e eVar, int i10, Object obj) {
                C6852a.this.m35408j();
                C7411b.m39083r().mo21702a("3.x.a.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                return true;
            }
        }

        public f() {
        }

        @Override // com.baidu.navisdk.framework.C4667c.e
        /* JADX INFO: renamed from: a */
        public C4667c.c mo21114a() {
            C4667c.c cVar = new C4667c.c(C6852a.this.f32603g);
            a aVar = new a();
            cVar.m21113b((Integer) 13, (C4667c.a) aVar).m21113b((Integer) 15, (C4667c.a) aVar).m21113b((Integer) 16, (C4667c.a) aVar).m21108a(12, (C4667c.a) aVar).m21109a((Integer) 11, (C4667c.a) aVar).m21109a((Integer) 14, (C4667c.a) aVar).m21112b(15, aVar).m21110a(RGFSMTable.FsmState.Voice, aVar);
            return cVar;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.control.a$g */
    public class g extends AbstractC6919t.f {
        public g() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34347a(boolean z10) {
            super.mo34347a(z10);
            C6852a.this.f32602f = true;
            C4667c.m21096b().m21098a(C6852a.this.f32603g);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34348b(boolean z10) {
            super.mo34348b(z10);
            C4667c.m21096b().m21100b(C6852a.this.f32603g);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.control.a$h */
    public class h implements AbstractC6919t.d {
        public h() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.d
        public void onDismiss() {
            C4667c.m21096b().m21100b(C6852a.this.f32603g);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.control.a$i */
    public class i extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f32614a;

        public i(Activity activity) {
            this.f32614a = activity;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C7411b.m39083r().mo21702a("3.x.a.1", "3");
            C7411b.m39083r().mo21702a("3.x.b.1", "3");
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C7411b.m39083r().mo21702a("3.x.b.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            C6852a.this.m35408j();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C7411b.m39083r().mo21702a("3.x.b.1", "1");
            try {
                if (this.f32614a != null) {
                    this.f32614a.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                }
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("", e10.toString());
                }
            }
        }
    }

    public C6852a(C5978b c5978b, C5758a c5758a) {
        new a("ExitRouteSearchMode", null);
        this.f32604h = new b();
        this.f32605i = null;
        LogUtil.m37974e("VdrModeGuide", "RGMMVdrController,construct:" + c5978b);
        if (c5978b != null) {
            this.f32605i = (C5482w) c5978b.m25968b(C5482w.class);
        }
        m35387r();
    }

    /* JADX INFO: renamed from: b */
    private void m35376b(int i10, int i11) {
        C5978b c5978bM34245v;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "openVdrMode isOpenVdrMode: " + this.f32597a + "vdrType:" + i11);
        }
        this.f32597a = true;
        m35391v();
        if (m35389t() && (c5978bM34245v = C6784b.m34169g0().m34245v()) != null) {
            c5978bM34245v.m26210z().mo37326a(3, 0, 0, null);
        }
        C4943l.m22634x().m22642f(true);
        if (i11 == 2) {
            C4943l.m22634x().m22640d(true);
        } else if (i11 == 1) {
            C4943l.m22634x().m22641e(true);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m35380c(int i10, int i11) {
        C5482w c5482w = this.f32605i;
        if (c5482w != null) {
            c5482w.m26659a(i10, i11);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m35381l() {
        if (this.f32598b != null) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f32598b, false);
            this.f32598b = null;
        }
    }

    /* JADX INFO: renamed from: m */
    private void m35382m() {
        String topState = RouteGuideFSM.getInstance().getTopState();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "exitHudModeIfNeed currentState:" + topState);
        }
        if (RGFSMTable.FsmState.HUD.equals(topState) || RGFSMTable.FsmState.HUDMirror.equals(topState)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_BACK);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m35383n() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "exitVdrMode isOpenVdrMode: " + this.f32597a);
        }
        this.f32597a = false;
        m35395z();
        m35380c(-1, 0);
        m35381l();
        m35386q();
        this.f32601e = false;
    }

    /* JADX INFO: renamed from: o */
    private String m35384o() {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: p */
    private int m35385p() {
        C5482w c5482w = this.f32605i;
        if (c5482w != null) {
            return c5482w.m26662c().m26665a();
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    private void m35386q() {
        if (this.f32600d) {
            this.f32600d = false;
            C6823s.m34780f0().m34916f(UMErrorCode.E_UM_BE_ERROR_WORK_MODE);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m35387r() {
        this.f32603g = new f();
    }

    /* JADX INFO: renamed from: s */
    private void m35388s() {
        if (this.f32598b == null) {
            this.f32598b = new e("RGMMVdrController-showNotifTask", null);
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m35389t() {
        C4330h c4330hM19126a;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c4330hM19126a = c5978bM34245v.m20786j().m19141e("RGBottomBarStatusComponent").m19123a(ErrorCode.MSP_ERROR_INVALID_PARA).m19126a()) == null) {
            return false;
        }
        return c4330hM19126a.m19165b("resultA");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004c  */
    /* JADX INFO: renamed from: u */
    private void m35390u() {
        Drawable drawable;
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(23, 0, bundle);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "handlerVdrMiddleLowInStart: " + bundle);
        }
        String string = bundle.getString("vdrRoadName", " ");
        int i10 = bundle.getInt("routeType", 0);
        String string2 = bundle.getString("nextRoadName");
        if (i10 != 0) {
            int[] iArr = C5236a.f25544b;
            if (i10 < iArr.length) {
                drawable = JarUtils.getResources().getDrawable(iArr[i10]);
            } else {
                drawable = null;
            }
        } else {
            drawable = null;
        }
        C5482w c5482w = this.f32605i;
        if (c5482w != null) {
            c5482w.m26660a(string, string2, drawable);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m35391v() {
        RGRoutePlanFunc rGRoutePlanFunc;
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) {
            return;
        }
        rGRoutePlanFunc.m28229a(this.f32604h);
    }

    /* JADX INFO: renamed from: w */
    public static void m35392w() {
        try {
            int vDRSwitchStatus = JNIGuidanceControl.getInstance().getVDRSwitchStatus(2);
            int vDRSwitchStatus2 = JNIGuidanceControl.getInstance().getVDRSwitchStatus(3);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("net_vdr_abtest_switch", vDRSwitchStatus);
            jSONObject.put("net_vdr_parkingarea_switch", vDRSwitchStatus2);
            jSONObject.put("vdr_navi_debug_switch", BNSettingManager.getGpsCloseVdrFunctionNormal());
            C4540a.m20103a(jSONObject);
        } catch (Exception e10) {
            e10.printStackTrace();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("VdrModeGuide", "sendVDRABTestSwitchToLocSDK Exception: " + e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public void m35393x() {
        String strM35384o = m35384o();
        boolean zM35375a = m35375a(strM35384o);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "showContinueVdrLocationLowNotification isShow: " + zM35375a);
        }
        if (zM35375a) {
            if (!C6823s.m34780f0().m34878b(UMErrorCode.E_UM_BE_ERROR_WORK_MODE)) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("VdrModeGuide", "showContinueVdrLocationLowNotification allowOperableNotificationShow false");
                    return;
                }
                return;
            }
            boolean zMo23955g = C6828x.m34987a().m35285f(UMErrorCode.E_UM_BE_ERROR_WORK_MODE).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_notification_vdr_location_low_icon)).m36311o(100).m36290e(20000).m36277a(JarUtils.getResources().getString(C4662R.string.nsdk_vdr_long_time_low)).m36303k(2).m36287c(JarUtils.getResources().getString(C4662R.string.nsdk_string_common_alert_i_know)).m36276a(new d(this)).m36274a(new c()).mo23955g();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("VdrModeGuide", "showContinueVdrLocationLowNotification result: " + zMo23955g);
            }
            this.f32600d = zMo23955g;
            if (zMo23955g) {
                TTSPlayerControl.playTTS(JarUtils.getResources().getString(C4662R.string.nsdk_vdr_long_time_low), 1);
                BNCommSettingManager.getInstance().setVdrLowNotificationShowDate(strM35384o);
                C7411b.m39083r().m39089b("11.0.2.2");
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private void m35394y() {
        if (this.f32598b != null) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f32598b, false);
        }
        boolean zM35375a = m35375a(m35384o());
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "startShowNotification isShow: " + zM35375a);
        }
        if (zM35375a) {
            m35388s();
            C7418c.m39119a().mo39124a(this.f32598b, new C7420e(2, 0), 30000L);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m35395z() {
        RGRoutePlanFunc rGRoutePlanFunc;
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) {
            return;
        }
        rGRoutePlanFunc.m28251b(this.f32604h);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    /* JADX INFO: renamed from: D */
    public void mo35396D(Message message) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "onVDRAbtestStatic: " + message);
        }
        C4943l.m22634x().m22638c(true);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    /* JADX INFO: renamed from: a */
    public void mo35398a(Message message) {
        int iM35385p = m35385p();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "onVdrGuideForLostGps 当前vdr状态: " + m35371a(message.arg1) + ", vdr类型:" + message.arg2 + ",上次vdrState:" + m35371a(iM35385p));
        }
        int i10 = message.arg1;
        int i11 = message.arg2;
        if (i10 == 5) {
            m35390u();
        } else {
            C5482w c5482w = this.f32605i;
            if (c5482w != null) {
                c5482w.m26661b();
            }
        }
        m35380c(i10, i11);
        if (iM35385p == 5 && i10 != 5) {
            C6828x.m34987a().m35342r(false);
        }
        m35372a(iM35385p, i10);
        if (i10 == 0) {
            m35383n();
            return;
        }
        if (i10 == 1 || i10 == 2) {
            m35381l();
            m35386q();
            m35376b(i10, i11);
            return;
        }
        if (i10 == 3) {
            m35382m();
            m35381l();
            m35386q();
            m35376b(i10, i11);
            return;
        }
        if (i10 == 4) {
            m35376b(i10, i11);
            if (LogUtil.LOGGABLE) {
                this.f32599c = message.arg2 == -113;
            }
            m35382m();
            return;
        }
        if (i10 != 5) {
            return;
        }
        if (this.f32605i != null) {
            C6929b0.m36405D().m36428d().m36586a(this.f32605i.m26664e().m26672b(), this.f32605i.m26664e().m26669a());
        }
        m35382m();
        m35376b(i10, i11);
        C6828x.m34987a().m35342r(true);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    /* JADX INFO: renamed from: d */
    public boolean mo35402d() {
        return this.f32597a;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    /* JADX INFO: renamed from: e */
    public boolean mo35403e() {
        return this.f32597a;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    /* JADX INFO: renamed from: f */
    public boolean mo35404f() {
        int iM35385p = m35385p();
        return iM35385p == 3 || iM35385p == 4 || iM35385p == 5;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    /* JADX INFO: renamed from: g */
    public String mo35405g() {
        C5482w c5482w = this.f32605i;
        if (c5482w != null) {
            return c5482w.m26664e().m26674c();
        }
        return null;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    /* JADX INFO: renamed from: h */
    public void mo35406h() {
        int iM35409k = m35409k();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("VdrModeGuide", "showWifiStateNotification ret:" + iM35409k);
        }
        if (iM35409k == 0) {
            C7411b.m39083r().mo21702a("3.x.a.1", "1");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    /* JADX INFO: renamed from: i */
    public Drawable mo35407i() {
        C5482w c5482w = this.f32605i;
        if (c5482w != null) {
            return c5482w.m26664e().m26672b();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public void m35408j() {
        C6823s.m34780f0().m34807A();
    }

    /* JADX INFO: renamed from: k */
    public int m35409k() {
        if (this.f32602f) {
            return -1;
        }
        Activity activityM34220c = C6784b.m34169g0().m34220c();
        if (activityM34220c == null) {
            activityM34220c = C4665a.m20958c().m20961b();
        }
        if (activityM34220c == null || activityM34220c.isFinishing()) {
            return -2;
        }
        if (!C6823s.m34780f0().m34878b(131)) {
            return -3;
        }
        int iM37260a = C7009d.m37259b().m37260a();
        if (iM37260a != 0) {
            return iM37260a;
        }
        g gVar = new g();
        h hVar = new h();
        C6823s.m34780f0().m34844a(new i(activityM34220c), gVar, hVar);
        return 0;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    public void onDestroy() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "onDestroy: ");
        }
        this.f32597a = false;
        C5482w c5482w = this.f32605i;
        if (c5482w != null) {
            c5482w.m26661b();
        }
        m35380c(-1, 0);
        m35381l();
        this.f32600d = false;
        this.f32601e = false;
        m35408j();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    /* JADX INFO: renamed from: c */
    public void mo35401c() {
        m35394y();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    /* JADX INFO: renamed from: b */
    public boolean mo35400b() {
        return this.f32601e;
    }

    /* JADX INFO: renamed from: a */
    private boolean m35375a(String str) {
        String vdrLowNotificationShowDate = BNCommSettingManager.getInstance().getVdrLowNotificationShowDate();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "isShowOperableNotification lastDate: " + vdrLowNotificationShowDate + ", currentDate: " + str + ",isTestNotification:" + this.f32599c);
        }
        return (LogUtil.LOGGABLE && this.f32599c) || TextUtils.isEmpty(vdrLowNotificationShowDate) || !vdrLowNotificationShowDate.equals(str);
    }

    /* JADX INFO: renamed from: a */
    private String m35371a(int i10) {
        if (i10 == 0) {
            return "(vdr退出)";
        }
        if (i10 == 1) {
            return "(vdr高)";
        }
        if (i10 == 2) {
            return "(vdr中)";
        }
        if (i10 == 3) {
            return "(vdr低)";
        }
        if (i10 != 4) {
            return i10 != 5 ? "(vdr未知)" : "(vdr起点中低)";
        }
        return "(vdr极低)";
    }

    /* JADX INFO: renamed from: a */
    private void m35372a(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "hideWeatherAllViewIfNeed lastVdrState: " + i10 + ", nowVdrState:" + i11);
        }
        if (i10 == i11 || i10 != -1 || i11 == 0) {
            return;
        }
        C4667c.m21096b().m21099a(16, 14);
        if (C6949t.m36781t().m36804j()) {
            C6949t.m36781t().m36800f();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    /* JADX INFO: renamed from: a */
    public int mo35397a() {
        return m35385p();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.iview.InterfaceC6853a
    /* JADX INFO: renamed from: a */
    public void mo35399a(boolean z10) {
        this.f32601e = z10;
    }
}
