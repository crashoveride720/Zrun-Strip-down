package com.baidu.navisdk.adapter.p122sl;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class BNCarPoolManager {
    private static BNCarPoolManager sInstance;

    private BNCarPoolManager() {
    }

    public static BNCarPoolManager getInstance() {
        if (sInstance == null) {
            synchronized (BNCarPoolManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new BNCarPoolManager();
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
