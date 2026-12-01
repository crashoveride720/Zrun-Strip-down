package p424k;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.view.AbstractC0755b;
import p402j1.C14715a;
import p470m1.C15846a;
import p485n1.InterfaceMenuItemC16376b;

/* JADX INFO: renamed from: k.a */
/* JADX INFO: loaded from: classes.dex */
public class C15116a implements InterfaceMenuItemC16376b {

    /* JADX INFO: renamed from: a */
    public final int f81760a;

    /* JADX INFO: renamed from: b */
    public final int f81761b;

    /* JADX INFO: renamed from: c */
    public final int f81762c;

    /* JADX INFO: renamed from: d */
    public CharSequence f81763d;

    /* JADX INFO: renamed from: e */
    public CharSequence f81764e;

    /* JADX INFO: renamed from: f */
    public Intent f81765f;

    /* JADX INFO: renamed from: g */
    public char f81766g;

    /* JADX INFO: renamed from: i */
    public char f81768i;

    /* JADX INFO: renamed from: k */
    public Drawable f81770k;

    /* JADX INFO: renamed from: l */
    public Context f81771l;

    /* JADX INFO: renamed from: m */
    public MenuItem.OnMenuItemClickListener f81772m;

    /* JADX INFO: renamed from: n */
    public CharSequence f81773n;

    /* JADX INFO: renamed from: o */
    public CharSequence f81774o;

    /* JADX INFO: renamed from: h */
    public int f81767h = 4096;

    /* JADX INFO: renamed from: j */
    public int f81769j = 4096;

    /* JADX INFO: renamed from: p */
    public ColorStateList f81775p = null;

    /* JADX INFO: renamed from: q */
    public PorterDuff.Mode f81776q = null;

    /* JADX INFO: renamed from: r */
    public boolean f81777r = false;

    /* JADX INFO: renamed from: s */
    public boolean f81778s = false;

    /* JADX INFO: renamed from: t */
    public int f81779t = 16;

    public C15116a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f81771l = context;
        this.f81760a = i11;
        this.f81761b = i10;
        this.f81762c = i13;
        this.f81763d = charSequence;
    }

    @Override // p485n1.InterfaceMenuItemC16376b
    /* JADX INFO: renamed from: a */
    public AbstractC0755b mo2207a() {
        return null;
    }

    @Override // p485n1.InterfaceMenuItemC16376b
    /* JADX INFO: renamed from: b */
    public InterfaceMenuItemC16376b mo2208b(AbstractC0755b abstractC0755b) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: c */
    public final void m78181c() {
        Drawable drawable = this.f81770k;
        if (drawable != null) {
            if (this.f81777r || this.f81778s) {
                Drawable drawableM81062r = C15846a.m81062r(drawable);
                this.f81770k = drawableM81062r;
                Drawable drawableMutate = drawableM81062r.mutate();
                this.f81770k = drawableMutate;
                if (this.f81777r) {
                    C15846a.m81059o(drawableMutate, this.f81775p);
                }
                if (this.f81778s) {
                    C15846a.m81060p(this.f81770k, this.f81776q);
                }
            }
        }
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC16376b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC16376b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC16376b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f81769j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f81768i;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f81773n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f81761b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f81770k;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f81775p;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f81776q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f81765f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f81760a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f81767h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f81766g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f81762c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f81763d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f81764e;
        return charSequence != null ? charSequence : this.f81763d;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f81774o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f81779t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f81779t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f81779t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f81779t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f81768i = Character.toLowerCase(c10);
        this.f81769j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f81779t = (z10 ? 1 : 0) | (this.f81779t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f81779t = (z10 ? 2 : 0) | (this.f81779t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f81779t = (z10 ? 16 : 0) | (this.f81779t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f81770k = C14715a.m76423d(this.f81771l, i10);
        m78181c();
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f81775p = colorStateList;
        this.f81777r = true;
        m78181c();
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f81776q = mode;
        this.f81778s = true;
        m78181c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f81765f = intent;
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f81766g = c10;
        this.f81767h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f81772m = onMenuItemClickListener;
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f81766g = c10;
        this.f81767h = KeyEvent.normalizeMetaState(i10);
        this.f81768i = Character.toLowerCase(c11);
        this.f81769j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f81763d = this.f81771l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f81764e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f81779t = (this.f81779t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public InterfaceMenuItemC16376b setContentDescription(CharSequence charSequence) {
        this.f81773n = charSequence;
        return this;
    }

    @Override // p485n1.InterfaceMenuItemC16376b, android.view.MenuItem
    public InterfaceMenuItemC16376b setTooltipText(CharSequence charSequence) {
        this.f81774o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f81766g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f81770k = drawable;
        m78181c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f81768i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f81763d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f81766g = c10;
        this.f81768i = Character.toLowerCase(c11);
        return this;
    }
}
