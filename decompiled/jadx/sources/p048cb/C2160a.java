package p048cb;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Objects;

/* JADX INFO: renamed from: cb.a */
/* JADX INFO: loaded from: classes3.dex */
public class C2160a implements Serializable {

    /* JADX INFO: renamed from: a */
    public int f9812a;

    /* JADX INFO: renamed from: b */
    public int f9813b;

    /* JADX INFO: renamed from: c */
    public int f9814c;

    /* JADX INFO: renamed from: g */
    public static C2160a m9180g(int i10, int i11, int i12) {
        C2160a c2160a = new C2160a();
        c2160a.m9189f(i10);
        c2160a.m9188e(i11);
        c2160a.m9187d(i12);
        return c2160a;
    }

    /* JADX INFO: renamed from: h */
    public static C2160a m9181h(Calendar calendar) {
        return m9180g(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
    }

    /* JADX INFO: renamed from: j */
    public static C2160a m9182j() {
        return m9181h(Calendar.getInstance());
    }

    /* JADX INFO: renamed from: k */
    public static C2160a m9183k(int i10) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(1, i10);
        return m9181h(calendar);
    }

    /* JADX INFO: renamed from: a */
    public int m9184a() {
        return this.f9814c;
    }

    /* JADX INFO: renamed from: b */
    public int m9185b() {
        return this.f9813b;
    }

    /* JADX INFO: renamed from: c */
    public int m9186c() {
        return this.f9812a;
    }

    /* JADX INFO: renamed from: d */
    public void m9187d(int i10) {
        this.f9814c = i10;
    }

    /* JADX INFO: renamed from: e */
    public void m9188e(int i10) {
        this.f9813b = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C2160a c2160a = (C2160a) obj;
            if (this.f9812a == c2160a.f9812a && this.f9813b == c2160a.f9813b && this.f9814c == c2160a.f9814c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m9189f(int i10) {
        this.f9812a = i10;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f9812a), Integer.valueOf(this.f9813b), Integer.valueOf(this.f9814c));
    }

    /* JADX INFO: renamed from: i */
    public long m9190i() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, this.f9812a);
        calendar.set(2, this.f9813b - 1);
        calendar.set(5, this.f9814c);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public String toString() {
        return this.f9812a + "-" + this.f9813b + "-" + this.f9814c;
    }
}
