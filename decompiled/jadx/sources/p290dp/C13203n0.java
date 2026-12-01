package p290dp;

import bo.InterfaceC2018i;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: dp.n0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C13203n0 implements InterfaceC2018i.c<C13201m0<?>> {

    /* JADX INFO: renamed from: a */
    public final ThreadLocal<?> f74314a;

    public C13203n0(ThreadLocal<?> threadLocal) {
        this.f74314a = threadLocal;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13203n0) && C15526s.m79938b(this.f74314a, ((C13203n0) obj).f74314a);
    }

    public int hashCode() {
        return this.f74314a.hashCode();
    }

    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f74314a + ')';
    }
}
