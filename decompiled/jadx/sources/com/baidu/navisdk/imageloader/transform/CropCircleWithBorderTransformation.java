package com.baidu.navisdk.imageloader.transform;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import java.security.MessageDigest;
import p555p8.InterfaceC17419d;
import p677v8.AbstractC19251g;

/* JADX INFO: loaded from: classes2.dex */
public class CropCircleWithBorderTransformation extends AbstractC19251g {

    /* JADX INFO: renamed from: ID */
    private static final String f22756ID = "CropCircleWithBorderTransformation1";
    private static final int VERSION = 1;
    private int borderColor;
    private Paint mBorderPaint;
    private float mBorderWidth;

    public CropCircleWithBorderTransformation(Context context, int i10, int i11) {
        this.mBorderWidth = Resources.getSystem().getDisplayMetrics().density * i10;
        Paint paint = new Paint();
        this.mBorderPaint = paint;
        paint.setDither(true);
        this.mBorderPaint.setAntiAlias(true);
        this.mBorderPaint.setColor(i11);
        this.mBorderPaint.setStyle(Paint.Style.STROKE);
        this.mBorderPaint.setStrokeWidth(this.mBorderWidth);
        this.borderColor = i11;
    }

    private Bitmap circleCrop(InterfaceC17419d interfaceC17419d, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) - (this.mBorderWidth / 2.0f));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapMo85183d = interfaceC17419d.mo85183d(iMin, iMin, config);
        if (bitmapMo85183d == null) {
            bitmapMo85183d = Bitmap.createBitmap(iMin, iMin, config);
        }
        Canvas canvas = new Canvas(bitmapMo85183d);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        float f10 = iMin / 2.0f;
        canvas.drawCircle(f10, f10, f10, paint);
        Paint paint2 = this.mBorderPaint;
        if (paint2 != null) {
            canvas.drawCircle(f10, f10, f10 - (this.mBorderWidth / 2.0f), paint2);
        }
        return bitmapMo85183d;
    }

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        if (!(obj instanceof CropCircleWithBorderTransformation)) {
            return false;
        }
        CropCircleWithBorderTransformation cropCircleWithBorderTransformation = (CropCircleWithBorderTransformation) obj;
        return cropCircleWithBorderTransformation.mBorderWidth == this.mBorderWidth && cropCircleWithBorderTransformation.borderColor == this.borderColor;
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        return (int) (230345622 + (this.mBorderWidth * 100.0f) + this.borderColor + 10.0f);
    }

    @Override // p677v8.AbstractC19251g
    public Bitmap transform(InterfaceC17419d interfaceC17419d, Bitmap bitmap, int i10, int i11) {
        return circleCrop(interfaceC17419d, bitmap);
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f22756ID.getBytes());
    }
}
