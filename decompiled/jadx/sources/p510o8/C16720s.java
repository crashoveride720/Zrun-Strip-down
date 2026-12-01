package p510o8;

import java.util.HashMap;
import java.util.Map;
import p477m8.InterfaceC15924f;

/* JADX INFO: renamed from: o8.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C16720s {

    /* JADX INFO: renamed from: a */
    public final Map<InterfaceC15924f, C16713l<?>> f86872a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Map<InterfaceC15924f, C16713l<?>> f86873b = new HashMap();

    /* JADX INFO: renamed from: a */
    public C16713l<?> m83721a(InterfaceC15924f interfaceC15924f, boolean z10) {
        return m83722b(z10).get(interfaceC15924f);
    }

    /* JADX INFO: renamed from: b */
    public final Map<InterfaceC15924f, C16713l<?>> m83722b(boolean z10) {
        return z10 ? this.f86873b : this.f86872a;
    }

    /* JADX INFO: renamed from: c */
    public void m83723c(InterfaceC15924f interfaceC15924f, C16713l<?> c16713l) {
        m83722b(c16713l.m83692p()).put(interfaceC15924f, c16713l);
    }

    /* JADX INFO: renamed from: d */
    public void m83724d(InterfaceC15924f interfaceC15924f, C16713l<?> c16713l) {
        Map<InterfaceC15924f, C16713l<?>> mapM83722b = m83722b(c16713l.m83692p());
        if (c16713l.equals(mapM83722b.get(interfaceC15924f))) {
            mapM83722b.remove(interfaceC15924f);
        }
    }
}
