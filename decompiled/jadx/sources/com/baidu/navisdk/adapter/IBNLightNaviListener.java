package com.baidu.navisdk.adapter;

import com.baidu.navisdk.adapter.struct.BNaviInfo;

/* JADX INFO: loaded from: classes2.dex */
public interface IBNLightNaviListener {
    void onArriveDest();

    void onMainRouteChanged();

    void onRemainInfoUpdate(int i10, int i11);

    void onRoadNameUpdate(String str);

    void onStartYawing();

    void updateGuideInfo(BNaviInfo bNaviInfo);
}
