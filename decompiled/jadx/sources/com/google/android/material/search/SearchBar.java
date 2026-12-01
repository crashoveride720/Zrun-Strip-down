package com.google.android.material.search;

import ag.C0214h;
import ag.C0215i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0762c1;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$style;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.C10410u;
import com.zijun.voicelib.llm.LlmConfig;
import p470m1.C15846a;
import p517of.C16836a;

/* JADX INFO: loaded from: classes4.dex */
public class SearchBar extends Toolbar {

    /* JADX INFO: renamed from: j0 */
    public static final int f63351j0 = R$style.Widget_Material3_SearchBar;

    /* JADX INFO: renamed from: U */
    public final TextView f63352U;

    /* JADX INFO: renamed from: V */
    public final boolean f63353V;

    /* JADX INFO: renamed from: W */
    public final boolean f63354W;

    /* JADX INFO: renamed from: a0 */
    public final Drawable f63355a0;

    /* JADX INFO: renamed from: b0 */
    public final boolean f63356b0;

    /* JADX INFO: renamed from: c0 */
    public final boolean f63357c0;

    /* JADX INFO: renamed from: d0 */
    public View f63358d0;

    /* JADX INFO: renamed from: e0 */
    public Integer f63359e0;

    /* JADX INFO: renamed from: f0 */
    public Drawable f63360f0;

    /* JADX INFO: renamed from: g0 */
    public int f63361g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f63362h0;

    /* JADX INFO: renamed from: i0 */
    public C0214h f63363i0;

    /* JADX INFO: renamed from: V */
    private Drawable m60875V(Drawable drawable) {
        int iM84141d;
        if (!this.f63356b0 || drawable == null) {
            return drawable;
        }
        Integer num = this.f63359e0;
        if (num != null) {
            iM84141d = num.intValue();
        } else {
            iM84141d = C16836a.m84141d(this, drawable == this.f63355a0 ? R$attr.colorOnSurfaceVariant : R$attr.colorOnSurface);
        }
        Drawable drawableM81062r = C15846a.m81062r(drawable.mutate());
        C15846a.m81058n(drawableM81062r, iM84141d);
        return drawableM81062r;
    }

    private void setNavigationIconDecorative(boolean z10) {
        ImageButton imageButtonM60777d = C10410u.m60777d(this);
        if (imageButtonM60777d == null) {
            return;
        }
        imageButtonM60777d.setClickable(!z10);
        imageButtonM60777d.setFocusable(!z10);
        Drawable background = imageButtonM60777d.getBackground();
        if (background != null) {
            this.f63360f0 = background;
        }
        imageButtonM60777d.setBackgroundDrawable(z10 ? null : this.f63360f0);
        m60881Y();
    }

    /* JADX INFO: renamed from: S */
    public final int m60876S(int i10, int i11) {
        return i10 == 0 ? i11 : i10;
    }

    /* JADX INFO: renamed from: T */
    public final void m60877T() {
        View view = this.f63358d0;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i10 = measuredWidth2 + measuredWidth;
        int measuredHeight = this.f63358d0.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        m60878U(this.f63358d0, measuredWidth2, measuredHeight2, i10, measuredHeight2 + measuredHeight);
    }

    /* JADX INFO: renamed from: U */
    public final void m60878U(View view, int i10, int i11, int i12, int i13) {
        if (C0762c1.m3952A(this) == 1) {
            view.layout(getMeasuredWidth() - i12, i11, getMeasuredWidth() - i10, i13);
        } else {
            view.layout(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m60879W(int i10, int i11) {
        View view = this.f63358d0;
        if (view != null) {
            view.measure(i10, i11);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m60880X() {
        if (this.f63354W && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = m60876S(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = m60876S(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = m60876S(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = m60876S(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m60881Y() {
        int width;
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        int right = 0;
        boolean z10 = getLayoutDirection() == 1;
        ImageButton imageButtonM60777d = C10410u.m60777d(this);
        if (imageButtonM60777d == null || !imageButtonM60777d.isClickable()) {
            width = 0;
        } else {
            width = z10 ? getWidth() - imageButtonM60777d.getLeft() : imageButtonM60777d.getRight();
        }
        ActionMenuView actionMenuViewM60774a = C10410u.m60774a(this);
        if (actionMenuViewM60774a != null) {
            right = z10 ? actionMenuViewM60774a.getRight() : getWidth() - actionMenuViewM60774a.getLeft();
        }
        float f10 = -(z10 ? right : width);
        if (!z10) {
            width = right;
        }
        setHandwritingBoundsOffsets(f10, LlmConfig.TEMPERATURE_MIN, -width, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: Z */
    public final void m60882Z() {
        if (getLayoutParams() instanceof AppBarLayout.C10272d) {
            AppBarLayout.C10272d c10272d = (AppBarLayout.C10272d) getLayoutParams();
            if (this.f63362h0) {
                if (c10272d.m59591c() == 0) {
                    c10272d.m59595g(53);
                }
            } else if (c10272d.m59591c() == 53) {
                c10272d.m59595g(0);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f63353V && this.f63358d0 == null && !(view instanceof ActionMenuView)) {
            this.f63358d0 = view;
            view.setAlpha(LlmConfig.TEMPERATURE_MIN);
        }
        super.addView(view, i10, layoutParams);
    }

    public View getCenterView() {
        return this.f63358d0;
    }

    public float getCompatElevation() {
        C0214h c0214h = this.f63363i0;
        return c0214h != null ? c0214h.m995w() : C0762c1.m4032v(this);
    }

    public float getCornerSize() {
        return this.f63363i0.m949J();
    }

    public int getDefaultMarginVerticalResource() {
        return R$dimen.m3_searchbar_margin_vertical;
    }

    public int getDefaultNavigationIconResource() {
        return R$drawable.ic_search_black_24;
    }

    public CharSequence getHint() {
        return this.f63352U.getHint();
    }

    public int getMenuResId() {
        return this.f63361g0;
    }

    public int getStrokeColor() {
        return this.f63363i0.m945F().getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f63363i0.m947H();
    }

    public CharSequence getText() {
        return this.f63352U.getText();
    }

    public TextView getTextView() {
        return this.f63352U;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0215i.m1007f(this, this.f63363i0);
        m60880X();
        m60882Z();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        accessibilityNodeInfo.setHintText(getHint());
        accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m60877T();
        m60881Y();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        m60879W(i10, i11);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setText(savedState.f63364a);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.f63364a = text == null ? null : text.toString();
        return savedState;
    }

    public void setCenterView(View view) {
        View view2 = this.f63358d0;
        if (view2 != null) {
            removeView(view2);
            this.f63358d0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z10) {
        this.f63362h0 = z10;
        m60882Z();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C0214h c0214h = this.f63363i0;
        if (c0214h != null) {
            c0214h.m965a0(f10);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.f63352U.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m60875V(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f63357c0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z10) {
        throw null;
    }

    public void setStrokeColor(int i10) {
        if (getStrokeColor() != i10) {
            this.f63363i0.m979j0(ColorStateList.valueOf(i10));
        }
    }

    public void setStrokeWidth(float f10) {
        if (getStrokeWidth() != f10) {
            this.f63363i0.m981k0(f10);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(CharSequence charSequence) {
        this.f63352U.setText(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* JADX INFO: renamed from: x */
    public void mo2458x(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof C0536e;
        if (z10) {
            ((C0536e) menu).m2185i0();
        }
        super.mo2458x(i10);
        this.f63361g0 = i10;
        if (z10) {
            ((C0536e) menu).m2183h0();
        }
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* JADX INFO: renamed from: h */
        public boolean f63365h;

        public ScrollingViewBehavior() {
            this.f63365h = false;
        }

        @Override // com.google.android.material.appbar.AbstractC10275b
        /* JADX INFO: renamed from: T */
        public boolean mo59612T() {
            return true;
        }

        /* JADX INFO: renamed from: Y */
        public final void m60886Y(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            appBarLayout.setTargetElevation(LlmConfig.TEMPERATURE_MIN);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: l */
        public boolean mo3718l(CoordinatorLayout coordinatorLayout, View view, View view2) {
            boolean zMo3718l = super.mo3718l(coordinatorLayout, view, view2);
            if (!this.f63365h && (view2 instanceof AppBarLayout)) {
                this.f63365h = true;
                m60886Y((AppBarLayout) view2);
            }
            return zMo3718l;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f63365h = false;
        }
    }

    public void setHint(int i10) {
        this.f63352U.setHint(i10);
    }

    public void setText(int i10) {
        this.f63352U.setText(i10);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10432a();

        /* JADX INFO: renamed from: a */
        public String f63364a;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchBar$SavedState$a */
        public class C10432a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f63364a = parcel.readString();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f63364a);
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
