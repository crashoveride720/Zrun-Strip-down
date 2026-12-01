package p567q2;

import java.util.Objects;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C17572m {

    /* JADX INFO: renamed from: e */
    public static final C17572m f89561e = new b(0).m85776e();

    /* JADX INFO: renamed from: f */
    public static final String f89562f = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: g */
    public static final String f89563g = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: h */
    public static final String f89564h = C18643w0.m90449t0(2);

    /* JADX INFO: renamed from: i */
    public static final String f89565i = C18643w0.m90449t0(3);

    /* JADX INFO: renamed from: a */
    public final int f89566a;

    /* JADX INFO: renamed from: b */
    public final int f89567b;

    /* JADX INFO: renamed from: c */
    public final int f89568c;

    /* JADX INFO: renamed from: d */
    public final String f89569d;

    /* JADX INFO: renamed from: q2.m$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f89570a;

        /* JADX INFO: renamed from: b */
        public int f89571b;

        /* JADX INFO: renamed from: c */
        public int f89572c;

        /* JADX INFO: renamed from: d */
        public String f89573d;

        public b(int i10) {
            this.f89570a = i10;
        }

        /* JADX INFO: renamed from: e */
        public C17572m m85776e() {
            C18598a.m90012a(this.f89571b <= this.f89572c);
            return new C17572m(this);
        }

        /* JADX INFO: renamed from: f */
        public b m85777f(int i10) {
            this.f89572c = i10;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m85778g(int i10) {
            this.f89571b = i10;
            return this;
        }
    }

    public C17572m(b bVar) {
        this.f89566a = bVar.f89570a;
        this.f89567b = bVar.f89571b;
        this.f89568c = bVar.f89572c;
        this.f89569d = bVar.f89573d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17572m)) {
            return false;
        }
        C17572m c17572m = (C17572m) obj;
        return this.f89566a == c17572m.f89566a && this.f89567b == c17572m.f89567b && this.f89568c == c17572m.f89568c && Objects.equals(this.f89569d, c17572m.f89569d);
    }

    public int hashCode() {
        int i10 = (((((527 + this.f89566a) * 31) + this.f89567b) * 31) + this.f89568c) * 31;
        String str = this.f89569d;
        return i10 + (str == null ? 0 : str.hashCode());
    }
}
