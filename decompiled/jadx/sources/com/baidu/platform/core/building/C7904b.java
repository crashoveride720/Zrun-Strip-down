package com.baidu.platform.core.building;

import com.baidu.mapapi.search.building.BuildingSearchOption;
import com.baidu.mapapi.search.building.OnGetBuildingSearchResultListener;
import com.baidu.platform.base.AbstractC7564a;
import com.baidu.platform.base.SearchType;

/* JADX INFO: renamed from: com.baidu.platform.core.building.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7904b extends AbstractC7564a implements IBuildingSearch {

    /* JADX INFO: renamed from: g */
    private OnGetBuildingSearchResultListener f38401g;

    @Override // com.baidu.platform.core.building.IBuildingSearch
    public void destroy() {
        this.f36381c.lock();
        this.f38401g = null;
        this.f36381c.unlock();
    }

    @Override // com.baidu.platform.core.building.IBuildingSearch
    public boolean searchBuilding(BuildingSearchOption buildingSearchOption) {
        C7903a c7903a = new C7903a();
        c7903a.m40205a(SearchType.BUILDING_SEARCH);
        return m40201a(new C7905c(buildingSearchOption), this.f38401g, c7903a);
    }

    @Override // com.baidu.platform.core.building.IBuildingSearch
    public void setOnBuildingSearchListener(OnGetBuildingSearchResultListener onGetBuildingSearchResultListener) {
        this.f36381c.lock();
        this.f38401g = onGetBuildingSearchResultListener;
        this.f36381c.unlock();
    }
}
