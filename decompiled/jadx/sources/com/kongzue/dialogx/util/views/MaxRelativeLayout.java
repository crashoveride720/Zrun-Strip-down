package com.kongzue.dialogx.util.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.DialogX;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class MaxRelativeLayout extends RelativeLayout {
    private ScrollView childScrollView;
    private View contentView;
    private float endAnimValue;
    private boolean interceptTouch;
    private boolean lockWidth;
    private int maxHeight;
    private int maxWidth;
    private int minHeight;
    private int minWidth;
    int navBarHeight;
    Paint navBarPaint;
    private View.OnTouchListener onTouchListener;
    private OnYChanged onYChangedListener;
    private int preWidth;
    boolean reInterceptTouch;
    private float startAnimValue;

    public interface OnYChanged {
        /* JADX INFO: renamed from: y */
        void mo63271y(float f10);
    }

    public MaxRelativeLayout(Context context) {
        super(context);
        this.interceptTouch = true;
        this.startAnimValue = LlmConfig.TEMPERATURE_MIN;
        this.endAnimValue = LlmConfig.TEMPERATURE_MIN;
        this.preWidth = -1;
        init(context, null);
    }

    private View findViewWithoutTag(String str) {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            if (!str.equals(getChildAt(i10).getTag())) {
                return getChildAt(i10);
            }
        }
        return null;
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11401R.styleable.DialogXMaxLayout);
            this.maxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11401R.styleable.DialogXMaxLayout_maxLayoutWidth, 0);
            this.maxHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11401R.styleable.DialogXMaxLayout_maxLayoutHeight, 0);
            this.minWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11401R.styleable.DialogXMaxLayout_minLayoutWidth, 0);
            this.minHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11401R.styleable.DialogXMaxLayout_minLayoutHeight, 0);
            this.lockWidth = typedArrayObtainStyledAttributes.getBoolean(C11401R.styleable.DialogXMaxLayout_lockWidth, false);
            this.interceptTouch = typedArrayObtainStyledAttributes.getBoolean(C11401R.styleable.DialogXMaxLayout_interceptTouch, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        int minimumWidth = this.minWidth;
        if (minimumWidth == 0) {
            minimumWidth = getMinimumWidth();
        }
        this.minWidth = minimumWidth;
        int minimumHeight = this.minHeight;
        if (minimumHeight == 0) {
            minimumHeight = getMinimumHeight();
        }
        this.minHeight = minimumHeight;
        if (isInEditMode()) {
            return;
        }
        animate().setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.util.views.MaxRelativeLayout.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                long jFloatValue = (long) (MaxRelativeLayout.this.startAnimValue + ((MaxRelativeLayout.this.endAnimValue - MaxRelativeLayout.this.startAnimValue) * ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                if (MaxRelativeLayout.this.onYChangedListener != null) {
                    MaxRelativeLayout.this.onYChangedListener.mo63271y(jFloatValue);
                }
            }
        });
    }

    public int dip2px(float f10) {
        return (int) ((f10 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.onTouchListener;
        if (onTouchListener != null) {
            this.reInterceptTouch = onTouchListener.onTouch(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public OnYChanged getOnYChanged() {
        return this.onYChangedListener;
    }

    @Deprecated
    public boolean isChildScrollViewCanScroll() {
        View childAt;
        ScrollView scrollView = this.childScrollView;
        if (scrollView != null && scrollView.isEnabled() && (childAt = this.childScrollView.getChildAt(0)) != null) {
            if (this.childScrollView.getHeight() < childAt.getHeight()) {
                return true;
            }
        }
        return false;
    }

    public boolean isLockWidth() {
        return this.lockWidth;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.navBarHeight == 0 || DialogX.bottomDialogNavbarColor == 0) {
            return;
        }
        if (this.navBarPaint == null) {
            Paint paint = new Paint();
            this.navBarPaint = paint;
            paint.setColor(DialogX.bottomDialogNavbarColor);
        }
        canvas.drawRect(LlmConfig.TEMPERATURE_MIN, getHeight() - this.navBarHeight, getWidth(), getHeight(), this.navBarPaint);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.reInterceptTouch;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i10);
        if (this.preWidth == -1 && size2 != 0) {
            this.preWidth = size2;
        }
        if (this.lockWidth) {
            this.maxWidth = Math.min(this.maxWidth, Math.min(size2, this.preWidth));
        }
        int i12 = this.maxHeight;
        if (size > i12 && i12 != 0) {
            size = getPaddingTop() + i12 + getPaddingBottom();
        }
        int i13 = this.maxWidth;
        if (size2 > i13 && i13 != 0) {
            size2 = getPaddingRight() + i13 + getPaddingLeft();
        }
        View viewFindViewWithTag = findViewWithTag("blurView");
        View viewFindViewWithoutTag = this.contentView;
        if (viewFindViewWithoutTag == null) {
            viewFindViewWithoutTag = findViewWithoutTag("blurView");
        }
        if (viewFindViewWithoutTag != null && viewFindViewWithTag != null) {
            int measuredWidth = viewFindViewWithoutTag.getMeasuredWidth() == 0 ? getMeasuredWidth() : viewFindViewWithoutTag.getMeasuredWidth();
            int measuredHeight = viewFindViewWithoutTag.getMeasuredHeight() == 0 ? getMeasuredHeight() : viewFindViewWithoutTag.getMeasuredHeight();
            int i14 = this.minWidth;
            if (measuredWidth < i14) {
                measuredWidth = i14;
            }
            int i15 = this.minHeight;
            if (measuredHeight < i15) {
                measuredHeight = i15;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewWithTag.getLayoutParams();
            layoutParams.addRule(13);
            layoutParams.width = measuredWidth;
            layoutParams.height = measuredHeight;
            viewFindViewWithTag.setLayoutParams(layoutParams);
        } else if (viewFindViewWithTag != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewWithTag.getLayoutParams();
            layoutParams2.width = getMeasuredWidth();
            layoutParams2.height = getMeasuredHeight();
            viewFindViewWithTag.setLayoutParams(layoutParams2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, mode2), View.MeasureSpec.makeMeasureSpec(size, mode));
        this.childScrollView = (ScrollView) findViewById(C11401R.id.scrollView);
    }

    public void setContentView(View view) {
        this.contentView = view;
    }

    public MaxRelativeLayout setLockWidth(boolean z10) {
        this.lockWidth = z10;
        return this;
    }

    public MaxRelativeLayout setMaxHeight(int i10) {
        if (i10 > 0) {
            this.maxHeight = i10;
        }
        return this;
    }

    public MaxRelativeLayout setMaxWidth(int i10) {
        if (i10 > 0) {
            this.maxWidth = i10;
        }
        return this;
    }

    public void setMinHeight(int i10) {
        if (i10 > 0) {
            this.minHeight = i10;
        }
    }

    public void setMinWidth(int i10) {
        if (i10 > 0) {
            this.minWidth = i10;
        }
    }

    public void setNavBarHeight(int i10) {
        this.navBarHeight = i10;
        invalidate();
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.onTouchListener = onTouchListener;
    }

    public MaxRelativeLayout setOnYChanged(OnYChanged onYChanged) {
        this.onYChangedListener = onYChanged;
        return this;
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        super.setTranslationY(f10);
        OnYChanged onYChanged = this.onYChangedListener;
        if (onYChanged != null) {
            onYChanged.mo63271y(f10);
        }
    }

    @Override // android.view.View
    public void setY(float f10) {
        super.setY(f10);
    }

    public MaxRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.interceptTouch = true;
        this.startAnimValue = LlmConfig.TEMPERATURE_MIN;
        this.endAnimValue = LlmConfig.TEMPERATURE_MIN;
        this.preWidth = -1;
        init(context, attributeSet);
    }

    public MaxRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.interceptTouch = true;
        this.startAnimValue = LlmConfig.TEMPERATURE_MIN;
        this.endAnimValue = LlmConfig.TEMPERATURE_MIN;
        this.preWidth = -1;
        init(context, attributeSet);
    }
}
