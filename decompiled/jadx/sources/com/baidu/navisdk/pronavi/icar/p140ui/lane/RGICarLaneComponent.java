package com.baidu.navisdk.pronavi.icar.p140ui.lane;

import android.content.Context;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.model.C6946q;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneComponent;
import com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneLineView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class RGICarLaneComponent extends RG3DLaneComponent implements RG3DLaneLineView.InterfaceC6200a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGICarLaneComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneComponent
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
            C5543m c5543mM30300K = m30300K();
            sb2.append(c5543mM30300K != null ? Boolean.valueOf(c5543mM30300K.m27007j()) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        if (arrayList == null || arrayList.size() <= 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "updateLaneLine: lineItems size is 0");
                return;
            }
            return;
        }
        C5543m c5543mM30300K2 = m30300K();
        if (c5543mM30300K2 == null || !c5543mM30300K2.m27007j()) {
            return;
        }
        C5543m c5543mM30300K3 = m30300K();
        if (c5543mM30300K3 != null && (c4750dM27006i = c5543mM30300K3.m27006i()) != null) {
            value = c4750dM27006i.getValue();
        }
        RG3DLaneLineView rG3DLaneLineViewM30301L = m30301L();
        if (rG3DLaneLineViewM30301L != null) {
            rG3DLaneLineViewM30301L.m30312a(arrayList, value);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (m30301L() == null) {
            Context contextMo20774a = ((C5978b) m21129l()).mo20774a();
            contextMo20774a.getClass();
            m30303a(new C5657a(contextMo20774a));
            RG3DLaneLineView rG3DLaneLineViewM30301L = m30301L();
            if (rG3DLaneLineViewM30301L != null) {
                rG3DLaneLineViewM30301L.setMOnSizeChangeCallback(this);
            }
        }
        RG3DLaneLineView rG3DLaneLineViewM30301L2 = m30301L();
        if (rG3DLaneLineViewM30301L2 != null) {
            return rG3DLaneLineViewM30301L2;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.ui.lane.RG3DLaneLineView");
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneComponent, com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "ICarLaneView";
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bnav_icar_lane_container;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        C4750d<ArrayList<Integer>> c4750dM27004g;
        C5543m c5543mM30300K = m30300K();
        if (c5543mM30300K == null || (c4750dM27004g = c5543mM30300K.m27004g()) == null) {
            return;
        }
        c4750dM27004g.observe(this, m30299J());
    }
}
