package com.baidu.mapapi.search.poi;

/* JADX INFO: loaded from: classes2.dex */
public class PoiIndoorOption {
    public String bid;
    public String floor;

    /* JADX INFO: renamed from: wd */
    public String f19485wd;
    public int currentPage = 0;
    public int pageSize = 10;

    public PoiIndoorOption poiCurrentPage(int i10) {
        this.currentPage = i10;
        return this;
    }

    public PoiIndoorOption poiFloor(String str) {
        this.floor = str;
        return this;
    }

    public PoiIndoorOption poiIndoorBid(String str) {
        this.bid = str;
        return this;
    }

    public PoiIndoorOption poiIndoorWd(String str) {
        this.f19485wd = str;
        return this;
    }

    public PoiIndoorOption poiPageSize(int i10) {
        this.pageSize = i10;
        return this;
    }
}
