package p428k3;

import android.view.Surface;
import p273d3.C12987s;
import p273d3.C12988t;

/* JADX INFO: renamed from: k3.j */
/* JADX INFO: loaded from: classes.dex */
public class C15209j extends C12987s {

    /* JADX INFO: renamed from: d */
    public final int f82076d;

    /* JADX INFO: renamed from: e */
    public final boolean f82077e;

    public C15209j(Throwable th2, C12988t c12988t, Surface surface) {
        super(th2, c12988t);
        this.f82076d = System.identityHashCode(surface);
        this.f82077e = surface == null || surface.isValid();
    }
}
