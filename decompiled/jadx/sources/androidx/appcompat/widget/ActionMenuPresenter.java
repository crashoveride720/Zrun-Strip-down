package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.AbstractC0532a;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.C0538g;
import androidx.appcompat.view.menu.C0539h;
import androidx.appcompat.view.menu.InterfaceC0540i;
import androidx.appcompat.view.menu.InterfaceC0541j;
import androidx.appcompat.view.menu.SubMenuC0543l;
import androidx.core.view.AbstractC0755b;
import java.util.ArrayList;
import p400j.C14701a;
import p424k.InterfaceC15121f;
import p470m1.C15846a;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuPresenter extends AbstractC0532a implements AbstractC0755b.a {

    /* JADX INFO: renamed from: A */
    public RunnableC0555c f2256A;

    /* JADX INFO: renamed from: B */
    public C0554b f2257B;

    /* JADX INFO: renamed from: C */
    public final C0558f f2258C;

    /* JADX INFO: renamed from: D */
    public int f2259D;

    /* JADX INFO: renamed from: k */
    public C0556d f2260k;

    /* JADX INFO: renamed from: l */
    public Drawable f2261l;

    /* JADX INFO: renamed from: m */
    public boolean f2262m;

    /* JADX INFO: renamed from: n */
    public boolean f2263n;

    /* JADX INFO: renamed from: o */
    public boolean f2264o;

    /* JADX INFO: renamed from: p */
    public int f2265p;

    /* JADX INFO: renamed from: q */
    public int f2266q;

    /* JADX INFO: renamed from: r */
    public int f2267r;

    /* JADX INFO: renamed from: s */
    public boolean f2268s;

    /* JADX INFO: renamed from: t */
    public boolean f2269t;

    /* JADX INFO: renamed from: u */
    public boolean f2270u;

    /* JADX INFO: renamed from: v */
    public boolean f2271v;

    /* JADX INFO: renamed from: w */
    public int f2272w;

    /* JADX INFO: renamed from: x */
    public final SparseBooleanArray f2273x;

    /* JADX INFO: renamed from: y */
    public C0557e f2274y;

    /* JADX INFO: renamed from: z */
    public C0553a f2275z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuPresenter$a */
    public class C0553a extends C0539h {
        public C0553a(Context context, SubMenuC0543l subMenuC0543l, View view) {
            super(context, subMenuC0543l, view, false, R$attr.actionOverflowMenuStyle);
            if (!((C0538g) subMenuC0543l.getItem()).m2217l()) {
                View view2 = ActionMenuPresenter.this.f2260k;
                m2237f(view2 == null ? (View) ActionMenuPresenter.this.f2036i : view2);
            }
            m2241j(ActionMenuPresenter.this.f2258C);
        }

        @Override // androidx.appcompat.view.menu.C0539h
        /* JADX INFO: renamed from: e */
        public void mo2236e() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f2275z = null;
            actionMenuPresenter.f2259D = 0;
            super.mo2236e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuPresenter$b */
    public class C0554b extends ActionMenuItemView.AbstractC0531b {
        public C0554b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AbstractC0531b
        /* JADX INFO: renamed from: a */
        public InterfaceC15121f mo2081a() {
            C0553a c0553a = ActionMenuPresenter.this.f2275z;
            if (c0553a != null) {
                return c0553a.m2234c();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuPresenter$c */
    public class RunnableC0555c implements Runnable {

        /* JADX INFO: renamed from: a */
        public C0557e f2279a;

        public RunnableC0555c(C0557e c0557e) {
            this.f2279a = c0557e;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.f2030c != null) {
                ActionMenuPresenter.this.f2030c.m2174d();
            }
            View view = (View) ActionMenuPresenter.this.f2036i;
            if (view != null && view.getWindowToken() != null && this.f2279a.m2244m()) {
                ActionMenuPresenter.this.f2274y = this.f2279a;
            }
            ActionMenuPresenter.this.f2256A = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuPresenter$d */
    public class C0556d extends AppCompatImageView implements ActionMenuView.InterfaceC0559a {

        /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuPresenter$d$a */
        public class a extends AbstractViewOnTouchListenerC0618i0 {

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ActionMenuPresenter f2282j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.f2282j = actionMenuPresenter;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0618i0
            /* JADX INFO: renamed from: b */
            public InterfaceC15121f mo2079b() {
                C0557e c0557e = ActionMenuPresenter.this.f2274y;
                if (c0557e == null) {
                    return null;
                }
                return c0557e.m2234c();
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0618i0
            /* JADX INFO: renamed from: c */
            public boolean mo2080c() {
                ActionMenuPresenter.this.m2300M();
                return true;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0618i0
            /* JADX INFO: renamed from: d */
            public boolean mo2303d() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.f2256A != null) {
                    return false;
                }
                actionMenuPresenter.m2291D();
                return true;
            }
        }

        public C0556d(Context context) {
            super(context, null, R$attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            C0601b1.m2515a(this, getContentDescription());
            setOnTouchListener(new a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0559a
        /* JADX INFO: renamed from: b */
        public boolean mo2073b() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0559a
        /* JADX INFO: renamed from: c */
        public boolean mo2074c() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.m2300M();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                C15846a.m81056l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuPresenter$e */
    public class C0557e extends C0539h {
        public C0557e(Context context, C0536e c0536e, View view, boolean z10) {
            super(context, c0536e, view, z10, R$attr.actionOverflowMenuStyle);
            m2239h(8388613);
            m2241j(ActionMenuPresenter.this.f2258C);
        }

        @Override // androidx.appcompat.view.menu.C0539h
        /* JADX INFO: renamed from: e */
        public void mo2236e() {
            if (ActionMenuPresenter.this.f2030c != null) {
                ActionMenuPresenter.this.f2030c.close();
            }
            ActionMenuPresenter.this.f2274y = null;
            super.mo2236e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuPresenter$f */
    public class C0558f implements InterfaceC0540i.a {
        public C0558f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i.a
        /* JADX INFO: renamed from: b */
        public void mo1896b(C0536e c0536e, boolean z10) {
            if (c0536e instanceof SubMenuC0543l) {
                c0536e.mo2147F().m2176e(false);
            }
            InterfaceC0540i.a aVarM2101o = ActionMenuPresenter.this.m2101o();
            if (aVarM2101o != null) {
                aVarM2101o.mo1896b(c0536e, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0540i.a
        /* JADX INFO: renamed from: c */
        public boolean mo1897c(C0536e c0536e) {
            if (c0536e == ActionMenuPresenter.this.f2030c) {
                return false;
            }
            ActionMenuPresenter.this.f2259D = ((SubMenuC0543l) c0536e).getItem().getItemId();
            InterfaceC0540i.a aVarM2101o = ActionMenuPresenter.this.m2101o();
            if (aVarM2101o != null) {
                return aVarM2101o.mo1897c(c0536e);
            }
            return false;
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, R$layout.abc_action_menu_layout, R$layout.abc_action_menu_item_layout);
        this.f2273x = new SparseBooleanArray();
        this.f2258C = new C0558f();
    }

    /* JADX INFO: renamed from: A */
    public boolean m2288A() {
        return m2291D() | m2292E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B */
    public final View m2289B(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f2036i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof InterfaceC0541j.a) && ((InterfaceC0541j.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public Drawable m2290C() {
        C0556d c0556d = this.f2260k;
        if (c0556d != null) {
            return c0556d.getDrawable();
        }
        if (this.f2262m) {
            return this.f2261l;
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public boolean m2291D() {
        Object obj;
        RunnableC0555c runnableC0555c = this.f2256A;
        if (runnableC0555c != null && (obj = this.f2036i) != null) {
            ((View) obj).removeCallbacks(runnableC0555c);
            this.f2256A = null;
            return true;
        }
        C0557e c0557e = this.f2274y;
        if (c0557e == null) {
            return false;
        }
        c0557e.m2233b();
        return true;
    }

    /* JADX INFO: renamed from: E */
    public boolean m2292E() {
        C0553a c0553a = this.f2275z;
        if (c0553a == null) {
            return false;
        }
        c0553a.m2233b();
        return true;
    }

    /* JADX INFO: renamed from: F */
    public boolean m2293F() {
        return this.f2256A != null || m2294G();
    }

    /* JADX INFO: renamed from: G */
    public boolean m2294G() {
        C0557e c0557e = this.f2274y;
        return c0557e != null && c0557e.m2235d();
    }

    /* JADX INFO: renamed from: H */
    public void m2295H(Configuration configuration) {
        if (!this.f2268s) {
            this.f2267r = C14701a.m76351b(this.f2029b).m76354d();
        }
        C0536e c0536e = this.f2030c;
        if (c0536e != null) {
            c0536e.mo2155N(true);
        }
    }

    /* JADX INFO: renamed from: I */
    public void m2296I(boolean z10) {
        this.f2271v = z10;
    }

    /* JADX INFO: renamed from: J */
    public void m2297J(ActionMenuView actionMenuView) {
        this.f2036i = actionMenuView;
        actionMenuView.mo2082a(this.f2030c);
    }

    /* JADX INFO: renamed from: K */
    public void m2298K(Drawable drawable) {
        C0556d c0556d = this.f2260k;
        if (c0556d != null) {
            c0556d.setImageDrawable(drawable);
        } else {
            this.f2262m = true;
            this.f2261l = drawable;
        }
    }

    /* JADX INFO: renamed from: L */
    public void m2299L(boolean z10) {
        this.f2263n = z10;
        this.f2264o = true;
    }

    /* JADX INFO: renamed from: M */
    public boolean m2300M() {
        C0536e c0536e;
        if (!this.f2263n || m2294G() || (c0536e = this.f2030c) == null || this.f2036i == null || this.f2256A != null || c0536e.m2144B().isEmpty()) {
            return false;
        }
        RunnableC0555c runnableC0555c = new RunnableC0555c(new C0557e(this.f2029b, this.f2030c, this.f2260k, true));
        this.f2256A = runnableC0555c;
        ((View) this.f2036i).post(runnableC0555c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0532a, androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: b */
    public void mo2091b(C0536e c0536e, boolean z10) {
        m2288A();
        super.mo2091b(c0536e, z10);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0532a
    /* JADX INFO: renamed from: c */
    public void mo2092c(C0538g c0538g, InterfaceC0541j.a aVar) {
        aVar.mo2075d(c0538g, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f2036i);
        if (this.f2257B == null) {
            this.f2257B = new C0554b();
        }
        actionMenuItemView.setPopupCallback(this.f2257B);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: f */
    public void mo2115f(Parcelable parcelable) {
        int i10;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof SavedState) && (i10 = ((SavedState) parcelable).f2276a) > 0 && (menuItemFindItem = this.f2030c.findItem(i10)) != null) {
            mo2095g((SubMenuC0543l) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0532a, androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: g */
    public boolean mo2095g(SubMenuC0543l subMenuC0543l) {
        boolean z10 = false;
        if (!subMenuC0543l.hasVisibleItems()) {
            return false;
        }
        SubMenuC0543l subMenuC0543l2 = subMenuC0543l;
        while (subMenuC0543l2.m2247j0() != this.f2030c) {
            subMenuC0543l2 = (SubMenuC0543l) subMenuC0543l2.m2247j0();
        }
        View viewM2289B = m2289B(subMenuC0543l2.getItem());
        if (viewM2289B == null) {
            return false;
        }
        this.f2259D = subMenuC0543l.getItem().getItemId();
        int size = subMenuC0543l.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = subMenuC0543l.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
        }
        C0553a c0553a = new C0553a(this.f2029b, subMenuC0543l, viewM2289B);
        this.f2275z = c0553a;
        c0553a.m2238g(z10);
        this.f2275z.m2242k();
        super.mo2095g(subMenuC0543l);
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: h */
    public Parcelable mo2116h() {
        SavedState savedState = new SavedState();
        savedState.f2276a = this.f2259D;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0532a, androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: i */
    public void mo2096i(boolean z10) {
        super.mo2096i(z10);
        ((View) this.f2036i).requestLayout();
        C0536e c0536e = this.f2030c;
        boolean z11 = false;
        if (c0536e != null) {
            ArrayList<C0538g> arrayListM2196u = c0536e.m2196u();
            int size = arrayListM2196u.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC0755b abstractC0755bMo2207a = arrayListM2196u.get(i10).mo2207a();
                if (abstractC0755bMo2207a != null) {
                    abstractC0755bMo2207a.m3843i(this);
                }
            }
        }
        C0536e c0536e2 = this.f2030c;
        ArrayList<C0538g> arrayListM2144B = c0536e2 != null ? c0536e2.m2144B() : null;
        if (this.f2263n && arrayListM2144B != null) {
            int size2 = arrayListM2144B.size();
            if (size2 == 1) {
                z11 = !arrayListM2144B.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        C0556d c0556d = this.f2260k;
        if (z11) {
            if (c0556d == null) {
                this.f2260k = new C0556d(this.f2028a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f2260k.getParent();
            if (viewGroup != this.f2036i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f2260k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f2036i;
                actionMenuView.addView(this.f2260k, actionMenuView.m2308D());
            }
        } else if (c0556d != null) {
            Object parent = c0556d.getParent();
            Object obj = this.f2036i;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.f2260k);
            }
        }
        ((ActionMenuView) this.f2036i).setOverflowReserved(this.f2263n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.ActionMenuPresenter] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.g] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: j */
    public boolean mo2117j() {
        ArrayList<C0538g> arrayListM2148G;
        int size;
        int i10;
        int iM2304J;
        ?? r10;
        ActionMenuPresenter actionMenuPresenter = this;
        C0536e c0536e = actionMenuPresenter.f2030c;
        View view = null;
        ?? r11 = 0;
        if (c0536e != null) {
            arrayListM2148G = c0536e.m2148G();
            size = arrayListM2148G.size();
        } else {
            arrayListM2148G = null;
            size = 0;
        }
        int i11 = actionMenuPresenter.f2267r;
        int i12 = actionMenuPresenter.f2266q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f2036i;
        boolean z10 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            C0538g c0538g = arrayListM2148G.get(i15);
            if (c0538g.m2220o()) {
                i13++;
            } else if (c0538g.m2219n()) {
                i14++;
            } else {
                z10 = true;
            }
            if (actionMenuPresenter.f2271v && c0538g.isActionViewExpanded()) {
                i11 = 0;
            }
        }
        if (actionMenuPresenter.f2263n && (z10 || i14 + i13 > i11)) {
            i11--;
        }
        int i16 = i11 - i13;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f2273x;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f2269t) {
            int i17 = actionMenuPresenter.f2272w;
            iM2304J = i12 / i17;
            i10 = i17 + ((i12 % i17) / iM2304J);
        } else {
            i10 = 0;
            iM2304J = 0;
        }
        int i18 = 0;
        int i19 = 0;
        ?? r12 = actionMenuPresenter;
        while (i18 < size) {
            C0538g c0538g2 = arrayListM2148G.get(i18);
            if (c0538g2.m2220o()) {
                View viewMo2102p = r12.mo2102p(c0538g2, view, viewGroup);
                if (r12.f2269t) {
                    iM2304J -= ActionMenuView.m2304J(viewMo2102p, i10, iM2304J, iMakeMeasureSpec, r11);
                } else {
                    viewMo2102p.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewMo2102p.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                int groupId = c0538g2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                c0538g2.m2226u(true);
                r10 = r11;
            } else if (c0538g2.m2219n()) {
                int groupId2 = c0538g2.getGroupId();
                boolean z11 = sparseBooleanArray.get(groupId2);
                boolean z12 = (i16 > 0 || z11) && i12 > 0 && (!r12.f2269t || iM2304J > 0);
                boolean z13 = z12;
                if (z12) {
                    View viewMo2102p2 = r12.mo2102p(c0538g2, null, viewGroup);
                    if (r12.f2269t) {
                        int iM2304J2 = ActionMenuView.m2304J(viewMo2102p2, i10, iM2304J, iMakeMeasureSpec, 0);
                        iM2304J -= iM2304J2;
                        if (iM2304J2 == 0) {
                            z13 = false;
                        }
                    } else {
                        viewMo2102p2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z14 = z13;
                    int measuredWidth2 = viewMo2102p2.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i19 == 0) {
                        i19 = measuredWidth2;
                    }
                    z12 = z14 & (!r12.f2269t ? i12 + i19 <= 0 : i12 < 0);
                }
                if (z12 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z11) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i20 = 0; i20 < i18; i20++) {
                        C0538g c0538g3 = arrayListM2148G.get(i20);
                        if (c0538g3.getGroupId() == groupId2) {
                            if (c0538g3.m2217l()) {
                                i16++;
                            }
                            c0538g3.m2226u(false);
                        }
                    }
                }
                if (z12) {
                    i16--;
                }
                c0538g2.m2226u(z12);
                r10 = 0;
            } else {
                r10 = r11;
                c0538g2.m2226u(r10);
            }
            i18++;
            r11 = r10;
            size = size;
            view = null;
            r12 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0532a, androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: l */
    public void mo2098l(Context context, C0536e c0536e) {
        super.mo2098l(context, c0536e);
        Resources resources = context.getResources();
        C14701a c14701aM76351b = C14701a.m76351b(context);
        if (!this.f2264o) {
            this.f2263n = c14701aM76351b.m76358h();
        }
        if (!this.f2270u) {
            this.f2265p = c14701aM76351b.m76353c();
        }
        if (!this.f2268s) {
            this.f2267r = c14701aM76351b.m76354d();
        }
        int measuredWidth = this.f2265p;
        if (this.f2263n) {
            if (this.f2260k == null) {
                C0556d c0556d = new C0556d(this.f2028a);
                this.f2260k = c0556d;
                if (this.f2262m) {
                    c0556d.setImageDrawable(this.f2261l);
                    this.f2261l = null;
                    this.f2262m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f2260k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f2260k.getMeasuredWidth();
        } else {
            this.f2260k = null;
        }
        this.f2266q = measuredWidth;
        this.f2272w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0532a
    /* JADX INFO: renamed from: n */
    public boolean mo2100n(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f2260k) {
            return false;
        }
        return super.mo2100n(viewGroup, i10);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0532a
    /* JADX INFO: renamed from: p */
    public View mo2102p(C0538g c0538g, View view, ViewGroup viewGroup) {
        View actionView = c0538g.getActionView();
        if (actionView == null || c0538g.m2215j()) {
            actionView = super.mo2102p(c0538g, view, viewGroup);
        }
        actionView.setVisibility(c0538g.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0532a
    /* JADX INFO: renamed from: q */
    public InterfaceC0541j mo2103q(ViewGroup viewGroup) {
        InterfaceC0541j interfaceC0541j = this.f2036i;
        InterfaceC0541j interfaceC0541jMo2103q = super.mo2103q(viewGroup);
        if (interfaceC0541j != interfaceC0541jMo2103q) {
            ((ActionMenuView) interfaceC0541jMo2103q).setPresenter(this);
        }
        return interfaceC0541jMo2103q;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0532a
    /* JADX INFO: renamed from: s */
    public boolean mo2105s(int i10, C0538g c0538g) {
        return c0538g.m2217l();
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0552a();

        /* JADX INFO: renamed from: a */
        public int f2276a;

        /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuPresenter$SavedState$a */
        public class C0552a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel) {
            this.f2276a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f2276a);
        }

        public SavedState() {
        }
    }
}
