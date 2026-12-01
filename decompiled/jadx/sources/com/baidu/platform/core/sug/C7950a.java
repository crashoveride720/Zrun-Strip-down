package com.baidu.platform.core.sug;

import com.baidu.mapapi.search.sug.OnGetSuggestionResultListener;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.platform.base.AbstractC7564a;
import com.baidu.platform.base.SearchType;

/* JADX INFO: renamed from: com.baidu.platform.core.sug.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7950a extends AbstractC7564a implements ISuggestionSearch {

    /* JADX INFO: renamed from: g */
    private OnGetSuggestionResultListener f38424g = null;

    @Override // com.baidu.platform.core.sug.ISuggestionSearch
    public void destroy() {
        this.f36381c.lock();
        this.f38424g = null;
        this.f36381c.unlock();
    }

    @Override // com.baidu.platform.core.sug.ISuggestionSearch
    public boolean requestSuggestion(SuggestionSearchOption suggestionSearchOption) {
        C7951b c7951b = new C7951b();
        c7951b.m40205a(SearchType.SUGGESTION_SEARCH_TYPE);
        return m40201a(new C7952c(suggestionSearchOption), this.f38424g, c7951b);
    }

    @Override // com.baidu.platform.core.sug.ISuggestionSearch
    public void setOnGetSuggestionResultListener(OnGetSuggestionResultListener onGetSuggestionResultListener) {
        this.f36381c.lock();
        this.f38424g = onGetSuggestionResultListener;
        this.f36381c.unlock();
    }
}
