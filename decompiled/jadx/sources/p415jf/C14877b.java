package p415jf;

import ag.C0211e;
import ag.C0212f;
import ag.C0214h;
import ag.C0217k;
import ag.C0218l;
import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.C0762c1;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.card.MaterialCardView;
import com.zijun.voicelib.llm.LlmConfig;
import p333ff.C13670a;
import p470m1.C15846a;
import p517of.C16836a;
import p681vf.C19501i;
import p731xf.C20156c;
import p757yf.C20665b;

/* JADX INFO: renamed from: jf.b */
/* JADX INFO: loaded from: classes4.dex */
public class C14877b {

    /* JADX INFO: renamed from: A */
    public static final Drawable f81009A;

    /* JADX INFO: renamed from: z */
    public static final double f81010z = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a */
    public final MaterialCardView f81011a;

    /* JADX INFO: renamed from: c */
    public final C0214h f81013c;

    /* JADX INFO: renamed from: d */
    public final C0214h f81014d;

    /* JADX INFO: renamed from: e */
    public int f81015e;

    /* JADX INFO: renamed from: f */
    public int f81016f;

    /* JADX INFO: renamed from: g */
    public int f81017g;

    /* JADX INFO: renamed from: h */
    public int f81018h;

    /* JADX INFO: renamed from: i */
    public Drawable f81019i;

    /* JADX INFO: renamed from: j */
    public Drawable f81020j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f81021k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f81022l;

    /* JADX INFO: renamed from: m */
    public C0218l f81023m;

    /* JADX INFO: renamed from: n */
    public ColorStateList f81024n;

    /* JADX INFO: renamed from: o */
    public Drawable f81025o;

    /* JADX INFO: renamed from: p */
    public LayerDrawable f81026p;

    /* JADX INFO: renamed from: q */
    public C0214h f81027q;

    /* JADX INFO: renamed from: r */
    public C0214h f81028r;

    /* JADX INFO: renamed from: t */
    public boolean f81030t;

    /* JADX INFO: renamed from: u */
    public ValueAnimator f81031u;

    /* JADX INFO: renamed from: v */
    public final TimeInterpolator f81032v;

    /* JADX INFO: renamed from: w */
    public final int f81033w;

    /* JADX INFO: renamed from: x */
    public final int f81034x;

    /* JADX INFO: renamed from: b */
    public final Rect f81012b = new Rect();

    /* JADX INFO: renamed from: s */
    public boolean f81029s = false;

    /* JADX INFO: renamed from: y */
    public float f81035y = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: jf.b$a */
    public class a extends InsetDrawable {
        public a(Drawable drawable, int i10, int i11, int i12, int i13) {
            super(drawable, i10, i11, i12, i13);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        f81009A = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public C14877b(MaterialCardView materialCardView, AttributeSet attributeSet, int i10, int i11) {
        this.f81011a = materialCardView;
        C0214h c0214h = new C0214h(materialCardView.getContext(), attributeSet, i10, i11);
        this.f81013c = c0214h;
        c0214h.m956Q(materialCardView.getContext());
        c0214h.m973g0(-12303292);
        C0218l.b bVarM1030v = c0214h.m944E().m1030v();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, R$styleable.CardView, i10, R$style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.CardView_cardCornerRadius)) {
            bVarM1030v.m1054o(typedArrayObtainStyledAttributes.getDimension(R$styleable.CardView_cardCornerRadius, LlmConfig.TEMPERATURE_MIN));
        }
        this.f81014d = new C0214h();
        m77201Y(bVarM1030v.m1053m());
        this.f81032v = C19501i.m93684g(materialCardView.getContext(), R$attr.motionEasingLinearInterpolator, C13670a.f76473a);
        this.f81033w = C19501i.m93683f(materialCardView.getContext(), R$attr.motionDurationShort2, 300);
        this.f81034x = C19501i.m93683f(materialCardView.getContext(), R$attr.motionDurationShort1, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m77176a(C14877b c14877b, ValueAnimator valueAnimator) {
        c14877b.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c14877b.f81020j.setAlpha((int) (255.0f * fFloatValue));
        c14877b.f81035y = fFloatValue;
    }

    /* JADX INFO: renamed from: A */
    public ColorStateList m77177A() {
        return this.f81024n;
    }

    /* JADX INFO: renamed from: B */
    public int m77178B() {
        return this.f81018h;
    }

    /* JADX INFO: renamed from: C */
    public Rect m77179C() {
        return this.f81012b;
    }

    /* JADX INFO: renamed from: D */
    public final Drawable m77180D(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.f81011a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(m77212f());
            iCeil = (int) Math.ceil(m77210e());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new a(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    /* JADX INFO: renamed from: E */
    public boolean m77181E() {
        return this.f81029s;
    }

    /* JADX INFO: renamed from: F */
    public boolean m77182F() {
        return this.f81030t;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m77183G() {
        return (this.f81017g & 80) == 80;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m77184H() {
        return (this.f81017g & 8388613) == 8388613;
    }

    /* JADX INFO: renamed from: I */
    public void m77185I(TypedArray typedArray) {
        ColorStateList colorStateListM95361a = C20156c.m95361a(this.f81011a.getContext(), typedArray, R$styleable.MaterialCardView_strokeColor);
        this.f81024n = colorStateListM95361a;
        if (colorStateListM95361a == null) {
            this.f81024n = ColorStateList.valueOf(-1);
        }
        this.f81018h = typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_strokeWidth, 0);
        boolean z10 = typedArray.getBoolean(R$styleable.MaterialCardView_android_checkable, false);
        this.f81030t = z10;
        this.f81011a.setLongClickable(z10);
        this.f81022l = C20156c.m95361a(this.f81011a.getContext(), typedArray, R$styleable.MaterialCardView_checkedIconTint);
        m77193Q(C20156c.m95365e(this.f81011a.getContext(), typedArray, R$styleable.MaterialCardView_checkedIcon));
        m77196T(typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconSize, 0));
        m77195S(typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconMargin, 0));
        this.f81017g = typedArray.getInteger(R$styleable.MaterialCardView_checkedIconGravity, 8388661);
        ColorStateList colorStateListM95361a2 = C20156c.m95361a(this.f81011a.getContext(), typedArray, R$styleable.MaterialCardView_rippleColor);
        this.f81021k = colorStateListM95361a2;
        if (colorStateListM95361a2 == null) {
            this.f81021k = ColorStateList.valueOf(C16836a.m84141d(this.f81011a, R$attr.colorControlHighlight));
        }
        m77189M(C20156c.m95361a(this.f81011a.getContext(), typedArray, R$styleable.MaterialCardView_cardForegroundColor));
        m77223k0();
        m77217h0();
        m77225l0();
        this.f81011a.setBackgroundInternal(m77180D(this.f81013c));
        Drawable drawableM77233t = m77211e0() ? m77233t() : this.f81014d;
        this.f81019i = drawableM77233t;
        this.f81011a.setForeground(m77180D(drawableM77233t));
    }

    /* JADX INFO: renamed from: J */
    public void m77186J(int i10, int i11) {
        int iCeil;
        int iCeil2;
        int i12;
        int i13;
        if (this.f81026p != null) {
            if (this.f81011a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(m77212f() * 2.0f);
                iCeil2 = (int) Math.ceil(m77210e() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            boolean zM77184H = m77184H();
            int i14 = this.f81015e;
            if (zM77184H) {
                i14 = ((i10 - i14) - this.f81016f) - iCeil2;
            }
            boolean zM77183G = m77183G();
            int i15 = this.f81015e;
            if (!zM77183G) {
                i15 = ((i11 - i15) - this.f81016f) - iCeil;
            }
            int i16 = i15;
            boolean zM77184H2 = m77184H();
            int i17 = this.f81015e;
            if (!zM77184H2) {
                i17 = ((i10 - i17) - this.f81016f) - iCeil2;
            }
            boolean zM77183G2 = m77183G();
            int i18 = this.f81015e;
            if (zM77183G2) {
                i18 = ((i11 - i18) - this.f81016f) - iCeil;
            }
            int i19 = i18;
            if (C0762c1.m3952A(this.f81011a) == 1) {
                i13 = i14;
                i12 = i17;
            } else {
                i12 = i14;
                i13 = i17;
            }
            this.f81026p.setLayerInset(2, i12, i19, i13, i16);
        }
    }

    /* JADX INFO: renamed from: K */
    public void m77187K(boolean z10) {
        this.f81029s = z10;
    }

    /* JADX INFO: renamed from: L */
    public void m77188L(ColorStateList colorStateList) {
        this.f81013c.m966b0(colorStateList);
    }

    /* JADX INFO: renamed from: M */
    public void m77189M(ColorStateList colorStateList) {
        C0214h c0214h = this.f81014d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        c0214h.m966b0(colorStateList);
    }

    /* JADX INFO: renamed from: N */
    public void m77190N(boolean z10) {
        this.f81030t = z10;
    }

    /* JADX INFO: renamed from: O */
    public void m77191O(boolean z10) {
        m77192P(z10, false);
    }

    /* JADX INFO: renamed from: P */
    public void m77192P(boolean z10, boolean z11) {
        Drawable drawable = this.f81020j;
        if (drawable != null) {
            if (z11) {
                m77204b(z10);
            } else {
                drawable.setAlpha(z10 ? 255 : 0);
                this.f81035y = z10 ? 1.0f : LlmConfig.TEMPERATURE_MIN;
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m77193Q(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = C15846a.m81062r(drawable).mutate();
            this.f81020j = drawableMutate;
            C15846a.m81059o(drawableMutate, this.f81022l);
            m77191O(this.f81011a.isChecked());
        } else {
            this.f81020j = f81009A;
        }
        LayerDrawable layerDrawable = this.f81026p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R$id.mtrl_card_checked_layer_id, this.f81020j);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m77194R(int i10) {
        this.f81017g = i10;
        m77186J(this.f81011a.getMeasuredWidth(), this.f81011a.getMeasuredHeight());
    }

    /* JADX INFO: renamed from: S */
    public void m77195S(int i10) {
        this.f81015e = i10;
    }

    /* JADX INFO: renamed from: T */
    public void m77196T(int i10) {
        this.f81016f = i10;
    }

    /* JADX INFO: renamed from: U */
    public void m77197U(ColorStateList colorStateList) {
        this.f81022l = colorStateList;
        Drawable drawable = this.f81020j;
        if (drawable != null) {
            C15846a.m81059o(drawable, colorStateList);
        }
    }

    /* JADX INFO: renamed from: V */
    public void m77198V(float f10) {
        m77201Y(this.f81023m.m1031w(f10));
        this.f81019i.invalidateSelf();
        if (m77209d0() || m77207c0()) {
            m77215g0();
        }
        if (m77209d0()) {
            m77221j0();
        }
    }

    /* JADX INFO: renamed from: W */
    public void m77199W(float f10) {
        this.f81013c.m967c0(f10);
        C0214h c0214h = this.f81014d;
        if (c0214h != null) {
            c0214h.m967c0(f10);
        }
        C0214h c0214h2 = this.f81028r;
        if (c0214h2 != null) {
            c0214h2.m967c0(f10);
        }
    }

    /* JADX INFO: renamed from: X */
    public void m77200X(ColorStateList colorStateList) {
        this.f81021k = colorStateList;
        m77223k0();
    }

    /* JADX INFO: renamed from: Y */
    public void m77201Y(C0218l c0218l) {
        this.f81023m = c0218l;
        this.f81013c.setShapeAppearanceModel(c0218l);
        C0214h c0214h = this.f81013c;
        c0214h.m971f0(!c0214h.m959T());
        C0214h c0214h2 = this.f81014d;
        if (c0214h2 != null) {
            c0214h2.setShapeAppearanceModel(c0218l);
        }
        C0214h c0214h3 = this.f81028r;
        if (c0214h3 != null) {
            c0214h3.setShapeAppearanceModel(c0218l);
        }
        C0214h c0214h4 = this.f81027q;
        if (c0214h4 != null) {
            c0214h4.setShapeAppearanceModel(c0218l);
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m77202Z(ColorStateList colorStateList) {
        if (this.f81024n == colorStateList) {
            return;
        }
        this.f81024n = colorStateList;
        m77225l0();
    }

    /* JADX INFO: renamed from: a0 */
    public void m77203a0(int i10) {
        if (i10 == this.f81018h) {
            return;
        }
        this.f81018h = i10;
        m77225l0();
    }

    /* JADX INFO: renamed from: b */
    public void m77204b(boolean z10) {
        float f10 = z10 ? 1.0f : LlmConfig.TEMPERATURE_MIN;
        float f11 = this.f81035y;
        if (z10) {
            f11 = 1.0f - f11;
        }
        ValueAnimator valueAnimator = this.f81031u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f81031u = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f81035y, f10);
        this.f81031u = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jf.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C14877b.m77176a(this.f81008a, valueAnimator2);
            }
        });
        this.f81031u.setInterpolator(this.f81032v);
        this.f81031u.setDuration((long) ((z10 ? this.f81033w : this.f81034x) * f11));
        this.f81031u.start();
    }

    /* JADX INFO: renamed from: b0 */
    public void m77205b0(int i10, int i11, int i12, int i13) {
        this.f81012b.set(i10, i11, i12, i13);
        m77215g0();
    }

    /* JADX INFO: renamed from: c */
    public final float m77206c() {
        return Math.max(Math.max(m77208d(this.f81023m.m1025q(), this.f81013c.m949J()), m77208d(this.f81023m.m1027s(), this.f81013c.m950K())), Math.max(m77208d(this.f81023m.m1020k(), this.f81013c.m992t()), m77208d(this.f81023m.m1018i(), this.f81013c.m991s())));
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m77207c0() {
        return this.f81011a.getPreventCornerOverlap() && !m77214g();
    }

    /* JADX INFO: renamed from: d */
    public final float m77208d(C0211e c0211e, float f10) {
        if (c0211e instanceof C0217k) {
            return (float) ((1.0d - f81010z) * ((double) f10));
        }
        return c0211e instanceof C0212f ? f10 / 2.0f : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m77209d0() {
        return this.f81011a.getPreventCornerOverlap() && m77214g() && this.f81011a.getUseCompatPadding();
    }

    /* JADX INFO: renamed from: e */
    public final float m77210e() {
        return this.f81011a.getMaxCardElevation() + (m77209d0() ? m77206c() : LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m77211e0() {
        if (this.f81011a.isClickable()) {
            return true;
        }
        View view = this.f81011a;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    /* JADX INFO: renamed from: f */
    public final float m77212f() {
        return (this.f81011a.getMaxCardElevation() * 1.5f) + (m77209d0() ? m77206c() : LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: f0 */
    public void m77213f0() {
        Drawable drawable = this.f81019i;
        Drawable drawableM77233t = m77211e0() ? m77233t() : this.f81014d;
        this.f81019i = drawableM77233t;
        if (drawable != drawableM77233t) {
            m77219i0(drawableM77233t);
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m77214g() {
        return this.f81013c.m959T();
    }

    /* JADX INFO: renamed from: g0 */
    public void m77215g0() {
        int iM77206c = (int) (((m77207c0() || m77209d0()) ? m77206c() : LlmConfig.TEMPERATURE_MIN) - m77235v());
        MaterialCardView materialCardView = this.f81011a;
        Rect rect = this.f81012b;
        materialCardView.m59979i(rect.left + iM77206c, rect.top + iM77206c, rect.right + iM77206c, rect.bottom + iM77206c);
    }

    /* JADX INFO: renamed from: h */
    public final Drawable m77216h() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        C0214h c0214hM77220j = m77220j();
        this.f81027q = c0214hM77220j;
        c0214hM77220j.m966b0(this.f81021k);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, this.f81027q);
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: h0 */
    public void m77217h0() {
        this.f81013c.m965a0(this.f81011a.getCardElevation());
    }

    /* JADX INFO: renamed from: i */
    public final Drawable m77218i() {
        if (!C20665b.f101536a) {
            return m77216h();
        }
        this.f81028r = m77220j();
        return new RippleDrawable(this.f81021k, null, this.f81028r);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m77219i0(Drawable drawable) {
        boolean z10 = this.f81011a.getForeground() instanceof InsetDrawable;
        MaterialCardView materialCardView = this.f81011a;
        if (z10) {
            ((InsetDrawable) materialCardView.getForeground()).setDrawable(drawable);
        } else {
            materialCardView.setForeground(m77180D(drawable));
        }
    }

    /* JADX INFO: renamed from: j */
    public final C0214h m77220j() {
        return new C0214h(this.f81023m);
    }

    /* JADX INFO: renamed from: j0 */
    public void m77221j0() {
        if (!m77181E()) {
            this.f81011a.setBackgroundInternal(m77180D(this.f81013c));
        }
        this.f81011a.setForeground(m77180D(this.f81019i));
    }

    /* JADX INFO: renamed from: k */
    public void m77222k() {
        Drawable drawable = this.f81025o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i10 = bounds.bottom;
            this.f81025o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            this.f81025o.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m77223k0() {
        Drawable drawable;
        if (C20665b.f101536a && (drawable = this.f81025o) != null) {
            ((RippleDrawable) drawable).setColor(this.f81021k);
            return;
        }
        C0214h c0214h = this.f81027q;
        if (c0214h != null) {
            c0214h.m966b0(this.f81021k);
        }
    }

    /* JADX INFO: renamed from: l */
    public C0214h m77224l() {
        return this.f81013c;
    }

    /* JADX INFO: renamed from: l0 */
    public void m77225l0() {
        this.f81014d.m977i0(this.f81018h, this.f81024n);
    }

    /* JADX INFO: renamed from: m */
    public ColorStateList m77226m() {
        return this.f81013c.m996x();
    }

    /* JADX INFO: renamed from: n */
    public ColorStateList m77227n() {
        return this.f81014d.m996x();
    }

    /* JADX INFO: renamed from: o */
    public Drawable m77228o() {
        return this.f81020j;
    }

    /* JADX INFO: renamed from: p */
    public int m77229p() {
        return this.f81017g;
    }

    /* JADX INFO: renamed from: q */
    public int m77230q() {
        return this.f81015e;
    }

    /* JADX INFO: renamed from: r */
    public int m77231r() {
        return this.f81016f;
    }

    /* JADX INFO: renamed from: s */
    public ColorStateList m77232s() {
        return this.f81022l;
    }

    /* JADX INFO: renamed from: t */
    public final Drawable m77233t() {
        if (this.f81025o == null) {
            this.f81025o = m77218i();
        }
        if (this.f81026p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f81025o, this.f81014d, this.f81020j});
            this.f81026p = layerDrawable;
            layerDrawable.setId(2, R$id.mtrl_card_checked_layer_id);
        }
        return this.f81026p;
    }

    /* JADX INFO: renamed from: u */
    public float m77234u() {
        return this.f81013c.m949J();
    }

    /* JADX INFO: renamed from: v */
    public final float m77235v() {
        return (this.f81011a.getPreventCornerOverlap() && this.f81011a.getUseCompatPadding()) ? (float) ((1.0d - f81010z) * ((double) this.f81011a.getCardViewRadius())) : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: w */
    public float m77236w() {
        return this.f81013c.m997y();
    }

    /* JADX INFO: renamed from: x */
    public ColorStateList m77237x() {
        return this.f81021k;
    }

    /* JADX INFO: renamed from: y */
    public C0218l m77238y() {
        return this.f81023m;
    }

    /* JADX INFO: renamed from: z */
    public int m77239z() {
        ColorStateList colorStateList = this.f81024n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }
}
