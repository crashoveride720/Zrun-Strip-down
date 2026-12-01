package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public interface IPermissionDelegate {
    Intent getPermissionSettingIntent(Context context, String str);

    boolean isDoNotAskAgainPermission(Activity activity, String str);

    boolean isGrantedPermission(Context context, String str, boolean z10);
}
