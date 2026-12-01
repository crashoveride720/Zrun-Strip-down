package ro;

import java.util.Random;

/* JADX INFO: renamed from: ro.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C18201b extends AbstractC18200a {

    /* JADX INFO: renamed from: c */
    public final a f93314c = new a();

    /* JADX INFO: renamed from: ro.b$a */
    public static final class a extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // ro.AbstractC18200a
    /* JADX INFO: renamed from: h */
    public Random mo88501h() {
        Random random = this.f93314c.get();
        random.getClass();
        return random;
    }
}
