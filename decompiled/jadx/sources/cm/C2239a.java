package cm;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C2239a {

    /* JADX INFO: renamed from: a */
    public final String f9996a;

    /* JADX INFO: renamed from: b */
    public final String f9997b;

    /* JADX INFO: renamed from: c */
    public final int f9998c;

    /* JADX INFO: renamed from: d */
    public boolean f9999d;

    public C2239a(String str, String str2, int i10, boolean z10) {
        str.getClass();
        str2.getClass();
        this.f9996a = str;
        this.f9997b = str2;
        this.f9998c = i10;
        this.f9999d = z10;
    }

    /* JADX INFO: renamed from: a */
    public final String m9354a() {
        return this.f9997b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9355b() {
        return this.f9999d;
    }

    /* JADX INFO: renamed from: c */
    public final String m9356c() {
        return this.f9996a;
    }

    /* JADX INFO: renamed from: d */
    public final int m9357d() {
        return this.f9998c;
    }

    /* JADX INFO: renamed from: e */
    public final void m9358e(boolean z10) {
        this.f9999d = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2239a)) {
            return false;
        }
        C2239a c2239a = (C2239a) obj;
        return C15526s.m79938b(this.f9996a, c2239a.f9996a) && C15526s.m79938b(this.f9997b, c2239a.f9997b) && this.f9998c == c2239a.f9998c && this.f9999d == c2239a.f9999d;
    }

    public int hashCode() {
        return (((((this.f9996a.hashCode() * 31) + this.f9997b.hashCode()) * 31) + Integer.hashCode(this.f9998c)) * 31) + Boolean.hashCode(this.f9999d);
    }

    public String toString() {
        return "AiDialModel(styleID=" + this.f9996a + ", path=" + this.f9997b + ", styleName=" + this.f9998c + ", selected=" + this.f9999d + ")";
    }

    public /* synthetic */ C2239a(String str, String str2, int i10, boolean z10, int i11, C15509j c15509j) {
        this(str, str2, i10, (i11 & 8) != 0 ? false : z10);
    }
}
