package p748y5;

import androidx.work.ListenableWorker;
import androidx.work.OverwritingInputMerger;
import p490n6.C16412h0;

/* JADX INFO: renamed from: y5.l */
/* JADX INFO: loaded from: classes.dex */
public final class C20544l extends AbstractC20552t {

    /* JADX INFO: renamed from: y5.l$a */
    public static final class a extends AbstractC20552t.a<a, C20544l> {
        public a(Class<? extends ListenableWorker> cls) {
            super(cls);
            this.f101213c.f78226d = OverwritingInputMerger.class.getName();
        }

        @Override // p748y5.AbstractC20552t.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public C20544l mo96945c() {
            if (!this.f101211a || !this.f101213c.f78232j.m96912h()) {
                return new C20544l(this);
            }
            C16412h0.m82600a("Cannot set backoff criteria on an idle mode job");
            return null;
        }

        @Override // p748y5.AbstractC20552t.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a mo96946d() {
            return this;
        }
    }

    public C20544l(a aVar) {
        super(aVar.f101212b, aVar.f101213c, aVar.f101214d);
    }

    /* JADX INFO: renamed from: d */
    public static C20544l m96944d(Class<? extends ListenableWorker> cls) {
        return new a(cls).m96962b();
    }
}
