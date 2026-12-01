package np;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: np.g0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16592g0 {

    /* JADX INFO: renamed from: a */
    public final Map<String, AbstractC16597j> f86329a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final C16590f0 m83197a() {
        return new C16590f0(this.f86329a);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC16597j m83198b(String str, AbstractC16597j abstractC16597j) {
        str.getClass();
        abstractC16597j.getClass();
        return this.f86329a.put(str, abstractC16597j);
    }
}
