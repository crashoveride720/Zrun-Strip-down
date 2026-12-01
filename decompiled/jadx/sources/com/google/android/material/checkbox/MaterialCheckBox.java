package com.google.android.material.checkbox;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.C0608e;
import androidx.appcompat.widget.C0646w0;
import androidx.core.widget.C0866c;
import androidx.vectordrawable.graphics.drawable.AbstractC1238b;
import androidx.vectordrawable.graphics.drawable.C1239c;
import com.baidu.p055ar.constants.HttpConstants;
import com.google.android.material.R$attr;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10409t;
import com.google.android.material.internal.C10412w;
import com.zijun.voicelib.llm.LlmConfig;
import eg.C13368a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p355h.C14083a;
import p470m1.C15846a;
import p517of.C16836a;
import p579qf.C17664d;
import p731xf.C20156c;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialCheckBox extends C0608e {

    /* JADX INFO: renamed from: A */
    public static final int[] f62638A;

    /* JADX INFO: renamed from: B */
    public static final int[][] f62639B;

    /* JADX INFO: renamed from: C */
    @SuppressLint({"DiscouragedApi"})
    public static final int f62640C;

    /* JADX INFO: renamed from: y */
    public static final int f62641y = R$style.Widget_MaterialComponents_CompoundButton_CheckBox;

    /* JADX INFO: renamed from: z */
    public static final int[] f62642z = {R$attr.state_indeterminate};

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet<InterfaceC10332c> f62643e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashSet<InterfaceC10331b> f62644f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f62645g;

    /* JADX INFO: renamed from: h */
    public boolean f62646h;

    /* JADX INFO: renamed from: i */
    public boolean f62647i;

    /* JADX INFO: renamed from: j */
    public boolean f62648j;

    /* JADX INFO: renamed from: k */
    public CharSequence f62649k;

    /* JADX INFO: renamed from: l */
    public Drawable f62650l;

    /* JADX INFO: renamed from: m */
    public Drawable f62651m;

    /* JADX INFO: renamed from: n */
    public boolean f62652n;

    /* JADX INFO: renamed from: o */
    public ColorStateList f62653o;

    /* JADX INFO: renamed from: p */
    public ColorStateList f62654p;

    /* JADX INFO: renamed from: q */
    public PorterDuff.Mode f62655q;

    /* JADX INFO: renamed from: r */
    public int f62656r;

    /* JADX INFO: renamed from: s */
    public int[] f62657s;

    /* JADX INFO: renamed from: t */
    public boolean f62658t;

    /* JADX INFO: renamed from: u */
    public CharSequence f62659u;

    /* JADX INFO: renamed from: v */
    public CompoundButton.OnCheckedChangeListener f62660v;

    /* JADX INFO: renamed from: w */
    public final C1239c f62661w;

    /* JADX INFO: renamed from: x */
    public final AbstractC1238b f62662x;

    /* JADX INFO: renamed from: com.google.android.material.checkbox.MaterialCheckBox$a */
    public class C10330a extends AbstractC1238b {
        public C10330a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.AbstractC1238b
        public void onAnimationEnd(Drawable drawable) {
            super.onAnimationEnd(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.f62653o;
            if (colorStateList != null) {
                C15846a.m81059o(drawable, colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.AbstractC1238b
        public void onAnimationStart(Drawable drawable) {
            super.onAnimationStart(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.f62653o;
            if (colorStateList != null) {
                C15846a.m81058n(drawable, colorStateList.getColorForState(materialCheckBox.f62657s, MaterialCheckBox.this.f62653o.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.checkbox.MaterialCheckBox$b */
    public interface InterfaceC10331b {
        /* JADX INFO: renamed from: a */
        void m60111a(MaterialCheckBox materialCheckBox, int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.checkbox.MaterialCheckBox$c */
    public interface InterfaceC10332c {
        /* JADX INFO: renamed from: a */
        void m60112a(MaterialCheckBox materialCheckBox, boolean z10);
    }

    static {
        int i10 = R$attr.state_error;
        f62638A = new int[]{i10};
        f62639B = new int[][]{new int[]{R.attr.state_enabled, i10}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        f62640C = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", HttpConstants.OS_TYPE_VALUE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCheckBox(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f62641y;
        super(C13368a.m71801c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f62643e = new LinkedHashSet<>();
        this.f62644f = new LinkedHashSet<>();
        this.f62661w = C1239c.m6661a(getContext(), R$drawable.mtrl_checkbox_button_checked_unchecked);
        this.f62662x = new C10330a();
        Context context2 = getContext();
        this.f62650l = C0866c.m4381a(this);
        this.f62653o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        C0646w0 c0646w0M60773j = C10409t.m60773j(context2, attributeSet, R$styleable.MaterialCheckBox, i10, i11, new int[0]);
        this.f62651m = c0646w0M60773j.m2782g(R$styleable.MaterialCheckBox_buttonIcon);
        if (this.f62650l != null && C10409t.m60770g(context2) && m60101c(c0646w0M60773j)) {
            super.setButtonDrawable((Drawable) null);
            this.f62650l = C14083a.m74069b(context2, R$drawable.mtrl_checkbox_button);
            this.f62652n = true;
            if (this.f62651m == null) {
                this.f62651m = C14083a.m74069b(context2, R$drawable.mtrl_checkbox_button_icon);
            }
        }
        this.f62654p = C20156c.m95362b(context2, c0646w0M60773j, R$styleable.MaterialCheckBox_buttonIconTint);
        this.f62655q = C10412w.m60790i(c0646w0M60773j.m2786k(R$styleable.MaterialCheckBox_buttonIconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f62646h = c0646w0M60773j.m2776a(R$styleable.MaterialCheckBox_useMaterialThemeColors, false);
        this.f62647i = c0646w0M60773j.m2776a(R$styleable.MaterialCheckBox_centerIfNoTextEnabled, true);
        this.f62648j = c0646w0M60773j.m2776a(R$styleable.MaterialCheckBox_errorShown, false);
        this.f62649k = c0646w0M60773j.m2791p(R$styleable.MaterialCheckBox_errorAccessibilityLabel);
        if (c0646w0M60773j.m2794s(R$styleable.MaterialCheckBox_checkedState)) {
            setCheckedState(c0646w0M60773j.m2786k(R$styleable.MaterialCheckBox_checkedState, 0));
        }
        c0646w0M60773j.m2796x();
        m60103e();
    }

    private String getButtonStateDescription() {
        int i10 = this.f62656r;
        if (i10 == 1) {
            return getResources().getString(R$string.mtrl_checkbox_state_description_checked);
        }
        return i10 == 0 ? getResources().getString(R$string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R$string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f62645g == null) {
            int[][] iArr = f62639B;
            int[] iArr2 = new int[iArr.length];
            int iM84141d = C16836a.m84141d(this, R$attr.colorControlActivated);
            int iM84141d2 = C16836a.m84141d(this, R$attr.colorError);
            int iM84141d3 = C16836a.m84141d(this, R$attr.colorSurface);
            int iM84141d4 = C16836a.m84141d(this, R$attr.colorOnSurface);
            iArr2[0] = C16836a.m84147j(iM84141d3, iM84141d2, 1.0f);
            iArr2[1] = C16836a.m84147j(iM84141d3, iM84141d, 1.0f);
            iArr2[2] = C16836a.m84147j(iM84141d3, iM84141d4, 0.54f);
            iArr2[3] = C16836a.m84147j(iM84141d3, iM84141d4, 0.38f);
            iArr2[4] = C16836a.m84147j(iM84141d3, iM84141d4, 0.38f);
            this.f62645g = new ColorStateList(iArr, iArr2);
        }
        return this.f62645g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f62653o;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m60101c(C0646w0 c0646w0) {
        return c0646w0.m2789n(R$styleable.MaterialCheckBox_android_button, 0) == f62640C && c0646w0.m2789n(R$styleable.MaterialCheckBox_buttonCompat, 0) == 0;
    }

    /* JADX INFO: renamed from: d */
    public boolean m60102d() {
        return this.f62648j;
    }

    /* JADX INFO: renamed from: e */
    public final void m60103e() {
        this.f62650l = C17664d.m86210c(this.f62650l, this.f62653o, C0866c.m4383c(this));
        this.f62651m = C17664d.m86210c(this.f62651m, this.f62654p, this.f62655q);
        m60105g();
        m60106h();
        super.setButtonDrawable(C17664d.m86208a(this.f62650l, this.f62651m));
        refreshDrawableState();
    }

    /* JADX INFO: renamed from: f */
    public final void m60104f() {
        if (Build.VERSION.SDK_INT < 30 || this.f62659u != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    /* JADX INFO: renamed from: g */
    public final void m60105g() {
        C1239c c1239c;
        if (this.f62652n) {
            C1239c c1239c2 = this.f62661w;
            if (c1239c2 != null) {
                c1239c2.m6667f(this.f62662x);
                this.f62661w.m6664b(this.f62662x);
            }
            Drawable drawable = this.f62650l;
            if (!(drawable instanceof AnimatedStateListDrawable) || (c1239c = this.f62661w) == null) {
                return;
            }
            ((AnimatedStateListDrawable) drawable).addTransition(R$id.checked, R$id.unchecked, c1239c, false);
            ((AnimatedStateListDrawable) this.f62650l).addTransition(R$id.indeterminate, R$id.unchecked, this.f62661w, false);
        }
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f62650l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f62651m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f62654p;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f62655q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f62653o;
    }

    public int getCheckedState() {
        return this.f62656r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f62649k;
    }

    /* JADX INFO: renamed from: h */
    public final void m60106h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f62650l;
        if (drawable != null && (colorStateList2 = this.f62653o) != null) {
            C15846a.m81059o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f62651m;
        if (drawable2 == null || (colorStateList = this.f62654p) == null) {
            return;
        }
        C15846a.m81059o(drawable2, colorStateList);
    }

    /* JADX INFO: renamed from: i */
    public final void m60107i() {
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f62656r == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f62646h && this.f62653o == null && this.f62654p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f62642z);
        }
        if (m60102d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f62638A);
        }
        this.f62657s = C17664d.m86212e(iArrOnCreateDrawableState);
        m60107i();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawableM4381a;
        if (!this.f62647i || !TextUtils.isEmpty(getText()) || (drawableM4381a = C0866c.m4381a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableM4381a.getIntrinsicWidth()) / 2) * (C10412w.m60789h(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, LlmConfig.TEMPERATURE_MIN);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableM4381a.getBounds();
            C15846a.m81056l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && m60102d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f62649k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.f62663a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f62663a = getCheckedState();
        return savedState;
    }

    @Override // androidx.appcompat.widget.C0608e, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(C14083a.m74069b(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f62651m = drawable;
        m60103e();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(C14083a.m74069b(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f62654p == colorStateList) {
            return;
        }
        this.f62654p = colorStateList;
        m60103e();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f62655q == mode) {
            return;
        }
        this.f62655q = mode;
        m60103e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f62653o == colorStateList) {
            return;
        }
        this.f62653o = colorStateList;
        m60103e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m60103e();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f62647i = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f62656r != i10) {
            this.f62656r = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            m60104f();
            if (this.f62658t) {
                return;
            }
            this.f62658t = true;
            LinkedHashSet<InterfaceC10331b> linkedHashSet = this.f62644f;
            if (linkedHashSet != null) {
                Iterator<InterfaceC10331b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().m60111a(this, this.f62656r);
                }
            }
            if (this.f62656r != 2 && (onCheckedChangeListener = this.f62660v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f62658t = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        m60107i();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f62649k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.f62648j == z10) {
            return;
        }
        this.f62648j = z10;
        refreshDrawableState();
        Iterator<InterfaceC10332c> it = this.f62643e.iterator();
        while (it.hasNext()) {
            it.next().m60112a(this, this.f62648j);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f62660v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f62659u = charSequence;
        if (charSequence == null) {
            m60104f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f62646h = z10;
        if (z10) {
            C0866c.m4384d(this, getMaterialThemeColorsTintList());
        } else {
            C0866c.m4384d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // androidx.appcompat.widget.C0608e, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f62650l = drawable;
        this.f62652n = false;
        m60103e();
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10329a();

        /* JADX INFO: renamed from: a */
        public int f62663a;

        /* JADX INFO: renamed from: com.google.android.material.checkbox.MaterialCheckBox$SavedState$a */
        public class C10329a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f62663a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }

        /* JADX INFO: renamed from: a */
        public final String m60108a() {
            int i10 = this.f62663a;
            if (i10 != 1) {
                return i10 != 2 ? "unchecked" : "indeterminate";
            }
            return "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + m60108a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f62663a));
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public /* synthetic */ SavedState(Parcel parcel, C10330a c10330a) {
            this(parcel);
        }
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.checkboxStyle);
    }
}
