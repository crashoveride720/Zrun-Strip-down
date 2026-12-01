package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes2.dex */
interface IBackgroundDrawLayer {
    void onCreate();

    void onDestroy();

    void onDraw(BackgroundDrawMapView.CanvasProxy canvasProxy);

    void onSizeChanged(int i10, int i11);

    void onUpdated();
}
