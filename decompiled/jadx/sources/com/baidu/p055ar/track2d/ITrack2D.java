package com.baidu.p055ar.track2d;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public interface ITrack2D {
    Bitmap getTargetBitmap();

    void haltTrack();

    void resumeTrack();

    void setStateChangedListener(ITrack2DStateChangedListener iTrack2DStateChangedListener);
}
