package com.baidu.mapapi.search.share;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C3868b;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.platform.core.share.C7949f;
import com.baidu.platform.core.share.IShareUrlSearch;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class ShareUrlSearch extends C3868b {

    /* JADX INFO: renamed from: b */
    private boolean f19635b = false;

    /* JADX INFO: renamed from: a */
    IShareUrlSearch f19634a = new C7949f();

    /* JADX INFO: renamed from: a */
    private boolean m17110a(String str) {
        return true;
    }

    public static ShareUrlSearch newInstance() {
        BMapManager.init();
        return new ShareUrlSearch();
    }

    public void destroy() {
        if (this.f19635b) {
            return;
        }
        this.f19635b = true;
        this.f19634a.destroy();
        BMapManager.destroy();
    }

    public boolean requestLocationShareUrl(LocationShareURLOption locationShareURLOption) {
        IShareUrlSearch iShareUrlSearch = this.f19634a;
        if (iShareUrlSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher has been destroyed");
            return false;
        }
        if (locationShareURLOption != null && locationShareURLOption.mLocation != null && locationShareURLOption.mName != null && locationShareURLOption.mSnippet != null) {
            return iShareUrlSearch.requestLocationShareUrl(locationShareURLOption);
        }
        C16412h0.m82600a("BDMapSDKException: option or name or snippet  can not be null");
        return false;
    }

    public boolean requestPoiDetailShareUrl(PoiDetailShareURLOption poiDetailShareURLOption) {
        IShareUrlSearch iShareUrlSearch = this.f19634a;
        if (iShareUrlSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher has been destroyed");
            return false;
        }
        if (poiDetailShareURLOption != null && poiDetailShareURLOption.mUid != null) {
            return iShareUrlSearch.requestPoiDetailShareUrl(poiDetailShareURLOption);
        }
        C16412h0.m82600a("BDMapSDKException: option or uid can not be null");
        return false;
    }

    public boolean requestRouteShareUrl(RouteShareURLOption routeShareURLOption) {
        if (this.f19634a == null) {
            C18248r0.m88772a("BDMapSDKException: searcher has been destroyed");
            return false;
        }
        if (routeShareURLOption == null) {
            C16412h0.m82600a("BDMapSDKException: option is null");
            return false;
        }
        if (routeShareURLOption.getmMode().ordinal() < 0) {
            return false;
        }
        PlanNode planNode = routeShareURLOption.mFrom;
        if (planNode == null || routeShareURLOption.mTo == null) {
            C16412h0.m82600a("BDMapSDKException: start or end point can not be null");
            return false;
        }
        if (routeShareURLOption.mMode == RouteShareURLOption.RouteShareMode.BUS_ROUTE_SHARE_MODE) {
            if ((planNode.getLocation() == null || routeShareURLOption.mTo.getLocation() == null) && routeShareURLOption.mCityCode < 0) {
                C16412h0.m82600a("BDMapSDKException: city code can not be null if don't set start or end point");
                return false;
            }
        } else {
            if (planNode.getLocation() == null && !m17110a(routeShareURLOption.mFrom.getCity())) {
                C16412h0.m82600a("BDMapSDKException: start cityCode must be set if not set start location");
                return false;
            }
            if (routeShareURLOption.mTo.getLocation() == null && !m17110a(routeShareURLOption.mTo.getCity())) {
                C16412h0.m82600a("BDMapSDKException: end cityCode must be set if not set end location");
                return false;
            }
        }
        return this.f19634a.requestRouteShareUrl(routeShareURLOption);
    }

    public void setOnGetShareUrlResultListener(OnGetShareUrlResultListener onGetShareUrlResultListener) {
        IShareUrlSearch iShareUrlSearch = this.f19634a;
        if (iShareUrlSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher has been destroyed");
        } else if (onGetShareUrlResultListener != null) {
            iShareUrlSearch.setOnGetShareUrlResultListener(onGetShareUrlResultListener);
        } else {
            C16412h0.m82600a("BDMapSDKException: listener can not be null");
        }
    }
}
