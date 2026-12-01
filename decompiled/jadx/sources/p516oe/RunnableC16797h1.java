package p516oe;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: oe.h1 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC16797h1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16792g f87140a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f87141b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16800i1 f87142c;

    public RunnableC16797h1(C16800i1 c16800i1, C16792g c16792g, String str) {
        this.f87140a = c16792g;
        this.f87141b = str;
        Objects.requireNonNull(c16800i1);
        this.f87142c = c16800i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        C16800i1 c16800i1 = this.f87142c;
        if (c16800i1.m84095k() > 0) {
            C16792g c16792g = this.f87140a;
            if (c16800i1.m84096l() != null) {
                bundle = c16800i1.m84096l().getBundle(this.f87141b);
            } else {
                bundle = null;
            }
            c16792g.mo84019f(bundle);
        }
        if (c16800i1.m84095k() >= 2) {
            this.f87140a.mo84021j();
        }
        if (c16800i1.m84095k() >= 3) {
            this.f87140a.mo84076h();
        }
        if (c16800i1.m84095k() >= 4) {
            this.f87140a.mo84022k();
        }
        if (c16800i1.m84095k() >= 5) {
            this.f87140a.m84075g();
        }
    }
}
