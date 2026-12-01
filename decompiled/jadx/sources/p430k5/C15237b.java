package p430k5;

import android.os.Bundle;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import p614rp.C18227h;
import p614rp.C18248r0;

/* JADX INFO: renamed from: k5.b */
/* JADX INFO: loaded from: classes.dex */
public final class C15237b implements InterfaceC1043n {

    /* JADX INFO: renamed from: b */
    public static final a f82367b = new a(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC15241f f82368a;

    /* JADX INFO: renamed from: k5.b$b */
    public static final class b implements C15239d.c {

        /* JADX INFO: renamed from: a */
        public final Set<String> f82369a;

        public b(C15239d c15239d) {
            c15239d.getClass();
            this.f82369a = new LinkedHashSet();
            c15239d.m78880g("androidx.savedstate.Restarter", this);
        }

        /* JADX INFO: renamed from: a */
        public final void m78873a(String str) {
            str.getClass();
            this.f82369a.add(str);
        }

        @Override // p430k5.C15239d.c
        /* JADX INFO: renamed from: e */
        public Bundle mo1958e() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f82369a));
            return bundle;
        }
    }

    public C15237b(InterfaceC15241f interfaceC15241f) {
        interfaceC15241f.getClass();
        this.f82368a = interfaceC15241f;
    }

    /* JADX INFO: renamed from: a */
    public final void m78872a(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, C15237b.class.getClassLoader()).asSubclass(C15239d.a.class);
            clsAsSubclass.getClass();
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    objNewInstance.getClass();
                    ((C15239d.a) objNewInstance).mo5291a(this.f82368a);
                } catch (Exception e10) {
                    C15236a.m78871a("Failed to instantiate ", str, e10);
                }
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
            }
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Class " + str + " wasn't found", e12);
        }
    }

    @Override // androidx.lifecycle.InterfaceC1043n
    public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        lifecycleOwner.getClass();
        aVar.getClass();
        if (aVar != AbstractC1035j.a.ON_CREATE) {
            C18227h.m88594a("Next event must be ON_CREATE");
            return;
        }
        lifecycleOwner.getLifecycle().mo5296d(this);
        Bundle bundleM78875b = this.f82368a.getSavedStateRegistry().m78875b("androidx.savedstate.Restarter");
        if (bundleM78875b == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleM78875b.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            C18248r0.m88772a("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            return;
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            m78872a(it.next());
        }
    }

    /* JADX INFO: renamed from: k5.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
