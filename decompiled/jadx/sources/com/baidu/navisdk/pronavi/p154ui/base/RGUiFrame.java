package com.baidu.navisdk.pronavi.p154ui.base;

import android.content.res.Configuration;
import android.view.View;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5786a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.state.RGUiStateFrame;
import com.baidu.navisdk.pronavi.state.RGUiStateModuleGroup;
import com.baidu.navisdk.uiframe.UiModuleGroup;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.map.InterfaceC7543h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RGUiFrame<C extends C5978b> extends RGUiStateFrame<C> {

    /* JADX INFO: renamed from: v */
    private final ArrayList<InterfaceC4673a0> f28206v;

    public RGUiFrame(String str, C c10, View view, boolean z10) {
        super(str, c10, view, z10);
        this.f28206v = new ArrayList<>(8);
    }

    /* JADX INFO: renamed from: b */
    private void m29084b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a(this.f34618a, "onDisableAnimation: " + z10);
        }
        ((RGUiStateModuleGroup) m37914e()).m28941b(z10);
    }

    /* JADX INFO: renamed from: D */
    public InterfaceC4673a0[] m29085D() {
        this.f28206v.clear();
        for (LifecycleOwner lifecycleOwner : m37914e().m37922w().values()) {
            if (lifecycleOwner != null && lifecycleOwner.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                if (lifecycleOwner instanceof InterfaceC4673a0) {
                    this.f28206v.add((InterfaceC4673a0) lifecycleOwner);
                }
                if (lifecycleOwner instanceof RGUiStateModuleGroup) {
                    for (LifecycleOwner lifecycleOwner2 : ((RGUiStateModuleGroup) lifecycleOwner).m37922w().values()) {
                        if ((lifecycleOwner2 instanceof InterfaceC4673a0) && lifecycleOwner2.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                            this.f28206v.add((InterfaceC4673a0) lifecycleOwner2);
                        }
                    }
                }
            }
        }
        if (this.f28206v.isEmpty()) {
            return null;
        }
        return (InterfaceC4673a0[]) this.f28206v.toArray(new InterfaceC4673a0[0]);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: a */
    public void mo29070a(HashMap<String, Object> map) {
        super.mo29070a(map);
        InterfaceC7543h interfaceC7543hM26205u = ((C5978b) this.f34623f).m26205u();
        if (map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            if ("compass".equals(key)) {
                interfaceC7543hM26205u.mo39996c(((Boolean) entry.getValue()).booleanValue());
            } else if ("dpiscale".equals(key)) {
                interfaceC7543hM26205u.setDpiScale(((Float) entry.getValue()).floatValue());
            } else if ("map_2d_look".equals(key)) {
                interfaceC7543hM26205u.mo39995b(((Boolean) entry.getValue()).booleanValue());
            } else if ("3dcarlogo".equals(key)) {
                EnumC4802b.FUNC_CLICK_CARLOGO.m21673a(((Boolean) entry.getValue()).booleanValue());
            } else if ("clickRouteSwitch".equals(key)) {
                EnumC4802b.FUNC_CLICK_SWITCH_ROUTE.m21673a(((Boolean) entry.getValue()).booleanValue());
            } else if ("xiaoDu".equals(key)) {
                C6741d.m33915k().m33923b(13, ((Boolean) entry.getValue()).booleanValue());
            } else if ("xiaoDuSceneaid".equals(key)) {
                EnumC4802b.FUNC_XIAODU_SCENEAID.m21672a("ssUiFrame", ((Boolean) entry.getValue()).booleanValue());
            } else if ("ugcDetail".equals(key)) {
                EnumC4802b.FUNC_UGC_DETAILS.m21672a("ssUiFrame", ((Boolean) entry.getValue()).booleanValue());
            } else if ("isSimpleGuideModel".equals(key)) {
                BNMapController.getInstance().setSimpleModeGuide(((Boolean) entry.getValue()).booleanValue());
            } else if ("isShowServiceAreaList".equals(key)) {
                EnumC4802b.FUNC_SERVICE_AREA_LIST_PANEL.m21672a("ssUiFrame", ((Boolean) entry.getValue()).booleanValue());
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateFrame, com.baidu.navisdk.uiframe.state.UiStateFrame, com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: h */
    public void mo26143h() {
        super.mo26143h();
        ((C5978b) this.f34623f).m26209y().init(((C5978b) this.f34623f).mo20781e(), ((C5978b) this.f34623f).mo26199o());
        ((C5978b) this.f34623f).m26189a(this);
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateFrame, com.baidu.navisdk.uiframe.state.UiStateFrame, com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: i */
    public void mo26144i() {
        super.mo26144i();
        C c10 = this.f34623f;
        if (c10 != 0) {
            InterfaceC5786a interfaceC5786aM26200p = ((C5978b) c10).m26200p();
            if (interfaceC5786aM26200p != null) {
                interfaceC5786aM26200p.removeUiStateListener(this);
            }
            InterfaceC6638b interfaceC6638bM26176A = ((C5978b) this.f34623f).m26176A();
            if (interfaceC6638bM26176A != null) {
                interfaceC6638bM26176A.onDestroy();
            }
            ((C5978b) this.f34623f).mo19461d();
        }
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: a */
    public void mo26134a(Configuration configuration, View view) {
        InterfaceC6638b interfaceC6638bM26176A;
        C c10 = this.f34623f;
        if (c10 != 0) {
            ((C5978b) c10).m26209y().init(((C5978b) this.f34623f).mo20781e(), configuration.orientation);
            interfaceC6638bM26176A = ((C5978b) this.f34623f).m26176A();
            if (interfaceC6638bM26176A != null) {
                interfaceC6638bM26176A.mo26162a(((C5978b) this.f34623f).mo20781e(), configuration.orientation);
            }
        } else {
            interfaceC6638bM26176A = null;
        }
        super.mo26134a(configuration, view);
        if (interfaceC6638bM26176A != null) {
            interfaceC6638bM26176A.mo26172b();
            interfaceC6638bM26176A.mo26174c();
        }
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        if (c4323a.m19143f() != 1001) {
            return super.mo19154a(c4323a);
        }
        m29084b(c4323a.m19134b("paramA"));
        return null;
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: a */
    public UiModuleGroup<C> mo28888a(View view) {
        return new RGUiModuleGroup<C>(this, (C5978b) this.f34623f, view) { // from class: com.baidu.navisdk.pronavi.ui.base.RGUiFrame.1
            @Override // com.baidu.navisdk.framework.func.Func
            /* JADX INFO: renamed from: m */
            public String mo19430m() {
                return "RGUiModular";
            }
        };
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateFrame
    /* JADX INFO: renamed from: a */
    public void mo28899a(boolean z10) {
        ((C5978b) this.f34623f).m26176A().mo26169a(z10);
        super.mo28899a(z10);
    }
}
