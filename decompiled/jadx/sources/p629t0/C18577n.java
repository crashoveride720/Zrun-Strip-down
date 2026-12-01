package p629t0;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.camera.core.ImageCapture;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Objects;
import p038c0.C2082p;
import p742y.C20303h1;

/* JADX INFO: renamed from: t0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C18577n extends View {

    /* JADX INFO: renamed from: a */
    public Window f94390a;

    /* JADX INFO: renamed from: b */
    public ImageCapture.InterfaceC0661g f94391b;

    /* JADX INFO: renamed from: t0.n$a */
    public class a implements ImageCapture.InterfaceC0661g {

        /* JADX INFO: renamed from: a */
        public float f94392a;

        /* JADX INFO: renamed from: b */
        public ValueAnimator f94393b;

        public a() {
        }

        @Override // androidx.camera.core.ImageCapture.InterfaceC0661g
        /* JADX INFO: renamed from: a */
        public void mo3073a(long j10, final ImageCapture.InterfaceC0662h interfaceC0662h) {
            C20303h1.m95784a("ScreenFlashView", "ScreenFlash#apply");
            this.f94392a = C18577n.this.getBrightness();
            C18577n.this.setBrightness(1.0f);
            ValueAnimator valueAnimator = this.f94393b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            C18577n c18577n = C18577n.this;
            Objects.requireNonNull(interfaceC0662h);
            this.f94393b = c18577n.m89990e(new Runnable() { // from class: t0.m
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC0662h.onCompleted();
                }
            });
        }

        @Override // androidx.camera.core.ImageCapture.InterfaceC0661g
        public void clear() {
            C20303h1.m95784a("ScreenFlashView", "ScreenFlash#clearScreenFlashUi");
            ValueAnimator valueAnimator = this.f94393b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f94393b = null;
            }
            C18577n.this.setAlpha(LlmConfig.TEMPERATURE_MIN);
            C18577n.this.setBrightness(this.f94392a);
        }
    }

    /* JADX INFO: renamed from: t0.n$b */
    public class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f94395a;

        public b(Runnable runnable) {
            this.f94395a = runnable;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C20303h1.m95784a("ScreenFlashView", "ScreenFlash#apply: onAnimationEnd");
            Runnable runnable = this.f94395a;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public C18577n(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        setBackgroundColor(-1);
        setAlpha(LlmConfig.TEMPERATURE_MIN);
        setElevation(Float.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m89986a(C18577n c18577n, ValueAnimator valueAnimator) {
        c18577n.getClass();
        C20303h1.m95784a("ScreenFlashView", "animateToFullOpacity: value = " + ((Float) valueAnimator.getAnimatedValue()).floatValue());
        c18577n.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getBrightness() {
        Window window = this.f94390a;
        if (window != null) {
            return window.getAttributes().screenBrightness;
        }
        C20303h1.m95786c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        return Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f10) {
        if (this.f94390a == null) {
            C20303h1.m95786c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f10)) {
            C20303h1.m95786c("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager.LayoutParams attributes = this.f94390a.getAttributes();
        attributes.screenBrightness = f10;
        this.f94390a.setAttributes(attributes);
        C20303h1.m95784a("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
    }

    private void setScreenFlashUiInfo(ImageCapture.InterfaceC0661g interfaceC0661g) {
        C20303h1.m95784a("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    /* JADX INFO: renamed from: e */
    public final ValueAnimator m89990e(Runnable runnable) {
        C20303h1.m95784a("ScreenFlashView", "animateToFullOpacity");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
        valueAnimatorOfFloat.setDuration(getVisibilityRampUpAnimationDurationMillis());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: t0.l
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C18577n.m89986a(this.f94388a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new b(runnable));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: f */
    public final void m89991f(Window window) {
        if (this.f94390a != window) {
            this.f94391b = window == null ? null : new a();
        }
    }

    public ImageCapture.InterfaceC0661g getScreenFlash() {
        return this.f94391b;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public void setController(AbstractC18564a abstractC18564a) {
        C2082p.m8933a();
    }

    public void setScreenFlashWindow(Window window) {
        C2082p.m8933a();
        m89991f(window);
        this.f94390a = window;
        setScreenFlashUiInfo(getScreenFlash());
    }

    public C18577n(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C18577n(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public C18577n(Context context) {
        this(context, null);
    }
}
