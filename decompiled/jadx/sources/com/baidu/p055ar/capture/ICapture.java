package com.baidu.p055ar.capture;

import android.graphics.Bitmap;
import com.baidu.p055ar.callback.ICallbackWith;

/* JADX INFO: loaded from: classes.dex */
public interface ICapture {
    void capture(ICallbackWith<ICaptureResult> iCallbackWith);

    void sendBase64ImageToLua(String... strArr);

    void sendImageToLua(Bitmap... bitmapArr);

    void setAbilityListener(ICaptureAbilityListener iCaptureAbilityListener);

    void setCaptureCallback(ICallbackWith<ICaptureResult> iCallbackWith);
}
