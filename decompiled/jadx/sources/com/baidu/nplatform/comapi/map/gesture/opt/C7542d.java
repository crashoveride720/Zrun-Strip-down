package com.baidu.nplatform.comapi.map.gesture.opt;

import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.nplatform.comapi.map.gesture.C7534a;
import com.baidu.nplatform.comapi.map.gesture.detector.C7538b;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.opt.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7542d extends AbstractC7539a {

    /* JADX INFO: renamed from: l */
    public static boolean f36279l = false;

    /* JADX INFO: renamed from: b */
    private GeoPoint f36280b;

    /* JADX INFO: renamed from: c */
    private int f36281c;

    /* JADX INFO: renamed from: d */
    private float f36282d;

    /* JADX INFO: renamed from: e */
    private C7534a.c f36283e;

    /* JADX INFO: renamed from: f */
    private C7534a.c f36284f;

    /* JADX INFO: renamed from: g */
    private C7538b f36285g;

    /* JADX INFO: renamed from: h */
    private boolean f36286h;

    /* JADX INFO: renamed from: i */
    private double f36287i;

    /* JADX INFO: renamed from: j */
    private int f36288j;

    /* JADX INFO: renamed from: k */
    private float f36289k;

    public C7542d(ViewOnKeyListenerC7547l viewOnKeyListenerC7547l) {
        super(viewOnKeyListenerC7547l);
        this.f36286h = false;
        this.f36287i = 0.0d;
    }

    /* JADX INFO: renamed from: b */
    private void m39988b(C7504b c7504b) {
        if (c7504b == null) {
            return;
        }
        C7538b c7538b = this.f36285g;
        double dAbs = Math.abs(new C7534a.c(new C7534a.a(c7538b.f36265b.f36243a, c7538b.f36266c.f36243a), this.f36285g.f36265b).f36247a);
        C7538b c7538b2 = this.f36285g;
        double dAbs2 = Math.abs(new C7534a.c(new C7534a.a(c7538b2.f36265b.f36244b, c7538b2.f36266c.f36244b), this.f36285g.f36265b).f36247a);
        double d10 = this.f36287i;
        if (d10 == 0.0d || d10 * this.f36284f.f36248b >= 0.0d) {
            if (this.f36286h) {
                float f10 = (float) ((((double) this.f36281c) + this.f36283e.f36247a) % 360.0d);
                c7504b.f36057b = f10;
                this.f36288j = (int) f10;
            } else {
                double d11 = this.f36284f.f36248b;
                boolean z10 = false;
                boolean z11 = (d11 < 1.0d && dAbs > 60.0d) || (d11 > 1.0d && Math.abs(dAbs - 180.0d) > 60.0d);
                double d12 = this.f36284f.f36248b;
                if ((d12 > 1.0d && dAbs2 > 60.0d) || (d12 < 1.0d && Math.abs(dAbs2 - 180.0d) > 60.0d)) {
                    z10 = true;
                }
                if ((z11 || z10) && Math.abs(this.f36283e.f36247a) > 10.0d) {
                    this.f36286h = true;
                    this.f36281c = (int) (((double) this.f36281c) - this.f36283e.f36247a);
                }
            }
            this.f36287i = this.f36284f.f36248b;
        }
    }

    @Override // com.baidu.nplatform.comapi.map.gesture.opt.AbstractC7539a
    /* JADX INFO: renamed from: a */
    public void mo39980a(C7538b c7538b) {
        double longitudeE6;
        double latitudeE6;
        this.f36286h = false;
        if (this.f36271a.m40144q() == null || this.f36271a.getMapStatus() == null) {
            return;
        }
        int x10 = (int) c7538b.f36267d.getX();
        int y10 = (int) c7538b.f36267d.getY();
        if (x10 < 0) {
            x10 = 0;
        }
        int i10 = y10 >= 0 ? y10 : 0;
        GeoPoint geoPointM40098d = this.f36271a.m40098d((this.f36271a.getMapStatus().f36062g.f36081b - this.f36271a.getMapStatus().f36062g.f36080a) / 2, (this.f36271a.getMapStatus().f36062g.f36083d - this.f36271a.getMapStatus().f36062g.f36082c) / 2);
        if (geoPointM40098d != null) {
            longitudeE6 = geoPointM40098d.getLongitudeE6();
            latitudeE6 = geoPointM40098d.getLatitudeE6();
        } else {
            longitudeE6 = 0.0d;
            latitudeE6 = 0.0d;
        }
        this.f36271a.m40030a(5, 1, (i10 << 16) | x10, 0, 0, longitudeE6, latitudeE6, 0.0d, 0.0d);
        if (this.f36288j != this.f36281c) {
            C4591b.m20535f().m20553d("sx");
        }
        float f10 = this.f36289k;
        float f11 = this.f36282d;
        if (f10 - f11 > 0.5d) {
            C4591b.m20535f().m20541a((int) this.f36289k);
            C4591b.m20535f().m20553d("gb");
        } else if (f11 - f10 > 0.5d) {
            C4591b.m20535f().m20541a((int) this.f36289k);
            C4591b.m20535f().m20553d("gs");
        }
    }

    @Override // com.baidu.nplatform.comapi.map.gesture.opt.AbstractC7539a
    /* JADX INFO: renamed from: c */
    public void mo39982c(C7538b c7538b) {
        this.f36285g = c7538b;
        this.f36283e = new C7534a.c(c7538b.f36264a, c7538b.f36266c);
        this.f36284f = new C7534a.c(c7538b.f36265b, c7538b.f36266c);
        C7504b mapStatus = this.f36271a.getMapStatus();
        if (mapStatus == null) {
            return;
        }
        m39989c(mapStatus);
        if (this.f36271a.m40116g() && this.f36271a.m40138n() != ViewOnKeyListenerC7547l.c.STREET) {
            m39987a(mapStatus);
            m39988b(mapStatus);
        }
        LogUtil.m37974e("dingbbinpage", "zoomrotateopt perform level is " + mapStatus.f36056a);
        LogUtil.m37974e("mytestmapStatus", mapStatus.f36056a + "");
        this.f36271a.mo39994a((int) mapStatus.f36064i, (int) mapStatus.f36065j, true);
        this.f36271a.m40045a(mapStatus, ViewOnKeyListenerC7547l.b.eAnimationNone);
        f36279l = true;
        this.f36271a.m40160y();
        f36279l = false;
    }

    /* JADX INFO: renamed from: c */
    private void m39989c(C7504b c7504b) {
        double dLog = Math.log(2.0d);
        if (dLog > 1.0E-7d || dLog < -1.0E-7d) {
            float fLog = this.f36282d + ((float) (Math.log(this.f36283e.f36248b) / dLog));
            c7504b.f36056a = fLog;
            this.f36289k = fLog;
        }
    }

    @Override // com.baidu.nplatform.comapi.map.gesture.opt.AbstractC7539a
    /* JADX INFO: renamed from: b */
    public void mo39981b(C7538b c7538b) {
        C7504b mapStatus;
        if (this.f36271a.m40144q() == null || (mapStatus = this.f36271a.getMapStatus()) == null) {
            return;
        }
        C7534a.b bVarM39957a = c7538b.f36264a.m39957a();
        this.f36280b = this.f36271a.m40098d((int) bVarM39957a.f36245a, (int) bVarM39957a.f36246b);
        float fM40135m = this.f36271a.m40135m();
        this.f36282d = fM40135m;
        int i10 = (int) mapStatus.f36057b;
        this.f36281c = i10;
        this.f36289k = fM40135m;
        this.f36288j = i10;
        this.f36287i = 0.0d;
    }

    /* JADX INFO: renamed from: a */
    private void m39987a(C7504b c7504b) {
        if (c7504b == null || this.f36280b == null) {
            return;
        }
        if (Math.abs(this.f36284f.f36249c.f36250a) > 0.0d || Math.abs(this.f36284f.f36249c.f36251b) > 0.0d) {
            c7504b.f36059d = this.f36280b.getLongitudeE6();
            c7504b.f36060e = this.f36280b.getLatitudeE6();
            C7534a.b bVarM39957a = this.f36285g.f36266c.m39957a();
            int i10 = this.f36271a.getMapStatus().f36062g.f36081b - this.f36271a.getMapStatus().f36062g.f36080a;
            int i11 = this.f36271a.getMapStatus().f36062g.f36083d - this.f36271a.getMapStatus().f36062g.f36082c;
            c7504b.f36064i = (long) (bVarM39957a.f36245a - ((double) (i10 / 2)));
            c7504b.f36065j = ((long) (bVarM39957a.f36246b - ((double) (i11 / 2)))) * (-1);
        }
    }
}
