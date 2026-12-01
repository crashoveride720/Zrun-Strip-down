package com.baidu.mapapi.utils.poi;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class PoiParaOption {

    /* JADX INFO: renamed from: a */
    String f19759a;

    /* JADX INFO: renamed from: b */
    String f19760b;

    /* JADX INFO: renamed from: c */
    LatLng f19761c;

    /* JADX INFO: renamed from: d */
    int f19762d;

    public PoiParaOption center(LatLng latLng) {
        this.f19761c = latLng;
        return this;
    }

    public LatLng getCenter() {
        return this.f19761c;
    }

    public String getKey() {
        return this.f19760b;
    }

    public int getRadius() {
        return this.f19762d;
    }

    public String getUid() {
        return this.f19759a;
    }

    public PoiParaOption key(String str) {
        this.f19760b = str;
        return this;
    }

    public PoiParaOption radius(int i10) {
        this.f19762d = i10;
        return this;
    }

    public PoiParaOption uid(String str) {
        this.f19759a = str;
        return this;
    }
}
