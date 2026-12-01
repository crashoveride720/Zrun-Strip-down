package p547p0;

import androidx.camera.extensions.impl.ExtensionVersionImpl;
import p742y.C20303h1;

/* JADX INFO: renamed from: p0.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC17377c {

    /* JADX INFO: renamed from: a */
    public static volatile AbstractC17377c f88760a;

    /* JADX INFO: renamed from: p0.c$a */
    public static class a extends AbstractC17377c {
        @Override // p547p0.AbstractC17377c
        /* JADX INFO: renamed from: c */
        public AbstractC17379e mo84972c() {
            return null;
        }
    }

    /* JADX INFO: renamed from: p0.c$b */
    public static class b extends AbstractC17377c {

        /* JADX INFO: renamed from: c */
        public static ExtensionVersionImpl f88761c;

        /* JADX INFO: renamed from: b */
        public AbstractC17379e f88762b;

        public b() {
            if (f88761c == null) {
                f88761c = new ExtensionVersionImpl();
            }
            AbstractC17379e abstractC17379eM84978l = AbstractC17379e.m84978l(f88761c.checkApiVersion(C17376b.m84965a().m84968d()));
            if (abstractC17379eM84978l != null && C17376b.m84965a().m84967b().mo84962f() == abstractC17379eM84978l.mo84962f()) {
                this.f88762b = abstractC17379eM84978l;
            }
            C20303h1.m95784a("ExtenderVersion", "Selected vendor runtime: " + this.f88762b);
        }

        @Override // p547p0.AbstractC17377c
        /* JADX INFO: renamed from: c */
        public AbstractC17379e mo84972c() {
            return this.f88762b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17377c m84969a() {
        if (f88760a != null) {
            return f88760a;
        }
        synchronized (AbstractC17377c.class) {
            if (f88760a == null) {
                try {
                    f88760a = new b();
                } catch (NoClassDefFoundError unused) {
                    C20303h1.m95784a("ExtenderVersion", "No versioning extender found. Falling back to default.");
                    f88760a = new a();
                }
            }
        }
        return f88760a;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC17379e m84970b() {
        return m84969a().mo84972c();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m84971d(AbstractC17379e abstractC17379e) {
        return m84970b().m84979a(abstractC17379e.mo84962f(), abstractC17379e.mo84963g()) >= 0;
    }

    /* JADX INFO: renamed from: c */
    public abstract AbstractC17379e mo84972c();
}
