package p720x4;

import java.util.Objects;
import p567q2.C17549a0;
import p631t2.C18598a;

/* JADX INFO: renamed from: x4.p2 */
/* JADX INFO: loaded from: classes.dex */
public final class C20010p2 {

    /* JADX INFO: renamed from: a */
    public final int f99310a;

    /* JADX INFO: renamed from: b */
    public final String f99311b;

    /* JADX INFO: renamed from: c */
    public final String f99312c;

    /* JADX INFO: renamed from: d */
    public final int f99313d;

    public C20010p2(int i10, String str, String str2, int i11) {
        this.f99310a = i10;
        this.f99311b = str;
        this.f99312c = str2;
        this.f99313d = i11;
    }

    /* JADX INFO: renamed from: a */
    public b m94979a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20010p2)) {
            return false;
        }
        C20010p2 c20010p2 = (C20010p2) obj;
        return this.f99310a == c20010p2.f99310a && Objects.equals(this.f99311b, c20010p2.f99311b) && Objects.equals(this.f99312c, c20010p2.f99312c) && this.f99313d == c20010p2.f99313d;
    }

    public int hashCode() {
        int i10 = this.f99310a * 31;
        String str = this.f99311b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f99312c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f99313d;
    }

    public String toString() {
        return "TransformationRequest{outputHeight=" + this.f99310a + ", audioMimeType='" + this.f99311b + "', videoMimeType='" + this.f99312c + "', hdrMode=" + this.f99313d + '}';
    }

    /* JADX INFO: renamed from: x4.p2$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f99314a;

        /* JADX INFO: renamed from: b */
        public String f99315b;

        /* JADX INFO: renamed from: c */
        public String f99316c;

        /* JADX INFO: renamed from: d */
        public int f99317d;

        public b(C20010p2 c20010p2) {
            this.f99314a = c20010p2.f99310a;
            this.f99315b = c20010p2.f99311b;
            this.f99316c = c20010p2.f99312c;
            this.f99317d = c20010p2.f99313d;
        }

        /* JADX INFO: renamed from: a */
        public C20010p2 m94980a() {
            return new C20010p2(this.f99314a, this.f99315b, this.f99316c, this.f99317d);
        }

        /* JADX INFO: renamed from: b */
        public b m94981b(String str) {
            String strM85627p = C17549a0.m85627p(str);
            C18598a.m90013b(strM85627p == null || C17549a0.m85623l(strM85627p), "Not an audio MIME type: " + strM85627p);
            this.f99315b = strM85627p;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m94982c(int i10) {
            this.f99317d = i10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m94983d(int i10) {
            this.f99314a = i10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m94984e(String str) {
            String strM85627p = C17549a0.m85627p(str);
            C18598a.m90013b(strM85627p == null || C17549a0.m85626o(strM85627p), "Not a video MIME type: " + strM85627p);
            this.f99316c = strM85627p;
            return this;
        }

        public b() {
            this.f99314a = -1;
        }
    }
}
