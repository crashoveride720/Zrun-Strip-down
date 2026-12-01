package p301e8;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.i */
/* JADX INFO: loaded from: classes.dex */
public final class C13302i {

    /* JADX INFO: renamed from: a */
    public final String f74941a;

    /* JADX INFO: renamed from: b */
    public final Integer f74942b;

    /* JADX INFO: renamed from: c */
    public final Integer f74943c;

    /* JADX INFO: renamed from: d */
    public final Integer f74944d;

    public /* synthetic */ C13302i(String str, Integer num, Integer num2, Integer num3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "raw" : str, (i10 & 2) != 0 ? 16000 : num, (i10 & 4) != 0 ? 1 : num2, (i10 & 8) != 0 ? 16 : num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13302i)) {
            return false;
        }
        C13302i c13302i = (C13302i) obj;
        return C15526s.m79938b(this.f74941a, c13302i.f74941a) && C15526s.m79938b(this.f74942b, c13302i.f74942b) && C15526s.m79938b(this.f74943c, c13302i.f74943c) && C15526s.m79938b(this.f74944d, c13302i.f74944d);
    }

    public int hashCode() {
        String str = this.f74941a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f74942b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f74943c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f74944d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "SimultaneousInterpretationTTSResult(encoding=" + this.f74941a + ", sample_rate=" + this.f74942b + ", channels=" + this.f74943c + ", bit_depth=" + this.f74944d + ')';
    }

    public C13302i(String str, Integer num, Integer num2, Integer num3) {
        this.f74941a = str;
        this.f74942b = num;
        this.f74943c = num2;
        this.f74944d = num3;
    }
}
