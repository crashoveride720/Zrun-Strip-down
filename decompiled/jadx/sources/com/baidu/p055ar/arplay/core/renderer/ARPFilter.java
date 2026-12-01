package com.baidu.p055ar.arplay.core.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.IOException;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes.dex */
public class ARPFilter {
    private static final String TAG = "ARPFilter";
    private SoftReference<Context> softContext = null;

    private native void nativeAdjustFilterWithAssetTextureParam(String str, String str2, Bitmap bitmap);

    private native String nativeAdjustFilterWithCasePathParam(String str);

    private native void nativeAdjustFilterWithFloatArrayParam(String str, String str2, float[] fArr);

    private native void nativeAdjustFilterWithFloatParam(String str, String str2, float f10);

    private native void nativeAdjustFilterWithIntParam(String str, String str2, int i10);

    private native String nativeAdjustFilterWithJsonPathParam(String str);

    private native void nativeAdjustFilterWithStringParam(String str, String str2, String str3);

    private native void nativeDisableCaseLutTexture();

    private native void nativeDisableFilterByAuthCode(int i10);

    private native void nativeSetAuthPic(Bitmap bitmap, float[] fArr);

    private native void nativeSetWatermark(String str, Bitmap bitmap, float[] fArr);

    public String adjustFilterWithCasePathParam(String str) {
        return nativeAdjustFilterWithCasePathParam(str);
    }

    public void adjustFilterWithFloatArrayParam(String str, String str2, float[] fArr, long j10) {
        nativeAdjustFilterWithFloatArrayParam(str, str2, fArr);
    }

    public void adjustFilterWithFloatParam(String str, String str2, float f10, long j10) {
        nativeAdjustFilterWithFloatParam(str, str2, f10);
    }

    public void adjustFilterWithIntParam(String str, String str2, int i10, long j10) {
        nativeAdjustFilterWithIntParam(str, str2, i10);
    }

    public String adjustFilterWithJsonPathParam(String str) {
        return nativeAdjustFilterWithJsonPathParam(str);
    }

    public void adjustFilterWithStringParam(String str, String str2, String str3, long j10) {
        SoftReference<Context> softReference;
        Bitmap bitmapDecodeStream;
        if (!str3.contains("android_asset") || (softReference = this.softContext) == null || softReference.get() == null || this.softContext.get().getAssets() == null) {
            nativeAdjustFilterWithStringParam(str, str2, str3);
            return;
        }
        try {
            bitmapDecodeStream = BitmapFactory.decodeStream(this.softContext.get().getAssets().open(str3.substring(str3.lastIndexOf("android_asset") + 14)));
        } catch (IOException e10) {
            e10.printStackTrace();
            bitmapDecodeStream = null;
        }
        if (bitmapDecodeStream != null) {
            String strConcat = "texture_byte_array";
            String strConcat2 = "texture_height";
            String strConcat3 = "texture_width";
            if (str2.contains(WatchConstant.FAT_FS_ROOT)) {
                String strSubstring = str2.substring(0, str2.lastIndexOf(WatchConstant.FAT_FS_ROOT) + 1);
                strConcat3 = strSubstring.concat("texture_width");
                strConcat2 = strSubstring.concat("texture_height");
                strConcat = strSubstring.concat("texture_byte_array");
            }
            nativeAdjustFilterWithFloatParam(str, strConcat3, bitmapDecodeStream.getWidth());
            nativeAdjustFilterWithFloatParam(str, strConcat2, bitmapDecodeStream.getHeight());
            nativeAdjustFilterWithAssetTextureParam(str, strConcat, bitmapDecodeStream);
            bitmapDecodeStream.recycle();
        }
    }

    public void destroy() {
        SoftReference<Context> softReference = this.softContext;
        if (softReference != null) {
            softReference.clear();
            this.softContext = null;
        }
    }

    public void disableCaseLutTexture() {
        nativeDisableCaseLutTexture();
    }

    public void disableFilterByAuthCode(int i10) {
        nativeDisableFilterByAuthCode(i10);
    }

    public void setAuthPic(Bitmap bitmap, float[] fArr) {
        nativeSetAuthPic(bitmap, fArr);
    }

    public void setContext(SoftReference<Context> softReference) {
        if (softReference != null) {
            this.softContext = softReference;
        }
    }

    public void setWatermark(String str, Bitmap bitmap, float[] fArr) {
        nativeSetWatermark(str, bitmap, fArr);
    }
}
