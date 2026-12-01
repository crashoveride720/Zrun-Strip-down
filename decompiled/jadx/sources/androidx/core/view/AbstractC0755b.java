package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: androidx.core.view.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0755b {

    /* JADX INFO: renamed from: a */
    public final Context f3709a;

    /* JADX INFO: renamed from: b */
    public a f3710b;

    /* JADX INFO: renamed from: c */
    public b f3711c;

    /* JADX INFO: renamed from: androidx.core.view.b$a */
    public interface a {
    }

    /* JADX INFO: renamed from: androidx.core.view.b$b */
    public interface b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public AbstractC0755b(Context context) {
        this.f3709a = context;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo3835a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo3836b() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public abstract View mo3837c();

    /* JADX INFO: renamed from: d */
    public View mo3838d(MenuItem menuItem) {
        return mo3837c();
    }

    /* JADX INFO: renamed from: e */
    public boolean mo3839e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void mo3840f(SubMenu subMenu) {
    }

    /* JADX INFO: renamed from: g */
    public boolean mo3841g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public void m3842h() {
        this.f3711c = null;
        this.f3710b = null;
    }

    /* JADX INFO: renamed from: i */
    public void m3843i(a aVar) {
        this.f3710b = aVar;
    }

    /* JADX INFO: renamed from: j */
    public void mo3844j(b bVar) {
        if (this.f3711c != null && bVar != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f3711c = bVar;
    }
}
