package com.baidu.mapapi.search.share;

import com.baidu.mapapi.search.route.PlanNode;

/* JADX INFO: loaded from: classes2.dex */
public class RouteShareURLOption {
    public RouteShareMode mMode;
    public PlanNode mFrom = null;
    public PlanNode mTo = null;
    public int mPn = 0;
    public int mCityCode = -1;

    public enum RouteShareMode {
        CAR_ROUTE_SHARE_MODE(0),
        FOOT_ROUTE_SHARE_MODE(1),
        CYCLE_ROUTE_SHARE_MODE(2),
        BUS_ROUTE_SHARE_MODE(3);


        /* JADX INFO: renamed from: b */
        private int f19631b;

        RouteShareMode(int i10) {
            this.f19631b = i10;
        }

        public int getRouteShareMode() {
            return this.f19631b;
        }
    }

    public RouteShareURLOption cityCode(int i10) {
        this.mCityCode = i10;
        return this;
    }

    public RouteShareURLOption from(PlanNode planNode) {
        this.mFrom = planNode;
        return this;
    }

    public RouteShareMode getmMode() {
        return this.mMode;
    }

    /* JADX INFO: renamed from: pn */
    public RouteShareURLOption m17106pn(int i10) {
        this.mPn = i10;
        return this;
    }

    public RouteShareURLOption routMode(RouteShareMode routeShareMode) {
        this.mMode = routeShareMode;
        return this;
    }

    /* JADX INFO: renamed from: to */
    public RouteShareURLOption m17107to(PlanNode planNode) {
        this.mTo = planNode;
        return this;
    }
}
