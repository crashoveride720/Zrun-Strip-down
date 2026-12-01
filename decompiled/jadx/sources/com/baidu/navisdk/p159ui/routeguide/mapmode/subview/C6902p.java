package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.C1167l;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.speed.interval.RGMMIntervalSpeedBgView;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.voicelib.llm.LlmConfig;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.p */
/* JADX INFO: loaded from: classes3.dex */
public class C6902p {

    /* JADX INFO: renamed from: a */
    private ObjectAnimator f33155a;

    /* JADX INFO: renamed from: b */
    private ValueAnimator f33156b;

    /* JADX INFO: renamed from: c */
    private View f33157c;

    /* JADX INFO: renamed from: d */
    private View f33158d;

    /* JADX INFO: renamed from: e */
    private View f33159e;

    /* JADX INFO: renamed from: f */
    private View f33160f;

    /* JADX INFO: renamed from: g */
    private View f33161g;

    /* JADX INFO: renamed from: h */
    private View f33162h;

    /* JADX INFO: renamed from: i */
    private Context f33163i;

    /* JADX INFO: renamed from: j */
    private i f33164j;

    /* JADX INFO: renamed from: k */
    private AnimatorSet f33165k;

    /* JADX INFO: renamed from: l */
    private int f33166l;

    /* JADX INFO: renamed from: m */
    private int f33167m;

    /* JADX INFO: renamed from: n */
    private int f33168n;

    /* JADX INFO: renamed from: o */
    private int f33169o;

    /* JADX INFO: renamed from: p */
    private int f33170p;

    /* JADX INFO: renamed from: q */
    private volatile boolean f33171q;

    /* JADX INFO: renamed from: r */
    private volatile boolean f33172r;

    /* JADX INFO: renamed from: s */
    private int f33173s = 0;

    /* JADX INFO: renamed from: t */
    private int f33174t = 0;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.p$a */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ h f33175a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f33176b;

        public a(h hVar, int i10) {
            this.f33175a = hVar;
            this.f33176b = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMIntervalCameraAnimHelper", "startBtnAnim->onAnimationCancel,animType=" + this.f33175a);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (C6902p.this.f33164j != null) {
                C6902p.this.f33164j.mo29415a(this.f33176b, this.f33175a);
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("startBtnAnim->onAnimationEnd,animType=");
                sb2.append(this.f33175a);
                sb2.append(", mRootView:");
                sb2.append(C6902p.this.f33160f == null ? "null" : Boolean.valueOf(C6902p.this.f33160f.isShown()));
                enumC7268i.m38122e("RGMMIntervalCameraAnimHelper", sb2.toString());
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMIntervalCameraAnimHelper", "startBtnAnim->onAnimationStart,animType=" + this.f33175a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.p$b */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f33178a;

        public b(int i10) {
            this.f33178a = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (C6902p.this.f33161g == null || !(C6902p.this.f33161g instanceof RGMMIntervalSpeedBgView)) {
                return;
            }
            ((RGMMIntervalSpeedBgView) C6902p.this.f33161g).m37768a(iIntValue, this.f33178a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.p$c */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c(C6902p c6902p) {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((Float) valueAnimator.getAnimatedValue("alpha")).getClass();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.p$d */
    public class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ h f33180a;

        public d(h hVar) {
            this.f33180a = hVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMIntervalCameraAnimHelper", "getLimitSpeedViewAlphaAnim end");
            }
            if (C6902p.this.f33158d != null) {
                h hVar = this.f33180a;
                h hVar2 = h.ENTER;
                C6902p c6902p = C6902p.this;
                if (hVar == hVar2) {
                    c6902p.f33158d.setVisibility(0);
                    C6902p.this.f33158d.setAlpha(1.0f);
                } else {
                    c6902p.f33158d.setVisibility(0);
                    C6902p.this.f33158d.setAlpha(LlmConfig.TEMPERATURE_MIN);
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMIntervalCameraAnimHelper", "getLimitSpeedViewAlphaAnim start");
            }
            if (C6902p.this.f33158d != null) {
                h hVar = this.f33180a;
                h hVar2 = h.ENTER;
                C6902p c6902p = C6902p.this;
                if (hVar == hVar2) {
                    c6902p.f33158d.setVisibility(0);
                    C6902p.this.f33158d.setAlpha(LlmConfig.TEMPERATURE_MIN);
                } else {
                    c6902p.f33158d.setVisibility(0);
                    C6902p.this.f33158d.setAlpha(1.0f);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.p$e */
    public class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ h f33182a;

        public e(h hVar) {
            this.f33182a = hVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (C6902p.this.f33157c != null) {
                h hVar = this.f33182a;
                h hVar2 = h.ENTER;
                C6902p c6902p = C6902p.this;
                if (hVar == hVar2) {
                    c6902p.f33157c.setVisibility(0);
                    C6902p.this.f33157c.setAlpha(1.0f);
                } else {
                    c6902p.f33157c.setVisibility(0);
                    C6902p.this.f33157c.setAlpha(LlmConfig.TEMPERATURE_MIN);
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            if (C6902p.this.f33157c != null) {
                h hVar = this.f33182a;
                h hVar2 = h.ENTER;
                C6902p c6902p = C6902p.this;
                if (hVar == hVar2) {
                    c6902p.f33157c.setVisibility(0);
                    C6902p.this.f33157c.setAlpha(LlmConfig.TEMPERATURE_MIN);
                } else {
                    c6902p.f33157c.setVisibility(0);
                    C6902p.this.f33157c.setAlpha(1.0f);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.p$f */
    public class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ h f33184a;

        public f(h hVar) {
            this.f33184a = hVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("getTranslationAnim", "getTranslationAnim,end:" + this.f33184a);
            }
            C6378a c6378a = C6378a.f29433a;
            if (!c6378a.m31108i() || !c6378a.m31110k()) {
                C7080b.m37787a(C6902p.this.f33159e, C4662R.drawable.bnav_interval_3d_bg_bottom);
            }
            if (this.f33184a != h.ENTER || C6902p.this.f33162h == null) {
                return;
            }
            C6902p.this.f33162h.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("getTranslationAnim", "getTranslationAnim,start:" + this.f33184a);
            }
            C6902p.this.f33159e.setBackground(null);
            h hVar = this.f33184a;
            h hVar2 = h.ENTER;
            C6902p c6902p = C6902p.this;
            if (hVar == hVar2) {
                c6902p.f33171q = false;
                C6902p.this.f33155a = null;
                if (C6902p.this.f33162h != null) {
                    C6902p.this.f33162h.setVisibility(4);
                }
                if (C6902p.this.f33158d != null) {
                    C6902p.this.f33158d.setVisibility(0);
                    C6902p.this.f33158d.setAlpha(LlmConfig.TEMPERATURE_MIN);
                    return;
                }
                return;
            }
            c6902p.f33156b = null;
            C6902p.this.f33172r = false;
            if (C6902p.this.f33162h != null) {
                C6902p.this.f33162h.setVisibility(4);
            }
            if (C6902p.this.f33157c != null) {
                C6902p.this.f33157c.setVisibility(0);
                C6902p.this.f33157c.setAlpha(1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.p$g */
    public class g implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f33186a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ h f33187b;

        public g(int i10, h hVar) {
            this.f33186a = i10;
            this.f33187b = hVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int dimensionPixelOffset;
            String str;
            int i10 = this.f33186a;
            C6902p c6902p = C6902p.this;
            if (i10 == 1) {
                dimensionPixelOffset = c6902p.f33163i.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_61dp);
                str = "TranslationY";
            } else {
                dimensionPixelOffset = c6902p.f33163i.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_61dp);
                str = "TranslationX";
            }
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue(str)).floatValue();
            if (this.f33187b == h.ENTER) {
                if (Math.abs(fFloatValue) >= dimensionPixelOffset || C6902p.this.f33171q) {
                    return;
                }
                C6902p.this.f33171q = true;
                C6902p c6902p2 = C6902p.this;
                c6902p2.f33156b = c6902p2.m36065e(this.f33186a, this.f33187b);
                C6902p.this.f33156b.start();
                return;
            }
            if (Math.abs(fFloatValue) <= dimensionPixelOffset || C6902p.this.f33172r) {
                return;
            }
            C6902p.this.f33172r = true;
            C6902p c6902p3 = C6902p.this;
            c6902p3.f33155a = c6902p3.m36055b(this.f33186a, this.f33187b);
            C6902p.this.f33155a.start();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.p$h */
    public enum h {
        ENTER,
        EXIT
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.p$i */
    public interface i {
        /* JADX INFO: renamed from: a */
        void mo29415a(int i10, h hVar);
    }

    /* JADX INFO: renamed from: c */
    private ObjectAnimator m36059c(int i10, h hVar) {
        h hVar2 = h.ENTER;
        float f10 = 1.0f;
        float f11 = LlmConfig.TEMPERATURE_MIN;
        if (hVar == hVar2) {
            f11 = 1.0f;
            f10 = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f33161g, "alpha", f10, f11);
        objectAnimatorOfFloat.setDuration(this.f33170p);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: d */
    private ValueAnimator m36062d(int i10, h hVar) {
        int i11;
        if (i10 == 1) {
            i11 = this.f33173s;
        } else {
            int dimensionPixelOffset = this.f33163i.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_12dp);
            int width = this.f33157c.getWidth() + this.f33159e.getWidth() + this.f33158d.getWidth();
            int i12 = this.f33174t;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMIntervalCameraAnimHelper", "land width = " + i12 + " viewWidth = " + (width + dimensionPixelOffset));
            }
            i11 = i12;
        }
        int dimensionPixelOffset2 = this.f33163i.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_76dp);
        if (hVar == h.ENTER) {
            dimensionPixelOffset2 = i11;
            i11 = dimensionPixelOffset2;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i11, dimensionPixelOffset2);
        valueAnimatorOfInt.setDuration(this.f33170p);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new b(i10));
        return valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public ObjectAnimator m36065e(int i10, h hVar) {
        h hVar2 = h.ENTER;
        float f10 = 1.0f;
        float f11 = LlmConfig.TEMPERATURE_MIN;
        if (hVar == hVar2) {
            f11 = 1.0f;
            f10 = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f33158d, "alpha", f10, f11);
        objectAnimatorOfFloat.setDuration(this.f33167m);
        objectAnimatorOfFloat.setStartDelay(this.f33166l);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.addUpdateListener(new c(this));
        objectAnimatorOfFloat.addListener(new d(hVar));
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: f */
    private ObjectAnimator m36067f(int i10, h hVar) {
        int iM37805e;
        String str;
        if (i10 == 1) {
            iM37805e = C7080b.m37805e(C4662R.dimen.navi_dimens_123dp);
            str = "TranslationY";
        } else {
            iM37805e = C7080b.m37805e(C4662R.dimen.navi_dimens_126dp);
            str = "TranslationX";
        }
        h hVar2 = h.ENTER;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        float f11 = -iM37805e;
        if (hVar == hVar2) {
            f10 = f11;
            f11 = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f33159e, str, f10, f11);
        objectAnimatorOfFloat.setDuration(this.f33170p);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.addListener(new f(hVar));
        objectAnimatorOfFloat.addUpdateListener(new g(i10, hVar));
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: a */
    public void m36078a(Context context, View... viewArr) {
        this.f33163i = context;
        if (viewArr != null && viewArr.length == 6 && context != null) {
            this.f33161g = viewArr[0];
            this.f33158d = viewArr[1];
            this.f33157c = viewArr[2];
            this.f33159e = viewArr[3];
            this.f33160f = viewArr[4];
            this.f33162h = viewArr[5];
        } else if (EnumC7268i.PRO_NAV.m38120d()) {
            C16412h0.m82600a("参数错误");
            return;
        }
        this.f33165k = null;
        if (this.f33173s == 0) {
            this.f33173s = this.f33163i.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_199dp);
        }
        if (this.f33174t == 0) {
            this.f33174t = this.f33163i.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_208dp);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m36080b() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMIntervalCameraAnimHelper", "stopBtnAnim ,animatorSet:");
        }
        AnimatorSet animatorSet = this.f33165k;
        if (animatorSet != null) {
            animatorSet.end();
        }
        ValueAnimator valueAnimator = this.f33156b;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMIntervalCameraAnimHelper", "stopBtnAnim ,limitSpeedAlphaAnim end");
            }
            this.f33156b.end();
        }
        ObjectAnimator objectAnimator = this.f33155a;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMIntervalCameraAnimHelper", "stopBtnAnim ,aveViewAlphaAnim end");
            }
            this.f33155a.end();
        }
        View view = this.f33157c;
        if (view != null) {
            view.clearAnimation();
        }
        View view2 = this.f33161g;
        if (view2 != null) {
            view2.clearAnimation();
        }
        View view3 = this.f33158d;
        if (view3 != null) {
            view3.clearAnimation();
        }
        View view4 = this.f33159e;
        if (view4 != null) {
            view4.clearAnimation();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m36082c(int i10) {
        m36077a(i10, h.ENTER);
    }

    /* JADX INFO: renamed from: c */
    private void m36060c() {
        this.f33170p = 750;
        this.f33168n = 0;
        this.f33169o = 375;
        this.f33166l = 0;
        this.f33167m = C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION;
    }

    /* JADX INFO: renamed from: a */
    public void m36079a(i iVar) {
        this.f33164j = iVar;
    }

    /* JADX INFO: renamed from: a */
    public void m36077a(int i10, h hVar) {
        h hVar2 = h.ENTER;
        if (hVar == hVar2) {
            m36060c();
        } else {
            m36064d();
        }
        this.f33165k = new AnimatorSet();
        ObjectAnimator objectAnimatorM36067f = m36067f(i10, hVar);
        ObjectAnimator objectAnimatorM36059c = m36059c(i10, hVar);
        ValueAnimator valueAnimatorM36062d = m36062d(i10, hVar);
        this.f33165k.addListener(new a(hVar, i10));
        if (hVar == hVar2) {
            this.f33165k.play(objectAnimatorM36059c).with(valueAnimatorM36062d).with(objectAnimatorM36067f).with(m36055b(i10, hVar));
        } else {
            this.f33165k.play(objectAnimatorM36059c).with(valueAnimatorM36062d).with(objectAnimatorM36067f).with(m36065e(i10, hVar));
        }
        this.f33165k.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public ObjectAnimator m36055b(int i10, h hVar) {
        h hVar2 = h.ENTER;
        float f10 = 1.0f;
        float f11 = LlmConfig.TEMPERATURE_MIN;
        if (hVar == hVar2) {
            f11 = 1.0f;
            f10 = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f33157c, "alpha", f10, f11);
        objectAnimatorOfFloat.setDuration(this.f33169o);
        objectAnimatorOfFloat.setStartDelay(this.f33168n);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.addListener(new e(hVar));
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: b */
    public void m36081b(int i10) {
        this.f33173s = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m36075a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMIntervalCameraAnimHelper", "stopBtnAnim ,release");
        }
        AnimatorSet animatorSet = this.f33165k;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f33165k = null;
        }
        ValueAnimator valueAnimator = this.f33156b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ObjectAnimator objectAnimator = this.f33155a;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = this.f33157c;
        if (view != null) {
            view.clearAnimation();
        }
        View view2 = this.f33161g;
        if (view2 != null) {
            view2.clearAnimation();
        }
        View view3 = this.f33158d;
        if (view3 != null) {
            view3.clearAnimation();
        }
        View view4 = this.f33159e;
        if (view4 != null) {
            view4.clearAnimation();
        }
        this.f33164j = null;
    }

    /* JADX INFO: renamed from: d */
    private void m36064d() {
        this.f33170p = 750;
        this.f33166l = 0;
        this.f33167m = 375;
        this.f33168n = 0;
        this.f33169o = C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION;
    }

    /* JADX INFO: renamed from: a */
    public void m36076a(int i10) {
        View view = this.f33161g;
        if (view == null || !(view instanceof RGMMIntervalSpeedBgView)) {
            return;
        }
        ((RGMMIntervalSpeedBgView) view).m37768a(this.f33173s, i10);
    }

    /* JADX INFO: renamed from: d */
    public void m36083d(int i10) {
        m36077a(i10, h.EXIT);
    }
}
