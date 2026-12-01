package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import mo.C16245a;
import p430k5.C15236a;
import p448l2.AbstractC15623a;
import p448l2.C15625c;
import p471m2.C15854d;
import p471m2.C15857g;
import p490n6.C16412h0;
import p614rp.C18237m;

/* JADX INFO: renamed from: androidx.lifecycle.z0 */
/* JADX INFO: loaded from: classes.dex */
public class C1068z0 {

    /* JADX INFO: renamed from: b */
    public static final b f4616b = new b(null);

    /* JADX INFO: renamed from: c */
    public static final AbstractC15623a.b<String> f4617c = C15857g.a.f84135a;

    /* JADX INFO: renamed from: a */
    public final C15625c f4618a;

    /* JADX INFO: renamed from: androidx.lifecycle.z0$e */
    public static class e {
        /* JADX INFO: renamed from: a */
        public void mo5331a(AbstractC1062w0 abstractC1062w0) {
            abstractC1062w0.getClass();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1068z0(InterfaceC1018b1 interfaceC1018b1) {
        interfaceC1018b1.getClass();
        C1015a1 viewModelStore = interfaceC1018b1.getViewModelStore();
        C15857g c15857g = C15857g.f84134a;
        this(viewModelStore, c15857g.m81096b(interfaceC1018b1), c15857g.m81095a(interfaceC1018b1));
    }

    /* JADX INFO: renamed from: a */
    public <T extends AbstractC1062w0> T m5379a(Class<T> cls) {
        cls.getClass();
        return (T) m5381c(C16245a.m82147c(cls));
    }

    /* JADX INFO: renamed from: b */
    public <T extends AbstractC1062w0> T m5380b(String str, Class<T> cls) {
        str.getClass();
        cls.getClass();
        return (T) this.f4618a.m80216a(C16245a.m82147c(cls), str);
    }

    /* JADX INFO: renamed from: c */
    public final <T extends AbstractC1062w0> T m5381c(InterfaceC15538d<T> interfaceC15538d) {
        interfaceC15538d.getClass();
        return (T) C15625c.m80215b(this.f4618a, interfaceC15538d, null, 2, null);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.z0$a */
    public static class a extends d {

        /* JADX INFO: renamed from: f */
        public static a f4620f;

        /* JADX INFO: renamed from: d */
        public final Application f4622d;

        /* JADX INFO: renamed from: e */
        public static final b f4619e = new b(null);

        /* JADX INFO: renamed from: g */
        public static final AbstractC15623a.b<Application> f4621g = new C21423a();

        /* JADX INFO: renamed from: androidx.lifecycle.z0$a$a, reason: collision with other inner class name */
        public static final class C21423a implements AbstractC15623a.b<Application> {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            application.getClass();
        }

        /* JADX INFO: renamed from: c */
        public final <T extends AbstractC1062w0> T m5384c(Class<T> cls, Application application) {
            if (!C1013a.class.isAssignableFrom(cls)) {
                return (T) super.create(cls);
            }
            try {
                T tNewInstance = cls.getConstructor(Application.class).newInstance(application);
                tNewInstance.getClass();
                return tNewInstance;
            } catch (IllegalAccessException e10) {
                C15236a.m78871a("Cannot create an instance of ", cls, e10);
                return null;
            } catch (InstantiationException e11) {
                C15236a.m78871a("Cannot create an instance of ", cls, e11);
                return null;
            } catch (NoSuchMethodException e12) {
                C15236a.m78871a("Cannot create an instance of ", cls, e12);
                return null;
            } catch (InvocationTargetException e13) {
                C15236a.m78871a("Cannot create an instance of ", cls, e13);
                return null;
            }
        }

        @Override // androidx.lifecycle.C1068z0.d, androidx.lifecycle.C1068z0.c
        public <T extends AbstractC1062w0> T create(Class<T> cls, AbstractC15623a abstractC15623a) {
            cls.getClass();
            abstractC15623a.getClass();
            if (this.f4622d != null) {
                return (T) create(cls);
            }
            Application application = (Application) abstractC15623a.mo80212a(f4621g);
            if (application != null) {
                return (T) m5384c(cls, application);
            }
            if (!C1013a.class.isAssignableFrom(cls)) {
                return (T) super.create(cls);
            }
            C16412h0.m82600a("CreationExtras must have an application by `APPLICATION_KEY`");
            return null;
        }

        /* JADX INFO: renamed from: androidx.lifecycle.z0$a$b */
        public static final class b {
            public /* synthetic */ b(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m5385a(Application application) {
                application.getClass();
                if (a.f4620f == null) {
                    a.f4620f = new a(application);
                }
                a aVar = a.f4620f;
                aVar.getClass();
                return aVar;
            }

            public b() {
            }
        }

        public a() {
            this(null, 0);
        }

        public a(Application application, int i10) {
            this.f4622d = application;
        }

        @Override // androidx.lifecycle.C1068z0.d, androidx.lifecycle.C1068z0.c
        public <T extends AbstractC1062w0> T create(Class<T> cls) {
            cls.getClass();
            Application application = this.f4622d;
            if (application != null) {
                return (T) m5384c(cls, application);
            }
            C18237m.m88688a("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.z0$d */
    public static class d implements c {
        public static final a Companion = new a(null);
        public static final AbstractC15623a.b<String> VIEW_MODEL_KEY = C15857g.a.f84135a;
        private static d _instance;

        public static final d getInstance() {
            return Companion.m5387a();
        }

        @Override // androidx.lifecycle.C1068z0.c
        public <T extends AbstractC1062w0> T create(InterfaceC15538d<T> interfaceC15538d, AbstractC15623a abstractC15623a) {
            interfaceC15538d.getClass();
            abstractC15623a.getClass();
            return (T) create(C16245a.m82145a(interfaceC15538d), abstractC15623a);
        }

        /* JADX INFO: renamed from: androidx.lifecycle.z0$d$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final d m5387a() {
                if (d._instance == null) {
                    d._instance = new d();
                }
                d dVar = d._instance;
                dVar.getClass();
                return dVar;
            }

            public a() {
            }
        }

        @Override // androidx.lifecycle.C1068z0.c
        public <T extends AbstractC1062w0> T create(Class<T> cls, AbstractC15623a abstractC15623a) {
            cls.getClass();
            abstractC15623a.getClass();
            return (T) create(cls);
        }

        @Override // androidx.lifecycle.C1068z0.c
        public <T extends AbstractC1062w0> T create(Class<T> cls) {
            cls.getClass();
            return (T) C15854d.f84129a.m81086a(cls);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.z0$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1068z0 m5386a(C1015a1 c1015a1, c cVar, AbstractC15623a abstractC15623a) {
            c1015a1.getClass();
            cVar.getClass();
            abstractC15623a.getClass();
            return new C1068z0(c1015a1, cVar, abstractC15623a);
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.z0$c */
    public interface c {

        /* JADX INFO: renamed from: c */
        public static final a f4623c = a.f4624a;

        /* JADX INFO: renamed from: androidx.lifecycle.z0$c$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ a f4624a = new a();
        }

        default <T extends AbstractC1062w0> T create(InterfaceC15538d<T> interfaceC15538d, AbstractC15623a abstractC15623a) {
            interfaceC15538d.getClass();
            abstractC15623a.getClass();
            return (T) create(C16245a.m82145a(interfaceC15538d), abstractC15623a);
        }

        default <T extends AbstractC1062w0> T create(Class<T> cls, AbstractC15623a abstractC15623a) {
            cls.getClass();
            abstractC15623a.getClass();
            return (T) create(cls);
        }

        default <T extends AbstractC1062w0> T create(Class<T> cls) {
            cls.getClass();
            return (T) C15857g.f84134a.m81098d();
        }
    }

    public C1068z0(C15625c c15625c) {
        this.f4618a = c15625c;
    }

    public /* synthetic */ C1068z0(C1015a1 c1015a1, c cVar, AbstractC15623a abstractC15623a, int i10, C15509j c15509j) {
        this(c1015a1, cVar, (i10 & 4) != 0 ? AbstractC15623a.a.f83571b : abstractC15623a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1068z0(C1015a1 c1015a1, c cVar, AbstractC15623a abstractC15623a) {
        this(new C15625c(c1015a1, cVar, abstractC15623a));
        c1015a1.getClass();
        cVar.getClass();
        abstractC15623a.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1068z0(C1015a1 c1015a1, c cVar) {
        this(c1015a1, cVar, null, 4, null);
        c1015a1.getClass();
        cVar.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1068z0(InterfaceC1018b1 interfaceC1018b1, c cVar) {
        this(interfaceC1018b1.getViewModelStore(), cVar, C15857g.f84134a.m81095a(interfaceC1018b1));
        interfaceC1018b1.getClass();
        cVar.getClass();
    }
}
