package com.baidu.navisdk.imageloader.transform;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import com.zijun.voicelib.llm.LlmConfig;
import java.security.MessageDigest;
import p555p8.InterfaceC17419d;
import p677v8.AbstractC19251g;

/* JADX INFO: loaded from: classes2.dex */
public class BorderRoundTransformation extends AbstractC19251g {
    private int mBorderColor;
    private int mBorderWidth;
    private int mCornerPos;
    private int mMargin;
    private int mRadius;

    public BorderRoundTransformation(Context context, int i10, int i11, int i12, int i13, int i14) {
        this.mRadius = i10;
        this.mMargin = i11;
        this.mBorderColor = i13;
        this.mBorderWidth = i12;
        this.mCornerPos = i14;
    }

    private void drawRoundRect(Canvas canvas, Paint paint, float f10, float f11, Paint paint2) {
        float f12 = this.mMargin;
        float f13 = f10 - f12;
        float f14 = f11 - f12;
        float f15 = this.mBorderWidth / 2;
        Path path = new Path();
        float[] fArr = new float[8];
        int i10 = this.mCornerPos;
        for (int i11 = 3; i11 >= 0; i11--) {
            int i12 = i11 * 2;
            int i13 = i12 + 1;
            int i14 = i10 & 1;
            float f16 = LlmConfig.TEMPERATURE_MIN;
            fArr[i13] = i14 > 0 ? this.mRadius : 0.0f;
            if (i14 > 0) {
                f16 = this.mRadius;
            }
            fArr[i12] = f16;
            i10 >>= 1;
        }
        float f17 = this.mMargin + f15;
        path.addRoundRect(new RectF(f17, f17, f13 - f15, f14 - f15), fArr, Path.Direction.CW);
        canvas.drawPath(path, paint);
        canvas.drawPath(path, paint2);
    }

    public String getId() {
        return "RoundedTransformation(radius=" + this.mRadius + ", margin=" + this.mMargin + ", mBorderWidth" + this.mBorderWidth + ", mBorderColor" + this.mBorderColor + "mCornerPos" + this.mCornerPos + ")";
    }

    @Override // p677v8.AbstractC19251g
    public Bitmap transform(InterfaceC17419d interfaceC17419d, Bitmap bitmap, int i10, int i11) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapMo85183d = interfaceC17419d.mo85183d(width, height, config);
        if (bitmapMo85183d == null) {
            bitmapMo85183d = Bitmap.createBitmap(width, height, config);
        }
        Canvas canvas = new Canvas(bitmapMo85183d);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        Paint paint2 = new Paint(1);
        paint2.setColor(this.mBorderColor);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(this.mBorderWidth);
        drawRoundRect(canvas, paint, width, height, paint2);
        return bitmapMo85183d;
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(getId().getBytes());
    }
}
