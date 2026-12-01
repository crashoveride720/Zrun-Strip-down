package com.baidu.navisdk.pronavi.newenergy.p151ui.bucket;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.model.datastruct.destrec.C4887c;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.model.datastruct.destrec.C4890f;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.icar.p140ui.fragment.RGICarFragmentAdapterComponent;
import com.baidu.navisdk.pronavi.jmode.panel.C5701c;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.newenergy.logic.data.p150vm.C5895a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.pronavi.p154ui.park.top.C6346a;
import com.baidu.navisdk.pronavi.p154ui.park.top.C6347b;
import com.baidu.navisdk.pronavi.util.C6379b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.ui.bucket.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5902a extends AbstractC6005a {

    /* JADX INFO: renamed from: i */
    private C6347b f28064i;

    /* JADX INFO: renamed from: j */
    private boolean f28065j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC20227i f28066k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC1017b0<C5895a.b> f28067l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC20227i f28068m;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.ui.bucket.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C5895a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f28069a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C5978b c5978b) {
            super(0);
            this.f28069a = c5978b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5895a invoke() {
            return (C5895a) this.f28069a.mo25969c(C5895a.class);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.ui.bucket.a$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<HashMap<String, Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final d f28071a = new d();

        public d() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final HashMap<String, Boolean> invoke() {
            return new HashMap<>(8, 1.0f);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5902a(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        c5978b.getClass();
        c6002c.getClass();
        lifecycleOwner.getClass();
        this.f28066k = C20228j.m95604b(EnumC20229k.NONE, d.f28071a);
        this.f28067l = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.newenergy.ui.bucket.b
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5902a.m28694a(this.f28072a, (C5895a.b) obj);
            }
        };
        this.f28068m = C20228j.m95603a(new b(c5978b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m28689a(C4890f c4890f, String str) {
        String strM22289a;
        C4749c<C5895a.b> c4749cM28660d;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNEChargePanelItem", "[handleClickEvent] jumpInfo = " + c4890f);
        }
        if (c4890f == null || (strM22289a = c4890f.m22289a()) == null || strM22289a.length() == 0) {
            return;
        }
        int iM22290b = c4890f.m22290b();
        if (iM22290b == 1) {
            Bundle bundle = new Bundle();
            bundle.putString("url", c4890f.m22289a());
            C4666b.m20999a(15, (Object) RGICarFragmentAdapterComponent.f27328u.m27544a(bundle));
        } else {
            if (iM22290b == 2) {
                C4666b.m20990a(c4890f.m22289a());
                return;
            }
            if (iM22290b != 3) {
                return;
            }
            C5895a c5895aM28700x = m28700x();
            C5895a.b value = (c5895aM28700x == null || (c4749cM28660d = c5895aM28700x.m28660d()) == null) ? null : c4749cM28660d.getValue();
            String strM22289a2 = c4890f.m22289a();
            if (C15526s.m79938b(strM22289a2, "change_dest")) {
                m28692a(value, str);
            } else if (C15526s.m79938b(strM22289a2, "jump_dest_rec_list")) {
                m28698e(value);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final String m28695b(C5895a.b bVar) {
        return (bVar.m28667b().isEmpty() || m28697d(bVar)) ? "0" : String.valueOf(bVar.m28667b().size());
    }

    /* JADX INFO: renamed from: d */
    private final boolean m28697d(C5895a.b bVar) {
        return bVar.m28667b().size() == 1 && bVar.m28667b().get(0).m22268c().size() == 1 && bVar.m28667b().get(0).m22268c().get(0).f23244a == 101;
    }

    /* JADX INFO: renamed from: e */
    private final void m28698e(C5895a.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNEChargePanelItem", "[showChargeStationListView] " + bVar);
        }
        if (bVar == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNEChargePanelItem", "[showChargeStationListView] panelData == null: ");
                return;
            }
            return;
        }
        if (C7086h.m37839a()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNEChargePanelItem", "[showChargeStationListView] isFastDoubleClick");
                return;
            }
            return;
        }
        if (C6938i.m36542u().m36568l()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNEChargePanelItem", "[showChargeStationListView] isAnyEnlargeRoadMapShowing");
            }
            C6784b.m34169g0().m34249z();
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
        }
        if (this.f28270a.m26194c(RGFSMTable.FsmState.BrowseMap)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNEChargePanelItem", "[showChargeStationListView] BrowseMap");
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
        }
        Bundle bundle = new Bundle();
        String strM28670d = bVar.m28670d();
        if (strM28670d != null && strM28670d.length() != 0) {
            bundle.putString("uid", bVar.m28670d());
        }
        bundle.putInt("key_type_show_views", 6);
        bundle.putBoolean("key_type_is_talos", this.f28270a.m29100V());
        bundle.putInt("src", 0);
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_DYNAMIC_LAYER, bundle);
        m28691a(bVar, 1);
    }

    /* JADX INFO: renamed from: f */
    private final void m28699f(C5895a.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "updatePanelData: " + bVar + ", " + this.f28065j);
        }
        if (bVar == null || !bVar.m28671e()) {
            this.f28065j = false;
            if (isVisible()) {
                refreshVisible();
                return;
            }
            return;
        }
        this.f28065j = true;
        if (!isVisible()) {
            refreshVisible();
        }
        C6347b c6347b = this.f28064i;
        if (c6347b != null) {
            c6347b.m30889a(bVar.m28667b());
        }
        m28690a(bVar);
    }

    /* JADX INFO: renamed from: x */
    private final C5895a m28700x() {
        return (C5895a) this.f28068m.getValue();
    }

    /* JADX INFO: renamed from: y */
    private final ViewGroup.MarginLayoutParams m28701y() {
        return new ViewGroup.MarginLayoutParams(this.f28270a.m26176A().mo26157a("new_energy", C6379b.f29442a.m31118d()), -2);
    }

    /* JADX INFO: renamed from: z */
    private final HashMap<String, Boolean> m28702z() {
        return (HashMap) this.f28066k.getValue();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        C1014a0<Boolean> c1014a0M27854e;
        if (!this.f28065j) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNEChargePanelItem", "visibility: no has panel data ");
            }
            return 8;
        }
        if (C6741d.m33915k().m33930f()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGNEChargePanelItem", "visibility: isWakeUp");
            }
            return 8;
        }
        if (C6929b0.m36405D().m36456y()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGNEChargePanelItem", "visibility: isYawing");
            }
            return 8;
        }
        if (!C6784b.m34169g0().m34171A()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGNEChargePanelItem", "visibility: not hasCalcRouteOk");
            }
            return 8;
        }
        C5701c c5701c = (C5701c) this.f28270a.mo25969c(C5701c.class);
        if (!((c5701c == null || (c1014a0M27854e = c5701c.m27854e()) == null) ? false : C15526s.m79938b(c1014a0M27854e.getValue(), Boolean.TRUE))) {
            return this.f28065j ? 0 : 8;
        }
        EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
        if (enumC7268i5.m38120d()) {
            enumC7268i5.m38122e(mo28708d(), "getVisibility: isShowJPanelView");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onVisibleChange(int i10) {
        C4749c<C5895a.b> c4749cM28660d;
        super.onVisibleChange(i10);
        if (i10 == 0) {
            C5895a c5895aM28700x = m28700x();
            m28699f((c5895aM28700x == null || (c4749cM28660d = c5895aM28700x.m28660d()) == null) ? null : c4749cM28660d.getValue());
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: p */
    public boolean mo28709p() {
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.BrowseMap, RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer, RGFSMTable.FsmState.ArriveDest};
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: r */
    public void mo28711r() {
        C5895a c5895aM28700x;
        C4749c<C5895a.b> c4749cM28660d;
        super.mo28711r();
        LifecycleOwner lifecycleOwner = this.f28271b;
        if (lifecycleOwner == null || (c5895aM28700x = m28700x()) == null || (c4749cM28660d = c5895aM28700x.m28660d()) == null) {
            return;
        }
        c4749cM28660d.observe(lifecycleOwner, this.f28067l);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: u */
    public void mo28712u() {
        C4749c<C5895a.b> c4749cM28660d;
        super.mo28712u();
        C5895a c5895aM28700x = m28700x();
        if (c5895aM28700x == null || (c4749cM28660d = c5895aM28700x.m28660d()) == null) {
            return;
        }
        c4749cM28660d.removeObserver(this.f28067l);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.ui.bucket.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.ui.bucket.a$c */
    public static final class c implements C6346a.b {
        public c() {
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.park.top.C6346a.b
        /* JADX INFO: renamed from: a */
        public void mo28713a(C4887c c4887c) {
            C5902a c5902a = C5902a.this;
            C4890f c4890fM22266b = c4887c != null ? c4887c.m22266b() : null;
            String strM22269d = c4887c != null ? c4887c.m22269d() : null;
            if (strM22269d == null) {
                strM22269d = "";
            }
            c5902a.m28689a(c4890fM22266b, strM22269d);
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.park.top.C6346a.b
        /* JADX INFO: renamed from: a */
        public void mo28714a(C4889e c4889e, C4887c c4887c) {
            C5902a c5902a = C5902a.this;
            C4890f c4890f = c4889e != null ? c4889e.f23247d : null;
            String strM22269d = c4887c != null ? c4887c.m22269d() : null;
            if (strM22269d == null) {
                strM22269d = "";
            }
            c5902a.m28689a(c4890f, strM22269d);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_ne_charge_bg_shadow_width);
        return i10 != 2 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_left) - dimensionPixelSize : -dimensionPixelSize;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: d */
    public String mo28708d() {
        return "RGNEChargePanelItem";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28694a(C5902a c5902a, C5895a.b bVar) {
        c5902a.getClass();
        c5902a.m28699f(bVar);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        viewGroup.getClass();
        context.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNEChargePanelItem", "onCreateView: " + i10 + ", " + z10);
        }
        if (this.f28064i == null) {
            C6347b c6347b = new C6347b("new_energy");
            c6347b.m30888a(new c());
            this.f28064i = c6347b;
        }
        C6347b c6347b2 = this.f28064i;
        c6347b2.getClass();
        C5978b c5978b = this.f28270a;
        c5978b.getClass();
        View viewM30887a = c6347b2.m30887a(c5978b);
        viewM30887a.setLayoutParams(m28701y());
        return viewM30887a;
    }

    /* JADX INFO: renamed from: a */
    private final void m28692a(C5895a.b bVar, String str) {
        List<C4878b> listM28662a;
        Object next;
        RGRoutePlanFunc rGRoutePlanFunc;
        if (str.length() == 0) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGNEChargePanelItem", "[changeDest] recUid is empty!");
                return;
            }
            return;
        }
        if (bVar == null || (listM28662a = bVar.m28662a()) == null) {
            return;
        }
        Iterator<T> it = listM28662a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C15526s.m79938b(((C4878b) next).m22104r(), str));
        C4878b c4878b = (C4878b) next;
        if (c4878b != null) {
            RoutePlanNode routePlanNode = new RoutePlanNode();
            routePlanNode.setName(c4878b.m22098l());
            routePlanNode.setUID(c4878b.m22104r());
            routePlanNode.setGeoPoint(c4878b.m22094h());
            routePlanNode.setFrom(2);
            routePlanNode.setNodeType(2);
            BNRoutePlaner.getInstance().m20503h(0);
            C6929b0.f33537E = 14;
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28235a(routePlanNode, 0, (Bundle) null);
            }
            m28691a(bVar, 2);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28707c(int i10, int i11) {
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_8dp);
    }

    /* JADX INFO: renamed from: c */
    private final String m28696c(C5895a.b bVar) {
        return bVar.m28667b().isEmpty() ? "0" : String.valueOf(bVar.m28667b().get(0).m22270e());
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public int mo28703a(int i10, int i11) {
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_1dp);
    }

    /* JADX INFO: renamed from: a */
    private final void m28691a(C5895a.b bVar, int i10) {
        C7411b.m39083r().m39086a("48.0.1.1705", m28696c(bVar), String.valueOf(i10));
    }

    /* JADX INFO: renamed from: a */
    private final void m28690a(C5895a.b bVar) {
        String strM28670d;
        String strM28670d2 = bVar.m28670d();
        if (strM28670d2 != null && strM28670d2.length() != 0) {
            strM28670d = bVar.m28670d();
        } else {
            strM28670d = "default";
        }
        Boolean bool = m28702z().get(strM28670d);
        if (bool != null ? bool.booleanValue() : false) {
            return;
        }
        C7411b.m39083r().m39086a("48.0.2.1704", m28696c(bVar), m28695b(bVar));
        if (strM28670d != null) {
            m28702z().put(strM28670d, Boolean.TRUE);
        }
    }
}
