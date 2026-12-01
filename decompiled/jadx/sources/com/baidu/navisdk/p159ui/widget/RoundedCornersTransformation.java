package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import java.security.MessageDigest;
import p477m8.InterfaceC15931m;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17419d;
import p677v8.C19250f;

/* JADX INFO: loaded from: classes3.dex */
public class RoundedCornersTransformation implements InterfaceC15931m<Bitmap> {
    private InterfaceC17419d mBitmapPool;
    private CornerType mCornerType;
    private int mDiameter;
    private int mMargin;
    private int mRadius;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.widget.RoundedCornersTransformation$1 */
    public static /* synthetic */ class C71421 {

        /* JADX INFO: renamed from: $SwitchMap$com$baidu$navisdk$ui$widget$RoundedCornersTransformation$CornerType */
        static final /* synthetic */ int[] f34602x7afe5fed;

        static {
            int[] iArr = new int[CornerType.values().length];
            f34602x7afe5fed = iArr;
            try {
                iArr[CornerType.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34602x7afe5fed[CornerType.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34602x7afe5fed[CornerType.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34602x7afe5fed[CornerType.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34602x7afe5fed[CornerType.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34602x7afe5fed[CornerType.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34602x7afe5fed[CornerType.LEFT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f34602x7afe5fed[CornerType.RIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f34602x7afe5fed[CornerType.OTHER_TOP_LEFT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f34602x7afe5fed[CornerType.OTHER_TOP_RIGHT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f34602x7afe5fed[CornerType.OTHER_BOTTOM_LEFT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f34602x7afe5fed[CornerType.OTHER_BOTTOM_RIGHT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f34602x7afe5fed[CornerType.DIAGONAL_FROM_TOP_LEFT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f34602x7afe5fed[CornerType.DIAGONAL_FROM_TOP_RIGHT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public enum CornerType {
        ALL,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT,
        OTHER_TOP_LEFT,
        OTHER_TOP_RIGHT,
        OTHER_BOTTOM_LEFT,
        OTHER_BOTTOM_RIGHT,
        DIAGONAL_FROM_TOP_LEFT,
        DIAGONAL_FROM_TOP_RIGHT
    }

    public RoundedCornersTransformation(InterfaceC17419d interfaceC17419d, int i10, int i11, CornerType cornerType) {
        this.mBitmapPool = interfaceC17419d;
        this.mRadius = i10;
        this.mDiameter = i10 * 2;
        this.mMargin = i11;
        this.mCornerType = cornerType;
    }

    private void drawBottomLeftRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.mMargin;
        int i11 = this.mDiameter;
        RectF rectF = new RectF(i10, f11 - i11, i10 + i11, f11);
        float f12 = this.mRadius;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        int i12 = this.mMargin;
        float f13 = i12;
        canvas.drawRect(new RectF(f13, f13, i12 + this.mDiameter, f11 - this.mRadius), paint);
        int i13 = this.mMargin;
        canvas.drawRect(new RectF(this.mRadius + i13, i13, f10, f11), paint);
    }

    private void drawBottomRightRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        float f12 = this.mDiameter;
        RectF rectF = new RectF(f10 - f12, f11 - f12, f10, f11);
        float f13 = this.mRadius;
        canvas.drawRoundRect(rectF, f13, f13, paint);
        float f14 = this.mMargin;
        canvas.drawRect(new RectF(f14, f14, f10 - this.mRadius, f11), paint);
        float f15 = this.mRadius;
        canvas.drawRect(new RectF(f10 - f15, this.mMargin, f10, f11 - f15), paint);
    }

    private void drawBottomRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        RectF rectF = new RectF(this.mMargin, f11 - this.mDiameter, f10, f11);
        float f12 = this.mRadius;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        float f13 = this.mMargin;
        canvas.drawRect(new RectF(f13, f13, f10, f11 - this.mRadius), paint);
    }

    private void drawDiagonalFromTopLeftRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.mMargin;
        float f12 = i10;
        float f13 = i10 + this.mDiameter;
        RectF rectF = new RectF(f12, f12, f13, f13);
        float f14 = this.mRadius;
        canvas.drawRoundRect(rectF, f14, f14, paint);
        float f15 = this.mDiameter;
        RectF rectF2 = new RectF(f10 - f15, f11 - f15, f10, f11);
        float f16 = this.mRadius;
        canvas.drawRoundRect(rectF2, f16, f16, paint);
        int i11 = this.mMargin;
        canvas.drawRect(new RectF(i11, i11 + this.mRadius, f10 - this.mDiameter, f11), paint);
        int i12 = this.mMargin;
        canvas.drawRect(new RectF(this.mDiameter + i12, i12, f10, f11 - this.mRadius), paint);
    }

    private void drawDiagonalFromTopRightRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.mDiameter;
        int i11 = this.mMargin;
        RectF rectF = new RectF(f10 - i10, i11, f10, i11 + i10);
        float f12 = this.mRadius;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        int i12 = this.mMargin;
        int i13 = this.mDiameter;
        RectF rectF2 = new RectF(i12, f11 - i13, i12 + i13, f11);
        float f13 = this.mRadius;
        canvas.drawRoundRect(rectF2, f13, f13, paint);
        float f14 = this.mMargin;
        float f15 = this.mRadius;
        canvas.drawRect(new RectF(f14, f14, f10 - f15, f11 - f15), paint);
        float f16 = this.mMargin + this.mRadius;
        canvas.drawRect(new RectF(f16, f16, f10, f11), paint);
    }

    private void drawLeftRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.mMargin;
        float f12 = i10;
        RectF rectF = new RectF(f12, f12, i10 + this.mDiameter, f11);
        float f13 = this.mRadius;
        canvas.drawRoundRect(rectF, f13, f13, paint);
        int i11 = this.mMargin;
        canvas.drawRect(new RectF(this.mRadius + i11, i11, f10, f11), paint);
    }

    private void drawOtherBottomLeftRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.mMargin;
        float f12 = i10;
        RectF rectF = new RectF(f12, f12, f10, i10 + this.mDiameter);
        float f13 = this.mRadius;
        canvas.drawRoundRect(rectF, f13, f13, paint);
        RectF rectF2 = new RectF(f10 - this.mDiameter, this.mMargin, f10, f11);
        float f14 = this.mRadius;
        canvas.drawRoundRect(rectF2, f14, f14, paint);
        int i11 = this.mMargin;
        int i12 = this.mRadius;
        canvas.drawRect(new RectF(i11, i11 + i12, f10 - i12, f11), paint);
    }

    private void drawOtherBottomRightRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.mMargin;
        float f12 = i10;
        RectF rectF = new RectF(f12, f12, f10, i10 + this.mDiameter);
        float f13 = this.mRadius;
        canvas.drawRoundRect(rectF, f13, f13, paint);
        int i11 = this.mMargin;
        float f14 = i11;
        RectF rectF2 = new RectF(f14, f14, i11 + this.mDiameter, f11);
        float f15 = this.mRadius;
        canvas.drawRoundRect(rectF2, f15, f15, paint);
        float f16 = this.mMargin + this.mRadius;
        canvas.drawRect(new RectF(f16, f16, f10, f11), paint);
    }

    private void drawOtherTopLeftRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        RectF rectF = new RectF(this.mMargin, f11 - this.mDiameter, f10, f11);
        float f12 = this.mRadius;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        RectF rectF2 = new RectF(f10 - this.mDiameter, this.mMargin, f10, f11);
        float f13 = this.mRadius;
        canvas.drawRoundRect(rectF2, f13, f13, paint);
        float f14 = this.mMargin;
        float f15 = this.mRadius;
        canvas.drawRect(new RectF(f14, f14, f10 - f15, f11 - f15), paint);
    }

    private void drawOtherTopRightRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.mMargin;
        float f12 = i10;
        RectF rectF = new RectF(f12, f12, i10 + this.mDiameter, f11);
        float f13 = this.mRadius;
        canvas.drawRoundRect(rectF, f13, f13, paint);
        RectF rectF2 = new RectF(this.mMargin, f11 - this.mDiameter, f10, f11);
        float f14 = this.mRadius;
        canvas.drawRoundRect(rectF2, f14, f14, paint);
        int i11 = this.mMargin;
        int i12 = this.mRadius;
        canvas.drawRect(new RectF(i11 + i12, i11, f10, f11 - i12), paint);
    }

    private void drawRightRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        RectF rectF = new RectF(f10 - this.mDiameter, this.mMargin, f10, f11);
        float f12 = this.mRadius;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        float f13 = this.mMargin;
        canvas.drawRect(new RectF(f13, f13, f10 - this.mRadius, f11), paint);
    }

    private void drawRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        float f12 = this.mMargin;
        float f13 = f10 - f12;
        float f14 = f11 - f12;
        switch (C71421.f34602x7afe5fed[this.mCornerType.ordinal()]) {
            case 1:
                drawTopLeftRoundRect(canvas, paint, f13, f14);
                break;
            case 2:
                drawTopRightRoundRect(canvas, paint, f13, f14);
                break;
            case 3:
                drawBottomLeftRoundRect(canvas, paint, f13, f14);
                break;
            case 4:
                drawBottomRightRoundRect(canvas, paint, f13, f14);
                break;
            case 5:
                drawTopRoundRect(canvas, paint, f13, f14);
                break;
            case 6:
                drawBottomRoundRect(canvas, paint, f13, f14);
                break;
            case 7:
                drawLeftRoundRect(canvas, paint, f13, f14);
                break;
            case 8:
                drawRightRoundRect(canvas, paint, f13, f14);
                break;
            case 9:
                drawOtherTopLeftRoundRect(canvas, paint, f13, f14);
                break;
            case 10:
                drawOtherTopRightRoundRect(canvas, paint, f13, f14);
                break;
            case 11:
                drawOtherBottomLeftRoundRect(canvas, paint, f13, f14);
                break;
            case 12:
                drawOtherBottomRightRoundRect(canvas, paint, f13, f14);
                break;
            case 13:
                drawDiagonalFromTopLeftRoundRect(canvas, paint, f13, f14);
                break;
            case 14:
                drawDiagonalFromTopRightRoundRect(canvas, paint, f13, f14);
                break;
            default:
                float f15 = this.mMargin;
                RectF rectF = new RectF(f15, f15, f13, f14);
                float f16 = this.mRadius;
                canvas.drawRoundRect(rectF, f16, f16, paint);
                break;
        }
    }

    private void drawTopLeftRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.mMargin;
        float f12 = i10;
        float f13 = i10 + this.mDiameter;
        RectF rectF = new RectF(f12, f12, f13, f13);
        float f14 = this.mRadius;
        canvas.drawRoundRect(rectF, f14, f14, paint);
        int i11 = this.mMargin;
        float f15 = i11;
        float f16 = i11 + this.mRadius;
        canvas.drawRect(new RectF(f15, f16, f16, f11), paint);
        int i12 = this.mMargin;
        canvas.drawRect(new RectF(this.mRadius + i12, i12, f10, f11), paint);
    }

    private void drawTopRightRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.mDiameter;
        int i11 = this.mMargin;
        RectF rectF = new RectF(f10 - i10, i11, f10, i11 + i10);
        float f12 = this.mRadius;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        float f13 = this.mMargin;
        canvas.drawRect(new RectF(f13, f13, f10 - this.mRadius, f11), paint);
        int i12 = this.mRadius;
        canvas.drawRect(new RectF(f10 - i12, this.mMargin + i12, f10, f11), paint);
    }

    private void drawTopRoundRect(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.mMargin;
        float f12 = i10;
        RectF rectF = new RectF(f12, f12, f10, i10 + this.mDiameter);
        float f13 = this.mRadius;
        canvas.drawRoundRect(rectF, f13, f13, paint);
        int i11 = this.mMargin;
        canvas.drawRect(new RectF(i11, i11 + this.mRadius, f10, f11), paint);
    }

    @Override // p477m8.InterfaceC15931m
    public InterfaceC16723v<Bitmap> transform(Context context, InterfaceC16723v<Bitmap> interfaceC16723v, int i10, int i11) {
        Bitmap bitmap = interfaceC16723v.get();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        InterfaceC17419d interfaceC17419d = this.mBitmapPool;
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
        drawRoundRect(canvas, paint, width, height);
        return C19250f.m92939e(bitmapMo85183d, this.mBitmapPool);
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
    }

    public RoundedCornersTransformation(InterfaceC17419d interfaceC17419d, int i10, int i11) {
        this(interfaceC17419d, i10, i11, CornerType.ALL);
    }

    public RoundedCornersTransformation(Context context, int i10, int i11, CornerType cornerType) {
        this(ComponentCallbacks2C8200b.m43543d(context).m43554g(), i10, i11, cornerType);
    }

    public RoundedCornersTransformation(Context context, int i10, int i11) {
        this(context, i10, i11, CornerType.ALL);
    }
}
