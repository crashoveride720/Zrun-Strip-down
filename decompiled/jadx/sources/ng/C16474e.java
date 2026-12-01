package ng;

import java.io.Serializable;
import java.util.Arrays;
import okhttp3.HttpUrl;
import p416jg.C14892o;

/* JADX INFO: renamed from: ng.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C16474e implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final C16474e f85945d = new C16474e(new int[0]);

    /* JADX INFO: renamed from: a */
    public final int[] f85946a;

    /* JADX INFO: renamed from: b */
    public final transient int f85947b;

    /* JADX INFO: renamed from: c */
    public final int f85948c;

    public C16474e(int[] iArr, int i10, int i11) {
        this.f85946a = iArr;
        this.f85947b = i10;
        this.f85948c = i11;
    }

    /* JADX INFO: renamed from: a */
    public static C16474e m82773a(int[] iArr) {
        return iArr.length == 0 ? f85945d : new C16474e(Arrays.copyOf(iArr, iArr.length));
    }

    /* JADX INFO: renamed from: e */
    public static C16474e m82774e() {
        return f85945d;
    }

    /* JADX INFO: renamed from: b */
    public int m82775b(int i10) {
        C14892o.m77292j(i10, m82777d());
        return this.f85946a[this.f85947b + i10];
    }

    /* JADX INFO: renamed from: c */
    public boolean m82776c() {
        return this.f85948c == this.f85947b;
    }

    /* JADX INFO: renamed from: d */
    public int m82777d() {
        return this.f85948c - this.f85947b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C16474e)) {
            return false;
        }
        C16474e c16474e = (C16474e) obj;
        if (m82777d() != c16474e.m82777d()) {
            return false;
        }
        for (int i10 = 0; i10 < m82777d(); i10++) {
            if (m82775b(i10) != c16474e.m82775b(i10)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iM82787j = 1;
        for (int i10 = this.f85947b; i10 < this.f85948c; i10++) {
            iM82787j = (iM82787j * 31) + C16475f.m82787j(this.f85946a[i10]);
        }
        return iM82787j;
    }

    public String toString() {
        if (m82776c()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder(m82777d() * 5);
        sb2.append('[');
        sb2.append(this.f85946a[this.f85947b]);
        int i10 = this.f85947b;
        while (true) {
            i10++;
            if (i10 >= this.f85948c) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.f85946a[i10]);
        }
    }

    public C16474e(int[] iArr) {
        this(iArr, 0, iArr.length);
    }
}
