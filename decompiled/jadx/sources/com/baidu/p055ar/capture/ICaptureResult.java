package com.baidu.p055ar.capture;

import android.graphics.Bitmap;
import com.baidu.p055ar.face.IFaceResultData;

/* JADX INFO: loaded from: classes.dex */
public interface ICaptureResult {
    IFaceResultData getFaceData();

    Bitmap getOriginPhoto();

    Bitmap getOutputPhoto();

    int getPhotoHeight();

    int getPhotoWidth();

    long getTimestamp();

    void release();
}
