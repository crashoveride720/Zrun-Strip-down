package p479mb;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.charts.PieRadarChartBase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: mb.g */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15947g<T extends PieRadarChartBase> implements InterfaceC15945e {

    /* JADX INFO: renamed from: a */
    public T f84481a;

    /* JADX INFO: renamed from: b */
    public List<C15943c> f84482b = new ArrayList();

    public AbstractC15947g(T t10) {
        this.f84481a = t10;
    }

    @Override // p479mb.InterfaceC15945e
    /* JADX INFO: renamed from: a */
    public C15943c mo81436a(float f10, float f11) {
        if (this.f84481a.m45053v(f10, f11) > this.f84481a.getRadius()) {
            return null;
        }
        float fM45054w = this.f84481a.m45054w(f10, f11);
        T t10 = this.f84481a;
        if (t10 instanceof PieChart) {
            fM45054w /= t10.getAnimator().m73709d();
        }
        int indexForAngle = this.f84481a.getIndexForAngle(fM45054w);
        if (indexForAngle < 0 || indexForAngle >= this.f84481a.getData().m79077m().mo79101v0()) {
            return null;
        }
        return mo81457b(indexForAngle, f10, f11);
    }

    /* JADX INFO: renamed from: b */
    public abstract C15943c mo81457b(int i10, float f10, float f11);
}
