package com.baidu.navisdk.poisearch;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.cmdrequest.AbstractC4525a;
import com.baidu.navisdk.cmdrequest.C4535f;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4769q;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.jni.nativeif.JNISearchControl;
import com.baidu.navisdk.model.datastruct.C4904j;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.offlinedata.BNOfflineDataManager;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;

/* JADX INFO: loaded from: classes2.dex */
public class CmdSearchByPoint extends AbstractC4525a implements JNISearchConst {

    /* JADX INFO: renamed from: c */
    C4918x f26390c;

    /* JADX INFO: renamed from: d */
    Integer f26391d;

    /* JADX INFO: renamed from: e */
    GeoPoint f26392e;

    /* JADX INFO: renamed from: f */
    int f26393f = -1;

    /* JADX INFO: renamed from: g */
    int f26394g = -1;

    /* JADX INFO: renamed from: h */
    Integer f26395h = 3;

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: a */
    public C4535f mo20040a() {
        int i10;
        if (this.f26391d.intValue() == 1) {
            Integer num = this.f26395h;
            if (num != null) {
                this.f26390c = m25993a(this.f26392e, num.intValue());
            } else {
                C4904j[] districtsByPoint = JNISearchControl.sInstance.getDistrictsByPoint(this.f26392e);
                if (districtsByPoint != null && districtsByPoint.length > 1) {
                    C4904j c4904j = districtsByPoint[1];
                    if (c4904j == null || !((i10 = c4904j.f23347a) == 2 || i10 == 3)) {
                        return this.f21705a;
                    }
                    int i11 = (i10 == 2 && BNOfflineDataManager.getInstance().isProvinceDataDownload(c4904j.f23348b)) ? 0 : 1;
                    C4751a.m21395a().m21396d(new C4769q(this.f26392e, districtsByPoint[0], districtsByPoint[1]));
                    this.f26390c = m25994a(this.f26392e, i11, c4904j.f23348b);
                }
            }
            if (this.f26390c != null) {
                this.f21705a.m20096c();
            }
        } else if (this.f26391d.intValue() == 2) {
            C4904j[] districtsByPoint2 = JNISearchControl.sInstance.getDistrictsByPoint(this.f26392e);
            if (districtsByPoint2 == null || districtsByPoint2.length <= 1) {
                this.f21705a.m20090a(-9999);
            } else {
                for (int i12 = 0; i12 < 2; i12++) {
                    C4904j c4904j2 = districtsByPoint2[i12];
                    if (c4904j2 == null) {
                        return this.f21705a;
                    }
                    int i13 = c4904j2.f23347a;
                    if (i13 == 3) {
                        this.f26393f = c4904j2.f23348b;
                    } else if (i13 == 2) {
                        this.f26394g = c4904j2.f23348b;
                    }
                }
                C4751a.m21395a().m21396d(new C4769q(this.f26392e, districtsByPoint2[0], districtsByPoint2[1]));
                this.f21705a.m20096c();
            }
        }
        return this.f21705a;
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: b */
    public void mo20055b(C4538i c4538i) {
        this.f26392e = (GeoPoint) c4538i.f21747d.get("param.search.point");
        this.f26391d = (Integer) c4538i.f21747d.get("param.search.subtype");
        this.f26395h = (Integer) c4538i.f21747d.get("param.search.netmode");
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: c */
    public void mo20041c() {
        if (this.f26391d.intValue() != 2) {
            C4926e c4926e = (C4926e) C4924c.m22463a().m22466a("PoiSearchModel");
            if (c4926e != null) {
                c4926e.m22469a(this.f26390c);
            }
            C4538i c4538i = this.f21706b;
            if (c4538i.f21749f) {
                return;
            }
            Message messageObtainMessage = c4538i.f21748e.obtainMessage(c4538i.f21750g);
            messageObtainMessage.arg1 = 0;
            messageObtainMessage.obj = new C4539j(this.f21706b, this.f26390c);
            messageObtainMessage.sendToTarget();
            this.f21706b.f21749f = true;
            return;
        }
        C4538i c4538i2 = this.f21706b;
        if (c4538i2.f21749f) {
            return;
        }
        Message messageObtainMessage2 = c4538i2.f21748e.obtainMessage(c4538i2.f21750g);
        messageObtainMessage2.arg1 = 0;
        Bundle bundle = new Bundle();
        bundle.putInt("city", this.f26393f);
        bundle.putInt("provice", this.f26394g);
        bundle.putInt("LatitudeE6", this.f26392e.getLatitudeE6());
        bundle.putInt("LongitudeE6", this.f26392e.getLongitudeE6());
        messageObtainMessage2.obj = new C4539j(this.f21706b, bundle);
        messageObtainMessage2.sendToTarget();
        this.f21706b.f21749f = true;
    }

    /* JADX INFO: renamed from: a */
    public static void m25992a(C4538i c4538i, int i10, GeoPoint geoPoint, int i11) {
        c4538i.f21747d.put("param.search.subtype", Integer.valueOf(i10));
        c4538i.f21747d.put("param.search.point", geoPoint);
        c4538i.f21747d.put("param.search.netmode", Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: a */
    public static void m25991a(C4538i c4538i, int i10, GeoPoint geoPoint) {
        c4538i.f21747d.put("param.search.subtype", Integer.valueOf(i10));
        c4538i.f21747d.put("param.search.point", geoPoint);
    }

    /* JADX INFO: renamed from: a */
    public C4918x m25993a(GeoPoint geoPoint, int i10) {
        C4904j districtByPoint;
        int i11;
        if (geoPoint == null || (districtByPoint = JNISearchControl.sInstance.getDistrictByPoint(geoPoint, i10)) == null || ((i11 = districtByPoint.f23347a) != 2 && i11 != 3)) {
            return null;
        }
        return m25994a(geoPoint, i10, districtByPoint.f23348b);
    }

    /* JADX INFO: renamed from: a */
    public C4918x m25994a(GeoPoint geoPoint, int i10, int i11) {
        if (geoPoint != null && i11 != 0) {
            Bundle bundle = new Bundle();
            bundle.putInt("CenterX", geoPoint.getLongitudeE6());
            bundle.putInt("CenterY", geoPoint.getLatitudeE6());
            bundle.putInt("DistrictId", JNISearchControl.sInstance.getCompDistrictId(i11));
            Bundle bundle2 = new Bundle();
            if (JNISearchControl.sInstance.getNearestPoiByPoint(bundle, bundle2) != 0) {
                return null;
            }
            if (!bundle2.containsKey("DistrictId") || bundle2.getInt("DistrictId", 0) == 0) {
                bundle2.putInt("DistrictId", i11);
            }
            return JNISearchControl.sInstance.parsePoiBundle(bundle2);
        }
        LogUtil.m37974e("", "getPoiByPoint: invalid args!");
        return null;
    }
}
