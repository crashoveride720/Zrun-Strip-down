package p424k;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC0755b;
import java.lang.reflect.Method;
import p400j.InterfaceC14703c;
import p485n1.InterfaceMenuItemC16376b;
import p490n6.C16412h0;

/* JADX INFO: renamed from: k.c */
/* JADX INFO: loaded from: classes.dex */
public class MenuItemC15118c extends AbstractC15117b implements MenuItem {

    /* JADX INFO: renamed from: d */
    public final InterfaceMenuItemC16376b f81783d;

    /* JADX INFO: renamed from: e */
    public Method f81784e;

    /* JADX INFO: renamed from: k.c$a */
    public class a extends AbstractC0755b implements ActionProvider.VisibilityListener {

        /* JADX INFO: renamed from: d */
        public AbstractC0755b.b f81785d;

        /* JADX INFO: renamed from: e */
        public final ActionProvider f81786e;

        public a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f81786e = actionProvider;
        }

        @Override // androidx.core.view.AbstractC0755b
        /* JADX INFO: renamed from: a */
        public boolean mo3835a() {
            return this.f81786e.hasSubMenu();
        }

        @Override // androidx.core.view.AbstractC0755b
        /* JADX INFO: renamed from: b */
        public boolean mo3836b() {
            return this.f81786e.isVisible();
        }

        @Override // androidx.core.view.AbstractC0755b
        /* JADX INFO: renamed from: c */
        public View mo3837c() {
            return this.f81786e.onCreateActionView();
        }

        @Override // androidx.core.view.AbstractC0755b
        /* JADX INFO: renamed from: d */
        public View mo3838d(MenuItem menuItem) {
            return this.f81786e.onCreateActionView(menuItem);
        }

        @Override // androidx.core.view.AbstractC0755b
        /* JADX INFO: renamed from: e */
        public boolean mo3839e() {
            return this.f81786e.onPerformDefaultAction();
        }

        @Override // androidx.core.view.AbstractC0755b
        /* JADX INFO: renamed from: f */
        public void mo3840f(SubMenu subMenu) {
            this.f81786e.onPrepareSubMenu(MenuItemC15118c.this.m78186d(subMenu));
        }

        @Override // androidx.core.view.AbstractC0755b
        /* JADX INFO: renamed from: g */
        public boolean mo3841g() {
            return this.f81786e.overridesItemVisibility();
        }

        @Override // androidx.core.view.AbstractC0755b
        /* JADX INFO: renamed from: j */
        public void mo3844j(AbstractC0755b.b bVar) {
            this.f81785d = bVar;
            this.f81786e.setVisibilityListener(bVar != null ? this : null);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z10) {
            AbstractC0755b.b bVar = this.f81785d;
            if (bVar != null) {
                bVar.onActionProviderVisibilityChanged(z10);
            }
        }
    }

    /* JADX INFO: renamed from: k.c$b */
    public static class b extends FrameLayout implements InterfaceC14703c {

        /* JADX INFO: renamed from: a */
        public final CollapsibleActionView f81788a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(View view) {
            super(view.getContext());
            this.f81788a = (CollapsibleActionView) view;
            addView(view);
        }

        /* JADX INFO: renamed from: a */
        public View m78192a() {
            return (View) this.f81788a;
        }

        @Override // p400j.InterfaceC14703c
        public void onActionViewCollapsed() {
            this.f81788a.onActionViewCollapsed();
        }

        @Override // p400j.InterfaceC14703c
        public void onActionViewExpanded() {
            this.f81788a.onActionViewExpanded();
        }
    }

    /* JADX INFO: renamed from: k.c$c */
    public class c implements MenuItem.OnActionExpandListener {

        /* JADX INFO: renamed from: a */
        public final MenuItem.OnActionExpandListener f81789a;

        public c(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f81789a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f81789a.onMenuItemActionCollapse(MenuItemC15118c.this.m78185c(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f81789a.onMenuItemActionExpand(MenuItemC15118c.this.m78185c(menuItem));
        }
    }

    /* JADX INFO: renamed from: k.c$d */
    public class d implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: a */
        public final MenuItem.OnMenuItemClickListener f81791a;

        public d(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f81791a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f81791a.onMenuItemClick(MenuItemC15118c.this.m78185c(menuItem));
        }
    }

    public MenuItemC15118c(Context context, InterfaceMenuItemC16376b interfaceMenuItemC16376b) {
        super(context);
        if (interfaceMenuItemC16376b != null) {
            this.f81783d = interfaceMenuItemC16376b;
        } else {
            C16412h0.m82600a("Wrapped Object can not be null.");
            throw null;
        }
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f81783d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f81783d.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        AbstractC0755b abstractC0755bMo2207a = this.f81783d.mo2207a();
        if (abstractC0755bMo2207a instanceof a) {
            return ((a) abstractC0755bMo2207a).f81786e;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f81783d.getActionView();
        return actionView instanceof b ? ((b) actionView).m78192a() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f81783d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f81783d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f81783d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f81783d.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f81783d.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f81783d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f81783d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f81783d.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f81783d.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f81783d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f81783d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f81783d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f81783d.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return m78186d(this.f81783d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f81783d.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f81783d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f81783d.getTooltipText();
    }

    /* JADX INFO: renamed from: h */
    public void m78190h(boolean z10) {
        try {
            if (this.f81784e == null) {
                this.f81784e = this.f81783d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f81784e.invoke(this.f81783d, Boolean.valueOf(z10));
        } catch (Exception e10) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e10);
        }
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f81783d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f81783d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f81783d.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f81783d.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f81783d.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f81783d.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        a aVar = new a(this.f81780a, actionProvider);
        InterfaceMenuItemC16376b interfaceMenuItemC16376b = this.f81783d;
        if (actionProvider == null) {
            aVar = null;
        }
        interfaceMenuItemC16376b.mo2208b(aVar);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i10) {
        this.f81783d.setActionView(i10);
        View actionView = this.f81783d.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f81783d.setActionView(new b(actionView));
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f81783d.setAlphabeticShortcut(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f81783d.setCheckable(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f81783d.setChecked(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f81783d.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f81783d.setEnabled(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f81783d.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f81783d.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f81783d.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f81783d.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f81783d.setNumericShortcut(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f81783d.setOnActionExpandListener(onActionExpandListener != null ? new c(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f81783d.setOnMenuItemClickListener(onMenuItemClickListener != null ? new d(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f81783d.setShortcut(c10, c11);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i10) {
        this.f81783d.setShowAsAction(i10);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i10) {
        this.f81783d.setShowAsActionFlags(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f81783d.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f81783d.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f81783d.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        return this.f81783d.setVisible(z10);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f81783d.setAlphabeticShortcut(c10, i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f81783d.setIcon(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f81783d.setNumericShortcut(c10, i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f81783d.setShortcut(c10, c11, i10, i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f81783d.setTitle(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new b(view);
        }
        this.f81783d.setActionView(view);
        return this;
    }
}
