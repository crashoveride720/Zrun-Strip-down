package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.l */
/* JADX INFO: loaded from: classes.dex */
public class SubMenuC0543l extends C0536e implements SubMenu {

    /* JADX INFO: renamed from: B */
    public C0536e f2192B;

    /* JADX INFO: renamed from: C */
    public C0538g f2193C;

    public SubMenuC0543l(Context context, C0536e c0536e, C0538g c0538g) {
        super(context);
        this.f2192B = c0536e;
        this.f2193C = c0538g;
    }

    @Override // androidx.appcompat.view.menu.C0536e
    /* JADX INFO: renamed from: F */
    public C0536e mo2147F() {
        return this.f2192B.mo2147F();
    }

    @Override // androidx.appcompat.view.menu.C0536e
    /* JADX INFO: renamed from: I */
    public boolean mo2150I() {
        return this.f2192B.mo2150I();
    }

    @Override // androidx.appcompat.view.menu.C0536e
    /* JADX INFO: renamed from: J */
    public boolean mo2151J() {
        return this.f2192B.mo2151J();
    }

    @Override // androidx.appcompat.view.menu.C0536e
    /* JADX INFO: renamed from: K */
    public boolean mo2152K() {
        return this.f2192B.mo2152K();
    }

    @Override // androidx.appcompat.view.menu.C0536e
    /* JADX INFO: renamed from: W */
    public void mo2164W(C0536e.a aVar) {
        this.f2192B.mo2164W(aVar);
    }

    @Override // androidx.appcompat.view.menu.C0536e
    /* JADX INFO: renamed from: f */
    public boolean mo2178f(C0538g c0538g) {
        return this.f2192B.mo2178f(c0538g);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f2193C;
    }

    @Override // androidx.appcompat.view.menu.C0536e
    /* JADX INFO: renamed from: h */
    public boolean mo2182h(C0536e c0536e, MenuItem menuItem) {
        return super.mo2182h(c0536e, menuItem) || this.f2192B.mo2182h(c0536e, menuItem);
    }

    /* JADX INFO: renamed from: j0 */
    public Menu m2247j0() {
        return this.f2192B;
    }

    @Override // androidx.appcompat.view.menu.C0536e
    /* JADX INFO: renamed from: m */
    public boolean mo2189m(C0538g c0538g) {
        return this.f2192B.mo2189m(c0538g);
    }

    @Override // androidx.appcompat.view.menu.C0536e, android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f2192B.setGroupDividerEnabled(z10);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m2169a0(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m2175d0(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m2177e0(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f2193C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.C0536e, android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f2192B.setQwertyMode(z10);
    }

    @Override // androidx.appcompat.view.menu.C0536e
    /* JADX INFO: renamed from: v */
    public String mo2197v() {
        C0538g c0538g = this.f2193C;
        int itemId = c0538g != null ? c0538g.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo2197v() + SystemInfoUtil.COLON + itemId;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i10) {
        this.f2193C.setIcon(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i10) {
        return (SubMenu) super.m2167Z(i10);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i10) {
        return (SubMenu) super.m2173c0(i10);
    }
}
