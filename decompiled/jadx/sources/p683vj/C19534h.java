package p683vj;

import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: vj.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C19534h {

    /* JADX INFO: renamed from: a */
    public final C19531e f98024a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16556a<C20221e0> f98025b;

    public C19534h(C19531e c19531e, InterfaceC16556a<C20221e0> interfaceC16556a) {
        c19531e.getClass();
        interfaceC16556a.getClass();
        this.f98024a = c19531e;
        this.f98025b = interfaceC16556a;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC16556a<C20221e0> m93754a() {
        return this.f98025b;
    }

    public boolean equals(Object obj) {
        return obj instanceof C19534h ? C15526s.m79938b(((C19534h) obj).f98024a, this.f98024a) : super.equals(obj);
    }

    public int hashCode() {
        return this.f98024a.hashCode() + 1;
    }
}
