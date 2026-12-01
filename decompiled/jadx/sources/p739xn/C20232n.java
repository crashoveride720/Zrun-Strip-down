package p739xn;

import java.io.Serializable;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: xn.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C20232n<A, B> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final A f100016a;

    /* JADX INFO: renamed from: b */
    public final B f100017b;

    public C20232n(A a10, B b10) {
        this.f100016a = a10;
        this.f100017b = b10;
    }

    /* JADX INFO: renamed from: a */
    public final A m95606a() {
        return this.f100016a;
    }

    /* JADX INFO: renamed from: b */
    public final B m95607b() {
        return this.f100017b;
    }

    /* JADX INFO: renamed from: c */
    public final A m95608c() {
        return this.f100016a;
    }

    /* JADX INFO: renamed from: d */
    public final B m95609d() {
        return this.f100017b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20232n)) {
            return false;
        }
        C20232n c20232n = (C20232n) obj;
        return C15526s.m79938b(this.f100016a, c20232n.f100016a) && C15526s.m79938b(this.f100017b, c20232n.f100017b);
    }

    public int hashCode() {
        A a10 = this.f100016a;
        int iHashCode = (a10 == null ? 0 : a10.hashCode()) * 31;
        B b10 = this.f100017b;
        return iHashCode + (b10 != null ? b10.hashCode() : 0);
    }

    public String toString() {
        return "(" + this.f100016a + ", " + this.f100017b + ')';
    }
}
