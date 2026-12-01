package com.baidu.mapapi.search.route;

/* JADX INFO: loaded from: classes2.dex */
public class TransitRoutePlanOption {
    public PlanNode mFrom = null;
    public PlanNode mTo = null;
    public String mCityName = null;
    public TransitPolicy mPolicy = TransitPolicy.EBUS_TIME_FIRST;

    public enum TransitPolicy {
        EBUS_TIME_FIRST(0),
        EBUS_TRANSFER_FIRST(2),
        EBUS_WALK_FIRST(3),
        EBUS_NO_SUBWAY(4);


        /* JADX INFO: renamed from: b */
        private int f19616b;

        TransitPolicy(int i10) {
            this.f19616b = i10;
        }

        public int getInt() {
            return this.f19616b;
        }
    }

    public TransitRoutePlanOption city(String str) {
        this.mCityName = str;
        return this;
    }

    public TransitRoutePlanOption from(PlanNode planNode) {
        this.mFrom = planNode;
        return this;
    }

    public TransitRoutePlanOption policy(TransitPolicy transitPolicy) {
        this.mPolicy = transitPolicy;
        return this;
    }

    /* JADX INFO: renamed from: to */
    public TransitRoutePlanOption m17096to(PlanNode planNode) {
        this.mTo = planNode;
        return this;
    }
}
