package p045c7;

import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: c7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2139d implements InterfaceC2146k {

    /* JADX INFO: renamed from: c */
    public final C2144i f9771c;

    public C2139d(C2144i c2144i) {
        this.f9771c = c2144i;
    }

    @Override // p045c7.InterfaceC2146k
    /* JADX INFO: renamed from: a */
    public Object mo9126a(InterfaceC2014e<? super C2144i> interfaceC2014e) {
        return this.f9771c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2139d) && C15526s.m79938b(this.f9771c, ((C2139d) obj).f9771c);
    }

    public int hashCode() {
        return this.f9771c.hashCode();
    }

    public String toString() {
        return "RealSizeResolver(size=" + this.f9771c + ')';
    }
}
