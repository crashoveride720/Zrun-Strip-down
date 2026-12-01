package com.baidu.mapapi.search.route;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BikingRoutePlanOption {
    public PlanNode mFrom = null;
    public PlanNode mTo = null;

    /* JADX INFO: renamed from: a */
    private List<PlanNode> f19518a = null;
    public String mRoadPrefer = "0";
    public int mRidingType = 0;

    public BikingRoutePlanOption from(PlanNode planNode) {
        this.mFrom = planNode;
        return this;
    }

    public List<PlanNode> getWayPoints() {
        return this.f19518a;
    }

    public BikingRoutePlanOption passBy(List<PlanNode> list) {
        this.f19518a = list;
        return this;
    }

    public BikingRoutePlanOption ridingType(int i10) {
        this.mRidingType = i10;
        return this;
    }

    public BikingRoutePlanOption roadPrefer(String str) {
        this.mRoadPrefer = str;
        return this;
    }

    /* JADX INFO: renamed from: to */
    public BikingRoutePlanOption m17060to(PlanNode planNode) {
        this.mTo = planNode;
        return this;
    }
}
