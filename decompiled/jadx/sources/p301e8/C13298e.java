package p301e8;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13298e {

    /* JADX INFO: renamed from: a */
    public final C13300g f74934a;

    /* JADX INFO: renamed from: b */
    public final C13297d f74935b;

    /* JADX INFO: renamed from: c */
    public final C13301h f74936c;

    public /* synthetic */ C13298e(C13300g c13300g, C13297d c13297d, C13301h c13301h, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? new C13300g(null, null, 3, null) : c13300g, (i10 & 2) != 0 ? new C13297d(null, null, null, null, null, null, null, 127, null) : c13297d, (i10 & 4) != 0 ? new C13301h(null, null, 3, null) : c13301h);
    }

    /* JADX INFO: renamed from: a */
    public final C13300g m71567a() {
        return this.f74934a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13298e)) {
            return false;
        }
        C13298e c13298e = (C13298e) obj;
        return C15526s.m79938b(this.f74934a, c13298e.f74934a) && C15526s.m79938b(this.f74935b, c13298e.f74935b) && C15526s.m79938b(this.f74936c, c13298e.f74936c);
    }

    public int hashCode() {
        C13300g c13300g = this.f74934a;
        int iHashCode = (c13300g == null ? 0 : c13300g.hashCode()) * 31;
        C13297d c13297d = this.f74935b;
        int iHashCode2 = (iHashCode + (c13297d == null ? 0 : c13297d.hashCode())) * 31;
        C13301h c13301h = this.f74936c;
        return iHashCode2 + (c13301h != null ? c13301h.hashCode() : 0);
    }

    public String toString() {
        return "SimultaneousInterpretationParameter(streamtrans=" + this.f74934a + ", ist=" + this.f74935b + ", tts=" + this.f74936c + ')';
    }

    public C13298e(C13300g c13300g, C13297d c13297d, C13301h c13301h) {
        this.f74934a = c13300g;
        this.f74935b = c13297d;
        this.f74936c = c13301h;
    }
}
