package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1044n0;
import androidx.lifecycle.C1050q0;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.InterfaceC1031h;
import p430k5.C15239d;
import p430k5.C15240e;
import p430k5.InterfaceC15241f;
import p448l2.AbstractC15623a;
import p448l2.C15624b;

/* JADX INFO: renamed from: androidx.fragment.app.u0 */
/* JADX INFO: loaded from: classes.dex */
public class C1002u0 implements InterfaceC1031h, InterfaceC15241f, InterfaceC1018b1 {

    /* JADX INFO: renamed from: a */
    public final Fragment f4407a;

    /* JADX INFO: renamed from: b */
    public final C1015a1 f4408b;

    /* JADX INFO: renamed from: c */
    public final Runnable f4409c;

    /* JADX INFO: renamed from: d */
    public C1068z0.c f4410d;

    /* JADX INFO: renamed from: e */
    public C1051r f4411e = null;

    /* JADX INFO: renamed from: f */
    public C15240e f4412f = null;

    public C1002u0(Fragment fragment, C1015a1 c1015a1, Runnable runnable) {
        this.f4407a = fragment;
        this.f4408b = c1015a1;
        this.f4409c = runnable;
    }

    /* JADX INFO: renamed from: a */
    public void m5159a(AbstractC1035j.a aVar) {
        this.f4411e.m5337i(aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m5160b() {
        if (this.f4411e == null) {
            this.f4411e = new C1051r(this);
            C15240e c15240eM78882a = C15240e.m78882a(this);
            this.f4412f = c15240eM78882a;
            c15240eM78882a.m78884c();
            this.f4409c.run();
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m5161c() {
        return this.f4411e != null;
    }

    /* JADX INFO: renamed from: d */
    public void m5162d(Bundle bundle) {
        this.f4412f.m78885d(bundle);
    }

    /* JADX INFO: renamed from: e */
    public void m5163e(Bundle bundle) {
        this.f4412f.m78886e(bundle);
    }

    /* JADX INFO: renamed from: f */
    public void m5164f(AbstractC1035j.b bVar) {
        this.f4411e.m5342n(bVar);
    }

    @Override // androidx.lifecycle.InterfaceC1031h
    public AbstractC15623a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f4407a.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C15624b c15624b = new C15624b();
        if (application != null) {
            c15624b.m80214c(C1068z0.a.f4621g, application);
        }
        c15624b.m80214c(C1044n0.f4556a, this.f4407a);
        c15624b.m80214c(C1044n0.f4557b, this);
        if (this.f4407a.getArguments() != null) {
            c15624b.m80214c(C1044n0.f4558c, this.f4407a.getArguments());
        }
        return c15624b;
    }

    @Override // androidx.lifecycle.InterfaceC1031h
    public C1068z0.c getDefaultViewModelProviderFactory() {
        Application application;
        C1068z0.c defaultViewModelProviderFactory = this.f4407a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f4407a.mDefaultFactory)) {
            this.f4410d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f4410d == null) {
            Context applicationContext = this.f4407a.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.f4407a;
            this.f4410d = new C1050q0(application, fragment, fragment.getArguments());
        }
        return this.f4410d;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        m5160b();
        return this.f4411e;
    }

    @Override // p430k5.InterfaceC15241f
    public C15239d getSavedStateRegistry() {
        m5160b();
        return this.f4412f.m78883b();
    }

    @Override // androidx.lifecycle.InterfaceC1018b1
    public C1015a1 getViewModelStore() {
        m5160b();
        return this.f4408b;
    }
}
