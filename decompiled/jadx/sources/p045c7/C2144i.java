package p045c7;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: c7.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2144i {

    /* JADX INFO: renamed from: c */
    public static final a f9783c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final C2144i f9784d;

    /* JADX INFO: renamed from: a */
    public final InterfaceC2136a f9785a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2136a f9786b;

    static {
        InterfaceC2136a.b bVar = InterfaceC2136a.b.f9766a;
        f9784d = new C2144i(bVar, bVar);
    }

    public C2144i(InterfaceC2136a interfaceC2136a, InterfaceC2136a interfaceC2136a2) {
        this.f9785a = interfaceC2136a;
        this.f9786b = interfaceC2136a2;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC2136a m9130a() {
        return this.f9785a;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2136a m9131b() {
        return this.f9786b;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC2136a m9132c() {
        return this.f9786b;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC2136a m9133d() {
        return this.f9785a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2144i)) {
            return false;
        }
        C2144i c2144i = (C2144i) obj;
        return C15526s.m79938b(this.f9785a, c2144i.f9785a) && C15526s.m79938b(this.f9786b, c2144i.f9786b);
    }

    public int hashCode() {
        return (this.f9785a.hashCode() * 31) + this.f9786b.hashCode();
    }

    public String toString() {
        return "Size(width=" + this.f9785a + ", height=" + this.f9786b + ')';
    }

    /* JADX INFO: renamed from: c7.i$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
