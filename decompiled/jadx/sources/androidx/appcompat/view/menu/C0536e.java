package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.AbstractC0755b;
import androidx.core.view.C0776f1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p402j1.C14715a;
import p485n1.InterfaceMenuC16375a;
import p490n6.C16412h0;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.e */
/* JADX INFO: loaded from: classes.dex */
public class C0536e implements InterfaceMenuC16375a {

    /* JADX INFO: renamed from: A */
    public static final int[] f2093A = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a */
    public final Context f2094a;

    /* JADX INFO: renamed from: b */
    public final Resources f2095b;

    /* JADX INFO: renamed from: c */
    public boolean f2096c;

    /* JADX INFO: renamed from: d */
    public boolean f2097d;

    /* JADX INFO: renamed from: e */
    public a f2098e;

    /* JADX INFO: renamed from: m */
    public ContextMenu.ContextMenuInfo f2106m;

    /* JADX INFO: renamed from: n */
    public CharSequence f2107n;

    /* JADX INFO: renamed from: o */
    public Drawable f2108o;

    /* JADX INFO: renamed from: p */
    public View f2109p;

    /* JADX INFO: renamed from: x */
    public C0538g f2117x;

    /* JADX INFO: renamed from: z */
    public boolean f2119z;

    /* JADX INFO: renamed from: l */
    public int f2105l = 0;

    /* JADX INFO: renamed from: q */
    public boolean f2110q = false;

    /* JADX INFO: renamed from: r */
    public boolean f2111r = false;

    /* JADX INFO: renamed from: s */
    public boolean f2112s = false;

    /* JADX INFO: renamed from: t */
    public boolean f2113t = false;

    /* JADX INFO: renamed from: u */
    public boolean f2114u = false;

    /* JADX INFO: renamed from: v */
    public ArrayList<C0538g> f2115v = new ArrayList<>();

    /* JADX INFO: renamed from: w */
    public CopyOnWriteArrayList<WeakReference<InterfaceC0540i>> f2116w = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: y */
    public boolean f2118y = false;

    /* JADX INFO: renamed from: f */
    public ArrayList<C0538g> f2099f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public ArrayList<C0538g> f2100g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public boolean f2101h = true;

    /* JADX INFO: renamed from: i */
    public ArrayList<C0538g> f2102i = new ArrayList<>();

    /* JADX INFO: renamed from: j */
    public ArrayList<C0538g> f2103j = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    public boolean f2104k = true;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.e$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo1835a(C0536e c0536e, MenuItem menuItem);

        /* JADX INFO: renamed from: b */
        void mo1838b(C0536e c0536e);
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.e$b */
    public interface b {
        /* JADX INFO: renamed from: b */
        boolean mo2083b(C0538g c0538g);
    }

    public C0536e(Context context) {
        this.f2094a = context;
        this.f2095b = context.getResources();
        m2181g0(true);
    }

    /* JADX INFO: renamed from: D */
    public static int m2141D(int i10) {
        int i11 = ((-65536) & i10) >> 16;
        if (i11 >= 0) {
            int[] iArr = f2093A;
            if (i11 < iArr.length) {
                return (i10 & 65535) | (iArr[i11] << 16);
            }
        }
        C16412h0.m82600a("order does not contain a valid category.");
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public static int m2142p(ArrayList<C0538g> arrayList, int i10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).m2211f() <= i10) {
                return size + 1;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: A */
    public View m2143A() {
        return this.f2109p;
    }

    /* JADX INFO: renamed from: B */
    public ArrayList<C0538g> m2144B() {
        m2195t();
        return this.f2103j;
    }

    /* JADX INFO: renamed from: C */
    public boolean m2145C() {
        return this.f2113t;
    }

    /* JADX INFO: renamed from: E */
    public Resources m2146E() {
        return this.f2095b;
    }

    /* JADX INFO: renamed from: F */
    public C0536e mo2147F() {
        return this;
    }

    /* JADX INFO: renamed from: G */
    public ArrayList<C0538g> m2148G() {
        boolean z10 = this.f2101h;
        ArrayList<C0538g> arrayList = this.f2100g;
        if (!z10) {
            return arrayList;
        }
        arrayList.clear();
        int size = this.f2099f.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0538g c0538g = this.f2099f.get(i10);
            if (c0538g.isVisible()) {
                this.f2100g.add(c0538g);
            }
        }
        this.f2101h = false;
        this.f2104k = true;
        return this.f2100g;
    }

    /* JADX INFO: renamed from: H */
    public boolean m2149H() {
        return !this.f2110q;
    }

    /* JADX INFO: renamed from: I */
    public boolean mo2150I() {
        return this.f2118y;
    }

    /* JADX INFO: renamed from: J */
    public boolean mo2151J() {
        return this.f2096c;
    }

    /* JADX INFO: renamed from: K */
    public boolean mo2152K() {
        return this.f2097d;
    }

    /* JADX INFO: renamed from: L */
    public void m2153L(C0538g c0538g) {
        this.f2104k = true;
        mo2155N(true);
    }

    /* JADX INFO: renamed from: M */
    public void m2154M(C0538g c0538g) {
        this.f2101h = true;
        mo2155N(true);
    }

    /* JADX INFO: renamed from: N */
    public void mo2155N(boolean z10) {
        if (this.f2110q) {
            this.f2111r = true;
            if (z10) {
                this.f2112s = true;
                return;
            }
            return;
        }
        if (z10) {
            this.f2101h = true;
            this.f2104k = true;
        }
        m2184i(z10);
    }

    /* JADX INFO: renamed from: O */
    public boolean m2156O(MenuItem menuItem, int i10) {
        return m2157P(menuItem, null, i10);
    }

    /* JADX INFO: renamed from: P */
    public boolean m2157P(MenuItem menuItem, InterfaceC0540i interfaceC0540i, int i10) {
        C0538g c0538g = (C0538g) menuItem;
        if (c0538g == null || !c0538g.isEnabled()) {
            return false;
        }
        boolean zM2216k = c0538g.m2216k();
        AbstractC0755b abstractC0755bMo2207a = c0538g.mo2207a();
        boolean z10 = abstractC0755bMo2207a != null && abstractC0755bMo2207a.mo3835a();
        if (c0538g.m2215j()) {
            boolean zExpandActionView = c0538g.expandActionView() | zM2216k;
            if (zExpandActionView) {
                m2176e(true);
            }
            return zExpandActionView;
        }
        if (!c0538g.hasSubMenu() && !z10) {
            if ((i10 & 1) == 0) {
                m2176e(true);
            }
            return zM2216k;
        }
        if ((i10 & 4) == 0) {
            m2176e(false);
        }
        if (!c0538g.hasSubMenu()) {
            c0538g.m2229x(new SubMenuC0543l(m2198w(), this, c0538g));
        }
        SubMenuC0543l subMenuC0543l = (SubMenuC0543l) c0538g.getSubMenu();
        if (z10) {
            abstractC0755bMo2207a.mo3840f(subMenuC0543l);
        }
        boolean zM2188l = m2188l(subMenuC0543l, interfaceC0540i) | zM2216k;
        if (!zM2188l) {
            m2176e(true);
        }
        return zM2188l;
    }

    /* JADX INFO: renamed from: Q */
    public final void m2158Q(int i10, boolean z10) {
        if (i10 < 0 || i10 >= this.f2099f.size()) {
            return;
        }
        this.f2099f.remove(i10);
        if (z10) {
            mo2155N(true);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m2159R(InterfaceC0540i interfaceC0540i) {
        for (WeakReference<InterfaceC0540i> weakReference : this.f2116w) {
            InterfaceC0540i interfaceC0540i2 = weakReference.get();
            if (interfaceC0540i2 == null || interfaceC0540i2 == interfaceC0540i) {
                this.f2116w.remove(weakReference);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public void m2160S(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo2197v());
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0543l) item.getSubMenu()).m2160S(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (menuItemFindItem = findItem(i11)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    /* JADX INFO: renamed from: T */
    public void m2161T(Bundle bundle) {
        m2186j(bundle);
    }

    /* JADX INFO: renamed from: U */
    public void m2162U(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC0543l) item.getSubMenu()).m2162U(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo2197v(), sparseArray);
        }
    }

    /* JADX INFO: renamed from: V */
    public void m2163V(Bundle bundle) {
        m2187k(bundle);
    }

    /* JADX INFO: renamed from: W */
    public void mo2164W(a aVar) {
        this.f2098e = aVar;
    }

    /* JADX INFO: renamed from: X */
    public C0536e m2165X(int i10) {
        this.f2105l = i10;
        return this;
    }

    /* JADX INFO: renamed from: Y */
    public void m2166Y(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f2099f.size();
        m2185i0();
        for (int i10 = 0; i10 < size; i10++) {
            C0538g c0538g = this.f2099f.get(i10);
            if (c0538g.getGroupId() == groupId && c0538g.m2218m() && c0538g.isCheckable()) {
                c0538g.m2224s(c0538g == menuItem);
            }
        }
        m2183h0();
    }

    /* JADX INFO: renamed from: Z */
    public C0536e m2167Z(int i10) {
        m2171b0(0, null, i10, null, null);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public MenuItem mo2168a(int i10, int i11, int i12, CharSequence charSequence) {
        int iM2141D = m2141D(i12);
        C0538g c0538gM2180g = m2180g(i10, i11, i12, iM2141D, charSequence, this.f2105l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f2106m;
        if (contextMenuInfo != null) {
            c0538gM2180g.m2227v(contextMenuInfo);
        }
        ArrayList<C0538g> arrayList = this.f2099f;
        arrayList.add(m2142p(arrayList, iM2141D), c0538gM2180g);
        mo2155N(true);
        return c0538gM2180g;
    }

    /* JADX INFO: renamed from: a0 */
    public C0536e m2169a0(Drawable drawable) {
        m2171b0(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return mo2168a(0, 0, 0, this.f2095b.getString(i10));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f2094a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i10, i11, i12, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        C0538g c0538g = (C0538g) mo2168a(i10, i11, i12, charSequence);
        SubMenuC0543l subMenuC0543l = new SubMenuC0543l(this.f2094a, this, c0538g);
        c0538g.m2229x(subMenuC0543l);
        return subMenuC0543l;
    }

    /* JADX INFO: renamed from: b */
    public void m2170b(InterfaceC0540i interfaceC0540i) {
        m2172c(interfaceC0540i, this.f2094a);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m2171b0(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        Resources resourcesM2146E = m2146E();
        if (view != null) {
            this.f2109p = view;
            this.f2107n = null;
            this.f2108o = null;
        } else {
            if (i10 > 0) {
                this.f2107n = resourcesM2146E.getText(i10);
            } else if (charSequence != null) {
                this.f2107n = charSequence;
            }
            if (i11 > 0) {
                this.f2108o = C14715a.m76423d(m2198w(), i11);
            } else if (drawable != null) {
                this.f2108o = drawable;
            }
            this.f2109p = null;
        }
        mo2155N(false);
    }

    /* JADX INFO: renamed from: c */
    public void m2172c(InterfaceC0540i interfaceC0540i, Context context) {
        this.f2116w.add(new WeakReference<>(interfaceC0540i));
        interfaceC0540i.mo2098l(context, this);
        this.f2104k = true;
    }

    /* JADX INFO: renamed from: c0 */
    public C0536e m2173c0(int i10) {
        m2171b0(i10, null, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        C0538g c0538g = this.f2117x;
        if (c0538g != null) {
            mo2178f(c0538g);
        }
        this.f2099f.clear();
        mo2155N(true);
    }

    public void clearHeader() {
        this.f2108o = null;
        this.f2107n = null;
        this.f2109p = null;
        mo2155N(false);
    }

    @Override // android.view.Menu
    public void close() {
        m2176e(true);
    }

    /* JADX INFO: renamed from: d */
    public void m2174d() {
        a aVar = this.f2098e;
        if (aVar != null) {
            aVar.mo1838b(this);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public C0536e m2175d0(CharSequence charSequence) {
        m2171b0(0, charSequence, 0, null, null);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final void m2176e(boolean z10) {
        if (this.f2114u) {
            return;
        }
        this.f2114u = true;
        for (WeakReference<InterfaceC0540i> weakReference : this.f2116w) {
            InterfaceC0540i interfaceC0540i = weakReference.get();
            if (interfaceC0540i == null) {
                this.f2116w.remove(weakReference);
            } else {
                interfaceC0540i.mo2091b(this, z10);
            }
        }
        this.f2114u = false;
    }

    /* JADX INFO: renamed from: e0 */
    public C0536e m2177e0(View view) {
        m2171b0(0, null, 0, null, view);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo2178f(C0538g c0538g) {
        boolean zMo2097k = false;
        if (!this.f2116w.isEmpty() && this.f2117x == c0538g) {
            m2185i0();
            for (WeakReference<InterfaceC0540i> weakReference : this.f2116w) {
                InterfaceC0540i interfaceC0540i = weakReference.get();
                if (interfaceC0540i != null) {
                    zMo2097k = interfaceC0540i.mo2097k(this, c0538g);
                    if (zMo2097k) {
                        break;
                    }
                } else {
                    this.f2116w.remove(weakReference);
                }
            }
            m2183h0();
            if (zMo2097k) {
                this.f2117x = null;
            }
        }
        return zMo2097k;
    }

    /* JADX INFO: renamed from: f0 */
    public void m2179f0(boolean z10) {
        this.f2119z = z10;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            C0538g c0538g = this.f2099f.get(i11);
            if (c0538g.getItemId() == i10) {
                return c0538g;
            }
            if (c0538g.hasSubMenu() && (menuItemFindItem = c0538g.getSubMenu().findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final C0538g m2180g(int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        return new C0538g(this, i10, i11, i12, i13, charSequence, i14);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: g0 */
    public final void m2181g0(boolean z10) {
        boolean z11;
        if (z10) {
            z11 = this.f2095b.getConfiguration().keyboard != 1 && C0776f1.m4164j(ViewConfiguration.get(this.f2094a), this.f2094a);
        }
        this.f2097d = z11;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return this.f2099f.get(i10);
    }

    /* JADX INFO: renamed from: h */
    public boolean mo2182h(C0536e c0536e, MenuItem menuItem) {
        a aVar = this.f2098e;
        return aVar != null && aVar.mo1835a(c0536e, menuItem);
    }

    /* JADX INFO: renamed from: h0 */
    public void m2183h0() {
        this.f2110q = false;
        if (this.f2111r) {
            this.f2111r = false;
            mo2155N(this.f2112s);
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f2119z) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f2099f.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m2184i(boolean z10) {
        if (this.f2116w.isEmpty()) {
            return;
        }
        m2185i0();
        for (WeakReference<InterfaceC0540i> weakReference : this.f2116w) {
            InterfaceC0540i interfaceC0540i = weakReference.get();
            if (interfaceC0540i == null) {
                this.f2116w.remove(weakReference);
            } else {
                interfaceC0540i.mo2096i(z10);
            }
        }
        m2183h0();
    }

    /* JADX INFO: renamed from: i0 */
    public void m2185i0() {
        if (this.f2110q) {
            return;
        }
        this.f2110q = true;
        this.f2111r = false;
        this.f2112s = false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return m2193r(i10, keyEvent) != null;
    }

    /* JADX INFO: renamed from: j */
    public final void m2186j(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.f2116w.isEmpty()) {
            return;
        }
        for (WeakReference<InterfaceC0540i> weakReference : this.f2116w) {
            InterfaceC0540i interfaceC0540i = weakReference.get();
            if (interfaceC0540i == null) {
                this.f2116w.remove(weakReference);
            } else {
                int id2 = interfaceC0540i.getId();
                if (id2 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id2)) != null) {
                    interfaceC0540i.mo2115f(parcelable);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m2187k(Bundle bundle) {
        Parcelable parcelableMo2116h;
        if (this.f2116w.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference<InterfaceC0540i> weakReference : this.f2116w) {
            InterfaceC0540i interfaceC0540i = weakReference.get();
            if (interfaceC0540i == null) {
                this.f2116w.remove(weakReference);
            } else {
                int id2 = interfaceC0540i.getId();
                if (id2 > 0 && (parcelableMo2116h = interfaceC0540i.mo2116h()) != null) {
                    sparseArray.put(id2, parcelableMo2116h);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m2188l(SubMenuC0543l subMenuC0543l, InterfaceC0540i interfaceC0540i) {
        if (this.f2116w.isEmpty()) {
            return false;
        }
        boolean zMo2095g = interfaceC0540i != null ? interfaceC0540i.mo2095g(subMenuC0543l) : false;
        for (WeakReference<InterfaceC0540i> weakReference : this.f2116w) {
            InterfaceC0540i interfaceC0540i2 = weakReference.get();
            if (interfaceC0540i2 == null) {
                this.f2116w.remove(weakReference);
            } else if (!zMo2095g) {
                zMo2095g = interfaceC0540i2.mo2095g(subMenuC0543l);
            }
        }
        return zMo2095g;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo2189m(C0538g c0538g) {
        boolean zMo2093d = false;
        if (this.f2116w.isEmpty()) {
            return false;
        }
        m2185i0();
        for (WeakReference<InterfaceC0540i> weakReference : this.f2116w) {
            InterfaceC0540i interfaceC0540i = weakReference.get();
            if (interfaceC0540i != null) {
                zMo2093d = interfaceC0540i.mo2093d(this, c0538g);
                if (zMo2093d) {
                    break;
                }
            } else {
                this.f2116w.remove(weakReference);
            }
        }
        m2183h0();
        if (zMo2093d) {
            this.f2117x = c0538g;
        }
        return zMo2093d;
    }

    /* JADX INFO: renamed from: n */
    public int m2190n(int i10) {
        return m2191o(i10, 0);
    }

    /* JADX INFO: renamed from: o */
    public int m2191o(int i10, int i11) {
        int size = size();
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < size) {
            if (this.f2099f.get(i11).getGroupId() == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return m2156O(findItem(i10), i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        C0538g c0538gM2193r = m2193r(i10, keyEvent);
        boolean zM2156O = c0538gM2193r != null ? m2156O(c0538gM2193r, i11) : false;
        if ((i11 & 2) != 0) {
            m2176e(true);
        }
        return zM2156O;
    }

    /* JADX INFO: renamed from: q */
    public int m2192q(int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f2099f.get(i11).getItemId() == i10) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    public C0538g m2193r(int i10, KeyEvent keyEvent) {
        ArrayList<C0538g> arrayList = this.f2115v;
        arrayList.clear();
        m2194s(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zMo2151J = mo2151J();
        for (int i11 = 0; i11 < size; i11++) {
            C0538g c0538g = arrayList.get(i11);
            char alphabeticShortcut = zMo2151J ? c0538g.getAlphabeticShortcut() : c0538g.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zMo2151J && alphabeticShortcut == '\b' && i10 == 67))) {
                return c0538g;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        int iM2190n = m2190n(i10);
        if (iM2190n >= 0) {
            int size = this.f2099f.size() - iM2190n;
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= size || this.f2099f.get(iM2190n).getGroupId() != i10) {
                    break;
                }
                m2158Q(iM2190n, false);
                i11 = i12;
            }
            mo2155N(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        m2158Q(m2192q(i10), true);
    }

    /* JADX INFO: renamed from: s */
    public void m2194s(List<C0538g> list, int i10, KeyEvent keyEvent) {
        boolean zMo2151J = mo2151J();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            int size = this.f2099f.size();
            for (int i11 = 0; i11 < size; i11++) {
                C0538g c0538g = this.f2099f.get(i11);
                if (c0538g.hasSubMenu()) {
                    ((C0536e) c0538g.getSubMenu()).m2194s(list, i10, keyEvent);
                }
                char alphabeticShortcut = zMo2151J ? c0538g.getAlphabeticShortcut() : c0538g.getNumericShortcut();
                if ((modifiers & 69647) == ((zMo2151J ? c0538g.getAlphabeticModifiers() : c0538g.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zMo2151J && alphabeticShortcut == '\b' && i10 == 67)) && c0538g.isEnabled()) {
                        list.add(c0538g);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        int size = this.f2099f.size();
        for (int i11 = 0; i11 < size; i11++) {
            C0538g c0538g = this.f2099f.get(i11);
            if (c0538g.getGroupId() == i10) {
                c0538g.m2225t(z11);
                c0538g.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f2118y = z10;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        int size = this.f2099f.size();
        for (int i11 = 0; i11 < size; i11++) {
            C0538g c0538g = this.f2099f.get(i11);
            if (c0538g.getGroupId() == i10) {
                c0538g.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        int size = this.f2099f.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            C0538g c0538g = this.f2099f.get(i11);
            if (c0538g.getGroupId() == i10 && c0538g.m2230y(z10)) {
                z11 = true;
            }
        }
        if (z11) {
            mo2155N(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f2096c = z10;
        mo2155N(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f2099f.size();
    }

    /* JADX INFO: renamed from: t */
    public void m2195t() {
        ArrayList<C0538g> arrayListM2148G = m2148G();
        if (this.f2104k) {
            boolean zMo2117j = false;
            for (WeakReference<InterfaceC0540i> weakReference : this.f2116w) {
                InterfaceC0540i interfaceC0540i = weakReference.get();
                if (interfaceC0540i == null) {
                    this.f2116w.remove(weakReference);
                } else {
                    zMo2117j |= interfaceC0540i.mo2117j();
                }
            }
            ArrayList<C0538g> arrayList = this.f2102i;
            if (zMo2117j) {
                arrayList.clear();
                this.f2103j.clear();
                int size = arrayListM2148G.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C0538g c0538g = arrayListM2148G.get(i10);
                    if (c0538g.m2217l()) {
                        this.f2102i.add(c0538g);
                    } else {
                        this.f2103j.add(c0538g);
                    }
                }
            } else {
                arrayList.clear();
                this.f2103j.clear();
                this.f2103j.addAll(m2148G());
            }
            this.f2104k = false;
        }
    }

    /* JADX INFO: renamed from: u */
    public ArrayList<C0538g> m2196u() {
        m2195t();
        return this.f2102i;
    }

    /* JADX INFO: renamed from: v */
    public String mo2197v() {
        return "android:menu:actionviewstates";
    }

    /* JADX INFO: renamed from: w */
    public Context m2198w() {
        return this.f2094a;
    }

    /* JADX INFO: renamed from: x */
    public C0538g m2199x() {
        return this.f2117x;
    }

    /* JADX INFO: renamed from: y */
    public Drawable m2200y() {
        return this.f2108o;
    }

    /* JADX INFO: renamed from: z */
    public CharSequence m2201z() {
        return this.f2107n;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return mo2168a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return mo2168a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return mo2168a(i10, i11, i12, this.f2095b.getString(i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f2095b.getString(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f2095b.getString(i13));
    }
}
