package p636t7;

import android.graphics.PointF;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import p509o7.C16694b;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.i */
/* JADX INFO: loaded from: classes.dex */
public class C18715i implements InterfaceC18726n0<C16694b> {

    /* JADX INFO: renamed from: a */
    public static final C18715i f95107a = new C18715i();

    /* JADX INFO: renamed from: b */
    public static final AbstractC18971c.a f95108b = AbstractC18971c.a.m92191a(C11807bt.f67031aO, "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", MapBundleKey.MapObjKey.OBJ_OFFSET, "ps", "sz");

    @Override // p636t7.InterfaceC18726n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C16694b mo90784a(AbstractC18971c abstractC18971c, float f10) throws IOException {
        C16694b.a aVar = C16694b.a.CENTER;
        abstractC18971c.mo92185j();
        C16694b.a aVar2 = aVar;
        String strMo92178W = null;
        String strMo92178W2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fMo92175D = 0.0f;
        float fMo92175D2 = 0.0f;
        float fMo92175D3 = 0.0f;
        float fMo92175D4 = 0.0f;
        int iMo92176F = 0;
        int iM90846d = 0;
        int iM90846d2 = 0;
        boolean zMo92189n = true;
        while (abstractC18971c.mo92188m()) {
            switch (abstractC18971c.mo92181e0(f95108b)) {
                case 0:
                    strMo92178W = abstractC18971c.mo92178W();
                    break;
                case 1:
                    strMo92178W2 = abstractC18971c.mo92178W();
                    break;
                case 2:
                    fMo92175D = (float) abstractC18971c.mo92175D();
                    break;
                case 3:
                    int iMo92176F2 = abstractC18971c.mo92176F();
                    aVar2 = C16694b.a.CENTER;
                    if (iMo92176F2 <= aVar2.ordinal() && iMo92176F2 >= 0) {
                        aVar2 = C16694b.a.values()[iMo92176F2];
                    }
                    break;
                case 4:
                    iMo92176F = abstractC18971c.mo92176F();
                    break;
                case 5:
                    fMo92175D2 = (float) abstractC18971c.mo92175D();
                    break;
                case 6:
                    fMo92175D3 = (float) abstractC18971c.mo92175D();
                    break;
                case 7:
                    iM90846d = C18731s.m90846d(abstractC18971c);
                    break;
                case 8:
                    iM90846d2 = C18731s.m90846d(abstractC18971c);
                    break;
                case 9:
                    fMo92175D4 = (float) abstractC18971c.mo92175D();
                    break;
                case 10:
                    zMo92189n = abstractC18971c.mo92189n();
                    break;
                case 11:
                    abstractC18971c.mo92183g();
                    PointF pointF3 = new PointF(((float) abstractC18971c.mo92175D()) * f10, ((float) abstractC18971c.mo92175D()) * f10);
                    abstractC18971c.mo92186k();
                    pointF = pointF3;
                    break;
                case 12:
                    abstractC18971c.mo92183g();
                    PointF pointF4 = new PointF(((float) abstractC18971c.mo92175D()) * f10, ((float) abstractC18971c.mo92175D()) * f10);
                    abstractC18971c.mo92186k();
                    pointF2 = pointF4;
                    break;
                default:
                    abstractC18971c.mo92182f0();
                    abstractC18971c.mo92184h0();
                    break;
            }
        }
        abstractC18971c.mo92187l();
        return new C16694b(strMo92178W, strMo92178W2, fMo92175D, aVar2, iMo92176F, fMo92175D2, fMo92175D3, iM90846d, iM90846d2, fMo92175D4, zMo92189n, pointF, pointF2);
    }
}
