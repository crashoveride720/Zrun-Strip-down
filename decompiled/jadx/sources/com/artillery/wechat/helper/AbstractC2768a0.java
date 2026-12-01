package com.artillery.wechat.helper;

import android.app.ActivityManager;
import com.artillery.wechat.model.QueryQRResult;

/* JADX INFO: renamed from: com.artillery.wechat.helper.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2768a0 {
    /* JADX INFO: renamed from: a */
    public static final long m12016a() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return m12017a(runningAppProcessInfo.importance > 100);
    }

    /* JADX INFO: renamed from: a */
    public static final long m12017a(boolean z10) {
        return z10 ? 3000L : 2000L;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m12018a(QueryQRResult queryQRResult) {
        queryQRResult.getClass();
        Integer code = queryQRResult.getCode();
        return code != null && code.intValue() == 9104;
    }
}
