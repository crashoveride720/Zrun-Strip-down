package tf;

import ag.C0214h;
import ag.C0218l;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import com.google.android.material.R$color;
import com.google.android.material.floatingactionbutton.C10383a;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import p402j1.C14715a;
import p630t1.C18595i;
import p757yf.C20665b;
import p783zf.InterfaceC21247b;

/* JADX INFO: renamed from: tf.b */
/* JADX INFO: loaded from: classes4.dex */
public class C18883b extends C10383a {

    /* JADX INFO: renamed from: O */
    public StateListAnimator f95999O;

    /* JADX INFO: renamed from: tf.b$a */
    public static class a extends C0214h {
        public a(C0218l c0218l) {
            super(c0218l);
        }

        @Override // ag.C0214h, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    public C18883b(FloatingActionButton floatingActionButton, InterfaceC21247b interfaceC21247b) {
        super(floatingActionButton, interfaceC21247b);
    }

    @Override // com.google.android.material.floatingactionbutton.C10383a
    /* JADX INFO: renamed from: A */
    public void mo60515A() {
    }

    @Override // com.google.android.material.floatingactionbutton.C10383a
    /* JADX INFO: renamed from: C */
    public void mo60517C() {
        m60548f0();
    }

    @Override // com.google.android.material.floatingactionbutton.C10383a
    /* JADX INFO: renamed from: E */
    public void mo60519E(int[] iArr) {
    }

    @Override // com.google.android.material.floatingactionbutton.C10383a
    /* JADX INFO: renamed from: F */
    public void mo60520F(float f10, float f11, float f12) {
        if (this.f63001w.getStateListAnimator() == this.f95999O) {
            StateListAnimator stateListAnimatorM91798j0 = m91798j0(f10, f11, f12);
            this.f95999O = stateListAnimatorM91798j0;
            this.f63001w.setStateListAnimator(stateListAnimatorM91798j0);
        }
        if (mo60540Z()) {
            m60548f0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C10383a
    /* JADX INFO: renamed from: K */
    public boolean mo60525K() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.C10383a
    /* JADX INFO: renamed from: V */
    public void mo60536V(ColorStateList colorStateList) {
        Drawable drawable = this.f62981c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(C20665b.m97269d(colorStateList));
        } else {
            super.mo60536V(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C10383a
    /* JADX INFO: renamed from: Z */
    public boolean mo60540Z() {
        return this.f63002x.mo60508c() || !m60542b0();
    }

    @Override // com.google.android.material.floatingactionbutton.C10383a
    /* JADX INFO: renamed from: d0 */
    public void mo60544d0() {
    }

    /* JADX INFO: renamed from: i0 */
    public C18882a m91797i0(int i10, ColorStateList colorStateList) {
        Context context = this.f63001w.getContext();
        C18882a c18882a = new C18882a((C0218l) C18595i.m90007g(this.f62979a));
        c18882a.m91795e(C14715a.m76421b(context, R$color.design_fab_stroke_top_outer_color), C14715a.m76421b(context, R$color.design_fab_stroke_top_inner_color), C14715a.m76421b(context, R$color.design_fab_stroke_end_inner_color), C14715a.m76421b(context, R$color.design_fab_stroke_end_outer_color));
        c18882a.m91794d(i10);
        c18882a.m91793c(colorStateList);
        return c18882a;
    }

    /* JADX INFO: renamed from: j0 */
    public final StateListAnimator m91798j0(float f10, float f11, float f12) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(C10383a.f62970I, m91799k0(f10, f12));
        stateListAnimator.addState(C10383a.f62971J, m91799k0(f10, f11));
        stateListAnimator.addState(C10383a.f62972K, m91799k0(f10, f11));
        stateListAnimator.addState(C10383a.f62973L, m91799k0(f10, f11));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f63001w, "elevation", f10).setDuration(0L));
        arrayList.add(ObjectAnimator.ofFloat(this.f63001w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, LlmConfig.TEMPERATURE_MIN).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(C10383a.f62965D);
        stateListAnimator.addState(C10383a.f62974M, animatorSet);
        stateListAnimator.addState(C10383a.f62975N, m91799k0(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN));
        return stateListAnimator;
    }

    /* JADX INFO: renamed from: k0 */
    public final Animator m91799k0(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f63001w, "elevation", f10).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f63001w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(C10383a.f62965D);
        return animatorSet;
    }

    /* JADX INFO: renamed from: l0 */
    public C0214h m91800l0() {
        return new a((C0218l) C18595i.m90007g(this.f62979a));
    }

    @Override // com.google.android.material.floatingactionbutton.C10383a
    /* JADX INFO: renamed from: m */
    public float mo60557m() {
        return this.f63001w.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.C10383a
    /* JADX INFO: renamed from: r */
    public void mo60562r(Rect rect) {
        if (this.f63002x.mo60508c()) {
            super.mo60562r(rect);
        } else if (m60542b0()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.f62989k - this.f63001w.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C10383a
    /* JADX INFO: renamed from: x */
    public void mo60568x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        Drawable layerDrawable;
        C0214h c0214hM91800l0 = m91800l0();
        this.f62980b = c0214hM91800l0;
        c0214hM91800l0.setTintList(colorStateList);
        if (mode != null) {
            this.f62980b.setTintMode(mode);
        }
        this.f62980b.m956Q(this.f63001w.getContext());
        if (i10 > 0) {
            this.f62982d = m91797i0(i10, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) C18595i.m90007g(this.f62982d), (Drawable) C18595i.m90007g(this.f62980b)});
        } else {
            this.f62982d = null;
            layerDrawable = this.f62980b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(C20665b.m97269d(colorStateList2), layerDrawable, null);
        this.f62981c = rippleDrawable;
        this.f62983e = rippleDrawable;
    }
}
