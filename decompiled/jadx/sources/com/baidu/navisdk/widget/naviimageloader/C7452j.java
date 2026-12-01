package com.baidu.navisdk.widget.naviimageloader;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* JADX INFO: renamed from: com.baidu.navisdk.widget.naviimageloader.j */
/* JADX INFO: loaded from: classes3.dex */
public class C7452j {
    /* JADX INFO: renamed from: a */
    public static Bitmap m39221a(String str) {
        try {
            return BitmapFactory.decodeFile(str);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}
