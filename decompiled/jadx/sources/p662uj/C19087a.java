package p662uj;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: uj.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C19087a<T> {

    /* JADX INFO: renamed from: a */
    public final Class<T> f96760a;

    /* JADX INFO: renamed from: b */
    public String f96761b;

    public C19087a(Class<T> cls, Object... objArr) {
        cls.getClass();
        objArr.getClass();
        this.f96760a = cls;
        for (Object obj : objArr) {
            if (obj != null) {
                this.f96761b = this.f96761b + obj;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final Class<T> m92512a() {
        return this.f96760a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C19087a)) {
            return super.equals(obj);
        }
        C19087a c19087a = (C19087a) obj;
        return C15526s.m79938b(m92512a(), c19087a.m92512a()) && C15526s.m79938b(this.f96761b, c19087a.f96761b);
    }

    public int hashCode() {
        int iHashCode = m92512a().hashCode();
        String str = this.f96761b;
        if (str == null) {
            str = "";
        }
        int iHashCode2 = str.hashCode();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(iHashCode);
        sb2.append(iHashCode2);
        return sb2.toString().hashCode();
    }
}
