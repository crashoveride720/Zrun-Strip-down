package com.baidu.mapapi.map.track;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public interface TraceAnimationListener {
    void onTraceAnimationFinish();

    void onTraceAnimationUpdate(float f10);

    void onTraceUpdatePosition(LatLng latLng);
}
