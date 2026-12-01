package com.baidu.platform.core.geocode;

import com.baidu.mapapi.search.geocode.GeoCodeOption;
import com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.platform.base.AbstractC7564a;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.base.SearchType;

/* JADX INFO: renamed from: com.baidu.platform.core.geocode.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7913a extends AbstractC7564a implements IGeoCoder {

    /* JADX INFO: renamed from: g */
    OnGetGeoCoderResultListener f38406g = null;

    @Override // com.baidu.platform.core.geocode.IGeoCoder
    public void destroy() {
        this.f36381c.lock();
        this.f38406g = null;
        this.f36381c.unlock();
    }

    @Override // com.baidu.platform.core.geocode.IGeoCoder
    public boolean geocode(GeoCodeOption geoCodeOption) {
        C7914b c7914b = new C7914b();
        AbstractC7566c c7915c = new C7915c(geoCodeOption);
        c7914b.m40205a(SearchType.GEO_CODER);
        if (geoCodeOption != null) {
            c7914b.m42535b(geoCodeOption.getAddress());
        }
        return m40201a(c7915c, this.f38406g, c7914b);
    }

    @Override // com.baidu.platform.core.geocode.IGeoCoder
    public boolean reverseGeoCode(ReverseGeoCodeOption reverseGeoCodeOption) {
        C7916d c7916d = new C7916d();
        C7917e c7917e = new C7917e(reverseGeoCodeOption);
        c7916d.m40205a(SearchType.REVERSE_GEO_CODER);
        return m40201a(c7917e, this.f38406g, c7916d);
    }

    @Override // com.baidu.platform.core.geocode.IGeoCoder
    public void setOnGetGeoCodeResultListener(OnGetGeoCoderResultListener onGetGeoCoderResultListener) {
        this.f36381c.lock();
        this.f38406g = onGetGeoCoderResultListener;
        this.f36381c.unlock();
    }
}
