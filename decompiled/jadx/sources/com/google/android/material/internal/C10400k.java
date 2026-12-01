package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.C0538g;
import androidx.appcompat.view.menu.InterfaceC0540i;
import androidx.appcompat.view.menu.InterfaceC0541j;
import androidx.appcompat.view.menu.SubMenuC0543l;
import androidx.core.view.C0750a;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.widget.C0872i;
import androidx.recyclerview.widget.C1180y;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import java.util.ArrayList;
import p646u1.C18939t;

/* JADX INFO: renamed from: com.google.android.material.internal.k */
/* JADX INFO: loaded from: classes4.dex */
public class C10400k implements InterfaceC0540i {

    /* JADX INFO: renamed from: A */
    public int f63141A;

    /* JADX INFO: renamed from: B */
    public int f63142B;

    /* JADX INFO: renamed from: a */
    public NavigationMenuView f63145a;

    /* JADX INFO: renamed from: b */
    public LinearLayout f63146b;

    /* JADX INFO: renamed from: c */
    public InterfaceC0540i.a f63147c;

    /* JADX INFO: renamed from: d */
    public C0536e f63148d;

    /* JADX INFO: renamed from: e */
    public int f63149e;

    /* JADX INFO: renamed from: f */
    public c f63150f;

    /* JADX INFO: renamed from: g */
    public LayoutInflater f63151g;

    /* JADX INFO: renamed from: i */
    public ColorStateList f63153i;

    /* JADX INFO: renamed from: l */
    public ColorStateList f63156l;

    /* JADX INFO: renamed from: m */
    public ColorStateList f63157m;

    /* JADX INFO: renamed from: n */
    public Drawable f63158n;

    /* JADX INFO: renamed from: o */
    public RippleDrawable f63159o;

    /* JADX INFO: renamed from: p */
    public int f63160p;

    /* JADX INFO: renamed from: q */
    public int f63161q;

    /* JADX INFO: renamed from: r */
    public int f63162r;

    /* JADX INFO: renamed from: s */
    public int f63163s;

    /* JADX INFO: renamed from: t */
    public int f63164t;

    /* JADX INFO: renamed from: u */
    public int f63165u;

    /* JADX INFO: renamed from: v */
    public int f63166v;

    /* JADX INFO: renamed from: w */
    public int f63167w;

    /* JADX INFO: renamed from: x */
    public boolean f63168x;

    /* JADX INFO: renamed from: z */
    public int f63170z;

    /* JADX INFO: renamed from: h */
    public int f63152h = 0;

    /* JADX INFO: renamed from: j */
    public int f63154j = 0;

    /* JADX INFO: renamed from: k */
    public boolean f63155k = true;

    /* JADX INFO: renamed from: y */
    public boolean f63169y = true;

    /* JADX INFO: renamed from: C */
    public int f63143C = -1;

    /* JADX INFO: renamed from: D */
    public final View.OnClickListener f63144D = new a();

    /* JADX INFO: renamed from: com.google.android.material.internal.k$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z10 = true;
            C10400k.this.m60699Z(true);
            C0538g itemData = ((NavigationMenuItemView) view).getItemData();
            C10400k c10400k = C10400k.this;
            boolean zM2157P = c10400k.f63148d.m2157P(itemData, c10400k, 0);
            if (itemData != null && itemData.isCheckable() && zM2157P) {
                C10400k.this.f63150f.m60728q(itemData);
            } else {
                z10 = false;
            }
            C10400k.this.m60699Z(false);
            if (z10) {
                C10400k.this.mo2096i(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.k$b */
    public static class b extends l {
        public b(View view) {
            super(view);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.k$c */
    public class c extends RecyclerView.AbstractC1126h<l> {

        /* JADX INFO: renamed from: q */
        public final ArrayList<e> f63172q = new ArrayList<>();

        /* JADX INFO: renamed from: r */
        public C0538g f63173r;

        /* JADX INFO: renamed from: s */
        public boolean f63174s;

        /* JADX INFO: renamed from: com.google.android.material.internal.k$c$a */
        public class a extends C0750a {

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ int f63176d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f63177e;

            public a(int i10, boolean z10) {
                this.f63176d = i10;
                this.f63177e = z10;
            }

            @Override // androidx.core.view.C0750a
            /* JADX INFO: renamed from: g */
            public void mo3809g(View view, C18939t c18939t) {
                super.mo3809g(view, c18939t);
                c18939t.m91991j0(C18939t.f.m92037a(c.this.m60717f(this.f63176d), 1, 1, 1, this.f63177e, view.isSelected()));
            }
        }

        public c() {
            m60725n();
        }

        /* JADX INFO: renamed from: f */
        public final int m60717f(int i10) {
            int i11 = i10;
            for (int i12 = 0; i12 < i10; i12++) {
                if (C10400k.this.f63150f.getItemViewType(i12) == 2 || C10400k.this.f63150f.getItemViewType(i12) == 3) {
                    i11--;
                }
            }
            return i11;
        }

        /* JADX INFO: renamed from: g */
        public final void m60718g(int i10, int i11) {
            while (i10 < i11) {
                ((g) this.f63172q.get(i10)).f63182b = true;
                i10++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public int getItemCount() {
            return this.f63172q.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public long getItemId(int i10) {
            return i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public int getItemViewType(int i10) {
            e eVar = this.f63172q.get(i10);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).m60733a().hasSubMenu() ? 1 : 0;
            }
            C3552j.m15396a("Unknown item type.");
            return 0;
        }

        /* JADX INFO: renamed from: h */
        public Bundle m60719h() {
            Bundle bundle = new Bundle();
            C0538g c0538g = this.f63173r;
            if (c0538g != null) {
                bundle.putInt("android:menu:checked", c0538g.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f63172q.size();
            for (int i10 = 0; i10 < size; i10++) {
                e eVar = this.f63172q.get(i10);
                if (eVar instanceof g) {
                    C0538g c0538gM60733a = ((g) eVar).m60733a();
                    View actionView = c0538gM60733a != null ? c0538gM60733a.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(c0538gM60733a.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        /* JADX INFO: renamed from: i */
        public C0538g m60720i() {
            return this.f63173r;
        }

        /* JADX INFO: renamed from: j */
        public int m60721j() {
            int i10 = 0;
            for (int i11 = 0; i11 < C10400k.this.f63150f.getItemCount(); i11++) {
                int itemViewType = C10400k.this.f63150f.getItemViewType(i11);
                if (itemViewType == 0 || itemViewType == 1) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(l lVar, int i10) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    if (itemViewType != 2) {
                        return;
                    }
                    f fVar = (f) this.f63172q.get(i10);
                    lVar.itemView.setPadding(C10400k.this.f63164t, fVar.m60732b(), C10400k.this.f63165u, fVar.m60731a());
                    return;
                }
                TextView textView = (TextView) lVar.itemView;
                textView.setText(((g) this.f63172q.get(i10)).m60733a().getTitle());
                C0872i.m4435p(textView, C10400k.this.f63152h);
                textView.setPadding(C10400k.this.f63166v, textView.getPaddingTop(), C10400k.this.f63167w, textView.getPaddingBottom());
                ColorStateList colorStateList = C10400k.this.f63153i;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                m60727p(textView, i10, true);
                return;
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.itemView;
            navigationMenuItemView.setIconTintList(C10400k.this.f63157m);
            navigationMenuItemView.setTextAppearance(C10400k.this.f63154j);
            ColorStateList colorStateList2 = C10400k.this.f63156l;
            if (colorStateList2 != null) {
                navigationMenuItemView.setTextColor(colorStateList2);
            }
            Drawable drawable = C10400k.this.f63158n;
            C0762c1.m4027s0(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
            RippleDrawable rippleDrawable = C10400k.this.f63159o;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            g gVar = (g) this.f63172q.get(i10);
            navigationMenuItemView.setNeedsEmptyIcon(gVar.f63182b);
            C10400k c10400k = C10400k.this;
            int i11 = c10400k.f63160p;
            int i12 = c10400k.f63161q;
            navigationMenuItemView.setPadding(i11, i12, i11, i12);
            navigationMenuItemView.setIconPadding(C10400k.this.f63162r);
            C10400k c10400k2 = C10400k.this;
            if (c10400k2.f63168x) {
                navigationMenuItemView.setIconSize(c10400k2.f63163s);
            }
            navigationMenuItemView.setMaxLines(C10400k.this.f63170z);
            navigationMenuItemView.m60580B(gVar.m60733a(), C10400k.this.f63155k);
            m60727p(navigationMenuItemView, i10, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public l onCreateViewHolder(ViewGroup viewGroup, int i10) {
            if (i10 == 0) {
                C10400k c10400k = C10400k.this;
                return new i(c10400k.f63151g, viewGroup, c10400k.f63144D);
            }
            if (i10 == 1) {
                return new k(C10400k.this.f63151g, viewGroup);
            }
            if (i10 == 2) {
                return new j(C10400k.this.f63151g, viewGroup);
            }
            if (i10 != 3) {
                return null;
            }
            return new b(C10400k.this.f63146b);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(l lVar) {
            if (lVar instanceof i) {
                ((NavigationMenuItemView) lVar.itemView).m60581C();
            }
        }

        /* JADX INFO: renamed from: n */
        public final void m60725n() {
            if (this.f63174s) {
                return;
            }
            boolean z10 = true;
            this.f63174s = true;
            this.f63172q.clear();
            this.f63172q.add(new d());
            int size = C10400k.this.f63148d.m2148G().size();
            int i10 = -1;
            int i11 = 0;
            boolean z11 = false;
            int size2 = 0;
            while (i11 < size) {
                C0538g c0538g = C10400k.this.f63148d.m2148G().get(i11);
                if (c0538g.isChecked()) {
                    m60728q(c0538g);
                }
                if (c0538g.isCheckable()) {
                    c0538g.m2225t(false);
                }
                if (c0538g.hasSubMenu()) {
                    SubMenu subMenu = c0538g.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i11 != 0) {
                            this.f63172q.add(new f(C10400k.this.f63142B, 0));
                        }
                        this.f63172q.add(new g(c0538g));
                        int size3 = this.f63172q.size();
                        int size4 = subMenu.size();
                        int i12 = 0;
                        boolean z12 = false;
                        while (i12 < size4) {
                            C0538g c0538g2 = (C0538g) subMenu.getItem(i12);
                            if (c0538g2.isVisible()) {
                                if (!z12 && c0538g2.getIcon() != null) {
                                    z12 = z10;
                                }
                                if (c0538g2.isCheckable()) {
                                    c0538g2.m2225t(false);
                                }
                                if (c0538g.isChecked()) {
                                    m60728q(c0538g);
                                }
                                this.f63172q.add(new g(c0538g2));
                            }
                            i12++;
                            z10 = true;
                        }
                        if (z12) {
                            m60718g(size3, this.f63172q.size());
                        }
                    }
                } else {
                    int groupId = c0538g.getGroupId();
                    if (groupId != i10) {
                        size2 = this.f63172q.size();
                        z11 = c0538g.getIcon() != null;
                        if (i11 != 0) {
                            size2++;
                            ArrayList<e> arrayList = this.f63172q;
                            int i13 = C10400k.this.f63142B;
                            arrayList.add(new f(i13, i13));
                        }
                    } else if (!z11 && c0538g.getIcon() != null) {
                        m60718g(size2, this.f63172q.size());
                        z11 = true;
                    }
                    g gVar = new g(c0538g);
                    gVar.f63182b = z11;
                    this.f63172q.add(gVar);
                    i10 = groupId;
                }
                i11++;
                z10 = true;
            }
            this.f63174s = false;
        }

        /* JADX INFO: renamed from: o */
        public void m60726o(Bundle bundle) {
            C0538g c0538gM60733a;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            C0538g c0538gM60733a2;
            int i10 = bundle.getInt("android:menu:checked", 0);
            if (i10 != 0) {
                this.f63174s = true;
                int size = this.f63172q.size();
                for (int i11 = 0; i11 < size; i11++) {
                    e eVar = this.f63172q.get(i11);
                    if ((eVar instanceof g) && (c0538gM60733a2 = ((g) eVar).m60733a()) != null && c0538gM60733a2.getItemId() == i10) {
                        m60728q(c0538gM60733a2);
                        break;
                    }
                }
                this.f63174s = false;
                m60725n();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f63172q.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    e eVar2 = this.f63172q.get(i12);
                    if ((eVar2 instanceof g) && (c0538gM60733a = ((g) eVar2).m60733a()) != null && (actionView = c0538gM60733a.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(c0538gM60733a.getItemId())) != null) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: p */
        public final void m60727p(View view, int i10, boolean z10) {
            C0762c1.m4019o0(view, new a(i10, z10));
        }

        /* JADX INFO: renamed from: q */
        public void m60728q(C0538g c0538g) {
            if (this.f63173r == c0538g || !c0538g.isCheckable()) {
                return;
            }
            C0538g c0538g2 = this.f63173r;
            if (c0538g2 != null) {
                c0538g2.setChecked(false);
            }
            this.f63173r = c0538g;
            c0538g.setChecked(true);
        }

        /* JADX INFO: renamed from: r */
        public void m60729r(boolean z10) {
            this.f63174s = z10;
        }

        /* JADX INFO: renamed from: s */
        public void m60730s() {
            m60725n();
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.k$d */
    public static class d implements e {
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.k$e */
    public interface e {
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.k$f */
    public static class f implements e {

        /* JADX INFO: renamed from: a */
        public final int f63179a;

        /* JADX INFO: renamed from: b */
        public final int f63180b;

        public f(int i10, int i11) {
            this.f63179a = i10;
            this.f63180b = i11;
        }

        /* JADX INFO: renamed from: a */
        public int m60731a() {
            return this.f63180b;
        }

        /* JADX INFO: renamed from: b */
        public int m60732b() {
            return this.f63179a;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.k$g */
    public static class g implements e {

        /* JADX INFO: renamed from: a */
        public final C0538g f63181a;

        /* JADX INFO: renamed from: b */
        public boolean f63182b;

        public g(C0538g c0538g) {
            this.f63181a = c0538g;
        }

        /* JADX INFO: renamed from: a */
        public C0538g m60733a() {
            return this.f63181a;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.k$h */
    public class h extends C1180y {
        public h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.C1180y, androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            super.mo3809g(view, c18939t);
            c18939t.m91989i0(C18939t.e.m92035a(C10400k.this.f63150f.m60721j(), 1, false));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.k$i */
    public static class i extends l {
        public i(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(R$layout.design_navigation_item, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.k$j */
    public static class j extends l {
        public j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R$layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.k$k */
    public static class k extends l {
        public k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R$layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.k$l */
    public static abstract class l extends RecyclerView.AbstractC1122d0 {
        public l(View view) {
            super(view);
        }
    }

    /* JADX INFO: renamed from: A */
    public int m60674A() {
        return this.f63167w;
    }

    /* JADX INFO: renamed from: B */
    public int m60675B() {
        return this.f63166v;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m60676C() {
        return m60706q() > 0;
    }

    /* JADX INFO: renamed from: D */
    public View m60677D(int i10) {
        View viewInflate = this.f63151g.inflate(i10, (ViewGroup) this.f63146b, false);
        m60701c(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: renamed from: E */
    public void m60678E(boolean z10) {
        if (this.f63169y != z10) {
            this.f63169y = z10;
            m60700a0();
        }
    }

    /* JADX INFO: renamed from: F */
    public void m60679F(C0538g c0538g) {
        this.f63150f.m60728q(c0538g);
    }

    /* JADX INFO: renamed from: G */
    public void m60680G(int i10) {
        this.f63165u = i10;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: H */
    public void m60681H(int i10) {
        this.f63164t = i10;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: I */
    public void m60682I(int i10) {
        this.f63149e = i10;
    }

    /* JADX INFO: renamed from: J */
    public void m60683J(Drawable drawable) {
        this.f63158n = drawable;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: K */
    public void m60684K(RippleDrawable rippleDrawable) {
        this.f63159o = rippleDrawable;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: L */
    public void m60685L(int i10) {
        this.f63160p = i10;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: M */
    public void m60686M(int i10) {
        this.f63162r = i10;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: N */
    public void m60687N(int i10) {
        if (this.f63163s != i10) {
            this.f63163s = i10;
            this.f63168x = true;
            mo2096i(false);
        }
    }

    /* JADX INFO: renamed from: O */
    public void m60688O(ColorStateList colorStateList) {
        this.f63157m = colorStateList;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: P */
    public void m60689P(int i10) {
        this.f63170z = i10;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: Q */
    public void m60690Q(int i10) {
        this.f63154j = i10;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: R */
    public void m60691R(boolean z10) {
        this.f63155k = z10;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: S */
    public void m60692S(ColorStateList colorStateList) {
        this.f63156l = colorStateList;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: T */
    public void m60693T(int i10) {
        this.f63161q = i10;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: U */
    public void m60694U(int i10) {
        this.f63143C = i10;
        NavigationMenuView navigationMenuView = this.f63145a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i10);
        }
    }

    /* JADX INFO: renamed from: V */
    public void m60695V(ColorStateList colorStateList) {
        this.f63153i = colorStateList;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: W */
    public void m60696W(int i10) {
        this.f63167w = i10;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: X */
    public void m60697X(int i10) {
        this.f63166v = i10;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: Y */
    public void m60698Y(int i10) {
        this.f63152h = i10;
        mo2096i(false);
    }

    /* JADX INFO: renamed from: Z */
    public void m60699Z(boolean z10) {
        c cVar = this.f63150f;
        if (cVar != null) {
            cVar.m60729r(z10);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m60700a0() {
        int i10 = (m60676C() || !this.f63169y) ? 0 : this.f63141A;
        NavigationMenuView navigationMenuView = this.f63145a;
        navigationMenuView.setPadding(0, i10, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: b */
    public void mo2091b(C0536e c0536e, boolean z10) {
        InterfaceC0540i.a aVar = this.f63147c;
        if (aVar != null) {
            aVar.mo1896b(c0536e, z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m60701c(View view) {
        this.f63146b.addView(view);
        NavigationMenuView navigationMenuView = this.f63145a;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: d */
    public boolean mo2093d(C0536e c0536e, C0538g c0538g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: f */
    public void mo2115f(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f63145a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f63150f.m60726o(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.f63146b.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: g */
    public boolean mo2095g(SubMenuC0543l subMenuC0543l) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    public int getId() {
        return this.f63149e;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: h */
    public Parcelable mo2116h() {
        Bundle bundle = new Bundle();
        if (this.f63145a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f63145a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f63150f;
        if (cVar != null) {
            bundle.putBundle("android:menu:adapter", cVar.m60719h());
        }
        if (this.f63146b != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.f63146b.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: i */
    public void mo2096i(boolean z10) {
        c cVar = this.f63150f;
        if (cVar != null) {
            cVar.m60730s();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: j */
    public boolean mo2117j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: k */
    public boolean mo2097k(C0536e c0536e, C0538g c0538g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: l */
    public void mo2098l(Context context, C0536e c0536e) {
        this.f63151g = LayoutInflater.from(context);
        this.f63148d = c0536e;
        this.f63142B = context.getResources().getDimensionPixelOffset(R$dimen.design_navigation_separator_vertical_padding);
    }

    /* JADX INFO: renamed from: m */
    public void m60702m(C0758b2 c0758b2) {
        int iM3872l = c0758b2.m3872l();
        if (this.f63141A != iM3872l) {
            this.f63141A = iM3872l;
            m60700a0();
        }
        NavigationMenuView navigationMenuView = this.f63145a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, c0758b2.m3869i());
        C0762c1.m4004h(this.f63146b, c0758b2);
    }

    /* JADX INFO: renamed from: n */
    public C0538g m60703n() {
        return this.f63150f.m60720i();
    }

    /* JADX INFO: renamed from: o */
    public int m60704o() {
        return this.f63165u;
    }

    /* JADX INFO: renamed from: p */
    public int m60705p() {
        return this.f63164t;
    }

    /* JADX INFO: renamed from: q */
    public int m60706q() {
        return this.f63146b.getChildCount();
    }

    /* JADX INFO: renamed from: r */
    public View m60707r(int i10) {
        return this.f63146b.getChildAt(i10);
    }

    /* JADX INFO: renamed from: s */
    public Drawable m60708s() {
        return this.f63158n;
    }

    /* JADX INFO: renamed from: t */
    public int m60709t() {
        return this.f63160p;
    }

    /* JADX INFO: renamed from: u */
    public int m60710u() {
        return this.f63162r;
    }

    /* JADX INFO: renamed from: v */
    public int m60711v() {
        return this.f63170z;
    }

    /* JADX INFO: renamed from: w */
    public ColorStateList m60712w() {
        return this.f63156l;
    }

    /* JADX INFO: renamed from: x */
    public ColorStateList m60713x() {
        return this.f63157m;
    }

    /* JADX INFO: renamed from: y */
    public int m60714y() {
        return this.f63161q;
    }

    /* JADX INFO: renamed from: z */
    public InterfaceC0541j m60715z(ViewGroup viewGroup) {
        if (this.f63145a == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.f63151g.inflate(R$layout.design_navigation_menu, viewGroup, false);
            this.f63145a = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new h(this.f63145a));
            if (this.f63150f == null) {
                c cVar = new c();
                this.f63150f = cVar;
                cVar.setHasStableIds(true);
            }
            int i10 = this.f63143C;
            if (i10 != -1) {
                this.f63145a.setOverScrollMode(i10);
            }
            LinearLayout linearLayout = (LinearLayout) this.f63151g.inflate(R$layout.design_navigation_item_header, (ViewGroup) this.f63145a, false);
            this.f63146b = linearLayout;
            C0762c1.m4037x0(linearLayout, 2);
            this.f63145a.setAdapter(this.f63150f);
        }
        return this.f63145a;
    }
}
