package com.umeng.pagesdk;

import android.content.Context;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.ProcessUtil;

/* JADX INFO: renamed from: com.umeng.pagesdk.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C12027e {
    /* JADX INFO: renamed from: a */
    public static boolean m66050a(Context context) {
        try {
            String currentProcessName = ProcessUtil.getCurrentProcessName();
            String packageName = context.getApplicationContext().getPackageName();
            return (TextUtils.isEmpty(currentProcessName) || TextUtils.isEmpty(packageName) || !currentProcessName.equals(packageName)) ? false : true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }
}
