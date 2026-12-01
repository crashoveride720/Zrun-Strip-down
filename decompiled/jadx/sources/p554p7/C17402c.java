package p554p7;

import java.util.Arrays;
import java.util.List;
import p453l7.AbstractC15637a;
import p453l7.C15641e;
import p572q7.C17619d;
import p697w7.C19677a;

/* JADX INFO: renamed from: p7.c */
/* JADX INFO: loaded from: classes.dex */
public class C17402c extends AbstractC17415p<C17619d, C17619d> {
    public C17402c(List<C19677a<C17619d>> list) {
        super(m85153e(list));
    }

    /* JADX INFO: renamed from: d */
    public static C19677a<C17619d> m85152d(C19677a<C17619d> c19677a) {
        C17619d c17619d = c19677a.f98313b;
        C17619d c17619d2 = c19677a.f98314c;
        if (c17619d == null || c17619d2 == null || c17619d.m86036e().length == c17619d2.m86036e().length) {
            return c19677a;
        }
        float[] fArrM85154f = m85154f(c17619d.m86036e(), c17619d2.m86036e());
        return c19677a.m94136b(c17619d.m86033b(fArrM85154f), c17619d2.m86033b(fArrM85154f));
    }

    /* JADX INFO: renamed from: e */
    public static List<C19677a<C17619d>> m85153e(List<C19677a<C17619d>> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            list.set(i10, m85152d(list.get(i10)));
        }
        return list;
    }

    /* JADX INFO: renamed from: f */
    public static float[] m85154f(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f10 = Float.NaN;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            float f11 = fArr3[i11];
            if (f11 != f10) {
                fArr3[i10] = f11;
                i10++;
                f10 = fArr3[i11];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i10);
    }

    @Override // p554p7.InterfaceC17414o
    /* JADX INFO: renamed from: a */
    public AbstractC15637a<C17619d, C17619d> mo85148a() {
        return new C15641e(this.f88946a);
    }

    @Override // p554p7.AbstractC17415p, p554p7.InterfaceC17414o
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ List mo85149b() {
        return super.mo85149b();
    }

    @Override // p554p7.AbstractC17415p, p554p7.InterfaceC17414o
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ boolean mo85150c() {
        return super.mo85150c();
    }

    @Override // p554p7.AbstractC17415p
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
