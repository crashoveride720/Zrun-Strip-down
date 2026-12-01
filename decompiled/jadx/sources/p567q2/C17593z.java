package p567q2;

import androidx.media3.common.C1072a;
import java.util.Arrays;
import java.util.List;
import ng.C16477h;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.z */
/* JADX INFO: loaded from: classes.dex */
public final class C17593z {

    /* JADX INFO: renamed from: a */
    public final a[] f89976a;

    /* JADX INFO: renamed from: b */
    public final long f89977b;

    /* JADX INFO: renamed from: q2.z$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        default void mo660a(C17592y.b bVar) {
        }

        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        default C1072a getWrappedMetadataFormat() {
            return null;
        }
    }

    public C17593z(List<? extends a> list) {
        this((a[]) list.toArray(new a[0]));
    }

    /* JADX INFO: renamed from: a */
    public C17593z m85983a(a... aVarArr) {
        return aVarArr.length == 0 ? this : new C17593z(this.f89977b, (a[]) C18643w0.m90379O0(this.f89976a, aVarArr));
    }

    /* JADX INFO: renamed from: b */
    public C17593z m85984b(C17593z c17593z) {
        return c17593z == null ? this : m85983a(c17593z.f89976a);
    }

    /* JADX INFO: renamed from: c */
    public C17593z m85985c(long j10) {
        return this.f89977b == j10 ? this : new C17593z(j10, this.f89976a);
    }

    /* JADX INFO: renamed from: d */
    public a m85986d(int i10) {
        return this.f89976a[i10];
    }

    /* JADX INFO: renamed from: e */
    public int m85987e() {
        return this.f89976a.length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C17593z.class == obj.getClass()) {
            C17593z c17593z = (C17593z) obj;
            if (Arrays.equals(this.f89976a, c17593z.f89976a) && this.f89977b == c17593z.f89977b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f89976a) * 31) + C16477h.m82799c(this.f89977b);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("entries=");
        sb2.append(Arrays.toString(this.f89976a));
        if (this.f89977b == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f89977b;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public C17593z(long j10, a... aVarArr) {
        this.f89977b = j10;
        this.f89976a = aVarArr;
    }

    public C17593z(a... aVarArr) {
        this(-9223372036854775807L, aVarArr);
    }

    public C17593z(long j10, List<? extends a> list) {
        this(j10, (a[]) list.toArray(new a[0]));
    }
}
