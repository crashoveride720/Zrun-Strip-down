package p424k;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import p485n1.InterfaceMenuItemC16376b;
import p485n1.InterfaceSubMenuC16377c;
import p743y0.C20374l;

/* JADX INFO: renamed from: k.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC15117b {

    /* JADX INFO: renamed from: a */
    public final Context f81780a;

    /* JADX INFO: renamed from: b */
    public C20374l<InterfaceMenuItemC16376b, MenuItem> f81781b;

    /* JADX INFO: renamed from: c */
    public C20374l<InterfaceSubMenuC16377c, SubMenu> f81782c;

    public AbstractC15117b(Context context) {
        this.f81780a = context;
    }

    /* JADX INFO: renamed from: c */
    public final MenuItem m78185c(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC16376b)) {
            return menuItem;
        }
        InterfaceMenuItemC16376b interfaceMenuItemC16376b = (InterfaceMenuItemC16376b) menuItem;
        if (this.f81781b == null) {
            this.f81781b = new C20374l<>();
        }
        MenuItem menuItem2 = this.f81781b.get(interfaceMenuItemC16376b);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC15118c menuItemC15118c = new MenuItemC15118c(this.f81780a, interfaceMenuItemC16376b);
        this.f81781b.put(interfaceMenuItemC16376b, menuItemC15118c);
        return menuItemC15118c;
    }

    /* JADX INFO: renamed from: d */
    public final SubMenu m78186d(SubMenu subMenu) {
        if (!(subMenu instanceof InterfaceSubMenuC16377c)) {
            return subMenu;
        }
        InterfaceSubMenuC16377c interfaceSubMenuC16377c = (InterfaceSubMenuC16377c) subMenu;
        if (this.f81782c == null) {
            this.f81782c = new C20374l<>();
        }
        SubMenu subMenu2 = this.f81782c.get(interfaceSubMenuC16377c);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuC15122g subMenuC15122g = new SubMenuC15122g(this.f81780a, interfaceSubMenuC16377c);
        this.f81782c.put(interfaceSubMenuC16377c, subMenuC15122g);
        return subMenuC15122g;
    }

    /* JADX INFO: renamed from: e */
    public final void m78187e() {
        C20374l<InterfaceMenuItemC16376b, MenuItem> c20374l = this.f81781b;
        if (c20374l != null) {
            c20374l.clear();
        }
        C20374l<InterfaceSubMenuC16377c, SubMenu> c20374l2 = this.f81782c;
        if (c20374l2 != null) {
            c20374l2.clear();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m78188f(int i10) {
        if (this.f81781b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f81781b.size()) {
            if (this.f81781b.m96046f(i11).getGroupId() == i10) {
                this.f81781b.mo74628j(i11);
                i11--;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m78189g(int i10) {
        if (this.f81781b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f81781b.size(); i11++) {
            if (this.f81781b.m96046f(i11).getItemId() == i10) {
                this.f81781b.mo74628j(i11);
                return;
            }
        }
    }
}
