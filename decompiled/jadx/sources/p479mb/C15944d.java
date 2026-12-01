package p479mb;

import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.List;
import p436kb.AbstractC15279g;
import p436kb.C15273a;
import p494nb.InterfaceC16445a;
import p513ob.InterfaceC16733a;
import p513ob.InterfaceC16736d;
import sb.C18448d;

/* JADX INFO: renamed from: mb.d */
/* JADX INFO: loaded from: classes3.dex */
public class C15944d extends C15941a {
    public C15944d(InterfaceC16445a interfaceC16445a) {
        super(interfaceC16445a);
    }

    @Override // p479mb.C15941a, p479mb.C15942b, p479mb.InterfaceC15945e
    /* JADX INFO: renamed from: a */
    public C15943c mo81436a(float f10, float f11) {
        C15273a barData = ((InterfaceC16445a) this.f84469a).getBarData();
        C18448d c18448dM81447j = m81447j(f11, f10);
        C15943c c15943cM81443f = m81443f((float) c18448dM81447j.f94075d, f11, f10);
        if (c15943cM81443f == null) {
            return null;
        }
        InterfaceC16733a interfaceC16733a = (InterfaceC16733a) barData.mo79069e(c15943cM81443f.m81450c());
        if (interfaceC16733a.m83801r0()) {
            return m81440l(c15943cM81443f, interfaceC16733a, (float) c18448dM81447j.f94075d, (float) c18448dM81447j.f94074c);
        }
        C18448d.m89488c(c18448dM81447j);
        return c15943cM81443f;
    }

    @Override // p479mb.C15942b
    /* JADX INFO: renamed from: b */
    public List<C15943c> mo81441b(InterfaceC16736d interfaceC16736d, int i10, float f10, AbstractC15279g.a aVar) {
        Entry entryMo79093Q;
        ArrayList arrayList = new ArrayList();
        List<Entry> listMo79086C = interfaceC16736d.mo79086C(f10);
        if (listMo79086C.size() == 0 && (entryMo79093Q = interfaceC16736d.mo79093Q(f10, Float.NaN, aVar)) != null) {
            listMo79086C = interfaceC16736d.mo79086C(entryMo79093Q.getX());
        }
        if (listMo79086C.size() != 0) {
            for (Entry entry : listMo79086C) {
                C18448d c18448dM89504b = ((InterfaceC16445a) this.f84469a).getTransformer(interfaceC16736d.mo79046H()).m89504b(entry.getY(), entry.getX());
                arrayList.add(new C15943c(entry.getX(), entry.getY(), (float) c18448dM89504b.f94074c, (float) c18448dM89504b.f94075d, i10, interfaceC16736d.mo79046H()));
            }
        }
        return arrayList;
    }

    @Override // p479mb.C15941a, p479mb.C15942b
    /* JADX INFO: renamed from: e */
    public float mo81438e(float f10, float f11, float f12, float f13) {
        return Math.abs(f11 - f13);
    }
}
