package com.hjq.permissions;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface OnPermissionCallback {
    default void onDenied(List<String> list, boolean z10) {
    }

    void onGranted(List<String> list, boolean z10);
}
