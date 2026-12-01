package com.baidu.mapapi.search.poi;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapapi.search.base.InputLanguageType;
import com.baidu.mapapi.search.base.LanguageType;

/* JADX INFO: loaded from: classes2.dex */
public class PoiCitySearchOption {

    /* JADX INFO: renamed from: a */
    private boolean f19456a;

    /* JADX INFO: renamed from: b */
    private LatLng f19457b;

    /* JADX INFO: renamed from: c */
    private int f19458c;

    /* JADX INFO: renamed from: d */
    private LatLngBounds f19459d;

    /* JADX INFO: renamed from: e */
    private LatLngBounds f19460e;

    /* JADX INFO: renamed from: f */
    private String f19461f;
    public String mCity = null;
    public String mKeyword = null;
    public int mPageNum = 0;
    public int mPageCapacity = 10;
    public boolean mIsReturnAddr = true;
    public String mTag = "";
    public int mScope = 1;
    public boolean mIsCityLimit = true;
    public PoiFilter mPoiFilter = null;
    public boolean mIsExtendAdcode = true;
    public InputLanguageType mInputLanguageType = null;
    public LanguageType mLanguageType = LanguageType.LanguageTypeChinese;

    /* JADX INFO: renamed from: g */
    private boolean f19462g = true;

    public PoiCitySearchOption city(String str) {
        this.mCity = str;
        return this;
    }

    public PoiCitySearchOption cityLimit(boolean z10) {
        this.mIsCityLimit = z10;
        return this;
    }

    public PoiCitySearchOption customExtra(String str) {
        this.f19461f = str;
        return this;
    }

    public PoiCitySearchOption extendAdcode(boolean z10) {
        this.mIsExtendAdcode = z10;
        return this;
    }

    public LatLng getCenter() {
        return this.f19457b;
    }

    public String getCustomExtra() {
        return this.f19461f;
    }

    public int getFilterDistance() {
        return this.f19458c;
    }

    public LatLngBounds getSearchBound() {
        return this.f19460e;
    }

    public LatLngBounds getViewBound() {
        return this.f19459d;
    }

    public PoiCitySearchOption inputLanguage(InputLanguageType inputLanguageType) {
        this.mInputLanguageType = inputLanguageType;
        return this;
    }

    public boolean isExtendAdcode() {
        return this.mIsExtendAdcode;
    }

    public boolean isExtendChildPoi() {
        return this.f19462g;
    }

    public PoiCitySearchOption isReturnAddr(boolean z10) {
        this.mIsReturnAddr = z10;
        return this;
    }

    public boolean isShowPhoto() {
        return this.f19456a;
    }

    public PoiCitySearchOption keyword(String str) {
        this.mKeyword = str;
        return this;
    }

    public PoiCitySearchOption language(LanguageType languageType) {
        this.mLanguageType = languageType;
        return this;
    }

    public PoiCitySearchOption pageCapacity(int i10) {
        this.mPageCapacity = i10;
        return this;
    }

    public PoiCitySearchOption pageNum(int i10) {
        this.mPageNum = i10;
        return this;
    }

    public PoiCitySearchOption poiFilter(PoiFilter poiFilter) {
        this.mPoiFilter = poiFilter;
        return this;
    }

    public PoiCitySearchOption scope(int i10) {
        this.mScope = i10;
        return this;
    }

    public PoiCitySearchOption setCenter(LatLng latLng) {
        this.f19457b = latLng;
        return this;
    }

    public PoiCitySearchOption setExtendChildPoi(boolean z10) {
        this.f19462g = z10;
        return this;
    }

    public PoiCitySearchOption setFilterDistance(int i10) {
        this.f19458c = i10;
        return this;
    }

    public PoiCitySearchOption setSearchBound(LatLngBounds latLngBounds) {
        this.f19460e = latLngBounds;
        return this;
    }

    public PoiCitySearchOption setShowPhoto(boolean z10) {
        this.f19456a = z10;
        return this;
    }

    public PoiCitySearchOption setViewBound(LatLngBounds latLngBounds) {
        this.f19459d = latLngBounds;
        return this;
    }

    public PoiCitySearchOption tag(String str) {
        this.mTag = str;
        return this;
    }
}
