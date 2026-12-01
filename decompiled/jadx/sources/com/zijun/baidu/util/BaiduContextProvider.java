package com.zijun.baidu.util;

import android.content.Context;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public final class BaiduContextProvider {
    public static final BaiduContextProvider INSTANCE = new BaiduContextProvider();
    private static Context applicationContext;

    private BaiduContextProvider() {
    }

    public final Context getContext() {
        Context context = applicationContext;
        if (context != null) {
            return context;
        }
        C18248r0.m88772a("BaiduContextProvider not initialized. Call init() with context first.");
        return null;
    }

    public final void init(Context context) {
        context.getClass();
        if (applicationContext == null) {
            applicationContext = context.getApplicationContext();
        }
    }
}
