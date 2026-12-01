package p479mb;

import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.List;
import p412jb.C14814i;
import p436kb.AbstractC15274b;
import p436kb.AbstractC15279g;
import p494nb.InterfaceC16446b;
import p513ob.InterfaceC16736d;
import sb.C18448d;

/* JADX INFO: renamed from: mb.b */
/* JADX INFO: loaded from: classes3.dex */
public class C15942b<T extends InterfaceC16446b> implements InterfaceC15945e {

    /* JADX INFO: renamed from: a */
    public T f84469a;

    /* JADX INFO: renamed from: b */
    public List<C15943c> f84470b = new ArrayList();

    public C15942b(T t10) {
        this.f84469a = t10;
    }

    @Override // p479mb.InterfaceC15945e
    /* JADX INFO: renamed from: a */
    public C15943c mo81436a(float f10, float f11) {
        C18448d c18448dM81447j = m81447j(f10, f11);
        float f12 = (float) c18448dM81447j.f94074c;
        C18448d.m89488c(c18448dM81447j);
        return m81443f(f12, f10, f11);
    }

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
                C18448d c18448dM89504b = this.f84469a.getTransformer(interfaceC16736d.mo79046H()).m89504b(entry.getX(), entry.getY());
                arrayList.add(new C15943c(entry.getX(), entry.getY(), (float) c18448dM89504b.f94074c, (float) c18448dM89504b.f94075d, i10, interfaceC16736d.mo79046H()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public C15943c m81442c(List<C15943c> list, float f10, float f11, C14814i.a aVar, float f12) {
        C15943c c15943c = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            C15943c c15943c2 = list.get(i10);
            if (aVar == null || c15943c2.m81449b() == aVar) {
                float fMo81438e = mo81438e(f10, f11, c15943c2.m81453f(), c15943c2.m81455h());
                if (fMo81438e < f12) {
                    c15943c = c15943c2;
                    f12 = fMo81438e;
                }
            }
        }
        return c15943c;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC15274b mo81437d() {
        return this.f84469a.getData();
    }

    /* JADX INFO: renamed from: e */
    public float mo81438e(float f10, float f11, float f12, float f13) {
        return (float) Math.hypot(f10 - f12, f11 - f13);
    }

    /* JADX INFO: renamed from: f */
    public C15943c m81443f(float f10, float f11, float f12) {
        List<C15943c> listM81445h = m81445h(f10, f11, f12);
        if (listM81445h.isEmpty()) {
            return null;
        }
        C14814i.a aVar = C14814i.a.LEFT;
        float fM81446i = m81446i(listM81445h, f12, aVar);
        C14814i.a aVar2 = C14814i.a.RIGHT;
        return m81442c(listM81445h, f11, f12, fM81446i < m81446i(listM81445h, f12, aVar2) ? aVar : aVar2, this.f84469a.getMaxHighlightDistance());
    }

    /* JADX INFO: renamed from: g */
    public float m81444g(C15943c c15943c) {
        return c15943c.m81455h();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ob.d] */
    /* JADX INFO: renamed from: h */
    public List<C15943c> m81445h(float f10, float f11, float f12) {
        this.f84470b.clear();
        AbstractC15274b abstractC15274bMo81437d = mo81437d();
        if (abstractC15274bMo81437d == null) {
            return this.f84470b;
        }
        int iM79070f = abstractC15274bMo81437d.m79070f();
        for (int i10 = 0; i10 < iM79070f; i10++) {
            ?? Mo79069e = abstractC15274bMo81437d.mo79069e(i10);
            if (Mo79069e.mo79064y0()) {
                this.f84470b.addAll(mo81441b(Mo79069e, i10, f10, AbstractC15279g.a.CLOSEST));
            }
        }
        return this.f84470b;
    }

    /* JADX INFO: renamed from: i */
    public float m81446i(List<C15943c> list, float f10, C14814i.a aVar) {
        float f11 = Float.MAX_VALUE;
        for (int i10 = 0; i10 < list.size(); i10++) {
            C15943c c15943c = list.get(i10);
            if (c15943c.m81449b() == aVar) {
                float fAbs = Math.abs(m81444g(c15943c) - f10);
                if (fAbs < f11) {
                    f11 = fAbs;
                }
            }
        }
        return f11;
    }

    /* JADX INFO: renamed from: j */
    public C18448d m81447j(float f10, float f11) {
        return this.f84469a.getTransformer(C14814i.a.LEFT).m89506d(f10, f11);
    }
}
