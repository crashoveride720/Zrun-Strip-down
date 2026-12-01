package com.baidu.navisdk.p159ui.routeguide.brule.event;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.behavrules.event.C4489c;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4744x;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.event.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6793a extends AbstractC4584a {

    /* JADX INFO: renamed from: a */
    private RoutePlanNode f32166a;

    /* JADX INFO: renamed from: b */
    private List<C5119a> f32167b;

    /* JADX INFO: renamed from: c */
    private boolean m34288c() {
        ArrayList<C5119a> arrayListM23671b = EnumC5120b.INSTANCE.m23671b();
        return (arrayListM23671b == null || this.f32167b == null || arrayListM23671b.size() <= this.f32167b.size()) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    private boolean m34289d() {
        boolean z10 = false;
        if (this.f32166a != null) {
            RoutePlanNode routePlanNodeM22508g = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g();
            if (routePlanNodeM22508g == null) {
                return false;
            }
            if (!TextUtils.isEmpty(routePlanNodeM22508g.mUID) && TextUtils.equals(routePlanNodeM22508g.mUID, this.f32166a.mUID)) {
                z10 = true;
            }
            if (routePlanNodeM22508g.getGeoPoint().getLatitudeE6() == this.f32166a.getGeoPoint().getLatitudeE6() && routePlanNodeM22508g.getGeoPoint().getLongitudeE6() == this.f32166a.getGeoPoint().getLongitudeE6()) {
                z10 = true;
            }
            if (!TextUtils.isEmpty(routePlanNodeM22508g.getName()) && !TextUtils.equals(routePlanNodeM22508g.getName(), JarUtils.getResources().getString(C4662R.string.nsdk_string_route_plan_map_point)) && TextUtils.equals(routePlanNodeM22508g.getName(), this.f32166a.getName())) {
                return true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public RoutePlanNode m34290a() {
        return this.f32166a;
    }

    /* JADX INFO: renamed from: b */
    public void m34291b() {
        this.f32167b = EnumC5120b.INSTANCE.m23671b();
        this.f32166a = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g();
    }

    @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
    public String getName() {
        return "XDSceneAid";
    }

    @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
    public boolean isPersist() {
        return true;
    }

    @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
    public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
        if (i10 != 2) {
            return;
        }
        if (!m34289d()) {
            C4505a.m19873a().m19879a(new C4489c(C6784b.m34170h0() ? "asr_e_s_modify_dest_innavi" : "asr_e_s_modify_dest_outnavi"));
        }
        if (m34288c()) {
            if (C6784b.m34170h0()) {
                C4505a.m19873a().m19879a(new C4489c("asr_e_s_add_approach_innavi"));
            } else {
                InterfaceC4744x interfaceC4744xM21152b = C4678c.m21147p().m21152b();
                if (interfaceC4744xM21152b != null && interfaceC4744xM21152b.m21146d()) {
                    C4505a.m19873a().m19879a(new C4489c("asr_e_s_add_approach_outnavi"));
                }
            }
        }
        m34291b();
    }
}
