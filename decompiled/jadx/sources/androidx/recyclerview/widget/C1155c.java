package androidx.recyclerview.widget;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: androidx.recyclerview.widget.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1155c<T> {

    /* JADX INFO: renamed from: a */
    public final Executor f5221a;

    /* JADX INFO: renamed from: b */
    public final Executor f5222b;

    /* JADX INFO: renamed from: c */
    public final C1163h.f<T> f5223c;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$a */
    public static final class a<T> {

        /* JADX INFO: renamed from: d */
        public static final Object f5224d = new Object();

        /* JADX INFO: renamed from: e */
        public static Executor f5225e;

        /* JADX INFO: renamed from: a */
        public Executor f5226a;

        /* JADX INFO: renamed from: b */
        public Executor f5227b;

        /* JADX INFO: renamed from: c */
        public final C1163h.f<T> f5228c;

        public a(C1163h.f<T> fVar) {
            this.f5228c = fVar;
        }

        /* JADX INFO: renamed from: a */
        public C1155c<T> m6171a() {
            if (this.f5227b == null) {
                synchronized (f5224d) {
                    try {
                        if (f5225e == null) {
                            f5225e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.f5227b = f5225e;
            }
            return new C1155c<>(this.f5226a, this.f5227b, this.f5228c);
        }
    }

    public C1155c(Executor executor, Executor executor2, C1163h.f<T> fVar) {
        this.f5221a = executor;
        this.f5222b = executor2;
        this.f5223c = fVar;
    }

    /* JADX INFO: renamed from: a */
    public Executor m6168a() {
        return this.f5222b;
    }

    /* JADX INFO: renamed from: b */
    public C1163h.f<T> m6169b() {
        return this.f5223c;
    }

    /* JADX INFO: renamed from: c */
    public Executor m6170c() {
        return this.f5221a;
    }
}
