package com.baidu.p055ar;

import com.baidu.p055ar.baidumap.MapDuMix;
import com.baidu.p055ar.marker.model.LocationMarkerData;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class VpasManager {

    /* JADX INFO: renamed from: cw */
    private NavigationController f13878cw;

    /* JADX INFO: renamed from: l */
    private MapDuMix f13879l;

    public VpasManager(NavigationController navigationController) {
        this.f13878cw = navigationController;
        this.f13879l = navigationController.getMapDuMixInstance();
    }

    public boolean chioceOneCoordinate(LocationMarkerData locationMarkerData) {
        MapDuMix mapDuMix;
        C3264kf.m14458b("VpasManager", "chioceOneCoordinate");
        NavigationController navigationController = this.f13878cw;
        if (navigationController == null || !navigationController.mMapDuMixSetuped || (mapDuMix = this.f13879l) == null || mapDuMix.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().choiceOneCoordinate(locationMarkerData);
        this.f13878cw.choseFloor();
        return true;
    }

    public boolean clearRoute() {
        NavigationController navigationController;
        C3264kf.m14458b("VpasManager", "clearRoute");
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().clearRoute();
        this.f13878cw.updateUIByClearRoute();
        return true;
    }

    public boolean hideFinalPoi() {
        NavigationController navigationController;
        C3264kf.m14458b("VpasManager", "hideFinalPoi");
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().hideFinalPoint();
        return true;
    }

    public boolean hideNavigationContent() {
        NavigationController navigationController;
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().hideNavigationContent();
        return true;
    }

    public boolean mockArrow(float f10, float f11, float f12, float f13, int i10) {
        NavigationController navigationController;
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate()) {
            return false;
        }
        this.f13879l.getMarkerManager().postArrow(f10, f11, f12, f13, i10);
        return false;
    }

    public boolean postArrow(String str, int i10, double[] dArr, double[] dArr2, double[] dArr3, float f10, float f11) {
        NavigationController navigationController;
        C3264kf.m14458b("VpasManager", "postArrow");
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().postArrow(str, i10, dArr, dArr2, dArr3, f10, f11);
        return true;
    }

    public boolean postFinalArrow(String str, double[] dArr) {
        NavigationController navigationController;
        C3264kf.m14458b("VpasManager", "postFinalArrow");
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().postFinalArrow(str, dArr);
        return true;
    }

    public boolean postLiftDown(double[] dArr, float f10) {
        C3264kf.m14458b("VpasManager", "postLiftDown");
        if (this.f13879l == null || !this.f13878cw.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().postLiftDown(dArr, f10);
        return true;
    }

    public boolean postLiftUp(double[] dArr, float f10) {
        NavigationController navigationController;
        C3264kf.m14458b("VpasManager", "postLiftUp");
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().postLiftUp(dArr, f10);
        return true;
    }

    public boolean postRouteByList(List<double[]> list) {
        NavigationController navigationController;
        if (list == null || list.size() <= 0 || this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().postRoute(list);
        return true;
    }

    public boolean removeAllArrow() {
        NavigationController navigationController;
        C3264kf.m14458b("VpasManager", "removeAllArrow");
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().removeAllArrow();
        return true;
    }

    public boolean removeArrowByArrowId(String str) {
        NavigationController navigationController;
        C3264kf.m14458b("VpasManager", "removeArrowByArrowId");
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().removeArrowByArrowId(str);
        return true;
    }

    public boolean removeLiftDown() {
        NavigationController navigationController;
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().removeLiftDown();
        return true;
    }

    public boolean removeLiftUp() {
        NavigationController navigationController;
        C3264kf.m14458b("VpasManager", "removeLiftUp");
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().removeLiftUp();
        return true;
    }

    public void resetMarkerAR() {
        NavigationController navigationController;
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return;
        }
        this.f13879l.getMarkerManager().resetMarker();
    }

    public boolean showNavigationContent() {
        NavigationController navigationController;
        if (this.f13879l == null || (navigationController = this.f13878cw) == null || !navigationController.resourceIsCreate() || this.f13879l.getMarkerManager() == null) {
            return false;
        }
        this.f13879l.getMarkerManager().showNavigationContent();
        return true;
    }
}
