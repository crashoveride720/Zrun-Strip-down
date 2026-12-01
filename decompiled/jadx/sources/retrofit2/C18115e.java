package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p614rp.C18248r0;

/* JADX INFO: renamed from: retrofit2.e */
/* JADX INFO: loaded from: classes6.dex */
@IgnoreJRERequirement
public final class C18115e extends InterfaceC18112c.a {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC18112c.a f93027a = new C18115e();

    /* JADX INFO: renamed from: retrofit2.e$a */
    @IgnoreJRERequirement
    public static final class a<R> implements InterfaceC18112c<R, CompletableFuture<R>> {

        /* JADX INFO: renamed from: a */
        public final Type f93028a;

        /* JADX INFO: renamed from: retrofit2.e$a$a, reason: collision with other inner class name */
        @IgnoreJRERequirement
        public class C21770a implements InterfaceC18114d<R> {

            /* JADX INFO: renamed from: a */
            public final CompletableFuture<R> f93029a;

            public C21770a(CompletableFuture<R> completableFuture) {
                this.f93029a = completableFuture;
            }

            @Override // retrofit2.InterfaceC18114d
            /* JADX INFO: renamed from: a */
            public void mo88309a(InterfaceC18110b<R> interfaceC18110b, Throwable th2) {
                this.f93029a.completeExceptionally(th2);
            }

            @Override // retrofit2.InterfaceC18114d
            /* JADX INFO: renamed from: b */
            public void mo88310b(InterfaceC18110b<R> interfaceC18110b, C18132v<R> c18132v) {
                boolean zM88389d = c18132v.m88389d();
                CompletableFuture<R> completableFuture = this.f93029a;
                if (zM88389d) {
                    completableFuture.complete(c18132v.m88387a());
                } else {
                    completableFuture.completeExceptionally(new C18120j(c18132v));
                }
            }
        }

        public a(Type type) {
            this.f93028a = type;
        }

        @Override // retrofit2.InterfaceC18112c
        /* JADX INFO: renamed from: a */
        public Type mo88303a() {
            return this.f93028a;
        }

        @Override // retrofit2.InterfaceC18112c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<R> mo88304b(InterfaceC18110b<R> interfaceC18110b) {
            b bVar = new b(interfaceC18110b);
            interfaceC18110b.mo88301e(new C21770a(bVar));
            return bVar;
        }
    }

    /* JADX INFO: renamed from: retrofit2.e$b */
    @IgnoreJRERequirement
    public static final class b<T> extends CompletableFuture<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18110b<?> f93031a;

        public b(InterfaceC18110b<?> interfaceC18110b) {
            this.f93031a = interfaceC18110b;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            if (z10) {
                this.f93031a.cancel();
            }
            return super.cancel(z10);
        }
    }

    /* JADX INFO: renamed from: retrofit2.e$c */
    @IgnoreJRERequirement
    public static final class c<R> implements InterfaceC18112c<R, CompletableFuture<C18132v<R>>> {

        /* JADX INFO: renamed from: a */
        public final Type f93032a;

        /* JADX INFO: renamed from: retrofit2.e$c$a */
        @IgnoreJRERequirement
        public class a implements InterfaceC18114d<R> {

            /* JADX INFO: renamed from: a */
            public final CompletableFuture<C18132v<R>> f93033a;

            public a(CompletableFuture<C18132v<R>> completableFuture) {
                this.f93033a = completableFuture;
            }

            @Override // retrofit2.InterfaceC18114d
            /* JADX INFO: renamed from: a */
            public void mo88309a(InterfaceC18110b<R> interfaceC18110b, Throwable th2) {
                this.f93033a.completeExceptionally(th2);
            }

            @Override // retrofit2.InterfaceC18114d
            /* JADX INFO: renamed from: b */
            public void mo88310b(InterfaceC18110b<R> interfaceC18110b, C18132v<R> c18132v) {
                this.f93033a.complete(c18132v);
            }
        }

        public c(Type type) {
            this.f93032a = type;
        }

        @Override // retrofit2.InterfaceC18112c
        /* JADX INFO: renamed from: a */
        public Type mo88303a() {
            return this.f93032a;
        }

        @Override // retrofit2.InterfaceC18112c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<C18132v<R>> mo88304b(InterfaceC18110b<R> interfaceC18110b) {
            b bVar = new b(interfaceC18110b);
            interfaceC18110b.mo88301e(new a(bVar));
            return bVar;
        }
    }

    @Override // retrofit2.InterfaceC18112c.a
    /* JADX INFO: renamed from: a */
    public InterfaceC18112c<?, ?> mo88307a(Type type, Annotation[] annotationArr, C18133w c18133w) {
        if (InterfaceC18112c.a.m88306c(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            C18248r0.m88772a("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
            return null;
        }
        Type typeM88305b = InterfaceC18112c.a.m88305b(0, (ParameterizedType) type);
        if (InterfaceC18112c.a.m88306c(typeM88305b) != C18132v.class) {
            return new a(typeM88305b);
        }
        if (typeM88305b instanceof ParameterizedType) {
            return new c(InterfaceC18112c.a.m88305b(0, (ParameterizedType) typeM88305b));
        }
        C18248r0.m88772a("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        return null;
    }
}
