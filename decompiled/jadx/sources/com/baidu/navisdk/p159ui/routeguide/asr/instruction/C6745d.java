package com.baidu.navisdk.p159ui.routeguide.asr.instruction;

import android.media.AudioManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.asr.AbstractC4334a;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.EnumC4335b;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4346d;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.comapi.tts.C4623e;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.framework.interfaces.locationshare.InterfaceC4706a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4725j;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.module.abtest.model.C4943l;
import com.baidu.navisdk.module.asr.C4977g;
import com.baidu.navisdk.module.asr.C4978h;
import com.baidu.navisdk.module.asr.busi.C4970d;
import com.baidu.navisdk.module.asr.busi.C4971e;
import com.baidu.navisdk.module.asr.instructions.C4980b;
import com.baidu.navisdk.module.international.C5101a;
import com.baidu.navisdk.module.routepreference.C5265d;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6739b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6769b;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6771d;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6772e;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6773f;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6774g;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.p164j.C6776b;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6820p;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.pronavi.base.RGDefaultBaseUiFrame;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.data.model.C5460c;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.jmode.asr.EnumC5683b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.logic.service.settings.InterfaceC5873a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.multimap.RGMultiMapComponent;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.uiframe.UiModule;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7278n;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.base.MsgField;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.component.audio.AudioConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6745d {

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$a */
    public class a extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            if (C7050b.m37610r()) {
                return C4980b.m22799b(C7080b.m37807g(C4662R.string.bnav_rg_hd_navi_no_support_xd_tip));
            }
            C4980b.m22796a("3.c.j.9.2");
            BNCommSettingManager.getInstance().setSimpleGuideMode(0);
            C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
            if (c5758aM34233j != null) {
                c5758aM34233j.m20786j().m19141e("RGGuidePanelModelService").m19123a(MsgField.IMSG_DEVICE_NOT_SUPPORT).m19124a((Object) 0).m19126a();
            }
            C6828x.m34987a().m35179L1();
            BNMapController.getInstance().setSimpleModeGuide(!C7050b.m37611s());
            C6821q.m34723c().m34730b();
            return C4980b.m22799b("已切换经典诱导面板");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$a0 */
    public class a0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            if (C6744c.m33943c()) {
                return null;
            }
            BNSettingManager.setFirstRefreshRoute(false);
            C4980b.m22796a("3.c.j.7.8");
            if (JNIGuidanceControl.getInstance().getViaCnt() >= 1) {
                return C4980b.m22799b("添加途经点后不支持该功能");
            }
            C6954y.m36851z().m36856a(true);
            C6784b.m34169g0().m34238o().mo21290c();
            return C4980b.m22792a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$a1 */
    public class a1 extends AbstractC6742a {
        public a1(C5978b c5978b) {
            super(c5978b);
        }

        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            InterfaceC5873a interfaceC5873a;
            if (m33936b()) {
                return C4980b.m22799b(C7080b.m37807g(C4662R.string.bnav_rg_hd_navi_no_support_xd_tip));
            }
            C5978b c5978bM33935a = m33935a();
            if (c5978bM33935a != null && (interfaceC5873a = (InterfaceC5873a) c5978bM33935a.m25971e("RGSettingsService")) != null) {
                interfaceC5873a.mo28581a(1);
            }
            C7411b.m39083r().m39087a("3.5.1", "", null, "4");
            C4980b.m22796a("3.c.j.8.7");
            return C4980b.m22799b(C7080b.m37807g(C4662R.string.asr_rg_into_car_3d));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$b */
    public class b extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            if (C7050b.m37610r()) {
                return C4980b.m22799b(C7080b.m37807g(C4662R.string.bnav_rg_hd_navi_no_support_xd_tip));
            }
            C4980b.m22796a("3.c.j.9.3");
            BNCommSettingManager.getInstance().setSimpleGuideMode(1);
            C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
            if (c5758aM34233j != null) {
                c5758aM34233j.m20786j().m19141e("RGGuidePanelModelService").m19123a(MsgField.IMSG_DEVICE_NOT_SUPPORT).m19124a((Object) 1).m19126a();
            }
            C6828x.m34987a().m35179L1();
            BNMapController.getInstance().setSimpleModeGuide(true ^ C7050b.m37611s());
            C6821q.m34723c().m34730b();
            return C4980b.m22799b("已切换简约诱导面板");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$b0 */
    public class b0 extends AbstractC6742a {
        public b0(C5978b c5978b) {
            super(c5978b);
        }

        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4338e.m19198E().m19241d();
            C5978b c5978bM33935a = m33935a();
            if (c5978bM33935a != null) {
                c5978bM33935a.m20786j().m19141e("RGSettingPageComponent").m19123a(10005).m19124a((Object) 2).m19126a();
            }
            InterfaceC4725j interfaceC4725jM34237n = C6784b.m34169g0().m34237n();
            if (interfaceC4725jM34237n != null) {
                interfaceC4725jM34237n.m21319b();
            }
            TTSPlayerControl.playXDTTSText(JarUtils.getResources().getString(C4662R.string.nsdk_string_open_more_setting), 1);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$b1 */
    public class b1 extends AbstractC6742a {
        public b1(C5978b c5978b) {
            super(c5978b);
        }

        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            InterfaceC5873a interfaceC5873a;
            if (m33936b()) {
                return C4980b.m22799b(C7080b.m37807g(C4662R.string.bnav_rg_hd_navi_no_support_xd_tip));
            }
            C6784b c6784bM34169g0 = C6784b.m34169g0();
            if (c6784bM34169g0 != null) {
                C5978b c5978bM34245v = c6784bM34169g0.m34245v();
                if (c5978bM34245v != null && (interfaceC5873a = (InterfaceC5873a) c5978bM34245v.m25971e("RGSettingsService")) != null) {
                    interfaceC5873a.mo28581a(2);
                }
            } else {
                EnumC7268i.ASR.m38122e("XDVoice", "navigator is null");
            }
            C7411b.m39083r().m39087a("3.5.1", null, "", "4");
            C4980b.m22796a("3.c.j.8.8");
            return C4980b.m22799b(C7080b.m37807g(C4662R.string.asr_rg_into_north_2d));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$c */
    public class c extends AbstractC4334a {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$c$a */
        public class a extends AbstractC7421f<String, String> {
            public a(c cVar, String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                C7411b.m39083r().m39087a("3.v.a", "1", "1", null);
                C4943l.m22634x().m22645t();
                C6784b.m34169g0().m34219b0();
                return null;
            }
        }

        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.6");
            C7418c.m39119a().mo39124a(new a(this, "exitNav-".concat(c.class.getSimpleName()), null), new C7420e(2, 0), 1500L);
            return C4980b.m22799b("下次见");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$c0 */
    public class c0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String str;
            if (C6744c.m33943c()) {
                return null;
            }
            BNSettingManager.setFirstSwitchRoute(false);
            C4980b.m22796a("3.c.l.1.7");
            if (BNRoutePlaner.getInstance().m20337a(c4866b.f23022x0) >= 0) {
                C4971e.m22769c().m22772a(true);
                C4971e.m22769c().m22771a(c4866b.f22999m);
                str = "";
            } else {
                str = "切换失败,将继续当前导航";
            }
            return C4980b.m22799b(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$c1 */
    public class c1 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            if (C7050b.m37602j().f22387a != 0) {
                return C4980b.m22799b(C7080b.m37807g(C4662R.string.bnav_rg_hd_navi_no_support_xd_tip));
            }
            C4980b.m22796a("3.c.j.8.9");
            C6784b.m34169g0().m34214b(0);
            if (RouteGuideParams.NavState.NAV_STATE_OPERATE.equals(C6936g.m36525g().m36531b())) {
                C6784b.m34169g0().m34244u().m37277n();
            }
            return C4980b.m22799b(C7080b.m37807g(C4662R.string.asr_rg_window_minimap));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$d */
    public class d extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.j.5.1");
            if (C6744c.m33943c()) {
                return null;
            }
            if (JNIGuidanceControl.getInstance().getViaCnt() >= 1) {
                return C4980b.m22799b("添加途经点后不支持该功能");
            }
            if (C4977g.m22784a()) {
                return C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.asr_rg_pref_off_line_not_use));
            }
            if (C6784b.m34169g0().m34226e() == null || !C7257c0.m38017d(C6784b.m34169g0().m34226e()) || !BNRouteGuider.getInstance().isCurDriveRouteOnline()) {
                EnumC7268i.ASR.m38122e("XDVoice", "changeFasterRoute() -- offlineMode -- retuen");
                return C4980b.m22799b(C7080b.m37807g(C4662R.string.nsdk_string_rg_refresh_no_new_route));
            }
            EnumC7268i.ASR.m38122e("XDVoice", "excute - changeFasterRoute()");
            C6745d.m33948b(26);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$d1 */
    public class d1 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            if (C7050b.m37602j().f22387a != 0) {
                return C4980b.m22799b(C7080b.m37807g(C4662R.string.bnav_rg_hd_navi_no_support_xd_tip));
            }
            C4980b.m22796a("3.c.j.9.1");
            C6784b.m34169g0().m34214b(1);
            if (RouteGuideParams.NavState.NAV_STATE_OPERATE.equals(C6936g.m36525g().m36531b())) {
                C6784b.m34169g0().m34244u().m37277n();
            }
            return C4980b.m22799b(C7080b.m37807g(C4662R.string.asr_rg_roadbar_minimap));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$e */
    public class e extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.j.5.2");
            if (C6744c.m33943c()) {
                return null;
            }
            if (JNIGuidanceControl.getInstance().getViaCnt() >= 1) {
                return C4980b.m22799b("添加途经点后不支持该功能");
            }
            if (C4977g.m22784a()) {
                return C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.asr_rg_pref_off_line_not_use));
            }
            if (C6784b.m34169g0().m34226e() == null || !C7257c0.m38017d(C6784b.m34169g0().m34226e()) || !BNRouteGuider.getInstance().isCurDriveRouteOnline()) {
                EnumC7268i.ASR.m38122e("XDVoice", "changeFasterRoute() -- offlineMode -- retuen");
                return C4980b.m22799b(C7080b.m37807g(C4662R.string.nsdk_string_rg_refresh_no_new_route));
            }
            EnumC7268i.ASR.m38122e("XDVoice", "execute - avoid_congestion()");
            C6745d.m33948b(25);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$e0 */
    public class e0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.l.1.8");
            if (TextUtils.isEmpty(c4866b.f23017v)) {
                return C4980b.m22799b("");
            }
            if (TextUtils.equals(c4866b.f23017v, "home")) {
                Bundle bundleM21088s = C4666b.m21088s();
                if (bundleM21088s == null || !bundleM21088s.containsKey("addr")) {
                    C4980b.m22798a("3.c.l.1.8.1", "0", "1");
                    return C4980b.m22799b("您暂未设置家的地址，导航结束后可在通勤设置页面完成添加");
                }
                C4980b.m22798a("3.c.l.1.8.1", "0", "0");
                c4866b.f23017v = bundleM21088s.getString("addr");
            } else if (TextUtils.equals(c4866b.f23017v, "company")) {
                Bundle bundleM21083n = C4666b.m21083n();
                if (bundleM21083n == null || !bundleM21083n.containsKey("addr")) {
                    C4980b.m22798a("3.c.l.1.8.1", "1", "1");
                    return C4980b.m22799b("您暂未设置公司的地址，导航结束后可在通勤设置页面完成添加");
                }
                C4980b.m22798a("3.c.l.1.8.1", "1", "0");
                c4866b.f23017v = bundleM21083n.getString("addr");
            }
            C6769b.m34079b().m34080a().mo22749a(c4866b, C4338e.m19198E());
            return C4980b.m22792a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$f */
    public class f extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.j.5.1");
            if (C6744c.m33943c()) {
                return null;
            }
            if (JNIGuidanceControl.getInstance().getViaCnt() >= 1) {
                return C4980b.m22799b("添加途经点后不支持该功能");
            }
            if (C4977g.m22784a()) {
                return C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.asr_rg_pref_off_line_not_use));
            }
            if (C6784b.m34169g0().m34226e() == null || !C7257c0.m38017d(C6784b.m34169g0().m34226e()) || !BNRouteGuider.getInstance().isCurDriveRouteOnline()) {
                EnumC7268i.ASR.m38122e("XDVoice", "changeFasterRoute() -- offlineMode -- retuen");
                return C4980b.m22799b(C7080b.m37807g(C4662R.string.nsdk_string_rg_refresh_no_new_route));
            }
            EnumC7268i.ASR.m38122e("XDVoice", "execute - prefer_quicker()");
            C6745d.m33948b(26);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$f0 */
    public class f0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            RGRoutePlanFunc rGRoutePlanFunc;
            C4980b.m22796a("3.c.l.2.2");
            if (C6744c.m33943c()) {
                return null;
            }
            if (JNIGuidanceControl.getInstance().getViaCnt() == 0) {
                return C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.nav_voice_delete_all_via_no_via));
            }
            C4970d.m22768b(true);
            C6929b0.m36405D();
            C6929b0.f33537E = 6;
            List<String> list = c4866b.f23008q0;
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28248a(list);
            }
            return C4980b.m22799b("");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$g */
    public class g extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            if (C6744c.m33943c()) {
                return null;
            }
            BNSettingManager.setFirstClickChangePrefer(false);
            C4980b.m22797a("3.c.i", Integer.toString(c4866b.f23020w0));
            new C6774g().m34119a(c4866b.f23020w0);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$g0 */
    public class g0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            BNSettingManager.setFirstClickDayNight(false);
            C7411b.m39083r().m39087a("3.5.5", "1", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            C4980b.m22796a("3.c.j.8.4");
            BNCommSettingManager.getInstance().setNaviDayAndNightMode(2);
            return C4980b.m22799b(C7080b.m37807g(C4662R.string.asr_rg_into_day_mode));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$h */
    public class h extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        @Deprecated
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            new C6774g().m34119a(128);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$h0 */
    public class h0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.m.2");
            C4666b.m20999a(18, (Object) 0);
            return C4980b.m22799b("已为您打开语音广场");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$i */
    public class i extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        @Deprecated
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            new C6774g().m34119a(512);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$i0 */
    public class i0 extends AbstractC4334a {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:14:0x002b  */
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            byte b10;
            switch (c4866b.f23006p0) {
                case "0":
                    b10 = 0;
                    break;
                case "1":
                    b10 = 1;
                    break;
                case "2":
                    b10 = 2;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                C4980b.m22796a("3.c.j.9.9");
                C6784b.m34169g0().m34238o().mo21280a(0);
                C6784b.m34169g0().m34238o().mo21288b(1);
                return C4980b.m22799b(C7080b.m37807g(C4662R.string.asr_rg_short_its));
            }
            if (b10 == 1) {
                C4980b.m22796a("3.c.j.9.10");
                C6784b.m34169g0().m34238o().mo21280a(0);
                C6784b.m34169g0().m34238o().mo21288b(0);
                return C4980b.m22799b(C7080b.m37807g(C4662R.string.asr_rg_standard_tts));
            }
            if (b10 != 2) {
                return null;
            }
            C4980b.m22796a("3.c.j.9.8");
            C6784b.m34169g0().m34238o().mo21280a(0);
            C6784b.m34169g0().m34238o().mo21288b(7);
            return C4980b.m22799b(C7080b.m37807g(C4662R.string.asr_rg_long_tts));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$j */
    public class j extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        @Deprecated
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            new C6774g().m34119a(4);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$j0 */
    public class j0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            if (C6378a.f29433a.m31110k()) {
                return C4980b.m22799b("当前不支持语音切换横竖屏导航功能");
            }
            boolean zM35163G0 = C6828x.m34987a().m35163G0();
            boolean z10 = c4866b.f23014t0 == 1;
            String str = z10 ? "竖屏" : "横屏";
            if (zM35163G0 != z10) {
                C6784b.m34169g0().m34213b();
            }
            return C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.nav_voice_screen_orientation, str));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$k */
    public class k extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C6784b.m34169g0().m34244u().m37276m();
            C4980b.m22796a("3.c.j.4.1");
            return C4980b.m22799b(C7080b.m37807g(C4662R.string.asr_rg_into_on_overview));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$k0 */
    public class k0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String string;
            BNCommSettingManager.getInstance().setLocationShareBtnNeedNewTag(false);
            InterfaceC4706a interfaceC4706aM21159i = C4678c.m21147p().m21159i();
            if (interfaceC4706aM21159i == null || !interfaceC4706aM21159i.m21243l()) {
                string = JarUtils.getResources().getString(C4662R.string.nav_voice_group_trip_error);
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "服务暂不可用，敬请期待");
            } else {
                string = JarUtils.getResources().getString(C4662R.string.nav_voice_group_trip);
                Bundle bundle = new Bundle();
                bundle.putString("pageSrc", "navigation");
                bundle.putInt("vehicleType", C5369b.m25766i().mo21370c());
                C4666b.m21037c(bundle);
            }
            C4338e.m19198E().m19241d();
            TTSPlayerControl.playXDTTSText(string, 1);
            return C4980b.m22799b("");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$l */
    public class l extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String strM37807g;
            int i10;
            C4980b.m22796a("3.c.j.6.1");
            AudioManager audioManager = (AudioManager) C4665a.m20958c().m20959a().getSystemService(AudioConfig.DIR_AUDIO);
            int streamVolume = audioManager.getStreamVolume(3);
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (streamVolume >= streamMaxVolume) {
                strM37807g = C7080b.m37807g(C4662R.string.asr_rg_inc_volume_max);
            } else {
                if (C6851a.m35113X1().m35162G() != null) {
                    int i11 = c4866b.f23014t0;
                    if (i11 == 0) {
                        i10 = streamMaxVolume / 2;
                        if (streamVolume <= i10) {
                            i10 = (int) ((0.85d - (((double) streamVolume) / ((double) streamMaxVolume))) * 15.0d);
                        }
                    } else {
                        i10 = (int) ((((double) i11) / 100.0d) * ((double) streamMaxVolume));
                    }
                    int i12 = 0;
                    while (true) {
                        int i13 = i12 + 1;
                        if (i12 >= i10 || C6851a.m35113X1().m35162G().mo18917b(audioManager, streamMaxVolume) >= streamMaxVolume) {
                            break;
                        }
                        i12 = i13;
                    }
                }
                strM37807g = c4866b.f23014t0 == 100 ? C7080b.m37807g(C4662R.string.asr_rg_inc_volume_to_max) : C7080b.m37807g(C4662R.string.asr_rg_inc_volume);
            }
            return C4980b.m22799b(strM37807g);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$l0 */
    public class l0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String string;
            if (c4866b.f23014t0 != 0) {
                string = JarUtils.getResources().getString(C4662R.string.nav_voice_power_saving_close);
                BNCommSettingManager.getInstance().setPowerSaveMode(2);
            } else if (C7278n.m38183c(C4665a.m20958c().m20959a())) {
                string = JarUtils.getResources().getString(C4662R.string.nav_voice_power_saving_open);
                BNCommSettingManager.getInstance().setPowerSaveMode(0);
            } else {
                string = JarUtils.getResources().getString(C4662R.string.nav_voice_power_saving_no_auth);
                C6739b.m33903a(true);
                C7278n.m38179a(C4665a.m20958c().m20961b(), 4102);
            }
            return C4980b.m22799b(string);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$m */
    public class m extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String strM37807g;
            C4980b.m22796a("3.c.j.6.2");
            AudioManager audioManager = (AudioManager) C4665a.m20958c().m20959a().getSystemService(AudioConfig.DIR_AUDIO);
            int streamVolume = audioManager.getStreamVolume(3);
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (streamVolume == 0) {
                strM37807g = C7080b.m37807g(C4662R.string.asr_rg_dec_volume_min);
            } else {
                if (C6851a.m35113X1().m35162G() != null) {
                    int i10 = 0;
                    while (true) {
                        int i11 = i10 + 1;
                        if (i10 >= 4 || C6851a.m35113X1().m35162G().mo18916a(audioManager, streamMaxVolume) == 0) {
                            break;
                        }
                        i10 = i11;
                    }
                }
                strM37807g = C7080b.m37807g(C4662R.string.asr_rg_dec_volume);
            }
            return C4980b.m22799b(strM37807g);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$m0 */
    public class m0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            BNSettingManager.setFirstClickDayNight(false);
            BNCommSettingManager.getInstance().setNaviDayAndNightMode(1);
            return C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.nav_voice_auto_daynight));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$n */
    public class n extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            BNSettingManager.setFirstClickVoiceMode(false);
            C4980b.m22796a("3.c.j.9.4");
            C7411b.m39083r().m39087a("3.i", null, "", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            C6784b.m34169g0().m34233j().m20786j().m19141e("BNVoiceService").m19123a(1).m19124a((Object) 0).m19131b(Boolean.FALSE).m19126a();
            return C4980b.m22799b(C7080b.m37807g(C4662R.string.nsdk_string_rg_common_notification_close_quiet_voice));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$n0 */
    public class n0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String string = JarUtils.getResources().getString(C4662R.string.nav_voice_travel_share);
            if (C5101a.m23461a(C4665a.m20958c().m20959a())) {
                C4338e.m19198E().m19241d();
            } else {
                C4338e.m19198E().m19241d();
                C4929a.m22560i().m22571a(C6784b.m34169g0().m34220c(), 0, true);
                TTSPlayerControl.playXDTTSText(string, 1);
            }
            return C4980b.m22799b("");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$o */
    public class o extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.j.9.5");
            C7411b.m39083r().m39087a("3.i", "", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            C7411b.m39083r().m39087a("3.5.7.2", "0", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            C6784b.m34169g0().m34233j().m20786j().m19141e("BNVoiceService").m19123a(1).m19124a((Object) 2).m19131b(Boolean.FALSE).m19126a();
            return C4980b.m22799b(C7080b.m37807g(C4662R.string.nsdk_string_rg_common_notification_open_quiet_mode_voice));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$p */
    public class p extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.j.9.6");
            C7411b.m39083r().m39087a("3.5.2", "", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            return C4980b.m22799b(C6784b.m34169g0().m34238o().mo21284a(true) ? C7080b.m37807g(C4662R.string.asr_rg_open_its) : "开启路况失败");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$p0 */
    public class p0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.BrowseMap)) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
            }
            return C4980b.m22799b(C7080b.m37807g(C4662R.string.nav_voice_continue_drive));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$q */
    public class q extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.j.9.7");
            C7411b.m39083r().m39087a("3.5.2", null, "", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            return C4980b.m22799b(C6784b.m34169g0().m34238o().mo21284a(false) ? C7080b.m37807g(C4662R.string.asr_rg_close_its) : "关闭路况失败");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$q0 */
    public class q0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4918x c4918x = new C4918x();
            c4918x.f23485e = c4866b.f22939B0;
            c4918x.f23496p = c4866b.f22986f0;
            c4918x.f23491k = new GeoPoint(c4866b.f22937A0);
            if (TextUtils.equals(c4866b.f23026z0, "ne_recommend_charge")) {
                c4918x.f23506z = 1;
            }
            C5415a.m26041k().m26053d(1);
            C6773f.m34113d().m22736b().mo22743a(c4918x);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$r */
    public class r extends AbstractC6742a {
        public r(C5978b c5978b) {
            super(c5978b);
        }

        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.l.1.1");
            if (C6744c.m33943c()) {
                return null;
            }
            int iM33947b = C6745d.m33947b(m33935a());
            if ((iM33947b & 1) == 0) {
                return C4980b.m22799b(iM33947b == 2 ? JarUtils.getResources().getString(C4662R.string.asr_rg_main_aux_road_already, "主路") : JarUtils.getResources().getString(C4662R.string.asr_rg_main_aux_switch_error, "主路"));
            }
            C7411b.m39083r().m39090c("3.v.1.3");
            C6820p.m34717b().m34720a(1, 1);
            C6741d.m33915k().m33933i();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$r0 */
    public class r0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            BNSettingManager.setFirstClickDayNight(false);
            C7411b.m39083r().m39087a("3.5.5", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            C4980b.m22796a("3.c.j.8.5");
            BNCommSettingManager.getInstance().setNaviDayAndNightMode(3);
            return C4980b.m22799b(C7080b.m37807g(C4662R.string.asr_rg_into_night_mode));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$s */
    public class s extends AbstractC6742a {
        public s(C5978b c5978b) {
            super(c5978b);
        }

        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.l.1.2");
            if (C6744c.m33943c()) {
                return null;
            }
            int iM33947b = C6745d.m33947b(m33935a());
            if ((iM33947b & 2) == 0) {
                return C4980b.m22799b(iM33947b == 1 ? JarUtils.getResources().getString(C4662R.string.asr_rg_main_aux_road_already, "辅路") : JarUtils.getResources().getString(C4662R.string.asr_rg_main_aux_switch_error, "辅路"));
            }
            C7411b.m39083r().m39090c("3.v.2.3");
            C6820p.m34717b().m34720a(2, 1);
            C6741d.m33915k().m33933i();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$s0 */
    public class s0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4918x c4918x = new C4918x();
            c4918x.f23485e = c4866b.f22939B0;
            c4918x.f23496p = c4866b.f22986f0;
            c4918x.f23491k = new GeoPoint(c4866b.f22937A0);
            C5415a.m26041k().m26053d(1);
            C6773f.m34113d().m22736b().mo22745b(c4918x);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$t */
    public class t extends AbstractC6742a {
        public t(C5978b c5978b) {
            super(c5978b);
        }

        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.l.1.3");
            if (C6744c.m33943c()) {
                return null;
            }
            int iM33947b = C6745d.m33947b(m33935a());
            if ((iM33947b & 4) == 0) {
                return C4980b.m22799b(iM33947b == 8 ? JarUtils.getResources().getString(C4662R.string.asr_rg_main_aux_road_already, "桥上") : JarUtils.getResources().getString(C4662R.string.asr_rg_main_aux_switch_error, "桥上"));
            }
            C6820p.m34717b().m34720a(4, 1);
            C6741d.m33915k().m33933i();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$t0 */
    public class t0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4338e.m19198E().m19241d();
            if (C4666b.m21082m0()) {
                C4666b.m20996a(1);
                return null;
            }
            TTSPlayerControl.playXDTTSText("您需要登录后才能进行路线收藏", 1);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$u */
    public class u extends AbstractC6742a {
        public u(C5978b c5978b) {
            super(c5978b);
        }

        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.l.1.4");
            if (C6744c.m33943c()) {
                return null;
            }
            int iM33947b = C6745d.m33947b(m33935a());
            if ((iM33947b & 8) == 0) {
                return C4980b.m22799b(iM33947b == 4 ? JarUtils.getResources().getString(C4662R.string.asr_rg_main_aux_road_already, "桥下") : JarUtils.getResources().getString(C4662R.string.asr_rg_main_aux_switch_error, "桥下"));
            }
            C6820p.m34717b().m34720a(8, 1);
            C6741d.m33915k().m33933i();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$u0 */
    public class u0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String strM37807g = c4866b.f22999m;
            if (strM37807g == null) {
                strM37807g = C7080b.m37807g(C4662R.string.nav_voice_mock_guide);
            }
            return C4980b.m22799b(strM37807g);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$v */
    public class v extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C6784b.m34169g0().m34244u().m37278o();
            C4980b.m22796a("3.c.j.4.2");
            return C4980b.m22799b(C7080b.m37807g(C4662R.string.asr_rg_into_off_overview));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$v0 */
    public class v0 extends AbstractC4334a {
        /* JADX WARN: Code duplicated, block: B:7:0x001d  */
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String strM30493c;
            RGDefaultBaseUiFrame rGDefaultBaseUiFrameM34246w = C6784b.m34169g0().m34246w();
            if (rGDefaultBaseUiFrameM34246w != null) {
                UiModule uiModuleM37910b = rGDefaultBaseUiFrameM34246w.m37910b("RGMultiMapComponent");
                if (uiModuleM37910b instanceof RGMultiMapComponent) {
                    strM30493c = ((RGMultiMapComponent) uiModuleM37910b).m30493c(c4866b.f23006p0);
                } else {
                    strM30493c = null;
                }
            } else {
                strM30493c = null;
            }
            if (TextUtils.isEmpty(strM30493c)) {
                strM30493c = "抱歉，当前路段暂不支持车道级导航";
            }
            return C4980b.m22799b(strM30493c);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$w */
    public class w extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            if (C6744c.m33943c()) {
                return null;
            }
            if (JNIGuidanceControl.getInstance().getViaCnt() >= 1) {
                return C4980b.m22799b("添加途径点后不支持该功能");
            }
            if (!C7257c0.m38017d(C4665a.m20958c().m20959a())) {
                EnumC7268i.ASR.m38122e("XDVoice", "excute refreshRoute() - not Network!  retuen");
                String strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_rg_avoid_traffic_network_failture);
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), strM37807g);
                return C4980b.m22799b(strM37807g);
            }
            if (C4977g.m22784a()) {
                C4978h.m22789c(JarUtils.getResources().getString(C4662R.string.asr_rg_pref_off_line_not_use));
                return null;
            }
            try {
                List<String> list = c4866b.f22992i0;
                if (list != null) {
                    String str = list.get(0);
                    if (!TextUtils.isEmpty(str)) {
                        EnumC7268i.ASR.m38122e("XDVoice", "走XX路：" + str);
                        C4980b.m22798a("3.c.j.7.1", "1", str);
                        C6851a.m35113X1().m35152C1();
                        EnumC6746e.INSTANCE.m33958a(str);
                        return null;
                    }
                }
                List<String> list2 = c4866b.f22994j0;
                if (list2 != null) {
                    String str2 = list2.get(0);
                    if (!TextUtils.isEmpty(str2)) {
                        EnumC7268i.ASR.m38122e("XDVoice", "不走XX路：" + str2);
                        C4980b.m22798a("3.c.j.7.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, str2);
                        C6851a.m35113X1().m35152C1();
                        EnumC6746e.INSTANCE.m33959a(str2, 31);
                        return null;
                    }
                }
            } catch (Exception e10) {
                EnumC7268i.ASR.m38122e("XDVoice", "personalize_route " + e10.getMessage());
                C6741d.m33915k().m33933i();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$w0 */
    public class w0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            new C6776b().m34138a(c4866b);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$x */
    public class x extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            if (c4866b.f22955J0 == 1 && C6745d.m33949b()) {
                C7411b.m39083r().m39089b("38.0.21.1463");
                C6784b.m34169g0().m34245v().m20786j().m19141e("RGParkingLotListComponent").m19123a(4).m19126a();
                Bundle bundle = new Bundle();
                bundle.putInt("key_type_show_views", 9);
                bundle.putBoolean("call_by_xd", true);
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
                return null;
            }
            BNCommSettingManager.getInstance().saveFirstGuide("NAVI_XD_SCENE_AID_CHANGE_PREFER", false);
            C4980b.m22796a("3.c.l.1.5");
            if (C4338e.m19198E().m19253n()) {
                C4338e.m19198E().m19220a(EnumC4335b.SPEAK);
                C4338e.m19198E().m19215B();
                C4338e.m19198E().m19216C();
            }
            if (TextUtils.isEmpty(c4866b.f23006p0)) {
                C6741d.m33915k().m33933i();
            } else {
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(c4866b.f23006p0);
                if (c4866b.f23008q0 != null) {
                    C6773f.m34113d().m34114a(arrayList, (ArrayList<String>) c4866b.f23008q0, c4866b.f23024y0 == 1);
                } else {
                    C6773f.m34113d().m34114a(arrayList, (ArrayList<String>) null, c4866b.f23024y0 == 1);
                }
            }
            return C4980b.m22792a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$x0 */
    public class x0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C7269i0.m38129a(C4665a.m20958c().m20959a()).m38141b(SettingParams.Key.J_STYLE, EnumC5683b.COLD.m27707a());
            boolean zM20751a = C4623e.f22099f.m20753a().m20751a();
            BNRouteGuider.getInstance().setJMode(C6784b.m34169g0().m34182L(), zM20751a, BNSettingManager.getJStyle(), BNSettingManager.getJCall());
            C7411b.m39083r().m39087a("31.0.16.1614", C6784b.m34169g0().m34182L() ? "1" : "0", zM20751a ? "1" : "0", BNSettingManager.getJCall());
            C6784b.m34169g0().m34238o().mo21280a(0);
            C6784b.m34169g0().m34238o().mo21288b(1);
            return C4980b.m22799b(c4866b.f22999m);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$y */
    public class y extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String strConcat;
            String str;
            try {
                if (C6744c.m33943c()) {
                    return null;
                }
                String str2 = c4866b.f23017v;
                if (TextUtils.isEmpty(str2)) {
                    C6741d.m33915k().m33933i();
                    return null;
                }
                if (c4866b.f22955J0 == 1 && C6745d.m33949b()) {
                    C7411b.m39083r().m39089b("38.0.21.1463");
                    C6784b.m34169g0().m34245v().m20786j().m19141e("RGParkingLotListComponent").m19123a(4).m19126a();
                    Bundle bundle = new Bundle();
                    bundle.putInt("key_type_show_views", 9);
                    bundle.putBoolean("call_by_xd", true);
                    RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
                    return null;
                }
                C6771d c6771dM34097k = C6771d.m34097k();
                c6771dM34097k.m34069a(c4866b.f22990h0 == 1);
                if (c4866b.f23018v0 == 1) {
                    c6771dM34097k.m34099h();
                } else if (TextUtils.equals(str2, "home")) {
                    c6771dM34097k.m34073c(c4866b.f22979c);
                } else if (TextUtils.equals(str2, "company")) {
                    c6771dM34097k.m34071b(c4866b.f22979c);
                } else if (TextUtils.equals(c4866b.f23012s0, "change_address")) {
                    c6771dM34097k.m34068a(str2, c4866b.f22975a, c4866b.f22979c, c4866b.f23010r0);
                } else {
                    String str3 = c4866b.f23005p;
                    if (TextUtils.isEmpty(str3)) {
                        strConcat = "";
                    } else {
                        if (TextUtils.equals(str3, "终点")) {
                            C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
                            if (c4927f.m22508g() != null) {
                                str = "" + c4927f.m22508g().getName();
                            } else {
                                str = "";
                            }
                        } else {
                            str = "" + str3;
                        }
                        strConcat = str.concat("附近的");
                    }
                    C4980b.m22796a("3.c.h");
                    c6771dM34097k.m34068a(strConcat + str2, c4866b.f22975a, c4866b.f22979c, "");
                }
                return C4980b.m22792a();
            } catch (Exception e10) {
                e10.printStackTrace();
                C6741d.m33915k().m33933i();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$y0 */
    public class y0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            new C6772e().m34112a(c4866b);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$z */
    public class z extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String str;
            int iM34426e = C6803d.m34416j().m34426e();
            int i10 = 0;
            if (TextUtils.equals(c4866b.f23016u0, "in")) {
                C4980b.m22796a("3.c.j.7.9");
                if (iM34426e >= 21) {
                    str = "已放大地图到最大";
                } else {
                    if (iM34426e != 20) {
                        while (true) {
                            int i11 = i10 + 1;
                            if (i10 >= 2) {
                                break;
                            }
                            C6784b.m34169g0().m34244u().m37280q();
                            i10 = i11;
                        }
                    } else {
                        C6784b.m34169g0().m34244u().m37280q();
                    }
                    str = "已放大地图";
                }
            } else if (TextUtils.equals(c4866b.f23016u0, "out")) {
                C4980b.m22796a("3.c.j.8.1");
                if (iM34426e <= 4) {
                    str = "已缩小地图到最小";
                } else {
                    if (iM34426e != 5) {
                        while (true) {
                            int i12 = i10 + 1;
                            if (i10 >= 2) {
                                break;
                            }
                            C6784b.m34169g0().m34244u().m37281r();
                            i10 = i12;
                        }
                    } else {
                        C6784b.m34169g0().m34244u().m37281r();
                    }
                    str = "已缩小地图";
                }
            } else {
                str = "";
            }
            return C4980b.m22799b(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$z0 */
    public class z0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String str;
            C4980b.m22796a("3.c.j.8.6");
            if (C6851a.m35113X1().m35366y0() || C6851a.m35113X1().m35184N0()) {
                str = "暂时无法为您切换镜像投影模式，请驶出该区域后再重新尝试";
            } else {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.VOICE_HUDMIRROR);
                str = "已切换镜像投影模式，请注意安全驾驶";
            }
            return C4980b.m22799b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m33949b() {
        C5476q c5476q = (C5476q) C6784b.m34169g0().m34245v().m25968b(C5476q.class);
        return (c5476q == null || c5476q.m26581g().getValue() == null || c5476q.m26581g().getValue().m28557a() == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public static void m33950c(C5978b c5978b) {
        new k().m19189a("on_preview");
        new v().m19189a("off_preview");
        new g0().m19189a("day_mode");
        new r0().m19189a("night_mode");
        new z0().m19189a("enter_hud");
        new a1(c5978b).m19189a("follow_view");
        new b1(c5978b).m19189a("god_view");
        new c1().m19189a("window_minimap");
        new d1().m19189a("roadbar_minimap");
        new a().m19189a("panel_default_mode");
        new b().m19189a("panel_simple_mode");
        new c().m19189a("exit_navigation");
        new d().m19189a("more_fast");
        new e().m19189a("avoid_congestion");
        new f().m19189a("prefer_quicker");
        new g().m19189a("prefer");
        new h().m19189a("prefer_shorter");
        new i().m19189a("prefer_highway");
        new j().m19189a("prefer_no_highway");
        new l().m19189a("inc_volume");
        new m().m19189a("dec_volume");
        new n().m19189a("on_volume");
        new o().m19189a("off_volume");
        new p().m19189a("on_roadcond");
        new q().m19189a("off_roadcond");
        new r(c5978b).m19189a("main_road");
        new s(c5978b).m19189a("aux_road");
        new t(c5978b).m19189a("on_bridge");
        new u(c5978b).m19189a("under_bridge");
        new w().m19189a("personalize_route");
        new x().m19189a("add_via_node");
        new y().m19189a("change_route");
        new z().m19189a("chg_map_size");
        new a0().m19189a("refresh_route");
        new b0(c5978b).m19189a("open_setting");
        new c0().m19189a("route");
        new d0().m19189a("car_limit");
        new e0().m19189a("ETA_query");
        new f0().m19189a("del_via_node");
        new h0().m19189a("voice_market");
        new i0().m19189a("set_tts_mode");
        new j0().m19189a("screen_orientation");
        new k0().m19189a("group_trip");
        new l0().m19189a("power_saving");
        new m0().m19189a("auto_daynight");
        new n0().m19189a("travel_sharing");
        new o0().m19189a("voice_record");
        new p0().m19189a("continue_drive");
        new q0().m19189a("direct_add_approach");
        new s0().m19189a("change_end_node");
        new t0().m19189a("road_collect");
        new u0().m19189a("mock_guide");
        new v0().m19189a("lane_navigation");
        new w0().m19189a("query_server");
        new x0().m19189a("set_simple_broadcast");
        new y0().m19189a("direct_cal_route");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m33948b(int i10) {
        C6851a.m35113X1().m35152C1();
        BNRouteGuider.getInstance().calcOtherRoute("", 1, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static int m33947b(C5978b c5978b) {
        C5460c c5460c;
        if (c5978b == null || (c5460c = (C5460c) c5978b.m25968b(C5460c.class)) == null) {
            return 0;
        }
        return c5460c.m26405c();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$o0 */
    public class o0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("XDVoice", "action: voice_record");
            }
            C4338e.m19198E().m19222a(new C4343a(JarUtils.getResources().getString(C4662R.string.nsdk_xd_voice_record), new a(this), true));
            return null;
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$o0$a */
        public class a extends AbstractC4346d {

            /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$o0$a$a, reason: collision with other inner class name */
            public class C21532a extends TTSPlayerControl.C4618g {
                public C21532a() {
                }

                @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
                /* JADX INFO: renamed from: a */
                public void mo20693a(String str) {
                    EnumC7268i enumC7268i = EnumC7268i.ASR;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("XDVoice", "onPlayStart: " + str);
                    }
                }

                @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
                public void onPlayEnd(String str) {
                    EnumC7268i enumC7268i = EnumC7268i.ASR;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("XDVoice", "onPlayEnd: " + str);
                    }
                    if (TextUtils.equals(str, "VOICE-REPLAY-WORDS")) {
                        return;
                    }
                    TTSPlayerControl.removeTTSPlayStateListener(this);
                    if ("bn_navi_voice_record".equals(str)) {
                        a.this.m33954c();
                    }
                }
            }

            /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$o0$a$b */
            public class b extends AbstractRunnableC7425b {

                /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$o0$a$b$a, reason: collision with other inner class name */
                public class C21533a {
                    public C21533a(b bVar, Bundle bundle) {
                    }
                }

                public b(a aVar, String str) {
                    super(str);
                }

                @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
                public void run() {
                    C4338e.m19198E().m19241d();
                    C6784b.m34169g0().m34219b0();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("back_page_go_to_where", true);
                    if (C4666b.m21082m0()) {
                        C4666b.m20999a(19, (Object) bundle);
                    } else {
                        C4666b.m20999a(24, new C21533a(this, bundle));
                    }
                }
            }

            public a(o0 o0Var) {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public void m33954c() {
                C7424a.m39137c(new b(this, "voice_record"));
            }

            @Override // com.baidu.navisdk.asr.p123i.AbstractC4346d
            /* JADX INFO: renamed from: a */
            public void mo19280a(String str, boolean z10) {
                super.mo19280a(str, z10);
                if (!z10) {
                    C4338e.m19198E().m19236b(C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.nsdk_xd_voice_record_cancel)));
                } else {
                    TTSPlayerControl.addTTSPlayStateListener(new C21532a());
                    TTSPlayerControl.playXDTTSTextForResult(C4666b.m21082m0() ? JarUtils.getResources().getString(C4662R.string.nsdk_xd_voice_record_logged) : JarUtils.getResources().getString(C4662R.string.nsdk_xd_voice_record_no_logging), 1, "bn_navi_voice_record");
                }
            }

            @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
            /* JADX INFO: renamed from: a */
            public void mo19310a(EnumC4341h enumC4341h) {
                if (enumC4341h != EnumC4341h.FINISH || m19313b()) {
                    return;
                }
                TTSPlayerControl.playXDTTSText(JarUtils.getResources().getString(C4662R.string.nsdk_xd_voice_record_cancel), 1);
            }

            @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
            /* JADX INFO: renamed from: a */
            public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
                return interfaceC4353k.mo19328a("voice_record");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$d0 */
    public class d0 extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String string;
            if (c4866b.f23014t0 == 1) {
                C4980b.m22796a("3.c.l.2.0");
            } else {
                C4980b.m22796a("3.c.l.2.1");
            }
            if (C4977g.m22784a()) {
                return C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.asr_rg_pref_off_line_not_use));
            }
            if (TextUtils.isEmpty(C4814h.m21682a())) {
                string = JarUtils.getResources().getString(C4662R.string.nsdk_limit_voice_not_set);
            } else if (c4866b.f23014t0 == 1) {
                string = JarUtils.getResources().getString(C4662R.string.nsdk_limit_voice_open_tip);
                if (!C5265d.m25064i().mo23487g()) {
                    C5265d.m25064i().m25065b(true);
                    m33951a();
                }
            } else {
                if (C5265d.m25064i().mo23487g()) {
                    C4338e.m19198E().m19222a(new C4343a(JarUtils.getResources().getString(C4662R.string.nsdk_limit_voice_close_tip), new a()));
                    return null;
                }
                string = JarUtils.getResources().getString(C4662R.string.nsdk_limit_voice_close_tip_yes);
            }
            return C4980b.m22799b(string);
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.d$d0$a */
        public class a extends AbstractC4346d {
            public a() {
            }

            @Override // com.baidu.navisdk.asr.p123i.AbstractC4346d
            /* JADX INFO: renamed from: a */
            public void mo19280a(String str, boolean z10) {
                super.mo19280a(str, z10);
                if (!z10) {
                    C4338e.m19198E().m19236b(C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.nsdk_limit_voice_close_tip_no)));
                    return;
                }
                if (C5265d.m25064i().mo23487g()) {
                    C5265d.m25064i().m25065b(false);
                    d0.this.m33951a();
                }
                C4338e.m19198E().m19236b(C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.nsdk_limit_voice_close_tip_yes)));
            }

            @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
            /* JADX INFO: renamed from: a */
            public void mo19310a(EnumC4341h enumC4341h) {
            }

            @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
            /* JADX INFO: renamed from: a */
            public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
                return interfaceC4353k.mo19328a("car_limit");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m33951a() {
            RGRoutePlanFunc rGRoutePlanFunc;
            C6929b0.f33537E = 3;
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28226C();
            }
            C6823s.m34780f0().m34862a(false, false, false);
        }
    }
}
