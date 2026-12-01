package com.baidu.mapapi.search.geocode;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;

/* JADX INFO: loaded from: classes2.dex */
public class ReverseGeoCodeOption {

    /* JADX INFO: renamed from: a */
    private int f19434a = 10;

    /* JADX INFO: renamed from: b */
    private int f19435b = 0;

    /* JADX INFO: renamed from: c */
    private LatLng f19436c = null;

    /* JADX INFO: renamed from: d */
    private int f19437d = 1;

    /* JADX INFO: renamed from: e */
    private int f19438e = 1000;

    /* JADX INFO: renamed from: f */
    private String f19439f = null;

    /* JADX INFO: renamed from: g */
    private boolean f19440g = false;

    /* JADX INFO: renamed from: h */
    private LanguageType f19441h = LanguageType.LanguageTypeChinese;

    public ReverseGeoCodeOption extensionsRoad(boolean z10) {
        this.f19440g = z10;
        return this;
    }

    public boolean getExtensionsRoad() {
        return this.f19440g;
    }

    public LanguageType getLanguage() {
        return this.f19441h;
    }

    public int getLatestAdmin() {
        return this.f19437d;
    }

    public LatLng getLocation() {
        return this.f19436c;
    }

    public int getPageNum() {
        return this.f19435b;
    }

    public int getPageSize() {
        return this.f19434a;
    }

    public String getPoiType() {
        return this.f19439f;
    }

    public int getRadius() {
        return this.f19438e;
    }

    public ReverseGeoCodeOption language(LanguageType languageType) {
        this.f19441h = languageType;
        return this;
    }

    public ReverseGeoCodeOption location(LatLng latLng) {
        this.f19436c = latLng;
        return this;
    }

    public ReverseGeoCodeOption newVersion(int i10) {
        this.f19437d = i10;
        return this;
    }

    public ReverseGeoCodeOption pageNum(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f19435b = i10;
        return this;
    }

    public ReverseGeoCodeOption pageSize(int i10) {
        if (i10 <= 0) {
            this.f19434a = 10;
            return this;
        }
        if (i10 > 100) {
            this.f19434a = 100;
            return this;
        }
        this.f19434a = i10;
        return this;
    }

    public ReverseGeoCodeOption poiType(String str) {
        this.f19439f = str;
        return this;
    }

    public ReverseGeoCodeOption radius(int i10) {
        if (i10 < 0) {
            this.f19438e = 0;
            return this;
        }
        if (i10 > 1000) {
            this.f19438e = 1000;
            return this;
        }
        this.f19438e = i10;
        return this;
    }
}
