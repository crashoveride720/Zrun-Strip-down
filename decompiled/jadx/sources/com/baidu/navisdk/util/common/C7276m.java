package com.baidu.navisdk.util.common;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.m */
/* JADX INFO: loaded from: classes3.dex */
public class C7276m {
    /* JADX INFO: renamed from: a */
    public static Bitmap m38171a(String str) {
        try {
            return BitmapFactory.decodeFile(str);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}
