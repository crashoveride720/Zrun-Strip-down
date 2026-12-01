package cm;

/* JADX INFO: renamed from: cm.b0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2243b0 {

    /* JADX INFO: renamed from: a */
    public final EnumC2246c0 f10024a;

    /* JADX INFO: renamed from: b */
    public final int f10025b;

    /* JADX INFO: renamed from: c */
    public final int f10026c;

    /* JADX INFO: renamed from: d */
    public final int f10027d;

    public C2243b0(EnumC2246c0 enumC2246c0, int i10, int i11, int i12) {
        enumC2246c0.getClass();
        this.f10024a = enumC2246c0;
        this.f10025b = i10;
        this.f10026c = i11;
        this.f10027d = i12;
    }

    /* JADX INFO: renamed from: a */
    public final int m9366a() {
        return this.f10027d;
    }

    /* JADX INFO: renamed from: b */
    public final int m9367b() {
        return this.f10025b;
    }

    /* JADX INFO: renamed from: c */
    public final int m9368c() {
        return this.f10026c;
    }

    /* JADX INFO: renamed from: d */
    public final EnumC2246c0 m9369d() {
        return this.f10024a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2243b0)) {
            return false;
        }
        C2243b0 c2243b0 = (C2243b0) obj;
        return this.f10024a == c2243b0.f10024a && this.f10025b == c2243b0.f10025b && this.f10026c == c2243b0.f10026c && this.f10027d == c2243b0.f10027d;
    }

    public int hashCode() {
        return (((((this.f10024a.hashCode() * 31) + Integer.hashCode(this.f10025b)) * 31) + Integer.hashCode(this.f10026c)) * 31) + Integer.hashCode(this.f10027d);
    }

    public String toString() {
        return "FunctionCardModel(type=" + this.f10024a + ", icon=" + this.f10025b + ", title=" + this.f10026c + ", background=" + this.f10027d + ")";
    }
}
