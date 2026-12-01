package com.baidu.navisdk.model.datastruct.destrec;

import com.baidu.entity.pb.ParkingInfo;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4886b {

    /* JADX INFO: renamed from: o */
    public static final a f23212o = new a(null);

    /* JADX INFO: renamed from: c */
    private int f23215c;

    /* JADX INFO: renamed from: d */
    private int f23216d;

    /* JADX INFO: renamed from: e */
    private int f23217e;

    /* JADX INFO: renamed from: f */
    private boolean f23218f;

    /* JADX INFO: renamed from: g */
    private int f23219g;

    /* JADX INFO: renamed from: h */
    private boolean f23220h;

    /* JADX INFO: renamed from: i */
    private boolean f23221i;

    /* JADX INFO: renamed from: j */
    private boolean f23222j;

    /* JADX INFO: renamed from: l */
    private int f23224l;

    /* JADX INFO: renamed from: m */
    private int f23225m;

    /* JADX INFO: renamed from: a */
    private String f23213a = "";

    /* JADX INFO: renamed from: b */
    private String f23214b = "";

    /* JADX INFO: renamed from: k */
    private final ArrayList<C4896l> f23223k = new ArrayList<>();

    /* JADX INFO: renamed from: n */
    private String f23226n = "";

    /* JADX INFO: renamed from: a */
    public static final C4886b m22233a(ParkingInfo parkingInfo) {
        return f23212o.m22261a(parkingInfo);
    }

    /* JADX INFO: renamed from: b */
    public final void m22248b(String str) {
        str.getClass();
        this.f23213a = str;
    }

    /* JADX INFO: renamed from: e */
    public final void m22256e(int i10) {
        this.f23225m = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C15526s.m79938b(C4886b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.datastruct.destrec.DestParkingInfoData");
            return false;
        }
        C4886b c4886b = (C4886b) obj;
        if (C15526s.m79938b(this.f23213a, c4886b.f23213a) && C15526s.m79938b(this.f23214b, c4886b.f23214b) && this.f23215c == c4886b.f23215c && this.f23216d == c4886b.f23216d && this.f23217e == c4886b.f23217e && this.f23218f == c4886b.f23218f && this.f23222j == c4886b.f23222j && C15526s.m79938b(this.f23223k, c4886b.f23223k) && this.f23224l == c4886b.f23224l && this.f23225m == c4886b.f23225m) {
            return C15526s.m79938b(this.f23226n, c4886b.f23226n);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m22258f(int i10) {
        this.f23224l = i10;
    }

    /* JADX INFO: renamed from: g */
    public final String m22259g() {
        return this.f23213a;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m22260h() {
        return this.f23222j;
    }

    public int hashCode() {
        return (((((((((((((((((((this.f23213a.hashCode() * 31) + this.f23214b.hashCode()) * 31) + this.f23215c) * 31) + this.f23216d) * 31) + this.f23217e) * 31) + Boolean.hashCode(this.f23218f)) * 31) + Boolean.hashCode(this.f23222j)) * 31) + this.f23223k.hashCode()) * 31) + this.f23224l) * 31) + this.f23225m) * 31) + this.f23226n.hashCode();
    }

    public String toString() {
        return "DestParkingInfoData(uid='" + this.f23213a + "', name='" + this.f23214b + "', parkTotal=" + this.f23215c + ", parkLeft=" + this.f23216d + ", parkStatus=" + this.f23217e + ", supportParkGuide=" + this.f23218f + ", dynamic=" + this.f23219g + ", clickable=" + this.f23220h + ", hasArrow=" + this.f23221i + ", isTesla=" + this.f23222j + ", areaCarportList=" + this.f23223k + ", parkingType=" + this.f23224l + ", parkingShowType=" + this.f23225m + ", buttonText='" + this.f23226n + "')";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4886b m22261a(ParkingInfo parkingInfo) {
            C4886b c4886b = new C4886b();
            if (parkingInfo != null) {
                String stringUtf8 = parkingInfo.getUid().toStringUtf8();
                stringUtf8.getClass();
                c4886b.f23213a = stringUtf8;
                String stringUtf9 = parkingInfo.getName().toStringUtf8();
                stringUtf9.getClass();
                c4886b.f23214b = stringUtf9;
                c4886b.f23215c = parkingInfo.getParkTotal();
                c4886b.f23216d = parkingInfo.getParkLeft();
                c4886b.f23217e = parkingInfo.getStatus();
                c4886b.f23218f = parkingInfo.getSupportParkGuide();
                c4886b.f23219g = parkingInfo.getDynamic();
                c4886b.f23223k.clear();
                if (parkingInfo.getAreaCarportListCount() > 0) {
                    c4886b.f23223k.clear();
                    int areaCarportListCount = parkingInfo.getAreaCarportListCount();
                    for (int i10 = 0; i10 < areaCarportListCount; i10++) {
                        c4886b.f23223k.add(C4896l.f23320e.m22347a(parkingInfo.getAreaCarportList(i10)));
                    }
                }
            }
            return c4886b;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m22252c(boolean z10) {
        this.f23222j = z10;
    }

    /* JADX INFO: renamed from: d */
    public final void m22254d(int i10) {
        this.f23215c = i10;
    }

    /* JADX INFO: renamed from: e */
    public final int m22255e() {
        return this.f23215c;
    }

    /* JADX INFO: renamed from: f */
    public final int m22257f() {
        return this.f23225m;
    }

    /* JADX INFO: renamed from: c */
    public final int m22250c() {
        return this.f23216d;
    }

    /* JADX INFO: renamed from: d */
    public final int m22253d() {
        return this.f23217e;
    }

    /* JADX INFO: renamed from: c */
    public final void m22251c(int i10) {
        this.f23217e = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m22249b(boolean z10) {
        this.f23221i = z10;
    }

    /* JADX INFO: renamed from: b */
    public final String m22246b() {
        return this.f23226n;
    }

    /* JADX INFO: renamed from: b */
    public final void m22247b(int i10) {
        this.f23216d = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m22245a(boolean z10) {
        this.f23220h = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m22244a(String str) {
        str.getClass();
        this.f23214b = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m22243a(int i10) {
        this.f23219g = i10;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<C4896l> m22242a() {
        return this.f23223k;
    }
}
