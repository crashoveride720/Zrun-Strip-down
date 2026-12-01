package com.baidu.navisdk.p159ui.widget;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes3.dex */
public class LoadingAnimViewNew extends FrameLayout {
    public int backAnimId;
    private AnimatorSet backAnimSet;
    private View backCircle;
    public int backColor;
    public int backWidth;
    public int centerAnimId;
    private ImageView centerImage;
    private AnimatorSet centerImageAnimSet;
    public int centerImageId;
    private Drawable centerImageSrc;
    private int centerImageWidth;
    private final Context context;
    private boolean isAttachToWindow;
    public boolean isAutoStart;
    private boolean isNeedReapte;

    public LoadingAnimViewNew(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.isAttachToWindow = false;
        this.context = context;
        init(context, attributeSet, i10);
    }

    private void init(Context context, AttributeSet attributeSet, int i10) {
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C4662R.layout.nsdk_layout_route_result_loading_view, this);
        this.backCircle = findViewById(C4662R.id.back_circle);
        this.centerImage = (ImageView) findViewById(C4662R.id.center_image);
        setInitAttr(attributeSet, i10);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(this.backColor);
        this.backCircle.setBackgroundDrawable(gradientDrawable);
        this.centerImageSrc = getResources().getDrawable(this.centerImageId);
        this.centerImage.setImageDrawable(getResources().getDrawable(this.centerImageId));
    }

    private void playAnim() {
        try {
            AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(this.context, this.centerAnimId);
            this.centerImageAnimSet = animatorSet;
            animatorSet.setTarget(this.centerImage);
            this.centerImageAnimSet.setStartDelay(300L);
            this.centerImageAnimSet.addListener(new AnimatorListenerAdapter() { // from class: com.baidu.navisdk.ui.widget.LoadingAnimViewNew.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (!LoadingAnimViewNew.this.isNeedReapte || LoadingAnimViewNew.this.backAnimSet == null) {
                        return;
                    }
                    LoadingAnimViewNew.this.backAnimSet.start();
                }
            });
            AnimatorSet animatorSet2 = (AnimatorSet) AnimatorInflater.loadAnimator(this.context, this.backAnimId);
            this.backAnimSet = animatorSet2;
            animatorSet2.setTarget(this.backCircle);
            this.backAnimSet.addListener(new AnimatorListenerAdapter() { // from class: com.baidu.navisdk.ui.widget.LoadingAnimViewNew.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (!LoadingAnimViewNew.this.isNeedReapte || LoadingAnimViewNew.this.centerImageAnimSet == null) {
                        return;
                    }
                    LoadingAnimViewNew.this.centerImageAnimSet.start();
                }
            });
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38108a("LoadingAnimViewNew playAnim exception!", e10);
            }
        }
    }

    private void setViewSize(int i10, int i11) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.centerImage.getLayoutParams());
        layoutParams.height = i11;
        layoutParams.width = i11;
        layoutParams.gravity = 17;
        this.centerImage.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.backCircle.getLayoutParams());
        layoutParams2.height = i10;
        layoutParams2.width = i10;
        layoutParams2.gravity = 17;
        this.backCircle.setLayoutParams(layoutParams2);
    }

    private void stopAnim() {
        AnimatorSet animatorSet = this.backAnimSet;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.backAnimSet.cancel();
            this.backAnimSet = null;
        }
        AnimatorSet animatorSet2 = this.centerImageAnimSet;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
            this.centerImageAnimSet.cancel();
            this.centerImageAnimSet = null;
        }
    }

    public boolean isRunning() {
        AnimatorSet animatorSet = this.backAnimSet;
        if (animatorSet == null || this.centerImageAnimSet == null) {
            return false;
        }
        return animatorSet.isRunning() || this.centerImageAnimSet.isRunning();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttachToWindow = true;
        if (this.isAutoStart && isShown()) {
            start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isAttachToWindow = false;
        if (this.isAutoStart) {
            stop();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        setExactlySize(i10, i11);
        super.onMeasure(i10, i11);
        int iMin = Math.min(this.centerImageSrc.getIntrinsicWidth(), this.centerImageSrc.getIntrinsicHeight());
        this.centerImageWidth = iMin;
        setViewSize(this.backWidth, iMin);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (this.isAutoStart && this.isAttachToWindow) {
            if (i10 == 0 && isShown()) {
                start();
            } else {
                stop();
            }
        }
    }

    public void setExactlySize(int i10, int i11) {
        this.backWidth = Math.min(getMeasuredHeight(), getMeasuredWidth()) / 2;
    }

    public void setInitAttr(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.context.obtainStyledAttributes(attributeSet, C4662R.styleable.RouteResultLoadingAnim, i10, 0);
        this.backColor = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.RouteResultLoadingAnim_nsdk_backColor, Color.parseColor("#5088FF"));
        this.centerImageId = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.RouteResultLoadingAnim_nsdk_centerImage, C4662R.drawable.dialog_loading_45);
        this.isAutoStart = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.RouteResultLoadingAnim_nsdk_autoStart, true);
        this.centerAnimId = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.RouteResultLoadingAnim_nsdk_centerAnim, C4662R.anim.normal_center_image_set);
        this.backAnimId = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.RouteResultLoadingAnim_nsdk_backAnim, C4662R.anim.normal_back_circle_set);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void start() {
        if (this.isNeedReapte) {
            return;
        }
        playAnim();
        this.isNeedReapte = true;
        AnimatorSet animatorSet = this.backAnimSet;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    public void stop() {
        if (this.isNeedReapte) {
            this.isNeedReapte = false;
            stopAnim();
        }
    }

    public LoadingAnimViewNew(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoadingAnimViewNew(Context context) {
        this(context, null);
    }
}
