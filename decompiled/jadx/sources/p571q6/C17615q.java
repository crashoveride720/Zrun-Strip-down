package p571q6;

import kotlin.jvm.internal.C15526s;
import p508o6.EnumC16662f;
import p508o6.InterfaceC16686t;

/* JADX INFO: renamed from: q6.q */
/* JADX INFO: loaded from: classes.dex */
public final class C17615q implements InterfaceC17609k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16686t f90017a;

    /* JADX INFO: renamed from: b */
    public final String f90018b;

    /* JADX INFO: renamed from: c */
    public final EnumC16662f f90019c;

    public C17615q(InterfaceC16686t interfaceC16686t, String str, EnumC16662f enumC16662f) {
        this.f90017a = interfaceC16686t;
        this.f90018b = str;
        this.f90019c = enumC16662f;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC16662f m86023a() {
        return this.f90019c;
    }

    /* JADX INFO: renamed from: b */
    public final String m86024b() {
        return this.f90018b;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC16686t m86025c() {
        return this.f90017a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17615q)) {
            return false;
        }
        C17615q c17615q = (C17615q) obj;
        return C15526s.m79938b(this.f90017a, c17615q.f90017a) && C15526s.m79938b(this.f90018b, c17615q.f90018b) && this.f90019c == c17615q.f90019c;
    }

    public int hashCode() {
        int iHashCode = this.f90017a.hashCode() * 31;
        String str = this.f90018b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f90019c.hashCode();
    }

    public String toString() {
        return "SourceFetchResult(source=" + this.f90017a + ", mimeType=" + this.f90018b + ", dataSource=" + this.f90019c + ')';
    }
}
