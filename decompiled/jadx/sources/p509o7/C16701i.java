package p509o7;

import p630t1.C18590d;

/* JADX INFO: renamed from: o7.i */
/* JADX INFO: loaded from: classes.dex */
public class C16701i<T> {

    /* JADX INFO: renamed from: a */
    public T f86678a;

    /* JADX INFO: renamed from: b */
    public T f86679b;

    /* JADX INFO: renamed from: a */
    public static boolean m83574a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m83575b(T t10, T t11) {
        this.f86678a = t10;
        this.f86679b = t11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18590d)) {
            return false;
        }
        C18590d c18590d = (C18590d) obj;
        return m83574a(c18590d.f94413a, this.f86678a) && m83574a(c18590d.f94414b, this.f86679b);
    }

    public int hashCode() {
        T t10 = this.f86678a;
        int iHashCode = t10 == null ? 0 : t10.hashCode();
        T t11 = this.f86679b;
        return iHashCode ^ (t11 != null ? t11.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f86678a + " " + this.f86679b + "}";
    }
}
