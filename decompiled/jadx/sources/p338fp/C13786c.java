package p338fp;

import p290dp.C13200m;
import p766yo.AbstractC20858j0;

/* JADX INFO: renamed from: fp.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13786c extends C13789f {

    /* JADX INFO: renamed from: i */
    public static final C13786c f76726i = new C13786c();

    public C13786c() {
        super(C13793j.f76738c, C13793j.f76739d, C13793j.f76740e, C13793j.f76736a);
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: A1 */
    public AbstractC20858j0 mo70888A1(int i10, String str) {
        C13200m.m70901a(i10);
        return i10 >= C13793j.f76738c ? C13200m.m70902b(this, str) : super.mo70888A1(i10, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p766yo.AbstractC20858j0
    public String toString() {
        return "Dispatchers.Default";
    }
}
