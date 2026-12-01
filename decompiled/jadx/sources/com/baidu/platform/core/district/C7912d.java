package com.baidu.platform.core.district;

import com.baidu.mapapi.search.district.DistrictSearchOption;
import com.baidu.mapapi.search.district.OnGetDistricSearchResultListener;
import com.baidu.platform.base.AbstractC7564a;
import com.baidu.platform.base.SearchType;

/* JADX INFO: renamed from: com.baidu.platform.core.district.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7912d extends AbstractC7564a implements IDistrictSearch {

    /* JADX INFO: renamed from: g */
    private OnGetDistricSearchResultListener f38405g = null;

    @Override // com.baidu.platform.core.district.IDistrictSearch
    public void destroy() {
        this.f36381c.lock();
        this.f38405g = null;
        this.f36381c.unlock();
    }

    @Override // com.baidu.platform.core.district.IDistrictSearch
    public boolean searchDistrict(DistrictSearchOption districtSearchOption) {
        C7910b c7910b = new C7910b();
        c7910b.m40205a(SearchType.DISTRICT_SEARCH);
        return m40201a(new C7909a(districtSearchOption), this.f38405g, c7910b);
    }

    @Override // com.baidu.platform.core.district.IDistrictSearch
    public void setOnDistrictSearchListener(OnGetDistricSearchResultListener onGetDistricSearchResultListener) {
        this.f36381c.lock();
        this.f38405g = onGetDistricSearchResultListener;
        this.f36381c.unlock();
    }
}
