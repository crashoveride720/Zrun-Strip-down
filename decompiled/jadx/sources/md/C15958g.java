package md;

import android.view.Surface;
import p413jc.C14827m;
import p413jc.C14828n;

/* JADX INFO: renamed from: md.g */
/* JADX INFO: loaded from: classes3.dex */
public class C15958g extends C14827m {

    /* JADX INFO: renamed from: c */
    public final int f84522c;

    /* JADX INFO: renamed from: d */
    public final boolean f84523d;

    public C15958g(Throwable th2, C14828n c14828n, Surface surface) {
        super(th2, c14828n);
        this.f84522c = System.identityHashCode(surface);
        this.f84523d = surface == null || surface.isValid();
    }
}
