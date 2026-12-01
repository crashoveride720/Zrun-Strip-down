package com.jieli.watchtool.tool.upgrade.auto;

/* JADX INFO: loaded from: classes4.dex */
public interface OnUpdateListener {
    public static final int OTA_TYPE_FIRMWARE = 0;
    public static final int OTA_TYPE_RESOURCE = 1;

    void onCancel(int i10, String str);

    void onError(int i10, int i11, String str);

    void onNeedReconnect(int i10, String str, boolean z10);

    void onProgress(int i10, int i11, String str, float f10);

    void onStart(int i10, String str, int i11);

    void onStop(int i10, String str);
}
