package p286dh;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.jieli.jl_rcsp.constant.Command;
import p490n6.C16412h0;
import p580qg.C17671f;
import p614rp.C18248r0;

/* JADX INFO: renamed from: dh.k */
/* JADX INFO: loaded from: classes4.dex */
public class C13089k {

    /* JADX INFO: renamed from: i */
    public static final C13089k[] f73751i;

    /* JADX INFO: renamed from: j */
    public static C13089k[] f73752j;

    /* JADX INFO: renamed from: a */
    public final boolean f73753a;

    /* JADX INFO: renamed from: b */
    public final int f73754b;

    /* JADX INFO: renamed from: c */
    public final int f73755c;

    /* JADX INFO: renamed from: d */
    public final int f73756d;

    /* JADX INFO: renamed from: e */
    public final int f73757e;

    /* JADX INFO: renamed from: f */
    public final int f73758f;

    /* JADX INFO: renamed from: g */
    public final int f73759g;

    /* JADX INFO: renamed from: h */
    public final int f73760h;

    static {
        C13089k[] c13089kArr = {new C13089k(false, 3, 5, 8, 8, 1), new C13089k(false, 5, 7, 10, 10, 1), new C13089k(true, 5, 7, 16, 6, 1), new C13089k(false, 8, 10, 12, 12, 1), new C13089k(true, 10, 11, 14, 6, 2), new C13089k(false, 12, 12, 14, 14, 1), new C13089k(true, 16, 14, 24, 10, 1), new C13089k(false, 18, 14, 16, 16, 1), new C13089k(false, 22, 18, 18, 18, 1), new C13089k(true, 22, 18, 16, 10, 2), new C13089k(false, 30, 20, 20, 20, 1), new C13089k(true, 32, 24, 16, 14, 2), new C13089k(false, 36, 24, 22, 22, 1), new C13089k(false, 44, 28, 24, 24, 1), new C13089k(true, 49, 28, 22, 14, 2), new C13089k(false, 62, 36, 14, 14, 4), new C13089k(false, 86, 42, 16, 16, 4), new C13089k(false, 114, 48, 18, 18, 4), new C13089k(false, 144, 56, 20, 20, 4), new C13089k(false, 174, 68, 22, 22, 4), new C13089k(false, 204, 84, 24, 24, 4, 102, 42), new C13089k(false, 280, 112, 14, 14, 16, 140, 56), new C13089k(false, 368, 144, 16, 16, 16, 92, 36), new C13089k(false, 456, 192, 18, 18, 16, 114, 48), new C13089k(false, 576, 224, 20, 20, 16, 144, 56), new C13089k(false, 696, BNMapObserver.EventMapView.EVENT_CLICKED_BACKGROUD, 22, 22, 16, 174, 68), new C13089k(false, 816, 336, 24, 24, 16, 136, 56), new C13089k(false, 1050, 408, 18, 18, 36, 175, 68), new C13089k(false, 1304, 496, 20, 20, 36, Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP, 62), new C13082d()};
        f73751i = c13089kArr;
        f73752j = c13089kArr;
    }

    public C13089k(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f73753a = z10;
        this.f73754b = i10;
        this.f73755c = i11;
        this.f73756d = i12;
        this.f73757e = i13;
        this.f73758f = i14;
        this.f73759g = i15;
        this.f73760h = i16;
    }

    /* JADX INFO: renamed from: l */
    public static C13089k m70423l(int i10, EnumC13090l enumC13090l, C17671f c17671f, C17671f c17671f2, boolean z10) {
        for (C13089k c13089k : f73752j) {
            if (!(enumC13090l == EnumC13090l.FORCE_SQUARE && c13089k.f73753a) && ((enumC13090l != EnumC13090l.FORCE_RECTANGLE || c13089k.f73753a) && ((c17671f == null || (c13089k.m70431j() >= c17671f.m86238b() && c13089k.m70430i() >= c17671f.m86237a())) && ((c17671f2 == null || (c13089k.m70431j() <= c17671f2.m86238b() && c13089k.m70430i() <= c17671f2.m86237a())) && i10 <= c13089k.f73754b)))) {
                return c13089k;
            }
        }
        if (!z10) {
            return null;
        }
        C16412h0.m82600a("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i10)));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final int m70424a() {
        return this.f73754b;
    }

    /* JADX INFO: renamed from: b */
    public int mo70371b(int i10) {
        return this.f73759g;
    }

    /* JADX INFO: renamed from: c */
    public final int m70425c() {
        return this.f73755c;
    }

    /* JADX INFO: renamed from: d */
    public final int m70426d(int i10) {
        return this.f73760h;
    }

    /* JADX INFO: renamed from: e */
    public final int m70427e() {
        int i10 = this.f73758f;
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 4) {
                if (i10 == 16) {
                    return 4;
                }
                if (i10 == 36) {
                    return 6;
                }
                C18248r0.m88772a("Cannot handle this number of data regions");
                return 0;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: f */
    public int mo70372f() {
        return this.f73754b / this.f73759g;
    }

    /* JADX INFO: renamed from: g */
    public final int m70428g() {
        return m70432k() * this.f73757e;
    }

    /* JADX INFO: renamed from: h */
    public final int m70429h() {
        return m70427e() * this.f73756d;
    }

    /* JADX INFO: renamed from: i */
    public final int m70430i() {
        return m70428g() + (m70432k() << 1);
    }

    /* JADX INFO: renamed from: j */
    public final int m70431j() {
        return m70429h() + (m70427e() << 1);
    }

    /* JADX INFO: renamed from: k */
    public final int m70432k() {
        int i10 = this.f73758f;
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 36) {
            return 6;
        }
        C18248r0.m88772a("Cannot handle this number of data regions");
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f73753a ? "Rectangular Symbol:" : "Square Symbol:");
        sb2.append(" data region ");
        sb2.append(this.f73756d);
        sb2.append('x');
        sb2.append(this.f73757e);
        sb2.append(", symbol size ");
        sb2.append(m70431j());
        sb2.append('x');
        sb2.append(m70430i());
        sb2.append(", symbol data size ");
        sb2.append(m70429h());
        sb2.append('x');
        sb2.append(m70428g());
        sb2.append(", codewords ");
        sb2.append(this.f73754b);
        sb2.append('+');
        sb2.append(this.f73755c);
        return sb2.toString();
    }

    public C13089k(boolean z10, int i10, int i11, int i12, int i13, int i14) {
        this(z10, i10, i11, i12, i13, i14, i10, i11);
    }
}
