package mp;

import java.lang.ref.SoftReference;
import no.InterfaceC16556a;

/* JADX INFO: renamed from: mp.n1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16314n1<T> {

    /* JADX INFO: renamed from: a */
    public volatile SoftReference<T> f85523a = new SoftReference<>(null);

    /* JADX INFO: renamed from: a */
    public final synchronized T m82356a(InterfaceC16556a<? extends T> interfaceC16556a) {
        interfaceC16556a.getClass();
        T t10 = this.f85523a.get();
        if (t10 != null) {
            return t10;
        }
        T tInvoke = interfaceC16556a.invoke();
        this.f85523a = new SoftReference<>(tInvoke);
        return tInvoke;
    }
}
