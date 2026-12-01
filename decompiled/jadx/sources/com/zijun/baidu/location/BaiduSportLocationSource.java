package com.zijun.baidu.location;

import android.content.Context;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import kotlin.jvm.internal.C15509j;
import p467lq.C15836a;
import p610rk.C18163l;
import p610rk.InterfaceC18154c;
import p610rk.InterfaceC18162k;

/* JADX INFO: loaded from: classes5.dex */
public final class BaiduSportLocationSource implements InterfaceC18154c {
    public static final Companion Companion = new Companion(null);
    private static final int SCAN_SPAN_MS = 1000;
    private static final String TAG = "BaiduSportLocSource";
    private final BaiduSportLocationSource$bdListener$1 bdListener = new BDAbstractLocationListener() { // from class: com.zijun.baidu.location.BaiduSportLocationSource$bdListener$1
        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(BDLocation bDLocation) {
            if (bDLocation == null) {
                return;
            }
            double latitude = bDLocation.getLatitude();
            double longitude = bDLocation.getLongitude();
            if (-90.0d <= latitude && latitude <= 90.0d && -180.0d <= longitude && longitude <= 180.0d && (latitude != 0.0d || longitude != 0.0d)) {
                C18163l c18163l = new C18163l(latitude, longitude, System.currentTimeMillis());
                InterfaceC18162k interfaceC18162k = this.this$0.listener;
                if (interfaceC18162k != null) {
                    interfaceC18162k.mo1606a(c18163l, bDLocation.getRadius(), bDLocation.hasSpeed() ? bDLocation.getSpeed() : -1.0f, bDLocation.getSatelliteNumber());
                    return;
                }
                return;
            }
            C15836a.f84054a.m80962q("BaiduSportLocSource").mo80959n("无效定位结果，locType=" + bDLocation.getLocType(), new Object[0]);
            InterfaceC18162k interfaceC18162k2 = this.this$0.listener;
            if (interfaceC18162k2 != null) {
                interfaceC18162k2.onError(bDLocation.getLocType(), "百度定位失败，locType=" + bDLocation.getLocType());
            }
        }
    };
    private LocationClient client;
    private InterfaceC18162k listener;

    public boolean isAvailable() {
        return true;
    }

    @Override // p610rk.InterfaceC18154c
    public void start(Context context, InterfaceC18162k interfaceC18162k) {
        context.getClass();
        interfaceC18162k.getClass();
        stop();
        this.listener = interfaceC18162k;
        try {
            LocationClient locationClient = new LocationClient(context.getApplicationContext());
            locationClient.registerLocationListener(this.bdListener);
            LocationClientOption locationClientOption = new LocationClientOption();
            locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
            locationClientOption.setCoorType("bd09ll");
            locationClientOption.setScanSpan(1000);
            locationClientOption.setOpenGnss(true);
            locationClientOption.setIsNeedAddress(false);
            locationClientOption.setNeedDeviceDirect(false);
            locationClientOption.setEnableSimulateGps(false);
            locationClient.setLocOption(locationClientOption);
            locationClient.start();
            this.client = locationClient;
            C15836a.f84054a.m80962q(TAG).mo80953a("百度连续定位已启动", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "启动百度连续定位失败", new Object[0]);
            interfaceC18162k.onError(-1, "启动百度定位失败: " + e10.getMessage());
        }
    }

    @Override // p610rk.InterfaceC18154c
    public void stop() {
        try {
            LocationClient locationClient = this.client;
            if (locationClient != null) {
                locationClient.unRegisterLocationListener(this.bdListener);
            }
            LocationClient locationClient2 = this.client;
            if (locationClient2 != null) {
                locationClient2.stop();
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "停止百度连续定位异常", new Object[0]);
        }
        this.client = null;
        this.listener = null;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }
}
