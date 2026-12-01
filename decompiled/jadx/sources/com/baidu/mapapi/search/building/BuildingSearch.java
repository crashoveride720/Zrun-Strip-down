package com.baidu.mapapi.search.building;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C3868b;
import com.baidu.platform.core.building.C7904b;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class BuildingSearch extends C3868b {

    /* JADX INFO: renamed from: b */
    private boolean f19310b = false;

    /* JADX INFO: renamed from: a */
    private final C7904b f19309a = new C7904b();

    public static BuildingSearch newInstance() {
        BMapManager.init();
        return new BuildingSearch();
    }

    public void destroy() {
        if (this.f19310b) {
            return;
        }
        this.f19310b = true;
        this.f19309a.destroy();
        BMapManager.destroy();
    }

    public boolean requestBuilding(BuildingSearchOption buildingSearchOption) {
        if (this.f19309a == null) {
            C18248r0.m88772a("BDMapSDKException: BuildingSearch is null, please call newInstance() first.");
            return false;
        }
        if (buildingSearchOption != null && buildingSearchOption.getLatLng() != null) {
            return this.f19309a.searchBuilding(buildingSearchOption);
        }
        C18248r0.m88772a("BDMapSDKException: option or location can not be null");
        return false;
    }

    public void setOnGetBuildingSearchResultListener(OnGetBuildingSearchResultListener onGetBuildingSearchResultListener) {
        C7904b c7904b = this.f19309a;
        if (c7904b == null) {
            C18248r0.m88772a("BDMapSDKException: BuildingSearch is null, please call newInstance first.");
        } else if (onGetBuildingSearchResultListener != null) {
            c7904b.setOnBuildingSearchListener(onGetBuildingSearchResultListener);
        } else {
            C16412h0.m82600a("BDMapSDKException: listener can not be null");
        }
    }
}
