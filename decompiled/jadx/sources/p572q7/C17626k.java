package p572q7;

import android.graphics.PointF;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import p432k7.C15258n;
import p432k7.InterfaceC15247c;
import p554p7.C17401b;
import p554p7.InterfaceC17414o;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: q7.k */
/* JADX INFO: loaded from: classes.dex */
public class C17626k implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final String f90091a;

    /* JADX INFO: renamed from: b */
    public final a f90092b;

    /* JADX INFO: renamed from: c */
    public final C17401b f90093c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC17414o<PointF, PointF> f90094d;

    /* JADX INFO: renamed from: e */
    public final C17401b f90095e;

    /* JADX INFO: renamed from: f */
    public final C17401b f90096f;

    /* JADX INFO: renamed from: g */
    public final C17401b f90097g;

    /* JADX INFO: renamed from: h */
    public final C17401b f90098h;

    /* JADX INFO: renamed from: i */
    public final C17401b f90099i;

    /* JADX INFO: renamed from: j */
    public final boolean f90100j;

    /* JADX INFO: renamed from: k */
    public final boolean f90101k;

    /* JADX INFO: renamed from: q7.k$a */
    public enum a {
        STAR(1),
        POLYGON(2);


        /* JADX INFO: renamed from: a */
        public final int f90105a;

        a(int i10) {
            this.f90105a = i10;
        }

        /* JADX INFO: renamed from: b */
        public static a m86085b(int i10) {
            for (a aVar : values()) {
                if (aVar.f90105a == i10) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public C17626k(String str, a aVar, C17401b c17401b, InterfaceC17414o<PointF, PointF> interfaceC17414o, C17401b c17401b2, C17401b c17401b3, C17401b c17401b4, C17401b c17401b5, C17401b c17401b6, boolean z10, boolean z11) {
        this.f90091a = str;
        this.f90092b = aVar;
        this.f90093c = c17401b;
        this.f90094d = interfaceC17414o;
        this.f90095e = c17401b2;
        this.f90096f = c17401b3;
        this.f90097g = c17401b4;
        this.f90098h = c17401b5;
        this.f90099i = c17401b6;
        this.f90100j = z10;
        this.f90101k = z11;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        return new C15258n(c2546i0, abstractC18014b, this);
    }

    /* JADX INFO: renamed from: b */
    public C17401b m86073b() {
        return this.f90096f;
    }

    /* JADX INFO: renamed from: c */
    public C17401b m86074c() {
        return this.f90098h;
    }

    /* JADX INFO: renamed from: d */
    public String m86075d() {
        return this.f90091a;
    }

    /* JADX INFO: renamed from: e */
    public C17401b m86076e() {
        return this.f90097g;
    }

    /* JADX INFO: renamed from: f */
    public C17401b m86077f() {
        return this.f90099i;
    }

    /* JADX INFO: renamed from: g */
    public C17401b m86078g() {
        return this.f90093c;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC17414o<PointF, PointF> m86079h() {
        return this.f90094d;
    }

    /* JADX INFO: renamed from: i */
    public C17401b m86080i() {
        return this.f90095e;
    }

    /* JADX INFO: renamed from: j */
    public a m86081j() {
        return this.f90092b;
    }

    /* JADX INFO: renamed from: k */
    public boolean m86082k() {
        return this.f90100j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m86083l() {
        return this.f90101k;
    }
}
