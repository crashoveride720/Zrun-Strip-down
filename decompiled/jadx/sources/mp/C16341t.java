package mp;

import kotlin.reflect.InterfaceC15538d;
import mo.C16245a;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p399ip.InterfaceC14675b;

/* JADX INFO: renamed from: mp.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C16341t<T> implements InterfaceC16344t2<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16567l<InterfaceC15538d<?>, InterfaceC14675b<T>> f85559a;

    /* JADX INFO: renamed from: b */
    public final C16349v<C16307m<T>> f85560b;

    /* JADX INFO: renamed from: mp.t$a */
    public static final class a implements InterfaceC16556a<T> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC15538d f85562b;

        public a(InterfaceC15538d interfaceC15538d) {
            this.f85562b = interfaceC15538d;
        }

        @Override // no.InterfaceC16556a
        public final T invoke() {
            return (T) new C16307m(C16341t.this.m82424b().invoke(this.f85562b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C16341t(InterfaceC16567l<? super InterfaceC15538d<?>, ? extends InterfaceC14675b<T>> interfaceC16567l) {
        interfaceC16567l.getClass();
        this.f85559a = interfaceC16567l;
        this.f85560b = new C16349v<>();
    }

    @Override // mp.InterfaceC16344t2
    /* JADX INFO: renamed from: a */
    public InterfaceC14675b<T> mo82423a(InterfaceC15538d<Object> interfaceC15538d) {
        interfaceC15538d.getClass();
        Object obj = this.f85560b.get(C16245a.m82145a(interfaceC15538d));
        obj.getClass();
        C16314n1 c16314n1 = (C16314n1) obj;
        T t10 = c16314n1.f85523a.get();
        if (t10 == null) {
            t10 = (T) c16314n1.m82356a(new a(interfaceC15538d));
        }
        return t10.f85517a;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l<InterfaceC15538d<?>, InterfaceC14675b<T>> m82424b() {
        return this.f85559a;
    }
}
