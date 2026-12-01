package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.q */
/* JADX INFO: loaded from: classes3.dex */
public class C7672q extends AbstractC7661f {

    /* JADX INFO: renamed from: x */
    private List<GeoPoint> f37202x;

    public C7672q(C7681z c7681z) {
        super(c7681z);
        this.f37202x = new ArrayList();
        this.f37158v = 0;
        this.f37159w = 2;
    }

    /* JADX INFO: renamed from: b */
    private boolean m40918b() {
        synchronized (this.f37202x) {
            try {
                if (this.f37202x.size() < 2) {
                    return false;
                }
                int size = this.f37202x.size();
                this.f37152p = new double[this.f37202x.size() * 3];
                this.f37151o = new double[(this.f37202x.size() * 2) + 5];
                if (m40919c()) {
                    this.f37151o[0] = this.f37154r.getLongitude();
                    this.f37151o[1] = this.f37154r.getLatitude();
                    this.f37151o[2] = this.f37155s.getLongitude();
                    this.f37151o[3] = this.f37155s.getLatitude();
                }
                this.f37151o[4] = 2.0d;
                for (int i10 = 0; i10 < size; i10++) {
                    double[] dArr = this.f37151o;
                    if (i10 == 0) {
                        dArr[5] = this.f37202x.get(0).getLongitude();
                        this.f37151o[6] = this.f37202x.get(0).getLatitude();
                    } else {
                        int i11 = i10 * 2;
                        int i12 = i10 - 1;
                        dArr[i11 + 5] = this.f37202x.get(i10).getLongitude() - this.f37202x.get(i12).getLongitude();
                        this.f37151o[i11 + 6] = this.f37202x.get(i10).getLatitude() - this.f37202x.get(i12).getLatitude();
                    }
                    int i13 = i10 * 3;
                    this.f37152p[i13] = this.f37202x.get(i10).getLongitude();
                    this.f37152p[i13 + 1] = this.f37202x.get(i10).getLatitude();
                    this.f37152p[i13 + 2] = 0.0d;
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m40919c() {
        synchronized (this.f37202x) {
            try {
                if (this.f37202x.size() < 2) {
                    return false;
                }
                this.f37154r.setLatitude(this.f37202x.get(0).getLatitude());
                this.f37154r.setLongitude(this.f37202x.get(0).getLongitude());
                this.f37155s.setLatitude(this.f37202x.get(0).getLatitude());
                this.f37155s.setLongitude(this.f37202x.get(0).getLongitude());
                for (GeoPoint geoPoint : this.f37202x) {
                    if (this.f37154r.getLatitude() >= geoPoint.getLatitude()) {
                        this.f37154r.setLatitude(geoPoint.getLatitude());
                    }
                    if (this.f37154r.getLongitude() >= geoPoint.getLongitude()) {
                        this.f37154r.setLongitude(geoPoint.getLongitude());
                    }
                    if (this.f37155s.getLatitude() <= geoPoint.getLatitude()) {
                        this.f37155s.setLatitude(geoPoint.getLatitude());
                    }
                    if (this.f37155s.getLongitude() <= geoPoint.getLongitude()) {
                        this.f37155s.setLongitude(geoPoint.getLongitude());
                    }
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40921a(List<GeoPoint> list) {
        if (list == null) {
            C16412h0.m82600a("points list can not be null!");
            return;
        }
        if (list.size() < 2) {
            C16412h0.m82600a("points count can not be less than two!");
            return;
        }
        synchronized (this.f37202x) {
            this.f37202x.clear();
            this.f37202x.addAll(list);
            this.f37156t = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40923a(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        this.f37153q = iArr;
    }

    /* JADX INFO: renamed from: a */
    public void m40922a(boolean z10) {
        this.f37143g = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m40920a(C7681z c7681z) {
        this.f37137a = c7681z;
    }

    @Override // com.baidu.platform.comapi.map.AbstractC7661f
    /* JADX INFO: renamed from: a */
    public String mo40894a() {
        String strM40895a;
        synchronized (this.f37202x) {
            try {
                if (this.f37156t) {
                    this.f37156t = !m40918b();
                }
                strM40895a = m40895a(this.f37158v);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM40895a;
    }
}
