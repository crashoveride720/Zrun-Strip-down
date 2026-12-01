package com.baidu.mapapi.search.sug;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;

/* JADX INFO: loaded from: classes2.dex */
public class SuggestionSearchOption {
    public boolean mHotWord;
    public String mCity = null;
    public String mKeyword = null;
    public LatLng mLocation = null;

    /* JADX INFO: renamed from: a */
    private boolean f19641a = true;
    public Boolean mCityLimit = Boolean.FALSE;
    public LanguageType mLanguageType = LanguageType.LanguageTypeChinese;

    public SuggestionSearchOption city(String str) {
        this.mCity = str;
        return this;
    }

    public SuggestionSearchOption citylimit(Boolean bool) {
        this.mCityLimit = bool;
        return this;
    }

    public SuggestionSearchOption extendAdcode(boolean z10) {
        this.f19641a = z10;
        return this;
    }

    public SuggestionSearchOption hotWord(boolean z10) {
        this.mHotWord = z10;
        return this;
    }

    public boolean isExtendAdcode() {
        return this.f19641a;
    }

    public SuggestionSearchOption keyword(String str) {
        this.mKeyword = str;
        return this;
    }

    public SuggestionSearchOption language(LanguageType languageType) {
        this.mLanguageType = languageType;
        return this;
    }

    public SuggestionSearchOption location(LatLng latLng) {
        this.mLocation = latLng;
        return this;
    }
}
