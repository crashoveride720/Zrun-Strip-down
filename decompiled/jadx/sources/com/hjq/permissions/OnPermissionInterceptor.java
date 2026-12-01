package com.hjq.permissions;

import android.app.Activity;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface OnPermissionInterceptor {
    default void deniedPermissionRequest(Activity activity, List<String> list, List<String> list2, boolean z10, OnPermissionCallback onPermissionCallback) {
        if (onPermissionCallback == null) {
            return;
        }
        onPermissionCallback.onDenied(list2, z10);
    }

    default void dispatchPermissionRequest(Activity activity, List<String> list, PermissionFragmentFactory<?, ?> permissionFragmentFactory, OnPermissionDescription onPermissionDescription, OnPermissionCallback onPermissionCallback) {
        new RequestPermissionLogicPresenter(activity, list, permissionFragmentFactory, this, onPermissionDescription, onPermissionCallback).request();
    }

    default void finishPermissionRequest(Activity activity, List<String> list, boolean z10, OnPermissionCallback onPermissionCallback) {
    }

    default void grantedPermissionRequest(Activity activity, List<String> list, List<String> list2, boolean z10, OnPermissionCallback onPermissionCallback) {
        if (onPermissionCallback == null) {
            return;
        }
        onPermissionCallback.onGranted(list2, z10);
    }

    default void launchPermissionRequest(Activity activity, List<String> list, PermissionFragmentFactory<?, ?> permissionFragmentFactory, OnPermissionDescription onPermissionDescription, OnPermissionCallback onPermissionCallback) {
        dispatchPermissionRequest(activity, list, permissionFragmentFactory, onPermissionDescription, onPermissionCallback);
    }
}
