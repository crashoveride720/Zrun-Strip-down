package com.zijun.baidu.p263ui.navigation;

import android.content.Context;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import p467lq.C15836a;

/* JADX INFO: loaded from: classes5.dex */
public class BDLocationManager {
    private static final String TAG = "BDLocationManager";
    private Context context;
    private boolean isStarted;
    private BDLocationListener listener;
    private BDAbstractLocationListener mBDLocationListener;
    private LocationClient mLocationClient;

    public static class Holder {
        private static BDLocationManager INSTANCE = new BDLocationManager();

        private Holder() {
        }
    }

    private BDLocationManager() {
        this.isStarted = false;
    }

    public static BDLocationManager getInstance() {
        return Holder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleLocationResult(BDLocation bDLocation) {
        if (bDLocation == null) {
            C15836a.m80952d(TAG).mo80959n("定位结果为空", new Object[0]);
            BDLocationListener bDLocationListener = this.listener;
            if (bDLocationListener != null) {
                bDLocationListener.onReceiveLocation(null);
                return;
            }
            return;
        }
        int locType = bDLocation.getLocType();
        C15836a.m80952d(TAG).mo80953a("定位结果: type=%d, lat=%.6f, lng=%.6f, addr=%s", Integer.valueOf(locType), Double.valueOf(bDLocation.getLatitude()), Double.valueOf(bDLocation.getLongitude()), bDLocation.getAddrStr());
        if (locType == 61 || locType == 66 || locType == 161) {
            BDLocationListener bDLocationListener2 = this.listener;
            if (bDLocationListener2 != null) {
                bDLocationListener2.onReceiveLocation(bDLocation);
                return;
            }
            return;
        }
        C15836a.m80952d(TAG).mo80959n("定位失败，错误码: %d", Integer.valueOf(locType));
        BDLocationListener bDLocationListener3 = this.listener;
        if (bDLocationListener3 != null) {
            bDLocationListener3.onReceiveLocation(bDLocation);
        }
    }

    private void initLocation(Context context) {
        this.context = context;
        if (context == null) {
            C15836a.m80952d(TAG).mo80954b("Context为空，无法初始化定位", new Object[0]);
            return;
        }
        try {
            LocationClient.setAgreePrivacy(true);
            this.mLocationClient = new LocationClient(context.getApplicationContext());
            LocationClientOption locationClientOption = new LocationClientOption();
            locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
            locationClientOption.setCoorType("bd09ll");
            locationClientOption.setScanSpan(1000);
            locationClientOption.setOpenGps(true);
            locationClientOption.setIsNeedAddress(true);
            locationClientOption.setIsNeedLocationDescribe(true);
            locationClientOption.setIsNeedAltitude(true);
            locationClientOption.setIsNeedLocationPoiList(false);
            locationClientOption.setNeedNewVersionRgc(true);
            locationClientOption.setEnableSimulateGps(false);
            locationClientOption.setLocationNotify(true);
            locationClientOption.setTimeOut(8000);
            this.mLocationClient.setLocOption(locationClientOption);
            BDAbstractLocationListener bDAbstractLocationListener = new BDAbstractLocationListener() { // from class: com.zijun.baidu.ui.navigation.BDLocationManager.1
                @Override // com.baidu.location.BDAbstractLocationListener
                public void onReceiveLocation(BDLocation bDLocation) {
                    BDLocationManager.this.handleLocationResult(bDLocation);
                }
            };
            this.mBDLocationListener = bDAbstractLocationListener;
            this.mLocationClient.registerLocationListener(bDAbstractLocationListener);
            C15836a.m80952d(TAG).mo80953a("百度定位服务初始化完成", new Object[0]);
        } catch (Exception e10) {
            C15836a.m80952d(TAG).mo80955c(e10, "百度定位服务初始化失败", new Object[0]);
        }
    }

    public void addListener(BDLocationListener bDLocationListener) {
        this.listener = bDLocationListener;
    }

    public void destroy() {
        stopLoc();
        LocationClient locationClient = this.mLocationClient;
        if (locationClient != null) {
            locationClient.unRegisterLocationListener(this.mBDLocationListener);
            this.mLocationClient = null;
        }
        this.listener = null;
        C15836a.m80952d(TAG).mo80953a("百度定位服务已销毁", new Object[0]);
    }

    public BDLocation getLastKnownLocation() {
        LocationClient locationClient = this.mLocationClient;
        if (locationClient != null) {
            return locationClient.getLastKnownLocation();
        }
        return null;
    }

    public void init(Context context) {
        if (this.mLocationClient != null) {
            return;
        }
        if (context == null) {
            C15836a.m80952d(TAG).mo80954b("init: appContext 为空，跳过", new Object[0]);
        } else {
            initLocation(context.getApplicationContext());
        }
    }

    public boolean isStarted() {
        return this.isStarted;
    }

    public void removeListener() {
        this.listener = null;
    }

    public void startLoc() {
        if (this.mLocationClient == null) {
            C15836a.m80952d(TAG).mo80954b("定位客户端未初始化", new Object[0]);
            BDLocationListener bDLocationListener = this.listener;
            if (bDLocationListener != null) {
                bDLocationListener.onReceiveLocation(null);
                return;
            }
            return;
        }
        BDLocation lastKnownLocation = getLastKnownLocation();
        if (lastKnownLocation != null && this.listener != null) {
            double latitude = lastKnownLocation.getLatitude();
            double longitude = lastKnownLocation.getLongitude();
            if (latitude != 0.0d && longitude != 0.0d && latitude >= -90.0d && latitude <= 90.0d && longitude >= -180.0d && longitude <= 180.0d) {
                C15836a.m80952d(TAG).mo80953a("使用缓存位置: lat=%.6f, lng=%.6f", Double.valueOf(latitude), Double.valueOf(longitude));
                this.listener.onReceiveLocation(lastKnownLocation);
            }
        }
        boolean z10 = this.isStarted;
        LocationClient locationClient = this.mLocationClient;
        if (z10) {
            locationClient.requestLocation();
            C15836a.m80952d(TAG).mo80953a("请求立即定位", new Object[0]);
        } else {
            locationClient.start();
            this.isStarted = true;
            C15836a.m80952d(TAG).mo80953a("百度定位服务已启动", new Object[0]);
        }
    }

    public void stopLoc() {
        LocationClient locationClient = this.mLocationClient;
        if (locationClient == null || !this.isStarted) {
            return;
        }
        locationClient.stop();
        this.isStarted = false;
        C15836a.m80952d(TAG).mo80953a("百度定位服务已停止", new Object[0]);
    }
}
