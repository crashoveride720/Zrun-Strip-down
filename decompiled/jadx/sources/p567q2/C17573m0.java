package p567q2;

import kg.AbstractC15407z;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C17573m0 {

    /* JADX INFO: renamed from: c */
    public static final String f89574c = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: d */
    public static final String f89575d = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: a */
    public final C17571l0 f89576a;

    /* JADX INFO: renamed from: b */
    public final AbstractC15407z<Integer> f89577b;

    /* JADX INFO: renamed from: a */
    public int m85779a() {
        return this.f89576a.f89558c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C17573m0.class == obj.getClass()) {
            C17573m0 c17573m0 = (C17573m0) obj;
            if (this.f89576a.equals(c17573m0.f89576a) && this.f89577b.equals(c17573m0.f89577b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f89576a.hashCode() + (this.f89577b.hashCode() * 31);
    }
}
