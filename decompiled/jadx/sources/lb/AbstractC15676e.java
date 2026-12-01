package lb;

import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.data.RadarEntry;
import p412jb.AbstractC14806a;

/* JADX INFO: renamed from: lb.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15676e {
    /* JADX INFO: renamed from: a */
    public String m80382a(float f10, AbstractC14806a abstractC14806a) {
        return mo80378d(f10);
    }

    /* JADX INFO: renamed from: b */
    public String m80383b(BarEntry barEntry) {
        return mo80378d(barEntry.getY());
    }

    /* JADX INFO: renamed from: c */
    public String m80384c(float f10, BarEntry barEntry) {
        return mo80378d(f10);
    }

    /* JADX INFO: renamed from: d */
    public abstract String mo80378d(float f10);

    /* JADX INFO: renamed from: e */
    public String m80385e(float f10, PieEntry pieEntry) {
        return mo80378d(f10);
    }

    /* JADX INFO: renamed from: f */
    public String m80386f(Entry entry) {
        return mo80378d(entry.getY());
    }

    /* JADX INFO: renamed from: g */
    public String m80387g(RadarEntry radarEntry) {
        return mo80378d(radarEntry.getY());
    }
}
