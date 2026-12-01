package p570q5;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.startup.InitializationProvider;
import androidx.startup.R$string;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p596r5.C17995a;

/* JADX INFO: renamed from: q5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17596a {

    /* JADX INFO: renamed from: d */
    public static volatile C17596a f89986d;

    /* JADX INFO: renamed from: e */
    public static final Object f89987e = new Object();

    /* JADX INFO: renamed from: c */
    public final Context f89990c;

    /* JADX INFO: renamed from: b */
    public final Set<Class<? extends InterfaceC17597b<?>>> f89989b = new HashSet();

    /* JADX INFO: renamed from: a */
    public final Map<Class<?>, Object> f89988a = new HashMap();

    public C17596a(Context context) {
        this.f89990c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: e */
    public static C17596a m85993e(Context context) {
        if (f89986d == null) {
            synchronized (f89987e) {
                try {
                    if (f89986d == null) {
                        f89986d = new C17596a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f89986d;
    }

    /* JADX INFO: renamed from: a */
    public void m85994a() {
        try {
            try {
                C17995a.m87751a("Startup");
                m85995b(this.f89990c.getPackageManager().getProviderInfo(new ComponentName(this.f89990c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                C17995a.m87752b();
            } catch (PackageManager.NameNotFoundException e10) {
                throw new C17598c(e10);
            }
        } catch (Throwable th2) {
            C17995a.m87752b();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m85995b(Bundle bundle) {
        String string = this.f89990c.getString(R$string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (InterfaceC17597b.class.isAssignableFrom(cls)) {
                            this.f89989b.add((Class<? extends InterfaceC17597b<?>>) cls);
                        }
                    }
                }
                Iterator<Class<? extends InterfaceC17597b<?>>> it = this.f89989b.iterator();
                while (it.hasNext()) {
                    m85997d(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new C17598c(e10);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public <T> T m85996c(Class<? extends InterfaceC17597b<?>> cls) {
        T t10;
        synchronized (f89987e) {
            try {
                t10 = (T) this.f89988a.get(cls);
                if (t10 == null) {
                    t10 = (T) m85997d(cls, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t10;
    }

    /* JADX INFO: renamed from: d */
    public final <T> T m85997d(Class<? extends InterfaceC17597b<?>> cls, Set<Class<?>> set) {
        T t10;
        if (C17995a.m87754d()) {
            try {
                C17995a.m87751a(cls.getSimpleName());
            } catch (Throwable th2) {
                C17995a.m87752b();
                throw th2;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f89988a.containsKey(cls)) {
            t10 = (T) this.f89988a.get(cls);
        } else {
            set.add(cls);
            try {
                InterfaceC17597b<?> interfaceC17597bNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                List<Class<? extends InterfaceC17597b<?>>> listMo4647a = interfaceC17597bNewInstance.mo4647a();
                if (!listMo4647a.isEmpty()) {
                    for (Class<? extends InterfaceC17597b<?>> cls2 : listMo4647a) {
                        if (!this.f89988a.containsKey(cls2)) {
                            m85997d(cls2, set);
                        }
                    }
                }
                t10 = (T) interfaceC17597bNewInstance.mo4648b(this.f89990c);
                set.remove(cls);
                this.f89988a.put(cls, t10);
            } catch (Throwable th3) {
                throw new C17598c(th3);
            }
        }
        C17995a.m87752b();
        return t10;
    }

    /* JADX INFO: renamed from: f */
    public <T> T m85998f(Class<? extends InterfaceC17597b<T>> cls) {
        return (T) m85996c(cls);
    }

    /* JADX INFO: renamed from: g */
    public boolean m85999g(Class<? extends InterfaceC17597b<?>> cls) {
        return this.f89989b.contains(cls);
    }
}
