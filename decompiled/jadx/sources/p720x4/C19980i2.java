package p720x4;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import kg.AbstractC15407z;
import kg.C15363g0;
import p026b4.C1516c;
import p026b4.C1517d;
import p567q2.C17593z;
import p593r2.InterfaceC17987o;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: x4.i2 */
/* JADX INFO: loaded from: classes.dex */
public class C19980i2 implements InterfaceC17987o {

    /* JADX INFO: renamed from: a */
    public final C15363g0<Long, Float> f99125a;

    /* JADX INFO: renamed from: b */
    public final float f99126b;

    public C19980i2(C17593z c17593z) {
        float fM94839e = m94839e(c17593z);
        float f10 = fM94839e == -3.4028235E38f ? 1.0f : fM94839e / 30.0f;
        this.f99126b = f10;
        this.f99125a = m94837c(c17593z, f10);
    }

    /* JADX INFO: renamed from: c */
    public static C15363g0<Long, Float> m94837c(C17593z c17593z, float f10) {
        AbstractC15407z<C1516c.a> abstractC15407zM94838d = m94838d(c17593z);
        if (abstractC15407zM94838d.isEmpty()) {
            return C15363g0.m79477G();
        }
        TreeMap treeMap = new TreeMap();
        for (int i10 = 0; i10 < abstractC15407zM94838d.size(); i10++) {
            C1516c.a aVar = abstractC15407zM94838d.get(i10);
            treeMap.put(Long.valueOf(C18643w0.m90371K0(aVar.f6992a)), Float.valueOf(f10 / aVar.f6994c));
        }
        for (int i11 = 0; i11 < abstractC15407zM94838d.size(); i11++) {
            C1516c.a aVar2 = abstractC15407zM94838d.get(i11);
            if (!treeMap.containsKey(Long.valueOf(C18643w0.m90371K0(aVar2.f6993b)))) {
                treeMap.put(Long.valueOf(C18643w0.m90371K0(aVar2.f6993b)), Float.valueOf(f10));
            }
        }
        return C15363g0.m79482u(treeMap);
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC15407z<C1516c.a> m94838d(C17593z c17593z) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < c17593z.m85987e(); i10++) {
            C17593z.a aVarM85986d = c17593z.m85986d(i10);
            if (aVarM85986d instanceof C1516c) {
                arrayList.addAll(((C1516c) aVarM85986d).f6990a);
            }
        }
        return AbstractC15407z.m79728M(C1516c.a.f6991d, arrayList);
    }

    /* JADX INFO: renamed from: e */
    public static float m94839e(C17593z c17593z) {
        for (int i10 = 0; i10 < c17593z.m85987e(); i10++) {
            C17593z.a aVarM85986d = c17593z.m85986d(i10);
            if (aVarM85986d instanceof C1517d) {
                return ((C1517d) aVarM85986d).f6995a;
            }
        }
        return -3.4028235E38f;
    }

    @Override // p593r2.InterfaceC17987o
    /* JADX INFO: renamed from: a */
    public float mo87720a(long j10) {
        C18598a.m90012a(j10 >= 0);
        Map.Entry<Long, Float> entryFloorEntry = this.f99125a.floorEntry(Long.valueOf(j10));
        return entryFloorEntry != null ? entryFloorEntry.getValue().floatValue() : this.f99126b;
    }

    @Override // p593r2.InterfaceC17987o
    /* JADX INFO: renamed from: b */
    public long mo87721b(long j10) {
        C18598a.m90012a(j10 >= 0);
        Long lHigherKey = this.f99125a.higherKey(Long.valueOf(j10));
        if (lHigherKey != null) {
            return lHigherKey.longValue();
        }
        return -9223372036854775807L;
    }
}
