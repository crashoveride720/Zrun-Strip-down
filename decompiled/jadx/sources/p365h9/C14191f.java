package p365h9;

/* JADX INFO: renamed from: h9.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C14191f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: h9.f$a */
    public class a<T> implements b<T> {

        /* JADX INFO: renamed from: a */
        public volatile T f78307a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ b f78308b;

        public a(b bVar) {
            this.f78308b = bVar;
        }

        @Override // p365h9.C14191f.b
        public T get() {
            if (this.f78307a == null) {
                synchronized (this) {
                    try {
                        if (this.f78307a == null) {
                            this.f78307a = (T) C14196k.m74656d(this.f78308b.get());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return this.f78307a;
        }
    }

    /* JADX INFO: renamed from: h9.f$b */
    public interface b<T> {
        T get();
    }

    /* JADX INFO: renamed from: a */
    public static <T> b<T> m74638a(b<T> bVar) {
        return new a(bVar);
    }
}
