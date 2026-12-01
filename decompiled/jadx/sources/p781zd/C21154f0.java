package p781zd;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: zd.f0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21154f0 {

    /* JADX INFO: renamed from: a */
    public final List f102801a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final List f102802b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final List f102803c = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final C21154f0 m98862a(String str, double d10, double d11) {
        List list;
        int i10 = 0;
        while (true) {
            list = this.f102801a;
            if (i10 >= list.size()) {
                break;
            }
            double dDoubleValue = ((Double) this.f102803c.get(i10)).doubleValue();
            double dDoubleValue2 = ((Double) this.f102802b.get(i10)).doubleValue();
            if (d10 < dDoubleValue || (dDoubleValue == d10 && d11 < dDoubleValue2)) {
                break;
            }
            i10++;
        }
        list.add(i10, str);
        this.f102803c.add(i10, Double.valueOf(d10));
        this.f102802b.add(i10, Double.valueOf(d11));
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final C21158g0 m98863b() {
        return new C21158g0(this, null);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List m98864c() {
        return this.f102801a;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List m98865d() {
        return this.f102802b;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ List m98866e() {
        return this.f102803c;
    }
}
