package com.baidu.mapapi.search.recommendstop;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C3868b;
import com.baidu.platform.core.recommendstop.C7925a;
import com.baidu.platform.core.recommendstop.IRecommendStop;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class RecommendStopSearch extends C3868b {

    /* JADX INFO: renamed from: b */
    private boolean f19506b = false;

    /* JADX INFO: renamed from: a */
    private IRecommendStop f19505a = new C7925a();

    private RecommendStopSearch() {
    }

    public static RecommendStopSearch newInstance() {
        BMapManager.init();
        return new RecommendStopSearch();
    }

    public void destroy() {
        if (this.f19506b) {
            return;
        }
        this.f19506b = true;
        IRecommendStop iRecommendStop = this.f19505a;
        if (iRecommendStop != null) {
            iRecommendStop.destroy();
        }
        BMapManager.destroy();
    }

    public boolean requestRecommendStop(RecommendStopSearchOption recommendStopSearchOption) {
        if (this.f19505a == null) {
            C18248r0.m88772a("BDMapSDKException: RecommendStopSearch is null, please call newInstance() first.");
            return false;
        }
        if (recommendStopSearchOption != null && recommendStopSearchOption.getLocation() != null) {
            return this.f19505a.requestRecommendStop(recommendStopSearchOption);
        }
        C18248r0.m88772a("BDMapSDKException: option or location can not be null");
        return false;
    }

    public void setOnGetRecommendStopResultListener(OnGetRecommendStopResultListener onGetRecommendStopResultListener) {
        IRecommendStop iRecommendStop = this.f19505a;
        if (iRecommendStop == null) {
            C18248r0.m88772a("BDMapSDKException: RecommendStopSearch is null, please call newInstance() first.");
        } else if (onGetRecommendStopResultListener != null) {
            iRecommendStop.setOnGetRecommendStopResultListener(onGetRecommendStopResultListener);
        } else {
            C18248r0.m88772a("BDMapSDKException: OnGetRecommendStopResultListener can not be null");
        }
    }
}
