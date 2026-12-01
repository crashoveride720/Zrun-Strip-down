package p022b0;

import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: b0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1375i extends AbstractC1414r2.a {

    /* JADX INFO: renamed from: a */
    public final Throwable f6344a;

    public C1375i(Throwable th2) {
        if (th2 != null) {
            this.f6344a = th2;
        } else {
            C3582i.m15514a("Null error");
            throw null;
        }
    }

    @Override // p022b0.AbstractC1414r2.a
    /* JADX INFO: renamed from: a */
    public Throwable mo7336a() {
        return this.f6344a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1414r2.a) {
            return this.f6344a.equals(((AbstractC1414r2.a) obj).mo7336a());
        }
        return false;
    }

    public int hashCode() {
        return this.f6344a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.f6344a + "}";
    }
}
