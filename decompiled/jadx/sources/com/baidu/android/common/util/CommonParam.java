package com.baidu.android.common.util;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class CommonParam {
    private static final boolean DEBUG = false;
    private static final String TAG = "CommonParam";

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f13676a = 0;

    @Deprecated
    public static String getCUID(Context context) {
        return DeviceId.getCUID(context);
    }
}
