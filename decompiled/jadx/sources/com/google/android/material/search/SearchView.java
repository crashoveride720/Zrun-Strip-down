package com.google.android.material.search;

import ag.C0215i;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0762c1;
import androidx.customview.view.AbsSavedState;
import com.baidu.p055ar.constants.HttpConstants;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$style;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.C10391b;
import com.google.android.material.internal.C10394e;
import com.google.android.material.internal.C10410u;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p269d.C12910b;
import p380i.C14428b;
import p470m1.C15846a;
import p605rf.C18137a;
import p681vf.C19495c;
import p681vf.C19499g;
import p681vf.InterfaceC19494b;

/* JADX INFO: loaded from: classes4.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.InterfaceC0733b, InterfaceC19494b {

    /* JADX INFO: renamed from: x */
    public static final int f63366x = R$style.Widget_Material3_SearchView;

    /* JADX INFO: renamed from: a */
    public final ClippableRoundedCornerLayout f63367a;

    /* JADX INFO: renamed from: b */
    public final View f63368b;

    /* JADX INFO: renamed from: c */
    public final View f63369c;

    /* JADX INFO: renamed from: d */
    public final FrameLayout f63370d;

    /* JADX INFO: renamed from: e */
    public final MaterialToolbar f63371e;

    /* JADX INFO: renamed from: f */
    public final TextView f63372f;

    /* JADX INFO: renamed from: g */
    public final EditText f63373g;

    /* JADX INFO: renamed from: h */
    public final TouchObserverFrameLayout f63374h;

    /* JADX INFO: renamed from: i */
    public final boolean f63375i;

    /* JADX INFO: renamed from: j */
    public final C19495c f63376j;

    /* JADX INFO: renamed from: k */
    public final boolean f63377k;

    /* JADX INFO: renamed from: l */
    public final C18137a f63378l;

    /* JADX INFO: renamed from: m */
    public final Set<InterfaceC10434a> f63379m;

    /* JADX INFO: renamed from: n */
    public SearchBar f63380n;

    /* JADX INFO: renamed from: o */
    public int f63381o;

    /* JADX INFO: renamed from: p */
    public boolean f63382p;

    /* JADX INFO: renamed from: q */
    public boolean f63383q;

    /* JADX INFO: renamed from: r */
    public boolean f63384r;

    /* JADX INFO: renamed from: s */
    public final int f63385s;

    /* JADX INFO: renamed from: t */
    public boolean f63386t;

    /* JADX INFO: renamed from: u */
    public boolean f63387u;

    /* JADX INFO: renamed from: v */
    public EnumC10435b f63388v;

    /* JADX INFO: renamed from: w */
    public Map<View, Integer> f63389w;

    /* JADX INFO: renamed from: com.google.android.material.search.SearchView$a */
    public interface InterfaceC10434a {
        /* JADX INFO: renamed from: a */
        void m60899a(SearchView searchView, EnumC10435b enumC10435b, EnumC10435b enumC10435b2);
    }

    /* JADX INFO: renamed from: com.google.android.material.search.SearchView$b */
    public enum EnumC10435b {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    private Window getActivityWindow() {
        Activity activityM60654a = C10391b.m60654a(getContext());
        if (activityM60654a == null) {
            return null;
        }
        return activityM60654a.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f63380n;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(R$dimen.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE);
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z10) {
        this.f63369c.setVisibility(z10 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f10) {
        C18137a c18137a = this.f63378l;
        if (c18137a == null || this.f63368b == null) {
            return;
        }
        this.f63368b.setBackgroundColor(c18137a.m88411c(this.f63385s, f10));
    }

    private void setUpHeaderLayout(int i10) {
        if (i10 != -1) {
            m60887e(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this.f63370d, false));
        }
    }

    private void setUpStatusBarSpacer(int i10) {
        if (this.f63369c.getLayoutParams().height != i10) {
            this.f63369c.getLayoutParams().height = i10;
            this.f63369c.requestLayout();
        }
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: a */
    public void mo59850a(C12910b c12910b) {
        if (!m60888f() && this.f63380n != null && Build.VERSION.SDK_INT >= 34) {
            throw null;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f63375i) {
            this.f63374h.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: b */
    public void mo59852b() {
        if (!m60888f() && this.f63380n != null && Build.VERSION.SDK_INT >= 34) {
            throw null;
        }
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: c */
    public void mo59855c() {
        if (!m60888f()) {
            throw null;
        }
    }

    @Override // p681vf.InterfaceC19494b
    /* JADX INFO: renamed from: d */
    public void mo59858d(C12910b c12910b) {
        if (!m60888f() && this.f63380n != null) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m60887e(View view) {
        this.f63370d.addView(view);
        this.f63370d.setVisibility(0);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m60888f() {
        return this.f63388v.equals(EnumC10435b.HIDDEN) || this.f63388v.equals(EnumC10435b.HIDING);
    }

    /* JADX INFO: renamed from: g */
    public boolean m60889g() {
        return this.f63380n != null;
    }

    public C19499g getBackHelper() {
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0733b
    public CoordinatorLayout.AbstractC0734c<SearchView> getBehavior() {
        return new Behavior();
    }

    public EnumC10435b getCurrentTransitionState() {
        return this.f63388v;
    }

    public int getDefaultNavigationIconResource() {
        return R$drawable.ic_arrow_back_black_24;
    }

    public EditText getEditText() {
        return this.f63373g;
    }

    public CharSequence getHint() {
        return this.f63373g.getHint();
    }

    public TextView getSearchPrefix() {
        return this.f63372f;
    }

    public CharSequence getSearchPrefixText() {
        return this.f63372f.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f63381o;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f63373g.getText();
    }

    public Toolbar getToolbar() {
        return this.f63371e;
    }

    /* JADX INFO: renamed from: h */
    public final void m60890h(EnumC10435b enumC10435b, boolean z10) {
        if (this.f63388v.equals(enumC10435b)) {
            return;
        }
        if (z10) {
            if (enumC10435b == EnumC10435b.SHOWN) {
                setModalForAccessibility(true);
            } else if (enumC10435b == EnumC10435b.HIDDEN) {
                setModalForAccessibility(false);
            }
        }
        EnumC10435b enumC10435b2 = this.f63388v;
        this.f63388v = enumC10435b;
        Iterator it = new LinkedHashSet(this.f63379m).iterator();
        while (it.hasNext()) {
            ((InterfaceC10434a) it.next()).m60899a(this, enumC10435b2, enumC10435b);
        }
        m60892j(enumC10435b);
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: i */
    public final void m60891i(ViewGroup viewGroup, boolean z10) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != this) {
                if (childAt.findViewById(this.f63367a.getId()) != null) {
                    m60891i((ViewGroup) childAt, z10);
                } else {
                    Map<View, Integer> map = this.f63389w;
                    if (z10) {
                        map.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        C0762c1.m4037x0(childAt, 4);
                    } else if (map != null && map.containsKey(childAt)) {
                        C0762c1.m4037x0(childAt, this.f63389w.get(childAt).intValue());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m60892j(EnumC10435b enumC10435b) {
        if (this.f63380n == null || !this.f63377k) {
            return;
        }
        if (enumC10435b.equals(EnumC10435b.SHOWN)) {
            this.f63376j.m93655c();
        } else if (enumC10435b.equals(EnumC10435b.HIDDEN)) {
            this.f63376j.m93658f();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m60893k() {
        ImageButton imageButtonM60777d = C10410u.m60777d(this.f63371e);
        if (imageButtonM60777d == null) {
            return;
        }
        int i10 = this.f63367a.getVisibility() == 0 ? 1 : 0;
        Drawable drawableM81061q = C15846a.m81061q(imageButtonM60777d.getDrawable());
        if (drawableM81061q instanceof C14428b) {
            ((C14428b) drawableM81061q).m75362a(i10);
        }
        if (drawableM81061q instanceof C10394e) {
            ((C10394e) drawableM81061q).m60664a(i10);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m60894l() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f63381o = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0215i.m1006e(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m60894l();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setText(savedState.f63390a);
        setVisible(savedState.f63391b == 0);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable text = getText();
        savedState.f63390a = text == null ? null : text.toString();
        savedState.f63391b = this.f63367a.getVisibility();
        return savedState;
    }

    public void setAnimatedNavigationIcon(boolean z10) {
        this.f63382p = z10;
    }

    public void setAutoShowKeyboard(boolean z10) {
        this.f63384r = z10;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        setUpBackgroundViewElevationOverlay(f10);
    }

    public void setHint(CharSequence charSequence) {
        this.f63373g.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z10) {
        this.f63383q = z10;
    }

    public void setModalForAccessibility(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z10) {
            this.f63389w = new HashMap(viewGroup.getChildCount());
        }
        m60891i(viewGroup, z10);
        if (z10) {
            return;
        }
        this.f63389w = null;
    }

    public void setOnMenuItemClickListener(Toolbar.InterfaceC0594h interfaceC0594h) {
        this.f63371e.setOnMenuItemClickListener(interfaceC0594h);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        this.f63372f.setText(charSequence);
        this.f63372f.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z10) {
        this.f63387u = true;
        setStatusBarSpacerEnabledInternal(z10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.f63373g.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z10) {
        this.f63371e.setTouchscreenBlocksFocus(z10);
    }

    public void setTransitionState(EnumC10435b enumC10435b) {
        m60890h(enumC10435b, true);
    }

    public void setUseWindowInsetsController(boolean z10) {
        this.f63386t = z10;
    }

    public void setVisible(boolean z10) {
        boolean z11 = this.f63367a.getVisibility() == 0;
        this.f63367a.setVisibility(z10 ? 0 : 8);
        m60893k();
        m60890h(z10 ? EnumC10435b.SHOWN : EnumC10435b.HIDDEN, z11 != z10);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f63380n = searchBar;
        throw null;
    }

    public static class Behavior extends CoordinatorLayout.AbstractC0734c<SearchView> {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public boolean mo3718l(CoordinatorLayout coordinatorLayout, SearchView searchView, View view) {
            if (searchView.m60889g() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public void setHint(int i10) {
        this.f63373g.setHint(i10);
    }

    public void setText(int i10) {
        this.f63373g.setText(i10);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10433a();

        /* JADX INFO: renamed from: a */
        public String f63390a;

        /* JADX INFO: renamed from: b */
        public int f63391b;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchView$SavedState$a */
        public class C10433a implements Parcelable.ClassLoaderCreator<SavedState> {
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
            this.f63390a = parcel.readString();
            this.f63391b = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f63390a);
            parcel.writeInt(this.f63391b);
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
