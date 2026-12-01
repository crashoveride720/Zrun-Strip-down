package p448l2;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: l2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C15624b extends AbstractC15623a {
    public C15624b(AbstractC15623a abstractC15623a) {
        abstractC15623a.getClass();
        m80213b().putAll(abstractC15623a.m80213b());
    }

    @Override // p448l2.AbstractC15623a
    /* JADX INFO: renamed from: a */
    public <T> T mo80212a(AbstractC15623a.b<T> bVar) {
        bVar.getClass();
        return (T) m80213b().get(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final <T> void m80214c(AbstractC15623a.b<T> bVar, T t10) {
        bVar.getClass();
        m80213b().put(bVar, t10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C15624b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ C15624b(AbstractC15623a abstractC15623a, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? AbstractC15623a.a.f83571b : abstractC15623a);
    }
}
