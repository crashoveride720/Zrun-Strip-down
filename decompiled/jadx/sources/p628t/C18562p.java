package p628t;

import java.util.Objects;

/* JADX INFO: renamed from: t.p */
/* JADX INFO: loaded from: classes.dex */
public class C18562p implements C18557k.a {

    /* JADX INFO: renamed from: a */
    public final Object f94359a;

    public C18562p(Object obj) {
        this.f94359a = obj;
    }

    @Override // p628t.C18557k.a
    /* JADX INFO: renamed from: a */
    public void mo89954a(long j10) {
    }

    public boolean equals(Object obj) {
        if (obj instanceof C18562p) {
            return Objects.equals(this.f94359a, ((C18562p) obj).f94359a);
        }
        return false;
    }

    @Override // p628t.C18557k.a
    /* JADX INFO: renamed from: g */
    public void mo89960g(int i10) {
    }

    public int hashCode() {
        return this.f94359a.hashCode();
    }
}
