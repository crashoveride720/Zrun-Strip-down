package com.jieli.component.permission;

import android.app.Activity;

/* JADX INFO: loaded from: classes4.dex */
public interface IPermissionActivityCallback {
    void onCreate(Activity activity);

    void onDestroy();

    void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr);

    void onResume();
}
