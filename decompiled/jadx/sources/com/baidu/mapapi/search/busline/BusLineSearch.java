package com.baidu.mapapi.search.busline;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C3868b;
import com.baidu.platform.core.busline.C7908c;
import com.baidu.platform.core.busline.IBusLineSearch;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class BusLineSearch extends C3868b {

    /* JADX INFO: renamed from: b */
    private boolean f19324b = false;

    /* JADX INFO: renamed from: a */
    IBusLineSearch f19323a = new C7908c();

    public static BusLineSearch newInstance() {
        BMapManager.init();
        return new BusLineSearch();
    }

    public void destroy() {
        if (this.f19324b) {
            return;
        }
        this.f19324b = true;
        this.f19323a.destroy();
        BMapManager.destroy();
    }

    public boolean searchBusLine(BusLineSearchOption busLineSearchOption) {
        IBusLineSearch iBusLineSearch = this.f19323a;
        if (iBusLineSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher is null, please call newInstance first.");
            return false;
        }
        if (busLineSearchOption != null && busLineSearchOption.mUid != null) {
            return iBusLineSearch.mo42525a(busLineSearchOption);
        }
        C16412h0.m82600a("BDMapSDKException: option or uid can not be null");
        return false;
    }

    public void setOnGetBusLineSearchResultListener(OnGetBusLineSearchResultListener onGetBusLineSearchResultListener) {
        IBusLineSearch iBusLineSearch = this.f19323a;
        if (iBusLineSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher is null, please call newInstance first.");
        } else if (onGetBusLineSearchResultListener != null) {
            iBusLineSearch.mo42524a(onGetBusLineSearchResultListener);
        } else {
            C16412h0.m82600a("BDMapSDKException: listener can not be null");
        }
    }
}
