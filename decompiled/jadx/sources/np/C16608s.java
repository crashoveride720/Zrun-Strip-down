package np;

import kp.AbstractC15557d;
import kp.C15554a;
import kp.C15564k;
import kp.InterfaceC15559f;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p508o6.C16666h;
import p739xn.C20221e0;

/* JADX INFO: renamed from: np.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C16608s implements InterfaceC14675b<AbstractC16597j> {

    /* JADX INFO: renamed from: a */
    public static final C16608s f86354a = new C16608s();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f86355b = C15564k.m80002d("kotlinx.serialization.json.JsonElement", AbstractC15557d.b.f83387a, new InterfaceC15559f[0], new InterfaceC16567l() { // from class: np.m
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C16608s.m83245b((C15554a) obj);
        }
    });

    /* JADX INFO: renamed from: b */
    public static C20221e0 m83245b(C15554a c15554a) {
        c15554a.getClass();
        C15554a.m79972b(c15554a, "JsonPrimitive", C16609t.m83258f(new InterfaceC16556a() { // from class: np.n
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16608s.m83246c();
            }
        }), null, false, 12, null);
        C15554a.m79972b(c15554a, "JsonNull", C16609t.m83258f(new InterfaceC16556a() { // from class: np.o
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16608s.m83247d();
            }
        }), null, false, 12, null);
        C15554a.m79972b(c15554a, "JsonLiteral", C16609t.m83258f(new InterfaceC16556a() { // from class: np.p
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16608s.m83248e();
            }
        }), null, false, 12, null);
        C15554a.m79972b(c15554a, "JsonObject", C16609t.m83258f(new InterfaceC16556a() { // from class: np.q
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16608s.m83249f();
            }
        }), null, false, 12, null);
        C15554a.m79972b(c15554a, "JsonArray", C16609t.m83258f(new InterfaceC16556a() { // from class: np.r
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16608s.m83250g();
            }
        }), null, false, 12, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC15559f m83246c() {
        return C16598j0.f86351a.getDescriptor();
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC15559f m83247d() {
        return C16586d0.f86304a.getDescriptor();
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC15559f m83248e() {
        return C16615z.f86360a.getDescriptor();
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC15559f m83249f() {
        return C16594h0.f86346a.getDescriptor();
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC15559f m83250g() {
        return C16587e.f86306a.getDescriptor();
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f86355b;
    }

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC16597j deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return C16609t.m83256d(interfaceC15834e).mo83219j();
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, AbstractC16597j abstractC16597j) {
        interfaceC15835f.getClass();
        abstractC16597j.getClass();
        C16609t.m83260h(interfaceC15835f);
        if (abstractC16597j instanceof AbstractC16596i0) {
            interfaceC15835f.mo80933q(C16598j0.f86351a, abstractC16597j);
            return;
        }
        if (abstractC16597j instanceof C16590f0) {
            interfaceC15835f.mo80933q(C16594h0.f86346a, abstractC16597j);
        } else if (abstractC16597j instanceof C16583c) {
            interfaceC15835f.mo80933q(C16587e.f86306a, abstractC16597j);
        } else {
            C16666h.m83504a();
        }
    }
}
