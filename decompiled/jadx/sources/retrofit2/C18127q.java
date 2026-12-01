package retrofit2;

import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: renamed from: retrofit2.q */
/* JADX INFO: loaded from: classes6.dex */
public class C18127q {

    /* JADX INFO: renamed from: c */
    public static final C18127q f93135c = m88350e();

    /* JADX INFO: renamed from: a */
    public final boolean f93136a;

    /* JADX INFO: renamed from: b */
    public final Constructor<MethodHandles.Lookup> f93137b;

    /* JADX INFO: renamed from: retrofit2.q$a */
    public static final class a extends C18127q {

        /* JADX INFO: renamed from: retrofit2.q$a$a, reason: collision with other inner class name */
        public static final class ExecutorC21771a implements Executor {

            /* JADX INFO: renamed from: a */
            public final Handler f93138a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f93138a.post(runnable);
            }
        }

        public a() {
            super(true);
        }

        @Override // retrofit2.C18127q
        /* JADX INFO: renamed from: b */
        public Executor mo88353b() {
            return new ExecutorC21771a();
        }

        @Override // retrofit2.C18127q
        /* JADX INFO: renamed from: g */
        public Object mo88356g(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
            return super.mo88356g(method, cls, obj, objArr);
        }
    }

    public C18127q(boolean z10) {
        this.f93136a = z10;
        Constructor<MethodHandles.Lookup> declaredConstructor = null;
        if (z10) {
            try {
                declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                declaredConstructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f93137b = declaredConstructor;
    }

    /* JADX INFO: renamed from: e */
    public static C18127q m88350e() {
        return "Dalvik".equals(System.getProperty("java.vm.name")) ? new a() : new C18127q(true);
    }

    /* JADX INFO: renamed from: f */
    public static C18127q m88351f() {
        return f93135c;
    }

    /* JADX INFO: renamed from: a */
    public List<? extends InterfaceC18112c.a> m88352a(Executor executor) {
        C18117g c18117g = new C18117g(executor);
        return this.f93136a ? Arrays.asList(C18115e.f93027a, c18117g) : Collections.singletonList(c18117g);
    }

    /* JADX INFO: renamed from: b */
    public Executor mo88353b() {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public List<? extends InterfaceC18116f.a> m88354c() {
        return this.f93136a ? Collections.singletonList(C18125o.f93088a) : Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: d */
    public int m88355d() {
        return this.f93136a ? 1 : 0;
    }

    @IgnoreJRERequirement
    /* JADX INFO: renamed from: g */
    public Object mo88356g(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
        Constructor<MethodHandles.Lookup> constructor = this.f93137b;
        return (constructor != null ? constructor.newInstance(cls, -1) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    @IgnoreJRERequirement
    /* JADX INFO: renamed from: h */
    public boolean m88357h(Method method) {
        return this.f93136a && method.isDefault();
    }
}
