package p430k5;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p468m.C15838b;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: k5.d */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public final class C15239d {

    /* JADX INFO: renamed from: g */
    public static final b f82371g = new b(null);

    /* JADX INFO: renamed from: b */
    public boolean f82373b;

    /* JADX INFO: renamed from: c */
    public Bundle f82374c;

    /* JADX INFO: renamed from: d */
    public boolean f82375d;

    /* JADX INFO: renamed from: e */
    public C15237b.b f82376e;

    /* JADX INFO: renamed from: a */
    public final C15838b<String, c> f82372a = new C15838b<>();

    /* JADX INFO: renamed from: f */
    public boolean f82377f = true;

    /* JADX INFO: renamed from: k5.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo5291a(InterfaceC15241f interfaceC15241f);
    }

    /* JADX INFO: renamed from: k5.d$c */
    public interface c {
        /* JADX INFO: renamed from: e */
        Bundle mo1958e();
    }

    /* JADX INFO: renamed from: a */
    public static void m78874a(C15239d c15239d, LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        c15239d.getClass();
        lifecycleOwner.getClass();
        aVar.getClass();
        if (aVar == AbstractC1035j.a.ON_START) {
            c15239d.f82377f = true;
        } else if (aVar == AbstractC1035j.a.ON_STOP) {
            c15239d.f82377f = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m78875b(String str) {
        str.getClass();
        if (!this.f82375d) {
            C18248r0.m88772a("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
            return null;
        }
        Bundle bundle = this.f82374c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f82374c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f82374c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f82374c = null;
        return bundle2;
    }

    /* JADX INFO: renamed from: c */
    public final c m78876c(String str) {
        str.getClass();
        for (Map.Entry<String, c> entry : this.f82372a) {
            entry.getClass();
            String key = entry.getKey();
            c value = entry.getValue();
            if (C15526s.m79938b(key, str)) {
                return value;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m78877d(AbstractC1035j abstractC1035j) {
        abstractC1035j.getClass();
        if (this.f82373b) {
            C18248r0.m88772a("SavedStateRegistry was already attached.");
        } else {
            abstractC1035j.mo5293a(new InterfaceC1043n() { // from class: k5.c
                @Override // androidx.lifecycle.InterfaceC1043n
                public final void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
                    C15239d.m78874a(this.f82370a, lifecycleOwner, aVar);
                }
            });
            this.f82373b = true;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m78878e(Bundle bundle) {
        if (!this.f82373b) {
            C18248r0.m88772a("You must call performAttach() before calling performRestore(Bundle).");
        } else if (this.f82375d) {
            C18248r0.m88772a("SavedStateRegistry was already restored.");
        } else {
            this.f82374c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            this.f82375d = true;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m78879f(Bundle bundle) {
        bundle.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f82374c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C15838b<String, c>.d dVarM80975h = this.f82372a.m80975h();
        dVarM80975h.getClass();
        while (dVarM80975h.hasNext()) {
            Map.Entry next = dVarM80975h.next();
            bundle2.putBundle((String) next.getKey(), ((c) next.getValue()).mo1958e());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    /* JADX INFO: renamed from: g */
    public final void m78880g(String str, c cVar) {
        str.getClass();
        cVar.getClass();
        if (this.f82372a.mo80971m(str, cVar) == null) {
            return;
        }
        C16412h0.m82600a("SavedStateProvider with the given key is already registered");
    }

    /* JADX INFO: renamed from: h */
    public final void m78881h(Class<? extends a> cls) {
        cls.getClass();
        if (!this.f82377f) {
            C18248r0.m88772a("Can not perform this action after onSaveInstanceState");
            return;
        }
        C15237b.b bVar = this.f82376e;
        if (bVar == null) {
            bVar = new C15237b.b(this);
        }
        this.f82376e = bVar;
        try {
            cls.getDeclaredConstructor(null);
            C15237b.b bVar2 = this.f82376e;
            if (bVar2 != null) {
                bVar2.m78873a(cls.getName());
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }

    /* JADX INFO: renamed from: k5.d$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }
}
