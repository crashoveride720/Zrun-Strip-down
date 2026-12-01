package com.baidu.navisdk.p159ui.widget.dragbtn;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.baidu.baidumaps.common.util.ScreenUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.BNFrameLayout;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class DraggingButton extends BNFrameLayout {
    private static final String TAG = "DraggingButton";
    private int attachMarginBottom;
    private int attachMarginLeft;
    private int attachMarginRight;
    private int attachMarginTop;
    private boolean attachable;
    private boolean draggable;
    private boolean isDragged;
    private boolean isDragging;
    private ImageView mCloseBtn;
    private ImageView mImageBtn;
    private float mLastRawX;
    private float mLastRawY;
    private int mRootMeasuredHeight;
    private int mRootMeasuredWidth;
    private int mRootTopY;

    public DraggingButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.isDragging = false;
        this.isDragged = false;
        this.mRootMeasuredWidth = 0;
        this.mRootMeasuredHeight = 0;
        this.mRootTopY = 0;
        initAttrs(context, attributeSet);
    }

    private void autoLeft() {
        animate().setInterpolator(new AccelerateInterpolator()).setDuration(100L).x(this.attachMarginLeft).setListener(new Animator.AnimatorListener() { // from class: com.baidu.navisdk.ui.widget.dragbtn.DraggingButton.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (DraggingButton.this.mCloseBtn != null) {
                    DraggingButton.this.mCloseBtn.setVisibility(0);
                    DraggingButton.this.mCloseBtn.setRotation(180.0f);
                    ((RelativeLayout.LayoutParams) DraggingButton.this.mCloseBtn.getLayoutParams()).removeRule(11);
                    ((RelativeLayout.LayoutParams) DraggingButton.this.mCloseBtn.getLayoutParams()).addRule(9);
                    DraggingButton.this.mCloseBtn.requestLayout();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    private void autoRight() {
        animate().setInterpolator(new AccelerateInterpolator()).setDuration(100L).x((this.mRootMeasuredWidth - getWidth()) - this.attachMarginRight).setListener(new Animator.AnimatorListener() { // from class: com.baidu.navisdk.ui.widget.dragbtn.DraggingButton.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (DraggingButton.this.mCloseBtn != null) {
                    DraggingButton.this.mCloseBtn.setVisibility(0);
                    DraggingButton.this.mCloseBtn.setRotation(LlmConfig.TEMPERATURE_MIN);
                    ((RelativeLayout.LayoutParams) DraggingButton.this.mCloseBtn.getLayoutParams()).removeRule(9);
                    ((RelativeLayout.LayoutParams) DraggingButton.this.mCloseBtn.getLayoutParams()).addRule(11);
                    DraggingButton.this.mCloseBtn.requestLayout();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    private int getDraggingtMarginLeft() {
        return getPageStartMargin() + getPageWidth() + ScreenUtil.getInstance().dip2px(20);
    }

    private int getPageStartMargin() {
        return ScreenUtils.getPageStartMargin();
    }

    private int getPageWidth() {
        return ScreenUtils.getPageWidth();
    }

    private void initAttrs(Context context, AttributeSet attributeSet) {
        LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_dragging_button_layout, this);
        this.mCloseBtn = (ImageView) findViewById(C4662R.id.close_btn);
        this.mImageBtn = (ImageView) findViewById(C4662R.id.dragging_image);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.DraggingButton);
        this.attachable = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.DraggingButton_nsdk_attachable, true);
        this.draggable = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.DraggingButton_nsdk_draggable, true);
        this.attachMarginLeft = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.DraggingButton_nsdk_attach_margin_left, 0);
        this.attachMarginRight = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.DraggingButton_nsdk_attach_margin_right, 0);
        this.attachMarginTop = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.DraggingButton_nsdk_attach_margin_top, 0);
        this.attachMarginBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.DraggingButton_nsdk_attach_margin_bottom, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initParentView() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            int[] iArr = new int[2];
            viewGroup.getLocationInWindow(iArr);
            this.mRootMeasuredHeight = viewGroup.getMeasuredHeight();
            this.mRootMeasuredWidth = viewGroup.getMeasuredWidth();
            this.mRootTopY = iArr[1];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isBtnAttachLeft() {
        return getX() - ((float) this.attachMarginLeft) < ((float) ((this.mRootMeasuredWidth - getWidth()) - this.attachMarginRight)) - getX();
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public ImageView getDraggingImageView() {
        return this.mImageBtn;
    }

    public boolean isCarSystem() {
        return isTablet() && isLandscape();
    }

    public boolean isDragged() {
        return this.draggable && this.isDragged;
    }

    public boolean isLandscape() {
        return ScreenUtils.isLandscape();
    }

    public boolean isTablet() {
        return ScreenUtils.isTablet(getContext().getResources().getConfiguration());
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.draggable) {
            float rawX = isCarSystem() ? motionEvent.getRawX() - getDraggingtMarginLeft() : motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.isDragging = false;
                this.mLastRawX = rawX;
                this.mLastRawY = rawY;
                initParentView();
            } else if (action != 1) {
                if (action == 2 && rawX >= LlmConfig.TEMPERATURE_MIN && rawX <= this.mRootMeasuredWidth) {
                    int i10 = this.mRootTopY;
                    if (rawY >= i10 && rawY <= this.mRootMeasuredHeight + i10) {
                        float f10 = rawX - this.mLastRawX;
                        float f11 = rawY - this.mLastRawY;
                        if (!this.isDragging) {
                            this.isDragging = Math.sqrt((double) ((f10 * f10) + (f11 * f11))) >= 2.0d;
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e(TAG, "onTouchEvent() --> isDragging = " + this.isDragging);
                            }
                            if (this.isDragging) {
                                ImageView imageView = this.mCloseBtn;
                                if (imageView != null) {
                                    imageView.setVisibility(8);
                                }
                                this.isDragged = true;
                            }
                        }
                        float x10 = getX() + f10;
                        float y10 = getY() + f11;
                        float width = (this.mRootMeasuredWidth - getWidth()) - this.attachMarginRight;
                        float height = (this.mRootMeasuredHeight - getHeight()) - this.attachMarginBottom;
                        if (isCarSystem()) {
                            height = this.mRootMeasuredHeight - getHeight();
                        }
                        float fMin = this.attachMarginLeft;
                        if (x10 >= fMin) {
                            fMin = Math.min(x10, width);
                        }
                        float fMin2 = this.attachMarginTop;
                        if (y10 >= fMin2) {
                            fMin2 = Math.min(y10, height);
                        }
                        setX(fMin);
                        setY(fMin2);
                        this.mLastRawX = rawX;
                        this.mLastRawY = rawY;
                    }
                }
            } else if (this.attachable && this.isDragging) {
                if (this.mLastRawX <= this.mRootMeasuredWidth / 2.0f) {
                    autoLeft();
                } else {
                    autoRight();
                }
            }
        }
        return this.isDragging || super.onTouchEvent(motionEvent);
    }

    public void setAttachMarginBottom(final int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setAttachMarginBottom() --> attachMarginBottom = " + i10 + ", isDragged = " + this.isDragged);
        }
        this.attachMarginBottom = i10;
        if (this.isDragged) {
            post(new Runnable() { // from class: com.baidu.navisdk.ui.widget.dragbtn.DraggingButton.6
                @Override // java.lang.Runnable
                public void run() {
                    DraggingButton.this.initParentView();
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e(DraggingButton.TAG, "setAttachMarginBottom() --> mRootMeasuredHeight = " + DraggingButton.this.mRootMeasuredHeight + ", getY = " + DraggingButton.this.getY() + ", getHeight = " + DraggingButton.this.getHeight() + ", attachMarginBottom = " + i10);
                    }
                    if (DraggingButton.this.mRootMeasuredHeight <= 0 || DraggingButton.this.getY() == LlmConfig.TEMPERATURE_MIN || DraggingButton.this.getY() <= (DraggingButton.this.mRootMeasuredHeight - DraggingButton.this.getHeight()) - i10) {
                        return;
                    }
                    DraggingButton draggingButton = DraggingButton.this;
                    draggingButton.setY((draggingButton.mRootMeasuredHeight - DraggingButton.this.getHeight()) - i10);
                }
            });
        }
    }

    public void setAttachMarginLeft(final int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setAttachMarginLeft() --> attachMarginLeft = " + i10);
        }
        this.attachMarginLeft = i10;
        post(new Runnable() { // from class: com.baidu.navisdk.ui.widget.dragbtn.DraggingButton.3
            @Override // java.lang.Runnable
            public void run() {
                DraggingButton.this.initParentView();
                if (DraggingButton.this.mRootMeasuredWidth <= 0 || !DraggingButton.this.isBtnAttachLeft()) {
                    return;
                }
                DraggingButton.this.setX(i10);
            }
        });
    }

    public void setAttachMarginRight(final int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setAttachMarginRight() --> attachMarginRight = " + i10);
        }
        this.attachMarginRight = i10;
        post(new Runnable() { // from class: com.baidu.navisdk.ui.widget.dragbtn.DraggingButton.4
            @Override // java.lang.Runnable
            public void run() {
                DraggingButton.this.initParentView();
                if (DraggingButton.this.mRootMeasuredWidth <= 0 || !DraggingButton.this.isBtnAttachLeft()) {
                    return;
                }
                DraggingButton draggingButton = DraggingButton.this;
                draggingButton.setX((draggingButton.mRootMeasuredWidth - DraggingButton.this.getWidth()) - i10);
            }
        });
    }

    public void setAttachMarginTop(final int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setAttachMarginTop() --> attachMarginTop = " + i10 + ", isDragged = " + this.isDragged);
        }
        this.attachMarginTop = i10;
        if (this.isDragged) {
            post(new Runnable() { // from class: com.baidu.navisdk.ui.widget.dragbtn.DraggingButton.5
                @Override // java.lang.Runnable
                public void run() {
                    DraggingButton.this.initParentView();
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e(DraggingButton.TAG, "setAttachMarginTop() --> mRootMeasuredHeight = " + DraggingButton.this.mRootMeasuredHeight + ", getY = " + DraggingButton.this.getY() + ", attachMarginTop = " + i10);
                    }
                    if (DraggingButton.this.mRootMeasuredHeight <= 0 || DraggingButton.this.getY() == LlmConfig.TEMPERATURE_MIN) {
                        return;
                    }
                    float y10 = DraggingButton.this.getY();
                    float f10 = i10;
                    if (y10 < f10) {
                        DraggingButton.this.setY(f10);
                    }
                }
            });
        }
    }

    public void setAttachable(boolean z10) {
        this.attachable = z10;
    }

    public void setDraggable(boolean z10) {
        this.draggable = z10;
    }

    public void setOnCloseClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.mCloseBtn;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void updateCloseBtnImg(Drawable drawable) {
        ImageView imageView = this.mCloseBtn;
        if (imageView == null || drawable == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    public DraggingButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DraggingButton(Context context) {
        this(context, null);
    }
}
