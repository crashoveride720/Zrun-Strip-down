package p022b0;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p742y.C20295f1;
import p742y.C20303h1;
import p742y.C20351w;

/* JADX INFO: renamed from: b0.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1384k0 {

    /* JADX INFO: renamed from: a */
    public final Object f6382a = new Object();

    /* JADX INFO: renamed from: b */
    public final Map<String, InterfaceC1368g0> f6383b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final Set<InterfaceC1368g0> f6384c = new HashSet();

    /* JADX INFO: renamed from: a */
    public LinkedHashSet<InterfaceC1368g0> m7379a() {
        LinkedHashSet<InterfaceC1368g0> linkedHashSet;
        synchronized (this.f6382a) {
            linkedHashSet = new LinkedHashSet<>(this.f6383b.values());
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: b */
    public void m7380b(InterfaceC1359e0 interfaceC1359e0) throws C20295f1 {
        synchronized (this.f6382a) {
            try {
                for (String str : interfaceC1359e0.mo7263b()) {
                    C20303h1.m95784a("CameraRepository", "Added camera: " + str);
                    this.f6383b.put(str, interfaceC1359e0.mo7262a(str));
                }
            } catch (C20351w e10) {
                throw new C20295f1(e10);
            }
        }
    }
}
