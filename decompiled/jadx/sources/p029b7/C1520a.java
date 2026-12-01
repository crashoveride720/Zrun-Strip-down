package p029b7;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.AbstractC1035j;
import java.util.Map;
import kotlin.jvm.internal.C15526s;
import p045c7.C2144i;
import p045c7.C2149n;
import p045c7.EnumC2138c;
import p045c7.EnumC2141f;
import p045c7.InterfaceC2146k;
import p045c7.InterfaceC2148m;
import p277d7.InterfaceC13022c;
import p277d7.InterfaceC13023d;
import p348g7.C13873b;
import p348g7.C13879e;
import p348g7.C13884g0;
import p348g7.C13892o;
import p348g7.InterfaceC13874b0;
import p348g7.InterfaceC13891n;
import p348g7.InterfaceC13897t;
import p490n6.C16397a;
import p490n6.C16418l;
import p490n6.InterfaceC16420n;
import p490n6.InterfaceC16424r;
import p696w6.InterfaceC19670d;
import p765yn.C20795m0;
import p765yn.C20796n;
import p766yo.InterfaceC20820b2;

/* JADX INFO: renamed from: b7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1520a implements InterfaceC1538s {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16424r f7003a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13874b0 f7004b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13891n f7005c = C13892o.m73674a(null);

    public C1520a(InterfaceC16424r interfaceC16424r, InterfaceC13874b0 interfaceC13874b0, InterfaceC13897t interfaceC13897t) {
        this.f7003a = interfaceC16424r;
        this.f7004b = interfaceC13874b0;
    }

    @Override // p029b7.InterfaceC1538s
    /* JADX INFO: renamed from: a */
    public boolean mo7989a(C1525f c1525f, InterfaceC19670d.c cVar) {
        InterfaceC16420n interfaceC16420nM94113b = cVar.m94113b();
        C16397a c16397a = interfaceC16420nM94113b instanceof C16397a ? (C16397a) interfaceC16420nM94113b : null;
        if (c16397a == null) {
            return true;
        }
        return m7997i(c1525f, C13873b.m73615c(c16397a.m82559c()));
    }

    @Override // p029b7.InterfaceC1538s
    /* JADX INFO: renamed from: b */
    public InterfaceC1537r mo7990b(C1525f c1525f, InterfaceC20820b2 interfaceC20820b2, boolean z10) {
        InterfaceC13022c interfaceC13022cM8037y = c1525f.m8037y();
        if (interfaceC13022cM8037y instanceof InterfaceC13023d) {
            AbstractC1035j abstractC1035jM8109m = C1530k.m8109m(c1525f);
            if (abstractC1035jM8109m == null) {
                abstractC1035jM8109m = m7994f(c1525f);
            }
            return new C1542w(this.f7003a, c1525f, (InterfaceC13023d) interfaceC13022cM8037y, abstractC1035jM8109m, interfaceC20820b2);
        }
        AbstractC1035j abstractC1035jM8109m2 = C1530k.m8109m(c1525f);
        if (abstractC1035jM8109m2 == null) {
            abstractC1035jM8109m2 = z10 ? m7994f(c1525f) : null;
        }
        return abstractC1035jM8109m2 != null ? new C1532m(abstractC1035jM8109m2, interfaceC20820b2) : C1521b.m8002c(C1521b.m8003f(interfaceC20820b2));
    }

    @Override // p029b7.InterfaceC1538s
    /* JADX INFO: renamed from: c */
    public C1525f mo7991c(C1525f c1525f) {
        C1525f.a aVarM8041c = C1525f.m8011A(c1525f, null, 1, null).m8041c(this.f7003a.mo82641b());
        InterfaceC2146k interfaceC2146kM8083m = c1525f.m8020h().m8083m();
        if (interfaceC2146kM8083m == null) {
            interfaceC2146kM8083m = m8001m(c1525f);
            aVarM8041c.m8053o(interfaceC2146kM8083m);
        }
        if (c1525f.m8020h().m8082l() == null) {
            aVarM8041c.m8050l(m8000l(c1525f));
        }
        if (c1525f.m8020h().m8081k() == null) {
            aVarM8041c.m8049k(m7999k(c1525f, interfaceC2146kM8083m));
        }
        return aVarM8041c.m8039a();
    }

    @Override // p029b7.InterfaceC1538s
    /* JADX INFO: renamed from: d */
    public C1536q mo7992d(C1536q c1536q) {
        boolean z10;
        C16418l c16418lM8124f = c1536q.m8124f();
        if (m7996h(c1536q)) {
            z10 = false;
        } else {
            c16418lM8124f = c16418lM8124f.m82633d().m82635b(C1530k.m8107k(C16418l.c.f85778b), Bitmap.Config.ARGB_8888).m82634a();
            z10 = true;
        }
        return z10 ? C1536q.m8119b(c1536q, null, null, null, null, null, null, null, null, null, c16418lM8124f, 511, null) : c1536q;
    }

    @Override // p029b7.InterfaceC1538s
    /* JADX INFO: renamed from: e */
    public C1536q mo7993e(C1525f c1525f, C2144i c2144i) {
        return new C1536q(c1525f.m8015c(), c2144i, c1525f.m8035w(), c1525f.m8034v(), c1525f.m8021i(), c1525f.m8026n(), c1525f.m8031s(), c1525f.m8022j(), c1525f.m8032t(), m7998j(c1525f, c2144i));
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC1035j m7994f(C1525f c1525f) {
        InterfaceC13022c interfaceC13022cM8037y = c1525f.m8037y();
        return C13879e.m73628e(interfaceC13022cM8037y instanceof InterfaceC13023d ? ((InterfaceC13023d) interfaceC13022cM8037y).getView().getContext() : c1525f.m8015c());
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7995g(C1525f c1525f, C2144i c2144i) {
        return (C1527h.m8094g(c1525f).isEmpty() || C20796n.m97661C(C13884g0.m73654f(), C1530k.m8105i(c1525f))) && (!C13873b.m73616d(C1530k.m8105i(c1525f)) || (m7997i(c1525f, C1530k.m8105i(c1525f)) && this.f7005c.mo73673b(c2144i)));
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7996h(C1536q c1536q) {
        return !C13873b.m73616d(C1530k.m8106j(c1536q)) || this.f7005c.mo73672a();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m7997i(C1525f c1525f, Bitmap.Config config) {
        if (!C13873b.m73616d(config)) {
            return true;
        }
        if (!C1530k.m8101e(c1525f)) {
            return false;
        }
        InterfaceC13022c interfaceC13022cM8037y = c1525f.m8037y();
        if (interfaceC13022cM8037y instanceof InterfaceC13023d) {
            View view = ((InterfaceC13023d) interfaceC13022cM8037y).getView();
            if (view.isAttachedToWindow() && !view.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final C16418l m7998j(C1525f c1525f, C2144i c2144i) {
        Bitmap.Config configM8105i = C1530k.m8105i(c1525f);
        boolean zM8103g = C1530k.m8103g(c1525f);
        if (!m7995g(c1525f, c2144i)) {
            configM8105i = Bitmap.Config.ARGB_8888;
        }
        boolean z10 = zM8103g && C1527h.m8094g(c1525f).isEmpty() && configM8105i != Bitmap.Config.ALPHA_8;
        C16418l.a aVar = new C16418l.a((Map<C16418l.c<?>, ? extends Object>) C20795m0.m97649o(c1525f.m8019g().m8060f().m82631b(), c1525f.m8023k().m82631b()));
        if (configM8105i != C1530k.m8105i(c1525f)) {
            aVar = aVar.m82635b(C1530k.m8107k(C16418l.c.f85778b), configM8105i);
        }
        if (z10 != C1530k.m8103g(c1525f)) {
            aVar = aVar.m82635b(C1530k.m8102f(C16418l.c.f85778b), Boolean.valueOf(z10));
        }
        return aVar.m82634a();
    }

    /* JADX INFO: renamed from: k */
    public final EnumC2138c m7999k(C1525f c1525f, InterfaceC2146k interfaceC2146k) {
        if (c1525f.m8020h().m8083m() == null && C15526s.m79938b(interfaceC2146k, InterfaceC2146k.f9788b)) {
            return EnumC2138c.INEXACT;
        }
        return ((c1525f.m8037y() instanceof InterfaceC13023d) && (interfaceC2146k instanceof InterfaceC2148m) && (((InterfaceC13023d) c1525f.m8037y()).getView() instanceof ImageView) && ((InterfaceC13023d) c1525f.m8037y()).getView() == ((InterfaceC2148m) interfaceC2146k).getView()) ? EnumC2138c.INEXACT : EnumC2138c.EXACT;
    }

    /* JADX INFO: renamed from: l */
    public final EnumC2141f m8000l(C1525f c1525f) {
        InterfaceC13022c interfaceC13022cM8037y = c1525f.m8037y();
        InterfaceC13023d interfaceC13023d = interfaceC13022cM8037y instanceof InterfaceC13023d ? (InterfaceC13023d) interfaceC13022cM8037y : null;
        View view = interfaceC13023d != null ? interfaceC13023d.getView() : null;
        ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
        return imageView != null ? C13884g0.m73653e(imageView) : c1525f.m8035w();
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC2146k m8001m(C1525f c1525f) {
        ImageView.ScaleType scaleType;
        if (!(c1525f.m8037y() instanceof InterfaceC13023d)) {
            return InterfaceC2146k.f9788b;
        }
        View view = ((InterfaceC13023d) c1525f.m8037y()).getView();
        return ((view instanceof ImageView) && ((scaleType = ((ImageView) view).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? InterfaceC2146k.f9788b : C2149n.m9144b(view, false, 2, null);
    }
}
