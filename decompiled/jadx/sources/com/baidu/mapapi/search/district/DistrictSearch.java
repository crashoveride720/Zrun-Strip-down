package com.baidu.mapapi.search.district;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C3868b;
import com.baidu.platform.core.district.C7912d;
import com.baidu.platform.core.district.IDistrictSearch;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class DistrictSearch extends C3868b {

    /* JADX INFO: renamed from: a */
    private IDistrictSearch f19425a;

    /* JADX INFO: renamed from: b */
    private boolean f19426b = false;

    public DistrictSearch() {
        this.f19425a = null;
        this.f19425a = new C7912d();
    }

    public static DistrictSearch newInstance() {
        BMapManager.init();
        return new DistrictSearch();
    }

    public void destroy() {
        if (this.f19426b) {
            return;
        }
        this.f19426b = true;
        this.f19425a.destroy();
        BMapManager.destroy();
    }

    public boolean searchDistrict(DistrictSearchOption districtSearchOption) {
        String str;
        if (this.f19425a == null) {
            C18248r0.m88772a("BDMapSDKException: searcher is null, please call newInstance first.");
            return false;
        }
        if (districtSearchOption != null && (str = districtSearchOption.mCityName) != null && !str.equals("")) {
            return this.f19425a.searchDistrict(districtSearchOption);
        }
        C16412h0.m82600a("BDMapSDKException: option or city name can not be null or empty.");
        return false;
    }

    public void setOnDistrictSearchListener(OnGetDistricSearchResultListener onGetDistricSearchResultListener) {
        IDistrictSearch iDistrictSearch = this.f19425a;
        if (iDistrictSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher is null, please call newInstance first.");
        } else if (onGetDistricSearchResultListener != null) {
            iDistrictSearch.setOnDistrictSearchListener(onGetDistricSearchResultListener);
        } else {
            C16412h0.m82600a("BDMapSDKException: listener can not be null");
        }
    }
}
