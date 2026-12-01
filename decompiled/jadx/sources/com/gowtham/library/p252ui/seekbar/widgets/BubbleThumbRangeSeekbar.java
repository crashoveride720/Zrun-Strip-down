package com.gowtham.library.p252ui.seekbar.widgets;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.animation.OvershootInterpolator;
import com.gowtham.library.C10686R;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes4.dex */
public class BubbleThumbRangeSeekbar extends CrystalRangeSeekbar {
    private boolean animate;
    private boolean isPressedLeftThumb;
    private boolean isPressedRightThumb;
    private BubbleRect thumbPressedRect;

    public class BubbleRect {
        public float bottom;
        public float imageHeight;
        public float imageWith;
        public float left;
        public float right;
        public float top;

        private BubbleRect() {
        }
    }

    public BubbleThumbRangeSeekbar(Context context) {
        super(context);
    }

    private Bitmap resizeImage(int i10, int i11, Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i10 / width, i11 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    @Override // com.gowtham.library.p252ui.seekbar.widgets.CrystalRangeSeekbar
    public void drawLeftThumbWithColor(Canvas canvas, Paint paint, RectF rectF) {
        if (!this.isPressedLeftThumb) {
            canvas.drawOval(rectF, paint);
            return;
        }
        if (this.animate) {
            BubbleRect bubbleRect = this.thumbPressedRect;
            rectF.left = bubbleRect.left;
            rectF.right = bubbleRect.right;
            rectF.top = bubbleRect.top;
            rectF.bottom = bubbleRect.bottom;
        } else {
            float bubbleWith = rectF.left - ((getBubbleWith() / 2.0f) - (getThumbWidth() / 2.0f));
            rectF.left = bubbleWith;
            rectF.right = bubbleWith + getBubbleWith();
            rectF.top = getLeftThumbRect().top - ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
            rectF.bottom = getLeftThumbRect().bottom + ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
        }
        canvas.drawOval(rectF, paint);
    }

    @Override // com.gowtham.library.p252ui.seekbar.widgets.CrystalRangeSeekbar
    public void drawLeftThumbWithImage(Canvas canvas, Paint paint, RectF rectF, Bitmap bitmap) {
        Bitmap bitmapResizeImage;
        if (!this.isPressedLeftThumb) {
            canvas.drawBitmap(bitmap, rectF.left, rectF.top, paint);
            return;
        }
        if (this.animate) {
            BubbleRect bubbleRect = this.thumbPressedRect;
            bitmapResizeImage = resizeImage((int) bubbleRect.imageWith, (int) bubbleRect.imageHeight, bitmap);
            BubbleRect bubbleRect2 = this.thumbPressedRect;
            rectF.top = bubbleRect2.top;
            rectF.left = bubbleRect2.left;
        } else {
            bitmapResizeImage = resizeImage((int) getBubbleWith(), (int) getBubbleHeight(), bitmap);
            rectF.top = getLeftThumbRect().top - ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
            rectF.left -= (getBubbleWith() / 2.0f) - (getThumbWidth() / 2.0f);
        }
        canvas.drawBitmap(bitmapResizeImage, rectF.left, rectF.top, paint);
    }

    @Override // com.gowtham.library.p252ui.seekbar.widgets.CrystalRangeSeekbar
    public void drawRightThumbWithColor(Canvas canvas, Paint paint, RectF rectF) {
        if (!this.isPressedRightThumb) {
            canvas.drawOval(rectF, paint);
            return;
        }
        if (this.animate) {
            BubbleRect bubbleRect = this.thumbPressedRect;
            rectF.left = bubbleRect.left;
            rectF.right = bubbleRect.right;
            rectF.top = bubbleRect.top;
            rectF.bottom = bubbleRect.bottom;
        } else {
            float bubbleWith = rectF.left - ((getBubbleWith() / 2.0f) - (getThumbWidth() / 2.0f));
            rectF.left = bubbleWith;
            rectF.right = bubbleWith + getBubbleWith();
            rectF.top = getRightThumbRect().top - ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
            rectF.bottom = getRightThumbRect().bottom + ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
        }
        canvas.drawOval(rectF, paint);
    }

    @Override // com.gowtham.library.p252ui.seekbar.widgets.CrystalRangeSeekbar
    public void drawRightThumbWithImage(Canvas canvas, Paint paint, RectF rectF, Bitmap bitmap) {
        Bitmap bitmapResizeImage;
        if (!this.isPressedRightThumb) {
            canvas.drawBitmap(bitmap, rectF.left, rectF.top, paint);
            return;
        }
        if (this.animate) {
            BubbleRect bubbleRect = this.thumbPressedRect;
            bitmapResizeImage = resizeImage((int) bubbleRect.imageWith, (int) bubbleRect.imageHeight, bitmap);
            BubbleRect bubbleRect2 = this.thumbPressedRect;
            rectF.top = bubbleRect2.top;
            rectF.left = bubbleRect2.left;
        } else {
            bitmapResizeImage = resizeImage((int) getBubbleWith(), (int) getBubbleHeight(), bitmap);
            rectF.top = getRightThumbRect().top - ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
            rectF.left -= (getBubbleWith() / 2.0f) - (getThumbWidth() / 2.0f);
        }
        canvas.drawBitmap(bitmapResizeImage, rectF.left, rectF.top, paint);
    }

    public float getBubbleHeight() {
        return getResources().getDimension(C10686R.dimen.bubble_thumb_height);
    }

    public float getBubbleWith() {
        return getResources().getDimension(C10686R.dimen.bubble_thumb_width);
    }

    @Override // com.gowtham.library.p252ui.seekbar.widgets.CrystalRangeSeekbar
    public void init() {
        this.thumbPressedRect = new BubbleRect();
        super.init();
    }

    public void startAnimationDown(CrystalRangeSeekbar.Thumb thumb) {
        RectF rectF = new RectF();
        RectF leftThumbRect = CrystalRangeSeekbar.Thumb.MIN.equals(thumb) ? getLeftThumbRect() : getRightThumbRect();
        float bubbleWith = leftThumbRect.left + ((getBubbleWith() / 2.0f) - (getThumbWidth() / 2.0f));
        rectF.left = bubbleWith;
        rectF.right = bubbleWith + getThumbWidth();
        rectF.top = LlmConfig.TEMPERATURE_MIN;
        rectF.bottom = getThumbHeight();
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("left", leftThumbRect.left, rectF.left), PropertyValuesHolder.ofFloat("right", leftThumbRect.right, rectF.right), PropertyValuesHolder.ofFloat("top", leftThumbRect.top, rectF.top), PropertyValuesHolder.ofFloat("bottom", leftThumbRect.bottom, rectF.bottom), PropertyValuesHolder.ofFloat("width", getBubbleWith(), getThumbWidth()), PropertyValuesHolder.ofFloat("height", getBubbleHeight(), getThumbHeight()));
        valueAnimatorOfPropertyValuesHolder.setDuration(300L);
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new OvershootInterpolator(3.0f));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.gowtham.library.ui.seekbar.widgets.BubbleThumbRangeSeekbar.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BubbleThumbRangeSeekbar.this.thumbPressedRect.left = ((Float) valueAnimator.getAnimatedValue("left")).floatValue();
                BubbleThumbRangeSeekbar.this.thumbPressedRect.right = ((Float) valueAnimator.getAnimatedValue("right")).floatValue();
                BubbleThumbRangeSeekbar.this.thumbPressedRect.top = ((Float) valueAnimator.getAnimatedValue("top")).floatValue();
                BubbleThumbRangeSeekbar.this.thumbPressedRect.bottom = ((Float) valueAnimator.getAnimatedValue("bottom")).floatValue();
                BubbleThumbRangeSeekbar.this.thumbPressedRect.imageWith = ((Float) valueAnimator.getAnimatedValue("width")).floatValue();
                BubbleThumbRangeSeekbar.this.thumbPressedRect.imageHeight = ((Float) valueAnimator.getAnimatedValue("height")).floatValue();
                BubbleThumbRangeSeekbar.this.invalidate();
            }
        });
        valueAnimatorOfPropertyValuesHolder.start();
        new Handler().postDelayed(new Runnable() { // from class: com.gowtham.library.ui.seekbar.widgets.BubbleThumbRangeSeekbar.4
            @Override // java.lang.Runnable
            public void run() {
                BubbleThumbRangeSeekbar.this.animate = false;
                BubbleThumbRangeSeekbar.this.isPressedLeftThumb = false;
                BubbleThumbRangeSeekbar.this.isPressedRightThumb = false;
            }
        }, 300L);
    }

    public void startAnimationUp(CrystalRangeSeekbar.Thumb thumb) {
        BubbleRect bubbleRect = new BubbleRect();
        RectF leftThumbRect = CrystalRangeSeekbar.Thumb.MIN.equals(thumb) ? getLeftThumbRect() : getRightThumbRect();
        float bubbleWith = leftThumbRect.left - ((getBubbleWith() / 2.0f) - (getThumbWidth() / 2.0f));
        bubbleRect.left = bubbleWith;
        bubbleRect.right = bubbleWith + getBubbleWith();
        bubbleRect.top = leftThumbRect.top - ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
        bubbleRect.bottom = leftThumbRect.bottom + ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("left", leftThumbRect.left, bubbleRect.left), PropertyValuesHolder.ofFloat("right", leftThumbRect.right, bubbleRect.right), PropertyValuesHolder.ofFloat("top", leftThumbRect.top, bubbleRect.top), PropertyValuesHolder.ofFloat("bottom", leftThumbRect.bottom, bubbleRect.bottom), PropertyValuesHolder.ofFloat("width", getThumbWidth(), getBubbleWith()), PropertyValuesHolder.ofFloat("height", getThumbHeight(), getBubbleHeight()));
        valueAnimatorOfPropertyValuesHolder.setDuration(200L);
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new OvershootInterpolator(5.0f));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.gowtham.library.ui.seekbar.widgets.BubbleThumbRangeSeekbar.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BubbleThumbRangeSeekbar.this.thumbPressedRect.left = ((Float) valueAnimator.getAnimatedValue("left")).floatValue();
                BubbleThumbRangeSeekbar.this.thumbPressedRect.right = ((Float) valueAnimator.getAnimatedValue("right")).floatValue();
                BubbleThumbRangeSeekbar.this.thumbPressedRect.top = ((Float) valueAnimator.getAnimatedValue("top")).floatValue();
                BubbleThumbRangeSeekbar.this.thumbPressedRect.bottom = ((Float) valueAnimator.getAnimatedValue("bottom")).floatValue();
                BubbleThumbRangeSeekbar.this.thumbPressedRect.imageWith = ((Float) valueAnimator.getAnimatedValue("width")).floatValue();
                BubbleThumbRangeSeekbar.this.thumbPressedRect.imageHeight = ((Float) valueAnimator.getAnimatedValue("height")).floatValue();
                BubbleThumbRangeSeekbar.this.invalidate();
            }
        });
        valueAnimatorOfPropertyValuesHolder.start();
        new Handler().postDelayed(new Runnable() { // from class: com.gowtham.library.ui.seekbar.widgets.BubbleThumbRangeSeekbar.2
            @Override // java.lang.Runnable
            public void run() {
                BubbleThumbRangeSeekbar.this.animate = false;
            }
        }, 200L);
    }

    @Override // com.gowtham.library.p252ui.seekbar.widgets.CrystalRangeSeekbar
    public void touchDown(float f10, float f11) {
        super.touchDown(f10, f11);
        this.animate = true;
        CrystalRangeSeekbar.Thumb thumb = CrystalRangeSeekbar.Thumb.MIN;
        if (thumb.equals(getPressedThumb())) {
            this.isPressedLeftThumb = true;
            startAnimationUp(thumb);
            return;
        }
        CrystalRangeSeekbar.Thumb thumb2 = CrystalRangeSeekbar.Thumb.MAX;
        if (thumb2.equals(getPressedThumb())) {
            this.isPressedRightThumb = true;
            startAnimationUp(thumb2);
        }
    }

    @Override // com.gowtham.library.p252ui.seekbar.widgets.CrystalRangeSeekbar
    public void touchUp(float f10, float f11) {
        super.touchUp(f10, f11);
        this.animate = true;
        CrystalRangeSeekbar.Thumb thumb = CrystalRangeSeekbar.Thumb.MIN;
        if (thumb.equals(getPressedThumb())) {
            startAnimationDown(thumb);
        } else {
            startAnimationDown(CrystalRangeSeekbar.Thumb.MAX);
        }
    }

    public BubbleThumbRangeSeekbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BubbleThumbRangeSeekbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
