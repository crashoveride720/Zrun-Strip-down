package p362h6;

/* JADX INFO: renamed from: h6.g */
/* JADX INFO: loaded from: classes.dex */
public class C14161g {

    /* JADX INFO: renamed from: a */
    public final String f78200a;

    /* JADX INFO: renamed from: b */
    public final int f78201b;

    public C14161g(String str, int i10) {
        this.f78200a = str;
        this.f78201b = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14161g)) {
            return false;
        }
        C14161g c14161g = (C14161g) obj;
        if (this.f78201b != c14161g.f78201b) {
            return false;
        }
        return this.f78200a.equals(c14161g.f78200a);
    }

    public int hashCode() {
        return (this.f78200a.hashCode() * 31) + this.f78201b;
    }
}
