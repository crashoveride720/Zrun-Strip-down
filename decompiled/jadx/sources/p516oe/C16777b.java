package p516oe;

import com.google.android.gms.common.api.C8623a;
import com.google.android.gms.common.api.C8623a.d;
import com.google.android.gms.common.internal.C8688j;

/* JADX INFO: renamed from: oe.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C16777b<O extends C8623a.d> {

    /* JADX INFO: renamed from: a */
    public final int f87086a;

    /* JADX INFO: renamed from: b */
    public final C8623a<O> f87087b;

    /* JADX INFO: renamed from: c */
    public final O f87088c;

    /* JADX INFO: renamed from: d */
    public final String f87089d;

    public C16777b(C8623a<O> c8623a, O o10, String str) {
        this.f87087b = c8623a;
        this.f87088c = o10;
        this.f87089d = str;
        this.f87086a = C8688j.m45786b(c8623a, o10, str);
    }

    /* JADX INFO: renamed from: a */
    public static <O extends C8623a.d> C16777b<O> m84004a(C8623a<O> c8623a, O o10, String str) {
        return new C16777b<>(c8623a, o10, str);
    }

    /* JADX INFO: renamed from: b */
    public final String m84005b() {
        return this.f87087b.m45602b();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C16777b)) {
            return false;
        }
        C16777b c16777b = (C16777b) obj;
        return C8688j.m45785a(this.f87087b, c16777b.f87087b) && C8688j.m45785a(this.f87088c, c16777b.f87088c) && C8688j.m45785a(this.f87089d, c16777b.f87089d);
    }

    public final int hashCode() {
        return this.f87086a;
    }
}
