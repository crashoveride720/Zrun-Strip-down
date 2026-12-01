package com.baidu.navisdk.p159ui.widget.likebutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.zijun.voicelib.llm.LlmConfig;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes3.dex */
public class LikeButton extends FrameLayout {
    private float animationScaleFactor;
    private AnimatorSet animatorSet;
    private int circleEndColor;
    private int circleStartColor;
    private CircleView circleView;
    private Icon currentIcon;
    private int dotPrimaryColor;
    private int dotSecondaryColor;
    private DotsView dotsView;
    private ImageView icon;
    private boolean isChecked;
    private boolean isEnabled;
    private Drawable likeDrawable;
    private OnLikeListener likeListener;
    private Drawable unLikeDrawable;
    private static final DecelerateInterpolator DECCELERATE_INTERPOLATOR = new DecelerateInterpolator();
    private static final AccelerateDecelerateInterpolator ACCELERATE_DECELERATE_INTERPOLATOR = new AccelerateDecelerateInterpolator();
    private static final OvershootInterpolator OVERSHOOT_INTERPOLATOR = new OvershootInterpolator(4.0f);

    public LikeButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        if (isInEditMode()) {
            return;
        }
        init(context, attributeSet, i10);
    }

    private Drawable getDrawableFromResource(TypedArray typedArray, int i10) {
        int resourceId = typedArray.getResourceId(i10, -1);
        if (-1 != resourceId) {
            return C14715a.m76423d(getContext(), resourceId);
        }
        return null;
    }

    private void init(Context context, AttributeSet attributeSet, int i10) {
        LayoutInflater.from(getContext()).inflate(C4662R.layout.nsdk_likeview, (ViewGroup) this, true);
        this.icon = (ImageView) findViewById(C4662R.id.icon);
        this.dotsView = (DotsView) findViewById(C4662R.id.dots);
        this.circleView = (CircleView) findViewById(C4662R.id.circle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.LikeButton, i10, 0);
        Drawable drawableFromResource = getDrawableFromResource(typedArrayObtainStyledAttributes, C4662R.styleable.LikeButton_nsdk_bn_like_drawable);
        this.likeDrawable = drawableFromResource;
        if (drawableFromResource != null) {
            setLikeDrawable(drawableFromResource);
        }
        Drawable drawableFromResource2 = getDrawableFromResource(typedArrayObtainStyledAttributes, C4662R.styleable.LikeButton_nsdk_bn_unlike_drawable);
        this.unLikeDrawable = drawableFromResource2;
        if (drawableFromResource2 != null) {
            setUnlikeDrawable(drawableFromResource2);
        }
        int color = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.LikeButton_nsdk_bn_circle_start_color, 0);
        this.circleStartColor = color;
        if (color != 0) {
            this.circleView.setStartColor(color);
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.LikeButton_nsdk_bn_circle_end_color, 0);
        this.circleEndColor = color2;
        if (color2 != 0) {
            this.circleView.setEndColor(color2);
        }
        this.dotPrimaryColor = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.LikeButton_nsdk_bn_dots_primary_color, 0);
        int color3 = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.LikeButton_nsdk_bn_dots_secondary_color, 0);
        this.dotSecondaryColor = color3;
        int i11 = this.dotPrimaryColor;
        if (i11 != 0 && color3 != 0) {
            this.dotsView.setColors(i11, color3);
        }
        if (this.likeDrawable == null && this.unLikeDrawable == null && this.currentIcon != null) {
            setIcon();
        }
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.LikeButton_nsdk_bn_is_enabled, true));
        Boolean boolValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.LikeButton_nsdk_bn_liked, false));
        setAnimationScaleFactor(typedArrayObtainStyledAttributes.getFloat(C4662R.styleable.LikeButton_nsdk_bn_anim_scale_factor, 3.0f));
        setLiked(boolValueOf);
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean isLiked() {
        return this.isChecked;
    }

    public void setAnimationScaleFactor(float f10) {
        this.animationScaleFactor = f10;
    }

    public void setCircleEndColorRes(int i10) {
        int iM76421b = C14715a.m76421b(getContext(), i10);
        this.circleEndColor = iM76421b;
        this.circleView.setEndColor(iM76421b);
    }

    public void setCircleStartColorInt(int i10) {
        this.circleStartColor = i10;
        this.circleView.setStartColor(i10);
    }

    public void setCircleStartColorRes(int i10) {
        int iM76421b = C14715a.m76421b(getContext(), i10);
        this.circleStartColor = iM76421b;
        this.circleView.setStartColor(iM76421b);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        this.isEnabled = z10;
    }

    public void setExplodingDotColorsInt(int i10, int i11) {
        this.dotsView.setColors(i10, i11);
    }

    public void setExplodingDotColorsRes(int i10, int i11) {
        this.dotsView.setColors(C14715a.m76421b(getContext(), i10), C14715a.m76421b(getContext(), i11));
    }

    public void setIcon() {
        setLikeDrawableRes(this.currentIcon.getOnIconResourceId());
        setUnlikeDrawableRes(this.currentIcon.getOffIconResourceId());
        this.icon.setImageDrawable(this.unLikeDrawable);
    }

    public void setLikeDrawable(Drawable drawable) {
        this.likeDrawable = drawable;
        if (this.isChecked) {
            this.icon.setImageDrawable(drawable);
        }
    }

    public void setLikeDrawableRes(int i10) {
        Drawable drawableM76423d = C14715a.m76423d(getContext(), i10);
        this.likeDrawable = drawableM76423d;
        if (this.isChecked) {
            this.icon.setImageDrawable(drawableM76423d);
        }
    }

    public void setLiked(Boolean bool) {
        if (bool.booleanValue()) {
            this.isChecked = true;
            this.icon.setImageDrawable(this.likeDrawable);
        } else {
            this.isChecked = false;
            this.icon.setImageDrawable(this.unLikeDrawable);
        }
    }

    public void setOnLikeListener(OnLikeListener onLikeListener) {
        this.likeListener = onLikeListener;
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.unLikeDrawable = drawable;
        if (this.isChecked) {
            return;
        }
        this.icon.setImageDrawable(drawable);
    }

    public void setUnlikeDrawableRes(int i10) {
        Drawable drawableM76423d = C14715a.m76423d(getContext(), i10);
        this.unLikeDrawable = drawableM76423d;
        if (this.isChecked) {
            return;
        }
        this.icon.setImageDrawable(drawableM76423d);
    }

    public void trigger(boolean z10, boolean z11) {
        if (!z11) {
            setLiked(Boolean.valueOf(z10));
            return;
        }
        this.isChecked = z10;
        this.icon.setImageDrawable(z10 ? this.likeDrawable : this.unLikeDrawable);
        OnLikeListener onLikeListener = this.likeListener;
        if (onLikeListener != null) {
            if (this.isChecked) {
                onLikeListener.liked(this);
            } else {
                onLikeListener.unLiked(this);
            }
        }
        AnimatorSet animatorSet = this.animatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (this.isChecked) {
            this.icon.animate().cancel();
            this.icon.setScaleX(LlmConfig.TEMPERATURE_MIN);
            this.icon.setScaleY(LlmConfig.TEMPERATURE_MIN);
            this.circleView.setInnerCircleRadiusProgress(LlmConfig.TEMPERATURE_MIN);
            this.circleView.setOuterCircleRadiusProgress(LlmConfig.TEMPERATURE_MIN);
            this.dotsView.setCurrentProgress(LlmConfig.TEMPERATURE_MIN);
            this.animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.circleView, CircleView.OUTER_CIRCLE_RADIUS_PROGRESS, 0.1f, 1.0f);
            objectAnimatorOfFloat.setDuration(250L);
            DecelerateInterpolator decelerateInterpolator = DECCELERATE_INTERPOLATOR;
            objectAnimatorOfFloat.setInterpolator(decelerateInterpolator);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.circleView, CircleView.INNER_CIRCLE_RADIUS_PROGRESS, 0.1f, 1.0f);
            objectAnimatorOfFloat2.setDuration(200L);
            objectAnimatorOfFloat2.setStartDelay(200L);
            objectAnimatorOfFloat2.setInterpolator(decelerateInterpolator);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.icon, (Property<ImageView, Float>) ImageView.SCALE_Y, 0.2f, 1.0f);
            objectAnimatorOfFloat3.setDuration(350L);
            objectAnimatorOfFloat3.setStartDelay(250L);
            OvershootInterpolator overshootInterpolator = OVERSHOOT_INTERPOLATOR;
            objectAnimatorOfFloat3.setInterpolator(overshootInterpolator);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.icon, (Property<ImageView, Float>) ImageView.SCALE_X, 0.2f, 1.0f);
            objectAnimatorOfFloat4.setDuration(350L);
            objectAnimatorOfFloat4.setStartDelay(250L);
            objectAnimatorOfFloat4.setInterpolator(overshootInterpolator);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.dotsView, DotsView.DOTS_PROGRESS, LlmConfig.TEMPERATURE_MIN, 1.0f);
            objectAnimatorOfFloat5.setDuration(900L);
            objectAnimatorOfFloat5.setStartDelay(50L);
            objectAnimatorOfFloat5.setInterpolator(ACCELERATE_DECELERATE_INTERPOLATOR);
            this.animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
            this.animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.baidu.navisdk.ui.widget.likebutton.LikeButton.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    LikeButton.this.circleView.setInnerCircleRadiusProgress(LlmConfig.TEMPERATURE_MIN);
                    LikeButton.this.circleView.setOuterCircleRadiusProgress(LlmConfig.TEMPERATURE_MIN);
                    LikeButton.this.dotsView.setCurrentProgress(LlmConfig.TEMPERATURE_MIN);
                    LikeButton.this.icon.setScaleX(1.0f);
                    LikeButton.this.icon.setScaleY(1.0f);
                }
            });
            this.animatorSet.start();
        }
    }

    public LikeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LikeButton(Context context) {
        this(context, null);
    }
}
