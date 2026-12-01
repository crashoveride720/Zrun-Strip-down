package p038c0;

import android.util.Size;
import java.util.Comparator;

/* JADX INFO: renamed from: c0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2070d implements Comparator<Size> {

    /* JADX INFO: renamed from: a */
    public boolean f9498a;

    public C2070d(boolean z10) {
        this.f9498a = z10;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Size size, Size size2) {
        int iSignum = Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
        return this.f9498a ? iSignum * (-1) : iSignum;
    }

    public C2070d() {
        this(false);
    }
}
