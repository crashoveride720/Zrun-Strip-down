package com.baidu.platform.core.aoi;

import com.baidu.mapapi.search.aoi.AoiSearchOption;
import com.baidu.mapapi.search.aoi.OnGetAoiSearchResultListener;
import com.baidu.platform.base.AbstractC7564a;
import com.baidu.platform.base.SearchType;

/* JADX INFO: renamed from: com.baidu.platform.core.aoi.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7901b extends AbstractC7564a implements IAoiSearch {

    /* JADX INFO: renamed from: g */
    private OnGetAoiSearchResultListener f38399g;

    @Override // com.baidu.platform.core.aoi.IAoiSearch
    public void destroy() {
        this.f36381c.lock();
        this.f38399g = null;
        this.f36381c.unlock();
    }

    @Override // com.baidu.platform.core.aoi.IAoiSearch
    public boolean searchAoi(AoiSearchOption aoiSearchOption) {
        C7900a c7900a = new C7900a();
        c7900a.m40205a(SearchType.AOI_SEARCH);
        return m40201a(new C7902c(aoiSearchOption), this.f38399g, c7900a);
    }

    @Override // com.baidu.platform.core.aoi.IAoiSearch
    public void setOnAoiSearchListener(OnGetAoiSearchResultListener onGetAoiSearchResultListener) {
        this.f36381c.lock();
        this.f38399g = onGetAoiSearchResultListener;
        this.f36381c.unlock();
    }
}
