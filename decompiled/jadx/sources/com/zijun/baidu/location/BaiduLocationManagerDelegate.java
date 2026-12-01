package com.zijun.baidu.location;

import com.baidu.location.BDLocation;
import com.zijun.baidu.p263ui.navigation.BDLocationListener;

/* JADX INFO: loaded from: classes5.dex */
public interface BaiduLocationManagerDelegate {
    void addListener(BDLocationListener bDLocationListener);

    BDLocation getLastKnownLocation();

    void removeListener();

    void startLoc();

    void stopLoc();
}
