package p453l7;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p697w7.C19677a;
import p697w7.C19679c;

/* JADX INFO: renamed from: l7.j */
/* JADX INFO: loaded from: classes.dex */
public class C15646j extends AbstractC15643g<PointF> {

    /* JADX INFO: renamed from: i */
    public final PointF f83675i;

    /* JADX INFO: renamed from: j */
    public final float[] f83676j;

    /* JADX INFO: renamed from: k */
    public final float[] f83677k;

    /* JADX INFO: renamed from: l */
    public final PathMeasure f83678l;

    /* JADX INFO: renamed from: m */
    public C15645i f83679m;

    public C15646j(List<? extends C19677a<PointF>> list) {
        super(list);
        this.f83675i = new PointF();
        this.f83676j = new float[2];
        this.f83677k = new float[2];
        this.f83678l = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p453l7.AbstractC15637a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo80258i(C19677a<PointF> c19677a, float f10) {
        float f11;
        C15645i c15645i = (C15645i) c19677a;
        Path pathM80293k = c15645i.m80293k();
        C19679c<A> c19679c = this.f83649e;
        if (c19679c == 0 || c19677a.f98319h == null) {
            f11 = f10;
        } else {
            f11 = f10;
            PointF pointF = (PointF) c19679c.m94152b(c15645i.f98318g, c15645i.f98319h.floatValue(), (PointF) c15645i.f98313b, (PointF) c15645i.f98314c, m80254e(), f11, m80255f());
            if (pointF != null) {
                return pointF;
            }
        }
        if (pathM80293k == null) {
            return c19677a.f98313b;
        }
        if (this.f83679m != c15645i) {
            this.f83678l.setPath(pathM80293k, false);
            this.f83679m = c15645i;
        }
        float length = this.f83678l.getLength();
        float f12 = f11 * length;
        this.f83678l.getPosTan(f12, this.f83676j, this.f83677k);
        PointF pointF2 = this.f83675i;
        float[] fArr = this.f83676j;
        pointF2.set(fArr[0], fArr[1]);
        if (f12 < LlmConfig.TEMPERATURE_MIN) {
            PointF pointF3 = this.f83675i;
            float[] fArr2 = this.f83677k;
            pointF3.offset(fArr2[0] * f12, fArr2[1] * f12);
        } else if (f12 > length) {
            PointF pointF4 = this.f83675i;
            float[] fArr3 = this.f83677k;
            float f13 = f12 - length;
            pointF4.offset(fArr3[0] * f13, fArr3[1] * f13);
        }
        return this.f83675i;
    }
}
