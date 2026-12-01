package p348g7;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.C15509j;
import p490n6.C16428v;
import p696w6.InterfaceC19670d;

/* JADX INFO: renamed from: g7.a */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C13871a implements InterfaceC13874b0, ComponentCallbacks2 {

    /* JADX INFO: renamed from: d */
    public static final a f77181d = new a(null);

    /* JADX INFO: renamed from: a */
    public final WeakReference<C16428v> f77182a;

    /* JADX INFO: renamed from: b */
    public Context f77183b;

    /* JADX INFO: renamed from: c */
    public boolean f77184c;

    public ComponentCallbacks2C13871a(C16428v c16428v) {
        this.f77182a = new WeakReference<>(c16428v);
    }

    @Override // p348g7.InterfaceC13874b0
    /* JADX INFO: renamed from: a */
    public synchronized void mo73607a() {
        try {
            C16428v c16428v = this.f77182a.get();
            if (c16428v == null) {
                m73608b();
            } else if (this.f77183b == null) {
                Context contextM82664a = c16428v.m82660h().m82664a();
                this.f77183b = contextM82664a;
                contextM82664a.registerComponentCallbacks(this);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m73608b() {
        try {
            if (this.f77184c) {
                return;
            }
            this.f77184c = true;
            Context context = this.f77183b;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            this.f77182a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks
    public synchronized void onConfigurationChanged(Configuration configuration) {
        if (this.f77182a.get() == null) {
            m73608b();
        }
    }

    @Override // android.content.ComponentCallbacks
    public synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public synchronized void onTrimMemory(int i10) {
        InterfaceC19670d interfaceC19670dMo82644e;
        try {
            C16428v c16428v = this.f77182a.get();
            if (c16428v != null) {
                c16428v.m82660h().m82669f();
                if (i10 >= 40) {
                    InterfaceC19670d interfaceC19670dMo82644e2 = c16428v.mo82644e();
                    if (interfaceC19670dMo82644e2 != null) {
                        interfaceC19670dMo82644e2.clear();
                    }
                } else if (i10 >= 10 && (interfaceC19670dMo82644e = c16428v.mo82644e()) != null) {
                    interfaceC19670dMo82644e.mo94105c(interfaceC19670dMo82644e.getSize() / ((long) 2));
                }
            } else {
                m73608b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g7.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
