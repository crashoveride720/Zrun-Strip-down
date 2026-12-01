package bo;

/* JADX INFO: renamed from: bo.f */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC2015f extends InterfaceC2018i.b {

    /* JADX INFO: renamed from: h1 */
    public static final b f9275h1 = b.f9276a;

    /* JADX INFO: renamed from: bo.f$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static <E extends InterfaceC2018i.b> E m8615a(InterfaceC2015f interfaceC2015f, InterfaceC2018i.c<E> cVar) {
            E e10;
            cVar.getClass();
            if (!(cVar instanceof AbstractC2011b)) {
                if (InterfaceC2015f.f9275h1 != cVar) {
                    return null;
                }
                interfaceC2015f.getClass();
                return interfaceC2015f;
            }
            AbstractC2011b abstractC2011b = (AbstractC2011b) cVar;
            if (!abstractC2011b.m8607a(interfaceC2015f.getKey()) || (e10 = (E) abstractC2011b.m8608b(interfaceC2015f)) == null) {
                return null;
            }
            return e10;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC2018i m8616b(InterfaceC2015f interfaceC2015f, InterfaceC2018i.c<?> cVar) {
            cVar.getClass();
            if (!(cVar instanceof AbstractC2011b)) {
                return InterfaceC2015f.f9275h1 == cVar ? C2019j.f9277a : interfaceC2015f;
            }
            AbstractC2011b abstractC2011b = (AbstractC2011b) cVar;
            return (!abstractC2011b.m8607a(interfaceC2015f.getKey()) || abstractC2011b.m8608b(interfaceC2015f) == null) ? interfaceC2015f : C2019j.f9277a;
        }
    }

    /* JADX INFO: renamed from: bo.f$b */
    public static final class b implements InterfaceC2018i.c<InterfaceC2015f> {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ b f9276a = new b();
    }

    /* JADX INFO: renamed from: E0 */
    void mo8613E0(InterfaceC2014e<?> interfaceC2014e);

    /* JADX INFO: renamed from: J0 */
    <T> InterfaceC2014e<T> mo8614J0(InterfaceC2014e<? super T> interfaceC2014e);
}
