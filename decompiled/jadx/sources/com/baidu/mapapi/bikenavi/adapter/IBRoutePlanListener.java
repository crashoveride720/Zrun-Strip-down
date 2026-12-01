package com.baidu.mapapi.bikenavi.adapter;

import com.baidu.mapapi.bikenavi.model.BikeRoutePlanError;

/* JADX INFO: loaded from: classes2.dex */
public interface IBRoutePlanListener {
    void onRoutePlanFail(BikeRoutePlanError bikeRoutePlanError);

    void onRoutePlanStart();

    void onRoutePlanSuccess();
}
