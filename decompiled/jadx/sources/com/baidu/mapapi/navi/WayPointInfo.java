package com.baidu.mapapi.navi;

import com.baidu.mapapi.model.LatLng;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class WayPointInfo {

    /* JADX INFO: renamed from: a */
    private String f19301a;

    /* JADX INFO: renamed from: b */
    private LatLng f19302b;

    public LatLng getLatLng() {
        return this.f19302b;
    }

    public String getWayPointName() {
        return this.f19301a;
    }

    public WayPointInfo setLatLng(LatLng latLng) {
        if (latLng != null) {
            this.f19302b = latLng;
            return this;
        }
        C18248r0.m88772a("BDMapSDKException: The latitude and longitude of the waypoint cannot be null");
        return null;
    }

    public WayPointInfo setWayPointName(String str) {
        this.f19301a = str;
        return this;
    }
}
