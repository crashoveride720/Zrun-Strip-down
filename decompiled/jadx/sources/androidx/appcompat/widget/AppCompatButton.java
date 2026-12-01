package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.appcompat.R$attr;
import androidx.core.widget.C0872i;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatButton extends Button {

    /* JADX INFO: renamed from: a */
    public final C0605d f2306a;

    /* JADX INFO: renamed from: b */
    public final C0649y f2307b;

    /* JADX INFO: renamed from: c */
    public C0623l f2308c;

    public AppCompatButton(Context context, AttributeSet attributeSet, int i10) {
        super(C0640t0.m2761b(context), attributeSet, i10);
        C0636r0.m2754a(this, getContext());
        C0605d c0605d = new C0605d(this);
        this.f2306a = c0605d;
        c0605d.m2525e(attributeSet, i10);
        C0649y c0649y = new C0649y(this);
        this.f2307b = c0649y;
        c0649y.m2815m(attributeSet, i10);
        c0649y.m2805b();
        getEmojiTextViewHelper().m2656c(attributeSet, i10);
    }

    private C0623l getEmojiTextViewHelper() {
        if (this.f2308c == null) {
            this.f2308c = new C0623l(this);
        }
        return this.f2308c;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0605d c0605d = this.f2306a;
        if (c0605d != null) {
            c0605d.m2522b();
        }
        C0649y c0649y = this.f2307b;
        if (c0649y != null) {
            c0649y.m2805b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (C0607d1.f2530c) {
            return super.getAutoSizeMaxTextSize();
        }
        C0649y c0649y = this.f2307b;
        if (c0649y != null) {
            return c0649y.m2807e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (C0607d1.f2530c) {
            return super.getAutoSizeMinTextSize();
        }
        C0649y c0649y = this.f2307b;
        if (c0649y != null) {
            return c0649y.m2808f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (C0607d1.f2530c) {
            return super.getAutoSizeStepGranularity();
        }
        C0649y c0649y = this.f2307b;
        if (c0649y != null) {
            return c0649y.m2809g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (C0607d1.f2530c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0649y c0649y = this.f2307b;
        return c0649y != null ? c0649y.m2810h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (C0607d1.f2530c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0649y c0649y = this.f2307b;
        if (c0649y != null) {
            return c0649y.m2811i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0872i.m4437r(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0605d c0605d = this.f2306a;
        if (c0605d != null) {
            return c0605d.m2523c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0605d c0605d = this.f2306a;
        if (c0605d != null) {
            return c0605d.m2524d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2307b.m2812j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2307b.m2813k();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        C0649y c0649y = this.f2307b;
        if (c0649y != null) {
            c0649y.m2817o(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        C0649y c0649y = this.f2307b;
        if (c0649y == null || C0607d1.f2530c || !c0649y.m2814l()) {
            return;
        }
        this.f2307b.m2806c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m2657d(z10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        if (C0607d1.f2530c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        C0649y c0649y = this.f2307b;
        if (c0649y != null) {
            c0649y.m2822t(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) throws IllegalArgumentException {
        if (C0607d1.f2530c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
            return;
        }
        C0649y c0649y = this.f2307b;
        if (c0649y != null) {
            c0649y.m2823u(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (C0607d1.f2530c) {
            super.setAutoSizeTextTypeWithDefaults(i10);
            return;
        }
        C0649y c0649y = this.f2307b;
        if (c0649y != null) {
            c0649y.m2824v(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0605d c0605d = this.f2306a;
        if (c0605d != null) {
            c0605d.m2526f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C0605d c0605d = this.f2306a;
        if (c0605d != null) {
            c0605d.m2527g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0872i.m4438s(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m2658e(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m2654a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z10) {
        C0649y c0649y = this.f2307b;
        if (c0649y != null) {
            c0649y.m2821s(z10);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0605d c0605d = this.f2306a;
        if (c0605d != null) {
            c0605d.m2529i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0605d c0605d = this.f2306a;
        if (c0605d != null) {
            c0605d.m2530j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f2307b.m2825w(colorStateList);
        this.f2307b.m2805b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f2307b.m2826x(mode);
        this.f2307b.m2805b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C0649y c0649y = this.f2307b;
        if (c0649y != null) {
            c0649y.m2819q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (C0607d1.f2530c) {
            super.setTextSize(i10, f10);
            return;
        }
        C0649y c0649y = this.f2307b;
        if (c0649y != null) {
            c0649y.m2801A(i10, f10);
        }
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.buttonStyle);
    }
}
