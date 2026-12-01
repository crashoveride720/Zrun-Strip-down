package p432k7;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.InterfaceC2560p0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p453l7.AbstractC15637a;
import p509o7.C16697e;
import p572q7.C17617b;
import p572q7.C17635t;
import p598r7.AbstractC18014b;
import p676v7.C19226k;
import p697w7.C19679c;

/* JADX INFO: renamed from: k7.f */
/* JADX INFO: loaded from: classes.dex */
public class C15250f implements InterfaceC15257m, AbstractC15637a.b, InterfaceC15255k {

    /* JADX INFO: renamed from: b */
    public final String f82418b;

    /* JADX INFO: renamed from: c */
    public final C2546i0 f82419c;

    /* JADX INFO: renamed from: d */
    public final AbstractC15637a<?, PointF> f82420d;

    /* JADX INFO: renamed from: e */
    public final AbstractC15637a<?, PointF> f82421e;

    /* JADX INFO: renamed from: f */
    public final C17617b f82422f;

    /* JADX INFO: renamed from: h */
    public boolean f82424h;

    /* JADX INFO: renamed from: a */
    public final Path f82417a = new Path();

    /* JADX INFO: renamed from: g */
    public final C15246b f82423g = new C15246b();

    public C15250f(C2546i0 c2546i0, AbstractC18014b abstractC18014b, C17617b c17617b) {
        this.f82418b = c17617b.m86027b();
        this.f82419c = c2546i0;
        AbstractC15637a<PointF, PointF> abstractC15637aMo85148a = c17617b.m86029d().mo85148a();
        this.f82420d = abstractC15637aMo85148a;
        AbstractC15637a<PointF, PointF> abstractC15637aMo85148a2 = c17617b.m86028c().mo85148a();
        this.f82421e = abstractC15637aMo85148a2;
        this.f82422f = c17617b;
        abstractC18014b.m87812j(abstractC15637aMo85148a);
        abstractC18014b.m87812j(abstractC15637aMo85148a2);
        abstractC15637aMo85148a.m80250a(this);
        abstractC15637aMo85148a2.m80250a(this);
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        m78911h();
    }

    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC15247c interfaceC15247c = list.get(i10);
            if (interfaceC15247c instanceof C15265u) {
                C15265u c15265u = (C15265u) interfaceC15247c;
                if (c15265u.m78938k() == C17635t.a.SIMULTANEOUSLY) {
                    this.f82423g.m78903a(c15265u);
                    c15265u.m78934c(this);
                }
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
        return this.f82418b;
    }

    @Override // p432k7.InterfaceC15257m
    public Path getPath() {
        boolean z10 = this.f82424h;
        Path path = this.f82417a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.f82422f.m86030e()) {
            this.f82424h = true;
            return this.f82417a;
        }
        PointF pointFMo80257h = this.f82420d.mo80257h();
        float f10 = pointFMo80257h.x / 2.0f;
        float f11 = pointFMo80257h.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = 0.55228f * f11;
        this.f82417a.reset();
        boolean zM86031f = this.f82422f.m86031f();
        Path path2 = this.f82417a;
        if (zM86031f) {
            float f14 = -f11;
            path2.moveTo(LlmConfig.TEMPERATURE_MIN, f14);
            Path path3 = this.f82417a;
            float f15 = LlmConfig.TEMPERATURE_MIN - f12;
            float f16 = -f10;
            float f17 = LlmConfig.TEMPERATURE_MIN - f13;
            path3.cubicTo(f15, f14, f16, f17, f16, LlmConfig.TEMPERATURE_MIN);
            Path path4 = this.f82417a;
            float f18 = f13 + LlmConfig.TEMPERATURE_MIN;
            path4.cubicTo(f16, f18, f15, f11, LlmConfig.TEMPERATURE_MIN, f11);
            Path path5 = this.f82417a;
            float f19 = f12 + LlmConfig.TEMPERATURE_MIN;
            path5.cubicTo(f19, f11, f10, f18, f10, LlmConfig.TEMPERATURE_MIN);
            this.f82417a.cubicTo(f10, f17, f19, f14, LlmConfig.TEMPERATURE_MIN, f14);
        } else {
            float f20 = -f11;
            path2.moveTo(LlmConfig.TEMPERATURE_MIN, f20);
            Path path6 = this.f82417a;
            float f21 = f12 + LlmConfig.TEMPERATURE_MIN;
            float f22 = LlmConfig.TEMPERATURE_MIN - f13;
            path6.cubicTo(f21, f20, f10, f22, f10, LlmConfig.TEMPERATURE_MIN);
            Path path7 = this.f82417a;
            float f23 = f13 + LlmConfig.TEMPERATURE_MIN;
            path7.cubicTo(f10, f23, f21, f11, LlmConfig.TEMPERATURE_MIN, f11);
            Path path8 = this.f82417a;
            float f24 = LlmConfig.TEMPERATURE_MIN - f12;
            float f25 = -f10;
            path8.cubicTo(f24, f11, f25, f23, f25, LlmConfig.TEMPERATURE_MIN);
            this.f82417a.cubicTo(f25, f22, f24, f20, LlmConfig.TEMPERATURE_MIN, f20);
        }
        PointF pointFMo80257h2 = this.f82421e.mo80257h();
        this.f82417a.offset(pointFMo80257h2.x, pointFMo80257h2.y);
        this.f82417a.close();
        this.f82423g.m78904b(this.f82417a);
        this.f82424h = true;
        return this.f82417a;
    }

    /* JADX INFO: renamed from: h */
    public final void m78911h() {
        this.f82424h = false;
        this.f82419c.invalidateSelf();
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        if (t10 == InterfaceC2560p0.f12073k) {
            this.f82420d.m80264o(c19679c);
        } else if (t10 == InterfaceC2560p0.f12076n) {
            this.f82421e.m80264o(c19679c);
        }
    }
}
