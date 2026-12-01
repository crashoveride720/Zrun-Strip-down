package p400j;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;
import p424k.MenuC15120e;
import p424k.MenuItemC15118c;
import p485n1.InterfaceMenuC16375a;
import p485n1.InterfaceMenuItemC16376b;
import p743y0.C20374l;

/* JADX INFO: renamed from: j.f */
/* JADX INFO: loaded from: classes.dex */
public class C14706f extends ActionMode {

    /* JADX INFO: renamed from: a */
    public final Context f80250a;

    /* JADX INFO: renamed from: b */
    public final AbstractC14702b f80251b;

    /* JADX INFO: renamed from: j.f$a */
    public static class a implements AbstractC14702b.a {

        /* JADX INFO: renamed from: a */
        public final ActionMode.Callback f80252a;

        /* JADX INFO: renamed from: b */
        public final Context f80253b;

        /* JADX INFO: renamed from: c */
        public final ArrayList<C14706f> f80254c = new ArrayList<>();

        /* JADX INFO: renamed from: d */
        public final C20374l<Menu, Menu> f80255d = new C20374l<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f80253b = context;
            this.f80252a = callback;
        }

        @Override // p400j.AbstractC14702b.a
        /* JADX INFO: renamed from: a */
        public boolean mo1898a(AbstractC14702b abstractC14702b, Menu menu) {
            return this.f80252a.onCreateActionMode(m76368e(abstractC14702b), m76369f(menu));
        }

        @Override // p400j.AbstractC14702b.a
        /* JADX INFO: renamed from: b */
        public void mo1899b(AbstractC14702b abstractC14702b) {
            this.f80252a.onDestroyActionMode(m76368e(abstractC14702b));
        }

        @Override // p400j.AbstractC14702b.a
        /* JADX INFO: renamed from: c */
        public boolean mo1900c(AbstractC14702b abstractC14702b, MenuItem menuItem) {
            return this.f80252a.onActionItemClicked(m76368e(abstractC14702b), new MenuItemC15118c(this.f80253b, (InterfaceMenuItemC16376b) menuItem));
        }

        @Override // p400j.AbstractC14702b.a
        /* JADX INFO: renamed from: d */
        public boolean mo1901d(AbstractC14702b abstractC14702b, Menu menu) {
            return this.f80252a.onPrepareActionMode(m76368e(abstractC14702b), m76369f(menu));
        }

        /* JADX INFO: renamed from: e */
        public ActionMode m76368e(AbstractC14702b abstractC14702b) {
            int size = this.f80254c.size();
            for (int i10 = 0; i10 < size; i10++) {
                C14706f c14706f = this.f80254c.get(i10);
                if (c14706f != null && c14706f.f80251b == abstractC14702b) {
                    return c14706f;
                }
            }
            C14706f c14706f2 = new C14706f(this.f80253b, abstractC14702b);
            this.f80254c.add(c14706f2);
            return c14706f2;
        }

        /* JADX INFO: renamed from: f */
        public final Menu m76369f(Menu menu) {
            Menu menu2 = this.f80255d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuC15120e menuC15120e = new MenuC15120e(this.f80253b, (InterfaceMenuC16375a) menu);
            this.f80255d.put(menu, menuC15120e);
            return menuC15120e;
        }
    }

    public C14706f(Context context, AbstractC14702b abstractC14702b) {
        this.f80250a = context;
        this.f80251b = abstractC14702b;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f80251b.mo2057c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f80251b.mo2058d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC15120e(this.f80250a, (InterfaceMenuC16375a) this.f80251b.mo2059e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f80251b.mo2060f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f80251b.mo2061g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f80251b.m76359h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f80251b.mo2062i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f80251b.m76360j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f80251b.mo2063k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f80251b.mo2064l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f80251b.mo2065m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f80251b.mo2067o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f80251b.m76361p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f80251b.mo2069r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.f80251b.mo2070s(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.f80251b.mo2066n(i10);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.f80251b.mo2068q(i10);
    }
}
