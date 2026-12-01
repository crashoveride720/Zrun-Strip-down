package com.baidu.mapapi.search.core;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RecommendStationStopInfo {

    /* JADX INFO: renamed from: a */
    private String f19373a;

    /* JADX INFO: renamed from: b */
    private List<RecommendStopInfo> f19374b;

    public List<RecommendStopInfo> getRecommendStopInfoList() {
        return this.f19374b;
    }

    public String getStationName() {
        return this.f19373a;
    }

    public void setRecommendStopInfoList(List<RecommendStopInfo> list) {
        this.f19374b = list;
    }

    public void setStationName(String str) {
        this.f19373a = str;
    }
}
