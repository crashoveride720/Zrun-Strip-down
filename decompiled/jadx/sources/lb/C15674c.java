package lb;

import java.text.DecimalFormat;

/* JADX INFO: renamed from: lb.c */
/* JADX INFO: loaded from: classes3.dex */
public class C15674c extends AbstractC15676e {

    /* JADX INFO: renamed from: a */
    public DecimalFormat f83764a;

    /* JADX INFO: renamed from: b */
    public int f83765b;

    public C15674c(int i10) {
        m80381h(i10);
    }

    @Override // lb.AbstractC15676e
    /* JADX INFO: renamed from: d */
    public String mo80378d(float f10) {
        return this.f83764a.format(f10);
    }

    /* JADX INFO: renamed from: h */
    public void m80381h(int i10) {
        this.f83765b = i10;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 == 0) {
                stringBuffer.append(".");
            }
            stringBuffer.append("0");
        }
        this.f83764a = new DecimalFormat("###,###,###,##0" + stringBuffer.toString());
    }
}
