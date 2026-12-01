package com.baidu.navisdk.adapter.p122sl;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class BNShareLocationManager {
    private static BNShareLocationManager sInstance;

    private BNShareLocationManager() {
    }

    public static BNShareLocationManager getInstance() {
        if (sInstance == null) {
            synchronized (BNShareLocationManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new BNShareLocationManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    public void onCommonMessageCallback(Integer num, Integer num2, Integer num3, Bundle bundle) {
    }
}
