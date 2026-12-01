package p290dp;

import no.InterfaceC16571p;

/* JADX INFO: renamed from: dp.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13178b {

    /* JADX INFO: renamed from: a */
    public static final C13185e0 f74277a = new C13185e0("CLOSED");

    /* JADX INFO: renamed from: b */
    public static final <N extends AbstractC13180c<N>> N m70819b(N n10) {
        while (true) {
            Object objM70833g = n10.m70833g();
            if (objM70833g == f74277a) {
                return n10;
            }
            AbstractC13180c abstractC13180c = (AbstractC13180c) objM70833g;
            if (abstractC13180c != null) {
                n10 = (N) abstractC13180c;
            } else if (n10.m70836m()) {
                return n10;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final <S extends AbstractC13179b0<S>> Object m70820c(S s10, long j10, InterfaceC16571p<? super Long, ? super S, ? extends S> interfaceC16571p) {
        while (true) {
            if (s10.f74279c >= j10 && !s10.mo70822k()) {
                return C13181c0.m70839a(s10);
            }
            Object objM70833g = s10.m70833g();
            if (objM70833g == f74277a) {
                return C13181c0.m70839a(f74277a);
            }
            S sInvoke = (S) ((AbstractC13180c) objM70833g);
            if (sInvoke == null) {
                sInvoke = interfaceC16571p.invoke(Long.valueOf(s10.f74279c + 1), s10);
                if (s10.m70838o(sInvoke)) {
                    if (s10.mo70822k()) {
                        s10.m70837n();
                    }
                }
            }
            s10 = (Object) sInvoke;
        }
    }
}
