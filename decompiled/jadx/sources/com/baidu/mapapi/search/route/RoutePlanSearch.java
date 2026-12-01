package com.baidu.mapapi.search.route;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C3868b;
import com.baidu.platform.core.route.C7938k;
import com.baidu.platform.core.route.IRoutePlanSearch;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class RoutePlanSearch extends C3868b {

    /* JADX INFO: renamed from: b */
    private boolean f19601b = false;

    /* JADX INFO: renamed from: a */
    private IRoutePlanSearch f19600a = new C7938k();

    public static RoutePlanSearch newInstance() {
        BMapManager.init();
        return new RoutePlanSearch();
    }

    public boolean bikingSearch(BikingRoutePlanOption bikingRoutePlanOption) {
        PlanNode planNode;
        if (this.f19600a == null) {
            C18248r0.m88772a("BDMapSDKException: RoutePlanSearch is null, please call newInstance() first.");
            return false;
        }
        if (bikingRoutePlanOption == null || bikingRoutePlanOption.mTo == null || (planNode = bikingRoutePlanOption.mFrom) == null) {
            C16412h0.m82600a("BDMapSDKException: route plan option , origin or destination can not be null");
            return false;
        }
        if (planNode.getLocation() == null && (bikingRoutePlanOption.mFrom.getName() == null || bikingRoutePlanOption.mFrom.getName().length() <= 0 || bikingRoutePlanOption.mFrom.getCity() == null || bikingRoutePlanOption.mFrom.getCity().length() <= 0)) {
            C16412h0.m82600a("BDMapSDKException: route plan option , origin is illegal");
            return false;
        }
        if (bikingRoutePlanOption.mTo.getLocation() != null || (bikingRoutePlanOption.mTo.getName() != null && bikingRoutePlanOption.mTo.getName().length() > 0 && bikingRoutePlanOption.mTo.getCity() != null && bikingRoutePlanOption.mTo.getCity().length() > 0)) {
            return this.f19600a.bikingSearch(bikingRoutePlanOption);
        }
        C16412h0.m82600a("BDMapSDKException: route plan option , destination is illegal");
        return false;
    }

    public void destroy() {
        if (this.f19601b) {
            return;
        }
        this.f19601b = true;
        this.f19600a.destroy();
        BMapManager.destroy();
    }

    public boolean drivingSearch(DrivingRoutePlanOption drivingRoutePlanOption) {
        IRoutePlanSearch iRoutePlanSearch = this.f19600a;
        if (iRoutePlanSearch == null) {
            C18248r0.m88772a("BDMapSDKException: RoutePlanSearch is null, please call newInstance() first.");
            return false;
        }
        if (drivingRoutePlanOption != null && drivingRoutePlanOption.mTo != null && drivingRoutePlanOption.mFrom != null) {
            return iRoutePlanSearch.drivingSearch(drivingRoutePlanOption);
        }
        C16412h0.m82600a("BDMapSDKException: route plan option , origin or destination can not be null");
        return false;
    }

    public boolean masstransitSearch(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        PlanNode planNode;
        if (this.f19600a == null) {
            C18248r0.m88772a("BDMapSDKException: RoutePlanSearch is null, please call newInstance() first.");
            return false;
        }
        if (massTransitRoutePlanOption == null || massTransitRoutePlanOption.mTo == null || (planNode = massTransitRoutePlanOption.mFrom) == null) {
            C16412h0.m82600a("BDMapSDKException: route plan option,origin or destination can not be null");
            return false;
        }
        if (planNode.getLocation() == null && (massTransitRoutePlanOption.mFrom.getName() == null || massTransitRoutePlanOption.mFrom.getCity() == null)) {
            C16412h0.m82600a("BDMapSDKException: route plan option,origin is illegal");
            return false;
        }
        if (massTransitRoutePlanOption.mTo.getLocation() != null || (massTransitRoutePlanOption.mTo.getName() != null && massTransitRoutePlanOption.mTo.getCity() != null)) {
            return this.f19600a.masstransitSearch(massTransitRoutePlanOption);
        }
        C16412h0.m82600a("BDMapSDKException: route plan option,destination is illegal");
        return false;
    }

    public void setOnGetRoutePlanResultListener(OnGetRoutePlanResultListener onGetRoutePlanResultListener) {
        IRoutePlanSearch iRoutePlanSearch = this.f19600a;
        if (iRoutePlanSearch == null) {
            C18248r0.m88772a("BDMapSDKException: RoutePlanSearch is null, please call newInstance() first.");
        } else if (onGetRoutePlanResultListener != null) {
            iRoutePlanSearch.setOnGetRoutePlanResultListener(onGetRoutePlanResultListener);
        } else {
            C16412h0.m82600a("BDMapSDKException: listener can not be null");
        }
    }

    public boolean transitSearch(TransitRoutePlanOption transitRoutePlanOption) {
        IRoutePlanSearch iRoutePlanSearch = this.f19600a;
        if (iRoutePlanSearch == null) {
            C18248r0.m88772a("BDMapSDKException: RoutePlanSearch is null, please call newInstance() first.");
            return false;
        }
        if (transitRoutePlanOption != null && transitRoutePlanOption.mCityName != null && transitRoutePlanOption.mTo != null && transitRoutePlanOption.mFrom != null) {
            return iRoutePlanSearch.transitSearch(transitRoutePlanOption);
        }
        C16412h0.m82600a("BDMapSDKException: route plan option,origin or destination or city can not be null");
        return false;
    }

    public boolean walkingIndoorSearch(IndoorRoutePlanOption indoorRoutePlanOption) {
        IRoutePlanSearch iRoutePlanSearch = this.f19600a;
        if (iRoutePlanSearch == null) {
            C18248r0.m88772a("BDMapSDKException: RoutePlanSearch is null, please call newInstance() first.");
            return false;
        }
        if (indoorRoutePlanOption != null && indoorRoutePlanOption.mTo != null && indoorRoutePlanOption.mFrom != null) {
            return iRoutePlanSearch.walkingIndoorSearch(indoorRoutePlanOption);
        }
        C16412h0.m82600a("BDMapSDKException: option , origin or destination can not be null");
        return false;
    }

    public boolean walkingIntegralSearch(WalkingRoutePlanOption walkingRoutePlanOption) {
        IRoutePlanSearch iRoutePlanSearch = this.f19600a;
        if (iRoutePlanSearch == null) {
            C18248r0.m88772a("BDMapSDKException: RoutePlanSearch is null, please call newInstance() first.");
            return false;
        }
        if (walkingRoutePlanOption != null && walkingRoutePlanOption.mTo != null && walkingRoutePlanOption.mFrom != null) {
            return iRoutePlanSearch.walkingIntegralSearch(walkingRoutePlanOption);
        }
        C16412h0.m82600a("BDMapSDKException: option , origin or destination can not be null");
        return false;
    }

    public boolean walkingSearch(WalkingRoutePlanOption walkingRoutePlanOption) {
        IRoutePlanSearch iRoutePlanSearch = this.f19600a;
        if (iRoutePlanSearch == null) {
            C18248r0.m88772a("BDMapSDKException: RoutePlanSearch is null, please call newInstance() first.");
            return false;
        }
        if (walkingRoutePlanOption != null && walkingRoutePlanOption.mTo != null && walkingRoutePlanOption.mFrom != null) {
            return iRoutePlanSearch.walkingSearch(walkingRoutePlanOption);
        }
        C16412h0.m82600a("BDMapSDKException: option , origin or destination can not be null");
        return false;
    }
}
