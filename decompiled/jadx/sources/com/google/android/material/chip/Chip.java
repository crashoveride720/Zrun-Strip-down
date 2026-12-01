package com.google.android.material.chip;

import ag.C0215i;
import ag.C0218l;
import ag.InterfaceC0221o;
import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.C0608e;
import androidx.core.view.C0762c1;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.google.android.material.R$attr;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.C10409t;
import com.google.android.material.internal.C10412w;
import com.google.android.material.internal.InterfaceC10398i;
import com.zijun.voicelib.llm.LlmConfig;
import eg.C13368a;
import java.util.List;
import p333ff.C13677h;
import p458lf.C15725b;
import p614rp.C18237m;
import p646u1.C18939t;
import p731xf.AbstractC20159f;
import p731xf.C20157d;
import p744y1.AbstractC20377a;
import p757yf.C20665b;

/* JADX INFO: loaded from: classes4.dex */
public class Chip extends C0608e implements C10336a.a, InterfaceC0221o, Checkable {

    /* JADX INFO: renamed from: w */
    public static final int f62665w = R$style.Widget_MaterialComponents_Chip_Action;

    /* JADX INFO: renamed from: x */
    public static final Rect f62666x = new Rect();

    /* JADX INFO: renamed from: y */
    public static final int[] f62667y = {R.attr.state_selected};

    /* JADX INFO: renamed from: z */
    public static final int[] f62668z = {R.attr.state_checkable};

    /* JADX INFO: renamed from: e */
    public C10336a f62669e;

    /* JADX INFO: renamed from: f */
    public InsetDrawable f62670f;

    /* JADX INFO: renamed from: g */
    public RippleDrawable f62671g;

    /* JADX INFO: renamed from: h */
    public View.OnClickListener f62672h;

    /* JADX INFO: renamed from: i */
    public CompoundButton.OnCheckedChangeListener f62673i;

    /* JADX INFO: renamed from: j */
    public boolean f62674j;

    /* JADX INFO: renamed from: k */
    public boolean f62675k;

    /* JADX INFO: renamed from: l */
    public boolean f62676l;

    /* JADX INFO: renamed from: m */
    public boolean f62677m;

    /* JADX INFO: renamed from: n */
    public boolean f62678n;

    /* JADX INFO: renamed from: o */
    public int f62679o;

    /* JADX INFO: renamed from: p */
    public int f62680p;

    /* JADX INFO: renamed from: q */
    public CharSequence f62681q;

    /* JADX INFO: renamed from: r */
    public final C10335c f62682r;

    /* JADX INFO: renamed from: s */
    public boolean f62683s;

    /* JADX INFO: renamed from: t */
    public final Rect f62684t;

    /* JADX INFO: renamed from: u */
    public final RectF f62685u;

    /* JADX INFO: renamed from: v */
    public final AbstractC20159f f62686v;

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$a */
    public class C10333a extends AbstractC20159f {
        public C10333a() {
        }

        @Override // p731xf.AbstractC20159f
        /* JADX INFO: renamed from: a */
        public void mo60142a(int i10) {
        }

        @Override // p731xf.AbstractC20159f
        /* JADX INFO: renamed from: b */
        public void mo60143b(Typeface typeface, boolean z10) {
            Chip chip = Chip.this;
            boolean zM60205Q2 = chip.f62669e.m60205Q2();
            Chip chip2 = Chip.this;
            chip.setText(zM60205Q2 ? chip2.f62669e.m60252l1() : chip2.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$b */
    public class C10334b extends ViewOutlineProvider {
        public C10334b() {
        }

        @Override // android.view.ViewOutlineProvider
        @TargetApi(21)
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f62669e != null) {
                Chip.this.f62669e.getOutline(outline);
            } else {
                outline.setAlpha(LlmConfig.TEMPERATURE_MIN);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$c */
    public class C10335c extends AbstractC20377a {
        public C10335c(Chip chip) {
            super(chip);
        }

        @Override // p744y1.AbstractC20377a
        /* JADX INFO: renamed from: B */
        public int mo60144B(float f10, float f11) {
            return (Chip.this.m60129n() && Chip.this.getCloseIconTouchBounds().contains(f10, f11)) ? 1 : 0;
        }

        @Override // p744y1.AbstractC20377a
        /* JADX INFO: renamed from: C */
        public void mo60145C(List<Integer> list) {
            list.add(0);
            if (Chip.this.m60129n() && Chip.this.m60134s() && Chip.this.f62672h != null) {
                list.add(1);
            }
        }

        @Override // p744y1.AbstractC20377a
        /* JADX INFO: renamed from: J */
        public boolean mo60146J(int i10, int i11, Bundle bundle) {
            if (i11 != 16) {
                return false;
            }
            if (i10 == 0) {
                return Chip.this.performClick();
            }
            if (i10 == 1) {
                return Chip.this.m60135t();
            }
            return false;
        }

        @Override // p744y1.AbstractC20377a
        /* JADX INFO: renamed from: M */
        public void mo60147M(C18939t c18939t) {
            c18939t.m91982e0(Chip.this.m60133r());
            c18939t.m91987h0(Chip.this.isClickable());
            c18939t.m91986g0(Chip.this.getAccessibilityClassName());
            c18939t.m91952F0(Chip.this.getText());
        }

        @Override // p744y1.AbstractC20377a
        /* JADX INFO: renamed from: N */
        public void mo60148N(int i10, C18939t c18939t) {
            if (i10 != 1) {
                c18939t.m91993k0("");
                c18939t.m91978c0(Chip.f62666x);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                c18939t.m91993k0(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                c18939t.m91993k0(Chip.this.getContext().getString(R$string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            c18939t.m91978c0(Chip.this.getCloseIconTouchBoundsInt());
            c18939t.m91975b(C18939t.a.f96177i);
            c18939t.m91995l0(Chip.this.isEnabled());
        }

        @Override // p744y1.AbstractC20377a
        /* JADX INFO: renamed from: O */
        public void mo60149O(int i10, boolean z10) {
            if (i10 == 1) {
                Chip.this.f62677m = z10;
                Chip.this.refreshDrawableState();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f62665w;
        super(C13368a.m71801c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f62684t = new Rect();
        this.f62685u = new RectF();
        this.f62686v = new C10333a();
        Context context2 = getContext();
        m60123C(attributeSet);
        C10336a c10336aM60154z0 = C10336a.m60154z0(context2, attributeSet, i10, i11);
        m60130o(context2, attributeSet, i10);
        setChipDrawable(c10336aM60154z0);
        c10336aM60154z0.m965a0(C0762c1.m4032v(this));
        TypedArray typedArrayM60772i = C10409t.m60772i(context2, attributeSet, R$styleable.Chip, i10, i11, new int[0]);
        boolean zHasValue = typedArrayM60772i.hasValue(R$styleable.Chip_shapeAppearance);
        typedArrayM60772i.recycle();
        this.f62682r = new C10335c(this);
        m60139x();
        if (!zHasValue) {
            m60131p();
        }
        setChecked(this.f62674j);
        setText(c10336aM60154z0.m60252l1());
        setEllipsize(c10336aM60154z0.m60240f1());
        m60122B();
        if (!this.f62669e.m60205Q2()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m60121A();
        if (m60137v()) {
            setMinHeight(this.f62680p);
        }
        this.f62679o = C0762c1.m3952A(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: lf.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                Chip.m60113b(this.f83924a, compoundButton, z10);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m60113b(Chip chip, CompoundButton compoundButton, boolean z10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f62673i;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.f62685u.setEmpty();
        if (m60129n() && this.f62672h != null) {
            this.f62669e.m60234c1(this.f62685u);
        }
        return this.f62685u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f62684t.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f62684t;
    }

    private C20157d getTextAppearance() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60254m1();
        }
        return null;
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f62676l != z10) {
            this.f62676l = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f62675k != z10) {
            this.f62675k = z10;
            refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m60121A() {
        C10336a c10336a;
        if (TextUtils.isEmpty(getText()) || (c10336a = this.f62669e) == null) {
            return;
        }
        int iM60194N0 = (int) (c10336a.m60194N0() + this.f62669e.m60256n1() + this.f62669e.m60275u0());
        int iM60209S0 = (int) (this.f62669e.m60209S0() + this.f62669e.m60259o1() + this.f62669e.m60264q0());
        if (this.f62670f != null) {
            Rect rect = new Rect();
            this.f62670f.getPadding(rect);
            iM60209S0 += rect.left;
            iM60194N0 += rect.right;
        }
        C0762c1.m3957C0(this, iM60209S0, getPaddingTop(), iM60194N0, getPaddingBottom());
    }

    /* JADX INFO: renamed from: B */
    public final void m60122B() {
        TextPaint paint = getPaint();
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            paint.drawableState = c10336a.getState();
        }
        C20157d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m95385n(getContext(), paint, this.f62686v);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m60123C(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", StyleAttr.NAME_BACKGROUND) != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", StyleAttr.NAME_DRAWABLE_LEFT) != null) {
            C18237m.m88688a("Please set left drawable using R.attr#chipIcon.");
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            C18237m.m88688a("Please set start drawable using R.attr#chipIcon.");
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            C18237m.m88688a("Please set end drawable using R.attr#closeIcon.");
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", StyleAttr.NAME_DRAWABLE_RIGHT) != null) {
            C18237m.m88688a("Please set end drawable using R.attr#closeIcon.");
            return;
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            C18237m.m88688a("Chip does not support multi-line text");
        } else if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    @Override // com.google.android.material.chip.C10336a.a
    /* JADX INFO: renamed from: a */
    public void mo60124a() {
        m60127l(this.f62680p);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f62683s) {
            return this.f62682r.m96085v(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f62683s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f62682r.m96086w(keyEvent) || this.f62682r.m96063A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.C0608e, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C10336a c10336a = this.f62669e;
        if ((c10336a == null || !c10336a.m60273t1()) ? false : this.f62669e.m60263p2(m60126k())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f62681q)) {
            return this.f62681q;
        }
        if (!m60133r()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof C15725b) && ((C15725b) parent).m80776f()) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f62670f;
        return insetDrawable == null ? this.f62669e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60182J0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60185K0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60188L0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? Math.max(LlmConfig.TEMPERATURE_MIN, c10336a.m60191M0()) : LlmConfig.TEMPERATURE_MIN;
    }

    public Drawable getChipDrawable() {
        return this.f62669e;
    }

    public float getChipEndPadding() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? c10336a.m60194N0() : LlmConfig.TEMPERATURE_MIN;
    }

    public Drawable getChipIcon() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60197O0();
        }
        return null;
    }

    public float getChipIconSize() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? c10336a.m60200P0() : LlmConfig.TEMPERATURE_MIN;
    }

    public ColorStateList getChipIconTint() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60203Q0();
        }
        return null;
    }

    public float getChipMinHeight() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? c10336a.m60206R0() : LlmConfig.TEMPERATURE_MIN;
    }

    public float getChipStartPadding() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? c10336a.m60209S0() : LlmConfig.TEMPERATURE_MIN;
    }

    public ColorStateList getChipStrokeColor() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60212T0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? c10336a.m60215U0() : LlmConfig.TEMPERATURE_MIN;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60218V0();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60221W0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? c10336a.m60224X0() : LlmConfig.TEMPERATURE_MIN;
    }

    public float getCloseIconSize() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? c10336a.m60226Y0() : LlmConfig.TEMPERATURE_MIN;
    }

    public float getCloseIconStartPadding() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? c10336a.m60228Z0() : LlmConfig.TEMPERATURE_MIN;
    }

    public ColorStateList getCloseIconTint() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60232b1();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60240f1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f62683s && (this.f62682r.m96063A() == 1 || this.f62682r.m96087x() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public C13677h getHideMotionSpec() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60242g1();
        }
        return null;
    }

    public float getIconEndPadding() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? c10336a.m60244h1() : LlmConfig.TEMPERATURE_MIN;
    }

    public float getIconStartPadding() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? c10336a.m60246i1() : LlmConfig.TEMPERATURE_MIN;
    }

    public ColorStateList getRippleColor() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60248j1();
        }
        return null;
    }

    public C0218l getShapeAppearanceModel() {
        return this.f62669e.m944E();
    }

    public C13677h getShowMotionSpec() {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            return c10336a.m60250k1();
        }
        return null;
    }

    public float getTextEndPadding() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? c10336a.m60256n1() : LlmConfig.TEMPERATURE_MIN;
    }

    public float getTextStartPadding() {
        C10336a c10336a = this.f62669e;
        return c10336a != null ? c10336a.m60259o1() : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: j */
    public final void m60125j(C10336a c10336a) {
        c10336a.m60274t2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    /* JADX INFO: renamed from: k */
    public final int[] m60126k() {
        ?? IsEnabled = isEnabled();
        int i10 = IsEnabled;
        if (this.f62677m) {
            i10 = IsEnabled + 1;
        }
        int i11 = i10;
        if (this.f62676l) {
            i11 = i10 + 1;
        }
        int i12 = i11;
        if (this.f62675k) {
            i12 = i11 + 1;
        }
        int i13 = i12;
        if (isChecked()) {
            i13 = i12 + 1;
        }
        int[] iArr = new int[i13];
        int i14 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i14 = 1;
        }
        if (this.f62677m) {
            iArr[i14] = 16842908;
            i14++;
        }
        if (this.f62676l) {
            iArr[i14] = 16843623;
            i14++;
        }
        if (this.f62675k) {
            iArr[i14] = 16842919;
            i14++;
        }
        if (isChecked()) {
            iArr[i14] = 16842913;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: l */
    public boolean m60127l(int i10) {
        this.f62680p = i10;
        if (!m60137v()) {
            if (this.f62670f != null) {
                m60136u();
            } else {
                m60140y();
            }
            return false;
        }
        int iMax = Math.max(0, i10 - this.f62669e.getIntrinsicHeight());
        int iMax2 = Math.max(0, i10 - this.f62669e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f62670f != null) {
                m60136u();
            } else {
                m60140y();
            }
            return false;
        }
        int i11 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i12 = iMax > 0 ? iMax / 2 : 0;
        if (this.f62670f != null) {
            Rect rect = new Rect();
            this.f62670f.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                m60140y();
                return true;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        m60132q(i11, i12, i11, i12);
        m60140y();
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final void m60128m() {
        if (getBackgroundDrawable() == this.f62670f && this.f62669e.getCallback() == null) {
            this.f62669e.setCallback(this.f62670f);
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m60129n() {
        C10336a c10336a = this.f62669e;
        return (c10336a == null || c10336a.m60218V0() == null) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    public final void m60130o(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayM60772i = C10409t.m60772i(context, attributeSet, R$styleable.Chip, i10, f62665w, new int[0]);
        this.f62678n = typedArrayM60772i.getBoolean(R$styleable.Chip_ensureMinTouchTargetSize, false);
        this.f62680p = (int) Math.ceil(typedArrayM60772i.getDimension(R$styleable.Chip_chipMinTouchTargetSize, (float) Math.ceil(C10412w.m60784c(getContext(), 48))));
        typedArrayM60772i.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0215i.m1007f(this, this.f62669e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f62667y);
        }
        if (m60133r()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f62668z);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.f62683s) {
            this.f62682r.m96067I(z10, i10, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(m60133r());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof C15725b) {
            C15725b c15725b = (C15725b) getParent();
            C18939t.m91935J0(accessibilityNodeInfo).m91991j0(C18939t.f.m92037a(c15725b.m60666b(this), 1, c15725b.mo60667c() ? c15725b.m80774d(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f62679o != i10) {
            this.f62679o = i10;
            m60121A();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f62675k) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.f62675k) {
                    m60135t();
                    z10 = true;
                }
                setCloseIconPressed(false);
            }
            z10 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: p */
    public final void m60131p() {
        setOutlineProvider(new C10334b());
    }

    /* JADX INFO: renamed from: q */
    public final void m60132q(int i10, int i11, int i12, int i13) {
        this.f62670f = new InsetDrawable((Drawable) this.f62669e, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: r */
    public boolean m60133r() {
        C10336a c10336a = this.f62669e;
        return c10336a != null && c10336a.m60270s1();
    }

    /* JADX INFO: renamed from: s */
    public boolean m60134s() {
        C10336a c10336a = this.f62669e;
        return c10336a != null && c10336a.m60276u1();
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f62681q = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f62671g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.C0608e, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f62671g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.C0608e, android.view.View
    public void setBackgroundResource(int i10) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60159B1(z10);
        }
    }

    public void setCheckableResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60162C1(i10);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        C10336a c10336a = this.f62669e;
        if (c10336a == null) {
            this.f62674j = z10;
        } else if (c10336a.m60270s1()) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60165D1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60168E1(i10);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60171F1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60174G1(i10);
        }
    }

    public void setCheckedIconVisible(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60177H1(i10);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60183J1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60186K1(i10);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60189L1(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60192M1(i10);
        }
    }

    public void setChipDrawable(C10336a c10336a) {
        C10336a c10336a2 = this.f62669e;
        if (c10336a2 != c10336a) {
            m60138w(c10336a2);
            this.f62669e = c10336a;
            c10336a.m60169E2(false);
            m60125j(this.f62669e);
            m60127l(this.f62680p);
        }
    }

    public void setChipEndPadding(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60195N1(f10);
        }
    }

    public void setChipEndPaddingResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60198O1(i10);
        }
    }

    public void setChipIcon(Drawable drawable) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60201P1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60204Q1(i10);
        }
    }

    public void setChipIconSize(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60207R1(f10);
        }
    }

    public void setChipIconSizeResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60210S1(i10);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60213T1(colorStateList);
        }
    }

    public void setChipIconTintResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60216U1(i10);
        }
    }

    public void setChipIconVisible(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60219V1(i10);
        }
    }

    public void setChipMinHeight(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60225X1(f10);
        }
    }

    public void setChipMinHeightResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60227Y1(i10);
        }
    }

    public void setChipStartPadding(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60229Z1(f10);
        }
    }

    public void setChipStartPaddingResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60231a2(i10);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60233b2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60235c2(i10);
        }
    }

    public void setChipStrokeWidth(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60237d2(f10);
        }
    }

    public void setChipStrokeWidthResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60239e2(i10);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(Drawable drawable) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60243g2(drawable);
        }
        m60139x();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60245h2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60247i2(f10);
        }
    }

    public void setCloseIconEndPaddingResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60249j2(i10);
        }
    }

    public void setCloseIconResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60251k2(i10);
        }
        m60139x();
    }

    public void setCloseIconSize(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60253l2(f10);
        }
    }

    public void setCloseIconSizeResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60255m2(i10);
        }
    }

    public void setCloseIconStartPadding(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60257n2(f10);
        }
    }

    public void setCloseIconStartPaddingResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60260o2(i10);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60266q2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60268r2(i10);
        }
    }

    public void setCloseIconVisible(int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    @Override // androidx.appcompat.widget.C0608e, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            C18237m.m88688a("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            C18237m.m88688a("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // androidx.appcompat.widget.C0608e, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            C18237m.m88688a("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            C18237m.m88688a("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            C18237m.m88688a("Please set start drawable using R.attr#chipIcon.");
        } else if (i12 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
        } else {
            C18237m.m88688a("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            C18237m.m88688a("Please set start drawable using R.attr#chipIcon.");
        } else if (i12 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
        } else {
            C18237m.m88688a("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m965a0(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f62669e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            C18237m.m88688a("Text within a chip are not allowed to scroll.");
            return;
        }
        super.setEllipsize(truncateAt);
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60277u2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f62678n = z10;
        m60127l(this.f62680p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i10);
        }
    }

    public void setHideMotionSpec(C13677h c13677h) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60279v2(c13677h);
        }
    }

    public void setHideMotionSpecResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60281w2(i10);
        }
    }

    public void setIconEndPadding(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60283x2(f10);
        }
    }

    public void setIconEndPaddingResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60286y2(i10);
        }
    }

    public void setIconStartPadding(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60288z2(f10);
        }
    }

    public void setIconStartPaddingResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60157A2(i10);
        }
    }

    public void setInternalOnCheckedChangeListener(InterfaceC10398i<Chip> interfaceC10398i) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.f62669e == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 <= 1) {
            super.setLines(i10);
        } else {
            C18237m.m88688a("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 <= 1) {
            super.setMaxLines(i10);
        } else {
            C18237m.m88688a("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i10) {
        super.setMaxWidth(i10);
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60160B2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 <= 1) {
            super.setMinLines(i10);
        } else {
            C18237m.m88688a("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f62673i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f62672h = onClickListener;
        m60139x();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60163C2(colorStateList);
        }
        if (this.f62669e.m60265q1()) {
            return;
        }
        m60141z();
    }

    public void setRippleColorResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60166D2(i10);
            if (this.f62669e.m60265q1()) {
                return;
            }
            m60141z();
        }
    }

    @Override // ag.InterfaceC0221o
    public void setShapeAppearanceModel(C0218l c0218l) {
        this.f62669e.setShapeAppearanceModel(c0218l);
    }

    public void setShowMotionSpec(C13677h c13677h) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60172F2(c13677h);
        }
    }

    public void setShowMotionSpecResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60175G2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (z10) {
            super.setSingleLine(z10);
        } else {
            C18237m.m88688a("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C10336a c10336a = this.f62669e;
        if (c10336a == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(c10336a.m60205Q2() ? null : charSequence, bufferType);
        C10336a c10336a2 = this.f62669e;
        if (c10336a2 != null) {
            c10336a2.m60178H2(charSequence);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60184J2(i10);
        }
        m60122B();
    }

    public void setTextAppearanceResource(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60187K2(f10);
        }
    }

    public void setTextEndPaddingResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60190L2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60193M2(TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics()));
        }
        m60122B();
    }

    public void setTextStartPadding(float f10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60196N2(f10);
        }
    }

    public void setTextStartPaddingResource(int i10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60199O2(i10);
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m60135t() {
        boolean z10 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f62672h;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z10 = true;
        }
        if (this.f62683s) {
            this.f62682r.m96075U(1, 1);
        }
        return z10;
    }

    /* JADX INFO: renamed from: u */
    public final void m60136u() {
        if (this.f62670f != null) {
            this.f62670f = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m60140y();
        }
    }

    /* JADX INFO: renamed from: v */
    public boolean m60137v() {
        return this.f62678n;
    }

    /* JADX INFO: renamed from: w */
    public final void m60138w(C10336a c10336a) {
        if (c10336a != null) {
            c10336a.m60274t2(null);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m60139x() {
        if (m60129n() && m60134s() && this.f62672h != null) {
            C0762c1.m4019o0(this, this.f62682r);
            this.f62683s = true;
        } else {
            C0762c1.m4019o0(this, null);
            this.f62683s = false;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m60140y() {
        if (C20665b.f101536a) {
            m60141z();
            return;
        }
        this.f62669e.m60202P2(true);
        C0762c1.m4027s0(this, getBackgroundDrawable());
        m60121A();
        m60128m();
    }

    /* JADX INFO: renamed from: z */
    public final void m60141z() {
        this.f62671g = new RippleDrawable(C20665b.m97269d(this.f62669e.m60248j1()), getBackgroundDrawable(), null);
        this.f62669e.m60202P2(false);
        C0762c1.m4027s0(this, this.f62671g);
        m60121A();
    }

    public void setCheckedIconVisible(boolean z10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60180I1(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60222W1(z10);
        }
    }

    public void setCloseIconVisible(boolean z10) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60271s2(z10);
        }
        m60139x();
    }

    public void setTextAppearance(C20157d c20157d) {
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60181I2(c20157d);
        }
        m60122B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        C10336a c10336a = this.f62669e;
        if (c10336a != null) {
            c10336a.m60184J2(i10);
        }
        m60122B();
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            C18237m.m88688a("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            C18237m.m88688a("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            C18237m.m88688a("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            C18237m.m88688a("Please set right drawable using R.attr#closeIcon.");
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.chipStyle);
    }

    public Chip(Context context) {
        this(context, null);
    }
}
