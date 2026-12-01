package p572q7;

import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import java.util.Arrays;
import java.util.List;
import p432k7.C15248d;
import p432k7.InterfaceC15247c;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: q7.q */
/* JADX INFO: loaded from: classes.dex */
public class C17632q implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final String f90127a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC17618c> f90128b;

    /* JADX INFO: renamed from: c */
    public final boolean f90129c;

    public C17632q(String str, List<InterfaceC17618c> list, boolean z10) {
        this.f90127a = str;
        this.f90128b = list;
        this.f90129c = z10;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        return new C15248d(c2546i0, abstractC18014b, this, c2547j);
    }

    /* JADX INFO: renamed from: b */
    public List<InterfaceC17618c> m86109b() {
        return this.f90128b;
    }

    /* JADX INFO: renamed from: c */
    public String m86110c() {
        return this.f90127a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m86111d() {
        return this.f90129c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f90127a + "' Shapes: " + Arrays.toString(this.f90128b.toArray()) + '}';
    }
}
