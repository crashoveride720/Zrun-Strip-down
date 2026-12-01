package p281db;

import bb.InterfaceC1577f;
import com.github.gzuliyujiang.wheelpicker.widget.TimeWheelLayout;

/* JADX INFO: renamed from: db.b */
/* JADX INFO: loaded from: classes3.dex */
public class C13052b implements InterfaceC1577f {

    /* JADX INFO: renamed from: a */
    public final TimeWheelLayout f73545a;

    public C13052b(TimeWheelLayout timeWheelLayout) {
        this.f73545a = timeWheelLayout;
    }

    @Override // bb.InterfaceC1577f
    /* JADX INFO: renamed from: a */
    public String mo8237a(int i10) {
        StringBuilder sb2 = i10 < 10 ? new StringBuilder("0") : new StringBuilder("");
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // bb.InterfaceC1577f
    /* JADX INFO: renamed from: b */
    public String mo8238b(int i10) {
        if (this.f73545a.m44960p()) {
            if (i10 == 0) {
                i10 = 24;
            }
            if (i10 > 12) {
                i10 -= 12;
            }
        }
        StringBuilder sb2 = i10 < 10 ? new StringBuilder("0") : new StringBuilder("");
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // bb.InterfaceC1577f
    /* JADX INFO: renamed from: c */
    public String mo8239c(int i10) {
        StringBuilder sb2 = i10 < 10 ? new StringBuilder("0") : new StringBuilder("");
        sb2.append(i10);
        return sb2.toString();
    }
}
