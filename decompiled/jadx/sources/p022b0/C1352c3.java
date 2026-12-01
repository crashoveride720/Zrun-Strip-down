package p022b0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p742y.C20303h1;

/* JADX INFO: renamed from: b0.c3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1352c3 {

    /* JADX INFO: renamed from: a */
    public final String f6262a;

    /* JADX INFO: renamed from: b */
    public final Map<String, b> f6263b = new LinkedHashMap();

    /* JADX INFO: renamed from: b0.c3$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo7183a(b bVar);
    }

    /* JADX INFO: renamed from: b0.c3$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C1398n2 f6264a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC1357d3<?> f6265b;

        /* JADX INFO: renamed from: c */
        public final AbstractC1418s2 f6266c;

        /* JADX INFO: renamed from: d */
        public final List<InterfaceC1362e3.b> f6267d;

        /* JADX INFO: renamed from: e */
        public boolean f6268e = false;

        /* JADX INFO: renamed from: f */
        public boolean f6269f = false;

        public b(C1398n2 c1398n2, InterfaceC1357d3<?> interfaceC1357d3, AbstractC1418s2 abstractC1418s2, List<InterfaceC1362e3.b> list) {
            this.f6264a = c1398n2;
            this.f6265b = interfaceC1357d3;
            this.f6266c = abstractC1418s2;
            this.f6267d = list;
        }

        /* JADX INFO: renamed from: a */
        public boolean m7234a() {
            return this.f6269f;
        }

        /* JADX INFO: renamed from: b */
        public boolean m7235b() {
            return this.f6268e;
        }

        /* JADX INFO: renamed from: c */
        public List<InterfaceC1362e3.b> m7236c() {
            return this.f6267d;
        }

        /* JADX INFO: renamed from: d */
        public C1398n2 m7237d() {
            return this.f6264a;
        }

        /* JADX INFO: renamed from: e */
        public AbstractC1418s2 m7238e() {
            return this.f6266c;
        }

        /* JADX INFO: renamed from: f */
        public InterfaceC1357d3<?> m7239f() {
            return this.f6265b;
        }

        /* JADX INFO: renamed from: g */
        public void m7240g(boolean z10) {
            this.f6269f = z10;
        }

        /* JADX INFO: renamed from: h */
        public void m7241h(boolean z10) {
            this.f6268e = z10;
        }

        public String toString() {
            return "UseCaseAttachInfo{mSessionConfig=" + this.f6264a + ", mUseCaseConfig=" + this.f6265b + ", mStreamSpec=" + this.f6266c + ", mCaptureTypes=" + this.f6267d + ", mAttached=" + this.f6268e + ", mActive=" + this.f6269f + '}';
        }
    }

    public C1352c3(String str) {
        this.f6262a = str;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m7213a(b bVar) {
        return bVar.m7234a() && bVar.m7235b();
    }

    /* JADX INFO: renamed from: e */
    public C1398n2.h m7217e() {
        C1398n2.h hVar = new C1398n2.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f6263b.entrySet()) {
            b value = entry.getValue();
            if (value.m7234a() && value.m7235b()) {
                String key = entry.getKey();
                hVar.m7478b(value.m7237d());
                arrayList.add(key);
            }
        }
        C20303h1.m95784a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f6262a);
        return hVar;
    }

    /* JADX INFO: renamed from: f */
    public Collection<C1398n2> m7218f() {
        return Collections.unmodifiableCollection(m7224l(new a() { // from class: b0.b3
            @Override // p022b0.C1352c3.a
            /* JADX INFO: renamed from: a */
            public final boolean mo7183a(C1352c3.b bVar) {
                return C1352c3.m7213a(bVar);
            }
        }));
    }

    /* JADX INFO: renamed from: g */
    public C1398n2.h m7219g() {
        C1398n2.h hVar = new C1398n2.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f6263b.entrySet()) {
            b value = entry.getValue();
            if (value.m7235b()) {
                hVar.m7478b(value.m7237d());
                arrayList.add(entry.getKey());
            }
        }
        C20303h1.m95784a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f6262a);
        return hVar;
    }

    /* JADX INFO: renamed from: h */
    public Collection<C1398n2> m7220h() {
        return Collections.unmodifiableCollection(m7224l(new a() { // from class: b0.z2
            @Override // p022b0.C1352c3.a
            /* JADX INFO: renamed from: a */
            public final boolean mo7183a(C1352c3.b bVar) {
                return bVar.m7235b();
            }
        }));
    }

    /* JADX INFO: renamed from: i */
    public Collection<InterfaceC1357d3<?>> m7221i() {
        return Collections.unmodifiableCollection(m7225m(new a() { // from class: b0.a3
            @Override // p022b0.C1352c3.a
            /* JADX INFO: renamed from: a */
            public final boolean mo7183a(C1352c3.b bVar) {
                return bVar.m7235b();
            }
        }));
    }

    /* JADX INFO: renamed from: j */
    public Collection<b> m7222j() {
        return Collections.unmodifiableCollection(m7226n(new a() { // from class: b0.y2
            @Override // p022b0.C1352c3.a
            /* JADX INFO: renamed from: a */
            public final boolean mo7183a(C1352c3.b bVar) {
                return bVar.m7235b();
            }
        }));
    }

    /* JADX INFO: renamed from: k */
    public final b m7223k(String str, C1398n2 c1398n2, InterfaceC1357d3<?> interfaceC1357d3, AbstractC1418s2 abstractC1418s2, List<InterfaceC1362e3.b> list) {
        b bVar = this.f6263b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(c1398n2, interfaceC1357d3, abstractC1418s2, list);
        this.f6263b.put(str, bVar2);
        return bVar2;
    }

    /* JADX INFO: renamed from: l */
    public final Collection<C1398n2> m7224l(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f6263b.entrySet()) {
            if (aVar == null || aVar.mo7183a(entry.getValue())) {
                arrayList.add(entry.getValue().m7237d());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public final Collection<InterfaceC1357d3<?>> m7225m(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f6263b.entrySet()) {
            if (aVar == null || aVar.mo7183a(entry.getValue())) {
                arrayList.add(entry.getValue().m7239f());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public final Collection<b> m7226n(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f6263b.entrySet()) {
            if (aVar == null || aVar.mo7183a(entry.getValue())) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public boolean m7227o(String str) {
        if (this.f6263b.containsKey(str)) {
            return this.f6263b.get(str).m7235b();
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public void m7228p(String str) {
        this.f6263b.remove(str);
    }

    /* JADX INFO: renamed from: q */
    public void m7229q(String str, C1398n2 c1398n2, InterfaceC1357d3<?> interfaceC1357d3, AbstractC1418s2 abstractC1418s2, List<InterfaceC1362e3.b> list) {
        m7223k(str, c1398n2, interfaceC1357d3, abstractC1418s2, list).m7240g(true);
    }

    /* JADX INFO: renamed from: r */
    public void m7230r(String str, C1398n2 c1398n2, InterfaceC1357d3<?> interfaceC1357d3, AbstractC1418s2 abstractC1418s2, List<InterfaceC1362e3.b> list) {
        m7223k(str, c1398n2, interfaceC1357d3, abstractC1418s2, list).m7241h(true);
        m7233u(str, c1398n2, interfaceC1357d3, abstractC1418s2, list);
    }

    /* JADX INFO: renamed from: s */
    public void m7231s(String str) {
        if (this.f6263b.containsKey(str)) {
            b bVar = this.f6263b.get(str);
            bVar.m7241h(false);
            if (bVar.m7234a()) {
                return;
            }
            this.f6263b.remove(str);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m7232t(String str) {
        if (this.f6263b.containsKey(str)) {
            b bVar = this.f6263b.get(str);
            bVar.m7240g(false);
            if (bVar.m7235b()) {
                return;
            }
            this.f6263b.remove(str);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m7233u(String str, C1398n2 c1398n2, InterfaceC1357d3<?> interfaceC1357d3, AbstractC1418s2 abstractC1418s2, List<InterfaceC1362e3.b> list) {
        if (this.f6263b.containsKey(str)) {
            b bVar = new b(c1398n2, interfaceC1357d3, abstractC1418s2, list);
            b bVar2 = this.f6263b.get(str);
            bVar.m7241h(bVar2.m7235b());
            bVar.m7240g(bVar2.m7234a());
            this.f6263b.put(str, bVar);
        }
    }
}
