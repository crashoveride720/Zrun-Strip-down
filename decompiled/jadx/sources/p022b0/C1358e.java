package p022b0;

import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: b0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1358e extends AbstractC1369g1 {

    /* JADX INFO: renamed from: a */
    public final Object f6286a;

    public C1358e(Object obj) {
        if (obj != null) {
            this.f6286a = obj;
        } else {
            C3582i.m15514a("Null value");
            throw null;
        }
    }

    @Override // p022b0.AbstractC1369g1
    /* JADX INFO: renamed from: b */
    public Object mo7261b() {
        return this.f6286a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1369g1) {
            return this.f6286a.equals(((AbstractC1369g1) obj).mo7261b());
        }
        return false;
    }

    public int hashCode() {
        return this.f6286a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Identifier{value=" + this.f6286a + "}";
    }
}
