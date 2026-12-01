package p592r1;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: r1.a */
/* JADX INFO: loaded from: classes.dex */
public class C17965a {

    /* JADX INFO: renamed from: a */
    public final C17971g.c f92191a;

    /* JADX INFO: renamed from: b */
    public final Executor f92192b;

    /* JADX INFO: renamed from: r1.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C17971g.c f92193a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Typeface f92194b;

        public a(C17971g.c cVar, Typeface typeface) {
            this.f92193a = cVar;
            this.f92194b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f92193a.mo80173b(this.f92194b);
        }
    }

    /* JADX INFO: renamed from: r1.a$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C17971g.c f92196a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f92197b;

        public b(C17971g.c cVar, int i10) {
            this.f92196a = cVar;
            this.f92197b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f92196a.mo80172a(this.f92197b);
        }
    }

    public C17965a(C17971g.c cVar, Executor executor) {
        this.f92191a = cVar;
        this.f92192b = executor;
    }

    /* JADX INFO: renamed from: a */
    public final void m87579a(int i10) {
        this.f92192b.execute(new b(this.f92191a, i10));
    }

    /* JADX INFO: renamed from: b */
    public void m87580b(C17970f.e eVar) {
        if (eVar.m87608a()) {
            m87581c(eVar.f92225a);
        } else {
            m87579a(eVar.f92226b);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m87581c(Typeface typeface) {
        this.f92192b.execute(new a(this.f92191a, typeface));
    }
}
