package p554p7;

import android.graphics.PointF;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import p432k7.InterfaceC15247c;
import p453l7.C15652p;
import p572q7.InterfaceC17618c;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: p7.n */
/* JADX INFO: loaded from: classes.dex */
public class C17413n implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final C17404e f88936a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17414o<PointF, PointF> f88937b;

    /* JADX INFO: renamed from: c */
    public final C17406g f88938c;

    /* JADX INFO: renamed from: d */
    public final C17401b f88939d;

    /* JADX INFO: renamed from: e */
    public final C17403d f88940e;

    /* JADX INFO: renamed from: f */
    public final C17401b f88941f;

    /* JADX INFO: renamed from: g */
    public final C17401b f88942g;

    /* JADX INFO: renamed from: h */
    public final C17401b f88943h;

    /* JADX INFO: renamed from: i */
    public final C17401b f88944i;

    /* JADX INFO: renamed from: j */
    public boolean f88945j;

    public C17413n(C17404e c17404e, InterfaceC17414o<PointF, PointF> interfaceC17414o, C17406g c17406g, C17401b c17401b, C17403d c17403d, C17401b c17401b2, C17401b c17401b3, C17401b c17401b4, C17401b c17401b5) {
        this.f88945j = false;
        this.f88936a = c17404e;
        this.f88937b = interfaceC17414o;
        this.f88938c = c17406g;
        this.f88939d = c17401b;
        this.f88940e = c17403d;
        this.f88943h = c17401b2;
        this.f88944i = c17401b3;
        this.f88941f = c17401b4;
        this.f88942g = c17401b5;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public C15652p m85158b() {
        return new C15652p(this);
    }

    /* JADX INFO: renamed from: c */
    public C17404e m85159c() {
        return this.f88936a;
    }

    /* JADX INFO: renamed from: d */
    public C17401b m85160d() {
        return this.f88944i;
    }

    /* JADX INFO: renamed from: e */
    public C17403d m85161e() {
        return this.f88940e;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC17414o<PointF, PointF> m85162f() {
        return this.f88937b;
    }

    /* JADX INFO: renamed from: g */
    public C17401b m85163g() {
        return this.f88939d;
    }

    /* JADX INFO: renamed from: h */
    public C17406g m85164h() {
        return this.f88938c;
    }

    /* JADX INFO: renamed from: i */
    public C17401b m85165i() {
        return this.f88941f;
    }

    /* JADX INFO: renamed from: j */
    public C17401b m85166j() {
        return this.f88942g;
    }

    /* JADX INFO: renamed from: k */
    public C17401b m85167k() {
        return this.f88943h;
    }

    /* JADX INFO: renamed from: l */
    public boolean m85168l() {
        return this.f88945j;
    }

    /* JADX INFO: renamed from: m */
    public void m85169m(boolean z10) {
        this.f88945j = z10;
    }

    public C17413n() {
        this(null, null, null, null, null, null, null, null, null);
    }
}
