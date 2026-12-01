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
public class BubbleThumbSeekbar extends CrystalSeekbar {
    private boolean animate;
    private boolean isPressedLeftThumb;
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

    public BubbleThumbSeekbar(Context context) {
        super(context);
    }

    private Bitmap resizeImage(int i10, int i11, Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i10 / width, i11 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    @Override // com.gowtham.library.p252ui.seekbar.widgets.CrystalSeekbar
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
            rectF.top = getThumbRect().top - ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
            rectF.bottom = getThumbRect().bottom + ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
        }
        canvas.drawOval(rectF, paint);
    }

    @Override // com.gowtham.library.p252ui.seekbar.widgets.CrystalSeekbar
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
            rectF.top = getThumbRect().top - ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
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

    @Override // com.gowtham.library.p252ui.seekbar.widgets.CrystalSeekbar
    public void init() {
        this.thumbPressedRect = new BubbleRect();
        super.init();
    }

    public void startAnimationDown() {
        RectF rectF = new RectF();
        RectF thumbRect = getThumbRect();
        float bubbleWith = thumbRect.left + ((getBubbleWith() / 2.0f) - (getThumbWidth() / 2.0f));
        rectF.left = bubbleWith;
        rectF.right = bubbleWith + getThumbWidth();
        rectF.top = LlmConfig.TEMPERATURE_MIN;
        rectF.bottom = getThumbHeight();
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("left", thumbRect.left, rectF.left), PropertyValuesHolder.ofFloat("right", thumbRect.right, rectF.right), PropertyValuesHolder.ofFloat("top", thumbRect.top, rectF.top), PropertyValuesHolder.ofFloat("bottom", thumbRect.bottom, rectF.bottom), PropertyValuesHolder.ofFloat("width", getBubbleWith(), getThumbWidth()), PropertyValuesHolder.ofFloat("height", getBubbleHeight(), getThumbHeight()));
        valueAnimatorOfPropertyValuesHolder.setDuration(300L);
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new OvershootInterpolator(3.0f));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.gowtham.library.ui.seekbar.widgets.BubbleThumbSeekbar.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BubbleThumbSeekbar.this.thumbPressedRect.left = ((Float) valueAnimator.getAnimatedValue("left")).floatValue();
                BubbleThumbSeekbar.this.thumbPressedRect.right = ((Float) valueAnimator.getAnimatedValue("right")).floatValue();
                BubbleThumbSeekbar.this.thumbPressedRect.top = ((Float) valueAnimator.getAnimatedValue("top")).floatValue();
                BubbleThumbSeekbar.this.thumbPressedRect.bottom = ((Float) valueAnimator.getAnimatedValue("bottom")).floatValue();
                BubbleThumbSeekbar.this.thumbPressedRect.imageWith = ((Float) valueAnimator.getAnimatedValue("width")).floatValue();
                BubbleThumbSeekbar.this.thumbPressedRect.imageHeight = ((Float) valueAnimator.getAnimatedValue("height")).floatValue();
                BubbleThumbSeekbar.this.invalidate();
            }
        });
        valueAnimatorOfPropertyValuesHolder.start();
        new Handler().postDelayed(new Runnable() { // from class: com.gowtham.library.ui.seekbar.widgets.BubbleThumbSeekbar.4
            @Override // java.lang.Runnable
            public void run() {
                BubbleThumbSeekbar.this.animate = false;
                BubbleThumbSeekbar.this.isPressedLeftThumb = false;
            }
        }, 300L);
    }

    public void startAnimationUp() {
        BubbleRect bubbleRect = new BubbleRect();
        RectF thumbRect = getThumbRect();
        float bubbleWith = thumbRect.left - ((getBubbleWith() / 2.0f) - (getThumbWidth() / 2.0f));
        bubbleRect.left = bubbleWith;
        bubbleRect.right = bubbleWith + getBubbleWith();
        bubbleRect.top = thumbRect.top - ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
        bubbleRect.bottom = thumbRect.bottom + ((getBubbleHeight() / 2.0f) - (getThumbHeight() / 2.0f));
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("left", thumbRect.left, bubbleRect.left), PropertyValuesHolder.ofFloat("right", thumbRect.right, bubbleRect.right), PropertyValuesHolder.ofFloat("top", thumbRect.top, bubbleRect.top), PropertyValuesHolder.ofFloat("bottom", thumbRect.bottom, bubbleRect.bottom), PropertyValuesHolder.ofFloat("width", getThumbWidth(), getBubbleWith()), PropertyValuesHolder.ofFloat("height", getThumbHeight(), getBubbleHeight()));
        valueAnimatorOfPropertyValuesHolder.setDuration(200L);
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new OvershootInterpolator(5.0f));
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.gowtham.library.ui.seekbar.widgets.BubbleThumbSeekbar.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BubbleThumbSeekbar.this.thumbPressedRect.left = ((Float) valueAnimator.getAnimatedValue("left")).floatValue();
                BubbleThumbSeekbar.this.thumbPressedRect.right = ((Float) valueAnimator.getAnimatedValue("right")).floatValue();
                BubbleThumbSeekbar.this.thumbPressedRect.top = ((Float) valueAnimator.getAnimatedValue("top")).floatValue();
                BubbleThumbSeekbar.this.thumbPressedRect.bottom = ((Float) valueAnimator.getAnimatedValue("bottom")).floatValue();
                BubbleThumbSeekbar.this.thumbPressedRect.imageWith = ((Float) valueAnimator.getAnimatedValue("width")).floatValue();
                BubbleThumbSeekbar.this.thumbPressedRect.imageHeight = ((Float) valueAnimator.getAnimatedValue("height")).floatValue();
                BubbleThumbSeekbar.this.invalidate();
            }
        });
        valueAnimatorOfPropertyValuesHolder.start();
        new Handler().postDelayed(new Runnable() { // from class: com.gowtham.library.ui.seekbar.widgets.BubbleThumbSeekbar.2
            @Override // java.lang.Runnable
            public void run() {
                BubbleThumbSeekbar.this.animate = false;
            }
        }, 200L);
    }

    @Override // com.gowtham.library.p252ui.seekbar.widgets.CrystalSeekbar
    public void touchDown(float f10, float f11) {
        super.touchDown(f10, f11);
        this.animate = true;
        if (CrystalSeekbar.Thumb.MIN.equals(getPressedThumb())) {
            this.isPressedLeftThumb = true;
            startAnimationUp();
        }
    }

    @Override // com.gowtham.library.p252ui.seekbar.widgets.CrystalSeekbar
    public void touchUp(float f10, float f11) {
        super.touchUp(f10, f11);
        this.animate = true;
        if (CrystalSeekbar.Thumb.MIN.equals(getPressedThumb())) {
            startAnimationDown();
        }
    }

    public BubbleThumbSeekbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BubbleThumbSeekbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
