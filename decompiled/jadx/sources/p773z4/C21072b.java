package p773z4;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16567l;
import p002a1.C0064c;
import p518og.InterfaceFutureC16850n;
import p739xn.C20221e0;
import p766yo.InterfaceC20905u0;

/* JADX INFO: renamed from: z4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C21072b {

    /* JADX INFO: renamed from: z4.b$a */
    public static final class a extends AbstractC15528u implements InterfaceC16567l<Throwable, C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C0064c.a<T> f102408f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20905u0<T> f102409g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C0064c.a<T> aVar, InterfaceC20905u0<? extends T> interfaceC20905u0) {
            super(1);
            this.f102408f = aVar;
            this.f102409g = interfaceC20905u0;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: b */
        public final void m98426b(Throwable th2) {
            if (th2 == null) {
                this.f102408f.m264c((T) this.f102409g.mo76750n());
                return;
            }
            boolean z10 = th2 instanceof CancellationException;
            C0064c.a<T> aVar = this.f102408f;
            if (z10) {
                aVar.m265d();
            } else {
                aVar.m267f(th2);
            }
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m98426b(th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m98423a(InterfaceC20905u0 interfaceC20905u0, Object obj, C0064c.a aVar) {
        interfaceC20905u0.getClass();
        aVar.getClass();
        interfaceC20905u0.mo76749h1(new a(aVar, interfaceC20905u0));
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceFutureC16850n<T> m98424b(final InterfaceC20905u0<? extends T> interfaceC20905u0, final Object obj) {
        interfaceC20905u0.getClass();
        InterfaceFutureC16850n<T> interfaceFutureC16850nM261a = C0064c.m261a(new C0064c.c() { // from class: z4.a
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C21072b.m98423a(interfaceC20905u0, obj, aVar);
            }
        });
        interfaceFutureC16850nM261a.getClass();
        return interfaceFutureC16850nM261a;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceFutureC16850n m98425c(InterfaceC20905u0 interfaceC20905u0, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return m98424b(interfaceC20905u0, obj);
    }
}
