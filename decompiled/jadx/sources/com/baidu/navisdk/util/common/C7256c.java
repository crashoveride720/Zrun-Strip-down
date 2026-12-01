package com.baidu.navisdk.util.common;

import android.content.ComponentName;
import android.provider.Settings;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7256c {
    /* JADX INFO: renamed from: a */
    public static boolean m38010a() {
        String packageName = C4665a.m20958c().m20959a().getPackageName();
        String string = Settings.Secure.getString(C4665a.m20958c().m20959a().getContentResolver(), "enabled_notification_listeners");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(SystemInfoUtil.COLON)) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                if (componentNameUnflattenFromString != null && TextUtils.equals(packageName, componentNameUnflattenFromString.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38011b() {
        return true;
    }
}
