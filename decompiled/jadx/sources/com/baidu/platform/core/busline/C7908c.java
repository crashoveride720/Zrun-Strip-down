package com.baidu.platform.core.busline;

import com.baidu.mapapi.search.busline.BusLineSearchOption;
import com.baidu.mapapi.search.busline.OnGetBusLineSearchResultListener;
import com.baidu.platform.base.AbstractC7564a;
import com.baidu.platform.base.SearchType;

/* JADX INFO: renamed from: com.baidu.platform.core.busline.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7908c extends AbstractC7564a implements IBusLineSearch {

    /* JADX INFO: renamed from: g */
    OnGetBusLineSearchResultListener f38402g = null;

    @Override // com.baidu.platform.core.busline.IBusLineSearch
    /* JADX INFO: renamed from: a */
    public boolean mo42525a(BusLineSearchOption busLineSearchOption) {
        C7906a c7906a = new C7906a();
        c7906a.m40205a(SearchType.BUS_LINE_DETAIL);
        return m40201a(new C7907b(busLineSearchOption), this.f38402g, c7906a);
    }

    @Override // com.baidu.platform.core.busline.IBusLineSearch
    public void destroy() {
        this.f36381c.lock();
        this.f38402g = null;
        this.f36381c.unlock();
    }

    @Override // com.baidu.platform.core.busline.IBusLineSearch
    /* JADX INFO: renamed from: a */
    public void mo42524a(OnGetBusLineSearchResultListener onGetBusLineSearchResultListener) {
        this.f36381c.lock();
        this.f38402g = onGetBusLineSearchResultListener;
        this.f36381c.unlock();
    }
}
