package com.baidu.mapapi.favorite;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class FavoritePoiInfo {

    /* JADX INFO: renamed from: a */
    String f18040a;

    /* JADX INFO: renamed from: b */
    String f18041b;

    /* JADX INFO: renamed from: c */
    LatLng f18042c;

    /* JADX INFO: renamed from: d */
    String f18043d;

    /* JADX INFO: renamed from: e */
    String f18044e;

    /* JADX INFO: renamed from: f */
    String f18045f;

    /* JADX INFO: renamed from: g */
    long f18046g;

    public FavoritePoiInfo addr(String str) {
        this.f18043d = str;
        return this;
    }

    public FavoritePoiInfo cityName(String str) {
        this.f18044e = str;
        return this;
    }

    public String getAddr() {
        return this.f18043d;
    }

    public String getCityName() {
        return this.f18044e;
    }

    public String getID() {
        return this.f18040a;
    }

    public String getPoiName() {
        return this.f18041b;
    }

    public LatLng getPt() {
        return this.f18042c;
    }

    public long getTimeStamp() {
        return this.f18046g;
    }

    public String getUid() {
        return this.f18045f;
    }

    public FavoritePoiInfo poiName(String str) {
        this.f18041b = str;
        return this;
    }

    /* JADX INFO: renamed from: pt */
    public FavoritePoiInfo m16583pt(LatLng latLng) {
        this.f18042c = latLng;
        return this;
    }

    public FavoritePoiInfo uid(String str) {
        this.f18045f = str;
        return this;
    }
}
