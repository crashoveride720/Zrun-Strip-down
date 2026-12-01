package bo;

import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;

/* JADX INFO: renamed from: bo.i */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC2018i {

    /* JADX INFO: renamed from: bo.i$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC2018i m8618a(InterfaceC2018i interfaceC2018i, b bVar) {
            interfaceC2018i.getClass();
            bVar.getClass();
            InterfaceC2018i interfaceC2018iMo6501c = interfaceC2018i.mo6501c(bVar.getKey());
            C2019j c2019j = C2019j.f9277a;
            if (interfaceC2018iMo6501c == c2019j) {
                return bVar;
            }
            InterfaceC2015f.b bVar2 = InterfaceC2015f.f9275h1;
            InterfaceC2015f interfaceC2015f = (InterfaceC2015f) interfaceC2018iMo6501c.mo6504j(bVar2);
            if (interfaceC2015f == null) {
                return new C2013d(interfaceC2018iMo6501c, bVar);
            }
            InterfaceC2018i interfaceC2018iMo6501c2 = interfaceC2018iMo6501c.mo6501c(bVar2);
            return interfaceC2018iMo6501c2 == c2019j ? new C2013d(bVar, interfaceC2015f) : new C2013d(new C2013d(interfaceC2018iMo6501c2, bVar), interfaceC2015f);
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC2018i m8619b(InterfaceC2018i interfaceC2018i, InterfaceC2018i interfaceC2018i2) {
            interfaceC2018i2.getClass();
            return interfaceC2018i2 == C2019j.f9277a ? interfaceC2018i : (InterfaceC2018i) interfaceC2018i2.mo6502d(interfaceC2018i, new InterfaceC16571p() { // from class: bo.h
                @Override // no.InterfaceC16571p
                public final Object invoke(Object obj, Object obj2) {
                    return InterfaceC2018i.a.m8618a((InterfaceC2018i) obj, (InterfaceC2018i.b) obj2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: bo.i$b */
    public interface b extends InterfaceC2018i {

        /* JADX INFO: renamed from: bo.i$b$a */
        public static final class a {
            /* JADX INFO: renamed from: a */
            public static <R> R m8620a(b bVar, R r10, InterfaceC16571p<? super R, ? super b, ? extends R> interfaceC16571p) {
                interfaceC16571p.getClass();
                return interfaceC16571p.invoke(r10, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: b */
            public static <E extends b> E m8621b(b bVar, c<E> cVar) {
                cVar.getClass();
                if (C15526s.m79938b(bVar.getKey(), cVar)) {
                    return bVar;
                }
                return null;
            }

            /* JADX INFO: renamed from: c */
            public static InterfaceC2018i m8622c(b bVar, c<?> cVar) {
                cVar.getClass();
                return C15526s.m79938b(bVar.getKey(), cVar) ? C2019j.f9277a : bVar;
            }

            /* JADX INFO: renamed from: d */
            public static InterfaceC2018i m8623d(b bVar, InterfaceC2018i interfaceC2018i) {
                interfaceC2018i.getClass();
                return a.m8619b(bVar, interfaceC2018i);
            }
        }

        @Override // bo.InterfaceC2018i
        /* JADX INFO: renamed from: c */
        InterfaceC2018i mo6501c(c<?> cVar);

        @Override // bo.InterfaceC2018i
        /* JADX INFO: renamed from: d */
        <R> R mo6502d(R r10, InterfaceC16571p<? super R, ? super b, ? extends R> interfaceC16571p);

        c<?> getKey();

        @Override // bo.InterfaceC2018i
        /* JADX INFO: renamed from: j */
        <E extends b> E mo6504j(c<E> cVar);
    }

    /* JADX INFO: renamed from: bo.i$c */
    public interface c<E extends b> {
    }

    /* JADX INFO: renamed from: c */
    InterfaceC2018i mo6501c(c<?> cVar);

    /* JADX INFO: renamed from: d */
    <R> R mo6502d(R r10, InterfaceC16571p<? super R, ? super b, ? extends R> interfaceC16571p);

    /* JADX INFO: renamed from: f1 */
    InterfaceC2018i mo6503f1(InterfaceC2018i interfaceC2018i);

    /* JADX INFO: renamed from: j */
    <E extends b> E mo6504j(c<E> cVar);
}
