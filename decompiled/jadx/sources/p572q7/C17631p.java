package p572q7;

import android.graphics.Path;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import p432k7.C15251g;
import p432k7.InterfaceC15247c;
import p554p7.C17400a;
import p554p7.C17403d;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: q7.p */
/* JADX INFO: loaded from: classes.dex */
public class C17631p implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final boolean f90121a;

    /* JADX INFO: renamed from: b */
    public final Path.FillType f90122b;

    /* JADX INFO: renamed from: c */
    public final String f90123c;

    /* JADX INFO: renamed from: d */
    public final C17400a f90124d;

    /* JADX INFO: renamed from: e */
    public final C17403d f90125e;

    /* JADX INFO: renamed from: f */
    public final boolean f90126f;

    public C17631p(String str, boolean z10, Path.FillType fillType, C17400a c17400a, C17403d c17403d, boolean z11) {
        this.f90123c = str;
        this.f90121a = z10;
        this.f90122b = fillType;
        this.f90124d = c17400a;
        this.f90125e = c17403d;
        this.f90126f = z11;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        return new C15251g(c2546i0, abstractC18014b, this);
    }

    /* JADX INFO: renamed from: b */
    public C17400a m86104b() {
        return this.f90124d;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m86105c() {
        return this.f90122b;
    }

    /* JADX INFO: renamed from: d */
    public String m86106d() {
        return this.f90123c;
    }

    /* JADX INFO: renamed from: e */
    public C17403d m86107e() {
        return this.f90125e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m86108f() {
        return this.f90126f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f90121a + '}';
    }
}
