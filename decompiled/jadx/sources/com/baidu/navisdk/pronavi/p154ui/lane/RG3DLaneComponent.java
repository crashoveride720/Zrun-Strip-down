package com.baidu.navisdk.pronavi.p154ui.lane;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6946q;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class RG3DLaneComponent extends RGUiModuleGroup<C5978b> implements RG3DLaneLineView.InterfaceC6200a {

    /* JADX INFO: renamed from: r */
    private final C5543m f28892r;

    /* JADX INFO: renamed from: s */
    private RG3DLaneLineView f28893s;

    /* JADX INFO: renamed from: t */
    private ArrayList<Integer> f28894t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC1017b0<ArrayList<Integer>> f28895u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RG3DLaneComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f28892r = (C5543m) c5978b.mo25969c(C5543m.class);
        this.f28895u = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.lane.a
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RG3DLaneComponent.m30297a(this.f28915a, (ArrayList) obj);
            }
        };
    }

    /* JADX INFO: renamed from: K */
    public final C5543m m30300K() {
        return this.f28892r;
    }

    /* JADX INFO: renamed from: L */
    public final RG3DLaneLineView m30301L() {
        return this.f28893s;
    }

    /* JADX INFO: renamed from: a */
    public void mo27550a(ArrayList<Integer> arrayList) {
        C4750d<C6946q> c4750dM27006i;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        C6946q value = null;
        if (enumC7268i.m38120d()) {
            String str = this.f22318g;
            StringBuilder sb2 = new StringBuilder("updateLaneLine: lineItems size: ");
            sb2.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
            sb2.append(", isLaneShow:");
            C5543m c5543m = this.f28892r;
            sb2.append(c5543m != null ? Boolean.valueOf(c5543m.m27009l()) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        if (arrayList == null || arrayList.size() <= 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "updateLaneLine: lineItems size is 0");
                return;
            }
            return;
        }
        C5543m c5543m2 = this.f28892r;
        if (c5543m2 == null || !c5543m2.m27009l()) {
            return;
        }
        C5543m c5543m3 = this.f28892r;
        if (c5543m3 != null && (c4750dM27006i = c5543m3.m27006i()) != null) {
            value = c4750dM27006i.getValue();
        }
        RG3DLaneLineView rG3DLaneLineView = this.f28893s;
        if (rG3DLaneLineView != null) {
            rG3DLaneLineView.m30312a(arrayList, value);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (this.f28893s == null) {
            Context contextMo20774a = ((C5978b) m21129l()).mo20774a();
            contextMo20774a.getClass();
            RG3DLaneLineView rG3DLaneLineView = new RG3DLaneLineView(contextMo20774a, null, 0, 6, null);
            this.f28893s = rG3DLaneLineView;
            rG3DLaneLineView.setMOnSizeChangeCallback(this);
        }
        RG3DLaneLineView rG3DLaneLineView2 = this.f28893s;
        if (rG3DLaneLineView2 != null) {
            return rG3DLaneLineView2;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.ui.lane.RG3DLaneLineView");
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        C4750d<ArrayList<Integer>> c4750dM27003f;
        super.mo19427e();
        C5543m c5543m = this.f28892r;
        if (c5543m != null && (c4750dM27003f = c5543m.m27003f()) != null) {
            c4750dM27003f.removeObserver(this.f28895u);
        }
        RG3DLaneLineView rG3DLaneLineView = this.f28893s;
        if (rG3DLaneLineView != null) {
            rG3DLaneLineView.m30310a();
        }
        this.f28893s = null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "LaneView3D";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bn_rg_main_guide_car_container;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        C4750d<ArrayList<Integer>> c4750dM27004g;
        C5543m c5543m = this.f28892r;
        if (c5543m != null && (c4750dM27004g = c5543m.m27004g()) != null) {
            c4750dM27004g.observe(this, this.f28895u);
        }
        C5588d c5588d = (C5588d) ((C5978b) this.f22320i).mo25969c(C5588d.class);
        if (c5588d != null) {
            c5588d.m27261e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.lane.b
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RG3DLaneComponent.m30296a(this.f28916a, (Integer) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: J */
    public final InterfaceC1017b0<ArrayList<Integer>> m30299J() {
        return this.f28895u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30297a(RG3DLaneComponent rG3DLaneComponent, ArrayList arrayList) {
        rG3DLaneComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rG3DLaneComponent.f22318g, "onLaneDataChange===");
        }
        rG3DLaneComponent.f28894t = arrayList;
        rG3DLaneComponent.mo27550a((ArrayList<Integer>) arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final void m30303a(RG3DLaneLineView rG3DLaneLineView) {
        this.f28893s = rG3DLaneLineView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30296a(RG3DLaneComponent rG3DLaneComponent, Integer num) {
        rG3DLaneComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rG3DLaneComponent.f22318g, "getCurrentTypeState: state = " + num);
        }
        if (num != null && num.intValue() == 2) {
            C6851a.m35113X1().m35268c(false);
            return;
        }
        C5543m c5543m = rG3DLaneComponent.f28892r;
        if (c5543m != null && c5543m.m27008k() && C6936g.m36525g().m36533c()) {
            C6851a.m35113X1().m35243a(7, true, 2);
        }
    }

    @Override // com.baidu.navisdk.uiframe.state.UiStateModuleGroup, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onConfigurationChanged ===");
        }
        mo27550a(this.f28894t);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneLineView.InterfaceC6200a
    /* JADX INFO: renamed from: a */
    public void mo30302a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onSizeChange===");
        }
        mo27550a(this.f28894t);
    }
}
