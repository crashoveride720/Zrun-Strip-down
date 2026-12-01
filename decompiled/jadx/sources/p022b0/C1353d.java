package p022b0;

import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: b0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1353d<T> extends InterfaceC1420t0.a<T> {

    /* JADX INFO: renamed from: a */
    public final String f6270a;

    /* JADX INFO: renamed from: b */
    public final Class<T> f6271b;

    /* JADX INFO: renamed from: c */
    public final Object f6272c;

    public C1353d(String str, Class<T> cls, Object obj) {
        if (str == null) {
            C3582i.m15514a("Null id");
            throw null;
        }
        this.f6270a = str;
        if (cls == null) {
            C3582i.m15514a("Null valueClass");
            throw null;
        }
        this.f6271b = cls;
        this.f6272c = obj;
    }

    @Override // p022b0.InterfaceC1420t0.a
    /* JADX INFO: renamed from: c */
    public String mo7242c() {
        return this.f6270a;
    }

    @Override // p022b0.InterfaceC1420t0.a
    /* JADX INFO: renamed from: d */
    public Object mo7243d() {
        return this.f6272c;
    }

    @Override // p022b0.InterfaceC1420t0.a
    /* JADX INFO: renamed from: e */
    public Class<T> mo7244e() {
        return this.f6271b;
    }

    public boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC1420t0.a) {
            InterfaceC1420t0.a aVar = (InterfaceC1420t0.a) obj;
            if (this.f6270a.equals(aVar.mo7242c()) && this.f6271b.equals(aVar.mo7244e()) && ((obj2 = this.f6272c) != null ? obj2.equals(aVar.mo7243d()) : aVar.mo7243d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f6270a.hashCode() ^ 1000003) * 1000003) ^ this.f6271b.hashCode()) * 1000003;
        Object obj = this.f6272c;
        return iHashCode ^ (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "Option{id=" + this.f6270a + ", valueClass=" + this.f6271b + ", token=" + this.f6272c + "}";
    }
}
