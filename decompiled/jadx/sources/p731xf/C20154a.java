package p731xf;

import android.graphics.Typeface;

/* JADX INFO: renamed from: xf.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C20154a extends AbstractC20159f {

    /* JADX INFO: renamed from: a */
    public final Typeface f99773a;

    /* JADX INFO: renamed from: b */
    public final a f99774b;

    /* JADX INFO: renamed from: c */
    public boolean f99775c;

    /* JADX INFO: renamed from: xf.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo60653a(Typeface typeface);
    }

    public C20154a(a aVar, Typeface typeface) {
        this.f99773a = typeface;
        this.f99774b = aVar;
    }

    @Override // p731xf.AbstractC20159f
    /* JADX INFO: renamed from: a */
    public void mo60142a(int i10) {
        m95354d(this.f99773a);
    }

    @Override // p731xf.AbstractC20159f
    /* JADX INFO: renamed from: b */
    public void mo60143b(Typeface typeface, boolean z10) {
        m95354d(typeface);
    }

    /* JADX INFO: renamed from: c */
    public void m95353c() {
        this.f99775c = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m95354d(Typeface typeface) {
        if (this.f99775c) {
            return;
        }
        this.f99774b.mo60653a(typeface);
    }
}
