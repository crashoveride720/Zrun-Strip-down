package com.baidu.mapapi.search.poi;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.InputLanguageType;
import com.baidu.mapapi.search.base.LanguageType;

/* JADX INFO: loaded from: classes2.dex */
public class PoiNearbySearchOption {

    /* JADX INFO: renamed from: a */
    private boolean f19487a;

    /* JADX INFO: renamed from: b */
    private String f19488b;
    public String mKeyword = null;
    public LatLng mLocation = null;
    public int mRadius = -1;
    public int mPageNum = 0;
    public int mPageCapacity = 10;
    public PoiSortType sortType = PoiSortType.comprehensive;
    public String mTag = "";
    public int mScope = 1;
    public boolean mRadiusLimit = false;
    public PoiFilter mPoiFilter = null;
    public boolean mIsExtendAdcode = true;
    public InputLanguageType mInputLanguageType = null;
    public LanguageType mLanguageType = LanguageType.LanguageTypeChinese;

    /* JADX INFO: renamed from: c */
    private boolean f19489c = true;

    public PoiNearbySearchOption customExtra(String str) {
        this.f19488b = str;
        return this;
    }

    public PoiNearbySearchOption extendAdcode(boolean z10) {
        this.mIsExtendAdcode = z10;
        return this;
    }

    public String getCustomExtra() {
        return this.f19488b;
    }

    public PoiNearbySearchOption inputLanguage(InputLanguageType inputLanguageType) {
        this.mInputLanguageType = inputLanguageType;
        return this;
    }

    public boolean isExtendAdcode() {
        return this.mIsExtendAdcode;
    }

    public boolean isExtendChildPoi() {
        return this.f19489c;
    }

    public boolean isShowPhoto() {
        return this.f19487a;
    }

    public PoiNearbySearchOption keyword(String str) {
        this.mKeyword = str;
        return this;
    }

    public PoiNearbySearchOption language(LanguageType languageType) {
        this.mLanguageType = languageType;
        return this;
    }

    public PoiNearbySearchOption location(LatLng latLng) {
        this.mLocation = latLng;
        return this;
    }

    public PoiNearbySearchOption pageCapacity(int i10) {
        this.mPageCapacity = i10;
        return this;
    }

    public PoiNearbySearchOption pageNum(int i10) {
        this.mPageNum = i10;
        return this;
    }

    public PoiNearbySearchOption poiFilter(PoiFilter poiFilter) {
        this.mPoiFilter = poiFilter;
        return this;
    }

    public PoiNearbySearchOption radius(int i10) {
        this.mRadius = i10;
        return this;
    }

    public PoiNearbySearchOption radiusLimit(boolean z10) {
        this.mRadiusLimit = z10;
        return this;
    }

    public PoiNearbySearchOption scope(int i10) {
        this.mScope = i10;
        return this;
    }

    public PoiNearbySearchOption setExtendChildPoi(boolean z10) {
        this.f19489c = z10;
        return this;
    }

    public PoiNearbySearchOption setShowPhoto(boolean z10) {
        this.f19487a = z10;
        return this;
    }

    public PoiNearbySearchOption sortType(PoiSortType poiSortType) {
        if (poiSortType != null) {
            this.sortType = poiSortType;
        }
        return this;
    }

    public PoiNearbySearchOption tag(String str) {
        this.mTag = str;
        return this;
    }
}
