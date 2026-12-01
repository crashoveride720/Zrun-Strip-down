package com.baidu.mapapi.search.sug;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C3868b;
import com.baidu.platform.core.sug.C7950a;
import com.baidu.platform.core.sug.ISuggestionSearch;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class SuggestionSearch extends C3868b {

    /* JADX INFO: renamed from: b */
    private boolean f19640b = false;

    /* JADX INFO: renamed from: a */
    ISuggestionSearch f19639a = new C7950a();

    private SuggestionSearch() {
    }

    public static SuggestionSearch newInstance() {
        BMapManager.init();
        return new SuggestionSearch();
    }

    public void destroy() {
        if (this.f19640b) {
            return;
        }
        this.f19640b = true;
        this.f19639a.destroy();
        BMapManager.destroy();
    }

    public boolean requestSuggestion(SuggestionSearchOption suggestionSearchOption) {
        ISuggestionSearch iSuggestionSearch = this.f19639a;
        if (iSuggestionSearch == null) {
            C18248r0.m88772a("BDMapSDKException: suggestionsearch is null, please call newInstance() first.");
            return false;
        }
        if (suggestionSearchOption != null && suggestionSearchOption.mKeyword != null && suggestionSearchOption.mCity != null) {
            return iSuggestionSearch.requestSuggestion(suggestionSearchOption);
        }
        C16412h0.m82600a("BDMapSDKException: option or keyword or city can not be null");
        return false;
    }

    public void setOnGetSuggestionResultListener(OnGetSuggestionResultListener onGetSuggestionResultListener) {
        ISuggestionSearch iSuggestionSearch = this.f19639a;
        if (iSuggestionSearch == null) {
            C18248r0.m88772a("BDMapSDKException: suggestionsearch is null, please call newInstance() first.");
        } else if (onGetSuggestionResultListener != null) {
            iSuggestionSearch.setOnGetSuggestionResultListener(onGetSuggestionResultListener);
        } else {
            C16412h0.m82600a("BDMapSDKException: listener can not be null");
        }
    }
}
