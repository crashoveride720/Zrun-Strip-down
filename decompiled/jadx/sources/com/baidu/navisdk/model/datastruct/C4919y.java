package com.baidu.navisdk.model.datastruct;

import android.text.TextUtils;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.y */
/* JADX INFO: loaded from: classes2.dex */
public class C4919y {

    /* JADX INFO: renamed from: s */
    public static int f23507s = 1;

    /* JADX INFO: renamed from: a */
    private ArrayList<C4918x> f23508a;

    /* JADX INFO: renamed from: b */
    private int f23509b;

    /* JADX INFO: renamed from: c */
    private int f23510c;

    /* JADX INFO: renamed from: d */
    private C4916v f23511d;

    /* JADX INFO: renamed from: e */
    private String f23512e;

    /* JADX INFO: renamed from: f */
    private String f23513f;

    /* JADX INFO: renamed from: g */
    private boolean f23514g;

    /* JADX INFO: renamed from: h */
    private int f23515h;

    /* JADX INFO: renamed from: i */
    private int f23516i;

    /* JADX INFO: renamed from: j */
    private C4904j f23517j;

    /* JADX INFO: renamed from: k */
    private int f23518k;

    /* JADX INFO: renamed from: l */
    private C4919y f23519l;

    /* JADX INFO: renamed from: m */
    private ArrayList<C4918x> f23520m;

    /* JADX INFO: renamed from: n */
    private int f23521n;

    /* JADX INFO: renamed from: o */
    private int f23522o;

    /* JADX INFO: renamed from: p */
    private int f23523p;

    /* JADX INFO: renamed from: q */
    private int f23524q;

    /* JADX INFO: renamed from: r */
    private int f23525r;

    public C4919y(String str, String str2, int i10, int i11, int i12, int i13) {
        this.f23509b = 1;
        this.f23523p = 0;
        this.f23524q = 0;
        this.f23525r = -1;
        this.f23518k = 6;
        this.f23512e = str;
        this.f23513f = str2;
        this.f23521n = i10;
        this.f23522o = i11;
        this.f23510c = i12;
        this.f23516i = i13;
        f23507s = 1;
    }

    /* JADX INFO: renamed from: a */
    private static void m22424a(ArrayList<Double> arrayList, int i10, int i11, ArrayList<C4918x> arrayList2) {
        if (i10 >= i11 || i10 < 0 || arrayList == null || arrayList2 == null || i11 >= arrayList.size() || i11 >= arrayList2.size()) {
            return;
        }
        Double d10 = arrayList.get(i10);
        double dDoubleValue = d10.doubleValue();
        C4918x c4918x = arrayList2.get(i10);
        int i12 = i10;
        int i13 = i11;
        while (i12 < i13) {
            while (i12 < i13 && arrayList.get(i13).doubleValue() >= dDoubleValue) {
                i13--;
            }
            arrayList.set(i12, arrayList.get(i13));
            arrayList2.set(i12, arrayList2.get(i13));
            while (i12 < i13 && arrayList.get(i12).doubleValue() < dDoubleValue) {
                i12++;
            }
            arrayList.set(i13, arrayList.get(i12));
            arrayList2.set(i13, arrayList2.get(i12));
        }
        arrayList.set(i12, d10);
        arrayList2.set(i12, c4918x);
        m22424a(arrayList, i10, i12 - 1, arrayList2);
        m22424a(arrayList, i12 + 1, i11, arrayList2);
    }

    /* JADX INFO: renamed from: b */
    public int m22429b() {
        return this.f23510c;
    }

    /* JADX INFO: renamed from: c */
    public C4904j m22431c() {
        return this.f23517j;
    }

    /* JADX INFO: renamed from: d */
    public int m22433d() {
        return this.f23525r;
    }

    /* JADX INFO: renamed from: e */
    public int m22434e() {
        return this.f23516i;
    }

    /* JADX INFO: renamed from: f */
    public int m22435f() {
        return this.f23509b;
    }

    /* JADX INFO: renamed from: g */
    public ArrayList<C4918x> m22436g() {
        if (f23507s != 2 || this.f23518k == 6) {
            return this.f23508a;
        }
        if (this.f23520m == null && this.f23508a != null) {
            this.f23520m = new ArrayList<>(m22429b());
            for (int i10 = 0; i10 < m22429b() && i10 < this.f23508a.size(); i10++) {
                this.f23520m.add(this.f23508a.get(i10));
            }
            GeoPoint geoPointM22472c = ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22472c();
            if (geoPointM22472c != null && geoPointM22472c.isValid()) {
                m22423a(geoPointM22472c, this.f23520m);
            }
            if (this.f23508a.size() > m22429b()) {
                for (int i11 = 0; i11 < this.f23508a.size() - m22429b(); i11++) {
                    this.f23520m.add(this.f23508a.get(m22429b() + i11));
                }
            }
        }
        return this.f23520m;
    }

    /* JADX INFO: renamed from: h */
    public C4919y m22437h() {
        return this.f23519l;
    }

    /* JADX INFO: renamed from: i */
    public C4916v m22438i() {
        return this.f23511d;
    }

    /* JADX INFO: renamed from: j */
    public String m22439j() {
        return this.f23512e;
    }

    /* JADX INFO: renamed from: k */
    public int m22440k() {
        return this.f23521n;
    }

    /* JADX INFO: renamed from: l */
    public int m22441l() {
        return this.f23522o;
    }

    /* JADX INFO: renamed from: m */
    public int m22442m() {
        return this.f23523p;
    }

    /* JADX INFO: renamed from: n */
    public int m22443n() {
        return this.f23524q;
    }

    /* JADX INFO: renamed from: o */
    public int m22444o() {
        return this.f23518k;
    }

    /* JADX INFO: renamed from: p */
    public int m22445p() {
        return f23507s;
    }

    /* JADX INFO: renamed from: q */
    public String m22446q() {
        return this.f23513f;
    }

    /* JADX INFO: renamed from: r */
    public boolean m22447r() {
        return this.f23514g;
    }

    /* JADX INFO: renamed from: s */
    public boolean m22448s() {
        C4916v c4916v;
        C4916v c4916v2;
        switch (this.f23518k) {
            case 1:
                return !TextUtils.isEmpty(this.f23512e);
            case 2:
                return (TextUtils.isEmpty(this.f23512e) || (c4916v = this.f23511d) == null || c4916v.f23458a == null) ? false : true;
            case 3:
                return (TextUtils.isEmpty(this.f23512e) || (c4916v2 = this.f23511d) == null || c4916v2.f23458a == null) ? false : true;
            case 4:
                C4916v c4916v3 = this.f23511d;
                return (c4916v3 == null || c4916v3.f23458a == null) ? false : true;
            case 5:
                C4916v c4916v4 = this.f23511d;
                return (c4916v4 == null || c4916v4.f23458a == null) ? false : true;
            case 6:
                return !TextUtils.isEmpty(this.f23512e);
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m22430b(int i10) {
        this.f23523p = i10;
    }

    /* JADX INFO: renamed from: c */
    public void m22432c(int i10) {
        this.f23524q = i10;
    }

    private C4919y() {
        this.f23509b = 1;
        this.f23523p = 0;
        this.f23524q = 0;
        this.f23525r = -1;
    }

    /* JADX INFO: renamed from: a */
    public int m22425a() {
        return this.f23515h;
    }

    /* JADX INFO: renamed from: a */
    public void m22427a(Object obj) {
        if (obj == null || !(obj instanceof C4918x)) {
            return;
        }
        if (this.f23508a == null) {
            this.f23508a = new ArrayList<>();
        }
        this.f23508a.add((C4918x) obj);
    }

    /* JADX INFO: renamed from: a */
    public void m22426a(int i10) {
        this.f23525r = i10;
    }

    /* JADX INFO: renamed from: a */
    private static void m22423a(GeoPoint geoPoint, ArrayList<C4918x> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            int longitudeE6 = arrayList.get(i10).f23491k.getLongitudeE6();
            int latitudeE6 = arrayList.get(i10).f23491k.getLatitudeE6();
            arrayList2.add(Double.valueOf(Math.sqrt((((double) (longitudeE6 - geoPoint.getLongitudeE6())) * ((double) (longitudeE6 - geoPoint.getLongitudeE6()))) + (((double) (latitudeE6 - geoPoint.getLatitudeE6())) * ((double) (latitudeE6 - geoPoint.getLatitudeE6()))))));
        }
        m22424a(arrayList2, 0, size - 1, arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m22428a(boolean z10) {
    }
}
