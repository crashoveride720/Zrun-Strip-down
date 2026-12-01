package lb;

import java.text.DecimalFormat;

/* JADX INFO: renamed from: lb.a */
/* JADX INFO: loaded from: classes3.dex */
public class C15672a extends AbstractC15676e {

    /* JADX INFO: renamed from: a */
    public DecimalFormat f83762a;

    /* JADX INFO: renamed from: b */
    public int f83763b;

    public C15672a(int i10) {
        this.f83763b = i10;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 == 0) {
                stringBuffer.append(".");
            }
            stringBuffer.append("0");
        }
        this.f83762a = new DecimalFormat("###,###,###,##0" + stringBuffer.toString());
    }

    @Override // lb.AbstractC15676e
    /* JADX INFO: renamed from: d */
    public String mo80378d(float f10) {
        return this.f83762a.format(f10);
    }

    /* JADX INFO: renamed from: h */
    public int m80379h() {
        return this.f83763b;
    }
}
