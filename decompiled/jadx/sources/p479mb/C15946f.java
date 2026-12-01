package p479mb;

import com.github.mikephil.charting.charts.PieChart;
import p436kb.C15284l;
import p513ob.InterfaceC16740h;

/* JADX INFO: renamed from: mb.f */
/* JADX INFO: loaded from: classes3.dex */
public class C15946f extends AbstractC15947g<PieChart> {
    public C15946f(PieChart pieChart) {
        super(pieChart);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p479mb.AbstractC15947g
    /* JADX INFO: renamed from: b */
    public C15943c mo81457b(int i10, float f10, float f11) {
        InterfaceC16740h interfaceC16740hM79130u = ((C15284l) ((PieChart) this.f84481a).getData()).m79130u();
        return new C15943c(i10, interfaceC16740hM79130u.mo79100s(i10).getY(), f10, f11, 0, interfaceC16740hM79130u.mo79046H());
    }
}
