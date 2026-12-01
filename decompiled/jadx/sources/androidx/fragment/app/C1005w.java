package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC0807n0;
import androidx.fragment.R$animator;
import androidx.fragment.R$id;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.fragment.app.w */
/* JADX INFO: loaded from: classes.dex */
public class C1005w {
    /* JADX INFO: renamed from: a */
    public static int m5168a(Fragment fragment, boolean z10, boolean z11) {
        if (z11) {
            return z10 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim();
        }
        return z10 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    @SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: b */
    public static a m5169b(Context context, Fragment fragment, boolean z10, boolean z11) {
        Animator animatorLoadAnimator;
        int nextTransition = fragment.getNextTransition();
        int iM5168a = m5168a(fragment, z10, z11);
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getTag(R$id.visible_removing_fragment_view_tag) != null) {
            fragment.mContainer.setTag(R$id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z10, iM5168a);
        if (animationOnCreateAnimation != null) {
            return new a(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z10, iM5168a);
        if (animatorOnCreateAnimator != null) {
            return new a(animatorOnCreateAnimator);
        }
        if (iM5168a == 0 && nextTransition != 0) {
            iM5168a = m5171d(context, nextTransition, z10);
        }
        if (iM5168a != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iM5168a));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iM5168a);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e10) {
                    throw e10;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM5168a);
                        if (animatorLoadAnimator != null) {
                            return new a(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e11) {
                        if (zEquals) {
                            throw e11;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iM5168a);
                        if (animationLoadAnimation2 != null) {
                            return new a(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM5168a);
                if (animatorLoadAnimator != null) {
                    return new a(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static int m5170c(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: d */
    public static int m5171d(Context context, int i10, boolean z10) {
        if (i10 == 4097) {
            return z10 ? R$animator.fragment_open_enter : R$animator.fragment_open_exit;
        }
        if (i10 == 8194) {
            return z10 ? R$animator.fragment_close_enter : R$animator.fragment_close_exit;
        }
        if (i10 == 8197) {
            return z10 ? m5170c(context, R.attr.activityCloseEnterAnimation) : m5170c(context, R.attr.activityCloseExitAnimation);
        }
        if (i10 == 4099) {
            return z10 ? R$animator.fragment_fade_enter : R$animator.fragment_fade_exit;
        }
        if (i10 != 4100) {
            return -1;
        }
        return z10 ? m5170c(context, R.attr.activityOpenEnterAnimation) : m5170c(context, R.attr.activityOpenExitAnimation);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$b */
    public static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a */
        public final ViewGroup f4417a;

        /* JADX INFO: renamed from: b */
        public final View f4418b;

        /* JADX INFO: renamed from: c */
        public boolean f4419c;

        /* JADX INFO: renamed from: d */
        public boolean f4420d;

        /* JADX INFO: renamed from: e */
        public boolean f4421e;

        public b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f4421e = true;
            this.f4417a = viewGroup;
            this.f4418b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation) {
            this.f4421e = true;
            if (this.f4419c) {
                return !this.f4420d;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f4419c = true;
                ViewTreeObserverOnPreDrawListenerC0807n0.m4220a(this.f4417a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4419c || !this.f4421e) {
                this.f4417a.endViewTransition(this.f4418b);
                this.f4420d = true;
            } else {
                this.f4421e = false;
                this.f4417a.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation, float f10) {
            this.f4421e = true;
            if (this.f4419c) {
                return !this.f4420d;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f4419c = true;
                ViewTreeObserverOnPreDrawListenerC0807n0.m4220a(this.f4417a, this);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Animation f4415a;

        /* JADX INFO: renamed from: b */
        public final AnimatorSet f4416b;

        public a(Animator animator) {
            this.f4415a = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.f4416b = animatorSet;
            animatorSet.play(animator);
            if (animator != null) {
                return;
            }
            C18248r0.m88772a("Animator cannot be null");
            throw null;
        }

        public a(Animation animation) {
            this.f4415a = animation;
            this.f4416b = null;
            if (animation != null) {
                return;
            }
            C18248r0.m88772a("Animation cannot be null");
            throw null;
        }
    }
}
