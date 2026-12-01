package p436kb;

import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p412jb.C14814i;
import p479mb.C15943c;
import p513ob.InterfaceC16736d;

/* JADX INFO: renamed from: kb.f */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15278f<T extends InterfaceC16736d<? extends Entry>> {

    /* JADX INFO: renamed from: a */
    public float f82641a;

    /* JADX INFO: renamed from: b */
    public float f82642b;

    /* JADX INFO: renamed from: c */
    public float f82643c;

    /* JADX INFO: renamed from: d */
    public float f82644d;

    /* JADX INFO: renamed from: e */
    public float f82645e;

    /* JADX INFO: renamed from: f */
    public float f82646f;

    /* JADX INFO: renamed from: g */
    public float f82647g;

    /* JADX INFO: renamed from: h */
    public float f82648h;

    /* JADX INFO: renamed from: i */
    public List<T> f82649i;

    public AbstractC15278f(T... tArr) {
        this.f82641a = -3.4028235E38f;
        this.f82642b = Float.MAX_VALUE;
        this.f82643c = -3.4028235E38f;
        this.f82644d = Float.MAX_VALUE;
        this.f82645e = -3.4028235E38f;
        this.f82646f = Float.MAX_VALUE;
        this.f82647g = -3.4028235E38f;
        this.f82648h = Float.MAX_VALUE;
        this.f82649i = m79065a(tArr);
        m79084t();
    }

    /* JADX INFO: renamed from: a */
    public final List<T> m79065a(T[] tArr) {
        ArrayList arrayList = new ArrayList();
        for (T t10 : tArr) {
            arrayList.add(t10);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public void m79066b() {
        List<T> list = this.f82649i;
        if (list == null) {
            return;
        }
        this.f82641a = -3.4028235E38f;
        this.f82642b = Float.MAX_VALUE;
        this.f82643c = -3.4028235E38f;
        this.f82644d = Float.MAX_VALUE;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m79067c(it.next());
        }
        this.f82645e = -3.4028235E38f;
        this.f82646f = Float.MAX_VALUE;
        this.f82647g = -3.4028235E38f;
        this.f82648h = Float.MAX_VALUE;
        InterfaceC16736d interfaceC16736dM79075k = m79075k(this.f82649i);
        if (interfaceC16736dM79075k != null) {
            this.f82645e = interfaceC16736dM79075k.mo79096d();
            this.f82646f = interfaceC16736dM79075k.mo79098m();
            for (T t10 : this.f82649i) {
                if (t10.mo79046H() == C14814i.a.LEFT) {
                    if (t10.mo79098m() < this.f82646f) {
                        this.f82646f = t10.mo79098m();
                    }
                    if (t10.mo79096d() > this.f82645e) {
                        this.f82645e = t10.mo79096d();
                    }
                }
            }
        }
        InterfaceC16736d interfaceC16736dM79076l = m79076l(this.f82649i);
        if (interfaceC16736dM79076l != null) {
            this.f82647g = interfaceC16736dM79076l.mo79096d();
            this.f82648h = interfaceC16736dM79076l.mo79098m();
            for (T t11 : this.f82649i) {
                if (t11.mo79046H() == C14814i.a.RIGHT) {
                    if (t11.mo79098m() < this.f82648h) {
                        this.f82648h = t11.mo79098m();
                    }
                    if (t11.mo79096d() > this.f82647g) {
                        this.f82647g = t11.mo79096d();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m79067c(T t10) {
        if (this.f82641a < t10.mo79096d()) {
            this.f82641a = t10.mo79096d();
        }
        if (this.f82642b > t10.mo79098m()) {
            this.f82642b = t10.mo79098m();
        }
        if (this.f82643c < t10.mo79099p0()) {
            this.f82643c = t10.mo79099p0();
        }
        if (this.f82644d > t10.mo79094R()) {
            this.f82644d = t10.mo79094R();
        }
        if (t10.mo79046H() == C14814i.a.LEFT) {
            if (this.f82645e < t10.mo79096d()) {
                this.f82645e = t10.mo79096d();
            }
            if (this.f82646f > t10.mo79098m()) {
                this.f82646f = t10.mo79098m();
                return;
            }
            return;
        }
        if (this.f82647g < t10.mo79096d()) {
            this.f82647g = t10.mo79096d();
        }
        if (this.f82648h > t10.mo79098m()) {
            this.f82648h = t10.mo79098m();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m79068d(float f10, float f11) {
        Iterator<T> it = this.f82649i.iterator();
        while (it.hasNext()) {
            it.next().mo79085B(f10, f11);
        }
        m79066b();
    }

    /* JADX INFO: renamed from: e */
    public T mo79069e(int i10) {
        List<T> list = this.f82649i;
        if (list == null || i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return this.f82649i.get(i10);
    }

    /* JADX INFO: renamed from: f */
    public int m79070f() {
        List<T> list = this.f82649i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: g */
    public T m79071g(Entry entry) {
        if (entry == null) {
            return null;
        }
        for (int i10 = 0; i10 < this.f82649i.size(); i10++) {
            T t10 = this.f82649i.get(i10);
            for (int i11 = 0; i11 < t10.mo79101v0(); i11++) {
                if (entry.equalTo(t10.mo79095U(entry.getX(), entry.getY()))) {
                    return t10;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public List<T> m79072h() {
        return this.f82649i;
    }

    /* JADX INFO: renamed from: i */
    public int m79073i() {
        Iterator<T> it = this.f82649i.iterator();
        int iMo79101v0 = 0;
        while (it.hasNext()) {
            iMo79101v0 += it.next().mo79101v0();
        }
        return iMo79101v0;
    }

    /* JADX INFO: renamed from: j */
    public Entry mo79074j(C15943c c15943c) {
        if (c15943c.m81450c() >= this.f82649i.size()) {
            return null;
        }
        return this.f82649i.get(c15943c.m81450c()).mo79095U(c15943c.m81452e(), c15943c.m81454g());
    }

    /* JADX INFO: renamed from: k */
    public T m79075k(List<T> list) {
        for (T t10 : list) {
            if (t10.mo79046H() == C14814i.a.LEFT) {
                return t10;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public T m79076l(List<T> list) {
        for (T t10 : list) {
            if (t10.mo79046H() == C14814i.a.RIGHT) {
                return t10;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public T m79077m() {
        List<T> list = this.f82649i;
        if (list == null || list.isEmpty()) {
            return null;
        }
        T t10 = this.f82649i.get(0);
        for (T t11 : this.f82649i) {
            if (t11.mo79101v0() > t10.mo79101v0()) {
                t10 = t11;
            }
        }
        return t10;
    }

    /* JADX INFO: renamed from: n */
    public float m79078n() {
        return this.f82643c;
    }

    /* JADX INFO: renamed from: o */
    public float m79079o() {
        return this.f82644d;
    }

    /* JADX INFO: renamed from: p */
    public float m79080p() {
        return this.f82641a;
    }

    /* JADX INFO: renamed from: q */
    public float m79081q(C14814i.a aVar) {
        if (aVar == C14814i.a.LEFT) {
            float f10 = this.f82645e;
            return f10 == -3.4028235E38f ? this.f82647g : f10;
        }
        float f11 = this.f82647g;
        return f11 == -3.4028235E38f ? this.f82645e : f11;
    }

    /* JADX INFO: renamed from: r */
    public float m79082r() {
        return this.f82642b;
    }

    /* JADX INFO: renamed from: s */
    public float m79083s(C14814i.a aVar) {
        if (aVar == C14814i.a.LEFT) {
            float f10 = this.f82646f;
            return f10 == Float.MAX_VALUE ? this.f82648h : f10;
        }
        float f11 = this.f82648h;
        return f11 == Float.MAX_VALUE ? this.f82646f : f11;
    }

    /* JADX INFO: renamed from: t */
    public void m79084t() {
        m79066b();
    }

    public AbstractC15278f() {
        this.f82641a = -3.4028235E38f;
        this.f82642b = Float.MAX_VALUE;
        this.f82643c = -3.4028235E38f;
        this.f82644d = Float.MAX_VALUE;
        this.f82645e = -3.4028235E38f;
        this.f82646f = Float.MAX_VALUE;
        this.f82647g = -3.4028235E38f;
        this.f82648h = Float.MAX_VALUE;
        this.f82649i = new ArrayList();
    }

    public AbstractC15278f(List<T> list) {
        this.f82641a = -3.4028235E38f;
        this.f82642b = Float.MAX_VALUE;
        this.f82643c = -3.4028235E38f;
        this.f82644d = Float.MAX_VALUE;
        this.f82645e = -3.4028235E38f;
        this.f82646f = Float.MAX_VALUE;
        this.f82647g = -3.4028235E38f;
        this.f82648h = Float.MAX_VALUE;
        this.f82649i = list;
        m79084t();
    }
}
