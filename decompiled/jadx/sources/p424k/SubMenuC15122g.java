package p424k;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p485n1.InterfaceSubMenuC16377c;

/* JADX INFO: renamed from: k.g */
/* JADX INFO: loaded from: classes.dex */
public class SubMenuC15122g extends MenuC15120e implements SubMenu {

    /* JADX INFO: renamed from: e */
    public final InterfaceSubMenuC16377c f81795e;

    public SubMenuC15122g(Context context, InterfaceSubMenuC16377c interfaceSubMenuC16377c) {
        super(context, interfaceSubMenuC16377c);
        this.f81795e = interfaceSubMenuC16377c;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.f81795e.clearHeader();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return m78185c(this.f81795e.getItem());
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i10) {
        this.f81795e.setHeaderIcon(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i10) {
        this.f81795e.setHeaderTitle(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        this.f81795e.setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i10) {
        this.f81795e.setIcon(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        this.f81795e.setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f81795e.setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f81795e.setIcon(drawable);
        return this;
    }
}
