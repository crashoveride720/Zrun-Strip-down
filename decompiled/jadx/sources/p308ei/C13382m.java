package p308ei;

import android.graphics.Rect;
import java.util.List;
import p287di.C13112t;

/* JADX INFO: renamed from: ei.m */
/* JADX INFO: loaded from: classes4.dex */
public class C13382m {

    /* JADX INFO: renamed from: a */
    public C13112t f75274a;

    /* JADX INFO: renamed from: b */
    public int f75275b;

    /* JADX INFO: renamed from: c */
    public boolean f75276c = false;

    /* JADX INFO: renamed from: d */
    public AbstractC13386q f75277d = new C13383n();

    public C13382m(int i10, C13112t c13112t) {
        this.f75275b = i10;
        this.f75274a = c13112t;
    }

    /* JADX INFO: renamed from: a */
    public C13112t m71897a(List<C13112t> list, boolean z10) {
        return this.f75277d.m71904b(list, m71898b(z10));
    }

    /* JADX INFO: renamed from: b */
    public C13112t m71898b(boolean z10) {
        C13112t c13112t = this.f75274a;
        if (c13112t == null) {
            return null;
        }
        return z10 ? c13112t.m70475b() : c13112t;
    }

    /* JADX INFO: renamed from: c */
    public int m71899c() {
        return this.f75275b;
    }

    /* JADX INFO: renamed from: d */
    public Rect m71900d(C13112t c13112t) {
        return this.f75277d.mo71896d(c13112t, this.f75274a);
    }

    /* JADX INFO: renamed from: e */
    public void m71901e(AbstractC13386q abstractC13386q) {
        this.f75277d = abstractC13386q;
    }
}
