package com.baidu.navisdk.pronavi.icar.p140ui.phonebind;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.data.p138vm.C5494c;
import com.baidu.navisdk.pronavi.icar.p140ui.phonebind.data.C5672a;
import com.baidu.navisdk.pronavi.icar.p140ui.phonebind.p141vm.C5674a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.C7397j;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.HashMap;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGPhoneCarBindComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private boolean f27375s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGPhoneCarBindComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m27623K() {
        if (C6813d.m34556K().m34633l()) {
            C6813d.m34556K().m34617c();
            return;
        }
        m27625L();
        ((C5978b) this.f22320i).m26210z().mo37331b(true);
        RouteGuideFSM.getInstance().setFullViewByUser(true);
    }

    /* JADX INFO: renamed from: L */
    private final void m27625L() {
        if (C6938i.m36542u().m36568l()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "exitEnlargeMapState: ");
            }
            C6784b.m34169g0().m34249z();
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
            C6938i.m36542u().m36556b(0);
            C7411b.m39083r().m39089b("3.q.2");
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m27626M() {
        if (C6813d.m34556K().m34633l()) {
            m27628O();
        } else {
            m27629P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final void m27627N() {
        C5494c c5494c = (C5494c) ((C5978b) this.f22320i).mo25969c(C5494c.class);
        if (c5494c != null) {
            c5494c.m26738a(true);
        }
    }

    /* JADX INFO: renamed from: O */
    private final boolean m27628O() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onClickIndoorParkBtn: ");
        }
        if (((C5978b) this.f22320i).m26194c(RGFSMTable.FsmState.IndoorParkBrowse)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
        }
        C6813d.m34556K().m34643v();
        return true;
    }

    /* JADX INFO: renamed from: P */
    private final boolean m27629P() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onClickNormalNaviBtn.onClick() -> getFullViewState = " + C6936g.m36525g().m36530a());
        }
        if (((C5978b) this.f22320i).m26194c(RGFSMTable.FsmState.BrowseMap)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
        }
        m27625L();
        boolean zM36530a = C6936g.m36525g().m36530a();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onClicked: " + zM36530a);
        }
        InterfaceC7030a interfaceC7030aM26210z = ((C5978b) this.f22320i).m26210z();
        if (!zM36530a) {
            boolean zMo37331b = interfaceC7030aM26210z != null ? interfaceC7030aM26210z.mo37331b(true) : false;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "onFullViewBtnClicked: " + zMo37331b);
            }
            if (zMo37331b) {
                C6828x.m34987a().m35315l(0);
                RouteGuideFSM.getInstance().setFullViewByUser(true);
                if (((C5978b) this.f22320i).m26208x() != null) {
                    InterfaceC4704l interfaceC4704lM26208x = ((C5978b) this.f22320i).m26208x();
                    interfaceC4704lM26208x.getClass();
                    interfaceC4704lM26208x.mo20006i(true);
                }
            }
        } else if (interfaceC7030aM26210z != null) {
            interfaceC7030aM26210z.mo37326a(3, 0, 0, null);
            RouteGuideFSM.getInstance().setFullViewByUser(false);
            if (((C5978b) this.f22320i).m26208x() != null) {
                InterfaceC4704l interfaceC4704lM26208x2 = ((C5978b) this.f22320i).m26208x();
                interfaceC4704lM26208x2.getClass();
                interfaceC4704lM26208x2.mo20006i(false);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final void m27630Q() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onOperableNotificationHide: ");
        }
        m27626M();
        this.f27375s = false;
        m27627N();
    }

    /* JADX INFO: renamed from: a */
    private final void m27635a(C5672a c5672a) {
        String str;
        String str2;
        boolean z10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g + ':', "handleBindData: " + c5672a);
        }
        int iM27660d = c5672a.m27660d();
        if (iM27660d == 1) {
            switch (c5672a.m27657a()) {
                case 17:
                case 18:
                    m27640c("正在为您同步手机端路线");
                    break;
                case 19:
                    m27640c("路线规划中");
                    break;
            }
        }
        if (iM27660d != 2) {
            if (iM27660d == 3 || iM27660d == 4) {
                switch (c5672a.m27657a()) {
                    case 17:
                    case 18:
                        m27640c("同步手机端路线失败，请稍后重试");
                        break;
                    case 19:
                        m27640c("路线规划失败");
                        break;
                }
            }
            return;
        }
        switch (c5672a.m27657a()) {
            case 17:
                if (c5672a.m27659c() == 2) {
                    str2 = "手机端有新的路线";
                    str = "手机端有新路线，是否切换";
                    z10 = true;
                } else {
                    str = "手机端已更换终点为" + c5672a.m27658b();
                    str2 = "手机端已更改终点";
                    z10 = false;
                }
                String str3 = c5672a.m27659c() == 2 ? "切换路线" : "切换终点";
                if (!TextUtils.isEmpty(str2)) {
                    TTSPlayerControl.playXDTTSText(str2, 1);
                }
                m27636a(str, str3, z10);
                break;
            case 18:
                m27640c("已成功同步手机端路线");
                break;
            case 19:
                C6823s.m34780f0().m34901d(144);
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m27640c(String str) {
        C6828x.m34987a().m35278e(144).m35925k(100).m35921g(3000).m35916c(str).mo23955g();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f27375s = false;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGPhoneCarBindComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        super.mo27552r();
        C5674a c5674a = (C5674a) ((C5978b) this.f22320i).mo25969c(C5674a.class);
        if (c5674a != null) {
            c5674a.m27666d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.phonebind.b
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGPhoneCarBindComponent.m27632a(this.f27385a, (C5672a) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.phonebind.RGPhoneCarBindComponent$a */
    public static final class C5668a extends C6920u.l {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f27377b;

        public C5668a(boolean z10) {
            this.f27377b = z10;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27642a(Bundle bundle) {
            RGPhoneCarBindService rGPhoneCarBindService;
            if (!C15526s.m79938b(bundle != null ? bundle.get("source") : null, "new_route_from_phone") && (rGPhoneCarBindService = (RGPhoneCarBindService) ((C5978b) ((Func) RGPhoneCarBindComponent.this).f22320i).m25971e("RGPhoneCarBindService")) != null) {
                rGPhoneCarBindService.m27655y();
            }
            RGPhoneCarBindComponent.this.m27630Q();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C6823s.m34780f0().m34916f(144);
            RGPhoneCarBindService rGPhoneCarBindService = (RGPhoneCarBindService) ((C5978b) ((Func) RGPhoneCarBindComponent.this).f22320i).m25971e("RGPhoneCarBindService");
            if (rGPhoneCarBindService != null) {
                rGPhoneCarBindService.m27655y();
            }
            RGPhoneCarBindComponent.this.m27630Q();
            RGPhoneCarBindComponent.this.m27637a(false, this.f27377b);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C6823s.m34780f0().m34916f(144);
            RGPhoneCarBindService rGPhoneCarBindService = (RGPhoneCarBindService) ((C5978b) ((Func) RGPhoneCarBindComponent.this).f22320i).m25971e("RGPhoneCarBindService");
            if (rGPhoneCarBindService != null) {
                rGPhoneCarBindService.m27656z();
            }
            RGPhoneCarBindComponent.this.m27630Q();
            RGPhoneCarBindComponent.this.m27637a(true, this.f27377b);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            RGPhoneCarBindComponent.this.m27627N();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute: " + c4323a);
        }
        if (c4323a.m19143f() == 50100) {
            return C4330h.m19157a().m19159a(Boolean.valueOf(this.f27375s));
        }
        return super.mo19154a(c4323a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27632a(RGPhoneCarBindComponent rGPhoneCarBindComponent, C5672a c5672a) {
        rGPhoneCarBindComponent.getClass();
        if (c5672a != null) {
            rGPhoneCarBindComponent.m27635a(c5672a);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m27636a(String str, String str2, final boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showSyncRouteOperableNotification: mainTitleText = " + str + ", confirmText = " + str2);
        }
        if (!C6823s.m34780f0().m34878b(144)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showSyncRouteOperableNotification: allowOperableNotificationShow false");
            }
        } else {
            this.f27375s = true;
            m27623K();
            C6828x.m34987a().m35285f(144).m36311o(100).m36290e(20000).m36277a(str).m36287c(str2).m36283b("取消").m36298h(false).m36310n(true).m36312o(true).m36276a(new C5668a(z10)).m36272a(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.icar.ui.phonebind.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RGPhoneCarBindComponent.m27633a(this.f27383a, z10, view);
                }
            }).mo23955g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27633a(RGPhoneCarBindComponent rGPhoneCarBindComponent, boolean z10, View view) {
        rGPhoneCarBindComponent.getClass();
        C6823s.m34780f0().m34916f(144);
        RGPhoneCarBindService rGPhoneCarBindService = (RGPhoneCarBindService) ((C5978b) rGPhoneCarBindComponent.f22320i).m25971e("RGPhoneCarBindService");
        if (rGPhoneCarBindService != null) {
            rGPhoneCarBindService.m27655y();
        }
        rGPhoneCarBindComponent.m27630Q();
        rGPhoneCarBindComponent.m27637a(false, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m27637a(boolean z10, boolean z11) {
        HashMap map = new HashMap();
        map.put("click_confirm", Boolean.valueOf(z10));
        map.put("switch_route", Boolean.valueOf(z11));
        C7397j.f35454a.m38987a(3, "BNProNav.RouteSync", map);
    }
}
