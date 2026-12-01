package p365h9;

/* JADX INFO: renamed from: h9.j */
/* JADX INFO: loaded from: classes3.dex */
public class C14195j {

    /* JADX INFO: renamed from: a */
    public Class<?> f78317a;

    /* JADX INFO: renamed from: b */
    public Class<?> f78318b;

    /* JADX INFO: renamed from: c */
    public Class<?> f78319c;

    public C14195j(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        m74652a(cls, cls2, cls3);
    }

    /* JADX INFO: renamed from: a */
    public void m74652a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f78317a = cls;
        this.f78318b = cls2;
        this.f78319c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C14195j c14195j = (C14195j) obj;
        return this.f78317a.equals(c14195j.f78317a) && this.f78318b.equals(c14195j.f78318b) && C14197l.m74662e(this.f78319c, c14195j.f78319c);
    }

    public int hashCode() {
        int iHashCode = ((this.f78317a.hashCode() * 31) + this.f78318b.hashCode()) * 31;
        Class<?> cls = this.f78319c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f78317a + ", second=" + this.f78318b + '}';
    }

    public C14195j() {
    }
}
