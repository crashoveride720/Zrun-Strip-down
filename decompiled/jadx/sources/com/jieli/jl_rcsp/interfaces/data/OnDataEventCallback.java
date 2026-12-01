package com.jieli.jl_rcsp.interfaces.data;

import com.jieli.jl_rcsp.model.base.BaseError;

/* JADX INFO: loaded from: classes4.dex */
public interface OnDataEventCallback {
    void onBegin(int i10);

    void onError(BaseError baseError);

    void onProgress(float f10);

    void onStop(int i10, byte[] bArr);
}
