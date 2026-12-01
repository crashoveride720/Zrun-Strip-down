package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.C0538g;
import androidx.appcompat.view.menu.InterfaceC0540i;
import androidx.appcompat.view.menu.InterfaceC0541j;
import com.artillery.ctc.uitls.MemoryConstants;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements C0536e.b, InterfaceC0541j {

    /* JADX INFO: renamed from: A */
    public InterfaceC0563e f2286A;

    /* JADX INFO: renamed from: p */
    public C0536e f2287p;

    /* JADX INFO: renamed from: q */
    public Context f2288q;

    /* JADX INFO: renamed from: r */
    public int f2289r;

    /* JADX INFO: renamed from: s */
    public boolean f2290s;

    /* JADX INFO: renamed from: t */
    public ActionMenuPresenter f2291t;

    /* JADX INFO: renamed from: u */
    public InterfaceC0540i.a f2292u;

    /* JADX INFO: renamed from: v */
    public C0536e.a f2293v;

    /* JADX INFO: renamed from: w */
    public boolean f2294w;

    /* JADX INFO: renamed from: x */
    public int f2295x;

    /* JADX INFO: renamed from: y */
    public int f2296y;

    /* JADX INFO: renamed from: z */
    public int f2297z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$a */
    public interface InterfaceC0559a {
        /* JADX INFO: renamed from: b */
        boolean mo2073b();

        /* JADX INFO: renamed from: c */
        boolean mo2074c();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$b */
    public static class C0560b implements InterfaceC0540i.a {
        @Override // androidx.appcompat.view.menu.InterfaceC0540i.a
        /* JADX INFO: renamed from: b */
        public void mo1896b(C0536e c0536e, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i.a
        /* JADX INFO: renamed from: c */
        public boolean mo1897c(C0536e c0536e) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$d */
    public class C0562d implements C0536e.a {
        public C0562d() {
        }

        @Override // androidx.appcompat.view.menu.C0536e.a
        /* JADX INFO: renamed from: a */
        public boolean mo1835a(C0536e c0536e, MenuItem menuItem) {
            InterfaceC0563e interfaceC0563e = ActionMenuView.this.f2286A;
            return interfaceC0563e != null && interfaceC0563e.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0536e.a
        /* JADX INFO: renamed from: b */
        public void mo1838b(C0536e c0536e) {
            C0536e.a aVar = ActionMenuView.this.f2293v;
            if (aVar != null) {
                aVar.mo1838b(c0536e);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$e */
    public interface InterfaceC0563e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f2296y = (int) (56.0f * f10);
        this.f2297z = (int) (f10 * 4.0f);
        this.f2288q = context;
        this.f2289r = 0;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX INFO: renamed from: J */
    public static int m2304J(View view, int i10, int i11, int i12, int i13) {
        int i14;
        C0561c c0561c = (C0561c) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i12) - i13, View.MeasureSpec.getMode(i12));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z10 = false;
        boolean z11 = actionMenuItemView != null && actionMenuItemView.m2072a();
        if (i11 > 0) {
            i14 = 2;
            if (!z11 || i11 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i11 * i10, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i15 = measuredWidth / i10;
                if (measuredWidth % i10 != 0) {
                    i15++;
                }
                if (!z11 || i15 >= 2) {
                    i14 = i15;
                }
            } else {
                i14 = 0;
            }
        } else {
            i14 = 0;
        }
        if (!c0561c.f2298a && z11) {
            z10 = true;
        }
        c0561c.f2301d = z10;
        c0561c.f2299b = i14;
        view.measure(View.MeasureSpec.makeMeasureSpec(i10 * i14, MemoryConstants.f12967GB), iMakeMeasureSpec);
        return i14;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public C0561c generateDefaultLayoutParams() {
        C0561c c0561c = new C0561c(-2, -2);
        ((LinearLayout.LayoutParams) c0561c).gravity = 16;
        return c0561c;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public C0561c generateLayoutParams(AttributeSet attributeSet) {
        return new C0561c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public C0561c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        C0561c c0561c = layoutParams instanceof C0561c ? new C0561c((C0561c) layoutParams) : new C0561c(layoutParams);
        if (((LinearLayout.LayoutParams) c0561c).gravity <= 0) {
            ((LinearLayout.LayoutParams) c0561c).gravity = 16;
        }
        return c0561c;
    }

    /* JADX INFO: renamed from: D */
    public C0561c m2308D() {
        C0561c c0561cGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        c0561cGenerateDefaultLayoutParams.f2298a = true;
        return c0561cGenerateDefaultLayoutParams;
    }

    /* JADX INFO: renamed from: E */
    public boolean m2309E(int i10) {
        boolean zMo2073b = false;
        if (i10 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i10 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof InterfaceC0559a)) {
            zMo2073b = ((InterfaceC0559a) childAt).mo2073b();
        }
        return (i10 <= 0 || !(childAt2 instanceof InterfaceC0559a)) ? zMo2073b : ((InterfaceC0559a) childAt2).mo2074c() | zMo2073b;
    }

    /* JADX INFO: renamed from: F */
    public boolean m2310F() {
        ActionMenuPresenter actionMenuPresenter = this.f2291t;
        return actionMenuPresenter != null && actionMenuPresenter.m2291D();
    }

    /* JADX INFO: renamed from: G */
    public boolean m2311G() {
        ActionMenuPresenter actionMenuPresenter = this.f2291t;
        return actionMenuPresenter != null && actionMenuPresenter.m2293F();
    }

    /* JADX INFO: renamed from: H */
    public boolean m2312H() {
        ActionMenuPresenter actionMenuPresenter = this.f2291t;
        return actionMenuPresenter != null && actionMenuPresenter.m2294G();
    }

    /* JADX INFO: renamed from: I */
    public boolean m2313I() {
        return this.f2290s;
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX INFO: renamed from: K */
    public final void m2314K(int i10, int i11) {
        long j10;
        int i12;
        boolean z10;
        ?? r10;
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingTop, -2);
        int i14 = size - paddingLeft;
        int i15 = this.f2296y;
        int i16 = i14 / i15;
        int i17 = i14 % i15;
        if (i16 == 0) {
            setMeasuredDimension(i14, 0);
            return;
        }
        int i18 = i15 + (i17 / i16);
        int childCount = getChildCount();
        int iMax = 0;
        int i19 = 0;
        boolean z11 = false;
        int i20 = 0;
        int iMax2 = 0;
        int i21 = 0;
        long j11 = 0;
        while (i19 < childCount) {
            View childAt = getChildAt(i19);
            int i22 = size2;
            if (childAt.getVisibility() == 8) {
                i13 = i18;
            } else {
                boolean z12 = childAt instanceof ActionMenuItemView;
                i20++;
                if (z12) {
                    int i23 = this.f2297z;
                    r10 = 0;
                    childAt.setPadding(i23, 0, i23, 0);
                } else {
                    r10 = 0;
                }
                C0561c c0561c = (C0561c) childAt.getLayoutParams();
                c0561c.f2303f = r10;
                c0561c.f2300c = r10;
                c0561c.f2299b = r10;
                c0561c.f2301d = r10;
                ((LinearLayout.LayoutParams) c0561c).leftMargin = r10;
                ((LinearLayout.LayoutParams) c0561c).rightMargin = r10;
                c0561c.f2302e = z12 && ((ActionMenuItemView) childAt).m2072a();
                int iM2304J = m2304J(childAt, i18, c0561c.f2298a ? 1 : i16, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iM2304J);
                i13 = i18;
                if (c0561c.f2301d) {
                    i21++;
                }
                if (c0561c.f2298a) {
                    z11 = true;
                }
                i16 -= iM2304J;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iM2304J == 1) {
                    j11 |= (long) (1 << i19);
                }
            }
            i19++;
            size2 = i22;
            i18 = i13;
        }
        int i24 = size2;
        int i25 = i18;
        char c10 = 2;
        boolean z13 = z11 && i20 == 2;
        boolean z14 = false;
        while (true) {
            if (i21 <= 0 || i16 <= 0) {
                j10 = 1;
                break;
            }
            int i26 = Integer.MAX_VALUE;
            long j12 = 0;
            char c11 = c10;
            int i27 = 0;
            int i28 = 0;
            j10 = 1;
            while (i28 < childCount) {
                C0561c c0561c2 = (C0561c) getChildAt(i28).getLayoutParams();
                boolean z15 = z13;
                if (c0561c2.f2301d) {
                    int i29 = c0561c2.f2299b;
                    if (i29 < i26) {
                        j12 = 1 << i28;
                        i26 = i29;
                        i27 = 1;
                    } else if (i29 == i26) {
                        j12 |= 1 << i28;
                        i27++;
                    }
                }
                i28++;
                z13 = z15;
            }
            boolean z16 = z13;
            j11 |= j12;
            if (i27 > i16) {
                break;
            }
            int i30 = i26 + 1;
            int i31 = 0;
            while (i31 < childCount) {
                View childAt2 = getChildAt(i31);
                C0561c c0561c3 = (C0561c) childAt2.getLayoutParams();
                long j13 = 1 << i31;
                if ((j12 & j13) == 0) {
                    if (c0561c3.f2299b == i30) {
                        j11 |= j13;
                    }
                    i31 = i31;
                } else {
                    if (!z16 || !c0561c3.f2302e) {
                        z10 = true;
                    } else if (i16 == 1) {
                        int i32 = this.f2297z;
                        z10 = true;
                        childAt2.setPadding(i32 + i25, 0, i32, 0);
                    } else {
                        z10 = true;
                    }
                    c0561c3.f2299b++;
                    c0561c3.f2303f = z10;
                    i16--;
                }
                i31++;
            }
            c10 = c11;
            z13 = z16;
            z14 = true;
        }
        boolean z17 = !z11 && i20 == 1;
        if (i16 <= 0 || j11 == 0 || (i16 >= i20 - 1 && !z17 && iMax2 <= 1)) {
            i12 = 0;
        } else {
            float fBitCount = Long.bitCount(j11);
            if (z17) {
                i12 = 0;
            } else {
                if ((j11 & j10) != 0) {
                    i12 = 0;
                    if (!((C0561c) getChildAt(0).getLayoutParams()).f2302e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i12 = 0;
                }
                int i33 = childCount - 1;
                if ((j11 & ((long) (1 << i33))) != 0 && !((C0561c) getChildAt(i33).getLayoutParams()).f2302e) {
                    fBitCount -= 0.5f;
                }
            }
            int i34 = fBitCount > LlmConfig.TEMPERATURE_MIN ? (int) ((i16 * i25) / fBitCount) : i12;
            boolean z18 = z14;
            for (int i35 = i12; i35 < childCount; i35++) {
                if ((j11 & ((long) (1 << i35))) != 0) {
                    View childAt3 = getChildAt(i35);
                    C0561c c0561c4 = (C0561c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0561c4.f2300c = i34;
                        c0561c4.f2303f = true;
                        if (i35 == 0 && !c0561c4.f2302e) {
                            ((LinearLayout.LayoutParams) c0561c4).leftMargin = (-i34) / 2;
                        }
                        z18 = true;
                    } else if (c0561c4.f2298a) {
                        c0561c4.f2300c = i34;
                        c0561c4.f2303f = true;
                        ((LinearLayout.LayoutParams) c0561c4).rightMargin = (-i34) / 2;
                        z18 = true;
                    } else {
                        if (i35 != 0) {
                            ((LinearLayout.LayoutParams) c0561c4).leftMargin = i34 / 2;
                        }
                        if (i35 != childCount - 1) {
                            ((LinearLayout.LayoutParams) c0561c4).rightMargin = i34 / 2;
                        }
                    }
                }
            }
            z14 = z18;
        }
        if (z14) {
            for (int i36 = i12; i36 < childCount; i36++) {
                View childAt4 = getChildAt(i36);
                C0561c c0561c5 = (C0561c) childAt4.getLayoutParams();
                if (c0561c5.f2303f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0561c5.f2299b * i25) + c0561c5.f2300c, MemoryConstants.f12967GB), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i14, mode != 1073741824 ? iMax : i24);
    }

    /* JADX INFO: renamed from: L */
    public C0536e m2315L() {
        return this.f2287p;
    }

    /* JADX INFO: renamed from: M */
    public void m2316M(InterfaceC0540i.a aVar, C0536e.a aVar2) {
        this.f2292u = aVar;
        this.f2293v = aVar2;
    }

    /* JADX INFO: renamed from: N */
    public boolean m2317N() {
        ActionMenuPresenter actionMenuPresenter = this.f2291t;
        return actionMenuPresenter != null && actionMenuPresenter.m2300M();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j
    /* JADX INFO: renamed from: a */
    public void mo2082a(C0536e c0536e) {
        this.f2287p = c0536e;
    }

    @Override // androidx.appcompat.view.menu.C0536e.b
    /* JADX INFO: renamed from: b */
    public boolean mo2083b(C0538g c0538g) {
        return this.f2287p.m2156O(c0538g, 0);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0561c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f2287p == null) {
            Context context = getContext();
            C0536e c0536e = new C0536e(context);
            this.f2287p = c0536e;
            c0536e.mo2164W(new C0562d());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.f2291t = actionMenuPresenter;
            actionMenuPresenter.m2299L(true);
            ActionMenuPresenter actionMenuPresenter2 = this.f2291t;
            InterfaceC0540i.a c0560b = this.f2292u;
            if (c0560b == null) {
                c0560b = new C0560b();
            }
            actionMenuPresenter2.mo2094e(c0560b);
            this.f2287p.m2172c(this.f2291t, this.f2288q);
            this.f2291t.m2297J(this);
        }
        return this.f2287p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f2291t.m2290C();
    }

    public int getPopupTheme() {
        return this.f2289r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.f2291t;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.mo2096i(false);
            if (this.f2291t.m2294G()) {
                this.f2291t.m2291D();
                this.f2291t.m2300M();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2321z();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int width;
        int paddingLeft;
        if (!this.f2294w) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i14 = (i13 - i11) / 2;
        int dividerWidth = getDividerWidth();
        int i15 = i12 - i10;
        int paddingRight = (i15 - getPaddingRight()) - getPaddingLeft();
        boolean zM2533b = C0607d1.m2533b(this);
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                C0561c c0561c = (C0561c) childAt.getLayoutParams();
                if (c0561c.f2298a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m2309E(i18)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zM2533b) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c0561c).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c0561c).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i19 = i14 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i19, width, measuredHeight + i19);
                    paddingRight -= measuredWidth;
                    i16 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0561c).leftMargin) + ((LinearLayout.LayoutParams) c0561c).rightMargin;
                    m2309E(i18);
                    i17++;
                }
            }
        }
        if (childCount == 1 && i16 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i20 = (i15 / 2) - (measuredWidth2 / 2);
            int i21 = i14 - (measuredHeight2 / 2);
            childAt2.layout(i20, i21, measuredWidth2 + i20, measuredHeight2 + i21);
            return;
        }
        int i22 = i17 - (i16 ^ 1);
        int iMax = Math.max(0, i22 > 0 ? paddingRight / i22 : 0);
        if (zM2533b) {
            int width2 = getWidth() - getPaddingRight();
            for (int i23 = 0; i23 < childCount; i23++) {
                View childAt3 = getChildAt(i23);
                C0561c c0561c2 = (C0561c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0561c2.f2298a) {
                    int i24 = width2 - ((LinearLayout.LayoutParams) c0561c2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i25 = i14 - (measuredHeight3 / 2);
                    childAt3.layout(i24 - measuredWidth3, i25, i24, measuredHeight3 + i25);
                    width2 = i24 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c0561c2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt4 = getChildAt(i26);
            C0561c c0561c3 = (C0561c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0561c3.f2298a) {
                int i27 = paddingLeft2 + ((LinearLayout.LayoutParams) c0561c3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i28 = i14 - (measuredHeight4 / 2);
                childAt4.layout(i27, i28, i27 + measuredWidth4, measuredHeight4 + i28);
                paddingLeft2 = i27 + measuredWidth4 + ((LinearLayout.LayoutParams) c0561c3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i10, int i11) {
        C0536e c0536e;
        boolean z10 = this.f2294w;
        boolean z11 = View.MeasureSpec.getMode(i10) == 1073741824;
        this.f2294w = z11;
        if (z10 != z11) {
            this.f2295x = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (this.f2294w && (c0536e = this.f2287p) != null && size != this.f2295x) {
            this.f2295x = size;
            c0536e.mo2155N(true);
        }
        int childCount = getChildCount();
        if (this.f2294w && childCount > 0) {
            m2314K(i10, i11);
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            C0561c c0561c = (C0561c) getChildAt(i12).getLayoutParams();
            ((LinearLayout.LayoutParams) c0561c).rightMargin = 0;
            ((LinearLayout.LayoutParams) c0561c).leftMargin = 0;
        }
        super.onMeasure(i10, i11);
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.f2291t.m2296I(z10);
    }

    public void setOnMenuItemClickListener(InterfaceC0563e interfaceC0563e) {
        this.f2286A = interfaceC0563e;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f2291t.m2298K(drawable);
    }

    public void setOverflowReserved(boolean z10) {
        this.f2290s = z10;
    }

    public void setPopupTheme(int i10) {
        if (this.f2289r != i10) {
            this.f2289r = i10;
            if (i10 == 0) {
                this.f2288q = getContext();
            } else {
                this.f2288q = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.f2291t = actionMenuPresenter;
        actionMenuPresenter.m2297J(this);
    }

    /* JADX INFO: renamed from: z */
    public void m2321z() {
        ActionMenuPresenter actionMenuPresenter = this.f2291t;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m2288A();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$c */
    public static class C0561c extends LinearLayoutCompat.C0577a {

        /* JADX INFO: renamed from: a */
        @ViewDebug.ExportedProperty
        public boolean f2298a;

        /* JADX INFO: renamed from: b */
        @ViewDebug.ExportedProperty
        public int f2299b;

        /* JADX INFO: renamed from: c */
        @ViewDebug.ExportedProperty
        public int f2300c;

        /* JADX INFO: renamed from: d */
        @ViewDebug.ExportedProperty
        public boolean f2301d;

        /* JADX INFO: renamed from: e */
        @ViewDebug.ExportedProperty
        public boolean f2302e;

        /* JADX INFO: renamed from: f */
        public boolean f2303f;

        public C0561c(C0561c c0561c) {
            super((ViewGroup.LayoutParams) c0561c);
            this.f2298a = c0561c.f2298a;
        }

        public C0561c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0561c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0561c(int i10, int i11) {
            super(i10, i11);
            this.f2298a = false;
        }
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }
}
