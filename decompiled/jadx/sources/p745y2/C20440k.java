package p745y2;

import androidx.media3.common.C1072a;
import p631t2.C18598a;

/* JADX INFO: renamed from: y2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C20440k {

    /* JADX INFO: renamed from: a */
    public final String f100708a;

    /* JADX INFO: renamed from: b */
    public final C1072a f100709b;

    /* JADX INFO: renamed from: c */
    public final C1072a f100710c;

    /* JADX INFO: renamed from: d */
    public final int f100711d;

    /* JADX INFO: renamed from: e */
    public final int f100712e;

    public C20440k(String str, C1072a c1072a, C1072a c1072a2, int i10, int i11) {
        C18598a.m90012a(i10 == 0 || i11 == 0);
        this.f100708a = C18598a.m90015d(str);
        this.f100709b = (C1072a) C18598a.m90016e(c1072a);
        this.f100710c = (C1072a) C18598a.m90016e(c1072a2);
        this.f100711d = i10;
        this.f100712e = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20440k.class == obj.getClass()) {
            C20440k c20440k = (C20440k) obj;
            if (this.f100711d == c20440k.f100711d && this.f100712e == c20440k.f100712e && this.f100708a.equals(c20440k.f100708a) && this.f100709b.equals(c20440k.f100709b) && this.f100710c.equals(c20440k.f100710c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f100711d) * 31) + this.f100712e) * 31) + this.f100708a.hashCode()) * 31) + this.f100709b.hashCode()) * 31) + this.f100710c.hashCode();
    }
}
