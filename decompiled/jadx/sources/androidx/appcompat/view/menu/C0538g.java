package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.R$string;
import androidx.core.view.AbstractC0755b;
import p355h.C14083a;
import p470m1.C15846a;
import p485n1.InterfaceMenuItemC16376b;
import p490n6.C16412h0;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0538g implements InterfaceMenuItemC16376b {

    /* JADX INFO: renamed from: A */
    public View f2124A;

    /* JADX INFO: renamed from: B */
    public AbstractC0755b f2125B;

    /* JADX INFO: renamed from: C */
    public MenuItem.OnActionExpandListener f2126C;

    /* JADX INFO: renamed from: E */
    public ContextMenu.ContextMenuInfo f2128E;

    /* JADX INFO: renamed from: a */
    public final int f2129a;

    /* JADX INFO: renamed from: b */
    public final int f2130b;

    /* JADX INFO: renamed from: c */
    public final int f2131c;

    /* JADX INFO: renamed from: d */
    public final int f2132d;

    /* JADX INFO: renamed from: e */
    public CharSequence f2133e;

    /* JADX INFO: renamed from: f */
    public CharSequence f2134f;

    /* JADX INFO: renamed from: g */
    public Intent f2135g;

    /* JADX INFO: renamed from: h */
    public char f2136h;

    /* JADX INFO: renamed from: j */
    public char f2138j;

    /* JADX INFO: renamed from: l */
    public Drawable f2140l;

    /* JADX INFO: renamed from: n */
    public C0536e f2142n;

    /* JADX INFO: renamed from: o */
    public SubMenuC0543l f2143o;

    /* JADX INFO: renamed from: p */
    public Runnable f2144p;

    /* JADX INFO: renamed from: q */
    public MenuItem.OnMenuItemClickListener f2145q;

    /* JADX INFO: renamed from: r */
    public CharSequence f2146r;

    /* JADX INFO: renamed from: s */
    public CharSequence f2147s;

    /* JADX INFO: renamed from: z */
    public int f2154z;

    /* JADX INFO: renamed from: i */
    public int f2137i = 4096;

    /* JADX INFO: renamed from: k */
    public int f2139k = 4096;

    /* JADX INFO: renamed from: m */
    public int f2141m = 0;

    /* JADX INFO: renamed from: t */
    public ColorStateList f2148t = null;

    /* JADX INFO: renamed from: u */
    public PorterDuff.Mode f2149u = null;

    /* JADX INFO: renamed from: v */
    public boolean f2150v = false;

    /* JADX INFO: renamed from: w */
    public boolean f2151w = false;

    /* JADX INFO: renamed from: x */
    public boolean f2152x = false;

    /* JADX INFO: renamed from: y */
    public int f2153y = 16;

    /* JADX INFO: renamed from: D */
    public boolean f2127D = false;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.g$a */
    public class a implements AbstractC0755b.b {
        public a() {
        }

        @Override // androidx.core.view.AbstractC0755b.b
        public void onActionProviderVisibilityChanged(boolean z10) {
            C0538g c0538g = C0538g.this;
            c0538g.f2142n.m2154M(c0538g);
        }
    }

    public C0538g(C0536e c0536e, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f2142n = c0536e;
        this.f2129a = i11;
        this.f2130b = i10;
        this.f2131c = i12;
        this.f2132d = i13;
        this.f2133e = charSequence;
        this.f2154z = i14;
    }

    /* JADX INFO: renamed from: d */
    public static void m2204d(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    /* JADX INFO: renamed from: A */
    public boolean m2205A() {
        return this.f2142n.mo2152K() && m2212g() != 0;
    }

    /* JADX INFO: renamed from: B */
    public boolean m2206B() {
        return (this.f2154z & 4) == 4;
    }

    @Override // p485n1.InterfaceMenuItemC16376b
    /* JADX INFO: renamed from: a */
    public AbstractC0755b mo2207a() {
        return this.f2125B;
    }

    @Override // p485n1.InterfaceMenuItemC16376b
    /* JADX INFO: renamed from: b */
    public InterfaceMenuItemC16376b mo2208b(AbstractC0755b abstractC0755b) {
        AbstractC0755b abstractC0755b2 = this.f2125B;
        if (abstractC0755b2 != null) {
            abstractC0755b2.m3842h();
        }
        this.f2124A = null;
        this.f2125B = abstractC0755b;
        this.f2142n.mo2155N(true);
        AbstractC0755b abstractC0755b3 = this.f2125B;
        if (abstractC0755b3 != null) {
            abstractC0755b3.mo3844j(new a());
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m2209c() {
        this.f2142n.m2153L(this);
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f2154z & 8) == 0) {
            return false;
        }
        if (this.f2124A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f2126C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f2142n.mo2178f(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final Drawable m2210e(Drawable drawable) {
        if (drawable != null && this.f2152x && (this.f2150v || this.f2151w)) {
            drawable = C15846a.m81062r(drawable).mutate();
            if (this.f2150v) {
                C15846a.m81059o(drawable, this.f2148t);
            }
            if (this.f2151w) {
                C15846a.m81060p(drawable, this.f2149u);
            }
            this.f2152x = false;
        }
        return drawable;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public boolean expandActionView() {
        if (!m2215j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f2126C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f2142n.mo2189m(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m2211f() {
        return this.f2132d;
    }

    /* JADX INFO: renamed from: g */
    public char m2212g() {
        return this.f2142n.mo2151J() ? this.f2138j : this.f2136h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public View getActionView() {
        View view = this.f2124A;
        if (view != null) {
            return view;
        }
        AbstractC0755b abstractC0755b = this.f2125B;
        if (abstractC0755b == null) {
            return null;
        }
        View viewMo3838d = abstractC0755b.mo3838d(this);
        this.f2124A = viewMo3838d;
        return viewMo3838d;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f2139k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f2138j;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f2146r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f2130b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f2140l;
        if (drawable != null) {
            return m2210e(drawable);
        }
        if (this.f2141m == 0) {
            return null;
        }
        Drawable drawableM74069b = C14083a.m74069b(this.f2142n.m2198w(), this.f2141m);
        this.f2141m = 0;
        this.f2140l = drawableM74069b;
        return m2210e(drawableM74069b);
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f2148t;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f2149u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f2135g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f2129a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f2128E;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f2137i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f2136h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f2131c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f2143o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f2133e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2134f;
        return charSequence != null ? charSequence : this.f2133e;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f2147s;
    }

    /* JADX INFO: renamed from: h */
    public String m2213h() {
        char cM2212g = m2212g();
        if (cM2212g == 0) {
            return "";
        }
        Resources resources = this.f2142n.m2198w().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f2142n.m2198w()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(R$string.abc_prepend_shortcut_label));
        }
        int i10 = this.f2142n.mo2151J() ? this.f2139k : this.f2137i;
        m2204d(sb2, i10, 65536, resources.getString(R$string.abc_menu_meta_shortcut_label));
        m2204d(sb2, i10, 4096, resources.getString(R$string.abc_menu_ctrl_shortcut_label));
        m2204d(sb2, i10, 2, resources.getString(R$string.abc_menu_alt_shortcut_label));
        m2204d(sb2, i10, 1, resources.getString(R$string.abc_menu_shift_shortcut_label));
        m2204d(sb2, i10, 4, resources.getString(R$string.abc_menu_sym_shortcut_label));
        m2204d(sb2, i10, 8, resources.getString(R$string.abc_menu_function_shortcut_label));
        if (cM2212g == '\b') {
            sb2.append(resources.getString(R$string.abc_menu_delete_shortcut_label));
        } else if (cM2212g == '\n') {
            sb2.append(resources.getString(R$string.abc_menu_enter_shortcut_label));
        } else if (cM2212g != ' ') {
            sb2.append(cM2212g);
        } else {
            sb2.append(resources.getString(R$string.abc_menu_space_shortcut_label));
        }
        return sb2.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f2143o != null;
    }

    /* JADX INFO: renamed from: i */
    public CharSequence m2214i(InterfaceC0541j.a aVar) {
        return (aVar == null || !aVar.mo2076e()) ? getTitle() : getTitleCondensed();
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f2127D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f2153y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f2153y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f2153y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC0755b abstractC0755b = this.f2125B;
        if (abstractC0755b == null || !abstractC0755b.mo3841g()) {
            return (this.f2153y & 8) == 0;
        }
        return (this.f2153y & 8) == 0 && this.f2125B.mo3836b();
    }

    /* JADX INFO: renamed from: j */
    public boolean m2215j() {
        AbstractC0755b abstractC0755b;
        if ((this.f2154z & 8) != 0) {
            if (this.f2124A == null && (abstractC0755b = this.f2125B) != null) {
                this.f2124A = abstractC0755b.mo3838d(this);
            }
            if (this.f2124A != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m2216k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f2145q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        C0536e c0536e = this.f2142n;
        if (c0536e.mo2182h(c0536e, this)) {
            return true;
        }
        Runnable runnable = this.f2144p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f2135g != null) {
            try {
                this.f2142n.m2198w().startActivity(this.f2135g);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
            }
        }
        AbstractC0755b abstractC0755b = this.f2125B;
        return abstractC0755b != null && abstractC0755b.mo3839e();
    }

    /* JADX INFO: renamed from: l */
    public boolean m2217l() {
        return (this.f2153y & 32) == 32;
    }

    /* JADX INFO: renamed from: m */
    public boolean m2218m() {
        return (this.f2153y & 4) != 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean m2219n() {
        return (this.f2154z & 1) == 1;
    }

    /* JADX INFO: renamed from: o */
    public boolean m2220o() {
        return (this.f2154z & 2) == 2;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC16376b setActionView(int i10) {
        Context contextM2198w = this.f2142n.m2198w();
        setActionView(LayoutInflater.from(contextM2198w).inflate(i10, (ViewGroup) new LinearLayout(contextM2198w), false));
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC16376b setActionView(View view) {
        int i10;
        this.f2124A = view;
        this.f2125B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f2129a) > 0) {
            view.setId(i10);
        }
        this.f2142n.m2153L(this);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public void m2223r(boolean z10) {
        this.f2127D = z10;
        this.f2142n.mo2155N(false);
    }

    /* JADX INFO: renamed from: s */
    public void m2224s(boolean z10) {
        int i10 = this.f2153y;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.f2153y = i11;
        if (i10 != i11) {
            this.f2142n.mo2155N(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f2138j == c10 && this.f2139k == i10) {
            return this;
        }
        this.f2138j = Character.toLowerCase(c10);
        this.f2139k = KeyEvent.normalizeMetaState(i10);
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f2153y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f2153y = i11;
        if (i10 != i11) {
            this.f2142n.mo2155N(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f2153y & 4) != 0) {
            this.f2142n.m2166Y(this);
            return this;
        }
        m2224s(z10);
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public InterfaceMenuItemC16376b setContentDescription(CharSequence charSequence) {
        this.f2146r = charSequence;
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        int i10 = this.f2153y;
        if (z10) {
            this.f2153y = i10 | 16;
        } else {
            this.f2153y = i10 & (-17);
        }
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f2140l = null;
        this.f2141m = i10;
        this.f2152x = true;
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f2148t = colorStateList;
        this.f2150v = true;
        this.f2152x = true;
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f2149u = mode;
        this.f2151w = true;
        this.f2152x = true;
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f2135g = intent;
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f2136h == c10 && this.f2137i == i10) {
            return this;
        }
        this.f2136h = c10;
        this.f2137i = KeyEvent.normalizeMetaState(i10);
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f2126C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f2145q = onMenuItemClickListener;
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f2136h = c10;
        this.f2137i = KeyEvent.normalizeMetaState(i10);
        this.f2138j = Character.toLowerCase(c11);
        this.f2139k = KeyEvent.normalizeMetaState(i11);
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            C16412h0.m82600a("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        } else {
            this.f2154z = i10;
            this.f2142n.m2153L(this);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f2133e = charSequence;
        this.f2142n.mo2155N(false);
        SubMenuC0543l subMenuC0543l = this.f2143o;
        if (subMenuC0543l != null) {
            subMenuC0543l.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2134f = charSequence;
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public InterfaceMenuItemC16376b setTooltipText(CharSequence charSequence) {
        this.f2147s = charSequence;
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (m2230y(z10)) {
            this.f2142n.m2154M(this);
        }
        return this;
    }

    /* JADX INFO: renamed from: t */
    public void m2225t(boolean z10) {
        this.f2153y = (z10 ? 4 : 0) | (this.f2153y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f2133e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public void m2226u(boolean z10) {
        int i10 = this.f2153y;
        if (z10) {
            this.f2153y = i10 | 32;
        } else {
            this.f2153y = i10 & (-33);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m2227v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f2128E = contextMenuInfo;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC16376b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    /* JADX INFO: renamed from: x */
    public void m2229x(SubMenuC0543l subMenuC0543l) {
        this.f2143o = subMenuC0543l;
        subMenuC0543l.setHeaderTitle(getTitle());
    }

    /* JADX INFO: renamed from: y */
    public boolean m2230y(boolean z10) {
        int i10 = this.f2153y;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f2153y = i11;
        return i10 != i11;
    }

    /* JADX INFO: renamed from: z */
    public boolean m2231z() {
        return this.f2142n.m2145C();
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f2141m = 0;
        this.f2140l = drawable;
        this.f2152x = true;
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f2142n.m2198w().getString(i10));
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f2136h == c10) {
            return this;
        }
        this.f2136h = c10;
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f2136h = c10;
        this.f2138j = Character.toLowerCase(c11);
        this.f2142n.mo2155N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f2138j == c10) {
            return this;
        }
        this.f2138j = Character.toLowerCase(c10);
        this.f2142n.mo2155N(false);
        return this;
    }
}
