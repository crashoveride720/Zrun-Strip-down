package p301e8;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.h */
/* JADX INFO: loaded from: classes.dex */
public final class C13301h {

    /* JADX INFO: renamed from: a */
    public final String f74939a;

    /* JADX INFO: renamed from: b */
    public final C13302i f74940b;

    public /* synthetic */ C13301h(String str, C13302i c13302i, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "x2_catherine" : str, (i10 & 2) != 0 ? new C13302i(null, null, null, null, 15, null) : c13302i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13301h)) {
            return false;
        }
        C13301h c13301h = (C13301h) obj;
        return C15526s.m79938b(this.f74939a, c13301h.f74939a) && C15526s.m79938b(this.f74940b, c13301h.f74940b);
    }

    public int hashCode() {
        String str = this.f74939a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C13302i c13302i = this.f74940b;
        return iHashCode + (c13302i != null ? c13302i.hashCode() : 0);
    }

    public String toString() {
        return "SimultaneousInterpretationTTS(vcn=" + this.f74939a + ", tts_results=" + this.f74940b + ')';
    }

    public C13301h(String str, C13302i c13302i) {
        this.f74939a = str;
        this.f74940b = c13302i;
    }
}
