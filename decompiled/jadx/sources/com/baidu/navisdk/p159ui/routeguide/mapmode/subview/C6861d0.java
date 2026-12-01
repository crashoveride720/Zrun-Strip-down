package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.comapi.ugc.AbstractC4625a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4726k;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6935f;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.ugc.C7043b;
import com.baidu.navisdk.p159ui.routeguide.ugc.C7045d;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.data.model.C5480u;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.ugc.C6463a;
import com.baidu.navisdk.ugc.C6464b;
import com.baidu.navisdk.ugc.external.C6507a;
import com.baidu.navisdk.ugc.external.C6509c;
import com.baidu.navisdk.ugc.external.C6510d;
import com.baidu.navisdk.ugc.external.C6511e;
import com.baidu.navisdk.ugc.interaction.C6524c;
import com.baidu.navisdk.ugc.interaction.InterfaceC6523b;
import com.baidu.navisdk.ugc.replenishdetails.C6553f;
import com.baidu.navisdk.ugc.replenishdetails.InterfaceC6550c;
import com.baidu.navisdk.ugc.report.data.datarepository.C6559a;
import com.baidu.navisdk.ugc.report.data.datarepository.C6561c;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6861d0 {

    /* JADX INFO: renamed from: a */
    private C7045d f32726a = null;

    /* JADX INFO: renamed from: b */
    private C7043b f32727b = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d0$a */
    public class a implements InterfaceC6550c {
        @Override // com.baidu.navisdk.ugc.replenishdetails.InterfaceC6550c
        /* JADX INFO: renamed from: a */
        public void mo32645a(boolean z10) {
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v != null) {
                c5978bM34245v.m20786j().m19141e("RGBucketGroupComponent").m19123a(1006).m19124a(Boolean.valueOf(z10)).m19126a();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d0$e */
    public class e extends AbstractC4625a {
        public e() {
        }

        @Override // com.baidu.navisdk.comapi.ugc.AbstractC4625a
        /* JADX INFO: renamed from: a */
        public void mo20756a(Bundle bundle) {
            if (bundle == null || !bundle.getBoolean("isHighlightedState", true)) {
                return;
            }
            if (BNMapController.getInstance().getMapController() != null) {
                BNMapController.getInstance().getMapController().m40049a(false, -1, -1, "", (String) null);
            }
            C6861d0.this.m35545r();
        }

        @Override // com.baidu.navisdk.comapi.ugc.AbstractC4625a
        /* JADX INFO: renamed from: b */
        public void mo20758b(Bundle bundle) {
            InterfaceC4726k interfaceC4726kM38001o;
            if (BNMapController.getInstance().getMapController() != null && bundle != null && bundle.getBoolean("isHighlightedState", true)) {
                BNMapController.getInstance().getMapController().m40049a(true, bundle.getInt(MapItem.KEY_JAM_INDEX), bundle.getInt("jamVersion"), bundle.getString("event_id"), bundle.getString("routeMD5"));
            }
            if (bundle != null) {
                boolean z10 = bundle.getBoolean("isOrientationChange", false);
                int i10 = bundle.getInt("source", 0);
                if (z10 && i10 == 16 && (interfaceC4726kM38001o = C7255b0.m38001o()) != null) {
                    interfaceC4726kM38001o.mo21328d();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d0$f */
    public class f extends C6463a.b {
        public f() {
        }

        @Override // com.baidu.navisdk.ugc.C6463a.b
        /* JADX INFO: renamed from: a */
        public Activity mo31511a() {
            return C6784b.m34169g0().m34220c();
        }

        @Override // com.baidu.navisdk.ugc.C6463a.b
        /* JADX INFO: renamed from: b */
        public int mo31515b() {
            if (C6828x.m34987a().m35144A() == 1) {
                return C6851a.m35113X1().m35325n();
            }
            return 0;
        }

        @Override // com.baidu.navisdk.ugc.C6463a.b
        /* JADX INFO: renamed from: d */
        public boolean mo31517d() {
            return false;
        }

        @Override // com.baidu.navisdk.ugc.C6463a.b
        /* JADX INFO: renamed from: e */
        public boolean mo31518e() {
            return C6784b.m34169g0().m34244u().mo21352h();
        }

        @Override // com.baidu.navisdk.ugc.C6463a.b
        /* JADX INFO: renamed from: f */
        public void mo31519f() {
            if (C6861d0.this.f32727b != null) {
                C6861d0.this.f32727b.m32307c();
                C6861d0.this.f32727b.m32299a();
                C6861d0.this.f32727b = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d0$g */
    public class g extends AbstractC4625a {
        public g(C6861d0 c6861d0) {
        }

        @Override // com.baidu.navisdk.comapi.ugc.AbstractC4625a
        /* JADX INFO: renamed from: a */
        public void mo20756a(Bundle bundle) {
            if (BNMapController.getInstance().getMapController() == null || bundle == null || !bundle.getBoolean("isHighlightedState", true)) {
                return;
            }
            BNMapController.getInstance().getMapController().m40050a(false, bundle.getString("id"), bundle.getInt("iid"));
        }

        @Override // com.baidu.navisdk.comapi.ugc.AbstractC4625a
        /* JADX INFO: renamed from: b */
        public void mo20758b(Bundle bundle) {
            if (BNMapController.getInstance().getMapController() == null || bundle == null || !bundle.getBoolean("isHighlightedState", true)) {
                return;
            }
            BNMapController.getInstance().getMapController().m40050a(true, bundle.getString("id"), bundle.getInt("iid"));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35530a(Bundle bundle) {
        RGRoutePlanFunc rGRoutePlanFunc;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMUgcViewController", "addVia: " + bundle);
        }
        EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
        ArrayList<C5119a> arrayListM23679e = enumC5120b.m23679e();
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("handleOnClickButton --> viaNodeList.size = ");
            sb2.append(arrayListM23679e == null ? 0 : arrayListM23679e.size());
            LogUtil.m37974e("RGMMUgcViewController", sb2.toString());
        }
        if (C4820j.m21710e()) {
            int iM37601i = C7050b.m37601i();
            if (arrayListM23679e != null && arrayListM23679e.size() >= iM37601i) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37785a(C4662R.string.nsdk_string_rg_max_add_via_exceeded, Integer.valueOf(iM37601i)));
                return;
            }
        } else if (arrayListM23679e != null && arrayListM23679e.size() >= BNSettingManager.getViaPointCount()) {
            if (EnumC7268i.f34756h0) {
                EnumC7268i.OPEN_SDK.m38126f("RGMMUgcViewController", "showPickPoint --> " + BNSettingManager.getViaPointCount());
            }
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_over));
            return;
        }
        String string = bundle.getString("uid");
        Bundle bundleM35537b = m35537b(bundle);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMUgcViewController", "addVia: " + bundleM35537b);
        }
        GeoPoint geoPoint = new GeoPoint(bundleM35537b.getInt("LLx"), bundleM35537b.getInt("LLy"));
        if (m35536a(string, geoPoint)) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "已设为终点，不可设途经点");
            return;
        }
        if (!TextUtils.isEmpty(string) ? enumC5120b.m23668a(string) : enumC5120b.m23676c(geoPoint)) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), C7080b.m37807g(C4662R.string.nsdk_string_rg_has_been_add_via));
            return;
        }
        m35563h();
        C6929b0.f33537E = 1;
        String string2 = bundle.getString("eventName");
        C5119a c5119a = new C5119a();
        c5119a.setName(string2);
        c5119a.setGeoPoint(geoPoint);
        c5119a.setUID(string);
        enumC5120b.m23667a(c5119a, false);
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) {
            return;
        }
        rGRoutePlanFunc.m28240a(geoPoint, string2, string);
    }

    /* JADX INFO: renamed from: b */
    private void m35538b(ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, String str, Bundle bundle) {
        int i10 = bundle.containsKey("ridx") ? bundle.getInt("ridx", -1) : -1;
        boolean z10 = false;
        if (i10 >= 0 && i10 <= 2) {
            int routeLabelType = JNIGuidanceControl.getInstance().getRouteLabelType(i10);
            z10 = (routeLabelType & 1048576) == 1048576;
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMUgcViewController", "showUgcDetailsPanel: " + i10 + ",routeLabelType: " + routeLabelType);
            }
        }
        bundle.putBoolean("notShowAvoidCongestion", z10);
        if (this.f32727b == null) {
            C7043b c7043b = new C7043b(C6784b.m34169g0().m34226e(), viewGroup, new d(), C6378a.f29433a.m31110k());
            this.f32727b = c7043b;
            c7043b.m32302a(new e());
            this.f32727b.m32303a(str, bundle, C6828x.m34987a().m35144A());
        }
    }

    /* JADX INFO: renamed from: m */
    public static ArrayList<View> m35540m() {
        ViewGroup viewGroupM35159F = C6828x.m34987a().m35159F();
        if (viewGroupM35159F == null) {
            return null;
        }
        ArrayList<View> arrayList = new ArrayList<>(2);
        if (C6828x.m34987a().m35144A() != 1) {
            arrayList.add(C6828x.m34987a().m35359w());
        } else if (C7050b.m37611s()) {
            arrayList.add(viewGroupM35159F.findViewById(C4662R.id.bnav_rg_top_panel));
        } else {
            arrayList.add(viewGroupM35159F.findViewById(C4662R.id.bnav_simple_model_guide_panel_layout));
        }
        if (m35543p()) {
            arrayList.add(viewGroupM35159F.findViewById(C4662R.id.bnav_rg_lane_line_root_view));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    private static C6511e m35541n() {
        return new c();
    }

    /* JADX INFO: renamed from: o */
    public static void m35542o() {
        C6553f.m32663s().m32667a(new a());
        C6507a.m32276c().m32277a(m35541n());
    }

    /* JADX INFO: renamed from: p */
    private static boolean m35543p() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        C5543m c5543m = c5978bM34245v != null ? (C5543m) c5978bM34245v.mo25969c(C5543m.class) : null;
        return c5543m != null && c5543m.m27008k();
    }

    /* JADX INFO: renamed from: q */
    public static boolean m35544q() {
        return C6509c.m32298l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public void m35545r() {
        if (RGFSMTable.FsmState.BrowseMap.equals(RouteGuideFSM.getInstance().getTopState())) {
            return;
        }
        C6784b.m34169g0().m34244u().m37279p();
    }

    /* JADX INFO: renamed from: s */
    public static void m35546s() {
        C6524c.m32484a().m32505a(2, new h());
    }

    /* JADX INFO: renamed from: t */
    public static void m35547t() {
        C6553f.m32663s().m32667a((InterfaceC6550c) null);
        C6507a.m32276c().m32278a();
    }

    /* JADX INFO: renamed from: c */
    public void m35558c() {
        C7045d c7045d = this.f32726a;
        if (c7045d != null) {
            c7045d.m32337j();
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m35559d() {
        return m35561f() && this.f32726a.m32338k();
    }

    /* JADX INFO: renamed from: e */
    public boolean m35560e() {
        C7043b c7043b = this.f32727b;
        return c7043b != null && c7043b.m32308d();
    }

    /* JADX INFO: renamed from: f */
    public boolean m35561f() {
        C7045d c7045d = this.f32726a;
        return c7045d != null && c7045d.m32342o();
    }

    /* JADX INFO: renamed from: g */
    public void m35562g() {
        C7043b c7043b = this.f32727b;
        if (c7043b != null) {
            c7043b.m32309e();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m35563h() {
        C7043b c7043b = this.f32727b;
        if (c7043b != null) {
            c7043b.m32299a();
            this.f32727b.m32310f();
            this.f32727b = null;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m35564i() {
        C7043b c7043b = this.f32727b;
        if (c7043b != null) {
            c7043b.m32311g();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m35565j() {
        C7043b c7043b = this.f32727b;
        if (c7043b != null) {
            c7043b.m32312h();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m35566k() {
        C7045d c7045d = this.f32726a;
        if (c7045d != null) {
            c7045d.m32343p();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m35567l() {
        C7045d c7045d = this.f32726a;
        if (c7045d != null) {
            c7045d.m32344q();
            this.f32726a = null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d0$b */
    public class b extends C6464b.b {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d0$b$a */
        public class a extends AbstractRunnableC7425b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f32729a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, String str, String str2) {
                super(str);
                this.f32729a = str2;
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                C6823s.m34780f0().m34893c(this.f32729a);
                TTSPlayerControl.playTTS(this.f32729a, 1);
            }
        }

        public b() {
        }

        @Override // com.baidu.navisdk.ugc.C6464b.b
        /* JADX INFO: renamed from: a */
        public void mo31528a(String str) {
            C7424a.m39134a((AbstractRunnableC7425b) new a(this, "common_verify_notification", str), 500L);
        }

        @Override // com.baidu.navisdk.ugc.C6464b.b
        /* JADX INFO: renamed from: b */
        public ArrayList<View> mo31530b() {
            return C6861d0.m35540m();
        }

        @Override // com.baidu.navisdk.ugc.C6464b.b
        /* JADX INFO: renamed from: c */
        public int mo31531c() {
            if (C6828x.m34987a().m35144A() == 1) {
                return C7050b.m37604l();
            }
            if (C6784b.m34169g0().m34244u().mo21352h()) {
                return ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
            }
            return 0;
        }

        @Override // com.baidu.navisdk.ugc.C6464b.b
        /* JADX INFO: renamed from: d */
        public boolean mo31532d() {
            if (C4820j.m21710e()) {
                return !C6813d.m34556K().m34633l();
            }
            return false;
        }

        @Override // com.baidu.navisdk.ugc.C6464b.b
        /* JADX INFO: renamed from: e */
        public void mo31533e() {
            if (RouteGuideFSM.getInstance().isBrowseState()) {
                C6784b.m34169g0().m34244u().m37279p();
            }
        }

        @Override // com.baidu.navisdk.ugc.C6464b.b
        /* JADX INFO: renamed from: a */
        public void mo31529a(boolean z10) {
            C6861d0.this.m35567l();
        }

        @Override // com.baidu.navisdk.ugc.C6464b.b
        /* JADX INFO: renamed from: a */
        public int mo31527a() {
            return C4662R.id.bnav_rg_ugc_menu_panel;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d0$c */
    public class c extends C6511e {
        @Override // com.baidu.navisdk.ugc.external.C6511e
        /* JADX INFO: renamed from: a */
        public void mo32349a(C6559a c6559a) {
            if (C7255b0.m38006t()) {
                C6828x.m34987a().m35300i();
                C6823s.m34780f0().m34893c(C4820j.m21710e() ? c6559a.f30829c.f30830a : "上报成功，感谢您的反馈");
            }
        }

        @Override // com.baidu.navisdk.ugc.external.C6511e
        /* JADX INFO: renamed from: a */
        public void mo32351a(String str, String str2) {
            if (C7255b0.m38006t()) {
                C6828x.m34987a().m35300i();
                C6823s.m34780f0().m34875b(str);
            }
        }

        @Override // com.baidu.navisdk.ugc.external.C6511e
        /* JADX INFO: renamed from: a */
        public void mo32350a(String str) {
            super.mo32350a(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d0$d */
    public class d extends C6463a.b {
        public d() {
        }

        @Override // com.baidu.navisdk.ugc.C6463a.b
        /* JADX INFO: renamed from: a */
        public void mo31513a(int i10, Bundle bundle) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMMUgcViewController", "onClickButton: " + i10 + ", " + bundle);
            }
            if (C6828x.m34987a().m35151C0()) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RGMMUgcViewController", "onClickAvoidCongestion isInterceptRecalRouteOnVdrGuide ");
                }
            } else {
                if (bundle == null) {
                    return;
                }
                C6861d0.this.m35529a(i10, bundle);
            }
        }

        @Override // com.baidu.navisdk.ugc.C6463a.b
        /* JADX INFO: renamed from: b */
        public int mo31515b() {
            if (C6828x.m34987a().m35144A() == 1) {
                return C6851a.m35113X1().m35325n();
            }
            if (C6784b.m34169g0().m34244u().mo21352h()) {
                return ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c()) + 20;
            }
            return 20;
        }

        @Override // com.baidu.navisdk.ugc.C6463a.b
        /* JADX INFO: renamed from: d */
        public boolean mo31517d() {
            return false;
        }

        @Override // com.baidu.navisdk.ugc.C6463a.b
        /* JADX INFO: renamed from: e */
        public boolean mo31518e() {
            return C6784b.m34169g0().m34244u().mo21352h();
        }

        @Override // com.baidu.navisdk.ugc.C6463a.b
        /* JADX INFO: renamed from: f */
        public void mo31519f() {
            if (C6861d0.this.f32727b != null) {
                C6861d0.this.f32727b.m32307c();
                C6861d0.this.f32727b.m32299a();
                C6861d0.this.f32727b = null;
            }
            InterfaceC4726k interfaceC4726kM38001o = C7255b0.m38001o();
            if (interfaceC4726kM38001o != null) {
                interfaceC4726kM38001o.mo21327c();
            }
        }

        @Override // com.baidu.navisdk.ugc.C6463a.b
        /* JADX INFO: renamed from: a */
        public Activity mo31511a() {
            return C6784b.m34169g0().m34220c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d0$h */
    public class h extends C6524c.d {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d0$h$a */
        public class a implements C6895j.g {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InterfaceC6523b f32733a;

            public a(h hVar, InterfaceC6523b interfaceC6523b) {
                this.f32733a = interfaceC6523b;
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6895j.g
            /* JADX INFO: renamed from: a */
            public void mo35568a() {
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGMMUgcViewController", "naving auto close in showNavingNoticeTips");
                }
                InterfaceC6523b interfaceC6523b = this.f32733a;
                if (interfaceC6523b != null) {
                    interfaceC6523b.mo32482c(1);
                }
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d0$h$b */
        public class b implements C6935f.c {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InterfaceC6523b f32734a;

            public b(h hVar, InterfaceC6523b interfaceC6523b) {
                this.f32734a = interfaceC6523b;
            }

            @Override // com.baidu.navisdk.p159ui.routeguide.model.C6935f.c
            /* JADX INFO: renamed from: a */
            public void mo34947a(int i10) {
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGMMUgcViewController", "naving click notice tip in showNavingNoticeTips clickType:" + i10);
                }
                InterfaceC6523b interfaceC6523b = this.f32734a;
                if (interfaceC6523b != null) {
                    if (i10 == 1) {
                        interfaceC6523b.mo32480a(1);
                    } else {
                        interfaceC6523b.mo32481b(1);
                    }
                }
            }
        }

        @Override // com.baidu.navisdk.ugc.interaction.C6524c.d
        /* JADX INFO: renamed from: a */
        public boolean mo32508a(String str, String str2, int i10, InterfaceC6523b interfaceC6523b) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMUgcViewController", "showNavingNoticeTips BNavConfig.pRGLocateMode:" + C5232a.f25532j);
            }
            if (C5232a.f25532j == 2) {
                return false;
            }
            if (EnumC4802b.FUNC_UGC_DETAILS.m21675b()) {
                return C6851a.m35113X1().m35278e(116).m35925k(100).m35916c(str2).m35914b(JarUtils.getResources().getDrawable(i10)).m35921g(20000).m35909a(new b(this, interfaceC6523b)).m35907a(new a(this, interfaceC6523b)).mo23955g();
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMUgcViewController", "showNavingNoticeTips: FUNC_UGC_DETAILS not enable");
            }
            return false;
        }

        @Override // com.baidu.navisdk.ugc.interaction.C6524c.d
        /* JADX INFO: renamed from: a */
        public void mo32506a(String str, Bundle bundle) {
            C6784b.m34169g0().m34216b(str, true, bundle);
        }

        @Override // com.baidu.navisdk.ugc.interaction.C6524c.d
        /* JADX INFO: renamed from: a */
        public boolean mo32507a() {
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            C5480u c5480u = c5978bM34245v != null ? (C5480u) c5978bM34245v.m25968b(C5480u.class) : null;
            int iM26655c = c5480u != null ? c5480u.m26655c() : 0;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMUgcViewController", "onSuccess instantaneousSpeed: " + iM26655c);
            }
            return iM26655c <= 5;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m35557b(int i10) {
        C7045d c7045d = this.f32726a;
        return c7045d != null && c7045d.m32324a(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m35556b(int i10, int i11, Intent intent) {
        C7045d c7045d = this.f32726a;
        if (c7045d != null) {
            c7045d.m32321a(i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35555b() {
        C7043b c7043b = this.f32727b;
        if (c7043b != null) {
            c7043b.m32299a();
            this.f32727b = null;
        }
    }

    /* JADX INFO: renamed from: b */
    private Bundle m35537b(Bundle bundle) {
        return C7286r.m38261b((int) bundle.getDouble("x"), (int) bundle.getDouble("y"));
    }

    /* JADX INFO: renamed from: a */
    public void m35553a(C5978b c5978b, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, int i10, boolean z10) {
        if (!C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_network_not_available));
            return;
        }
        if (C4338e.m19198E().m19259t()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMUgcViewController", "showUgcReportPanel: xiao du is wake up");
                return;
            }
            return;
        }
        if (C6938i.m36542u().m36568l()) {
            C6828x.m34987a().m35305j();
        }
        m35531a(viewGroup, interfaceC7030a, i10, z10);
    }

    /* JADX INFO: renamed from: a */
    private void m35531a(ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, int i10, boolean z10) {
        if (this.f32726a == null) {
            this.f32726a = new C7045d(C6784b.m34169g0().m34220c(), viewGroup, new b(), C6828x.m34987a().m35144A(), i10, C6561c.m32730f(), C5369b.m25766i().mo21370c() == 3 ? C6561c.m32728e() : null, C6378a.f29433a.m31110k());
        }
        if (C6553f.m32663s().m32670a(2)) {
            this.f32726a.m32347t();
        } else {
            boolean zM32673b = C6553f.m32663s().m32673b(2);
            C7045d c7045d = this.f32726a;
            if (zM32673b) {
                c7045d.m32328c(z10);
                C7411b.m39083r().m39087a("8.8.1.5", C6615f.f31298a.m33266a(), SpeechSynthesizer.REQUEST_HTTP_DNS_ON, C6553f.m32663s().m32681h() + "");
            } else {
                c7045d.m32330d(true);
            }
        }
        C7045d c7045d2 = this.f32726a;
        if (c7045d2 != null) {
            c7045d2.mo32346s();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35551a(ViewGroup viewGroup, int i10) {
        C7045d c7045d;
        if (!C6510d.f30575n || (c7045d = this.f32726a) == null) {
            return;
        }
        c7045d.m32322a(viewGroup, i10);
        this.f32726a.mo32346s();
    }

    /* JADX INFO: renamed from: a */
    public void m35552a(ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, String str, Bundle bundle, boolean z10) {
        if (bundle == null) {
            return;
        }
        bundle.putBoolean("isOrientationChange", z10);
        if (bundle.getInt("source", 0) == 11) {
            m35532a(viewGroup, interfaceC7030a, str, bundle);
        } else {
            m35538b(viewGroup, interfaceC7030a, str, bundle);
        }
        if (this.f32727b != null) {
            C6823s.m34780f0().m34941u();
            if (C6938i.m36542u().m36568l()) {
                C6828x.m34987a().m35305j();
            }
            this.f32727b.mo32313i();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35532a(ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, String str, Bundle bundle) {
        if (bundle != null) {
            bundle.putInt("page", 1);
        }
        if (this.f32727b == null) {
            C7043b c7043b = new C7043b(C6784b.m34169g0().m34226e(), viewGroup, new f(), C6378a.f29433a.m31110k());
            this.f32727b = c7043b;
            c7043b.m32302a(new g(this));
            this.f32727b.m32303a(str, bundle, C6828x.m34987a().m35144A());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35550a(Message message) {
        C7043b c7043b;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMUgcViewController", "onTrafficLightEvent: " + message.arg1 + ", " + message.arg2);
        }
        if (message.arg1 == 2 && (c7043b = this.f32727b) != null && c7043b.m32308d()) {
            this.f32727b.m32300a(message.arg2);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m35554a(int i10) {
        C7043b c7043b = this.f32727b;
        return c7043b != null && c7043b.m32306b(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m35549a(int i10, int i11, Intent intent) {
        C7043b c7043b = this.f32727b;
        if (c7043b != null) {
            c7043b.m32301a(i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m35534a(boolean z10) {
        C6509c.m32294b(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m35548a() {
        C7043b c7043b = this.f32727b;
        if (c7043b != null && c7043b.m32308d()) {
            this.f32727b.mo32305b();
        }
        C7045d c7045d = this.f32726a;
        if (c7045d == null || !c7045d.m32342o()) {
            return;
        }
        this.f32726a.m37560u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35529a(int i10, Bundle bundle) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMUgcViewController", "handleOnClickButton(), clickType = " + i10 + " bundle = " + bundle);
        }
        if (i10 == 1) {
            C6851a.m35113X1().m35152C1();
            BNRouteGuider.getInstance().calcOtherRoute(bundle.getString("event_id", null), 1, 27);
        } else if (i10 != 2) {
            if (i10 != 3) {
                return;
            }
            m35530a(bundle);
        } else {
            C6851a.m35113X1().m35152C1();
            Bundle bundle2 = new Bundle();
            bundle2.putInt(MapItem.KEY_JAM_INDEX, bundle.getInt(MapItem.KEY_JAM_INDEX, -1));
            bundle2.putInt("jamVer", bundle.getInt("jamVersion", -1));
            BNRouteGuider.getInstance().calcOtherRoute(null, 1, 34, bundle2);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m35536a(String str, GeoPoint geoPoint) {
        RoutePlanNode routePlanNodeM22508g;
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f == null || (routePlanNodeM22508g = c4927f.m22508g()) == null) {
            return false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMUgcViewController", "isContainerEndNode: " + routePlanNodeM22508g);
        }
        if (!TextUtils.isEmpty(str)) {
            return str.equals(routePlanNodeM22508g.getUID());
        }
        GeoPoint geoPoint2 = routePlanNodeM22508g.mGeoPoint;
        if (geoPoint2 == null || geoPoint == null) {
            return false;
        }
        return m35535a(geoPoint, geoPoint2);
    }

    /* JADX INFO: renamed from: a */
    private boolean m35535a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        return geoPoint != null && geoPoint2 != null && geoPoint.getLatitudeE6() > 0 && geoPoint.getLongitudeE6() > 0 && Math.abs(geoPoint.getLongitudeE6() - geoPoint2.getLongitudeE6()) < 2 && Math.abs(geoPoint.getLatitudeE6() - geoPoint2.getLatitudeE6()) < 2;
    }
}
