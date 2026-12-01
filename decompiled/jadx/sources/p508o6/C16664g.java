package p508o6;

import kotlin.jvm.internal.C15526s;
import p490n6.InterfaceC16420n;

/* JADX INFO: renamed from: o6.g */
/* JADX INFO: loaded from: classes.dex */
public final class C16664g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16420n f86604a;

    /* JADX INFO: renamed from: b */
    public final boolean f86605b;

    public C16664g(InterfaceC16420n interfaceC16420n, boolean z10) {
        this.f86604a = interfaceC16420n;
        this.f86605b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC16420n m83501a() {
        return this.f86604a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m83502b() {
        return this.f86605b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16664g)) {
            return false;
        }
        C16664g c16664g = (C16664g) obj;
        return C15526s.m79938b(this.f86604a, c16664g.f86604a) && this.f86605b == c16664g.f86605b;
    }

    public int hashCode() {
        return (this.f86604a.hashCode() * 31) + Boolean.hashCode(this.f86605b);
    }

    public String toString() {
        return "DecodeResult(image=" + this.f86604a + ", isSampled=" + this.f86605b + ')';
    }
}
