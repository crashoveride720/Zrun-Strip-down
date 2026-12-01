package p572q7;

import android.graphics.Path;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import p432k7.C15252h;
import p432k7.InterfaceC15247c;
import p554p7.C17401b;
import p554p7.C17402c;
import p554p7.C17403d;
import p554p7.C17405f;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: q7.e */
/* JADX INFO: loaded from: classes.dex */
public class C17620e implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final EnumC17622g f90028a;

    /* JADX INFO: renamed from: b */
    public final Path.FillType f90029b;

    /* JADX INFO: renamed from: c */
    public final C17402c f90030c;

    /* JADX INFO: renamed from: d */
    public final C17403d f90031d;

    /* JADX INFO: renamed from: e */
    public final C17405f f90032e;

    /* JADX INFO: renamed from: f */
    public final C17405f f90033f;

    /* JADX INFO: renamed from: g */
    public final String f90034g;

    /* JADX INFO: renamed from: h */
    public final C17401b f90035h;

    /* JADX INFO: renamed from: i */
    public final C17401b f90036i;

    /* JADX INFO: renamed from: j */
    public final boolean f90037j;

    public C17620e(String str, EnumC17622g enumC17622g, Path.FillType fillType, C17402c c17402c, C17403d c17403d, C17405f c17405f, C17405f c17405f2, C17401b c17401b, C17401b c17401b2, boolean z10) {
        this.f90028a = enumC17622g;
        this.f90029b = fillType;
        this.f90030c = c17402c;
        this.f90031d = c17403d;
        this.f90032e = c17405f;
        this.f90033f = c17405f2;
        this.f90034g = str;
        this.f90035h = c17401b;
        this.f90036i = c17401b2;
        this.f90037j = z10;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        return new C15252h(c2546i0, c2547j, abstractC18014b, this);
    }

    /* JADX INFO: renamed from: b */
    public C17405f m86039b() {
        return this.f90033f;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m86040c() {
        return this.f90029b;
    }

    /* JADX INFO: renamed from: d */
    public C17402c m86041d() {
        return this.f90030c;
    }

    /* JADX INFO: renamed from: e */
    public EnumC17622g m86042e() {
        return this.f90028a;
    }

    /* JADX INFO: renamed from: f */
    public String m86043f() {
        return this.f90034g;
    }

    /* JADX INFO: renamed from: g */
    public C17403d m86044g() {
        return this.f90031d;
    }

    /* JADX INFO: renamed from: h */
    public C17405f m86045h() {
        return this.f90032e;
    }

    /* JADX INFO: renamed from: i */
    public boolean m86046i() {
        return this.f90037j;
    }
}
