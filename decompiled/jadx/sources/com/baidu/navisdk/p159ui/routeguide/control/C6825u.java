package com.baidu.navisdk.p159ui.routeguide.control;

import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.pronavi.model.C5247c;
import com.baidu.navisdk.module.pronavi.model.C5248d;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.u */
/* JADX INFO: loaded from: classes3.dex */
public class C6825u {

    /* JADX INFO: renamed from: a */
    private C5247c f32411a;

    /* JADX INFO: renamed from: c */
    private d f32413c;

    /* JADX INFO: renamed from: b */
    private boolean f32412b = false;

    /* JADX INFO: renamed from: d */
    private final AbstractC6919t.e f32414d = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.u$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6825u.this.m34958a(false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.u$c */
    public class c extends C6920u.l {
        public c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C6825u.this.m34958a(true);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C6825u.this.m34958a(false);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C6825u.this.f32412b = false;
            C6825u.this.m34971f();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.u$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo34977a();

        /* JADX INFO: renamed from: b */
        void mo34978b();

        /* JADX INFO: renamed from: c */
        void mo34979c();
    }

    /* JADX INFO: renamed from: b */
    private void m34962b(C5248d c5248d) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionAvoidJam", "obtainDataFromEngine: " + c5248d);
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(c5248d.f25593a)) {
            bundle.putString("eventId", c5248d.f25593a);
        }
        bundle.putInt("sceneType", 1);
        if (!TextUtils.isEmpty(c5248d.f25602j)) {
            bundle.putString("routeMd5", c5248d.f25602j);
        }
        bundle.putInt("triggerSource", 0);
        bundle.putBoolean("onRoute", true);
        bundle.putInt("jamVer", c5248d.f25601i);
        bundle.putInt("jamIdx", c5248d.f25600h);
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("RGRoadConditionAvoidJam", "obtainDataFromEngine getRouteInfoInUniform: " + bundle);
        }
        BNRouteGuider.getInstance().getRouteInfoInUniform(16, 1, bundle);
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("RGRoadConditionAvoidJam", "obtainDataFromEngine bundle: " + bundle);
        }
        int i10 = bundle.getInt("auxRouteIdx", -1);
        String string = bundle.getString("avoidPanelContent", null);
        String string2 = bundle.getString("avoidPanelSubContent", null);
        C5247c c5247c = new C5247c(c5248d);
        this.f32411a = c5247c;
        c5247c.f25590b = i10;
        c5247c.f25592d = string2;
        c5247c.f25591c = string;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionAvoidJam", "obtainDataFromEngine: " + this.f32411a);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m34968c(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionAvoidJam", "notifyMap: " + z10);
        }
        if (!z10) {
            BNMapController.getInstance().recoveryHighLightRoute();
            BNMapController.getInstance().setMapFuncInfoPartRouteZoom(false, -1, -1, -1);
            BNMapController.getInstance().setLabelBreathing(this.f32411a.f25590b, false);
            return;
        }
        int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        BNMapController bNMapController = BNMapController.getInstance();
        C5248d c5248d = this.f32411a.f25589a;
        if (!bNMapController.setMapFuncInfoPartRouteZoom(true, c5248d.f25601i, selectRouteIdx, c5248d.f25600h)) {
            C6784b.m34169g0().m34244u().m37274c(false);
        }
        BNMapController.getInstance().setHighLightAvoidTrafficRoute(this.f32411a.f25590b);
        BNMapController.getInstance().setLabelBreathing(this.f32411a.f25590b, true);
    }

    /* JADX INFO: renamed from: d */
    private void m34969d() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGNearbySearchComponent").m19123a(10002).m19126a();
            c5978bM34245v.m29104a(true);
            c5978bM34245v.m29117h0();
        }
        C6828x.m34987a().m35213Y();
    }

    /* JADX INFO: renamed from: e */
    private boolean m34970e() {
        if (!C6823s.m34780f0().m34878b(103)) {
            if (!LogUtil.LOGGABLE) {
                return false;
            }
            LogUtil.m37974e("RGRoadConditionAvoidJam", "showAvoidJamPanel allowOperableNotificationShow false");
            return false;
        }
        this.f32412b = true;
        m34969d();
        String str = this.f32411a.f25591c;
        if (str == null) {
            str = "";
        }
        Spanned spannedFromHtml = Html.fromHtml(str);
        String str2 = this.f32411a.f25592d;
        String str3 = str2 != null ? str2 : "";
        C6920u c6920uM36277a = C6828x.m34987a().m35285f(103).m36311o(100).m36290e(30000).m36282b((CharSequence) str3).m36287c(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_ok)).m36283b(C7080b.m37807g(C4662R.string.nsdk_string_rg_faster_route_btn_cancle)).m36314p(true).m36276a(new c()).m36272a(new b()).mo35843a(this.f32414d).m36303k(2).m36277a(spannedFromHtml);
        if (!TextUtils.isEmpty(spannedFromHtml) || !TextUtils.isEmpty(str3)) {
            c6920uM36277a.m36288d(C7080b.m37806f(C4662R.drawable.nsdk_notification_route_recommend));
        }
        return c6920uM36277a.mo23955g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m34971f() {
        C6784b.m34169g0().m34199a(this.f32411a.f25590b);
        m34961b(3);
        if (this.f32411a.f25589a != null) {
            C7411b.m39083r().m39087a("3.16.2", "1", String.valueOf(this.f32411a.f25589a.f25595c), String.valueOf(this.f32411a.f25589a.f25594b));
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m34975a(C5248d c5248d) {
        this.f32411a = null;
        m34962b(c5248d);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionAvoidJam", "showAvoidJamPanel: " + this.f32411a);
        }
        C5247c c5247c = this.f32411a;
        if (c5247c == null || !c5247c.m24838a()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRoadConditionAvoidJam", "handleClickAvoidJam: handleDataException");
            }
            m34966c();
            return false;
        }
        if (TextUtils.isEmpty(this.f32411a.f25591c)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRoadConditionAvoidJam", "handleClickAvoidJam: panelTitle is null");
            }
            return false;
        }
        m34959a(true, 1);
        boolean zM34970e = m34970e();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionAvoidJam", "handleClickAvoidJam show result: " + zM34970e);
        }
        m34964b(true);
        m34968c(true);
        return true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.u$a */
    public class a extends AbstractC6919t.f {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.u$a$a, reason: collision with other inner class name */
        public class C21537a extends AbstractRunnableC7425b {
            public C21537a(a aVar, String str) {
                super(str);
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                C6823s.m34780f0().m34818O();
            }
        }

        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: a */
        public void mo34407a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRoadConditionAvoidJam", "RGMMNotificationBaseView.NotificationDisplayListener - onShowWithAnim");
            }
            if (C6825u.this.f32413c != null) {
                C6825u.this.f32413c.mo34977a();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34348b(boolean z10) {
            if (C6825u.this.f32412b) {
                C6825u.this.m34956a(-1, false);
                C7424a.m39137c(new C21537a(this, "RGRoadConditionAvoidJam"));
            }
            C6825u.this.f32413c = null;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: d */
        public void mo34408d() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRoadConditionAvoidJam", "RGMMNotificationBaseView.NotificationDisplayListener - onShowWithOutAnim");
            }
            if (C6825u.this.f32413c != null) {
                C6825u.this.f32413c.mo34977a();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            if (C6825u.this.f32413c != null) {
                C6825u.this.f32413c.mo34978b();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m34966c() {
        C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nsdk_rg_avoid_jam_data_exception_tip), false);
        m34959a(false, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m34974a(d dVar) {
        this.f32413c = dVar;
    }

    /* JADX INFO: renamed from: a */
    private void m34959a(boolean z10, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionAvoidJam", "notifyRouteEngine: " + z10 + SystemInfoUtil.COMMA + i10);
        }
        if (z10 && this.f32411a != null) {
            BNRoutePlaner.getInstance().m20372s(this.f32411a.f25590b);
        }
        JNIGuidanceControl.getInstance().setShowRouteChoose(i10, 9, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34956a(int i10, boolean z10) {
        d dVar = this.f32413c;
        if (dVar != null) {
            dVar.mo34979c();
        }
        this.f32412b = false;
        if (z10) {
            C6823s.m34780f0().m34916f(103);
        }
        m34964b(false);
        m34968c(false);
        m34959a(false, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34958a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionAvoidJam", "cancel: " + z10);
        }
        this.f32412b = false;
        m34961b(z10 ? 2 : 4);
        C6823s.m34780f0().m34818O();
        TTSPlayerControl.playTTS(C7080b.m37807g(C4662R.string.asr_rg_switch_route_cancel), 1);
        if (this.f32411a.f25589a != null) {
            C7411b.m39083r().m39087a("3.16.2", z10 ? "3" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON, String.valueOf(this.f32411a.f25589a.f25595c), String.valueOf(this.f32411a.f25589a.f25594b));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34972a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionAvoidJam", "hideAvoidJamPanel: " + this.f32412b);
        }
        if (this.f32412b) {
            m34961b(-1);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34973a(int i10) {
        C5247c c5247c;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionAvoidJam", "handleAvoidJamRouteDisappear: " + i10);
        }
        if (!this.f32412b || (c5247c = this.f32411a) == null || (i10 & ((int) Math.pow(2.0d, c5247c.f25590b))) == 0) {
            return;
        }
        m34961b(-1);
    }

    /* JADX INFO: renamed from: b */
    private void m34964b(boolean z10) {
        if (z10) {
            if (RGFSMTable.FsmState.BrowseMap.equals(RouteGuideFSM.getInstance().getTopState())) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
                return;
            }
            return;
        }
        C6784b.m34169g0().m34244u().m37279p();
    }

    /* JADX INFO: renamed from: b */
    private void m34961b(int i10) {
        m34956a(i10, true);
    }

    /* JADX INFO: renamed from: b */
    public boolean m34976b() {
        return this.f32412b;
    }
}
