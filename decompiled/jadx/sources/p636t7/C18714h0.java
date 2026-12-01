package p636t7;

import android.graphics.PointF;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p490n6.C16412h0;
import p509o7.C16693a;
import p572q7.C17630o;
import p652u7.AbstractC18971c;
import p676v7.C19226k;

/* JADX INFO: renamed from: t7.h0 */
/* JADX INFO: loaded from: classes.dex */
public class C18714h0 implements InterfaceC18726n0<C17630o> {

    /* JADX INFO: renamed from: a */
    public static final C18714h0 f95105a = new C18714h0();

    /* JADX INFO: renamed from: b */
    public static final AbstractC18971c.a f95106b = AbstractC18971c.a.m92191a(C11807bt.f67028aL, C11807bt.f67027aK, C11807bt.f67025aI, "o");

    @Override // p636t7.InterfaceC18726n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C17630o mo90784a(AbstractC18971c abstractC18971c, float f10) throws IOException {
        if (abstractC18971c.mo92179a0() == AbstractC18971c.b.BEGIN_ARRAY) {
            abstractC18971c.mo92183g();
        }
        abstractC18971c.mo92185j();
        List<PointF> listM90848f = null;
        List<PointF> listM90848f2 = null;
        List<PointF> listM90848f3 = null;
        boolean zMo92189n = false;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95106b);
            if (iMo92181e0 == 0) {
                zMo92189n = abstractC18971c.mo92189n();
            } else if (iMo92181e0 == 1) {
                listM90848f = C18731s.m90848f(abstractC18971c, f10);
            } else if (iMo92181e0 == 2) {
                listM90848f2 = C18731s.m90848f(abstractC18971c, f10);
            } else if (iMo92181e0 != 3) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                listM90848f3 = C18731s.m90848f(abstractC18971c, f10);
            }
        }
        abstractC18971c.mo92187l();
        if (abstractC18971c.mo92179a0() == AbstractC18971c.b.END_ARRAY) {
            abstractC18971c.mo92186k();
        }
        if (listM90848f == null || listM90848f2 == null || listM90848f3 == null) {
            C16412h0.m82600a("Shape data was missing information.");
            return null;
        }
        if (listM90848f.isEmpty()) {
            return new C17630o(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listM90848f.size();
        PointF pointF = listM90848f.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = listM90848f.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new C16693a(C19226k.m92829a(listM90848f.get(i11), listM90848f3.get(i11)), C19226k.m92829a(pointF2, listM90848f2.get(i10)), pointF2));
        }
        if (zMo92189n) {
            PointF pointF3 = listM90848f.get(0);
            int i12 = size - 1;
            arrayList.add(new C16693a(C19226k.m92829a(listM90848f.get(i12), listM90848f3.get(i12)), C19226k.m92829a(pointF3, listM90848f2.get(0)), pointF3));
        }
        return new C17630o(pointF, zMo92189n, arrayList);
    }
}
