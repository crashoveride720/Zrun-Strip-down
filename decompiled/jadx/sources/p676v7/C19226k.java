package p676v7;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p432k7.InterfaceC15255k;
import p509o7.C16693a;
import p509o7.C16697e;
import p572q7.C17630o;

/* JADX INFO: renamed from: v7.k */
/* JADX INFO: loaded from: classes.dex */
public class C19226k {

    /* JADX INFO: renamed from: a */
    public static final PointF f97171a = new PointF();

    /* JADX INFO: renamed from: a */
    public static PointF m92829a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* JADX INFO: renamed from: b */
    public static float m92830b(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    /* JADX INFO: renamed from: c */
    public static int m92831c(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i12, i10));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m92832d(float f10, float f11, float f12) {
        return f10 >= f11 && f10 <= f12;
    }

    /* JADX INFO: renamed from: e */
    public static int m92833e(int i10, int i11) {
        int i12 = i10 / i11;
        return (((i10 ^ i11) >= 0) || i10 % i11 == 0) ? i12 : i12 - 1;
    }

    /* JADX INFO: renamed from: f */
    public static int m92834f(float f10, float f11) {
        return m92835g((int) f10, (int) f11);
    }

    /* JADX INFO: renamed from: g */
    public static int m92835g(int i10, int i11) {
        return i10 - (i11 * m92833e(i10, i11));
    }

    /* JADX INFO: renamed from: h */
    public static void m92836h(C17630o c17630o, Path path) {
        Path path2;
        path.reset();
        PointF pointFM86099b = c17630o.m86099b();
        path.moveTo(pointFM86099b.x, pointFM86099b.y);
        f97171a.set(pointFM86099b.x, pointFM86099b.y);
        int i10 = 0;
        while (i10 < c17630o.m86098a().size()) {
            C16693a c16693a = c17630o.m86098a().get(i10);
            PointF pointFM83544a = c16693a.m83544a();
            PointF pointFM83545b = c16693a.m83545b();
            PointF pointFM83546c = c16693a.m83546c();
            PointF pointF = f97171a;
            if (pointFM83544a.equals(pointF) && pointFM83545b.equals(pointFM83546c)) {
                path.lineTo(pointFM83546c.x, pointFM83546c.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFM83544a.x, pointFM83544a.y, pointFM83545b.x, pointFM83545b.y, pointFM83546c.x, pointFM83546c.y);
            }
            pointF.set(pointFM83546c.x, pointFM83546c.y);
            i10++;
            path = path2;
        }
        Path path3 = path;
        if (c17630o.m86101d()) {
            path3.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static float m92837i(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    /* JADX INFO: renamed from: j */
    public static int m92838j(int i10, int i11, float f10) {
        return (int) (i10 + (f10 * (i11 - i10)));
    }

    /* JADX INFO: renamed from: k */
    public static void m92839k(C16697e c16697e, int i10, List<C16697e> list, C16697e c16697e2, InterfaceC15255k interfaceC15255k) {
        if (c16697e.m83562c(interfaceC15255k.getName(), i10)) {
            list.add(c16697e2.m83560a(interfaceC15255k.getName()).m83568i(interfaceC15255k));
        }
    }
}
