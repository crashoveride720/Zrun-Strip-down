package com.baidu.mapapi.search.route;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class IndoorPlanNode {

    /* JADX INFO: renamed from: a */
    private LatLng f19547a;

    /* JADX INFO: renamed from: b */
    private String f19548b;

    public IndoorPlanNode(LatLng latLng, String str) {
        this.f19547a = latLng;
        this.f19548b = str;
    }

    public String getFloor() {
        return this.f19548b;
    }

    public LatLng getLocation() {
        return this.f19547a;
    }
}
