package com.baidu.mapapi.search.geocode;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C3868b;
import com.baidu.platform.core.geocode.C7913a;
import com.baidu.platform.core.geocode.IGeoCoder;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class GeoCoder extends C3868b {

    /* JADX INFO: renamed from: a */
    private IGeoCoder f19432a = new C7913a();

    /* JADX INFO: renamed from: b */
    private boolean f19433b;

    private GeoCoder() {
    }

    public static GeoCoder newInstance() {
        BMapManager.init();
        return new GeoCoder();
    }

    public void destroy() {
        if (this.f19433b) {
            return;
        }
        this.f19433b = true;
        this.f19432a.destroy();
        BMapManager.destroy();
    }

    public boolean geocode(GeoCodeOption geoCodeOption) {
        IGeoCoder iGeoCoder = this.f19432a;
        if (iGeoCoder == null) {
            C18248r0.m88772a("BDMapSDKException: GeoCoder is null, please call newInstance() first.");
            return false;
        }
        if (geoCodeOption != null && geoCodeOption.mAddress != null && geoCodeOption.mCity != null) {
            return iGeoCoder.geocode(geoCodeOption);
        }
        C16412h0.m82600a("BDMapSDKException: option or address or city can not be null");
        return false;
    }

    public boolean reverseGeoCode(ReverseGeoCodeOption reverseGeoCodeOption) {
        if (this.f19432a == null) {
            C18248r0.m88772a("BDMapSDKException: GeoCoder is null, please call newInstance() first.");
            return false;
        }
        if (reverseGeoCodeOption != null && reverseGeoCodeOption.getLocation() != null) {
            return this.f19432a.reverseGeoCode(reverseGeoCodeOption);
        }
        C16412h0.m82600a("BDMapSDKException: option or mLocation can not be null");
        return false;
    }

    public void setOnGetGeoCodeResultListener(OnGetGeoCoderResultListener onGetGeoCoderResultListener) {
        IGeoCoder iGeoCoder = this.f19432a;
        if (iGeoCoder == null) {
            C18248r0.m88772a("BDMapSDKException: GeoCoder is null, please call newInstance() first.");
        } else if (onGetGeoCoderResultListener != null) {
            iGeoCoder.setOnGetGeoCodeResultListener(onGetGeoCoderResultListener);
        } else {
            C16412h0.m82600a("BDMapSDKException: listener can not be null");
        }
    }
}
