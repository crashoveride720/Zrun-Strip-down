package cm;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.l1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2274l1 {

    /* JADX INFO: renamed from: a */
    public final Integer f10211a;

    /* JADX INFO: renamed from: b */
    public final Integer f10212b;

    public C2274l1(Integer num, Integer num2) {
        this.f10211a = num;
        this.f10212b = num2;
    }

    /* JADX INFO: renamed from: a */
    public final Integer m9506a() {
        return this.f10211a;
    }

    /* JADX INFO: renamed from: b */
    public final Integer m9507b() {
        return this.f10212b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2274l1)) {
            return false;
        }
        C2274l1 c2274l1 = (C2274l1) obj;
        return C15526s.m79938b(this.f10211a, c2274l1.f10211a) && C15526s.m79938b(this.f10212b, c2274l1.f10212b);
    }

    public int hashCode() {
        Integer num = this.f10211a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f10212b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "UricAcidMinMaxResult(maxUricAcid=" + this.f10211a + ", minUricAcid=" + this.f10212b + ")";
    }
}
