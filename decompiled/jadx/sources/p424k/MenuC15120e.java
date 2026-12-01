package p424k;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p485n1.InterfaceMenuC16375a;
import p490n6.C16412h0;

/* JADX INFO: renamed from: k.e */
/* JADX INFO: loaded from: classes.dex */
public class MenuC15120e extends AbstractC15117b implements Menu {

    /* JADX INFO: renamed from: d */
    public final InterfaceMenuC16375a f81794d;

    public MenuC15120e(Context context, InterfaceMenuC16375a interfaceMenuC16375a) {
        super(context);
        if (interfaceMenuC16375a != null) {
            this.f81794d = interfaceMenuC16375a;
        } else {
            C16412h0.m82600a("Wrapped Object can not be null.");
            throw null;
        }
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m78185c(this.f81794d.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f81794d.addIntentOptions(i10, i11, i12, componentName, intentArr, intent, i13, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i14 = 0; i14 < length; i14++) {
                menuItemArr[i14] = m78185c(menuItemArr2[i14]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return m78186d(this.f81794d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        m78187e();
        this.f81794d.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f81794d.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        return m78185c(this.f81794d.findItem(i10));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return m78185c(this.f81794d.getItem(i10));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f81794d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return this.f81794d.isShortcutKey(i10, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return this.f81794d.performIdentifierAction(i10, i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        return this.f81794d.performShortcut(i10, keyEvent, i11);
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        m78188f(i10);
        this.f81794d.removeGroup(i10);
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        m78189g(i10);
        this.f81794d.removeItem(i10);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        this.f81794d.setGroupCheckable(i10, z10, z11);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        this.f81794d.setGroupEnabled(i10, z10);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        this.f81794d.setGroupVisible(i10, z10);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f81794d.setQwertyMode(z10);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f81794d.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return m78185c(this.f81794d.add(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return m78186d(this.f81794d.addSubMenu(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return m78185c(this.f81794d.add(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        return m78186d(this.f81794d.addSubMenu(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return m78185c(this.f81794d.add(i10, i11, i12, i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return m78186d(this.f81794d.addSubMenu(i10, i11, i12, i13));
    }
}
