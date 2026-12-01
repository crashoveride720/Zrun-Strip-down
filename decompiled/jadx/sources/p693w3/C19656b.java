package p693w3;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import p567q2.C17593z;
import p631t2.C18613h0;
import p672v3.AbstractC19205c;
import p672v3.C19204b;

/* JADX INFO: renamed from: w3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C19656b extends AbstractC19205c {
    /* JADX INFO: renamed from: c */
    public static C17593z m94075c(C18613h0 c18613h0) {
        c18613h0.m90075r(12);
        int iM90061d = (c18613h0.m90061d() + c18613h0.m90065h(12)) - 4;
        c18613h0.m90075r(44);
        c18613h0.m90076s(c18613h0.m90065h(12));
        c18613h0.m90075r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM90069l = null;
            if (c18613h0.m90061d() >= iM90061d) {
                break;
            }
            c18613h0.m90075r(48);
            int iM90065h = c18613h0.m90065h(8);
            c18613h0.m90075r(4);
            int iM90061d2 = c18613h0.m90061d() + c18613h0.m90065h(12);
            String strM90069l2 = null;
            while (c18613h0.m90061d() < iM90061d2) {
                int iM90065h2 = c18613h0.m90065h(8);
                int iM90065h3 = c18613h0.m90065h(8);
                int iM90061d3 = c18613h0.m90061d() + iM90065h3;
                if (iM90065h2 == 2) {
                    int iM90065h4 = c18613h0.m90065h(16);
                    c18613h0.m90075r(8);
                    if (iM90065h4 == 3) {
                        while (c18613h0.m90061d() < iM90061d3) {
                            strM90069l = c18613h0.m90069l(c18613h0.m90065h(8), StandardCharsets.US_ASCII);
                            int iM90065h5 = c18613h0.m90065h(8);
                            for (int i10 = 0; i10 < iM90065h5; i10++) {
                                c18613h0.m90076s(c18613h0.m90065h(8));
                            }
                        }
                    }
                } else if (iM90065h2 == 21) {
                    strM90069l2 = c18613h0.m90069l(iM90065h3, StandardCharsets.US_ASCII);
                }
                c18613h0.m90073p(iM90061d3 * 8);
            }
            c18613h0.m90073p(iM90061d2 * 8);
            if (strM90069l != null && strM90069l2 != null) {
                arrayList.add(new C19655a(iM90065h, strM90069l.concat(strM90069l2)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C17593z(arrayList);
    }

    @Override // p672v3.AbstractC19205c
    /* JADX INFO: renamed from: b */
    public C17593z mo687b(C19204b c19204b, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m94075c(new C18613h0(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
