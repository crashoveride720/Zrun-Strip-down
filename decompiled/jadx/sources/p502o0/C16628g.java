package p502o0;

import java.util.UUID;
import p022b0.C1425u1;
import p022b0.C1445z1;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1362e3;
import p022b0.InterfaceC1421t1;
import p318f0.InterfaceC13467m;
import retrofit2.C18113c0;

/* JADX INFO: renamed from: o0.g */
/* JADX INFO: loaded from: classes.dex */
public class C16628g implements InterfaceC1357d3.a<C16627f, C16629h, C16628g> {

    /* JADX INFO: renamed from: a */
    public final C1425u1 f86459a;

    public C16628g(C1425u1 c1425u1) {
        this.f86459a = c1425u1;
        Class cls = (Class) c1425u1.mo7353h(InterfaceC13467m.f75434G, null);
        if (cls != null && !cls.equals(C16627f.class)) {
            C18113c0.m88308a("Invalid target class configuration for ", this, ": ", cls);
            throw null;
        }
        m83375d(InterfaceC1362e3.b.STREAM_SHARING);
        m83376e(C16627f.class);
    }

    @Override // p742y.InterfaceC20290e0
    /* JADX INFO: renamed from: a */
    public InterfaceC1421t1 mo3049a() {
        return this.f86459a;
    }

    @Override // p022b0.InterfaceC1357d3.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C16629h mo3050b() {
        return new C16629h(C1445z1.m7646a0(this.f86459a));
    }

    /* JADX INFO: renamed from: d */
    public C16628g m83375d(InterfaceC1362e3.b bVar) {
        mo3049a().mo7586v(InterfaceC1357d3.f6276B, bVar);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C16628g m83376e(Class<C16627f> cls) {
        mo3049a().mo7586v(InterfaceC13467m.f75434G, cls);
        if (mo3049a().mo7353h(InterfaceC13467m.f75433F, null) == null) {
            m83377f(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C16628g m83377f(String str) {
        mo3049a().mo7586v(InterfaceC13467m.f75433F, str);
        return this;
    }

    public C16628g() {
        this(C1425u1.m7593b0());
    }
}
