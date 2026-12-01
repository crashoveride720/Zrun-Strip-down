package com.baidu.platform.core.recommendstop;

import com.baidu.mapapi.search.recommendstop.OnGetRecommendStopResultListener;
import com.baidu.mapapi.search.recommendstop.RecommendStopSearchOption;
import com.baidu.platform.base.AbstractC7564a;
import com.baidu.platform.base.SearchType;

/* JADX INFO: renamed from: com.baidu.platform.core.recommendstop.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7925a extends AbstractC7564a implements IRecommendStop {

    /* JADX INFO: renamed from: g */
    private OnGetRecommendStopResultListener f38416g = null;

    @Override // com.baidu.platform.core.recommendstop.IRecommendStop
    public void destroy() {
        this.f36381c.lock();
        this.f38416g = null;
        this.f36381c.unlock();
    }

    @Override // com.baidu.platform.core.recommendstop.IRecommendStop
    public boolean requestRecommendStop(RecommendStopSearchOption recommendStopSearchOption) {
        C7926b c7926b = new C7926b();
        c7926b.m40205a(SearchType.RECOMMEND_STOP);
        return m40201a(new C7927c(recommendStopSearchOption), this.f38416g, c7926b);
    }

    @Override // com.baidu.platform.core.recommendstop.IRecommendStop
    public void setOnGetRecommendStopResultListener(OnGetRecommendStopResultListener onGetRecommendStopResultListener) {
        this.f36381c.lock();
        this.f38416g = onGetRecommendStopResultListener;
        this.f36381c.unlock();
    }
}
