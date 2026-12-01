package com.baidu.navisdk.util.cache;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* JADX INFO: renamed from: com.baidu.navisdk.util.cache.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7251b {
    /* JADX INFO: renamed from: a */
    public static Bitmap m37971a(byte[] bArr) {
        try {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m37970a(String str) {
        try {
            return BitmapFactory.decodeFile(str);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}
