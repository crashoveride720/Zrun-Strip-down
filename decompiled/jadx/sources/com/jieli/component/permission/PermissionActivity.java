package com.jieli.component.permission;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public class PermissionActivity extends Activity {
    private static final String TAG = "PermissionActivity";
    private static IPermissionActivityCallback mCallback;

    public static void goToPermissionActivity(Context context, IPermissionActivityCallback iPermissionActivityCallback) {
        mCallback = iPermissionActivityCallback;
        Intent intent = new Intent(context, (Class<?>) PermissionActivity.class);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IPermissionActivityCallback iPermissionActivityCallback = mCallback;
        if (iPermissionActivityCallback != null) {
            iPermissionActivityCallback.onCreate(this);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        IPermissionActivityCallback iPermissionActivityCallback = mCallback;
        if (iPermissionActivityCallback != null) {
            iPermissionActivityCallback.onDestroy();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        IPermissionActivityCallback iPermissionActivityCallback = mCallback;
        if (iPermissionActivityCallback != null) {
            iPermissionActivityCallback.onRequestPermissionsResult(i10, strArr, iArr);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        IPermissionActivityCallback iPermissionActivityCallback = mCallback;
        if (iPermissionActivityCallback != null) {
            iPermissionActivityCallback.onResume();
        }
    }
}
