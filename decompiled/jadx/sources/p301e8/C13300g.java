package p301e8;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.g */
/* JADX INFO: loaded from: classes.dex */
public final class C13300g {

    /* JADX INFO: renamed from: a */
    public final String f74937a;

    /* JADX INFO: renamed from: b */
    public final String f74938b;

    public /* synthetic */ C13300g(String str, String str2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "cn" : str, (i10 & 2) != 0 ? "en" : str2);
    }

    /* JADX INFO: renamed from: a */
    public final String m71568a() {
        return this.f74937a;
    }

    /* JADX INFO: renamed from: b */
    public final String m71569b() {
        return this.f74938b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13300g)) {
            return false;
        }
        C13300g c13300g = (C13300g) obj;
        return C15526s.m79938b(this.f74937a, c13300g.f74937a) && C15526s.m79938b(this.f74938b, c13300g.f74938b);
    }

    public int hashCode() {
        return (this.f74937a.hashCode() * 31) + this.f74938b.hashCode();
    }

    public String toString() {
        return "SimultaneousInterpretationStreamtrans(from=" + this.f74937a + ", to=" + this.f74938b + ')';
    }

    public C13300g(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f74937a = str;
        this.f74938b = str2;
    }
}
