package p436kb;

import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: kb.g */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15279g<T extends Entry> extends AbstractC15276d<T> {

    /* JADX INFO: renamed from: r */
    public List<T> f82650r;

    /* JADX INFO: renamed from: s */
    public float f82651s;

    /* JADX INFO: renamed from: t */
    public float f82652t;

    /* JADX INFO: renamed from: u */
    public float f82653u;

    /* JADX INFO: renamed from: v */
    public float f82654v;

    /* JADX INFO: renamed from: kb.g$a */
    public enum a {
        UP,
        DOWN,
        CLOSEST
    }

    public AbstractC15279g(List<T> list, String str) {
        super(str);
        this.f82651s = -3.4028235E38f;
        this.f82652t = Float.MAX_VALUE;
        this.f82653u = -3.4028235E38f;
        this.f82654v = Float.MAX_VALUE;
        this.f82650r = list;
        if (list == null) {
            this.f82650r = new ArrayList();
        }
        m79087I0();
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: B */
    public void mo79085B(float f10, float f11) {
        List<T> list = this.f82650r;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f82651s = -3.4028235E38f;
        this.f82652t = Float.MAX_VALUE;
        int iM79091M0 = m79091M0(f11, Float.NaN, a.UP);
        for (int iM79091M1 = m79091M0(f10, Float.NaN, a.DOWN); iM79091M1 <= iM79091M0; iM79091M1++) {
            m79090L0(this.f82650r.get(iM79091M1));
        }
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: C */
    public List<T> mo79086C(float f10) {
        ArrayList arrayList = new ArrayList();
        int size = this.f82650r.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (size + i10) / 2;
            T t10 = this.f82650r.get(i11);
            if (f10 == t10.getX()) {
                while (i11 > 0 && this.f82650r.get(i11 - 1).getX() == f10) {
                    i11--;
                }
                int size2 = this.f82650r.size();
                while (i11 < size2) {
                    T t11 = this.f82650r.get(i11);
                    if (t11.getX() != f10) {
                        break;
                    }
                    arrayList.add(t11);
                    i11++;
                }
                break;
            }
            if (f10 > t10.getX()) {
                i10 = i11 + 1;
            } else {
                size = i11 - 1;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I0 */
    public void m79087I0() {
        List<T> list = this.f82650r;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f82651s = -3.4028235E38f;
        this.f82652t = Float.MAX_VALUE;
        this.f82653u = -3.4028235E38f;
        this.f82654v = Float.MAX_VALUE;
        Iterator<T> it = this.f82650r.iterator();
        while (it.hasNext()) {
            m79088J0(it.next());
        }
    }

    /* JADX INFO: renamed from: J0 */
    public void m79088J0(T t10) {
        if (t10 == null) {
            return;
        }
        m79089K0(t10);
        m79090L0(t10);
    }

    /* JADX INFO: renamed from: K0 */
    public void m79089K0(T t10) {
        if (t10.getX() < this.f82654v) {
            this.f82654v = t10.getX();
        }
        if (t10.getX() > this.f82653u) {
            this.f82653u = t10.getX();
        }
    }

    /* JADX INFO: renamed from: L0 */
    public void m79090L0(T t10) {
        if (t10.getY() < this.f82652t) {
            this.f82652t = t10.getY();
        }
        if (t10.getY() > this.f82651s) {
            this.f82651s = t10.getY();
        }
    }

    /* JADX INFO: renamed from: M0 */
    public int m79091M0(float f10, float f11, a aVar) {
        int i10;
        T t10;
        List<T> list = this.f82650r;
        if (list == null || list.isEmpty()) {
            return -1;
        }
        int size = this.f82650r.size() - 1;
        int i11 = 0;
        while (i11 < size) {
            int i12 = (i11 + size) / 2;
            float x10 = this.f82650r.get(i12).getX() - f10;
            int i13 = i12 + 1;
            float x11 = this.f82650r.get(i13).getX() - f10;
            float fAbs = Math.abs(x10);
            float fAbs2 = Math.abs(x11);
            if (fAbs2 >= fAbs) {
                if (fAbs >= fAbs2) {
                    double d10 = x10;
                    if (d10 < 0.0d) {
                        if (d10 < 0.0d) {
                        }
                    }
                }
                size = i12;
            }
            i11 = i13;
        }
        if (size != -1) {
            float x12 = this.f82650r.get(size).getX();
            if (aVar == a.UP) {
                if (x12 < f10 && size < this.f82650r.size() - 1) {
                    size++;
                }
            } else if (aVar == a.DOWN && x12 > f10 && size > 0) {
                size--;
            }
            if (!Float.isNaN(f11)) {
                while (size > 0 && this.f82650r.get(size - 1).getX() == x12) {
                    size--;
                }
                float y10 = this.f82650r.get(size).getY();
                loop2: while (true) {
                    i10 = size;
                    do {
                        size++;
                        if (size >= this.f82650r.size()) {
                            break loop2;
                        }
                        t10 = this.f82650r.get(size);
                        if (t10.getX() != x12) {
                            break loop2;
                        }
                    } while (Math.abs(t10.getY() - f11) >= Math.abs(y10 - f11));
                    y10 = f11;
                }
                return i10;
            }
        }
        return size;
    }

    /* JADX INFO: renamed from: N0 */
    public String m79092N0() {
        StringBuilder sb2 = new StringBuilder("DataSet, label: ");
        sb2.append(mo79057l() == null ? "" : mo79057l());
        sb2.append(", entries: ");
        sb2.append(this.f82650r.size());
        sb2.append("\n");
        return sb2.toString();
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: Q */
    public T mo79093Q(float f10, float f11, a aVar) {
        int iM79091M0 = m79091M0(f10, f11, aVar);
        if (iM79091M0 > -1) {
            return this.f82650r.get(iM79091M0);
        }
        return null;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: R */
    public float mo79094R() {
        return this.f82654v;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: U */
    public T mo79095U(float f10, float f11) {
        return (T) mo79093Q(f10, f11, a.CLOSEST);
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: d */
    public float mo79096d() {
        return this.f82651s;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: e */
    public int mo79097e(Entry entry) {
        return this.f82650r.indexOf(entry);
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: m */
    public float mo79098m() {
        return this.f82652t;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: p0 */
    public float mo79099p0() {
        return this.f82653u;
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: s */
    public T mo79100s(int i10) {
        return this.f82650r.get(i10);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(m79092N0());
        for (int i10 = 0; i10 < this.f82650r.size(); i10++) {
            stringBuffer.append(this.f82650r.get(i10).toString() + " ");
        }
        return stringBuffer.toString();
    }

    @Override // p513ob.InterfaceC16736d
    /* JADX INFO: renamed from: v0 */
    public int mo79101v0() {
        return this.f82650r.size();
    }
}
