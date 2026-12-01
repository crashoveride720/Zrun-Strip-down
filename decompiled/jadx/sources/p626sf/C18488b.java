package p626sf;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: sf.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C18488b {

    /* JADX INFO: renamed from: a */
    public final View f94176a;

    /* JADX INFO: renamed from: b */
    public boolean f94177b = false;

    /* JADX INFO: renamed from: c */
    public int f94178c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public C18488b(InterfaceC18487a interfaceC18487a) {
        this.f94176a = (View) interfaceC18487a;
    }

    /* JADX INFO: renamed from: a */
    public final void m89673a() {
        ViewParent parent = this.f94176a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m3680g(this.f94176a);
        }
    }

    /* JADX INFO: renamed from: b */
    public int m89674b() {
        return this.f94178c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m89675c() {
        return this.f94177b;
    }

    /* JADX INFO: renamed from: d */
    public void m89676d(Bundle bundle) {
        this.f94177b = bundle.getBoolean("expanded", false);
        this.f94178c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f94177b) {
            m89673a();
        }
    }

    /* JADX INFO: renamed from: e */
    public Bundle m89677e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f94177b);
        bundle.putInt("expandedComponentIdHint", this.f94178c);
        return bundle;
    }

    /* JADX INFO: renamed from: f */
    public boolean m89678f(boolean z10) {
        if (this.f94177b == z10) {
            return false;
        }
        this.f94177b = z10;
        m89673a();
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void m89679g(int i10) {
        this.f94178c = i10;
    }
}
