package com.baidu.navisdk.pronavi.p154ui.entertips;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.query.C4355a;
import com.baidu.navisdk.asr.query.C4357c;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.module.diyspeak.C6961e;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.data.p138vm.C5525g;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5503c;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5504d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7287r0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.navisdk.yellowtipdata.model.C7490c;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import com.hjq.permissions.Permission;
import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGEnterTipsComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private final C5525g f28653s;

    /* JADX INFO: renamed from: t */
    private final C5503c f28654t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC1017b0<C5504d> f28655u;

    /* JADX INFO: renamed from: v */
    private final C6145b f28656v;

    /* JADX INFO: renamed from: w */
    private final C6144a f28657w;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.entertips.RGEnterTipsComponent$a */
    public static final class C6144a extends AbstractRunnableC7425b {
        public C6144a() {
            super("delayShowRunnable");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            RGEnterTipsComponent.this.m29987R();
            RGEnterTipsComponent.this.m29984O();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.entertips.RGEnterTipsComponent$b */
    public static final class C6145b extends AbstractRunnableC7425b {
        public C6145b() {
            super("hideBeiDouRunnable");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C5525g c5525g = RGEnterTipsComponent.this.f28653s;
            C4750d<Boolean> c4750dM26874e = c5525g != null ? c5525g.m26874e() : null;
            if (c4750dM26874e == null) {
                return;
            }
            c4750dM26874e.setValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGEnterTipsComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f28653s = (C5525g) c5978b.mo25969c(C5525g.class);
        this.f28654t = (C5503c) ((C5978b) this.f22320i).mo25969c(C5503c.class);
        this.f28655u = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.entertips.a
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGEnterTipsComponent.m29990a(this.f28660a, (C5504d) obj);
            }
        };
        this.f28656v = new C6145b();
        this.f28657w = new C6144a();
    }

    /* JADX INFO: renamed from: K */
    private final void m29979K() {
        C6942m.m36610w().m36623c().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.entertips.b
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGEnterTipsComponent.m29991a(this.f28661a, obj);
            }
        });
    }

    /* JADX INFO: renamed from: L */
    private final boolean m29981L() {
        C5525g c5525g = this.f28653s;
        c5525g.getClass();
        if (c5525g.m26873d() || !C5032a.m23099b().m23105a("open_bei_dou_guide", true) || ((C5978b) this.f22320i).m26184I()) {
            return false;
        }
        Context contextMo20774a = ((C5978b) this.f22320i).mo20774a();
        C4355a.m19359a(contextMo20774a).m19363a("local_guide_bei_dou", new C4357c(Integer.MAX_VALUE, C5032a.m23099b().m23101a("bei_dou_guide_count", 2), 1));
        if (!C4355a.m19359a(contextMo20774a).m19366d("local_guide_bei_dou")) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("matchFreq not match");
            }
            return false;
        }
        if (C6813d.m34556K().m34635n()) {
            return false;
        }
        C5503c c5503c = this.f28654t;
        c5503c.getClass();
        C5504d value = c5503c.m26833f().getValue();
        if (value != null && value.m26849e() && value.m26843b() == 2) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38121e("canShowBeiDouGuide");
            }
            return true;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38121e("observerSatelliteData");
        }
        m29982M();
        return false;
    }

    /* JADX INFO: renamed from: M */
    private final void m29982M() {
        C5503c c5503c = this.f28654t;
        c5503c.getClass();
        c5503c.m26833f().observe(this, this.f28655u);
    }

    /* JADX INFO: renamed from: N */
    private final void m29983N() {
        C6942m.m36610w().m36623c().removeObservers(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final void m29984O() {
        ((C5978b) this.f22320i).m20786j().m19141e("RGDialogsComponent").m19123a(10004).m19126a();
    }

    /* JADX INFO: renamed from: P */
    private final boolean m29985P() {
        int i10;
        C7490c.g gVarM39559g;
        int i11 = BNRoutePlaner.getInstance().m20500g().m20449e().f21873f;
        boolean zIsEmpty = TextUtils.isEmpty(C5232a.f25537o);
        boolean z10 = !zIsEmpty;
        boolean z11 = i11 == 5 || i11 == 39 || i11 == 15 || i11 == 22 || i11 == 35 || i11 == 103;
        boolean z12 = zIsEmpty && z11;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("handleFirstGuideNotification() --> isEnterWithMrsl = " + z10 + ", isDirectEntry = " + z11 + ", isDirectToNav = " + z12 + ", entry= " + i11);
        }
        if (!z12) {
            return false;
        }
        C6949t.m36781t().m36794a(true);
        Bundle bundle = new Bundle();
        ArrayList<Bundle> arrayList = new ArrayList<>();
        JNIGuidanceControl.getInstance().getNotificationYBarMsg(bundle, arrayList);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleFirstGuideNotification() --> outBundle=" + bundle);
            for (Bundle bundle2 : arrayList) {
                EnumC7268i.PRO_NAV.m38122e(this.f22318g, "handleFirstGuideNotification() --> childList b:" + bundle2);
            }
        }
        if (bundle.isEmpty() || bundle.getBoolean("showPanel", false) || (gVarM39559g = C7490c.m39542c().m39559g((i10 = bundle.getInt("tipId", -1)))) == null) {
            return false;
        }
        if (i10 == 48) {
            C6823s.m34780f0().m34912e(bundle);
        } else if (2 == gVarM39559g.m39597c()) {
            C6823s.m34780f0().m34830a(bundle, arrayList);
        } else if (i10 == 46) {
            C6949t.m36781t().m36809o();
            C6949t.m36781t().m36794a(false);
        } else if (i10 != 33 || !C5232a.f25539q) {
            if (i10 == 3 && (!C4820j.m21710e() || !C6823s.m34780f0().mo27965o(1))) {
                return false;
            }
            C6823s.m34780f0().m34899d(bundle);
        }
        return true;
    }

    /* JADX INFO: renamed from: Q */
    private final void m29986Q() {
        if (m29988S()) {
            C7424a.m39134a((AbstractRunnableC7425b) this.f28657w, 4000L);
        } else {
            m29987R();
            m29984O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final void m29987R() {
        if (!C7259d0.m38034b(C4665a.m20958c().m20959a())) {
            C6823s.m34780f0().m34827X();
        }
        boolean zM29985P = m29985P();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showDirectYB: " + zM29985P);
        }
        if (C5232a.f25532j != 2 && BNRoutePlaner.getInstance().m20332B() && C5232a.f25538p != 1) {
            C6828x.m34987a().m35338q(true);
        }
        C6823s.m34780f0().m34920g(1, C5232a.f25538p == 9);
        if (BNCommSettingManager.getInstance().getPrefRoutPlanMode() == 2) {
            if (BNRoutePlaner.getInstance().m20500g() != null && BNRoutePlaner.getInstance().m20332B()) {
                C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_offline_route_plan_succeed_tips), true);
            } else if (!BNRoutePlaner.getInstance().m20332B()) {
                C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_offline_to_online_succeed_tips), true);
            }
        } else if (C6929b0.f33534B && C6823s.m34780f0().m34921h() == -1 && !zM29985P) {
            C6929b0.f33534B = false;
        }
        C6961e.f33903f.m36935f();
        if (C5232a.f25532j != 2 && !((C5978b) this.f22320i).m26206v().m24977i() && C6741d.m33915k().m33934j() && BNCommSettingManager.getInstance().getFirstVoiceNotifyGuide() && C7287r0.m38267a(((C5978b) this.f22320i).mo20781e(), Permission.RECORD_AUDIO) && C5044f.m23195c().f24119c.f24321v == 0) {
            C6823s.m34780f0().m34820Q();
        }
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o == null || !voiceInterfaceImplProxyM21165o.isCloudDefaultTTSSwitched() || voiceInterfaceImplProxyM21165o.isCloudDefaultTTSSwitchNotificationShow()) {
            return;
        }
        C6784b.m34169g0().m34248y().m34990c();
    }

    /* JADX INFO: renamed from: S */
    private final boolean m29988S() {
        if (!m29981L()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (!enumC7268i.m38120d()) {
                return false;
            }
            enumC7268i.m38121e("tryBeiDouGuide false");
            return false;
        }
        C5503c c5503c = this.f28654t;
        c5503c.getClass();
        c5503c.m26833f().removeObserver(this.f28655u);
        boolean zM36453v = C6929b0.m36405D().m36453v();
        boolean zM37611s = C7050b.m37611s();
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38121e("tryBeiDouGuide isShowExiPanel " + zM36453v + ", isDefaultPanel " + zM37611s);
        }
        if (zM37611s && !zM36453v) {
            C5525g c5525g = this.f28653s;
            C4750d<Boolean> c4750dM26874e = c5525g != null ? c5525g.m26874e() : null;
            if (c4750dM26874e != null) {
                c4750dM26874e.setValue(Boolean.TRUE);
            }
            C7424a.m39134a((AbstractRunnableC7425b) this.f28656v, 4000L);
        }
        C6823s.m34780f0().m34819P();
        C5525g c5525g2 = this.f28653s;
        if (c5525g2 != null) {
            c5525g2.m26872a(true);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29990a(RGEnterTipsComponent rGEnterTipsComponent, C5504d c5504d) {
        rGEnterTipsComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("satelliteObserver supportBeiDou " + c5504d.m26849e() + " , gpsSignal " + c5504d.m26843b());
        }
        if (c5504d.m26849e() && c5504d.m26843b() == 2) {
            rGEnterTipsComponent.m29988S();
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m29994c(String str) {
        return TextUtils.equals(RGFSMTable.FsmState.IndoorPark, str) || TextUtils.equals(RGFSMTable.FsmState.IndoorParkBrowse, str) || TextUtils.equals(RGFSMTable.FsmState.IndoorParkChoose, str);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m29979K();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m29983N();
        C7424a.m39130a(this.f28656v);
        C7424a.m39130a(this.f28657w);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGEnterTipsComponent";
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
        if (!m29994c(str) || m29994c(str2)) {
            return;
        }
        m29988S();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() != 10001) {
            return null;
        }
        m29986Q();
        return super.mo19154a(c4323a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29991a(RGEnterTipsComponent rGEnterTipsComponent, Object obj) {
        C4750d<Boolean> c4750dM26874e;
        rGEnterTipsComponent.getClass();
        if (C15526s.m79938b(obj, 1)) {
            C5525g c5525g = rGEnterTipsComponent.f28653s;
            if ((c5525g == null || (c4750dM26874e = c5525g.m26874e()) == null) ? false : C15526s.m79938b(c4750dM26874e.getValue(), Boolean.TRUE)) {
                C5525g c5525g2 = rGEnterTipsComponent.f28653s;
                C4750d<Boolean> c4750dM26874e2 = c5525g2 != null ? c5525g2.m26874e() : null;
                if (c4750dM26874e2 == null) {
                    return;
                }
                c4750dM26874e2.setValue(Boolean.FALSE);
            }
        }
    }
}
