package com.baidu.platform.core.route;

import com.baidu.mapapi.search.route.BikingRoutePlanOption;
import com.baidu.mapapi.search.route.DrivingRoutePlanOption;
import com.baidu.mapapi.search.route.IndoorRoutePlanOption;
import com.baidu.mapapi.search.route.MassTransitRoutePlanOption;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.TransitRoutePlanOption;
import com.baidu.mapapi.search.route.WalkingRoutePlanOption;
import com.baidu.platform.base.AbstractC7564a;
import com.baidu.platform.base.SearchType;

/* JADX INFO: renamed from: com.baidu.platform.core.route.k */
/* JADX INFO: loaded from: classes3.dex */
public class C7938k extends AbstractC7564a implements IRoutePlanSearch {

    /* JADX INFO: renamed from: g */
    private OnGetRoutePlanResultListener f38418g = null;

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean bikingSearch(BikingRoutePlanOption bikingRoutePlanOption) {
        C7928a c7928a = new C7928a();
        c7928a.m40205a(SearchType.BIKE_ROUTE);
        return m40201a(new C7929b(bikingRoutePlanOption), this.f38418g, c7928a);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public void destroy() {
        this.f36381c.lock();
        this.f38418g = null;
        this.f36381c.unlock();
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean drivingSearch(DrivingRoutePlanOption drivingRoutePlanOption) {
        C7930c c7930c = new C7930c();
        c7930c.m40205a(SearchType.DRIVE_ROUTE);
        return m40201a(new C7931d(drivingRoutePlanOption), this.f38418g, c7930c);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean masstransitSearch(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        C7936i c7936i = new C7936i();
        c7936i.m40205a(SearchType.MASS_TRANSIT_ROUTE);
        return m40201a(new C7937j(massTransitRoutePlanOption), this.f38418g, c7936i);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public void setOnGetRoutePlanResultListener(OnGetRoutePlanResultListener onGetRoutePlanResultListener) {
        this.f36381c.lock();
        this.f38418g = onGetRoutePlanResultListener;
        this.f36381c.unlock();
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean transitSearch(TransitRoutePlanOption transitRoutePlanOption) {
        C7940m c7940m = new C7940m();
        c7940m.m40205a(SearchType.TRANSIT_ROUTE);
        return m40201a(new C7941n(transitRoutePlanOption), this.f38418g, c7940m);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean walkingIndoorSearch(IndoorRoutePlanOption indoorRoutePlanOption) {
        C7932e c7932e = new C7932e();
        c7932e.m40205a(SearchType.INDOOR_ROUTE);
        return m40201a(new C7933f(indoorRoutePlanOption), this.f38418g, c7932e);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean walkingIntegralSearch(WalkingRoutePlanOption walkingRoutePlanOption) {
        C7934g c7934g = new C7934g();
        c7934g.m40205a(SearchType.INTEGRAL_ROUTE);
        return m40201a(new C7935h(walkingRoutePlanOption), this.f38418g, c7934g);
    }

    @Override // com.baidu.platform.core.route.IRoutePlanSearch
    public boolean walkingSearch(WalkingRoutePlanOption walkingRoutePlanOption) {
        C7942o c7942o = new C7942o();
        c7942o.m40205a(SearchType.WALK_ROUTE);
        return m40201a(new C7943p(walkingRoutePlanOption), this.f38418g, c7942o);
    }
}
