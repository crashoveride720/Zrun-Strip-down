package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.request.target.C8234g;
import com.bumptech.glide.request.target.Target;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p031b9.C1565o;
import p031b9.InterfaceC1553c;
import p047c9.AbstractC2154a;
import p047c9.C2157d;
import p047c9.InterfaceC2155b;
import p302e9.C13318i;
import p302e9.InterfaceC13317h;
import p365h9.C14196k;
import p365h9.C14197l;
import p510o8.C16712k;
import p555p8.InterfaceC17417b;
import p555p8.InterfaceC17419d;
import p573q8.InterfaceC17644h;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.bumptech.glide.b */
/* JADX INFO: loaded from: classes3.dex */
public class ComponentCallbacks2C8200b implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: k */
    public static volatile ComponentCallbacks2C8200b f39739k;

    /* JADX INFO: renamed from: l */
    public static volatile boolean f39740l;

    /* JADX INFO: renamed from: a */
    public final C16712k f39741a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17419d f39742b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17644h f39743c;

    /* JADX INFO: renamed from: d */
    public final C8202d f39744d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17417b f39745e;

    /* JADX INFO: renamed from: f */
    public final C1565o f39746f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC1553c f39747g;

    /* JADX INFO: renamed from: i */
    public final a f39749i;

    /* JADX INFO: renamed from: h */
    public final List<ComponentCallbacks2C8209k> f39748h = new ArrayList();

    /* JADX INFO: renamed from: j */
    public EnumC8204f f39750j = EnumC8204f.NORMAL;

    /* JADX INFO: renamed from: com.bumptech.glide.b$a */
    public interface a {
        C13318i build();
    }

    public ComponentCallbacks2C8200b(Context context, C16712k c16712k, InterfaceC17644h interfaceC17644h, InterfaceC17419d interfaceC17419d, InterfaceC17417b interfaceC17417b, C1565o c1565o, InterfaceC1553c interfaceC1553c, int i10, a aVar, Map<Class<?>, AbstractC8210l<?, ?>> map, List<InterfaceC13317h<Object>> list, List<InterfaceC2155b> list2, AbstractC2154a abstractC2154a, C8203e c8203e) {
        this.f39741a = c16712k;
        this.f39742b = interfaceC17419d;
        this.f39745e = interfaceC17417b;
        this.f39743c = interfaceC17644h;
        this.f39746f = c1565o;
        this.f39747g = interfaceC1553c;
        this.f39749i = aVar;
        this.f39744d = new C8202d(context, interfaceC17417b, C8207i.m43601d(this, list2, abstractC2154a), new C8234g(), aVar, map, list, c16712k, c8203e, i10);
    }

    /* JADX INFO: renamed from: a */
    public static void m43542a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f39740l) {
            C18248r0.m88772a("Glide has been called recursively, this is probably an internal library error!");
            return;
        }
        f39740l = true;
        try {
            m43546n(context, generatedAppGlideModule);
        } finally {
            f39740l = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static ComponentCallbacks2C8200b m43543d(Context context) {
        if (f39739k == null) {
            GeneratedAppGlideModule generatedAppGlideModuleM43544e = m43544e(context.getApplicationContext());
            synchronized (ComponentCallbacks2C8200b.class) {
                try {
                    if (f39739k == null) {
                        m43542a(context, generatedAppGlideModuleM43544e);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39739k;
    }

    /* JADX INFO: renamed from: e */
    public static GeneratedAppGlideModule m43544e(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e10) {
            m43548r(e10);
            return null;
        } catch (InstantiationException e11) {
            m43548r(e11);
            return null;
        } catch (NoSuchMethodException e12) {
            m43548r(e12);
            return null;
        } catch (InvocationTargetException e13) {
            m43548r(e13);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static C1565o m43545m(Context context) {
        C14196k.m74657e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m43543d(context).m43559l();
    }

    /* JADX INFO: renamed from: n */
    public static void m43546n(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        m43547o(context, new C8201c(), generatedAppGlideModule);
    }

    /* JADX INFO: renamed from: o */
    public static void m43547o(Context context, C8201c c8201c, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<InterfaceC2155b> listM9157b = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.m9150c()) {
            listM9157b = new C2157d(applicationContext).m9157b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.m43540d().isEmpty()) {
            Set<Class<?>> setM43540d = generatedAppGlideModule.m43540d();
            Iterator<InterfaceC2155b> it = listM9157b.iterator();
            while (it.hasNext()) {
                InterfaceC2155b next = it.next();
                if (setM43540d.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<InterfaceC2155b> it2 = listM9157b.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        c8201c.m43565b(generatedAppGlideModule != null ? generatedAppGlideModule.m43541e() : null);
        Iterator<InterfaceC2155b> it3 = listM9157b.iterator();
        while (it3.hasNext()) {
            it3.next().m9151a(applicationContext, c8201c);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.m9149b(applicationContext, c8201c);
        }
        ComponentCallbacks2C8200b componentCallbacks2C8200bM43564a = c8201c.m43564a(applicationContext, listM9157b, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(componentCallbacks2C8200bM43564a);
        f39739k = componentCallbacks2C8200bM43564a;
    }

    /* JADX INFO: renamed from: r */
    public static void m43548r(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* JADX INFO: renamed from: u */
    public static ComponentCallbacks2C8209k m43549u(Context context) {
        return m43545m(context).m8186d(context);
    }

    /* JADX INFO: renamed from: v */
    public static ComponentCallbacks2C8209k m43550v(FragmentActivity fragmentActivity) {
        return m43545m(fragmentActivity).m8187e(fragmentActivity);
    }

    /* JADX INFO: renamed from: b */
    public void m43551b() {
        C14197l.m74658a();
        this.f39741a.m83667e();
    }

    /* JADX INFO: renamed from: c */
    public void m43552c() {
        C14197l.m74659b();
        this.f39743c.m86154b();
        this.f39742b.mo85181b();
        this.f39745e.mo85174b();
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC17417b m43553f() {
        return this.f39745e;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC17419d m43554g() {
        return this.f39742b;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC1553c m43555h() {
        return this.f39747g;
    }

    /* JADX INFO: renamed from: i */
    public Context m43556i() {
        return this.f39744d.getBaseContext();
    }

    /* JADX INFO: renamed from: j */
    public C8202d m43557j() {
        return this.f39744d;
    }

    /* JADX INFO: renamed from: k */
    public C8206h m43558k() {
        return this.f39744d.m43574i();
    }

    /* JADX INFO: renamed from: l */
    public C1565o m43559l() {
        return this.f39746f;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m43552c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        m43562s(i10);
    }

    /* JADX INFO: renamed from: p */
    public void m43560p(ComponentCallbacks2C8209k componentCallbacks2C8209k) {
        synchronized (this.f39748h) {
            try {
                if (this.f39748h.contains(componentCallbacks2C8209k)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f39748h.add(componentCallbacks2C8209k);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public boolean m43561q(Target<?> target) {
        synchronized (this.f39748h) {
            try {
                Iterator<ComponentCallbacks2C8209k> it = this.f39748h.iterator();
                while (it.hasNext()) {
                    if (it.next().m43655x(target)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m43562s(int i10) {
        C14197l.m74659b();
        synchronized (this.f39748h) {
            try {
                Iterator<ComponentCallbacks2C8209k> it = this.f39748h.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f39743c.mo86148a(i10);
        this.f39742b.mo85180a(i10);
        this.f39745e.mo85173a(i10);
    }

    /* JADX INFO: renamed from: t */
    public void m43563t(ComponentCallbacks2C8209k componentCallbacks2C8209k) {
        synchronized (this.f39748h) {
            try {
                if (!this.f39748h.contains(componentCallbacks2C8209k)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f39748h.remove(componentCallbacks2C8209k);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
