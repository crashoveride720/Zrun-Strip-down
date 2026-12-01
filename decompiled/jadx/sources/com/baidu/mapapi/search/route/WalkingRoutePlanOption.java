package com.baidu.mapapi.search.route;

/* JADX INFO: loaded from: classes2.dex */
public class WalkingRoutePlanOption {
    public PlanNode mFrom = null;
    public PlanNode mTo = null;

    public WalkingRoutePlanOption from(PlanNode planNode) {
        this.mFrom = planNode;
        return this;
    }

    /* JADX INFO: renamed from: to */
    public WalkingRoutePlanOption m17103to(PlanNode planNode) {
        this.mTo = planNode;
        return this;
    }
}
