package p453l7;

import android.graphics.PointF;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Collections;
import p697w7.C19677a;
import p697w7.C19679c;

/* JADX INFO: renamed from: l7.n */
/* JADX INFO: loaded from: classes.dex */
public class C15650n extends AbstractC15637a<PointF, PointF> {

    /* JADX INFO: renamed from: i */
    public final PointF f83687i;

    /* JADX INFO: renamed from: j */
    public final PointF f83688j;

    /* JADX INFO: renamed from: k */
    public final AbstractC15637a<Float, Float> f83689k;

    /* JADX INFO: renamed from: l */
    public final AbstractC15637a<Float, Float> f83690l;

    /* JADX INFO: renamed from: m */
    public C19679c<Float> f83691m;

    /* JADX INFO: renamed from: n */
    public C19679c<Float> f83692n;

    public C15650n(AbstractC15637a<Float, Float> abstractC15637a, AbstractC15637a<Float, Float> abstractC15637a2) {
        super(Collections.EMPTY_LIST);
        this.f83687i = new PointF();
        this.f83688j = new PointF();
        this.f83689k = abstractC15637a;
        this.f83690l = abstractC15637a2;
        mo80263n(m80255f());
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: n */
    public void mo80263n(float f10) {
        this.f83689k.mo80263n(f10);
        this.f83690l.mo80263n(f10);
        this.f83687i.set(this.f83689k.mo80257h().floatValue(), this.f83690l.mo80257h().floatValue());
        for (int i10 = 0; i10 < this.f83645a.size(); i10++) {
            this.f83645a.get(i10).mo78893a();
        }
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo80257h() {
        return mo80258i(null, LlmConfig.TEMPERATURE_MIN);
    }

    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF mo80258i(C19677a<PointF> c19677a, float f10) {
        Float fM94152b;
        C19677a<Float> c19677aM80251b;
        C19677a<Float> c19677aM80251b2;
        Float fM94152b2 = null;
        if (this.f83691m == null || (c19677aM80251b2 = this.f83689k.m80251b()) == null) {
            fM94152b = null;
        } else {
            Float f11 = c19677aM80251b2.f98319h;
            C19679c<Float> c19679c = this.f83691m;
            float f12 = c19677aM80251b2.f98318g;
            fM94152b = c19679c.m94152b(f12, f11 == null ? f12 : f11.floatValue(), c19677aM80251b2.f98313b, c19677aM80251b2.f98314c, this.f83689k.m80253d(), this.f83689k.m80254e(), this.f83689k.m80255f());
        }
        if (this.f83692n != null && (c19677aM80251b = this.f83690l.m80251b()) != null) {
            Float f13 = c19677aM80251b.f98319h;
            C19679c<Float> c19679c2 = this.f83692n;
            float f14 = c19677aM80251b.f98318g;
            fM94152b2 = c19679c2.m94152b(f14, f13 == null ? f14 : f13.floatValue(), c19677aM80251b.f98313b, c19677aM80251b.f98314c, this.f83690l.m80253d(), this.f83690l.m80254e(), this.f83690l.m80255f());
        }
        PointF pointF = this.f83688j;
        if (fM94152b == null) {
            pointF.set(this.f83687i.x, LlmConfig.TEMPERATURE_MIN);
        } else {
            pointF.set(fM94152b.floatValue(), LlmConfig.TEMPERATURE_MIN);
        }
        PointF pointF2 = this.f83688j;
        if (fM94152b2 == null) {
            pointF2.set(pointF2.x, this.f83687i.y);
        } else {
            pointF2.set(pointF2.x, fM94152b2.floatValue());
        }
        return this.f83688j;
    }

    /* JADX INFO: renamed from: t */
    public void m80302t(C19679c<Float> c19679c) {
        C19679c<Float> c19679c2 = this.f83691m;
        if (c19679c2 != null) {
            c19679c2.m94153c(null);
        }
        this.f83691m = c19679c;
        if (c19679c != null) {
            c19679c.m94153c(this);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m80303u(C19679c<Float> c19679c) {
        C19679c<Float> c19679c2 = this.f83692n;
        if (c19679c2 != null) {
            c19679c2.m94153c(null);
        }
        this.f83692n = c19679c;
        if (c19679c != null) {
            c19679c.m94153c(this);
        }
    }
}
