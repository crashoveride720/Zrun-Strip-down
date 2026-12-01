package p400j;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: renamed from: j.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC14702b {

    /* JADX INFO: renamed from: a */
    public Object f80235a;

    /* JADX INFO: renamed from: b */
    public boolean f80236b;

    /* JADX INFO: renamed from: j.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo1898a(AbstractC14702b abstractC14702b, Menu menu);

        /* JADX INFO: renamed from: b */
        void mo1899b(AbstractC14702b abstractC14702b);

        /* JADX INFO: renamed from: c */
        boolean mo1900c(AbstractC14702b abstractC14702b, MenuItem menuItem);

        /* JADX INFO: renamed from: d */
        boolean mo1901d(AbstractC14702b abstractC14702b, Menu menu);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo2057c();

    /* JADX INFO: renamed from: d */
    public abstract View mo2058d();

    /* JADX INFO: renamed from: e */
    public abstract Menu mo2059e();

    /* JADX INFO: renamed from: f */
    public abstract MenuInflater mo2060f();

    /* JADX INFO: renamed from: g */
    public abstract CharSequence mo2061g();

    /* JADX INFO: renamed from: h */
    public Object m76359h() {
        return this.f80235a;
    }

    /* JADX INFO: renamed from: i */
    public abstract CharSequence mo2062i();

    /* JADX INFO: renamed from: j */
    public boolean m76360j() {
        return this.f80236b;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo2063k();

    /* JADX INFO: renamed from: l */
    public abstract boolean mo2064l();

    /* JADX INFO: renamed from: m */
    public abstract void mo2065m(View view);

    /* JADX INFO: renamed from: n */
    public abstract void mo2066n(int i10);

    /* JADX INFO: renamed from: o */
    public abstract void mo2067o(CharSequence charSequence);

    /* JADX INFO: renamed from: p */
    public void m76361p(Object obj) {
        this.f80235a = obj;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo2068q(int i10);

    /* JADX INFO: renamed from: r */
    public abstract void mo2069r(CharSequence charSequence);

    /* JADX INFO: renamed from: s */
    public void mo2070s(boolean z10) {
        this.f80236b = z10;
    }
}
