package com.baidu.platform.core.busline;

import com.baidu.mapapi.search.busline.BusLineSearchOption;
import com.baidu.mapapi.search.busline.OnGetBusLineSearchResultListener;

/* JADX INFO: loaded from: classes3.dex */
public interface IBusLineSearch {
    /* JADX INFO: renamed from: a */
    void mo42524a(OnGetBusLineSearchResultListener onGetBusLineSearchResultListener);

    /* JADX INFO: renamed from: a */
    boolean mo42525a(BusLineSearchOption busLineSearchOption);

    void destroy();
}
