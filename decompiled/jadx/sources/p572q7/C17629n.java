package p572q7;

import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import p432k7.C15261q;
import p432k7.InterfaceC15247c;
import p554p7.InterfaceC17414o;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: q7.n */
/* JADX INFO: loaded from: classes.dex */
public class C17629n implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final String f90116a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17414o<Float, Float> f90117b;

    public C17629n(String str, InterfaceC17414o<Float, Float> interfaceC17414o) {
        this.f90116a = str;
        this.f90117b = interfaceC17414o;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        return new C15261q(c2546i0, abstractC18014b, this);
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC17414o<Float, Float> m86096b() {
        return this.f90117b;
    }

    /* JADX INFO: renamed from: c */
    public String m86097c() {
        return this.f90116a;
    }
}
