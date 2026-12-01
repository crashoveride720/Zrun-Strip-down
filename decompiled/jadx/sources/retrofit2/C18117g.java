package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.Request;
import p490n6.C16412h0;

/* JADX INFO: renamed from: retrofit2.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18117g extends InterfaceC18112c.a {

    /* JADX INFO: renamed from: a */
    public final Executor f93035a;

    /* JADX INFO: renamed from: retrofit2.g$a */
    public class a implements InterfaceC18112c<Object, InterfaceC18110b<?>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Type f93036a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Executor f93037b;

        public a(Type type, Executor executor) {
            this.f93036a = type;
            this.f93037b = executor;
        }

        @Override // retrofit2.InterfaceC18112c
        /* JADX INFO: renamed from: a */
        public Type mo88303a() {
            return this.f93036a;
        }

        @Override // retrofit2.InterfaceC18112c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC18110b<Object> mo88304b(InterfaceC18110b<Object> interfaceC18110b) {
            Executor executor = this.f93037b;
            return executor == null ? interfaceC18110b : new b(executor, interfaceC18110b);
        }
    }

    /* JADX INFO: renamed from: retrofit2.g$b */
    public static final class b<T> implements InterfaceC18110b<T> {

        /* JADX INFO: renamed from: a */
        public final Executor f93039a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18110b<T> f93040b;

        /* JADX INFO: renamed from: retrofit2.g$b$a */
        public class a implements InterfaceC18114d<T> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC18114d f93041a;

            public a(InterfaceC18114d interfaceC18114d) {
                this.f93041a = interfaceC18114d;
            }

            /* JADX INFO: renamed from: d */
            public static /* synthetic */ void m88318d(a aVar, InterfaceC18114d interfaceC18114d, C18132v c18132v) {
                boolean zIsCanceled = b.this.f93040b.isCanceled();
                b bVar = b.this;
                if (zIsCanceled) {
                    interfaceC18114d.mo88309a(bVar, new IOException("Canceled"));
                } else {
                    interfaceC18114d.mo88310b(bVar, c18132v);
                }
            }

            @Override // retrofit2.InterfaceC18114d
            /* JADX INFO: renamed from: a */
            public void mo88309a(InterfaceC18110b<T> interfaceC18110b, final Throwable th2) {
                Executor executor = b.this.f93039a;
                final InterfaceC18114d interfaceC18114d = this.f93041a;
                executor.execute(new Runnable() { // from class: retrofit2.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC18114d.mo88309a(C18117g.b.this, th2);
                    }
                });
            }

            @Override // retrofit2.InterfaceC18114d
            /* JADX INFO: renamed from: b */
            public void mo88310b(InterfaceC18110b<T> interfaceC18110b, final C18132v<T> c18132v) {
                Executor executor = b.this.f93039a;
                final InterfaceC18114d interfaceC18114d = this.f93041a;
                executor.execute(new Runnable() { // from class: retrofit2.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        C18117g.b.a.m88318d(this.f93043a, interfaceC18114d, c18132v);
                    }
                });
            }
        }

        public b(Executor executor, InterfaceC18110b<T> interfaceC18110b) {
            this.f93039a = executor;
            this.f93040b = interfaceC18110b;
        }

        @Override // retrofit2.InterfaceC18110b
        public void cancel() {
            this.f93040b.cancel();
        }

        @Override // retrofit2.InterfaceC18110b
        public InterfaceC18110b<T> clone() {
            return new b(this.f93039a, this.f93040b.clone());
        }

        @Override // retrofit2.InterfaceC18110b
        /* JADX INFO: renamed from: e */
        public void mo88301e(InterfaceC18114d<T> interfaceC18114d) {
            Objects.requireNonNull(interfaceC18114d, "callback == null");
            this.f93040b.mo88301e(new a(interfaceC18114d));
        }

        @Override // retrofit2.InterfaceC18110b
        public boolean isCanceled() {
            return this.f93040b.isCanceled();
        }

        @Override // retrofit2.InterfaceC18110b
        public Request request() {
            return this.f93040b.request();
        }
    }

    public C18117g(Executor executor) {
        this.f93035a = executor;
    }

    @Override // retrofit2.InterfaceC18112c.a
    /* JADX INFO: renamed from: a */
    public InterfaceC18112c<?, ?> mo88307a(Type type, Annotation[] annotationArr, C18133w c18133w) {
        if (InterfaceC18112c.a.m88306c(type) != InterfaceC18110b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new a(Utils.m88278g(0, (ParameterizedType) type), Utils.m88283l(annotationArr, InterfaceC18135y.class) ? null : this.f93035a);
        }
        C16412h0.m82600a("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        return null;
    }
}
