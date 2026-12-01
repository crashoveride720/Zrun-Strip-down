package com.baidu.mapapi.search.recommendstop;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class RecommendStopSearchOption {

    /* JADX INFO: renamed from: a */
    private boolean f19507a = false;
    public LatLng mLocation;

    public LatLng getLocation() {
        return this.mLocation;
    }

    public boolean isNeedStationInfo() {
        return this.f19507a;
    }

    public RecommendStopSearchOption location(LatLng latLng) {
        this.mLocation = latLng;
        return this;
    }

    public RecommendStopSearchOption setNeedStationInfo(boolean z10) {
        this.f19507a = z10;
        return this;
    }
}
