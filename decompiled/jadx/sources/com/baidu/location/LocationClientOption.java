package com.baidu.location;

import android.text.TextUtils;
import com.baidu.p055ar.C2968b0;
import com.baidu.p055ar.C3091e0;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.umeng.analytics.pro.C11843d0;

/* JADX INFO: loaded from: classes2.dex */
public final class LocationClientOption {
    public static final int FUZZY_MODE = 4;
    public static final int GPS_FIRST = 1;
    public static final int GPS_ONLY = 2;
    public static final int LOC_SENSITIVITY_HIGHT = 1;
    public static final int LOC_SENSITIVITY_LOW = 3;
    public static final int LOC_SENSITIVITY_MIDDLE = 2;
    public static final int MIN_AUTO_NOTIFY_INTERVAL = 10000;
    public static final int MIN_SCAN_SPAN = 1000;
    public static final int NETWORK_FIRST = 3;

    /* JADX INFO: renamed from: a */
    protected LocationMode f16677a;
    public String addrType;
    public float autoNotifyLocSensitivity;
    public int autoNotifyMaxInterval;
    public int autoNotifyMinDistance;
    public int autoNotifyMinTimeInterval;
    public String coorType;
    public boolean disableLocCache;
    public boolean enableSimulateGps;
    public FirstLocType firstLocType;
    public boolean isEnableBeidouMode;
    public boolean isIgnoreCacheException;
    public boolean isIgnoreKillProcess;
    public boolean isNeedAltitude;
    public boolean isNeedAptag;
    public boolean isNeedAptagd;
    public boolean isNeedNewVersionRgc;
    public boolean isNeedPoiRegion;
    public boolean isNeedRegular;
    public boolean isOnceLocation;
    public int locLegalStatus;
    public boolean location_change_notify;
    public boolean mIsNeedDeviceDirect;
    public String mPassword;
    public String mProxyHost;
    public int mProxyPort;
    public String mUsername;
    public boolean openGps;
    public int priority;
    public String prodName;
    public int scanSpan;
    public String serviceName;
    public int timeOut;
    public int wifiCacheTimeOut;

    /* JADX INFO: renamed from: com.baidu.location.LocationClientOption$1 */
    public static /* synthetic */ class C36411 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f16678a;

        static {
            int[] iArr = new int[LocationMode.values().length];
            f16678a = iArr;
            try {
                iArr[LocationMode.Hight_Accuracy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16678a[LocationMode.Battery_Saving.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16678a[LocationMode.Device_Sensors.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16678a[LocationMode.Fuzzy_Locating.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum BDLocationPurpose {
        SignIn,
        Sport,
        Transport
    }

    public enum FirstLocType {
        SPEED_IN_FIRST_LOC,
        ACCURACY_IN_FIRST_LOC
    }

    public enum LocationMode {
        Hight_Accuracy,
        Battery_Saving,
        Device_Sensors,
        Fuzzy_Locating
    }

    public LocationClientOption(LocationClientOption locationClientOption) {
        this.coorType = "gcj02";
        this.addrType = "noaddr";
        this.openGps = false;
        this.scanSpan = 0;
        this.timeOut = ErrorCode.MSP_ERROR_HTTP_BASE;
        this.prodName = "SDK6.0";
        this.priority = 1;
        this.location_change_notify = false;
        this.disableLocCache = true;
        this.enableSimulateGps = false;
        this.serviceName = "com.baidu.location.service_v2.9";
        this.isIgnoreCacheException = true;
        this.isIgnoreKillProcess = true;
        this.mIsNeedDeviceDirect = false;
        this.isNeedAptag = false;
        this.isNeedAptagd = false;
        this.isNeedPoiRegion = false;
        this.isNeedRegular = false;
        this.isNeedAltitude = false;
        this.isNeedNewVersionRgc = true;
        this.isOnceLocation = false;
        this.autoNotifyMaxInterval = 0;
        this.autoNotifyLocSensitivity = 0.5f;
        this.autoNotifyMinTimeInterval = 0;
        this.autoNotifyMinDistance = 0;
        this.wifiCacheTimeOut = Integer.MAX_VALUE;
        this.locLegalStatus = 1;
        this.isEnableBeidouMode = false;
        this.firstLocType = FirstLocType.SPEED_IN_FIRST_LOC;
        this.mProxyHost = null;
        this.mProxyPort = -1;
        this.mUsername = null;
        this.mPassword = null;
        this.coorType = locationClientOption.coorType;
        this.addrType = locationClientOption.addrType;
        this.openGps = locationClientOption.openGps;
        this.scanSpan = locationClientOption.scanSpan;
        this.timeOut = locationClientOption.timeOut;
        this.prodName = locationClientOption.prodName;
        this.priority = locationClientOption.priority;
        this.location_change_notify = locationClientOption.location_change_notify;
        this.serviceName = locationClientOption.serviceName;
        this.disableLocCache = locationClientOption.disableLocCache;
        this.isIgnoreCacheException = locationClientOption.isIgnoreCacheException;
        this.isIgnoreKillProcess = locationClientOption.isIgnoreKillProcess;
        this.enableSimulateGps = locationClientOption.enableSimulateGps;
        this.f16677a = locationClientOption.f16677a;
        this.isNeedAptag = locationClientOption.isNeedAptag;
        this.isNeedAptagd = locationClientOption.isNeedAptagd;
        this.isNeedPoiRegion = locationClientOption.isNeedPoiRegion;
        this.isNeedRegular = locationClientOption.isNeedRegular;
        this.mIsNeedDeviceDirect = locationClientOption.mIsNeedDeviceDirect;
        this.isNeedAltitude = locationClientOption.isNeedAltitude;
        this.autoNotifyMaxInterval = locationClientOption.autoNotifyMaxInterval;
        this.autoNotifyLocSensitivity = locationClientOption.autoNotifyLocSensitivity;
        this.autoNotifyMinTimeInterval = locationClientOption.autoNotifyMinTimeInterval;
        this.autoNotifyMinDistance = locationClientOption.autoNotifyMinDistance;
        this.wifiCacheTimeOut = locationClientOption.wifiCacheTimeOut;
        this.isNeedNewVersionRgc = locationClientOption.isNeedNewVersionRgc;
        this.isOnceLocation = locationClientOption.isOnceLocation;
        this.locLegalStatus = locationClientOption.locLegalStatus;
        this.isEnableBeidouMode = locationClientOption.isEnableBeidouMode;
        this.firstLocType = locationClientOption.firstLocType;
        this.mProxyHost = locationClientOption.mProxyHost;
        this.mProxyPort = locationClientOption.mProxyPort;
        this.mUsername = locationClientOption.mUsername;
        this.mPassword = locationClientOption.mPassword;
    }

    public void SetIgnoreCacheException(boolean z10) {
        this.isIgnoreCacheException = z10;
    }

    /* JADX INFO: renamed from: a */
    public int m15734a() {
        return this.autoNotifyMaxInterval;
    }

    /* JADX INFO: renamed from: b */
    public float m15735b() {
        return this.autoNotifyLocSensitivity;
    }

    @Deprecated
    public void disableCache(boolean z10) {
        this.disableLocCache = z10;
    }

    public String getAddrType() {
        return this.addrType;
    }

    public int getAutoNotifyMinDistance() {
        return this.autoNotifyMinDistance;
    }

    public int getAutoNotifyMinTimeInterval() {
        return this.autoNotifyMinTimeInterval;
    }

    public String getCoorType() {
        return this.coorType;
    }

    public LocationMode getLocationMode() {
        return this.f16677a;
    }

    public int getPriority() {
        return this.priority;
    }

    public String getProdName() {
        return this.prodName;
    }

    public int getScanSpan() {
        return this.scanSpan;
    }

    @Deprecated
    public String getServiceName() {
        return this.serviceName;
    }

    @Deprecated
    public int getTimeOut() {
        return this.timeOut;
    }

    @Deprecated
    public boolean isDisableCache() {
        return this.disableLocCache;
    }

    public boolean isLocationNotify() {
        return this.location_change_notify;
    }

    public boolean isOnceLocation() {
        return this.isOnceLocation;
    }

    public boolean isOpenGnss() {
        return this.openGps;
    }

    @Deprecated
    public boolean isOpenGps() {
        return this.openGps;
    }

    public boolean optionEquals(LocationClientOption locationClientOption) {
        return this.coorType.equals(locationClientOption.coorType) && this.addrType.equals(locationClientOption.addrType) && this.openGps == locationClientOption.openGps && this.scanSpan == locationClientOption.scanSpan && this.timeOut == locationClientOption.timeOut && this.prodName.equals(locationClientOption.prodName) && this.location_change_notify == locationClientOption.location_change_notify && this.priority == locationClientOption.priority && this.disableLocCache == locationClientOption.disableLocCache && this.isIgnoreCacheException == locationClientOption.isIgnoreCacheException && this.isNeedNewVersionRgc == locationClientOption.isNeedNewVersionRgc && this.isIgnoreKillProcess == locationClientOption.isIgnoreKillProcess && this.isNeedAptag == locationClientOption.isNeedAptag && this.isNeedAptagd == locationClientOption.isNeedAptagd && this.isNeedPoiRegion == locationClientOption.isNeedPoiRegion && this.isNeedRegular == locationClientOption.isNeedRegular && this.mIsNeedDeviceDirect == locationClientOption.mIsNeedDeviceDirect && this.autoNotifyMaxInterval == locationClientOption.autoNotifyMaxInterval && this.autoNotifyLocSensitivity == locationClientOption.autoNotifyLocSensitivity && this.autoNotifyMinTimeInterval == locationClientOption.autoNotifyMinTimeInterval && this.autoNotifyMinDistance == locationClientOption.autoNotifyMinDistance && this.wifiCacheTimeOut == locationClientOption.wifiCacheTimeOut && this.isOnceLocation == locationClientOption.isOnceLocation && this.locLegalStatus == locationClientOption.locLegalStatus && this.isEnableBeidouMode == locationClientOption.isEnableBeidouMode && this.isNeedAltitude == locationClientOption.isNeedAltitude && this.f16677a == locationClientOption.f16677a && this.enableSimulateGps == locationClientOption.enableSimulateGps && this.firstLocType == locationClientOption.firstLocType;
    }

    @Deprecated
    public void setAddrType(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setIsNeedAddress("all".equals(str));
    }

    public void setCoorType(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.equals("gcj02") || lowerCase.equals("bd09") || lowerCase.equals("bd09ll")) {
            this.coorType = lowerCase;
        }
    }

    public void setEnableSimulateGnss(boolean z10) {
        this.enableSimulateGps = z10;
    }

    @Deprecated
    public void setEnableSimulateGps(boolean z10) {
        this.enableSimulateGps = z10;
    }

    public void setFirstLocType(FirstLocType firstLocType) {
        this.firstLocType = firstLocType;
    }

    public void setHttpProxyUsernameAndPassword(String str, String str2) {
        this.mUsername = str;
        this.mPassword = str2;
    }

    public void setIgnoreKillProcess(boolean z10) {
        this.isIgnoreKillProcess = z10;
    }

    public void setIsEnableBeidouMode(boolean z10) {
        this.isEnableBeidouMode = z10;
    }

    public void setIsNeedAddress(boolean z10) {
        this.addrType = z10 ? "all" : "noaddr";
    }

    public void setIsNeedAltitude(boolean z10) {
        this.isNeedAltitude = z10;
    }

    public void setIsNeedLocationDescribe(boolean z10) {
        this.isNeedAptag = z10;
    }

    public void setIsNeedLocationPoiList(boolean z10) {
        this.isNeedAptagd = z10;
    }

    public void setLocStatus(boolean z10) {
        int i10;
        if (z10) {
            i10 = 1;
        } else {
            i10 = !z10 ? -2 : 0;
        }
        this.locLegalStatus = i10;
    }

    public void setLocationMode(LocationMode locationMode) {
        int i10 = C36411.f16678a[locationMode.ordinal()];
        if (i10 == 1) {
            this.openGps = true;
            this.priority = 1;
        } else if (i10 == 2) {
            this.openGps = false;
            this.priority = 3;
        } else if (i10 == 3) {
            this.priority = 2;
            this.openGps = true;
        } else if (i10 != 4) {
            C2968b0.m13077a("Illegal this mode : ", locationMode);
            return;
        } else {
            this.priority = 4;
            this.openGps = false;
        }
        this.f16677a = locationMode;
    }

    public void setLocationNotify(boolean z10) {
        this.location_change_notify = z10;
    }

    public void setLocationPurpose(BDLocationPurpose bDLocationPurpose) {
        if (bDLocationPurpose != null) {
            if (bDLocationPurpose == BDLocationPurpose.SignIn) {
                setLocationMode(LocationMode.Hight_Accuracy);
                setLocationNotify(false);
                setScanSpan(0);
                setNeedNewVersionRgc(true);
                setIsNeedAddress(true);
                setIsNeedLocationPoiList(true);
                setIsNeedAltitude(true);
                setIsNeedLocationDescribe(true);
                setWifiCacheTimeOut(10000);
                return;
            }
            if (bDLocationPurpose == BDLocationPurpose.Sport) {
                setLocationMode(LocationMode.Hight_Accuracy);
                setLocationNotify(true);
                setScanSpan(3000);
                setNeedNewVersionRgc(true);
                setIsNeedAddress(true);
                setIsNeedLocationPoiList(false);
                setIsNeedAltitude(true);
                setIsNeedLocationDescribe(false);
                setWifiCacheTimeOut(1000);
                return;
            }
            if (bDLocationPurpose == BDLocationPurpose.Transport) {
                setLocationMode(LocationMode.Hight_Accuracy);
                setLocationNotify(true);
                setScanSpan(1000);
                setNeedNewVersionRgc(true);
                setIsNeedAddress(true);
                setIsNeedLocationPoiList(false);
                setIsNeedAltitude(true);
                setIsNeedLocationDescribe(false);
                setWifiCacheTimeOut(1000);
            }
        }
    }

    public void setNeedDeviceDirect(boolean z10) {
        this.mIsNeedDeviceDirect = z10;
    }

    public void setNeedNewVersionRgc(boolean z10) {
        this.isNeedNewVersionRgc = z10;
    }

    public void setOnceLocation(boolean z10) {
        this.isOnceLocation = z10;
    }

    public void setOpenAutoNotifyMode(int i10, int i11, int i12) {
        float f10;
        int i13 = i10 > 180000 ? i10 + 1000 : 180000;
        if (i13 < 10000) {
            C11843d0.m64994a("Illegal this maxLocInterval : ", i13, " , maxLocInterval must >= 10000");
            return;
        }
        if (i12 == 1) {
            f10 = 0.5f;
        } else if (i12 == 2) {
            f10 = 0.3f;
        } else {
            if (i12 != 3) {
                C3091e0.m13616a("Illegal this locSensitivity : ", i12);
                return;
            }
            f10 = 0.1f;
        }
        this.autoNotifyLocSensitivity = f10;
        this.autoNotifyMaxInterval = i13;
        this.autoNotifyMinTimeInterval = i10;
        this.autoNotifyMinDistance = i11;
    }

    public void setOpenGnss(boolean z10) {
        this.openGps = z10;
    }

    @Deprecated
    public void setOpenGps(boolean z10) {
        this.openGps = z10;
    }

    @Deprecated
    public void setPriority(int i10) {
        if (i10 == 1 || i10 == 3) {
            this.priority = i10;
        }
    }

    public void setProdName(String str) {
        if (str.length() > 64) {
            str = str.substring(0, 64);
        }
        this.prodName = str;
    }

    public void setProxy(String str, int i10) {
        this.mProxyHost = str;
        this.mProxyPort = i10;
    }

    public void setScanSpan(int i10) {
        if (i10 >= 0) {
            this.scanSpan = i10;
        }
    }

    @Deprecated
    public void setSema(boolean z10, boolean z11, boolean z12) {
        this.isNeedAptag = z10;
        this.isNeedPoiRegion = z11;
        this.isNeedRegular = z12;
    }

    @Deprecated
    public void setServiceName(String str) {
        this.serviceName = str;
    }

    @Deprecated
    public void setTimeOut(int i10) {
        this.timeOut = i10;
    }

    public void setWifiCacheTimeOut(int i10) {
        if (i10 >= 10000) {
            this.wifiCacheTimeOut = i10;
        }
    }

    public void setOpenAutoNotifyMode() {
        setOpenAutoNotifyMode(0, 0, 1);
    }

    public LocationClientOption() {
        this.coorType = "gcj02";
        this.addrType = "noaddr";
        this.openGps = false;
        this.scanSpan = 0;
        this.timeOut = ErrorCode.MSP_ERROR_HTTP_BASE;
        this.prodName = "SDK6.0";
        this.priority = 1;
        this.location_change_notify = false;
        this.disableLocCache = true;
        this.enableSimulateGps = false;
        this.serviceName = "com.baidu.location.service_v2.9";
        this.isIgnoreCacheException = true;
        this.isIgnoreKillProcess = true;
        this.mIsNeedDeviceDirect = false;
        this.isNeedAptag = false;
        this.isNeedAptagd = false;
        this.isNeedPoiRegion = false;
        this.isNeedRegular = false;
        this.isNeedAltitude = false;
        this.isNeedNewVersionRgc = true;
        this.isOnceLocation = false;
        this.autoNotifyMaxInterval = 0;
        this.autoNotifyLocSensitivity = 0.5f;
        this.autoNotifyMinTimeInterval = 0;
        this.autoNotifyMinDistance = 0;
        this.wifiCacheTimeOut = Integer.MAX_VALUE;
        this.locLegalStatus = 1;
        this.isEnableBeidouMode = false;
        this.firstLocType = FirstLocType.SPEED_IN_FIRST_LOC;
        this.mProxyHost = null;
        this.mProxyPort = -1;
        this.mUsername = null;
        this.mPassword = null;
    }
}
