package p453l7;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.C2547j;
import p676v7.C19239x;
import p697w7.C19677a;

/* JADX INFO: renamed from: l7.i */
/* JADX INFO: loaded from: classes.dex */
public class C15645i extends C19677a<PointF> {

    /* JADX INFO: renamed from: q */
    public Path f83673q;

    /* JADX INFO: renamed from: r */
    public final C19677a<PointF> f83674r;

    public C15645i(C2547j c2547j, C19677a<PointF> c19677a) {
        super(c2547j, c19677a.f98313b, c19677a.f98314c, c19677a.f98315d, c19677a.f98316e, c19677a.f98317f, c19677a.f98318g, c19677a.f98319h);
        this.f83674r = c19677a;
        m80292j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public void m80292j() {
        T t10;
        T t11;
        T t12 = this.f98314c;
        boolean z10 = (t12 == 0 || (t11 = this.f98313b) == 0 || !((PointF) t11).equals(((PointF) t12).x, ((PointF) t12).y)) ? false : true;
        T t13 = this.f98313b;
        if (t13 == 0 || (t10 = this.f98314c) == 0 || z10) {
            return;
        }
        C19677a<PointF> c19677a = this.f83674r;
        this.f83673q = C19239x.m92870d((PointF) t13, (PointF) t10, c19677a.f98326o, c19677a.f98327p);
    }

    /* JADX INFO: renamed from: k */
    public Path m80293k() {
        return this.f83673q;
    }
}
