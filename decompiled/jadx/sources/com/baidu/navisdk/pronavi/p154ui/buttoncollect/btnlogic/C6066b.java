package com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic;

import android.view.View;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7084f;
import com.baidu.navisdk.pronavi.data.model.multiroute.C5471a;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5546a;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5547b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6066b extends AbstractC6065a {

    /* JADX INFO: renamed from: b */
    public static final a f28464b = new a(null);

    /* JADX INFO: renamed from: b */
    private final String m29541b(boolean z10, boolean z11) {
        String strM29543c;
        C5546a c5546a;
        C5471a c5471a;
        C4750d<Boolean> c4750dM26528b;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        Boolean value = (c5978bM34245v == null || (c5471a = (C5471a) c5978bM34245v.m25968b(C5471a.class)) == null || (c4750dM26528b = c5471a.m26528b()) == null) ? null : c4750dM26528b.getValue();
        if (C6378a.f29433a.m31110k() && C6851a.m35113X1().m35144A() == 2) {
            C5978b c5978bM34245v2 = C6784b.m34169g0().m34245v();
            if (c5978bM34245v2 == null || (c5546a = (C5546a) c5978bM34245v2.mo25969c(C5546a.class)) == null || (strM29543c = c5546a.m27039f()) == null) {
                strM29543c = "";
            }
        } else {
            strM29543c = m29543c(z10, z11);
        }
        if (C15526s.m79938b(value, Boolean.TRUE)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (!enumC7268i.m38120d()) {
                return "3";
            }
            enumC7268i.m38122e("RGFullBtnLogic", "add UserOP isHasPrefer ");
            return "3";
        }
        if (C15526s.m79938b(strM29543c, "探测路线") || C15526s.m79938b(strM29543c, "全览") || C15526s.m79938b(strM29543c, "")) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (!enumC7268i2.m38120d()) {
                return "1";
            }
            enumC7268i2.m38122e("RGFullBtnLogic", "add UserOP isNormal ");
            return "1";
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (!enumC7268i3.m38120d()) {
            return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        }
        enumC7268i3.m38122e("RGFullBtnLogic", "add UserOP isCurBest ");
        return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
    }

    /* JADX INFO: renamed from: e */
    private final void m29545e(C5978b c5978b) {
        C7411b.m39083r().m39087a("11.0.2.1631", m29541b(f28464b.m29552b(), false), null, null);
        C7411b.m39083r().m39087a("3.3.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        InterfaceC7030a interfaceC7030aM26210z = c5978b.m26210z();
        boolean zMo37331b = interfaceC7030aM26210z != null ? interfaceC7030aM26210z.mo37331b(true) : false;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullBtnLogic", "onFullViewBtnClicked: " + zMo37331b);
        }
        if (zMo37331b) {
            C6828x.m34987a().m35315l(0);
            RouteGuideFSM.getInstance().setFullViewByUser(true);
            if (c5978b.m26208x() != null) {
                InterfaceC4704l interfaceC4704lM26208x = c5978b.m26208x();
                interfaceC4704lM26208x.getClass();
                interfaceC4704lM26208x.mo20006i(true);
            }
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_fullview"));
        }
    }

    /* JADX INFO: renamed from: g */
    private final boolean m29547g(C5978b c5978b) {
        InterfaceC4704l interfaceC4704lM26208x = c5978b != null ? c5978b.m26208x() : null;
        return interfaceC4704lM26208x != null && interfaceC4704lM26208x.mo19962V();
    }

    /* JADX INFO: renamed from: h */
    private final boolean m29548h(C5978b c5978b) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullBtnLogic", "onClickIndoorParkBtn: ");
        }
        if (c5978b.m26194c(RGFSMTable.FsmState.IndoorParkBrowse)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
        }
        C6813d.m34556K().m34643v();
        if (c5978b.m26208x() != null) {
            InterfaceC4704l interfaceC4704lM26208x = c5978b.m26208x();
            interfaceC4704lM26208x.getClass();
            interfaceC4704lM26208x.mo20006i(!C6813d.m34556K().m34632k());
        }
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6075b
    /* JADX INFO: renamed from: a */
    public boolean mo27486a(C5978b c5978b) {
        if (c5978b != null && c5978b.m26184I()) {
            return true;
        }
        if (c5978b != null && c5978b.m26183H()) {
            return true;
        }
        if (C6828x.m34987a().f32543A) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGFullBtnLogic", "visibility: mIsForceSwitchPanelShow");
            }
            return false;
        }
        if (m29547g(c5978b)) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGFullBtnLogic", "visibility: isHideRoadConditionMiniMap");
            }
            return false;
        }
        if (C6828x.m34987a().m35366y0()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGFullBtnLogic", "visibility:isFuzzyMode ");
            }
            return true;
        }
        if (C6828x.m34987a().m35184N0()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGFullBtnLogic", "visibility: isVdrFuzzyMode");
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m29549c(C5978b c5978b) {
        c5978b.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullBtnLogic", "enterFullViewState: inParkNavi =" + C6813d.m34556K().m34633l());
        }
        if (C6813d.m34556K().m34633l()) {
            if (c5978b.m26194c(RGFSMTable.FsmState.IndoorParkBrowse)) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
            }
            C6813d.m34556K().m34617c();
        } else {
            if (c5978b.m26194c(RGFSMTable.FsmState.BrowseMap)) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
            }
            m29535b(c5978b);
            m29545e(c5978b);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m29550d(C5978b c5978b) {
        c5978b.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullBtnLogic", "exitFullViewState: inParkNavi =" + C6813d.m34556K().m34633l());
        }
        if (C6813d.m34556K().m34633l()) {
            if (c5978b.m26194c(RGFSMTable.FsmState.IndoorParkBrowse)) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
            }
            C6813d.m34556K().m34625f();
        } else {
            if (c5978b.m26194c(RGFSMTable.FsmState.BrowseMap)) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
            }
            m29535b(c5978b);
            m29546f(c5978b);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a
    /* JADX INFO: renamed from: f */
    public void mo29539f() {
        C5547b c5547b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullBtnLogic", "updateFullBtnTitle: " + f28464b.m29551a());
        }
        C6083a c6083aM29532a = m29532a();
        if (c6083aM29532a != null) {
            a aVar = f28464b;
            boolean zM29552b = aVar.m29552b();
            boolean zM29551a = aVar.m29551a();
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v != null && (c5547b = (C5547b) c5978bM34245v.mo25969c(C5547b.class)) != null) {
                c5547b.m27063a(zM29551a);
            }
            c6083aM29532a.m29592b(m29540a(zM29552b, zM29551a));
            c6083aM29532a.m29601e(m29544d(zM29552b, zM29551a));
            c6083aM29532a.m29597c(m29543c(zM29552b, zM29551a));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.btnlogic.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m29551a() {
            return C6813d.m34556K().m34633l() ? C6813d.m34556K().m34632k() : C6936g.m36525g().m36530a();
        }

        /* JADX INFO: renamed from: b */
        public final boolean m29552b() {
            C5471a c5471a;
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v == null || (c5471a = (C5471a) c5978bM34245v.m25968b(C5471a.class)) == null) {
                return false;
            }
            return c5471a.m26534g();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m29546f(C5978b c5978b) {
        C7411b.m39083r().m39087a("3.3.1", "1", null, null);
        InterfaceC7030a interfaceC7030aM26210z = c5978b.m26210z();
        if (interfaceC7030aM26210z != null) {
            interfaceC7030aM26210z.mo37326a(3, 0, 0, null);
            RouteGuideFSM.getInstance().setFullViewByUser(false);
            if (c5978b.m26208x() != null) {
                InterfaceC4704l interfaceC4704lM26208x = c5978b.m26208x();
                interfaceC4704lM26208x.getClass();
                interfaceC4704lM26208x.mo20006i(false);
            }
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_fullview_exit"));
        }
    }

    /* JADX INFO: renamed from: c */
    private final String m29543c(boolean z10, boolean z11) {
        String strM27069f;
        C5547b c5547b;
        if (z11) {
            return "退出全览";
        }
        if (z10) {
            return "探测路线";
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5547b = (C5547b) c5978bM34245v.mo25969c(C5547b.class)) == null || (strM27069f = c5547b.m27069f()) == null) {
            strM27069f = "全览";
        }
        return strM27069f.length() == 0 ? "全览" : strM27069f;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a
    /* JADX INFO: renamed from: d */
    public boolean mo29537d() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    private final int m29544d(boolean z10, boolean z11) {
        if (z11) {
            return C4662R.color.nsdk_exit_full_view_btn_text_color;
        }
        if (z10) {
            return C4662R.color.nsdk_full_view_btn_search_text_color;
        }
        return C4662R.color.nsdk_cl_text_h;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.p156i.InterfaceC6074a
    /* JADX INFO: renamed from: a */
    public boolean mo27487a(C5978b c5978b, View view, Object obj) {
        c5978b.getClass();
        view.getClass();
        if (C7084f.m37826a("rgOnClickFull")) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (!enumC7268i.m38120d()) {
                return false;
            }
            enumC7268i.m38122e("RGFullBtnLogic", "mFullViewModeBtn.onClick() -> fast click, return!!!");
            return false;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGFullBtnLogic", "mFullViewModeBtn.onClick() -> getFullViewState = " + f28464b.m29551a());
        }
        if (C6813d.m34556K().m34633l()) {
            return m29548h(c5978b);
        }
        return m29542b(c5978b, view, obj);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.AbstractC6065a
    /* JADX INFO: renamed from: e */
    public boolean mo29538e() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    private final int m29540a(boolean z10, boolean z11) {
        if (z11) {
            return C4662R.drawable.nsdk_drawable_common_ic_fullview_exit;
        }
        if (z10) {
            return -100;
        }
        return C4662R.drawable.nsdk_drawable_common_ic_fullview_mode;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m29542b(C5978b c5978b, View view, Object obj) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullBtnLogic", "onClickNormalNaviBtn.onClick() -> getFullViewState = " + C6936g.m36525g().m36530a());
        }
        if (c5978b.m26194c(RGFSMTable.FsmState.BrowseMap)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
        }
        c5978b.m26210z().mo37336f();
        boolean zM36530a = C6936g.m36525g().m36530a();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFullBtnLogic", "onClicked: " + zM36530a);
        }
        if (zM36530a) {
            m29546f(c5978b);
            return true;
        }
        m29545e(c5978b);
        return true;
    }
}
