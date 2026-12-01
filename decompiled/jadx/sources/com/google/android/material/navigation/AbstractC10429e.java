package com.google.android.material.navigation;

import ag.C0214h;
import ag.C0218l;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.C0538g;
import androidx.appcompat.view.menu.InterfaceC0541j;
import androidx.core.view.C0762c1;
import com.google.android.material.R$attr;
import com.google.android.material.R$integer;
import com.google.android.material.badge.C10280a;
import com.google.android.material.internal.C10407r;
import java.util.HashSet;
import p333ff.C13670a;
import p355h.C14083a;
import p621s5.C18364a;
import p621s5.C18395r;
import p621s5.C18398u;
import p630t1.C18593g;
import p630t1.InterfaceC18591e;
import p646u1.C18939t;
import p681vf.C19501i;

/* JADX INFO: renamed from: com.google.android.material.navigation.e */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10429e extends ViewGroup implements InterfaceC0541j {

    /* JADX INFO: renamed from: F */
    public static final int[] f63315F = {R.attr.state_checked};

    /* JADX INFO: renamed from: G */
    public static final int[] f63316G = {-16842910};

    /* JADX INFO: renamed from: A */
    public C0218l f63317A;

    /* JADX INFO: renamed from: B */
    public boolean f63318B;

    /* JADX INFO: renamed from: C */
    public ColorStateList f63319C;

    /* JADX INFO: renamed from: D */
    public NavigationBarPresenter f63320D;

    /* JADX INFO: renamed from: E */
    public C0536e f63321E;

    /* JADX INFO: renamed from: a */
    public final C18398u f63322a;

    /* JADX INFO: renamed from: b */
    public final View.OnClickListener f63323b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18591e<AbstractC10427c> f63324c;

    /* JADX INFO: renamed from: d */
    public final SparseArray<View.OnTouchListener> f63325d;

    /* JADX INFO: renamed from: e */
    public int f63326e;

    /* JADX INFO: renamed from: f */
    public AbstractC10427c[] f63327f;

    /* JADX INFO: renamed from: g */
    public int f63328g;

    /* JADX INFO: renamed from: h */
    public int f63329h;

    /* JADX INFO: renamed from: i */
    public ColorStateList f63330i;

    /* JADX INFO: renamed from: j */
    public int f63331j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f63332k;

    /* JADX INFO: renamed from: l */
    public final ColorStateList f63333l;

    /* JADX INFO: renamed from: m */
    public int f63334m;

    /* JADX INFO: renamed from: n */
    public int f63335n;

    /* JADX INFO: renamed from: o */
    public boolean f63336o;

    /* JADX INFO: renamed from: p */
    public Drawable f63337p;

    /* JADX INFO: renamed from: q */
    public ColorStateList f63338q;

    /* JADX INFO: renamed from: r */
    public int f63339r;

    /* JADX INFO: renamed from: s */
    public final SparseArray<C10280a> f63340s;

    /* JADX INFO: renamed from: t */
    public int f63341t;

    /* JADX INFO: renamed from: u */
    public int f63342u;

    /* JADX INFO: renamed from: v */
    public int f63343v;

    /* JADX INFO: renamed from: w */
    public boolean f63344w;

    /* JADX INFO: renamed from: x */
    public int f63345x;

    /* JADX INFO: renamed from: y */
    public int f63346y;

    /* JADX INFO: renamed from: z */
    public int f63347z;

    /* JADX INFO: renamed from: com.google.android.material.navigation.e$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0538g itemData = ((AbstractC10427c) view).getItemData();
            if (AbstractC10429e.this.f63321E.m2157P(itemData, AbstractC10429e.this.f63320D, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public AbstractC10429e(Context context) {
        super(context);
        this.f63324c = new C18593g(5);
        this.f63325d = new SparseArray<>(5);
        this.f63328g = 0;
        this.f63329h = 0;
        this.f63340s = new SparseArray<>(5);
        this.f63341t = -1;
        this.f63342u = -1;
        this.f63343v = -1;
        this.f63318B = false;
        this.f63333l = m60865e(R.attr.textColorSecondary);
        if (isInEditMode()) {
            this.f63322a = null;
        } else {
            C18364a c18364a = new C18364a();
            this.f63322a = c18364a;
            c18364a.m89323z0(0);
            c18364a.mo89252g0(C19501i.m93683f(getContext(), R$attr.motionDurationMedium4, getResources().getInteger(R$integer.material_motion_duration_long_1)));
            c18364a.mo89255i0(C19501i.m93684g(getContext(), R$attr.motionEasingStandard, C13670a.f76474b));
            c18364a.m89314q0(new C10407r());
        }
        this.f63323b = new a();
        C0762c1.m4037x0(this, 1);
    }

    private AbstractC10427c getNewItem() {
        AbstractC10427c abstractC10427cMo75879b = this.f63324c.mo75879b();
        return abstractC10427cMo75879b == null ? mo60867g(getContext()) : abstractC10427cMo75879b;
    }

    private void setBadgeIfNeeded(AbstractC10427c abstractC10427c) {
        C10280a c10280a;
        int id2 = abstractC10427c.getId();
        if (m60869i(id2) && (c10280a = this.f63340s.get(id2)) != null) {
            abstractC10427c.setBadge(c10280a);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j
    /* JADX INFO: renamed from: a */
    public void mo2082a(C0536e c0536e) {
        this.f63321E = c0536e;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: d */
    public void m60864d() {
        removeAllViews();
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                if (abstractC10427c != null) {
                    this.f63324c.mo75878a(abstractC10427c);
                    abstractC10427c.m60844h();
                }
            }
        }
        if (this.f63321E.size() == 0) {
            this.f63328g = 0;
            this.f63329h = 0;
            this.f63327f = null;
            return;
        }
        m60870j();
        this.f63327f = new AbstractC10427c[this.f63321E.size()];
        boolean zM60868h = m60868h(this.f63326e, this.f63321E.m2148G().size());
        for (int i10 = 0; i10 < this.f63321E.size(); i10++) {
            this.f63320D.m60801m(true);
            this.f63321E.getItem(i10).setCheckable(true);
            this.f63320D.m60801m(false);
            AbstractC10427c newItem = getNewItem();
            this.f63327f[i10] = newItem;
            newItem.setIconTintList(this.f63330i);
            newItem.setIconSize(this.f63331j);
            newItem.setTextColor(this.f63333l);
            newItem.setTextAppearanceInactive(this.f63334m);
            newItem.setTextAppearanceActive(this.f63335n);
            newItem.setTextAppearanceActiveBoldEnabled(this.f63336o);
            newItem.setTextColor(this.f63332k);
            int i11 = this.f63341t;
            if (i11 != -1) {
                newItem.setItemPaddingTop(i11);
            }
            int i12 = this.f63342u;
            if (i12 != -1) {
                newItem.setItemPaddingBottom(i12);
            }
            int i13 = this.f63343v;
            if (i13 != -1) {
                newItem.setActiveIndicatorLabelPadding(i13);
            }
            newItem.setActiveIndicatorWidth(this.f63345x);
            newItem.setActiveIndicatorHeight(this.f63346y);
            newItem.setActiveIndicatorMarginHorizontal(this.f63347z);
            newItem.setActiveIndicatorDrawable(m60866f());
            newItem.setActiveIndicatorResizeable(this.f63318B);
            newItem.setActiveIndicatorEnabled(this.f63344w);
            Drawable drawable = this.f63337p;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f63339r);
            }
            newItem.setItemRippleColor(this.f63338q);
            newItem.setShifting(zM60868h);
            newItem.setLabelVisibilityMode(this.f63326e);
            C0538g c0538g = (C0538g) this.f63321E.getItem(i10);
            newItem.mo2075d(c0538g, 0);
            newItem.setItemPosition(i10);
            int itemId = c0538g.getItemId();
            newItem.setOnTouchListener(this.f63325d.get(itemId));
            newItem.setOnClickListener(this.f63323b);
            int i14 = this.f63328g;
            if (i14 != 0 && itemId == i14) {
                this.f63329h = i10;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.f63321E.size() - 1, this.f63329h);
        this.f63329h = iMin;
        this.f63321E.getItem(iMin).setChecked(true);
    }

    /* JADX INFO: renamed from: e */
    public ColorStateList m60865e(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListM74068a = C14083a.m74068a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R$attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = colorStateListM74068a.getDefaultColor();
        int[] iArr = f63316G;
        return new ColorStateList(new int[][]{iArr, f63315F, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListM74068a.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    /* JADX INFO: renamed from: f */
    public final Drawable m60866f() {
        if (this.f63317A == null || this.f63319C == null) {
            return null;
        }
        C0214h c0214h = new C0214h(this.f63317A);
        c0214h.m966b0(this.f63319C);
        return c0214h;
    }

    /* JADX INFO: renamed from: g */
    public abstract AbstractC10427c mo60867g(Context context);

    public int getActiveIndicatorLabelPadding() {
        return this.f63343v;
    }

    public SparseArray<C10280a> getBadgeDrawables() {
        return this.f63340s;
    }

    public ColorStateList getIconTintList() {
        return this.f63330i;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f63319C;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f63344w;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f63346y;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f63347z;
    }

    public C0218l getItemActiveIndicatorShapeAppearance() {
        return this.f63317A;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f63345x;
    }

    public Drawable getItemBackground() {
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        return (abstractC10427cArr == null || abstractC10427cArr.length <= 0) ? this.f63337p : abstractC10427cArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f63339r;
    }

    public int getItemIconSize() {
        return this.f63331j;
    }

    public int getItemPaddingBottom() {
        return this.f63342u;
    }

    public int getItemPaddingTop() {
        return this.f63341t;
    }

    public ColorStateList getItemRippleColor() {
        return this.f63338q;
    }

    public int getItemTextAppearanceActive() {
        return this.f63335n;
    }

    public int getItemTextAppearanceInactive() {
        return this.f63334m;
    }

    public ColorStateList getItemTextColor() {
        return this.f63332k;
    }

    public int getLabelVisibilityMode() {
        return this.f63326e;
    }

    public C0536e getMenu() {
        return this.f63321E;
    }

    public int getSelectedItemId() {
        return this.f63328g;
    }

    public int getSelectedItemPosition() {
        return this.f63329h;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public boolean m60868h(int i10, int i11) {
        if (i10 == -1) {
            return i11 > 3;
        }
        return i10 == 0;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m60869i(int i10) {
        return i10 != -1;
    }

    /* JADX INFO: renamed from: j */
    public final void m60870j() {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < this.f63321E.size(); i10++) {
            hashSet.add(Integer.valueOf(this.f63321E.getItem(i10).getItemId()));
        }
        for (int i11 = 0; i11 < this.f63340s.size(); i11++) {
            int iKeyAt = this.f63340s.keyAt(i11);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.f63340s.delete(iKeyAt);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m60871k(SparseArray<C10280a> sparseArray) {
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            if (this.f63340s.indexOfKey(iKeyAt) < 0) {
                this.f63340s.append(iKeyAt, sparseArray.get(iKeyAt));
            }
        }
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                C10280a c10280a = this.f63340s.get(abstractC10427c.getId());
                if (c10280a != null) {
                    abstractC10427c.setBadge(c10280a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m60872l(int i10) {
        int size = this.f63321E.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = this.f63321E.getItem(i11);
            if (i10 == item.getItemId()) {
                this.f63328g = i10;
                this.f63329h = i11;
                item.setChecked(true);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m60873m() {
        C18398u c18398u;
        C0536e c0536e = this.f63321E;
        if (c0536e == null || this.f63327f == null) {
            return;
        }
        int size = c0536e.size();
        if (size != this.f63327f.length) {
            m60864d();
            return;
        }
        int i10 = this.f63328g;
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = this.f63321E.getItem(i11);
            if (item.isChecked()) {
                this.f63328g = item.getItemId();
                this.f63329h = i11;
            }
        }
        if (i10 != this.f63328g && (c18398u = this.f63322a) != null) {
            C18395r.m89304a(this, c18398u);
        }
        boolean zM60868h = m60868h(this.f63326e, this.f63321E.m2148G().size());
        for (int i12 = 0; i12 < size; i12++) {
            this.f63320D.m60801m(true);
            this.f63327f[i12].setLabelVisibilityMode(this.f63326e);
            this.f63327f[i12].setShifting(zM60868h);
            this.f63327f[i12].mo2075d((C0538g) this.f63321E.getItem(i12), 0);
            this.f63320D.m60801m(false);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C18939t.m91935J0(accessibilityNodeInfo).m91989i0(C18939t.e.m92036b(1, this.f63321E.m2148G().size(), false, 1));
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.f63343v = i10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setActiveIndicatorLabelPadding(i10);
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f63330i = colorStateList;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f63319C = colorStateList;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setActiveIndicatorDrawable(m60866f());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f63344w = z10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setActiveIndicatorEnabled(z10);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f63346y = i10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setActiveIndicatorHeight(i10);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f63347z = i10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setActiveIndicatorMarginHorizontal(i10);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z10) {
        this.f63318B = z10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setActiveIndicatorResizeable(z10);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(C0218l c0218l) {
        this.f63317A = c0218l;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setActiveIndicatorDrawable(m60866f());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f63345x = i10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setActiveIndicatorWidth(i10);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f63337p = drawable;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i10) {
        this.f63339r = i10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setItemBackground(i10);
            }
        }
    }

    public void setItemIconSize(int i10) {
        this.f63331j = i10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setIconSize(i10);
            }
        }
    }

    public void setItemPaddingBottom(int i10) {
        this.f63342u = i10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setItemPaddingBottom(i10);
            }
        }
    }

    public void setItemPaddingTop(int i10) {
        this.f63341t = i10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setItemPaddingTop(i10);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f63338q = colorStateList;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f63335n = i10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setTextAppearanceActive(i10);
                ColorStateList colorStateList = this.f63332k;
                if (colorStateList != null) {
                    abstractC10427c.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f63336o = z10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setTextAppearanceActiveBoldEnabled(z10);
            }
        }
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f63334m = i10;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setTextAppearanceInactive(i10);
                ColorStateList colorStateList = this.f63332k;
                if (colorStateList != null) {
                    abstractC10427c.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f63332k = colorStateList;
        AbstractC10427c[] abstractC10427cArr = this.f63327f;
        if (abstractC10427cArr != null) {
            for (AbstractC10427c abstractC10427c : abstractC10427cArr) {
                abstractC10427c.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i10) {
        this.f63326e = i10;
    }

    public void setPresenter(NavigationBarPresenter navigationBarPresenter) {
        this.f63320D = navigationBarPresenter;
    }
}
