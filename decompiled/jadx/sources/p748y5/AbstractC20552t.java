package p748y5;

import androidx.work.C1285b;
import androidx.work.ListenableWorker;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import p362h6.C14170p;
import p490n6.C16412h0;

/* JADX INFO: renamed from: y5.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20552t {

    /* JADX INFO: renamed from: a */
    public UUID f101208a;

    /* JADX INFO: renamed from: b */
    public C14170p f101209b;

    /* JADX INFO: renamed from: c */
    public Set<String> f101210c;

    /* JADX INFO: renamed from: y5.t$a */
    public static abstract class a<B extends a<?, ?>, W extends AbstractC20552t> {

        /* JADX INFO: renamed from: c */
        public C14170p f101213c;

        /* JADX INFO: renamed from: e */
        public Class<? extends ListenableWorker> f101215e;

        /* JADX INFO: renamed from: a */
        public boolean f101211a = false;

        /* JADX INFO: renamed from: d */
        public Set<String> f101214d = new HashSet();

        /* JADX INFO: renamed from: b */
        public UUID f101212b = UUID.randomUUID();

        public a(Class<? extends ListenableWorker> cls) {
            this.f101215e = cls;
            this.f101213c = new C14170p(this.f101212b.toString(), cls.getName());
            m96961a(cls.getName());
        }

        /* JADX INFO: renamed from: a */
        public final B m96961a(String str) {
            this.f101214d.add(str);
            return (B) mo96946d();
        }

        /* JADX INFO: renamed from: b */
        public final W m96962b() {
            W w10 = (W) mo96945c();
            C20534b c20534b = this.f101213c.f78232j;
            boolean z10 = c20534b.m96909e() || c20534b.m96910f() || c20534b.m96911g() || c20534b.m96912h();
            if (this.f101213c.f78239q && z10) {
                C16412h0.m82600a("Expedited jobs only support network and storage constraints");
                return null;
            }
            this.f101212b = UUID.randomUUID();
            C14170p c14170p = new C14170p(this.f101213c);
            this.f101213c = c14170p;
            c14170p.f78223a = this.f101212b.toString();
            return w10;
        }

        /* JADX INFO: renamed from: c */
        public abstract W mo96945c();

        /* JADX INFO: renamed from: d */
        public abstract B mo96946d();

        /* JADX INFO: renamed from: e */
        public final B m96963e(C20534b c20534b) {
            this.f101213c.f78232j = c20534b;
            return (B) mo96946d();
        }

        /* JADX INFO: renamed from: f */
        public final B m96964f(C1285b c1285b) {
            this.f101213c.f78227e = c1285b;
            return (B) mo96946d();
        }
    }

    public AbstractC20552t(UUID uuid, C14170p c14170p, Set<String> set) {
        this.f101208a = uuid;
        this.f101209b = c14170p;
        this.f101210c = set;
    }

    /* JADX INFO: renamed from: a */
    public String m96958a() {
        return this.f101208a.toString();
    }

    /* JADX INFO: renamed from: b */
    public Set<String> m96959b() {
        return this.f101210c;
    }

    /* JADX INFO: renamed from: c */
    public C14170p m96960c() {
        return this.f101209b;
    }
}
