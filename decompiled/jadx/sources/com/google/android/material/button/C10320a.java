package com.google.android.material.button;

import ag.C0214h;
import ag.C0218l;
import ag.InterfaceC0221o;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.view.C0762c1;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10412w;
import p470m1.C15846a;
import p517of.C16836a;
import p731xf.C20156c;
import p757yf.C20664a;
import p757yf.C20665b;

/* JADX INFO: renamed from: com.google.android.material.button.a */
/* JADX INFO: loaded from: classes4.dex */
public class C10320a {

    /* JADX INFO: renamed from: u */
    public static final boolean f62551u = true;

    /* JADX INFO: renamed from: v */
    public static final boolean f62552v = false;

    /* JADX INFO: renamed from: a */
    public final MaterialButton f62553a;

    /* JADX INFO: renamed from: b */
    public C0218l f62554b;

    /* JADX INFO: renamed from: c */
    public int f62555c;

    /* JADX INFO: renamed from: d */
    public int f62556d;

    /* JADX INFO: renamed from: e */
    public int f62557e;

    /* JADX INFO: renamed from: f */
    public int f62558f;

    /* JADX INFO: renamed from: g */
    public int f62559g;

    /* JADX INFO: renamed from: h */
    public int f62560h;

    /* JADX INFO: renamed from: i */
    public PorterDuff.Mode f62561i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f62562j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f62563k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f62564l;

    /* JADX INFO: renamed from: m */
    public Drawable f62565m;

    /* JADX INFO: renamed from: q */
    public boolean f62569q;

    /* JADX INFO: renamed from: s */
    public LayerDrawable f62571s;

    /* JADX INFO: renamed from: t */
    public int f62572t;

    /* JADX INFO: renamed from: n */
    public boolean f62566n = false;

    /* JADX INFO: renamed from: o */
    public boolean f62567o = false;

    /* JADX INFO: renamed from: p */
    public boolean f62568p = false;

    /* JADX INFO: renamed from: r */
    public boolean f62570r = true;

    public C10320a(MaterialButton materialButton, C0218l c0218l) {
        this.f62553a = materialButton;
        this.f62554b = c0218l;
    }

    /* JADX INFO: renamed from: A */
    public void m59938A(boolean z10) {
        this.f62566n = z10;
        m59947J();
    }

    /* JADX INFO: renamed from: B */
    public void m59939B(ColorStateList colorStateList) {
        if (this.f62563k != colorStateList) {
            this.f62563k = colorStateList;
            m59947J();
        }
    }

    /* JADX INFO: renamed from: C */
    public void m59940C(int i10) {
        if (this.f62560h != i10) {
            this.f62560h = i10;
            m59947J();
        }
    }

    /* JADX INFO: renamed from: D */
    public void m59941D(ColorStateList colorStateList) {
        if (this.f62562j != colorStateList) {
            this.f62562j = colorStateList;
            if (m59954f() != null) {
                C15846a.m81059o(m59954f(), this.f62562j);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public void m59942E(PorterDuff.Mode mode) {
        if (this.f62561i != mode) {
            this.f62561i = mode;
            if (m59954f() == null || this.f62561i == null) {
                return;
            }
            C15846a.m81060p(m59954f(), this.f62561i);
        }
    }

    /* JADX INFO: renamed from: F */
    public void m59943F(boolean z10) {
        this.f62570r = z10;
    }

    /* JADX INFO: renamed from: G */
    public final void m59944G(int i10, int i11) {
        int iM3962F = C0762c1.m3962F(this.f62553a);
        int paddingTop = this.f62553a.getPaddingTop();
        int iM3960E = C0762c1.m3960E(this.f62553a);
        int paddingBottom = this.f62553a.getPaddingBottom();
        int i12 = this.f62557e;
        int i13 = this.f62558f;
        this.f62558f = i11;
        this.f62557e = i10;
        if (!this.f62567o) {
            m59945H();
        }
        C0762c1.m3957C0(this.f62553a, iM3962F, (paddingTop + i10) - i12, iM3960E, (paddingBottom + i11) - i13);
    }

    /* JADX INFO: renamed from: H */
    public final void m59945H() {
        this.f62553a.setInternalBackground(m59949a());
        C0214h c0214hM59954f = m59954f();
        if (c0214hM59954f != null) {
            c0214hM59954f.m965a0(this.f62572t);
            c0214hM59954f.setState(this.f62553a.getDrawableState());
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m59946I(C0218l c0218l) {
        if (f62552v && !this.f62567o) {
            int iM3962F = C0762c1.m3962F(this.f62553a);
            int paddingTop = this.f62553a.getPaddingTop();
            int iM3960E = C0762c1.m3960E(this.f62553a);
            int paddingBottom = this.f62553a.getPaddingBottom();
            m59945H();
            C0762c1.m3957C0(this.f62553a, iM3962F, paddingTop, iM3960E, paddingBottom);
            return;
        }
        if (m59954f() != null) {
            m59954f().setShapeAppearanceModel(c0218l);
        }
        if (m59962n() != null) {
            m59962n().setShapeAppearanceModel(c0218l);
        }
        if (m59953e() != null) {
            m59953e().setShapeAppearanceModel(c0218l);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m59947J() {
        C0214h c0214hM59954f = m59954f();
        C0214h c0214hM59962n = m59962n();
        if (c0214hM59954f != null) {
            c0214hM59954f.m977i0(this.f62560h, this.f62563k);
            if (c0214hM59962n != null) {
                c0214hM59962n.m975h0(this.f62560h, this.f62566n ? C16836a.m84141d(this.f62553a, R$attr.colorSurface) : 0);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final InsetDrawable m59948K(Drawable drawable) {
        return new InsetDrawable(drawable, this.f62555c, this.f62557e, this.f62556d, this.f62558f);
    }

    /* JADX INFO: renamed from: a */
    public final Drawable m59949a() {
        C0214h c0214h = new C0214h(this.f62554b);
        c0214h.m956Q(this.f62553a.getContext());
        C15846a.m81059o(c0214h, this.f62562j);
        PorterDuff.Mode mode = this.f62561i;
        if (mode != null) {
            C15846a.m81060p(c0214h, mode);
        }
        c0214h.m977i0(this.f62560h, this.f62563k);
        C0214h c0214h2 = new C0214h(this.f62554b);
        c0214h2.setTint(0);
        c0214h2.m975h0(this.f62560h, this.f62566n ? C16836a.m84141d(this.f62553a, R$attr.colorSurface) : 0);
        if (f62551u) {
            C0214h c0214h3 = new C0214h(this.f62554b);
            this.f62565m = c0214h3;
            C15846a.m81058n(c0214h3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(C20665b.m97269d(this.f62564l), m59948K(new LayerDrawable(new Drawable[]{c0214h2, c0214h})), this.f62565m);
            this.f62571s = rippleDrawable;
            return rippleDrawable;
        }
        C20664a c20664a = new C20664a(this.f62554b);
        this.f62565m = c20664a;
        C15846a.m81059o(c20664a, C20665b.m97269d(this.f62564l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c0214h2, c0214h, this.f62565m});
        this.f62571s = layerDrawable;
        return m59948K(layerDrawable);
    }

    /* JADX INFO: renamed from: b */
    public int m59950b() {
        return this.f62559g;
    }

    /* JADX INFO: renamed from: c */
    public int m59951c() {
        return this.f62558f;
    }

    /* JADX INFO: renamed from: d */
    public int m59952d() {
        return this.f62557e;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC0221o m59953e() {
        LayerDrawable layerDrawable = this.f62571s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        int numberOfLayers = this.f62571s.getNumberOfLayers();
        LayerDrawable layerDrawable2 = this.f62571s;
        return numberOfLayers > 2 ? (InterfaceC0221o) layerDrawable2.getDrawable(2) : (InterfaceC0221o) layerDrawable2.getDrawable(1);
    }

    /* JADX INFO: renamed from: f */
    public C0214h m59954f() {
        return m59955g(false);
    }

    /* JADX INFO: renamed from: g */
    public final C0214h m59955g(boolean z10) {
        LayerDrawable layerDrawable = this.f62571s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        boolean z11 = f62551u;
        LayerDrawable layerDrawable2 = this.f62571s;
        return z11 ? (C0214h) ((LayerDrawable) ((InsetDrawable) layerDrawable2.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0) : (C0214h) layerDrawable2.getDrawable(!z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: h */
    public ColorStateList m59956h() {
        return this.f62564l;
    }

    /* JADX INFO: renamed from: i */
    public C0218l m59957i() {
        return this.f62554b;
    }

    /* JADX INFO: renamed from: j */
    public ColorStateList m59958j() {
        return this.f62563k;
    }

    /* JADX INFO: renamed from: k */
    public int m59959k() {
        return this.f62560h;
    }

    /* JADX INFO: renamed from: l */
    public ColorStateList m59960l() {
        return this.f62562j;
    }

    /* JADX INFO: renamed from: m */
    public PorterDuff.Mode m59961m() {
        return this.f62561i;
    }

    /* JADX INFO: renamed from: n */
    public final C0214h m59962n() {
        return m59955g(true);
    }

    /* JADX INFO: renamed from: o */
    public boolean m59963o() {
        return this.f62567o;
    }

    /* JADX INFO: renamed from: p */
    public boolean m59964p() {
        return this.f62569q;
    }

    /* JADX INFO: renamed from: q */
    public boolean m59965q() {
        return this.f62570r;
    }

    /* JADX INFO: renamed from: r */
    public void m59966r(TypedArray typedArray) {
        this.f62555c = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetLeft, 0);
        this.f62556d = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetRight, 0);
        this.f62557e = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetTop, 0);
        this.f62558f = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetBottom, 0);
        if (typedArray.hasValue(R$styleable.MaterialButton_cornerRadius)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.MaterialButton_cornerRadius, -1);
            this.f62559g = dimensionPixelSize;
            m59974z(this.f62554b.m1031w(dimensionPixelSize));
            this.f62568p = true;
        }
        this.f62560h = typedArray.getDimensionPixelSize(R$styleable.MaterialButton_strokeWidth, 0);
        this.f62561i = C10412w.m60790i(typedArray.getInt(R$styleable.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f62562j = C20156c.m95361a(this.f62553a.getContext(), typedArray, R$styleable.MaterialButton_backgroundTint);
        this.f62563k = C20156c.m95361a(this.f62553a.getContext(), typedArray, R$styleable.MaterialButton_strokeColor);
        this.f62564l = C20156c.m95361a(this.f62553a.getContext(), typedArray, R$styleable.MaterialButton_rippleColor);
        this.f62569q = typedArray.getBoolean(R$styleable.MaterialButton_android_checkable, false);
        this.f62572t = typedArray.getDimensionPixelSize(R$styleable.MaterialButton_elevation, 0);
        this.f62570r = typedArray.getBoolean(R$styleable.MaterialButton_toggleCheckedStateOnClick, true);
        int iM3962F = C0762c1.m3962F(this.f62553a);
        int paddingTop = this.f62553a.getPaddingTop();
        int iM3960E = C0762c1.m3960E(this.f62553a);
        int paddingBottom = this.f62553a.getPaddingBottom();
        if (typedArray.hasValue(R$styleable.MaterialButton_android_background)) {
            m59968t();
        } else {
            m59945H();
        }
        C0762c1.m3957C0(this.f62553a, iM3962F + this.f62555c, paddingTop + this.f62557e, iM3960E + this.f62556d, paddingBottom + this.f62558f);
    }

    /* JADX INFO: renamed from: s */
    public void m59967s(int i10) {
        if (m59954f() != null) {
            m59954f().setTint(i10);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m59968t() {
        this.f62567o = true;
        this.f62553a.setSupportBackgroundTintList(this.f62562j);
        this.f62553a.setSupportBackgroundTintMode(this.f62561i);
    }

    /* JADX INFO: renamed from: u */
    public void m59969u(boolean z10) {
        this.f62569q = z10;
    }

    /* JADX INFO: renamed from: v */
    public void m59970v(int i10) {
        if (this.f62568p && this.f62559g == i10) {
            return;
        }
        this.f62559g = i10;
        this.f62568p = true;
        m59974z(this.f62554b.m1031w(i10));
    }

    /* JADX INFO: renamed from: w */
    public void m59971w(int i10) {
        m59944G(this.f62557e, i10);
    }

    /* JADX INFO: renamed from: x */
    public void m59972x(int i10) {
        m59944G(i10, this.f62558f);
    }

    /* JADX INFO: renamed from: y */
    public void m59973y(ColorStateList colorStateList) {
        if (this.f62564l != colorStateList) {
            this.f62564l = colorStateList;
            boolean z10 = f62551u;
            if (z10 && (this.f62553a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f62553a.getBackground()).setColor(C20665b.m97269d(colorStateList));
            } else {
                if (z10 || !(this.f62553a.getBackground() instanceof C20664a)) {
                    return;
                }
                ((C20664a) this.f62553a.getBackground()).setTintList(C20665b.m97269d(colorStateList));
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m59974z(C0218l c0218l) {
        this.f62554b = c0218l;
        m59946I(c0218l);
    }
}
