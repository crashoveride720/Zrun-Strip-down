package com.baidu.mapapi.search.aoi;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C3868b;
import com.baidu.platform.core.aoi.C7901b;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class AoiSearch extends C3868b {

    /* JADX INFO: renamed from: b */
    private boolean f19305b = false;

    /* JADX INFO: renamed from: a */
    private final C7901b f19304a = new C7901b();

    public static AoiSearch newInstance() {
        BMapManager.init();
        return new AoiSearch();
    }

    public void destroy() {
        if (this.f19305b) {
            return;
        }
        this.f19305b = true;
        this.f19304a.destroy();
        BMapManager.destroy();
    }

    public boolean requestAoi(AoiSearchOption aoiSearchOption) {
        if (this.f19304a == null) {
            C18248r0.m88772a("BDMapSDKException: AoiSearch is null, please call newInstance() first.");
            return false;
        }
        if (aoiSearchOption != null && aoiSearchOption.getLatLngList() != null && aoiSearchOption.getLatLngList().size() > 0) {
            return this.f19304a.searchAoi(aoiSearchOption);
        }
        C18248r0.m88772a("BDMapSDKException: option or location can not be null");
        return false;
    }

    public void setOnGetAoiSearchResultListener(OnGetAoiSearchResultListener onGetAoiSearchResultListener) {
        C7901b c7901b = this.f19304a;
        if (c7901b == null) {
            C18248r0.m88772a("BDMapSDKException: AoiSearch is null, please call newInstance first.");
        } else if (onGetAoiSearchResultListener != null) {
            c7901b.setOnAoiSearchListener(onGetAoiSearchResultListener);
        } else {
            C16412h0.m82600a("BDMapSDKException: listener can not be null");
        }
    }
}
