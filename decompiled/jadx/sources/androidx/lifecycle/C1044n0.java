package androidx.lifecycle;

import android.os.Bundle;
import p430k5.C15239d;
import p430k5.InterfaceC15241f;
import p448l2.AbstractC15623a;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.lifecycle.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1044n0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC15623a.b<InterfaceC15241f> f4556a = new b();

    /* JADX INFO: renamed from: b */
    public static final AbstractC15623a.b<InterfaceC1018b1> f4557b = new c();

    /* JADX INFO: renamed from: c */
    public static final AbstractC15623a.b<Bundle> f4558c = new a();

    /* JADX INFO: renamed from: androidx.lifecycle.n0$a */
    public static final class a implements AbstractC15623a.b<Bundle> {
    }

    /* JADX INFO: renamed from: androidx.lifecycle.n0$b */
    public static final class b implements AbstractC15623a.b<InterfaceC15241f> {
    }

    /* JADX INFO: renamed from: androidx.lifecycle.n0$c */
    public static final class c implements AbstractC15623a.b<InterfaceC1018b1> {
    }

    /* JADX INFO: renamed from: androidx.lifecycle.n0$d */
    public static final class d implements C1068z0.c {
        @Override // androidx.lifecycle.C1068z0.c
        public <T extends AbstractC1062w0> T create(Class<T> cls, AbstractC15623a abstractC15623a) {
            cls.getClass();
            abstractC15623a.getClass();
            return new C1048p0();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C1038k0 m5319a(InterfaceC15241f interfaceC15241f, InterfaceC1018b1 interfaceC1018b1, String str, Bundle bundle) {
        C1046o0 c1046o0M5322d = m5322d(interfaceC15241f);
        C1048p0 c1048p0M5323e = m5323e(interfaceC1018b1);
        C1038k0 c1038k0 = c1048p0M5323e.m5329O().get(str);
        if (c1038k0 != null) {
            return c1038k0;
        }
        C1038k0 c1038k0M5310a = C1038k0.f4538f.m5310a(c1046o0M5322d.m5325a(str), bundle);
        c1048p0M5323e.m5329O().put(str, c1038k0M5310a);
        return c1038k0M5310a;
    }

    /* JADX INFO: renamed from: b */
    public static final C1038k0 m5320b(AbstractC15623a abstractC15623a) {
        abstractC15623a.getClass();
        InterfaceC15241f interfaceC15241f = (InterfaceC15241f) abstractC15623a.mo80212a(f4556a);
        if (interfaceC15241f == null) {
            C16412h0.m82600a("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        InterfaceC1018b1 interfaceC1018b1 = (InterfaceC1018b1) abstractC15623a.mo80212a(f4557b);
        if (interfaceC1018b1 == null) {
            C16412h0.m82600a("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) abstractC15623a.mo80212a(f4558c);
        String str = (String) abstractC15623a.mo80212a(C1068z0.d.VIEW_MODEL_KEY);
        if (str != null) {
            return m5319a(interfaceC15241f, interfaceC1018b1, str, bundle);
        }
        C16412h0.m82600a("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final <T extends InterfaceC15241f & InterfaceC1018b1> void m5321c(T t10) {
        t10.getClass();
        AbstractC1035j.b bVarMo5294b = t10.getLifecycle().mo5294b();
        if (bVarMo5294b != AbstractC1035j.b.INITIALIZED && bVarMo5294b != AbstractC1035j.b.CREATED) {
            C16412h0.m82600a("Failed requirement.");
        } else if (t10.getSavedStateRegistry().m78876c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            C1046o0 c1046o0 = new C1046o0(t10.getSavedStateRegistry(), t10);
            t10.getSavedStateRegistry().m78880g("androidx.lifecycle.internal.SavedStateHandlesProvider", c1046o0);
            t10.getLifecycle().mo5293a(new C1040l0(c1046o0));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final C1046o0 m5322d(InterfaceC15241f interfaceC15241f) {
        interfaceC15241f.getClass();
        C15239d.c cVarM78876c = interfaceC15241f.getSavedStateRegistry().m78876c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        C1046o0 c1046o0 = cVarM78876c instanceof C1046o0 ? (C1046o0) cVarM78876c : null;
        if (c1046o0 != null) {
            return c1046o0;
        }
        C18248r0.m88772a("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final C1048p0 m5323e(InterfaceC1018b1 interfaceC1018b1) {
        interfaceC1018b1.getClass();
        return (C1048p0) new C1068z0(interfaceC1018b1, new d()).m5380b("androidx.lifecycle.internal.SavedStateHandlesVM", C1048p0.class);
    }
}
