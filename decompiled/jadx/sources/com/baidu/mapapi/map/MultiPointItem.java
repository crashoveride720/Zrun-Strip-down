package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiPointItem {

    /* JADX INFO: renamed from: a */
    private LatLng f18723a;

    /* JADX INFO: renamed from: b */
    private String f18724b;

    public MultiPointItem(LatLng latLng) {
        if (latLng != null) {
            this.f18723a = latLng;
        } else {
            C16412h0.m82600a("BDMapSDKException: MultiPointItem point can not be null");
            throw null;
        }
    }

    public LatLng getPoint() {
        return this.f18723a;
    }

    public String getTitle() {
        return this.f18724b;
    }

    public void setTitle(String str) {
        this.f18724b = str;
    }
}
