package com.baidu.navisdk.pronavi.p154ui.newnavi.component;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.tts.C4621c;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.framework.lifecycle.C4748b;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6856b;
import com.baidu.navisdk.pronavi.data.C5445g;
import com.baidu.navisdk.pronavi.data.model.C5467j;
import com.baidu.navisdk.pronavi.data.p138vm.C5498d;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.logic.roadname.C5791a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15526s;
import p687vo.C19614g0;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewRoadNameComponent extends RGUiComponent<C5978b> implements InterfaceC4673a0 {

    /* JADX INFO: renamed from: s */
    private C6856b f29147s;

    /* JADX INFO: renamed from: t */
    private C5498d f29148t;

    /* JADX INFO: renamed from: u */
    private C5548c f29149u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNewRoadNameComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    private final void m30719K() {
        this.f29148t = (C5498d) ((C5978b) m21129l()).mo25969c(C5498d.class);
        this.f29149u = (C5548c) ((C5978b) m21129l()).mo25969c(C5548c.class);
        C5498d c5498d = this.f29148t;
        if (c5498d != null) {
            c5498d.m26780e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.f0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewRoadNameComponent.m30729a(this.f29179a, (Integer) obj);
                }
            });
            c5498d.m26782g().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.g0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewRoadNameComponent.m30728a(this.f29181a, (Boolean) obj);
                }
            });
        }
        C5548c c5548c = this.f29149u;
        if (c5548c != null) {
            c5548c.m27093e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.h0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewRoadNameComponent.m30730b(this.f29183a, (Boolean) obj);
                }
            });
        }
        final C5467j c5467j = (C5467j) ((C5978b) m21129l()).m25968b(C5467j.class);
        if (c5467j != null) {
            c5467j.m26501b().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.i0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewRoadNameComponent.m30727a(c5467j, this, (C5467j.a) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: L */
    private final C5791a.b m30721L() {
        C1014a0<C5791a.b> c1014a0M26781f;
        C5498d c5498d = this.f29148t;
        if (c5498d == null || (c1014a0M26781f = c5498d.m26781f()) == null) {
            return null;
        }
        return c1014a0M26781f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    private final void m30722M() {
        C6856b c6856b = new C6856b((C5978b) m21129l(), ((C5978b) m21129l()).mo20774a(), ((C5978b) m21129l()).m29097S(), ((C5978b) m21129l()).m26210z());
        this.f29147s = c6856b;
        c6856b.m35481b(m37917p());
    }

    /* JADX INFO: renamed from: N */
    private final boolean m30725N() {
        C4748b c4748bM26782g;
        C5498d c5498d = this.f29148t;
        if (c5498d == null || (c4748bM26782g = c5498d.m26782g()) == null) {
            return true;
        }
        return c4748bM26782g.m21388a();
    }

    /* JADX INFO: renamed from: O */
    private final void m30726O() {
        Integer value;
        C4750d<Integer> c4750dM26780e;
        C6856b c6856b = this.f29147s;
        if (c6856b != null) {
            C5498d c5498d = this.f29148t;
            if (c5498d == null || (c4750dM26780e = c5498d.m26780e()) == null || (value = c4750dM26780e.getValue()) == null) {
                value = 0;
            }
            c6856b.m35483e(value.intValue());
            if (m30725N()) {
                c6856b.m35480a(m30721L());
            } else {
                c6856b.mo23851a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30727a(C5467j c5467j, RGNewRoadNameComponent rGNewRoadNameComponent, C5467j.a aVar) {
        c5467j.getClass();
        rGNewRoadNameComponent.getClass();
        C5445g c5445gM26502c = c5467j.m26502c();
        String strM26282a = c5445gM26502c != null ? c5445gM26502c.m26282a() : null;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewRoadNameComponent.f22318g, "RGHighwayM state: " + aVar + ", playText: [" + strM26282a + ']');
        }
        if (aVar == C5467j.a.ENTER && strM26282a != null && (!C19614g0.m93923o0(strM26282a))) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - BNSettingManager.getHighwayPlayTtsTime() > 86400000) {
                TTSPlayerControl.playTTS(new C4621c.a(strM26282a).m20727a(true).m20728a());
                BNSettingManager.putHighwayPlayTtsTime(jCurrentTimeMillis);
            } else if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(rGNewRoadNameComponent.f22318g, "RGHighwayM:播报间隔小于24小时，不播报");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m30730b(RGNewRoadNameComponent rGNewRoadNameComponent, Boolean bool) {
        C6856b c6856b;
        rGNewRoadNameComponent.getClass();
        if (!((C5978b) rGNewRoadNameComponent.f22320i).m26186K() || (c6856b = rGNewRoadNameComponent.f29147s) == null) {
            return;
        }
        c6856b.m35478S();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: G */
    public void mo29080G() {
        C6856b c6856b;
        super.mo29080G();
        if (!m30725N() || (c6856b = this.f29147s) == null) {
            return;
        }
        c6856b.m35480a(m30721L());
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent
    /* JADX INFO: renamed from: H */
    public void mo28738H() {
        super.mo28738H();
        C6856b c6856b = this.f29147s;
        if (c6856b != null) {
            c6856b.mo23851a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        C6856b c6856b;
        C6856b c6856b2;
        C6856b c6856b3;
        C6856b c6856b4;
        C6856b c6856b5;
        C6856b c6856b6;
        C6856b c6856b7;
        super.mo26216c(str, str2, bundle);
        if (C15526s.m79938b(str, RGFSMTable.FsmState.EnlargeRoadmap) && this.f28203q == 2 && (c6856b7 = this.f29147s) != null) {
            c6856b7.m35479T();
        }
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1714812435:
                    if (!str2.equals(RGFSMTable.FsmState.Highway)) {
                    }
                    if (!m30725N() && (c6856b3 = this.f29147s) != null) {
                        c6856b3.m35480a(m30721L());
                        break;
                    }
                    break;
                case -1557469827:
                    if (!str2.equals(RGFSMTable.FsmState.NaviReady)) {
                    }
                    c6856b6 = this.f29147s;
                    if (c6856b6 != null) {
                        c6856b6.mo23851a();
                    }
                    break;
                case -1510446851:
                    if (str2.equals(RGFSMTable.FsmState.IndoorPark) && !C15526s.m79938b(RGFSMTable.FsmState.IndoorParkBrowse, str) && (c6856b = this.f29147s) != null) {
                        c6856b.mo23851a();
                    }
                    break;
                case -790691271:
                    if (!str2.equals(RGFSMTable.FsmState.ArriveDest)) {
                    }
                    c6856b6 = this.f29147s;
                    if (c6856b6 != null) {
                        c6856b6.mo23851a();
                    }
                    break;
                case 82833682:
                    if (str2.equals(RGFSMTable.FsmState.Voice) && (c6856b2 = this.f29147s) != null) {
                        c6856b2.mo23851a();
                    }
                    break;
                case 84718887:
                    if (!str2.equals(RGFSMTable.FsmState.NearbySearch)) {
                    }
                    c6856b6 = this.f29147s;
                    if (c6856b6 != null) {
                        c6856b6.mo23851a();
                    }
                    break;
                case 226885706:
                    if (!str2.equals(RGFSMTable.FsmState.SimpleGuide)) {
                    }
                    if (!m30725N()) {
                    }
                    break;
                case 661670346:
                    if (str2.equals(RGFSMTable.FsmState.EnlargeRoadmap)) {
                        if (m30725N() && (c6856b5 = this.f29147s) != null) {
                            c6856b5.m35480a(m30721L());
                        }
                        if (this.f28203q == 2 && (c6856b4 = this.f29147s) != null) {
                            c6856b4.m35477R();
                            break;
                        }
                    }
                    break;
                case 727722098:
                    if (!str2.equals(RGFSMTable.FsmState.DynamicLayer)) {
                    }
                    c6856b6 = this.f29147s;
                    if (c6856b6 != null) {
                        c6856b6.mo23851a();
                    }
                    break;
                case 1028825682:
                    if (!str2.equals(RGFSMTable.FsmState.BrowseMap)) {
                    }
                    c6856b6 = this.f29147s;
                    if (c6856b6 != null) {
                        c6856b6.mo23851a();
                    }
                    break;
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        C6856b c6856b = this.f29147s;
        if (c6856b != null) {
            c6856b.mo23857a(z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C6856b c6856b = this.f29147s;
        if (c6856b != null) {
            c6856b.mo23860b();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        C6856b c6856b = this.f29147s;
        if (c6856b != null) {
            return c6856b.mo21135k();
        }
        return null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGNewRoadNameComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bnav_rg_cur_road_name_container;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30722M();
        m30719K();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        return super.mo27505b(i10, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30728a(RGNewRoadNameComponent rGNewRoadNameComponent, Boolean bool) {
        rGNewRoadNameComponent.getClass();
        if (C15526s.m79938b(bool, Boolean.TRUE)) {
            C6856b c6856b = rGNewRoadNameComponent.f29147s;
            if (c6856b != null) {
                c6856b.m35480a(rGNewRoadNameComponent.m30721L());
                return;
            }
            return;
        }
        C6856b c6856b2 = rGNewRoadNameComponent.f29147s;
        if (c6856b2 != null) {
            c6856b2.mo23851a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30729a(RGNewRoadNameComponent rGNewRoadNameComponent, Integer num) {
        rGNewRoadNameComponent.getClass();
        C6856b c6856b = rGNewRoadNameComponent.f29147s;
        if (c6856b != null) {
            c6856b.m35483e(num == null ? 0 : num.intValue());
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() == 11111) {
            return C4330h.m19157a().m19159a(this.f29147s);
        }
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        m30722M();
        C6856b c6856b = this.f29147s;
        if (c6856b != null) {
            c6856b.m35478S();
        }
        m30726O();
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo28924c() {
        super.mo28924c();
        C6856b c6856b = this.f29147s;
        if (c6856b != null) {
            c6856b.mo23840Q();
        }
    }
}
