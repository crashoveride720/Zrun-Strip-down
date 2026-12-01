package com.baidu.mapapi.search.poi;

import com.baidu.mapapi.search.base.LanguageType;

/* JADX INFO: loaded from: classes2.dex */
public class PoiDetailSearchOption {

    /* JADX INFO: renamed from: e */
    private boolean f19467e;

    /* JADX INFO: renamed from: a */
    private String f19463a = "";

    /* JADX INFO: renamed from: b */
    private boolean f19464b = true;

    /* JADX INFO: renamed from: c */
    private String f19465c = "";

    /* JADX INFO: renamed from: d */
    private boolean f19466d = false;
    public LanguageType mLanguageType = LanguageType.LanguageTypeChinese;

    public PoiDetailSearchOption extendAdcode(boolean z10) {
        this.f19464b = z10;
        return this;
    }

    public String getUid() {
        return this.f19463a;
    }

    public String getUids() {
        return this.f19465c;
    }

    public boolean isExtendAdcode() {
        return this.f19464b;
    }

    public boolean isSearchByUids() {
        return this.f19466d;
    }

    public boolean isShowPhoto() {
        return this.f19467e;
    }

    public PoiDetailSearchOption language(LanguageType languageType) {
        this.mLanguageType = languageType;
        return this;
    }

    public PoiDetailSearchOption poiUid(String str) {
        this.f19466d = false;
        this.f19463a = str;
        return this;
    }

    public PoiDetailSearchOption poiUids(String str) {
        this.f19466d = true;
        this.f19465c = str;
        return this;
    }

    public PoiDetailSearchOption setShowPhoto(boolean z10) {
        this.f19467e = z10;
        return this;
    }
}
