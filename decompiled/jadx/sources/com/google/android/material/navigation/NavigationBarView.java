package com.google.android.material.navigation;

import ag.C0214h;
import ag.C0215i;
import ag.C0218l;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.InterfaceC0541j;
import androidx.appcompat.widget.C0646w0;
import androidx.core.view.C0762c1;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$dimen;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10409t;
import eg.C13368a;
import p400j.C14707g;
import p470m1.C15846a;
import p579qf.C17664d;
import p731xf.C20156c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NavigationBarView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final C10428d f63241a;

    /* JADX INFO: renamed from: b */
    public final AbstractC10429e f63242b;

    /* JADX INFO: renamed from: c */
    public final NavigationBarPresenter f63243c;

    /* JADX INFO: renamed from: d */
    public MenuInflater f63244d;

    /* JADX INFO: renamed from: e */
    public InterfaceC10419c f63245e;

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationBarView$a */
    public class C10417a implements C0536e.a {
        public C10417a() {
        }

        @Override // androidx.appcompat.view.menu.C0536e.a
        /* JADX INFO: renamed from: a */
        public boolean mo1835a(C0536e c0536e, MenuItem menuItem) {
            NavigationBarView.m60804a(NavigationBarView.this);
            return (NavigationBarView.this.f63245e == null || NavigationBarView.this.f63245e.mo1525a(menuItem)) ? false : true;
        }

        @Override // androidx.appcompat.view.menu.C0536e.a
        /* JADX INFO: renamed from: b */
        public void mo1838b(C0536e c0536e) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationBarView$b */
    public interface InterfaceC10418b {
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationBarView$c */
    public interface InterfaceC10419c {
        /* JADX INFO: renamed from: a */
        boolean mo1525a(MenuItem menuItem);
    }

    public NavigationBarView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(C13368a.m71801c(context, attributeSet, i10, i11), attributeSet, i10);
        NavigationBarPresenter navigationBarPresenter = new NavigationBarPresenter();
        this.f63243c = navigationBarPresenter;
        Context context2 = getContext();
        C0646w0 c0646w0M60773j = C10409t.m60773j(context2, attributeSet, R$styleable.NavigationBarView, i10, i11, R$styleable.NavigationBarView_itemTextAppearanceInactive, R$styleable.NavigationBarView_itemTextAppearanceActive);
        C10428d c10428d = new C10428d(context2, getClass(), getMaxItemCount());
        this.f63241a = c10428d;
        AbstractC10429e abstractC10429eMo59799c = mo59799c(context2);
        this.f63242b = abstractC10429eMo59799c;
        navigationBarPresenter.m60800c(abstractC10429eMo59799c);
        navigationBarPresenter.m60799a(1);
        abstractC10429eMo59799c.setPresenter(navigationBarPresenter);
        c10428d.m2170b(navigationBarPresenter);
        navigationBarPresenter.mo2098l(getContext(), c10428d);
        if (c0646w0M60773j.m2794s(R$styleable.NavigationBarView_itemIconTint)) {
            abstractC10429eMo59799c.setIconTintList(c0646w0M60773j.m2778c(R$styleable.NavigationBarView_itemIconTint));
        } else {
            abstractC10429eMo59799c.setIconTintList(abstractC10429eMo59799c.m60865e(R.attr.textColorSecondary));
        }
        setItemIconSize(c0646w0M60773j.m2781f(R$styleable.NavigationBarView_itemIconSize, getResources().getDimensionPixelSize(R$dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (c0646w0M60773j.m2794s(R$styleable.NavigationBarView_itemTextAppearanceInactive)) {
            setItemTextAppearanceInactive(c0646w0M60773j.m2789n(R$styleable.NavigationBarView_itemTextAppearanceInactive, 0));
        }
        if (c0646w0M60773j.m2794s(R$styleable.NavigationBarView_itemTextAppearanceActive)) {
            setItemTextAppearanceActive(c0646w0M60773j.m2789n(R$styleable.NavigationBarView_itemTextAppearanceActive, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(c0646w0M60773j.m2776a(R$styleable.NavigationBarView_itemTextAppearanceActiveBoldEnabled, true));
        if (c0646w0M60773j.m2794s(R$styleable.NavigationBarView_itemTextColor)) {
            setItemTextColor(c0646w0M60773j.m2778c(R$styleable.NavigationBarView_itemTextColor));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListM86213f = C17664d.m86213f(background);
        if (background == null || colorStateListM86213f != null) {
            C0214h c0214h = new C0214h(C0218l.m1013e(context2, attributeSet, i10, i11).m1053m());
            if (colorStateListM86213f != null) {
                c0214h.m966b0(colorStateListM86213f);
            }
            c0214h.m956Q(context2);
            C0762c1.m4027s0(this, c0214h);
        }
        if (c0646w0M60773j.m2794s(R$styleable.NavigationBarView_itemPaddingTop)) {
            setItemPaddingTop(c0646w0M60773j.m2781f(R$styleable.NavigationBarView_itemPaddingTop, 0));
        }
        if (c0646w0M60773j.m2794s(R$styleable.NavigationBarView_itemPaddingBottom)) {
            setItemPaddingBottom(c0646w0M60773j.m2781f(R$styleable.NavigationBarView_itemPaddingBottom, 0));
        }
        if (c0646w0M60773j.m2794s(R$styleable.NavigationBarView_activeIndicatorLabelPadding)) {
            setActiveIndicatorLabelPadding(c0646w0M60773j.m2781f(R$styleable.NavigationBarView_activeIndicatorLabelPadding, 0));
        }
        if (c0646w0M60773j.m2794s(R$styleable.NavigationBarView_elevation)) {
            setElevation(c0646w0M60773j.m2781f(R$styleable.NavigationBarView_elevation, 0));
        }
        C15846a.m81059o(getBackground().mutate(), C20156c.m95362b(context2, c0646w0M60773j, R$styleable.NavigationBarView_backgroundTint));
        setLabelVisibilityMode(c0646w0M60773j.m2787l(R$styleable.NavigationBarView_labelVisibilityMode, -1));
        int iM2789n = c0646w0M60773j.m2789n(R$styleable.NavigationBarView_itemBackground, 0);
        if (iM2789n != 0) {
            abstractC10429eMo59799c.setItemBackgroundRes(iM2789n);
        } else {
            setItemRippleColor(C20156c.m95362b(context2, c0646w0M60773j, R$styleable.NavigationBarView_itemRippleColor));
        }
        int iM2789n2 = c0646w0M60773j.m2789n(R$styleable.NavigationBarView_itemActiveIndicatorStyle, 0);
        if (iM2789n2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iM2789n2, R$styleable.NavigationBarActiveIndicator);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationBarActiveIndicator_android_width, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationBarActiveIndicator_android_height, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.NavigationBarActiveIndicator_marginHorizontal, 0));
            setItemActiveIndicatorColor(C20156c.m95361a(context2, typedArrayObtainStyledAttributes, R$styleable.NavigationBarActiveIndicator_android_color));
            setItemActiveIndicatorShapeAppearance(C0218l.m1010b(context2, typedArrayObtainStyledAttributes.getResourceId(R$styleable.NavigationBarActiveIndicator_shapeAppearance, 0), 0).m1053m());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (c0646w0M60773j.m2794s(R$styleable.NavigationBarView_menu)) {
            m60806d(c0646w0M60773j.m2789n(R$styleable.NavigationBarView_menu, 0));
        }
        c0646w0M60773j.m2796x();
        addView(abstractC10429eMo59799c);
        c10428d.mo2164W(new C10417a());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC10418b m60804a(NavigationBarView navigationBarView) {
        navigationBarView.getClass();
        return null;
    }

    private MenuInflater getMenuInflater() {
        if (this.f63244d == null) {
            this.f63244d = new C14707g(getContext());
        }
        return this.f63244d;
    }

    /* JADX INFO: renamed from: c */
    public abstract AbstractC10429e mo59799c(Context context);

    /* JADX INFO: renamed from: d */
    public void m60806d(int i10) {
        this.f63243c.m60801m(true);
        getMenuInflater().inflate(i10, this.f63241a);
        this.f63243c.m60801m(false);
        this.f63243c.mo2096i(true);
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f63242b.getActiveIndicatorLabelPadding();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f63242b.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f63242b.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f63242b.getItemActiveIndicatorMarginHorizontal();
    }

    public C0218l getItemActiveIndicatorShapeAppearance() {
        return this.f63242b.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f63242b.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f63242b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f63242b.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f63242b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f63242b.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f63242b.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f63242b.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f63242b.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f63242b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f63242b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f63242b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f63242b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f63241a;
    }

    public InterfaceC0541j getMenuView() {
        return this.f63242b;
    }

    public NavigationBarPresenter getPresenter() {
        return this.f63243c;
    }

    public int getSelectedItemId() {
        return this.f63242b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0215i.m1006e(this);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f63241a.m2161T(savedState.f63246a);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f63246a = bundle;
        this.f63241a.m2163V(bundle);
        return savedState;
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.f63242b.setActiveIndicatorLabelPadding(i10);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        C0215i.m1005d(this, f10);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f63242b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f63242b.setItemActiveIndicatorEnabled(z10);
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f63242b.setItemActiveIndicatorHeight(i10);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f63242b.setItemActiveIndicatorMarginHorizontal(i10);
    }

    public void setItemActiveIndicatorShapeAppearance(C0218l c0218l) {
        this.f63242b.setItemActiveIndicatorShapeAppearance(c0218l);
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f63242b.setItemActiveIndicatorWidth(i10);
    }

    public void setItemBackground(Drawable drawable) {
        this.f63242b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i10) {
        this.f63242b.setItemBackgroundRes(i10);
    }

    public void setItemIconSize(int i10) {
        this.f63242b.setItemIconSize(i10);
    }

    public void setItemIconSizeRes(int i10) {
        setItemIconSize(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f63242b.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i10) {
        this.f63242b.setItemPaddingBottom(i10);
    }

    public void setItemPaddingTop(int i10) {
        this.f63242b.setItemPaddingTop(i10);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f63242b.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f63242b.setItemTextAppearanceActive(i10);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f63242b.setItemTextAppearanceActiveBoldEnabled(z10);
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f63242b.setItemTextAppearanceInactive(i10);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f63242b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f63242b.getLabelVisibilityMode() != i10) {
            this.f63242b.setLabelVisibilityMode(i10);
            this.f63243c.mo2096i(false);
        }
    }

    public void setOnItemReselectedListener(InterfaceC10418b interfaceC10418b) {
    }

    public void setOnItemSelectedListener(InterfaceC10419c interfaceC10419c) {
        this.f63245e = interfaceC10419c;
    }

    public void setSelectedItemId(int i10) {
        MenuItem menuItemFindItem = this.f63241a.findItem(i10);
        if (menuItemFindItem == null || this.f63241a.m2157P(menuItemFindItem, this.f63243c, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10416a();

        /* JADX INFO: renamed from: a */
        public Bundle f63246a;

        /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationBarView$SavedState$a */
        public class C10416a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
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
            m60807a(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }

        /* JADX INFO: renamed from: a */
        public final void m60807a(Parcel parcel, ClassLoader classLoader) {
            this.f63246a = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f63246a);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
