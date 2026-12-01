package p730xe;

import se.C18469h;

/* JADX INFO: renamed from: xe.j */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC20145j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20147l f99757a;

    public /* synthetic */ RunnableC20145j(C20147l c20147l, C20144i c20144i) {
        this.f99757a = c20147l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jM95350a = this.f99757a.m95350a();
        if (jM95350a == -1 || C18469h.m89636c().mo89628b() <= jM95350a) {
            return;
        }
        C20147l.m95347f(this.f99757a.f99759a);
    }
}
