package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0762c1;
import com.google.android.material.R$id;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p333ff.C13670a;
import p333ff.C13671b;
import p333ff.C13672c;
import p333ff.C13673d;
import p333ff.C13674e;
import p333ff.C13677h;
import p333ff.C13678i;
import p333ff.C13679j;
import p334fg.C13681a;
import p334fg.C13682b;
import p480mf.C15981a;
import p480mf.C15983c;
import p480mf.InterfaceC15984d;
import p614rp.C18248r0;
import p659uf.C19075a;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c */
    public final Rect f63927c;

    /* JADX INFO: renamed from: d */
    public final RectF f63928d;

    /* JADX INFO: renamed from: e */
    public final RectF f63929e;

    /* JADX INFO: renamed from: f */
    public final int[] f63930f;

    /* JADX INFO: renamed from: g */
    public float f63931g;

    /* JADX INFO: renamed from: h */
    public float f63932h;

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$a */
    public class C10541a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f63933a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f63934b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f63935c;

        public C10541a(boolean z10, View view, View view2) {
            this.f63933a = z10;
            this.f63934b = view;
            this.f63935c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f63933a) {
                return;
            }
            this.f63934b.setVisibility(4);
            this.f63935c.setAlpha(1.0f);
            this.f63935c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f63933a) {
                this.f63934b.setVisibility(0);
                this.f63935c.setAlpha(LlmConfig.TEMPERATURE_MIN);
                this.f63935c.setVisibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$b */
    public class C10542b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f63937a;

        public C10542b(View view) {
            this.f63937a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f63937a.invalidate();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$c */
    public class C10543c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC15984d f63939a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Drawable f63940b;

        public C10543c(InterfaceC15984d interfaceC15984d, Drawable drawable) {
            this.f63939a = interfaceC15984d;
            this.f63940b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f63939a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f63939a.setCircularRevealOverlayDrawable(this.f63940b);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$d */
    public class C10544d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC15984d f63942a;

        public C10544d(InterfaceC15984d interfaceC15984d) {
            this.f63942a = interfaceC15984d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC15984d.e revealInfo = this.f63942a.getRevealInfo();
            revealInfo.f84657c = Float.MAX_VALUE;
            this.f63942a.setRevealInfo(revealInfo);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.transformation.FabTransformationBehavior$e */
    public static class C10545e {

        /* JADX INFO: renamed from: a */
        public C13677h f63944a;

        /* JADX INFO: renamed from: b */
        public C13679j f63945b;
    }

    public FabTransformationBehavior() {
        this.f63927c = new Rect();
        this.f63928d = new RectF();
        this.f63929e = new RectF();
        this.f63930f = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* JADX INFO: renamed from: N */
    public AnimatorSet mo61555N(View view, View view2, boolean z10, boolean z11) {
        C10545e c10545eMo61576i0 = mo61576i0(view2.getContext(), z10);
        if (z10) {
            this.f63931g = view.getTranslationX();
            this.f63932h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m61569b0(view, view2, z10, z11, c10545eMo61576i0, arrayList, arrayList2);
        RectF rectF = this.f63928d;
        m61574g0(view, view2, z10, z11, c10545eMo61576i0, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        m61568a0(view, view2, z10, c10545eMo61576i0, arrayList);
        m61571d0(view, view2, z10, z11, c10545eMo61576i0, arrayList, arrayList2);
        m61570c0(view, view2, z10, z11, c10545eMo61576i0, fWidth, fHeight, arrayList, arrayList2);
        m61567Z(view, view2, z10, z11, c10545eMo61576i0, arrayList, arrayList2);
        m61566Y(view, view2, z10, z11, c10545eMo61576i0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        C13671b.m72989a(animatorSet, arrayList);
        animatorSet.addListener(new C10541a(z10, view2, view));
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            animatorSet.addListener(arrayList2.get(i10));
        }
        return animatorSet;
    }

    /* JADX INFO: renamed from: O */
    public final ViewGroup m61556O(View view) {
        View viewFindViewById = view.findViewById(R$id.mtrl_child_content_container);
        if (viewFindViewById != null) {
            return m61577j0(viewFindViewById);
        }
        return ((view instanceof C13682b) || (view instanceof C13681a)) ? m61577j0(((ViewGroup) view).getChildAt(0)) : m61577j0(view);
    }

    /* JADX INFO: renamed from: P */
    public final void m61557P(View view, C10545e c10545e, C13678i c13678i, C13678i c13678i2, float f10, float f11, float f12, float f13, RectF rectF) {
        float fM61564W = m61564W(c10545e, c13678i, f10, f12);
        float fM61564W2 = m61564W(c10545e, c13678i2, f11, f13);
        Rect rect = this.f63927c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f63928d;
        rectF2.set(rect);
        RectF rectF3 = this.f63929e;
        m61565X(view, rectF3);
        rectF3.offset(fM61564W, fM61564W2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* JADX INFO: renamed from: Q */
    public final void m61558Q(View view, RectF rectF) {
        m61565X(view, rectF);
        rectF.offset(this.f63931g, this.f63932h);
    }

    /* JADX INFO: renamed from: R */
    public final Pair<C13678i, C13678i> m61559R(float f10, float f11, boolean z10, C10545e c10545e) {
        C13678i c13678iM73002e;
        C13678i c13678iM73002e2;
        if (f10 == LlmConfig.TEMPERATURE_MIN || f11 == LlmConfig.TEMPERATURE_MIN) {
            c13678iM73002e = c10545e.f63944a.m73002e("translationXLinear");
            c13678iM73002e2 = c10545e.f63944a.m73002e("translationYLinear");
        } else if ((!z10 || f11 >= LlmConfig.TEMPERATURE_MIN) && (z10 || f11 <= LlmConfig.TEMPERATURE_MIN)) {
            c13678iM73002e = c10545e.f63944a.m73002e("translationXCurveDownwards");
            c13678iM73002e2 = c10545e.f63944a.m73002e("translationYCurveDownwards");
        } else {
            c13678iM73002e = c10545e.f63944a.m73002e("translationXCurveUpwards");
            c13678iM73002e2 = c10545e.f63944a.m73002e("translationYCurveUpwards");
        }
        return new Pair<>(c13678iM73002e, c13678iM73002e2);
    }

    /* JADX INFO: renamed from: S */
    public final float m61560S(View view, View view2, C13679j c13679j) {
        RectF rectF = this.f63928d;
        RectF rectF2 = this.f63929e;
        m61558Q(view, rectF);
        m61565X(view2, rectF2);
        rectF2.offset(-m61562U(view, view2, c13679j), LlmConfig.TEMPERATURE_MIN);
        return rectF.centerX() - rectF2.left;
    }

    /* JADX INFO: renamed from: T */
    public final float m61561T(View view, View view2, C13679j c13679j) {
        RectF rectF = this.f63928d;
        RectF rectF2 = this.f63929e;
        m61558Q(view, rectF);
        m61565X(view2, rectF2);
        rectF2.offset(LlmConfig.TEMPERATURE_MIN, -m61563V(view, view2, c13679j));
        return rectF.centerY() - rectF2.top;
    }

    /* JADX INFO: renamed from: U */
    public final float m61562U(View view, View view2, C13679j c13679j) {
        float fCenterX;
        float fCenterX2;
        float f10;
        RectF rectF = this.f63928d;
        RectF rectF2 = this.f63929e;
        m61558Q(view, rectF);
        m61565X(view2, rectF2);
        int i10 = c13679j.f76493a & 7;
        if (i10 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else {
            if (i10 != 3) {
                if (i10 != 5) {
                    f10 = LlmConfig.TEMPERATURE_MIN;
                } else {
                    fCenterX = rectF2.right;
                    fCenterX2 = rectF.right;
                }
                return f10 + c13679j.f76494b;
            }
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        }
        f10 = fCenterX - fCenterX2;
        return f10 + c13679j.f76494b;
    }

    /* JADX INFO: renamed from: V */
    public final float m61563V(View view, View view2, C13679j c13679j) {
        float fCenterY;
        float fCenterY2;
        float f10;
        RectF rectF = this.f63928d;
        RectF rectF2 = this.f63929e;
        m61558Q(view, rectF);
        m61565X(view2, rectF2);
        int i10 = c13679j.f76493a & 112;
        if (i10 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else {
            if (i10 != 48) {
                if (i10 != 80) {
                    f10 = LlmConfig.TEMPERATURE_MIN;
                } else {
                    fCenterY = rectF2.bottom;
                    fCenterY2 = rectF.bottom;
                }
                return f10 + c13679j.f76495c;
            }
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        }
        f10 = fCenterY - fCenterY2;
        return f10 + c13679j.f76495c;
    }

    /* JADX INFO: renamed from: W */
    public final float m61564W(C10545e c10545e, C13678i c13678i, float f10, float f11) {
        long jM73010c = c13678i.m73010c();
        long jM73011d = c13678i.m73011d();
        C13678i c13678iM73002e = c10545e.f63944a.m73002e("expansion");
        return C13670a.m72986a(f10, f11, c13678i.m73012e().getInterpolation((((c13678iM73002e.m73010c() + c13678iM73002e.m73011d()) + 17) - jM73010c) / jM73011d));
    }

    /* JADX INFO: renamed from: X */
    public final void m61565X(View view, RectF rectF) {
        rectF.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, view.getWidth(), view.getHeight());
        int[] iArr = this.f63930f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* JADX INFO: renamed from: Y */
    public final void m61566Y(View view, View view2, boolean z10, boolean z11, C10545e c10545e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup viewGroupM61556O;
        ObjectAnimator objectAnimatorOfFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof InterfaceC15984d) && C15983c.f84650a == 0) || (viewGroupM61556O = m61556O(view2)) == null) {
                return;
            }
            if (z10) {
                if (!z11) {
                    C13673d.f76479a.set(viewGroupM61556O, Float.valueOf(LlmConfig.TEMPERATURE_MIN));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupM61556O, C13673d.f76479a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupM61556O, C13673d.f76479a, LlmConfig.TEMPERATURE_MIN);
            }
            c10545e.f63944a.m73002e("contentFade").m73009a(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Z */
    public final void m61567Z(View view, View view2, boolean z10, boolean z11, C10545e c10545e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof InterfaceC15984d) {
            InterfaceC15984d interfaceC15984d = (InterfaceC15984d) view2;
            int iM61575h0 = m61575h0(view);
            int i10 = 16777215 & iM61575h0;
            if (z10) {
                if (!z11) {
                    interfaceC15984d.setCircularRevealScrimColor(iM61575h0);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(interfaceC15984d, InterfaceC15984d.d.f84654a, i10);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(interfaceC15984d, InterfaceC15984d.d.f84654a, iM61575h0);
            }
            objectAnimatorOfInt.setEvaluator(C13672c.m72990b());
            c10545e.f63944a.m73002e("color").m73009a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m61568a0(View view, View view2, boolean z10, C10545e c10545e, List<Animator> list) {
        float fM61562U = m61562U(view, view2, c10545e.f63945b);
        float fM61563V = m61563V(view, view2, c10545e.f63945b);
        Pair<C13678i, C13678i> pairM61559R = m61559R(fM61562U, fM61563V, z10, c10545e);
        C13678i c13678i = (C13678i) pairM61559R.first;
        C13678i c13678i2 = (C13678i) pairM61559R.second;
        Property property = View.TRANSLATION_X;
        if (!z10) {
            fM61562U = this.f63931g;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fM61562U);
        Property property2 = View.TRANSLATION_Y;
        if (!z10) {
            fM61563V = this.f63932h;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fM61563V);
        c13678i.m73009a(objectAnimatorOfFloat);
        c13678i2.m73009a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: b0 */
    public final void m61569b0(View view, View view2, boolean z10, boolean z11, C10545e c10545e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float fM4032v = C0762c1.m4032v(view2) - C0762c1.m4032v(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-fM4032v);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, LlmConfig.TEMPERATURE_MIN);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fM4032v);
        }
        c10545e.f63944a.m73002e("elevation").m73009a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c0 */
    public final void m61570c0(View view, View view2, boolean z10, boolean z11, C10545e c10545e, float f10, float f11, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animatorM81595a;
        if (view2 instanceof InterfaceC15984d) {
            InterfaceC15984d interfaceC15984d = (InterfaceC15984d) view2;
            float fM61560S = m61560S(view, view2, c10545e.f63945b);
            float fM61561T = m61561T(view, view2, c10545e.f63945b);
            ((FloatingActionButton) view).getContentRect(this.f63927c);
            float fWidth = this.f63927c.width() / 2.0f;
            C13678i c13678iM73002e = c10545e.f63944a.m73002e("expansion");
            if (z10) {
                if (!z11) {
                    interfaceC15984d.setRevealInfo(new InterfaceC15984d.e(fM61560S, fM61561T, fWidth));
                }
                if (z11) {
                    fWidth = interfaceC15984d.getRevealInfo().f84657c;
                }
                animatorM81595a = C15981a.m81595a(interfaceC15984d, fM61560S, fM61561T, C19075a.m92466b(fM61560S, fM61561T, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f10, f11));
                animatorM81595a.addListener(new C10544d(interfaceC15984d));
                m61573f0(view2, c13678iM73002e.m73010c(), (int) fM61560S, (int) fM61561T, fWidth, list);
            } else {
                float f12 = interfaceC15984d.getRevealInfo().f84657c;
                Animator animatorM81595a2 = C15981a.m81595a(interfaceC15984d, fM61560S, fM61561T, fWidth);
                int i10 = (int) fM61560S;
                int i11 = (int) fM61561T;
                m61573f0(view2, c13678iM73002e.m73010c(), i10, i11, f12, list);
                m61572e0(view2, c13678iM73002e.m73010c(), c13678iM73002e.m73011d(), c10545e.f63944a.m73003f(), i10, i11, fWidth, list);
                animatorM81595a = animatorM81595a2;
            }
            c13678iM73002e.m73009a(animatorM81595a);
            list.add(animatorM81595a);
            list2.add(C15981a.m81596b(interfaceC15984d));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d0 */
    public final void m61571d0(View view, View view2, boolean z10, boolean z11, C10545e c10545e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof InterfaceC15984d) && (view instanceof ImageView)) {
            InterfaceC15984d interfaceC15984d = (InterfaceC15984d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z10) {
                if (!z11) {
                    drawable.setAlpha(255);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, C13674e.f76480b, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, C13674e.f76480b, 255);
            }
            objectAnimatorOfInt.addUpdateListener(new C10542b(view2));
            c10545e.f63944a.m73002e("iconFade").m73009a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new C10543c(interfaceC15984d, drawable));
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m61572e0(View view, long j10, long j11, long j12, int i10, int i11, float f10, List<Animator> list) {
        long j13 = j10 + j11;
        if (j13 < j12) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            animatorCreateCircularReveal.setStartDelay(j13);
            animatorCreateCircularReveal.setDuration(j12 - j13);
            list.add(animatorCreateCircularReveal);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m61573f0(View view, long j10, int i10, int i11, float f10, List<Animator> list) {
        if (j10 > 0) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            animatorCreateCircularReveal.setStartDelay(0L);
            animatorCreateCircularReveal.setDuration(j10);
            list.add(animatorCreateCircularReveal);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m61574g0(View view, View view2, boolean z10, boolean z11, C10545e c10545e, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        C13678i c13678i;
        C13678i c13678i2;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fM61562U = m61562U(view, view2, c10545e.f63945b);
        float fM61563V = m61563V(view, view2, c10545e.f63945b);
        Pair<C13678i, C13678i> pairM61559R = m61559R(fM61562U, fM61563V, z10, c10545e);
        C13678i c13678i3 = (C13678i) pairM61559R.first;
        C13678i c13678i4 = (C13678i) pairM61559R.second;
        if (z10) {
            if (!z11) {
                view2.setTranslationX(-fM61562U);
                view2.setTranslationY(-fM61563V);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, LlmConfig.TEMPERATURE_MIN);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, LlmConfig.TEMPERATURE_MIN);
            c13678i = c13678i4;
            c13678i2 = c13678i3;
            m61557P(view2, c10545e, c13678i2, c13678i, -fM61562U, -fM61563V, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, rectF);
        } else {
            c13678i = c13678i4;
            c13678i2 = c13678i3;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fM61562U);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fM61563V);
        }
        c13678i2.m73009a(objectAnimatorOfFloat);
        c13678i.m73009a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: h0 */
    public final int m61575h0(View view) {
        ColorStateList colorStateListM4026s = C0762c1.m4026s(view);
        if (colorStateListM4026s != null) {
            return colorStateListM4026s.getColorForState(view.getDrawableState(), colorStateListM4026s.getDefaultColor());
        }
        return 0;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: i */
    public boolean mo3715i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            C18248r0.m88772a("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
            return false;
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    /* JADX INFO: renamed from: i0 */
    public abstract C10545e mo61576i0(Context context, boolean z10);

    /* JADX INFO: renamed from: j0 */
    public final ViewGroup m61577j0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: k */
    public void mo3717k(CoordinatorLayout.C0737f c0737f) {
        if (c0737f.f3658h == 0) {
            c0737f.f3658h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63927c = new Rect();
        this.f63928d = new RectF();
        this.f63929e = new RectF();
        this.f63930f = new int[2];
    }
}
