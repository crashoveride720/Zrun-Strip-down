package p432k7;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.InterfaceC2560p0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p453l7.AbstractC15637a;
import p453l7.C15640d;
import p509o7.C16697e;
import p572q7.C17627l;
import p572q7.C17635t;
import p598r7.AbstractC18014b;
import p676v7.C19226k;
import p697w7.C19679c;

/* JADX INFO: renamed from: k7.o */
/* JADX INFO: loaded from: classes.dex */
public class C15259o implements AbstractC15637a.b, InterfaceC15255k, InterfaceC15257m {

    /* JADX INFO: renamed from: c */
    public final String f82496c;

    /* JADX INFO: renamed from: d */
    public final boolean f82497d;

    /* JADX INFO: renamed from: e */
    public final C2546i0 f82498e;

    /* JADX INFO: renamed from: f */
    public final AbstractC15637a<?, PointF> f82499f;

    /* JADX INFO: renamed from: g */
    public final AbstractC15637a<?, PointF> f82500g;

    /* JADX INFO: renamed from: h */
    public final AbstractC15637a<?, Float> f82501h;

    /* JADX INFO: renamed from: k */
    public boolean f82504k;

    /* JADX INFO: renamed from: a */
    public final Path f82494a = new Path();

    /* JADX INFO: renamed from: b */
    public final RectF f82495b = new RectF();

    /* JADX INFO: renamed from: i */
    public final C15246b f82502i = new C15246b();

    /* JADX INFO: renamed from: j */
    public AbstractC15637a<Float, Float> f82503j = null;

    public C15259o(C2546i0 c2546i0, AbstractC18014b abstractC18014b, C17627l c17627l) {
        this.f82496c = c17627l.m86087c();
        this.f82497d = c17627l.m86090f();
        this.f82498e = c2546i0;
        AbstractC15637a<PointF, PointF> abstractC15637aMo85148a = c17627l.m86088d().mo85148a();
        this.f82499f = abstractC15637aMo85148a;
        AbstractC15637a<PointF, PointF> abstractC15637aMo85148a2 = c17627l.m86089e().mo85148a();
        this.f82500g = abstractC15637aMo85148a2;
        C15640d c15640dMo85148a = c17627l.m86086b().mo85148a();
        this.f82501h = c15640dMo85148a;
        abstractC18014b.m87812j(abstractC15637aMo85148a);
        abstractC18014b.m87812j(abstractC15637aMo85148a2);
        abstractC18014b.m87812j(c15640dMo85148a);
        abstractC15637aMo85148a.m80250a(this);
        abstractC15637aMo85148a2.m80250a(this);
        c15640dMo85148a.m80250a(this);
    }

    /* JADX INFO: renamed from: h */
    private void m78926h() {
        this.f82504k = false;
        this.f82498e.invalidateSelf();
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        m78926h();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[SYNTHETIC] */
    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC15247c interfaceC15247c = list.get(i10);
            if (interfaceC15247c instanceof C15265u) {
                C15265u c15265u = (C15265u) interfaceC15247c;
                if (c15265u.m78938k() == C17635t.a.SIMULTANEOUSLY) {
                    this.f82502i.m78903a(c15265u);
                    c15265u.m78934c(this);
                } else if (interfaceC15247c instanceof C15261q) {
                    this.f82503j = ((C15261q) interfaceC15247c).m78931i();
                }
            } else if (interfaceC15247c instanceof C15261q) {
                this.f82503j = ((C15261q) interfaceC15247c).m78931i();
            }
        }
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: c */
    public void mo78895c(C16697e c16697e, int i10, List<C16697e> list, C16697e c16697e2) {
        C19226k.m92839k(c16697e, i10, list, c16697e2, this);
    }

    @Override // p432k7.InterfaceC15247c
    public String getName() {
        return this.f82496c;
    }

    @Override // p432k7.InterfaceC15257m
    public Path getPath() {
        AbstractC15637a<Float, Float> abstractC15637a;
        boolean z10 = this.f82504k;
        Path path = this.f82494a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.f82497d) {
            this.f82504k = true;
            return this.f82494a;
        }
        PointF pointFMo80257h = this.f82500g.mo80257h();
        float f10 = pointFMo80257h.x / 2.0f;
        float f11 = pointFMo80257h.y / 2.0f;
        AbstractC15637a<?, Float> abstractC15637a2 = this.f82501h;
        float fM80283r = abstractC15637a2 == null ? 0.0f : ((C15640d) abstractC15637a2).m80283r();
        if (fM80283r == LlmConfig.TEMPERATURE_MIN && (abstractC15637a = this.f82503j) != null) {
            fM80283r = Math.min(abstractC15637a.mo80257h().floatValue(), Math.min(f10, f11));
        }
        float fMin = Math.min(f10, f11);
        if (fM80283r > fMin) {
            fM80283r = fMin;
        }
        PointF pointFMo80257h2 = this.f82499f.mo80257h();
        this.f82494a.moveTo(pointFMo80257h2.x + f10, (pointFMo80257h2.y - f11) + fM80283r);
        this.f82494a.lineTo(pointFMo80257h2.x + f10, (pointFMo80257h2.y + f11) - fM80283r);
        if (fM80283r > LlmConfig.TEMPERATURE_MIN) {
            RectF rectF = this.f82495b;
            float f12 = pointFMo80257h2.x;
            float f13 = fM80283r * 2.0f;
            float f14 = pointFMo80257h2.y;
            rectF.set((f12 + f10) - f13, (f14 + f11) - f13, f12 + f10, f14 + f11);
            this.f82494a.arcTo(this.f82495b, LlmConfig.TEMPERATURE_MIN, 90.0f, false);
        }
        this.f82494a.lineTo((pointFMo80257h2.x - f10) + fM80283r, pointFMo80257h2.y + f11);
        if (fM80283r > LlmConfig.TEMPERATURE_MIN) {
            RectF rectF2 = this.f82495b;
            float f15 = pointFMo80257h2.x;
            float f16 = pointFMo80257h2.y;
            float f17 = fM80283r * 2.0f;
            rectF2.set(f15 - f10, (f16 + f11) - f17, (f15 - f10) + f17, f16 + f11);
            this.f82494a.arcTo(this.f82495b, 90.0f, 90.0f, false);
        }
        this.f82494a.lineTo(pointFMo80257h2.x - f10, (pointFMo80257h2.y - f11) + fM80283r);
        if (fM80283r > LlmConfig.TEMPERATURE_MIN) {
            RectF rectF3 = this.f82495b;
            float f18 = pointFMo80257h2.x;
            float f19 = pointFMo80257h2.y;
            float f20 = fM80283r * 2.0f;
            rectF3.set(f18 - f10, f19 - f11, (f18 - f10) + f20, (f19 - f11) + f20);
            this.f82494a.arcTo(this.f82495b, 180.0f, 90.0f, false);
        }
        this.f82494a.lineTo((pointFMo80257h2.x + f10) - fM80283r, pointFMo80257h2.y - f11);
        if (fM80283r > LlmConfig.TEMPERATURE_MIN) {
            RectF rectF4 = this.f82495b;
            float f21 = pointFMo80257h2.x;
            float f22 = fM80283r * 2.0f;
            float f23 = pointFMo80257h2.y;
            rectF4.set((f21 + f10) - f22, f23 - f11, f21 + f10, (f23 - f11) + f22);
            this.f82494a.arcTo(this.f82495b, 270.0f, 90.0f, false);
        }
        this.f82494a.close();
        this.f82502i.m78904b(this.f82494a);
        this.f82504k = true;
        return this.f82494a;
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        if (t10 == InterfaceC2560p0.f12074l) {
            this.f82500g.m80264o(c19679c);
        } else if (t10 == InterfaceC2560p0.f12076n) {
            this.f82499f.m80264o(c19679c);
        } else if (t10 == InterfaceC2560p0.f12075m) {
            this.f82501h.m80264o(c19679c);
        }
    }
}
