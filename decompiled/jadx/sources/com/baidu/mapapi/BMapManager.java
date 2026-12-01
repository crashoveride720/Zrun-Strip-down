package com.baidu.mapapi;

import android.content.Context;
import com.baidu.mapsdkplatform.comapi.BMapManagerInternal;

/* JADX INFO: loaded from: classes2.dex */
public class BMapManager {
    public static void destroy() {
        BMapManagerInternal.getInstance().m17447c();
    }

    public static Context getContext() {
        try {
            return BMapManagerInternal.getInstance().m17448d();
        } catch (IllegalStateException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static void init() {
        try {
            BMapManagerInternal.getInstance().m17449e();
        } catch (IllegalStateException e10) {
            e10.printStackTrace();
        }
    }
}
