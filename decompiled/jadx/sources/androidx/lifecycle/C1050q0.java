package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import p430k5.C15239d;
import p430k5.InterfaceC15241f;
import p448l2.AbstractC15623a;
import p490n6.C16412h0;
import p614rp.C18237m;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.lifecycle.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1050q0 extends C1068z0.e implements C1068z0.c {

    /* JADX INFO: renamed from: a */
    public Application f4565a;

    /* JADX INFO: renamed from: b */
    public final C1068z0.c f4566b;

    /* JADX INFO: renamed from: d */
    public Bundle f4567d;

    /* JADX INFO: renamed from: e */
    public AbstractC1035j f4568e;

    /* JADX INFO: renamed from: f */
    public C15239d f4569f;

    @SuppressLint({"LambdaLast"})
    public C1050q0(Application application, InterfaceC15241f interfaceC15241f, Bundle bundle) {
        interfaceC15241f.getClass();
        this.f4569f = interfaceC15241f.getSavedStateRegistry();
        this.f4568e = interfaceC15241f.getLifecycle();
        this.f4567d = bundle;
        this.f4565a = application;
        this.f4566b = application != null ? C1068z0.a.f4619e.m5385a(application) : new C1068z0.a();
    }

    @Override // androidx.lifecycle.C1068z0.e
    /* JADX INFO: renamed from: a */
    public void mo5331a(AbstractC1062w0 abstractC1062w0) {
        abstractC1062w0.getClass();
        if (this.f4568e != null) {
            C15239d c15239d = this.f4569f;
            c15239d.getClass();
            AbstractC1035j abstractC1035j = this.f4568e;
            abstractC1035j.getClass();
            C1033i.m5288a(abstractC1062w0, c15239d, abstractC1035j);
        }
    }

    /* JADX INFO: renamed from: b */
    public final <T extends AbstractC1062w0> T m5332b(String str, Class<T> cls) {
        T t10;
        Application application;
        str.getClass();
        cls.getClass();
        AbstractC1035j abstractC1035j = this.f4568e;
        if (abstractC1035j == null) {
            C18237m.m88688a("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = C1013a.class.isAssignableFrom(cls);
        Constructor constructorM5349c = (!zIsAssignableFrom || this.f4565a == null) ? C1052r0.m5349c(cls, C1052r0.f4583b) : C1052r0.m5349c(cls, C1052r0.f4582a);
        if (constructorM5349c == null) {
            return this.f4565a != null ? (T) this.f4566b.create(cls) : (T) C1068z0.d.Companion.m5387a().create(cls);
        }
        C15239d c15239d = this.f4569f;
        c15239d.getClass();
        C1042m0 c1042m0M5289b = C1033i.m5289b(c15239d, abstractC1035j, str, this.f4567d);
        if (!zIsAssignableFrom || (application = this.f4565a) == null) {
            t10 = (T) C1052r0.m5350d(cls, constructorM5349c, c1042m0M5289b.m5317g());
        } else {
            application.getClass();
            t10 = (T) C1052r0.m5350d(cls, constructorM5349c, application, c1042m0M5289b.m5317g());
        }
        t10.addCloseable("androidx.lifecycle.savedstate.vm.tag", c1042m0M5289b);
        return t10;
    }

    @Override // androidx.lifecycle.C1068z0.c
    public <T extends AbstractC1062w0> T create(Class<T> cls, AbstractC15623a abstractC15623a) {
        cls.getClass();
        abstractC15623a.getClass();
        String str = (String) abstractC15623a.mo80212a(C1068z0.d.VIEW_MODEL_KEY);
        if (str == null) {
            C18248r0.m88772a("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (abstractC15623a.mo80212a(C1044n0.f4556a) == null || abstractC15623a.mo80212a(C1044n0.f4557b) == null) {
            if (this.f4568e != null) {
                return (T) m5332b(str, cls);
            }
            C18248r0.m88772a("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) abstractC15623a.mo80212a(C1068z0.a.f4621g);
        boolean zIsAssignableFrom = C1013a.class.isAssignableFrom(cls);
        Constructor constructorM5349c = (!zIsAssignableFrom || application == null) ? C1052r0.m5349c(cls, C1052r0.f4583b) : C1052r0.m5349c(cls, C1052r0.f4582a);
        if (constructorM5349c == null) {
            return (T) this.f4566b.create(cls, abstractC15623a);
        }
        return (!zIsAssignableFrom || application == null) ? (T) C1052r0.m5350d(cls, constructorM5349c, C1044n0.m5320b(abstractC15623a)) : (T) C1052r0.m5350d(cls, constructorM5349c, application, C1044n0.m5320b(abstractC15623a));
    }

    @Override // androidx.lifecycle.C1068z0.c
    public <T extends AbstractC1062w0> T create(Class<T> cls) {
        cls.getClass();
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) m5332b(canonicalName, cls);
        }
        C16412h0.m82600a("Local and anonymous classes can not be ViewModels");
        return null;
    }
}
