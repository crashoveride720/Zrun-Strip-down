package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.zijun.voicelib.llm.LlmConfig;
import java.security.MessageDigest;
import p555p8.InterfaceC17419d;
import p677v8.AbstractC19251g;

/* JADX INFO: loaded from: classes3.dex */
public class GlideRoundTransform extends AbstractC19251g {
    private float mRadius;

    public GlideRoundTransform(Context context, int i10) {
        this.mRadius = LlmConfig.TEMPERATURE_MIN;
        this.mRadius = Resources.getSystem().getDisplayMetrics().density * i10;
    }

    private Bitmap roundCrop(InterfaceC17419d interfaceC17419d, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapMo85183d = interfaceC17419d.mo85183d(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapMo85183d);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, bitmap.getWidth(), bitmap.getHeight());
        float f10 = this.mRadius;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        return bitmapMo85183d;
    }

    public String getId() {
        return GlideRoundTransform.class.getName() + Math.round(this.mRadius);
    }

    public GlideRoundTransform setRadius(float f10) {
        this.mRadius = f10;
        return this;
    }

    @Override // p677v8.AbstractC19251g
    public Bitmap transform(InterfaceC17419d interfaceC17419d, Bitmap bitmap, int i10, int i11) {
        return roundCrop(interfaceC17419d, bitmap);
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
    }

    public GlideRoundTransform(Context context) {
        this(context, 4);
    }
}
