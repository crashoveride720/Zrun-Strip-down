package cm;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.i1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2265i1 {

    /* JADX INFO: renamed from: a */
    public final Integer f10152a;

    /* JADX INFO: renamed from: b */
    public final Integer f10153b;

    public C2265i1(Integer num, Integer num2) {
        this.f10152a = num;
        this.f10153b = num2;
    }

    /* JADX INFO: renamed from: a */
    public final Integer m9454a() {
        return this.f10152a;
    }

    /* JADX INFO: renamed from: b */
    public final Integer m9455b() {
        return this.f10153b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2265i1)) {
            return false;
        }
        C2265i1 c2265i1 = (C2265i1) obj;
        return C15526s.m79938b(this.f10152a, c2265i1.f10152a) && C15526s.m79938b(this.f10153b, c2265i1.f10153b);
    }

    public int hashCode() {
        Integer num = this.f10152a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f10153b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "TempMinMaxResult(maxBodyTemp=" + this.f10152a + ", minBodyTemp=" + this.f10153b + ")";
    }
}
