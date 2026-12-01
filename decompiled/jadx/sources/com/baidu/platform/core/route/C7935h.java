package com.baidu.platform.core.route;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapapi.search.route.WalkingRoutePlanOption;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: renamed from: com.baidu.platform.core.route.h */
/* JADX INFO: loaded from: classes3.dex */
public class C7935h extends AbstractC7566c {
    public C7935h(WalkingRoutePlanOption walkingRoutePlanOption) {
        m42598a(walkingRoutePlanOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42598a(WalkingRoutePlanOption walkingRoutePlanOption) {
        this.f36397d.m42675a("qt", "walkplan");
        this.f36397d.m42675a("sn", m40211a(walkingRoutePlanOption.mFrom));
        this.f36397d.m42675a("en", m40211a(walkingRoutePlanOption.mTo));
        PlanNode planNode = walkingRoutePlanOption.mFrom;
        if (planNode != null) {
            this.f36397d.m42675a("sc", planNode.getCity());
        }
        PlanNode planNode2 = walkingRoutePlanOption.mTo;
        if (planNode2 != null) {
            this.f36397d.m42675a("ec", planNode2.getCity());
        }
        this.f36397d.m42675a("ie", DataUtil.UTF8);
        this.f36397d.m42675a("lrn", "20");
        this.f36397d.m42675a("version", "6");
        this.f36397d.m42675a("rp_format", BodyData.TYPE_JSON);
        this.f36397d.m42675a("rp_filter", "mobile");
        this.f36397d.m42675a("spath_type", "1");
        this.f36397d.m42675a("with_indoor_navi", "1");
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42659i();
    }
}
