package com.zijun.baidu.location;

import com.baidu.location.BDLocation;
import p610rk.C18158g;

/* JADX INFO: loaded from: classes5.dex */
public final class BaiduLocationProviderKt {
    public static final boolean isUsableCachedLocation(BDLocation bDLocation) {
        if (!isValidRealtimeLocation(bDLocation)) {
            return false;
        }
        bDLocation.getClass();
        return (bDLocation.getLatitude() == 0.0d && bDLocation.getLongitude() == 0.0d) ? false : true;
    }

    public static final boolean isValidRealtimeLocation(BDLocation bDLocation) {
        if (bDLocation == null) {
            return false;
        }
        int locType = bDLocation.getLocType();
        if (locType != 61 && locType != 66 && locType != 161) {
            return false;
        }
        double latitude = bDLocation.getLatitude();
        double longitude = bDLocation.getLongitude();
        return -90.0d <= latitude && latitude <= 90.0d && -180.0d <= longitude && longitude <= 180.0d;
    }

    public static final C18158g toLocationResult(BDLocation bDLocation) {
        bDLocation.getClass();
        double latitude = bDLocation.getLatitude();
        double longitude = bDLocation.getLongitude();
        double altitude = bDLocation.hasAltitude() ? bDLocation.getAltitude() : 0.0d;
        String city = bDLocation.getCity();
        if (city == null) {
            city = "";
        }
        String addrStr = bDLocation.getAddrStr();
        return new C18158g(true, latitude, longitude, altitude, city, addrStr == null ? "" : addrStr, 0, null, 192, null);
    }
}
