package com.baidu.nplatform.comapi.map;

import android.graphics.Bitmap;
import android.view.ViewParent;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.i */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7544i {

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.i$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo36049a(InterfaceC7544i interfaceC7544i);
    }

    void awakeDrawWaitEvent();

    ViewParent getParent();

    int getVisibility();

    Bitmap getWindowBitmap();

    void setDetachWindowListener(a aVar);
}
