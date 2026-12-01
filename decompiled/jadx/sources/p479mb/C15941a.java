package p479mb;

import com.github.mikephil.charting.data.BarEntry;
import p436kb.AbstractC15274b;
import p494nb.InterfaceC16445a;
import p513ob.InterfaceC16733a;
import sb.C18448d;

/* JADX INFO: renamed from: mb.a */
/* JADX INFO: loaded from: classes3.dex */
public class C15941a extends C15942b<InterfaceC16445a> {
    public C15941a(InterfaceC16445a interfaceC16445a) {
        super(interfaceC16445a);
    }

    @Override // p479mb.C15942b, p479mb.InterfaceC15945e
    /* JADX INFO: renamed from: a */
    public C15943c mo81436a(float f10, float f11) {
        C15943c c15943cMo81436a = super.mo81436a(f10, f11);
        if (c15943cMo81436a == null) {
            return null;
        }
        C18448d c18448dM81447j = m81447j(f10, f11);
        InterfaceC16733a interfaceC16733a = (InterfaceC16733a) ((InterfaceC16445a) this.f84469a).getBarData().mo79069e(c15943cMo81436a.m81450c());
        if (interfaceC16733a.m83801r0()) {
            return m81440l(c15943cMo81436a, interfaceC16733a, (float) c18448dM81447j.f94074c, (float) c18448dM81447j.f94075d);
        }
        C18448d.m89488c(c18448dM81447j);
        return c15943cMo81436a;
    }

    @Override // p479mb.C15942b
    /* JADX INFO: renamed from: d */
    public AbstractC15274b mo81437d() {
        return ((InterfaceC16445a) this.f84469a).getBarData();
    }

    @Override // p479mb.C15942b
    /* JADX INFO: renamed from: e */
    public float mo81438e(float f10, float f11, float f12, float f13) {
        return Math.abs(f10 - f12);
    }

    /* JADX INFO: renamed from: k */
    public int m81439k(C15949i[] c15949iArr, float f10) {
        if (c15949iArr != null && c15949iArr.length != 0) {
            int i10 = 0;
            for (C15949i c15949i : c15949iArr) {
                if (c15949i.m81459a(f10)) {
                    return i10;
                }
                i10++;
            }
            int iMax = Math.max(c15949iArr.length - 1, 0);
            if (f10 > c15949iArr[iMax].f84484b) {
                return iMax;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public C15943c m81440l(C15943c c15943c, InterfaceC16733a interfaceC16733a, float f10, float f11) {
        BarEntry barEntry = (BarEntry) interfaceC16733a.mo79095U(f10, f11);
        if (barEntry == null) {
            return null;
        }
        if (barEntry.getYVals() == null) {
            return c15943c;
        }
        C15949i[] ranges = barEntry.getRanges();
        if (ranges.length <= 0) {
            return null;
        }
        int iM81439k = m81439k(ranges, f11);
        C18448d c18448dM89504b = ((InterfaceC16445a) this.f84469a).getTransformer(interfaceC16733a.mo79046H()).m89504b(c15943c.m81452e(), ranges[iM81439k].f84484b);
        C15943c c15943c2 = new C15943c(barEntry.getX(), barEntry.getY(), (float) c18448dM89504b.f94074c, (float) c18448dM89504b.f94075d, c15943c.m81450c(), iM81439k, c15943c.m81449b());
        C18448d.m89488c(c18448dM89504b);
        return c15943c2;
    }
}
