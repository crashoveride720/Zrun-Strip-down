package p739xn;

import java.io.Serializable;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: xn.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C20237s<A, B, C> implements Serializable {

    /* JADX INFO: renamed from: a */
    public final A f100029a;

    /* JADX INFO: renamed from: b */
    public final B f100030b;

    /* JADX INFO: renamed from: c */
    public final C f100031c;

    public C20237s(A a10, B b10, C c10) {
        this.f100029a = a10;
        this.f100030b = b10;
        this.f100031c = c10;
    }

    /* JADX INFO: renamed from: a */
    public final A m95622a() {
        return this.f100029a;
    }

    /* JADX INFO: renamed from: b */
    public final B m95623b() {
        return this.f100030b;
    }

    /* JADX INFO: renamed from: c */
    public final C m95624c() {
        return this.f100031c;
    }

    /* JADX INFO: renamed from: d */
    public final A m95625d() {
        return this.f100029a;
    }

    /* JADX INFO: renamed from: e */
    public final B m95626e() {
        return this.f100030b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20237s)) {
            return false;
        }
        C20237s c20237s = (C20237s) obj;
        return C15526s.m79938b(this.f100029a, c20237s.f100029a) && C15526s.m79938b(this.f100030b, c20237s.f100030b) && C15526s.m79938b(this.f100031c, c20237s.f100031c);
    }

    /* JADX INFO: renamed from: f */
    public final C m95627f() {
        return this.f100031c;
    }

    public int hashCode() {
        A a10 = this.f100029a;
        int iHashCode = (a10 == null ? 0 : a10.hashCode()) * 31;
        B b10 = this.f100030b;
        int iHashCode2 = (iHashCode + (b10 == null ? 0 : b10.hashCode())) * 31;
        C c10 = this.f100031c;
        return iHashCode2 + (c10 != null ? c10.hashCode() : 0);
    }

    public String toString() {
        return "(" + this.f100029a + ", " + this.f100030b + ", " + this.f100031c + ')';
    }
}
