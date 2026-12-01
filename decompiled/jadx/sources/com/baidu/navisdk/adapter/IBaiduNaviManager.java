package com.baidu.navisdk.adapter;

import android.content.Context;
import com.baidu.navisdk.adapter.struct.BNLocationData;
import com.baidu.navisdk.adapter.struct.BNaviInitConfig;

/* JADX INFO: loaded from: classes2.dex */
public interface IBaiduNaviManager {

    public interface INaviInitListener {
        void initFailed(int i10);

        void initStart();

        void initSuccess();

        void onAuthResult(int i10, String str);
    }

    public interface LocationLostListener {
        void locationLost(boolean z10);
    }

    void enableOutLog(boolean z10);

    void externalLocation(boolean z10);

    String getCUID();

    String getSDKVersion();

    void init(Context context, BNaviInitConfig bNaviInitConfig);

    void initSensor();

    boolean isInited();

    void loadAuth(String str, String str2, IBNLicenseListener iBNLicenseListener);

    void removeLocLostListener(LocationLostListener locationLostListener);

    void setGpsLoseLocationData(BNLocationData bNLocationData);

    void setGpsNeverClose(boolean z10);

    void setLocLostListener(LocationLostListener locationLostListener);

    void setVdrEnable(boolean z10);

    void startLocationMonitor();

    void stopLocationMonitor();

    void unInitSensor();
}
