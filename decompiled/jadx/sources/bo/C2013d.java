package bo;

import java.io.Serializable;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;

/* JADX INFO: renamed from: bo.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C2013d implements InterfaceC2018i, Serializable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2018i f9273a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2018i.b f9274b;

    public C2013d(InterfaceC2018i interfaceC2018i, InterfaceC2018i.b bVar) {
        interfaceC2018i.getClass();
        bVar.getClass();
        this.f9273a = interfaceC2018i;
        this.f9274b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public static String m8609a(String str, InterfaceC2018i.b bVar) {
        str.getClass();
        bVar.getClass();
        if (str.length() == 0) {
            return bVar.toString();
        }
        return str + ", " + bVar;
    }

    /* JADX INFO: renamed from: h */
    private final int m8610h() {
        int i10 = 2;
        C2013d c2013d = this;
        while (true) {
            InterfaceC2018i interfaceC2018i = c2013d.f9273a;
            c2013d = interfaceC2018i instanceof C2013d ? (C2013d) interfaceC2018i : null;
            if (c2013d == null) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8611b(InterfaceC2018i.b bVar) {
        return C15526s.m79938b(mo6504j(bVar.getKey()), bVar);
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: c */
    public InterfaceC2018i mo6501c(InterfaceC2018i.c<?> cVar) {
        cVar.getClass();
        InterfaceC2018i.b bVarMo6504j = this.f9274b.mo6504j(cVar);
        InterfaceC2018i interfaceC2018i = this.f9273a;
        if (bVarMo6504j != null) {
            return interfaceC2018i;
        }
        InterfaceC2018i interfaceC2018iMo6501c = interfaceC2018i.mo6501c(cVar);
        if (interfaceC2018iMo6501c == this.f9273a) {
            return this;
        }
        C2019j c2019j = C2019j.f9277a;
        InterfaceC2018i.b bVar = this.f9274b;
        return interfaceC2018iMo6501c == c2019j ? bVar : new C2013d(interfaceC2018iMo6501c, bVar);
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: d */
    public <R> R mo6502d(R r10, InterfaceC16571p<? super R, ? super InterfaceC2018i.b, ? extends R> interfaceC16571p) {
        interfaceC16571p.getClass();
        return interfaceC16571p.invoke((Object) this.f9273a.mo6502d(r10, interfaceC16571p), this.f9274b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2013d)) {
            return false;
        }
        C2013d c2013d = (C2013d) obj;
        return c2013d.m8610h() == m8610h() && c2013d.m8612f(this);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m8612f(C2013d c2013d) {
        while (m8611b(c2013d.f9274b)) {
            InterfaceC2018i interfaceC2018i = c2013d.f9273a;
            if (!(interfaceC2018i instanceof C2013d)) {
                interfaceC2018i.getClass();
                return m8611b((InterfaceC2018i.b) interfaceC2018i);
            }
            c2013d = (C2013d) interfaceC2018i;
        }
        return false;
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: f1 */
    public InterfaceC2018i mo6503f1(InterfaceC2018i interfaceC2018i) {
        return InterfaceC2018i.a.m8619b(this, interfaceC2018i);
    }

    public int hashCode() {
        return this.f9273a.hashCode() + this.f9274b.hashCode();
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: j */
    public <E extends InterfaceC2018i.b> E mo6504j(InterfaceC2018i.c<E> cVar) {
        cVar.getClass();
        C2013d c2013d = this;
        while (true) {
            E e10 = (E) c2013d.f9274b.mo6504j(cVar);
            if (e10 != null) {
                return e10;
            }
            InterfaceC2018i interfaceC2018i = c2013d.f9273a;
            if (!(interfaceC2018i instanceof C2013d)) {
                return (E) interfaceC2018i.mo6504j(cVar);
            }
            c2013d = (C2013d) interfaceC2018i;
        }
    }

    public String toString() {
        return "[" + ((String) mo6502d("", new InterfaceC16571p() { // from class: bo.c
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2013d.m8609a((String) obj, (InterfaceC2018i.b) obj2);
            }
        })) + ']';
    }
}
