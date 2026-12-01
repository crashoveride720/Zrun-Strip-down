package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.R$layout;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.c */
/* JADX INFO: loaded from: classes.dex */
public class C0534c implements InterfaceC0540i, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public Context f2075a;

    /* JADX INFO: renamed from: b */
    public LayoutInflater f2076b;

    /* JADX INFO: renamed from: c */
    public C0536e f2077c;

    /* JADX INFO: renamed from: d */
    public ExpandedMenuView f2078d;

    /* JADX INFO: renamed from: e */
    public int f2079e;

    /* JADX INFO: renamed from: f */
    public int f2080f;

    /* JADX INFO: renamed from: g */
    public int f2081g;

    /* JADX INFO: renamed from: h */
    public InterfaceC0540i.a f2082h;

    /* JADX INFO: renamed from: i */
    public a f2083i;

    /* JADX INFO: renamed from: j */
    public int f2084j;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.c$a */
    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: a */
        public int f2085a = -1;

        public a() {
            m2135a();
        }

        /* JADX INFO: renamed from: a */
        public void m2135a() {
            C0538g c0538gM2199x = C0534c.this.f2077c.m2199x();
            if (c0538gM2199x != null) {
                ArrayList<C0538g> arrayListM2144B = C0534c.this.f2077c.m2144B();
                int size = arrayListM2144B.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (arrayListM2144B.get(i10) == c0538gM2199x) {
                        this.f2085a = i10;
                        return;
                    }
                }
            }
            this.f2085a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0538g getItem(int i10) {
            ArrayList<C0538g> arrayListM2144B = C0534c.this.f2077c.m2144B();
            int i11 = i10 + C0534c.this.f2079e;
            int i12 = this.f2085a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return arrayListM2144B.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = C0534c.this.f2077c.m2144B().size() - C0534c.this.f2079e;
            return this.f2085a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                C0534c c0534c = C0534c.this;
                view = c0534c.f2076b.inflate(c0534c.f2081g, viewGroup, false);
            }
            ((InterfaceC0541j.a) view).mo2075d(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m2135a();
            super.notifyDataSetChanged();
        }
    }

    public C0534c(Context context, int i10) {
        this(i10, 0);
        this.f2075a = context;
        this.f2076b = LayoutInflater.from(context);
    }

    /* JADX INFO: renamed from: a */
    public ListAdapter m2131a() {
        if (this.f2083i == null) {
            this.f2083i = new a();
        }
        return this.f2083i;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: b */
    public void mo2091b(C0536e c0536e, boolean z10) {
        InterfaceC0540i.a aVar = this.f2082h;
        if (aVar != null) {
            aVar.mo1896b(c0536e, z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC0541j m2132c(ViewGroup viewGroup) {
        if (this.f2078d == null) {
            this.f2078d = (ExpandedMenuView) this.f2076b.inflate(R$layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.f2083i == null) {
                this.f2083i = new a();
            }
            this.f2078d.setAdapter((ListAdapter) this.f2083i);
            this.f2078d.setOnItemClickListener(this);
        }
        return this.f2078d;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: d */
    public boolean mo2093d(C0536e c0536e, C0538g c0538g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: e */
    public void mo2094e(InterfaceC0540i.a aVar) {
        this.f2082h = aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: f */
    public void mo2115f(Parcelable parcelable) {
        m2133m((Bundle) parcelable);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: g */
    public boolean mo2095g(SubMenuC0543l subMenuC0543l) {
        if (!subMenuC0543l.hasVisibleItems()) {
            return false;
        }
        new DialogInterfaceOnKeyListenerC0537f(subMenuC0543l).m2203d(null);
        InterfaceC0540i.a aVar = this.f2082h;
        if (aVar == null) {
            return true;
        }
        aVar.mo1897c(subMenuC0543l);
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    public int getId() {
        return this.f2084j;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: h */
    public Parcelable mo2116h() {
        if (this.f2078d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        m2134n(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: i */
    public void mo2096i(boolean z10) {
        a aVar = this.f2083i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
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
        if (this.f2080f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f2080f);
            this.f2075a = contextThemeWrapper;
            this.f2076b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f2075a != null) {
            this.f2075a = context;
            if (this.f2076b == null) {
                this.f2076b = LayoutInflater.from(context);
            }
        }
        this.f2077c = c0536e;
        a aVar = this.f2083i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: m */
    public void m2133m(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f2078d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m2134n(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f2078d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f2077c.m2157P(this.f2083i.getItem(i10), this, 0);
    }

    public C0534c(int i10, int i11) {
        this.f2081g = i10;
        this.f2080f = i11;
    }
}
