package p276d6;

/* JADX INFO: renamed from: d6.b */
/* JADX INFO: loaded from: classes.dex */
public class C13017b {

    /* JADX INFO: renamed from: a */
    public boolean f73482a;

    /* JADX INFO: renamed from: b */
    public boolean f73483b;

    /* JADX INFO: renamed from: c */
    public boolean f73484c;

    /* JADX INFO: renamed from: d */
    public boolean f73485d;

    public C13017b(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f73482a = z10;
        this.f73483b = z11;
        this.f73484c = z12;
        this.f73485d = z13;
    }

    /* JADX INFO: renamed from: a */
    public boolean m70156a() {
        return this.f73482a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m70157b() {
        return this.f73484c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m70158c() {
        return this.f73485d;
    }

    /* JADX INFO: renamed from: d */
    public boolean m70159d() {
        return this.f73483b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13017b)) {
            return false;
        }
        C13017b c13017b = (C13017b) obj;
        return this.f73482a == c13017b.f73482a && this.f73483b == c13017b.f73483b && this.f73484c == c13017b.f73484c && this.f73485d == c13017b.f73485d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        ?? r10 = this.f73482a;
        int i10 = r10;
        if (this.f73483b) {
            i10 = r10 + 16;
        }
        int i11 = i10;
        if (this.f73484c) {
            i11 = i10 + 256;
        }
        return this.f73485d ? i11 + 4096 : i11;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f73482a), Boolean.valueOf(this.f73483b), Boolean.valueOf(this.f73484c), Boolean.valueOf(this.f73485d));
    }
}
