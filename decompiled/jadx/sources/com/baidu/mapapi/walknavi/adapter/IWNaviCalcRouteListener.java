package com.baidu.mapapi.walknavi.adapter;

import com.baidu.mapapi.walknavi.model.WalkRoutePlanError;

/* JADX INFO: loaded from: classes2.dex */
public interface IWNaviCalcRouteListener {
    void onNaviCalcRouteFail(WalkRoutePlanError walkRoutePlanError);

    void onNaviCalcRouteSuccess();
}
