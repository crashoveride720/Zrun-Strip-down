package com.google.android.material.textfield;

import ag.C0214h;
import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.C0602c;
import androidx.appcompat.widget.C0620j0;
import androidx.core.view.C0762c1;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10397h;
import com.google.android.material.internal.C10409t;
import eg.C13368a;
import java.util.List;
import p470m1.C15846a;
import p517of.C16836a;
import p731xf.C20156c;

/* JADX INFO: renamed from: com.google.android.material.textfield.w */
/* JADX INFO: loaded from: classes4.dex */
public class C10518w extends C0602c {

    /* JADX INFO: renamed from: e */
    public final C0620j0 f63836e;

    /* JADX INFO: renamed from: f */
    public final AccessibilityManager f63837f;

    /* JADX INFO: renamed from: g */
    public final Rect f63838g;

    /* JADX INFO: renamed from: h */
    public final int f63839h;

    /* JADX INFO: renamed from: i */
    public final float f63840i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f63841j;

    /* JADX INFO: renamed from: k */
    public int f63842k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f63843l;

    /* JADX INFO: renamed from: com.google.android.material.textfield.w$a */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            C10518w c10518w = C10518w.this;
            C10518w.this.m61491l(i10 < 0 ? c10518w.f63836e.m2641v() : c10518w.getAdapter().getItem(i10));
            AdapterView.OnItemClickListener onItemClickListener = C10518w.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = C10518w.this.f63836e.m2644y();
                    i10 = C10518w.this.f63836e.m2643x();
                    j10 = C10518w.this.f63836e.m2642w();
                }
                onItemClickListener.onItemClick(C10518w.this.f63836e.mo2120p(), view, i10, j10);
            }
            C10518w.this.f63836e.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.w$b */
    public class b<T> extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a */
        public ColorStateList f63845a;

        /* JADX INFO: renamed from: b */
        public ColorStateList f63846b;

        public b(Context context, int i10, String[] strArr) {
            super(context, i10, strArr);
            m61497f();
        }

        /* JADX INFO: renamed from: a */
        public final ColorStateList m61492a() {
            if (!m61494c() || !m61495d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            int colorForState = C10518w.this.f63843l.getColorForState(iArr2, 0);
            int colorForState2 = C10518w.this.f63843l.getColorForState(iArr, 0);
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{C16836a.m84146i(C10518w.this.f63842k, colorForState), C16836a.m84146i(C10518w.this.f63842k, colorForState2), C10518w.this.f63842k});
        }

        /* JADX INFO: renamed from: b */
        public final Drawable m61493b() {
            if (!m61494c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(C10518w.this.f63842k);
            if (this.f63846b == null) {
                return colorDrawable;
            }
            C15846a.m81059o(colorDrawable, this.f63845a);
            return new RippleDrawable(this.f63846b, colorDrawable, null);
        }

        /* JADX INFO: renamed from: c */
        public final boolean m61494c() {
            return C10518w.this.f63842k != 0;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m61495d() {
            return C10518w.this.f63843l != null;
        }

        /* JADX INFO: renamed from: e */
        public final ColorStateList m61496e() {
            if (!m61495d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{C10518w.this.f63843l.getColorForState(iArr, 0), 0});
        }

        /* JADX INFO: renamed from: f */
        public void m61497f() {
            this.f63846b = m61496e();
            this.f63845a = m61492a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                C0762c1.m4027s0(textView, C10518w.this.getText().toString().contentEquals(textView.getText()) ? m61493b() : null);
            }
            return view2;
        }
    }

    public C10518w(Context context, AttributeSet attributeSet, int i10) {
        super(C13368a.m71801c(context, attributeSet, i10, 0), attributeSet, i10);
        this.f63838g = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM60772i = C10409t.m60772i(context2, attributeSet, R$styleable.MaterialAutoCompleteTextView, i10, R$style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (typedArrayM60772i.hasValue(R$styleable.MaterialAutoCompleteTextView_android_inputType) && typedArrayM60772i.getInt(R$styleable.MaterialAutoCompleteTextView_android_inputType, 0) == 0) {
            setKeyListener(null);
        }
        this.f63839h = typedArrayM60772i.getResourceId(R$styleable.MaterialAutoCompleteTextView_simpleItemLayout, R$layout.mtrl_auto_complete_simple_item);
        this.f63840i = typedArrayM60772i.getDimensionPixelOffset(R$styleable.MaterialAutoCompleteTextView_android_popupElevation, R$dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (typedArrayM60772i.hasValue(R$styleable.MaterialAutoCompleteTextView_dropDownBackgroundTint)) {
            this.f63841j = ColorStateList.valueOf(typedArrayM60772i.getColor(R$styleable.MaterialAutoCompleteTextView_dropDownBackgroundTint, 0));
        }
        this.f63842k = typedArrayM60772i.getColor(R$styleable.MaterialAutoCompleteTextView_simpleItemSelectedColor, 0);
        this.f63843l = C20156c.m95361a(context2, typedArrayM60772i, R$styleable.MaterialAutoCompleteTextView_simpleItemSelectedRippleColor);
        this.f63837f = (AccessibilityManager) context2.getSystemService("accessibility");
        C0620j0 c0620j0 = new C0620j0(context2);
        this.f63836e = c0620j0;
        c0620j0.m2621J(true);
        c0620j0.m2615D(this);
        c0620j0.m2620I(2);
        c0620j0.mo2342n(getAdapter());
        c0620j0.m2623L(new a());
        if (typedArrayM60772i.hasValue(R$styleable.MaterialAutoCompleteTextView_simpleItems)) {
            setSimpleItems(typedArrayM60772i.getResourceId(R$styleable.MaterialAutoCompleteTextView_simpleItems, 0));
        }
        typedArrayM60772i.recycle();
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (m61486g()) {
            this.f63836e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    /* JADX INFO: renamed from: f */
    public final TextInputLayout m61485f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m61486g() {
        return m61488i() || m61487h();
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f63841j;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutM61485f = m61485f();
        return (textInputLayoutM61485f == null || !textInputLayoutM61485f.m61203R()) ? super.getHint() : textInputLayoutM61485f.getHint();
    }

    public float getPopupElevation() {
        return this.f63840i;
    }

    public int getSimpleItemSelectedColor() {
        return this.f63842k;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f63843l;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m61487h() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f63837f;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f63837f.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m61488i() {
        AccessibilityManager accessibilityManager = this.f63837f;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    /* JADX INFO: renamed from: j */
    public final int m61489j() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutM61485f = m61485f();
        int i10 = 0;
        if (adapter == null || textInputLayoutM61485f == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f63836e.m2643x()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutM61485f);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableM2633h = this.f63836e.m2633h();
        if (drawableM2633h != null) {
            drawableM2633h.getPadding(this.f63838g);
            Rect rect = this.f63838g;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutM61485f.getEndIconView().getMeasuredWidth();
    }

    /* JADX INFO: renamed from: k */
    public final void m61490k() {
        TextInputLayout textInputLayoutM61485f = m61485f();
        if (textInputLayoutM61485f != null) {
            textInputLayoutM61485f.m61233p0();
        }
    }

    /* JADX INFO: renamed from: l */
    public final <T extends ListAdapter & Filterable> void m61491l(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutM61485f = m61485f();
        if (textInputLayoutM61485f != null && textInputLayoutM61485f.m61203R() && super.getHint() == null && C10397h.m60671d()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f63836e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m61489j()), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z10) {
        if (m61486g()) {
            return;
        }
        super.onWindowFocusChanged(z10);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t10) {
        super.setAdapter(t10);
        this.f63836e.mo2342n(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        C0620j0 c0620j0 = this.f63836e;
        if (c0620j0 != null) {
            c0620j0.m2630b(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f63841j = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof C0214h) {
            ((C0214h) dropDownBackground).m966b0(this.f63841j);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f63836e.m2624M(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        m61490k();
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f63842k = i10;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).m61497f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f63843l = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).m61497f();
        }
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new b(getContext(), this.f63839h, strArr));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (m61486g()) {
            this.f63836e.mo2114c();
        } else {
            super.showDropDown();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    public C10518w(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.autoCompleteTextViewStyle);
    }
}
