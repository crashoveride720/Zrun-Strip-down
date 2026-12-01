package p319f1;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p023b1.C1450d;
import p294e1.C13242b;
import p294e1.C13245e;
import p294e1.C13246f;

/* JADX INFO: renamed from: f1.o */
/* JADX INFO: loaded from: classes.dex */
public class C13484o {

    /* JADX INFO: renamed from: g */
    public static int f75501g;

    /* JADX INFO: renamed from: b */
    public int f75503b;

    /* JADX INFO: renamed from: d */
    public int f75505d;

    /* JADX INFO: renamed from: a */
    public ArrayList<C13245e> f75502a = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public boolean f75504c = false;

    /* JADX INFO: renamed from: e */
    public ArrayList<a> f75506e = null;

    /* JADX INFO: renamed from: f */
    public int f75507f = -1;

    /* JADX INFO: renamed from: f1.o$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public WeakReference<C13245e> f75508a;

        /* JADX INFO: renamed from: b */
        public int f75509b;

        /* JADX INFO: renamed from: c */
        public int f75510c;

        /* JADX INFO: renamed from: d */
        public int f75511d;

        /* JADX INFO: renamed from: e */
        public int f75512e;

        /* JADX INFO: renamed from: f */
        public int f75513f;

        /* JADX INFO: renamed from: g */
        public int f75514g;

        public a(C13245e c13245e, C1450d c1450d, int i10) {
            this.f75508a = new WeakReference<>(c13245e);
            this.f75509b = c1450d.m7716y(c13245e.f74483Q);
            this.f75510c = c1450d.m7716y(c13245e.f74485R);
            this.f75511d = c1450d.m7716y(c13245e.f74487S);
            this.f75512e = c1450d.m7716y(c13245e.f74489T);
            this.f75513f = c1450d.m7716y(c13245e.f74491U);
            this.f75514g = i10;
        }
    }

    public C13484o(int i10) {
        int i11 = f75501g;
        f75501g = i11 + 1;
        this.f75503b = i11;
        this.f75505d = i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m72159a(C13245e c13245e) {
        if (this.f75502a.contains(c13245e)) {
            return false;
        }
        this.f75502a.add(c13245e);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m72160b(ArrayList<C13484o> arrayList) {
        int size = this.f75502a.size();
        if (this.f75507f != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                C13484o c13484o = arrayList.get(i10);
                if (this.f75507f == c13484o.f75503b) {
                    m72165g(this.f75505d, c13484o);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m72161c() {
        return this.f75503b;
    }

    /* JADX INFO: renamed from: d */
    public int m72162d() {
        return this.f75505d;
    }

    /* JADX INFO: renamed from: e */
    public final String m72163e() {
        int i10 = this.f75505d;
        if (i10 == 0) {
            return "Horizontal";
        }
        if (i10 == 1) {
            return "Vertical";
        }
        return i10 == 2 ? "Both" : "Unknown";
    }

    /* JADX INFO: renamed from: f */
    public int m72164f(C1450d c1450d, int i10) {
        if (this.f75502a.size() == 0) {
            return 0;
        }
        return m72168j(c1450d, this.f75502a, i10);
    }

    /* JADX INFO: renamed from: g */
    public void m72165g(int i10, C13484o c13484o) {
        for (C13245e c13245e : this.f75502a) {
            c13484o.m72159a(c13245e);
            if (i10 == 0) {
                c13245e.f74488S0 = c13484o.m72161c();
            } else {
                c13245e.f74490T0 = c13484o.m72161c();
            }
        }
        this.f75507f = c13484o.f75503b;
    }

    /* JADX INFO: renamed from: h */
    public void m72166h(boolean z10) {
        this.f75504c = z10;
    }

    /* JADX INFO: renamed from: i */
    public void m72167i(int i10) {
        this.f75505d = i10;
    }

    /* JADX INFO: renamed from: j */
    public final int m72168j(C1450d c1450d, ArrayList<C13245e> arrayList, int i10) {
        int iM7716y;
        int iM7716y2;
        C13246f c13246f = (C13246f) arrayList.get(0).m71092M();
        c1450d.m7693E();
        c13246f.mo71034g(c1450d, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList.get(i11).mo71034g(c1450d, false);
        }
        if (i10 == 0 && c13246f.f74565g1 > 0) {
            C13242b.m71042b(c13246f, c1450d, arrayList, 0);
        }
        if (i10 == 1 && c13246f.f74566h1 > 0) {
            C13242b.m71042b(c13246f, c1450d, arrayList, 1);
        }
        try {
            c1450d.m7689A();
        } catch (Exception e10) {
            System.err.println(e10.toString() + "\n" + Arrays.toString(e10.getStackTrace()).replace("[", "   at ").replace(SystemInfoUtil.COMMA, "\n   at").replace("]", ""));
        }
        this.f75506e = new ArrayList<>();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f75506e.add(new a(arrayList.get(i12), c1450d, i10));
        }
        if (i10 == 0) {
            iM7716y = c1450d.m7716y(c13246f.f74483Q);
            iM7716y2 = c1450d.m7716y(c13246f.f74487S);
            c1450d.m7693E();
        } else {
            iM7716y = c1450d.m7716y(c13246f.f74485R);
            iM7716y2 = c1450d.m7716y(c13246f.f74489T);
            c1450d.m7693E();
        }
        return iM7716y2 - iM7716y;
    }

    public String toString() {
        String str = m72163e() + " [" + this.f75503b + "] <";
        Iterator<C13245e> it = this.f75502a.iterator();
        while (it.hasNext()) {
            str = str + " " + it.next().m71175v();
        }
        return str.concat(" >");
    }
}
