package com.hjq.permissions;

/* JADX INFO: loaded from: classes4.dex */
public interface OnPermissionFlowCallback {
    default void onRequestPermissionAnomaly() {
    }

    void onRequestPermissionFinish();

    default void onRequestPermissionNow() {
    }
}
