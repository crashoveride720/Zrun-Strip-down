package com.baidu.navisdk.p159ui.widget;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.view.C0762c1;

/* JADX INFO: loaded from: classes3.dex */
public class BNBaseShadowDrawable extends Drawable {
    public static final int SHAPE_CIRCLE = 2;
    public static final int SHAPE_ROUND = 1;
    private int[] mBgColor;
    private Paint mBgPaint;
    private int mOffsetBottom;
    private int mOffsetLeft;
    private int mOffsetRight;
    private int mOffsetTop;
    private int mOffsetX;
    private int mOffsetY;
    private RectF mRect;
    private int mShadowColor;
    private Paint mShadowPaint;
    private int mShadowRadius;
    private int mShape;
    private int mShapeRadius;

    public BNBaseShadowDrawable(int i10, int[] iArr, int i11, int i12, int i13, int i14, int i15) {
        this.mShape = i10;
        this.mBgColor = iArr;
        this.mShapeRadius = i11;
        this.mShadowRadius = i13;
        this.mShadowColor = i12;
        this.mOffsetX = i14;
        this.mOffsetY = i15;
        this.mOffsetLeft = i14;
        this.mOffsetRight = i14;
        this.mOffsetTop = i15;
        this.mOffsetBottom = i15;
        Paint paint = new Paint();
        this.mShadowPaint = paint;
        paint.setColor(0);
        this.mShadowPaint.setAntiAlias(true);
        this.mShadowPaint.setShadowLayer(i13, i14, i15, i12);
        this.mShadowPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
        Paint paint2 = new Paint();
        this.mBgPaint = paint2;
        paint2.setAntiAlias(true);
    }

    public static void setShadowDrawable(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        BNBaseShadowDrawable bNBaseShadowDrawableBuilderOffset = new Builder().setShape(i10).setBgColor(i11).setShapeRadius(i12).setShadowColor(i13).setShadowRadius(i14).setOffsetLeft(i15).setOffsetRight(i16).setOffsetTop(i17).setOffsetBottom(i18).builderOffset();
        view.setLayerType(1, null);
        C0762c1.m4027s0(view, bNBaseShadowDrawableBuilderOffset);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int[] iArr = this.mBgColor;
        if (iArr != null) {
            int length = iArr.length;
            Paint paint = this.mBgPaint;
            if (length == 1) {
                paint.setColor(iArr[0]);
            } else {
                RectF rectF = this.mRect;
                float f10 = rectF.left;
                float fHeight = rectF.height() / 2.0f;
                RectF rectF2 = this.mRect;
                paint.setShader(new LinearGradient(f10, fHeight, rectF2.right, rectF2.height() / 2.0f, this.mBgColor, (float[]) null, Shader.TileMode.CLAMP));
            }
        }
        int i10 = this.mShape;
        RectF rectF3 = this.mRect;
        if (i10 != 1) {
            canvas.drawCircle(rectF3.centerX(), this.mRect.centerY(), Math.min(this.mRect.width(), this.mRect.height()) / 2.0f, this.mShadowPaint);
            canvas.drawCircle(this.mRect.centerX(), this.mRect.centerY(), Math.min(this.mRect.width(), this.mRect.height()) / 2.0f, this.mBgPaint);
            return;
        }
        float f11 = this.mShapeRadius;
        canvas.drawRoundRect(rectF3, f11, f11, this.mShadowPaint);
        RectF rectF4 = this.mRect;
        float f12 = this.mShapeRadius;
        canvas.drawRoundRect(rectF4, f12, f12, this.mBgPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.mShadowPaint.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        int i14 = this.mShadowRadius;
        this.mRect = new RectF((i10 + i14) - this.mOffsetLeft, (i11 + i14) - this.mOffsetTop, (i12 - i14) - this.mOffsetRight, (i13 - i14) - this.mOffsetBottom);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mShadowPaint.setColorFilter(colorFilter);
    }

    public static class Builder {
        private int mShape = 1;
        private int mShapeRadius = 12;
        private int mShadowColor = Color.parseColor("#4d000000");
        private int mShadowRadius = 18;
        private int mOffsetX = 0;
        private int mOffsetY = 0;
        private int mOffsetLeft = 0;
        private int mOffsetRight = 0;
        private int mOffsetTop = 0;
        private int mOffsetBottom = 0;
        private int[] mBgColor = {0};

        public BNBaseShadowDrawable builder() {
            return new BNBaseShadowDrawable(this.mShape, this.mBgColor, this.mShapeRadius, this.mShadowColor, this.mShadowRadius, this.mOffsetX, this.mOffsetY);
        }

        public BNBaseShadowDrawable builderOffset() {
            return new BNBaseShadowDrawable(this.mShape, this.mBgColor, this.mShapeRadius, this.mShadowColor, this.mShadowRadius, this.mOffsetLeft, this.mOffsetRight, this.mOffsetTop, this.mOffsetBottom);
        }

        public Builder setBgColor(int i10) {
            this.mBgColor[0] = i10;
            return this;
        }

        public Builder setOffsetBottom(int i10) {
            this.mOffsetBottom = i10;
            return this;
        }

        public Builder setOffsetLeft(int i10) {
            this.mOffsetLeft = i10;
            return this;
        }

        public Builder setOffsetRight(int i10) {
            this.mOffsetRight = i10;
            return this;
        }

        public Builder setOffsetTop(int i10) {
            this.mOffsetTop = i10;
            return this;
        }

        public Builder setOffsetX(int i10) {
            this.mOffsetX = i10;
            return this;
        }

        public Builder setOffsetY(int i10) {
            this.mOffsetY = i10;
            return this;
        }

        public Builder setShadowColor(int i10) {
            this.mShadowColor = i10;
            return this;
        }

        public Builder setShadowRadius(int i10) {
            this.mShadowRadius = i10;
            return this;
        }

        public Builder setShape(int i10) {
            this.mShape = i10;
            return this;
        }

        public Builder setShapeRadius(int i10) {
            this.mShapeRadius = i10;
            return this;
        }

        public Builder setBgColor(int[] iArr) {
            this.mBgColor = iArr;
            return this;
        }
    }

    public static void setShadowDrawable(View view, int i10, int i11, int i12, int i13, int i14) {
        BNBaseShadowDrawable bNBaseShadowDrawableBuilder = new Builder().setShapeRadius(i10).setShadowColor(i11).setShadowRadius(i12).setOffsetX(i13).setOffsetY(i14).builder();
        view.setLayerType(1, null);
        C0762c1.m4027s0(view, bNBaseShadowDrawableBuilder);
    }

    public static void setShadowDrawable(View view, int i10, int i11, int i12, int i13, int i14, int i15) {
        BNBaseShadowDrawable bNBaseShadowDrawableBuilder = new Builder().setBgColor(i10).setShapeRadius(i11).setShadowColor(i12).setShadowRadius(i13).setOffsetX(i14).setOffsetY(i15).builder();
        view.setLayerType(1, null);
        C0762c1.m4027s0(view, bNBaseShadowDrawableBuilder);
    }

    public BNBaseShadowDrawable(int i10, int[] iArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.mShape = i10;
        this.mBgColor = iArr;
        this.mShapeRadius = i11;
        this.mShadowRadius = i13;
        this.mShadowColor = i12;
        this.mOffsetLeft = i14;
        this.mOffsetRight = i15;
        this.mOffsetTop = i16;
        this.mOffsetBottom = i17;
        Paint paint = new Paint();
        this.mShadowPaint = paint;
        paint.setColor(0);
        this.mShadowPaint.setAntiAlias(true);
        this.mShadowPaint.setShadowLayer(i13, this.mOffsetLeft, this.mOffsetTop, i12);
        this.mShadowPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
        Paint paint2 = new Paint();
        this.mBgPaint = paint2;
        paint2.setAntiAlias(true);
    }

    public static void setShadowDrawable(View view, Drawable drawable) {
        if (view == null || drawable == null) {
            return;
        }
        view.setLayerType(1, null);
        C0762c1.m4027s0(view, drawable);
    }

    public static void setShadowDrawable(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        BNBaseShadowDrawable bNBaseShadowDrawableBuilder = new Builder().setShape(i10).setBgColor(i11).setShapeRadius(i12).setShadowColor(i13).setShadowRadius(i14).setOffsetX(i15).setOffsetY(i16).builder();
        view.setLayerType(1, null);
        C0762c1.m4027s0(view, bNBaseShadowDrawableBuilder);
    }

    public static void setShadowDrawable(View view, int[] iArr, int i10, int i11, int i12, int i13, int i14) {
        BNBaseShadowDrawable bNBaseShadowDrawableBuilder = new Builder().setBgColor(iArr).setShapeRadius(i10).setShadowColor(i11).setShadowRadius(i12).setOffsetX(i13).setOffsetY(i14).builder();
        view.setLayerType(1, null);
        C0762c1.m4027s0(view, bNBaseShadowDrawableBuilder);
    }
}
