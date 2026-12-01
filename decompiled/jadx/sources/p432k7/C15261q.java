package p432k7;

import android.graphics.PointF;
import com.airbnb.lottie.C2546i0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p453l7.AbstractC15637a;
import p509o7.C16693a;
import p572q7.C17629n;
import p572q7.C17630o;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: k7.q */
/* JADX INFO: loaded from: classes.dex */
public class C15261q implements InterfaceC15263s, AbstractC15637a.b {

    /* JADX INFO: renamed from: a */
    public final C2546i0 f82515a;

    /* JADX INFO: renamed from: b */
    public final String f82516b;

    /* JADX INFO: renamed from: c */
    public final AbstractC15637a<Float, Float> f82517c;

    /* JADX INFO: renamed from: d */
    public C17630o f82518d;

    public C15261q(C2546i0 c2546i0, AbstractC18014b abstractC18014b, C17629n c17629n) {
        this.f82515a = c2546i0;
        this.f82516b = c17629n.m86097c();
        AbstractC15637a<Float, Float> abstractC15637aMo85148a = c17629n.m86096b().mo85148a();
        this.f82517c = abstractC15637aMo85148a;
        abstractC18014b.m87812j(abstractC15637aMo85148a);
        abstractC15637aMo85148a.m80250a(this);
    }

    /* JADX INFO: renamed from: c */
    public static int m78927c(int i10, int i11) {
        int i12 = i10 / i11;
        return ((i10 ^ i11) >= 0 || i11 * i12 == i10) ? i12 : i12 - 1;
    }

    /* JADX INFO: renamed from: h */
    public static int m78928h(int i10, int i11) {
        return i10 - (m78927c(i10, i11) * i11);
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        this.f82515a.invalidateSelf();
    }

    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
    }

    @Override // p432k7.InterfaceC15263s
    /* JADX INFO: renamed from: e */
    public void mo78929e(AbstractC15637a.b bVar) {
        this.f82517c.m80250a(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
    @Override // p432k7.InterfaceC15263s
    /* JADX INFO: renamed from: f */
    public C17630o mo78930f(C17630o c17630o) {
        boolean z10;
        List<C16693a> listM86098a = c17630o.m86098a();
        if (listM86098a.size() > 2) {
            float fFloatValue = this.f82517c.mo80257h().floatValue();
            if (fFloatValue != LlmConfig.TEMPERATURE_MIN) {
                C17630o c17630oM78932j = m78932j(c17630o);
                c17630oM78932j.m86103f(c17630o.m86099b().x, c17630o.m86099b().y);
                List<C16693a> listM86098a2 = c17630oM78932j.m86098a();
                boolean zM86101d = c17630o.m86101d();
                int i10 = 0;
                int i11 = 0;
                while (i10 < listM86098a.size()) {
                    C16693a c16693a = listM86098a.get(i10);
                    C16693a c16693a2 = listM86098a.get(m78928h(i10 - 1, listM86098a.size()));
                    C16693a c16693a3 = listM86098a.get(m78928h(i10 - 2, listM86098a.size()));
                    PointF pointFM83546c = (i10 != 0 || zM86101d) ? c16693a2.m83546c() : c17630o.m86099b();
                    PointF pointFM83545b = (i10 != 0 || zM86101d) ? c16693a2.m83545b() : pointFM83546c;
                    PointF pointFM83544a = c16693a.m83544a();
                    PointF pointFM83546c2 = c16693a3.m83546c();
                    PointF pointFM83546c3 = c16693a.m83546c();
                    if (c17630o.m86101d()) {
                        z10 = false;
                    } else {
                        z10 = true;
                        if (i10 != 0 && i10 != listM86098a.size() - 1) {
                            z10 = false;
                        }
                    }
                    if (pointFM83545b.equals(pointFM83546c) && pointFM83544a.equals(pointFM83546c) && !z10) {
                        float f10 = pointFM83546c.x;
                        float f11 = f10 - pointFM83546c2.x;
                        float f12 = pointFM83546c.y;
                        float f13 = f12 - pointFM83546c2.y;
                        float f14 = pointFM83546c3.x - f10;
                        float f15 = pointFM83546c3.y - f12;
                        float fHypot = (float) Math.hypot(f11, f13);
                        float fHypot2 = (float) Math.hypot(f14, f15);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f16 = pointFM83546c.x;
                        float f17 = ((pointFM83546c2.x - f16) * fMin) + f16;
                        float f18 = pointFM83546c.y;
                        float f19 = ((pointFM83546c2.y - f18) * fMin) + f18;
                        float f20 = ((pointFM83546c3.x - f16) * fMin2) + f16;
                        float f21 = ((pointFM83546c3.y - f18) * fMin2) + f18;
                        float f22 = f17 - ((f17 - f16) * 0.5519f);
                        float f23 = f19 - ((f19 - f18) * 0.5519f);
                        float f24 = f20 - ((f20 - f16) * 0.5519f);
                        float f25 = f21 - ((f21 - f18) * 0.5519f);
                        C16693a c16693a4 = listM86098a2.get(m78928h(i11 - 1, listM86098a2.size()));
                        C16693a c16693a5 = listM86098a2.get(i11);
                        c16693a4.m83548e(f17, f19);
                        c16693a4.m83549f(f17, f19);
                        if (i10 == 0) {
                            c17630oM78932j.m86103f(f17, f19);
                        }
                        c16693a5.m83547d(f22, f23);
                        C16693a c16693a6 = listM86098a2.get(i11 + 1);
                        c16693a5.m83548e(f24, f25);
                        c16693a5.m83549f(f20, f21);
                        c16693a6.m83547d(f20, f21);
                        i11 += 2;
                    } else {
                        C16693a c16693a7 = listM86098a2.get(m78928h(i11 - 1, listM86098a2.size()));
                        C16693a c16693a8 = listM86098a2.get(i11);
                        c16693a7.m83548e(c16693a2.m83545b().x, c16693a2.m83545b().y);
                        c16693a7.m83549f(c16693a2.m83546c().x, c16693a2.m83546c().y);
                        c16693a8.m83547d(c16693a.m83544a().x, c16693a.m83544a().y);
                        i11++;
                    }
                    i10++;
                    listM86098a = listM86098a;
                }
                return c17630oM78932j;
            }
        }
        return c17630o;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC15637a<Float, Float> m78931i() {
        return this.f82517c;
    }

    /* JADX INFO: renamed from: j */
    public final C17630o m78932j(C17630o c17630o) {
        List<C16693a> listM86098a = c17630o.m86098a();
        boolean zM86101d = c17630o.m86101d();
        int size = listM86098a.size() - 1;
        int i10 = 0;
        while (size >= 0) {
            C16693a c16693a = listM86098a.get(size);
            C16693a c16693a2 = listM86098a.get(m78928h(size - 1, listM86098a.size()));
            PointF pointFM83546c = (size != 0 || zM86101d) ? c16693a2.m83546c() : c17630o.m86099b();
            i10 = (((size != 0 || zM86101d) ? c16693a2.m83545b() : pointFM83546c).equals(pointFM83546c) && c16693a.m83544a().equals(pointFM83546c) && !(!c17630o.m86101d() && (size == 0 || size == listM86098a.size() - 1))) ? i10 + 2 : i10 + 1;
            size--;
        }
        C17630o c17630o2 = this.f82518d;
        if (c17630o2 == null || c17630o2.m86098a().size() != i10) {
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new C16693a());
            }
            this.f82518d = new C17630o(new PointF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN), false, arrayList);
        }
        this.f82518d.m86102e(zM86101d);
        return this.f82518d;
    }
}
