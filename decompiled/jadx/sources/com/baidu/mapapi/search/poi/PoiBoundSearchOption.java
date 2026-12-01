package com.baidu.mapapi.search.poi;

import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapapi.search.base.InputLanguageType;
import com.baidu.mapapi.search.base.LanguageType;

/* JADX INFO: loaded from: classes2.dex */
public class PoiBoundSearchOption {

    /* JADX INFO: renamed from: a */
    private boolean f19453a;

    /* JADX INFO: renamed from: b */
    private String f19454b;
    public LatLngBounds mBound = null;
    public boolean mIsExtendAdcode = true;
    public String mKeyword = null;
    public int mPageNum = 0;
    public int mPageCapacity = 10;
    public String mTag = "";
    public int mScope = 1;
    public PoiFilter mPoiFilter = null;
    public InputLanguageType mInputLanguageType = null;
    public LanguageType mLanguageType = LanguageType.LanguageTypeChinese;

    /* JADX INFO: renamed from: c */
    private boolean f19455c = true;

    public PoiBoundSearchOption bound(LatLngBounds latLngBounds) {
        this.mBound = latLngBounds;
        return this;
    }

    public PoiBoundSearchOption customExtra(String str) {
        this.f19454b = str;
        return this;
    }

    public PoiBoundSearchOption extendAdcode(boolean z10) {
        this.mIsExtendAdcode = z10;
        return this;
    }

    public String getCustomExtra() {
        return this.f19454b;
    }

    public PoiBoundSearchOption inputLanguage(InputLanguageType inputLanguageType) {
        this.mInputLanguageType = inputLanguageType;
        return this;
    }

    public boolean isExtendAdcode() {
        return this.mIsExtendAdcode;
    }

    public boolean isExtendChildPoi() {
        return this.f19455c;
    }

    public boolean isShowPhoto() {
        return this.f19453a;
    }

    public PoiBoundSearchOption keyword(String str) {
        this.mKeyword = str;
        return this;
    }

    public PoiBoundSearchOption language(LanguageType languageType) {
        this.mLanguageType = languageType;
        return this;
    }

    public PoiBoundSearchOption pageCapacity(int i10) {
        this.mPageCapacity = i10;
        return this;
    }

    public PoiBoundSearchOption pageNum(int i10) {
        this.mPageNum = i10;
        return this;
    }

    public PoiBoundSearchOption poiFilter(PoiFilter poiFilter) {
        this.mPoiFilter = poiFilter;
        return this;
    }

    public PoiBoundSearchOption scope(int i10) {
        this.mScope = i10;
        return this;
    }

    public PoiBoundSearchOption setExtendChildPoi(boolean z10) {
        this.f19455c = z10;
        return this;
    }

    public PoiBoundSearchOption setShowPhoto(boolean z10) {
        this.f19453a = z10;
        return this;
    }

    public PoiBoundSearchOption tag(String str) {
        this.mTag = str;
        return this;
    }
}
