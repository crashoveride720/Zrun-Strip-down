package np;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: np.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C16585d {

    /* JADX INFO: renamed from: a */
    public final List<AbstractC16597j> f86303a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final boolean m83176a(AbstractC16597j abstractC16597j) {
        abstractC16597j.getClass();
        this.f86303a.add(abstractC16597j);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final C16583c m83177b() {
        return new C16583c(this.f86303a);
    }
}
