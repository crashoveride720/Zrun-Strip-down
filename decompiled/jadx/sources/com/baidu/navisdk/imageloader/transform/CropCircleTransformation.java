package com.baidu.navisdk.imageloader.transform;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.security.MessageDigest;
import p555p8.InterfaceC17419d;
import p677v8.AbstractC19251g;

/* JADX INFO: loaded from: classes2.dex */
public class CropCircleTransformation extends AbstractC19251g {
    public String getId() {
        return "CropCircleTransformation()";
    }

    @Override // p677v8.AbstractC19251g
    public Bitmap transform(InterfaceC17419d interfaceC17419d, Bitmap bitmap, int i10, int i11) {
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        int width = (bitmap.getWidth() - iMin) / 2;
        int height = (bitmap.getHeight() - iMin) / 2;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapMo85183d = interfaceC17419d.mo85183d(iMin, iMin, config);
        if (bitmapMo85183d == null) {
            bitmapMo85183d = Bitmap.createBitmap(iMin, iMin, config);
        }
        Canvas canvas = new Canvas(bitmapMo85183d);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        if (width != 0 || height != 0) {
            Matrix matrix = new Matrix();
            matrix.setTranslate(-width, -height);
            bitmapShader.setLocalMatrix(matrix);
        }
        paint.setShader(bitmapShader);
        paint.setAntiAlias(true);
        float f10 = iMin / 2.0f;
        canvas.drawCircle(f10, f10, f10, paint);
        return bitmapMo85183d;
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(getId().getBytes());
    }
}
