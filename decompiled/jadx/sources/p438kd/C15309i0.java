package p438kd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: kd.i0 */
/* JADX INFO: loaded from: classes3.dex */
public class C15309i0 {

    /* JADX INFO: renamed from: h */
    public static final Comparator<b> f82753h = new Comparator() { // from class: kd.g0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C15309i0.m79204a((C15309i0.b) obj, (C15309i0.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i */
    public static final Comparator<b> f82754i = new Comparator() { // from class: kd.h0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((C15309i0.b) obj).f82764c, ((C15309i0.b) obj2).f82764c);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f82755a;

    /* JADX INFO: renamed from: e */
    public int f82759e;

    /* JADX INFO: renamed from: f */
    public int f82760f;

    /* JADX INFO: renamed from: g */
    public int f82761g;

    /* JADX INFO: renamed from: c */
    public final b[] f82757c = new b[5];

    /* JADX INFO: renamed from: b */
    public final ArrayList<b> f82756b = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    public int f82758d = -1;

    /* JADX INFO: renamed from: kd.i0$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f82762a;

        /* JADX INFO: renamed from: b */
        public int f82763b;

        /* JADX INFO: renamed from: c */
        public float f82764c;

        public b() {
        }
    }

    public C15309i0(int i10) {
        this.f82755a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m79204a(b bVar, b bVar2) {
        return bVar.f82762a - bVar2.f82762a;
    }

    /* JADX INFO: renamed from: c */
    public void m79206c(int i10, float f10) {
        b bVar;
        m79207d();
        int i11 = this.f82761g;
        if (i11 > 0) {
            b[] bVarArr = this.f82757c;
            int i12 = i11 - 1;
            this.f82761g = i12;
            bVar = bVarArr[i12];
        } else {
            bVar = new b();
        }
        int i13 = this.f82759e;
        this.f82759e = i13 + 1;
        bVar.f82762a = i13;
        bVar.f82763b = i10;
        bVar.f82764c = f10;
        this.f82756b.add(bVar);
        this.f82760f += i10;
        while (true) {
            int i14 = this.f82760f;
            int i15 = this.f82755a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            b bVar2 = this.f82756b.get(0);
            int i17 = bVar2.f82763b;
            if (i17 <= i16) {
                this.f82760f -= i17;
                this.f82756b.remove(0);
                int i18 = this.f82761g;
                if (i18 < 5) {
                    b[] bVarArr2 = this.f82757c;
                    this.f82761g = i18 + 1;
                    bVarArr2[i18] = bVar2;
                }
            } else {
                bVar2.f82763b = i17 - i16;
                this.f82760f -= i16;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m79207d() {
        if (this.f82758d != 1) {
            Collections.sort(this.f82756b, f82753h);
            this.f82758d = 1;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m79208e() {
        if (this.f82758d != 0) {
            Collections.sort(this.f82756b, f82754i);
            this.f82758d = 0;
        }
    }

    /* JADX INFO: renamed from: f */
    public float m79209f(float f10) {
        m79208e();
        float f11 = f10 * this.f82760f;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int size = this.f82756b.size();
            ArrayList<b> arrayList = this.f82756b;
            if (i10 >= size) {
                if (arrayList.isEmpty()) {
                    return Float.NaN;
                }
                ArrayList<b> arrayList2 = this.f82756b;
                return arrayList2.get(arrayList2.size() - 1).f82764c;
            }
            b bVar = arrayList.get(i10);
            i11 += bVar.f82763b;
            if (i11 >= f11) {
                return bVar.f82764c;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m79210g() {
        this.f82756b.clear();
        this.f82758d = -1;
        this.f82759e = 0;
        this.f82760f = 0;
    }
}
