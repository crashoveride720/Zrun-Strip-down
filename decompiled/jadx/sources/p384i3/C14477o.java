package p384i3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: i3.o */
/* JADX INFO: loaded from: classes.dex */
public class C14477o {

    /* JADX INFO: renamed from: h */
    public static final Comparator<b> f79574h = new Comparator() { // from class: i3.m
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C14477o.m75760b((C14477o.b) obj, (C14477o.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i */
    public static final Comparator<b> f79575i = new Comparator() { // from class: i3.n
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((C14477o.b) obj).f79585c, ((C14477o.b) obj2).f79585c);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f79576a;

    /* JADX INFO: renamed from: e */
    public int f79580e;

    /* JADX INFO: renamed from: f */
    public int f79581f;

    /* JADX INFO: renamed from: g */
    public int f79582g;

    /* JADX INFO: renamed from: c */
    public final b[] f79578c = new b[5];

    /* JADX INFO: renamed from: b */
    public final ArrayList<b> f79577b = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    public int f79579d = -1;

    /* JADX INFO: renamed from: i3.o$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f79583a;

        /* JADX INFO: renamed from: b */
        public int f79584b;

        /* JADX INFO: renamed from: c */
        public float f79585c;

        public b() {
        }
    }

    public C14477o(int i10) {
        this.f79576a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m75760b(b bVar, b bVar2) {
        return bVar.f79583a - bVar2.f79583a;
    }

    /* JADX INFO: renamed from: c */
    public void m75761c(int i10, float f10) {
        b bVar;
        m75762d();
        int i11 = this.f79582g;
        if (i11 > 0) {
            b[] bVarArr = this.f79578c;
            int i12 = i11 - 1;
            this.f79582g = i12;
            bVar = bVarArr[i12];
        } else {
            bVar = new b();
        }
        int i13 = this.f79580e;
        this.f79580e = i13 + 1;
        bVar.f79583a = i13;
        bVar.f79584b = i10;
        bVar.f79585c = f10;
        this.f79577b.add(bVar);
        this.f79581f += i10;
        while (true) {
            int i14 = this.f79581f;
            int i15 = this.f79576a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            b bVar2 = this.f79577b.get(0);
            int i17 = bVar2.f79584b;
            if (i17 <= i16) {
                this.f79581f -= i17;
                this.f79577b.remove(0);
                int i18 = this.f79582g;
                if (i18 < 5) {
                    b[] bVarArr2 = this.f79578c;
                    this.f79582g = i18 + 1;
                    bVarArr2[i18] = bVar2;
                }
            } else {
                bVar2.f79584b = i17 - i16;
                this.f79581f -= i16;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m75762d() {
        if (this.f79579d != 1) {
            Collections.sort(this.f79577b, f79574h);
            this.f79579d = 1;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m75763e() {
        if (this.f79579d != 0) {
            Collections.sort(this.f79577b, f79575i);
            this.f79579d = 0;
        }
    }

    /* JADX INFO: renamed from: f */
    public float m75764f(float f10) {
        m75763e();
        float f11 = f10 * this.f79581f;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int size = this.f79577b.size();
            ArrayList<b> arrayList = this.f79577b;
            if (i10 >= size) {
                if (arrayList.isEmpty()) {
                    return Float.NaN;
                }
                ArrayList<b> arrayList2 = this.f79577b;
                return arrayList2.get(arrayList2.size() - 1).f79585c;
            }
            b bVar = arrayList.get(i10);
            i11 += bVar.f79584b;
            if (i11 >= f11) {
                return bVar.f79585c;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m75765g() {
        this.f79577b.clear();
        this.f79579d = -1;
        this.f79580e = 0;
        this.f79581f = 0;
    }
}
