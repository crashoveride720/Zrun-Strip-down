package cm;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C2281o {

    /* JADX INFO: renamed from: a */
    public final Float f10231a;

    /* JADX INFO: renamed from: b */
    public final Float f10232b;

    public C2281o(Float f10, Float f11) {
        this.f10231a = f10;
        this.f10232b = f11;
    }

    /* JADX INFO: renamed from: a */
    public final Float m9529a() {
        return this.f10231a;
    }

    /* JADX INFO: renamed from: b */
    public final Float m9530b() {
        return this.f10232b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2281o)) {
            return false;
        }
        C2281o c2281o = (C2281o) obj;
        return C15526s.m79938b(this.f10231a, c2281o.f10231a) && C15526s.m79938b(this.f10232b, c2281o.f10232b);
    }

    public int hashCode() {
        Float f10 = this.f10231a;
        int iHashCode = (f10 == null ? 0 : f10.hashCode()) * 31;
        Float f11 = this.f10232b;
        return iHashCode + (f11 != null ? f11.hashCode() : 0);
    }

    public String toString() {
        return "BloodSugarMinMaxResult(maxBloodSugar=" + this.f10231a + ", minBloodSugar=" + this.f10232b + ")";
    }
}
