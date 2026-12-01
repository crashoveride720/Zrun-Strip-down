package com.zijun.baidu.location;

import com.baidu.location.BDLocation;
import com.zijun.baidu.p263ui.navigation.BDLocationListener;
import com.zijun.baidu.p263ui.navigation.BDLocationManager;

/* JADX INFO: loaded from: classes5.dex */
final class BDLocationManagerDelegate implements BaiduLocationManagerDelegate {
    private final BDLocationManager manager;

    public BDLocationManagerDelegate() {
        BDLocationManager bDLocationManager = BDLocationManager.getInstance();
        bDLocationManager.getClass();
        this.manager = bDLocationManager;
    }

    @Override // com.zijun.baidu.location.BaiduLocationManagerDelegate
    public void addListener(BDLocationListener bDLocationListener) {
        bDLocationListener.getClass();
        this.manager.addListener(bDLocationListener);
    }

    @Override // com.zijun.baidu.location.BaiduLocationManagerDelegate
    public BDLocation getLastKnownLocation() {
        return this.manager.getLastKnownLocation();
    }

    @Override // com.zijun.baidu.location.BaiduLocationManagerDelegate
    public void removeListener() {
        this.manager.removeListener();
    }

    @Override // com.zijun.baidu.location.BaiduLocationManagerDelegate
    public void startLoc() {
        this.manager.startLoc();
    }

    @Override // com.zijun.baidu.location.BaiduLocationManagerDelegate
    public void stopLoc() {
        this.manager.stopLoc();
    }
}
