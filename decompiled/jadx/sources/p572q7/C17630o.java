package p572q7;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import p509o7.C16693a;
import p676v7.C19220e;
import p676v7.C19226k;

/* JADX INFO: renamed from: q7.o */
/* JADX INFO: loaded from: classes.dex */
public class C17630o {

    /* JADX INFO: renamed from: a */
    public final List<C16693a> f90118a;

    /* JADX INFO: renamed from: b */
    public PointF f90119b;

    /* JADX INFO: renamed from: c */
    public boolean f90120c;

    public C17630o(PointF pointF, boolean z10, List<C16693a> list) {
        this.f90119b = pointF;
        this.f90120c = z10;
        this.f90118a = new ArrayList(list);
    }

    /* JADX INFO: renamed from: a */
    public List<C16693a> m86098a() {
        return this.f90118a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m86099b() {
        return this.f90119b;
    }

    /* JADX INFO: renamed from: c */
    public void m86100c(C17630o c17630o, C17630o c17630o2, float f10) {
        if (this.f90119b == null) {
            this.f90119b = new PointF();
        }
        this.f90120c = c17630o.m86101d() || c17630o2.m86101d();
        if (c17630o.m86098a().size() != c17630o2.m86098a().size()) {
            C19220e.m92798c("Curves must have the same number of control points. Shape 1: " + c17630o.m86098a().size() + "\tShape 2: " + c17630o2.m86098a().size());
        }
        int iMin = Math.min(c17630o.m86098a().size(), c17630o2.m86098a().size());
        int size = this.f90118a.size();
        List<C16693a> list = this.f90118a;
        if (size < iMin) {
            for (int size2 = list.size(); size2 < iMin; size2++) {
                this.f90118a.add(new C16693a());
            }
        } else if (list.size() > iMin) {
            for (int size3 = this.f90118a.size() - 1; size3 >= iMin; size3--) {
                List<C16693a> list2 = this.f90118a;
                list2.remove(list2.size() - 1);
            }
        }
        PointF pointFM86099b = c17630o.m86099b();
        PointF pointFM86099b2 = c17630o2.m86099b();
        m86103f(C19226k.m92837i(pointFM86099b.x, pointFM86099b2.x, f10), C19226k.m92837i(pointFM86099b.y, pointFM86099b2.y, f10));
        for (int size4 = this.f90118a.size() - 1; size4 >= 0; size4--) {
            C16693a c16693a = c17630o.m86098a().get(size4);
            C16693a c16693a2 = c17630o2.m86098a().get(size4);
            PointF pointFM83544a = c16693a.m83544a();
            PointF pointFM83545b = c16693a.m83545b();
            PointF pointFM83546c = c16693a.m83546c();
            PointF pointFM83544a2 = c16693a2.m83544a();
            PointF pointFM83545b2 = c16693a2.m83545b();
            PointF pointFM83546c2 = c16693a2.m83546c();
            this.f90118a.get(size4).m83547d(C19226k.m92837i(pointFM83544a.x, pointFM83544a2.x, f10), C19226k.m92837i(pointFM83544a.y, pointFM83544a2.y, f10));
            this.f90118a.get(size4).m83548e(C19226k.m92837i(pointFM83545b.x, pointFM83545b2.x, f10), C19226k.m92837i(pointFM83545b.y, pointFM83545b2.y, f10));
            this.f90118a.get(size4).m83549f(C19226k.m92837i(pointFM83546c.x, pointFM83546c2.x, f10), C19226k.m92837i(pointFM83546c.y, pointFM83546c2.y, f10));
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m86101d() {
        return this.f90120c;
    }

    /* JADX INFO: renamed from: e */
    public void m86102e(boolean z10) {
        this.f90120c = z10;
    }

    /* JADX INFO: renamed from: f */
    public void m86103f(float f10, float f11) {
        if (this.f90119b == null) {
            this.f90119b = new PointF();
        }
        this.f90119b.set(f10, f11);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f90118a.size() + "closed=" + this.f90120c + '}';
    }

    public C17630o() {
        this.f90118a = new ArrayList();
    }
}
