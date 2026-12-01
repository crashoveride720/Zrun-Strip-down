package p666uo;

import bo.InterfaceC2014e;
import co.C2523b;
import java.util.Iterator;
import no.InterfaceC16571p;
import p739xn.C20221e0;

/* JADX INFO: renamed from: uo.l */
/* JADX INFO: loaded from: classes5.dex */
public class C19128l {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: uo.l$a */
    public static final class a<T> implements InterfaceC19125i<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16571p f96921a;

        public a(InterfaceC16571p interfaceC16571p) {
            this.f96921a = interfaceC16571p;
        }

        @Override // p666uo.InterfaceC19125i
        public Iterator<T> iterator() {
            return C19128l.m92575a(this.f96921a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> Iterator<T> m92575a(InterfaceC16571p<? super AbstractC19127k<? super T>, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p) {
        interfaceC16571p.getClass();
        C19126j c19126j = new C19126j();
        c19126j.m92573f(C2523b.m10684a(interfaceC16571p, c19126j, c19126j));
        return c19126j;
    }

    /* JADX INFO: renamed from: b */
    public static <T> InterfaceC19125i<T> m92576b(InterfaceC16571p<? super AbstractC19127k<? super T>, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p) {
        interfaceC16571p.getClass();
        return new a(interfaceC16571p);
    }
}
