package p636t7;

import android.graphics.PointF;
import com.baidu.p055ar.C2968b0;
import java.io.IOException;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.b0 */
/* JADX INFO: loaded from: classes.dex */
public class C18702b0 implements InterfaceC18726n0<PointF> {

    /* JADX INFO: renamed from: a */
    public static final C18702b0 f95092a = new C18702b0();

    @Override // p636t7.InterfaceC18726n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo90784a(AbstractC18971c abstractC18971c, float f10) throws IOException {
        AbstractC18971c.b bVarMo92179a0 = abstractC18971c.mo92179a0();
        if (bVarMo92179a0 != AbstractC18971c.b.BEGIN_ARRAY && bVarMo92179a0 != AbstractC18971c.b.BEGIN_OBJECT) {
            if (bVarMo92179a0 != AbstractC18971c.b.NUMBER) {
                C2968b0.m13077a("Cannot convert json to point. Next token is ", bVarMo92179a0);
                return null;
            }
            PointF pointF = new PointF(((float) abstractC18971c.mo92175D()) * f10, ((float) abstractC18971c.mo92175D()) * f10);
            while (abstractC18971c.mo92188m()) {
                abstractC18971c.mo92184h0();
            }
            return pointF;
        }
        return C18731s.m90847e(abstractC18971c, f10);
    }
}
