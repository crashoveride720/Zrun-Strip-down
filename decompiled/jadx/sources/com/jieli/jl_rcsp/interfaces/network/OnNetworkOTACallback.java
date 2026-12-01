package com.jieli.jl_rcsp.interfaces.network;

/* JADX INFO: loaded from: classes4.dex */
public interface OnNetworkOTACallback {
    void onCancel();

    void onError(int i10, String str);

    void onProgress(int i10);

    void onStart();

    void onStop();
}
