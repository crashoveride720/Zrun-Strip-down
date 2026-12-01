package com.baidu.platform.comapi.wnplatform.p207b;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.location.CoordinateUtil;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p199k.C7759b;
import com.baidu.platform.comapi.walknavi.widget.p204d.C7782a;
import com.baidu.platform.comapi.wnplatform.ArEngineHelper;
import com.baidu.platform.comapi.wnplatform.model.OverLookingMode;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p210e.C7802c;
import com.baidu.platform.comapi.wnplatform.p210e.C7803d;
import com.baidu.platform.comapi.wnplatform.p210e.InterfaceC7800a;
import com.baidu.platform.comapi.wnplatform.p216j.C7825i;
import com.baidu.platform.comjni.bikenavi.JNIGuidanceControl;
import com.baidu.platform.comjni.tools.AppTools;
import com.google.protobuf.micro.MessageMicro;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.b.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7794a extends AbstractC7698a {

    /* JADX INFO: renamed from: a */
    private JNIGuidanceControl f38002a;

    /* JADX INFO: renamed from: b */
    private long f38003b;

    /* JADX INFO: renamed from: c */
    private int f38004c;

    /* JADX INFO: renamed from: d */
    private boolean f38005d;

    /* JADX INFO: renamed from: e */
    int f38006e;

    /* JADX INFO: renamed from: f */
    private boolean f38007f = false;

    /* JADX INFO: renamed from: g */
    private String f38008g;

    /* JADX INFO: renamed from: h */
    private String f38009h;

    /* JADX INFO: renamed from: i */
    private Point f38010i;

    public C7794a() {
        this.f38002a = null;
        this.f38003b = 0L;
        this.f38004c = 0;
        this.f38005d = false;
        long jM41158c = C7699b.m41013m().m41103h().m41158c();
        this.f38003b = jM41158c;
        if (jM41158c != 0) {
            this.f38002a = new JNIGuidanceControl();
        }
        this.f38005d = false;
        this.f38004c = 0;
    }

    /* JADX INFO: renamed from: a */
    private void m41916a(Point point, float f10, int i10) {
        Point pointM42153c;
        if (point != null) {
            C7699b.m41013m().m41081b("feedAr !!!" + point.getIntX() + "|" + point.getIntY() + "gpsacc:" + ((int) f10));
        }
        if (ArEngineHelper.m41871a().m41878b() == null) {
            return;
        }
        int i11 = this.f38004c;
        if (i11 < 3) {
            this.f38004c = i11 + 1;
            Point pointM42150a = C7825i.m42146b().m42150a();
            if (pointM42150a.getIntX() != 0 && pointM42150a.getIntY() != 0) {
                this.f38010i = pointM42150a;
                float[] fArr = {(float) pointM42150a.getDoubleX(), (float) pointM42150a.getDoubleY()};
                C7699b.m41013m().m41081b("updateLocation !!!" + ((int) fArr[0]) + "|" + ((int) fArr[1]) + "first:");
                ArEngineHelper.m41871a().m41878b().updateLocation(fArr, 1, false);
                return;
            }
        }
        if (point != null && point.getIntX() != 0 && point.getIntY() != 0) {
            Point pointBd09mcTogcj02ll = CoordinateUtil.bd09mcTogcj02ll(point.getIntX(), point.getIntY());
            this.f38010i = pointBd09mcTogcj02ll;
            float[] fArr2 = {(float) pointBd09mcTogcj02ll.getDoubleX(), (float) this.f38010i.getDoubleY()};
            C7699b.m41013m().m41081b("updateLocation !!!" + ((int) this.f38010i.getDoubleX()) + "|" + ((int) this.f38010i.getDoubleY()) + "onSetUp:" + C7782a.f37860a);
            ArEngineHelper.m41871a().m41878b().updateLocation(fArr2, 1, i10 == 4);
        }
        if (this.f38010i == null || (pointM42153c = C7825i.m42146b().m42153c()) == null) {
            return;
        }
        int distanceByMc = (int) AppTools.getDistanceByMc(CoordinateUtil.gcj02Tobd09mc(this.f38010i.getDoubleX(), this.f38010i.getDoubleY()), pointM42153c);
        C7699b.m41013m().m41081b("under enter:" + distanceByMc);
    }

    /* JADX INFO: renamed from: b */
    public boolean m41934b(int[] iArr, int[] iArr2) {
        C7799a.m42019c("WNaviGuidance.getShowPointMc", "" + iArr.toString() + " " + iArr2.toString());
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.getCarPointMC(this.f38003b, iArr, iArr2);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m41938c(boolean z10) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setBrowseStatus(this.f38003b, z10);
        }
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC7800a m41940d(int i10) {
        byte[] bArrGetProtobufResult;
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl == null || (bArrGetProtobufResult = jNIGuidanceControl.GetProtobufResult(this.f38003b, i10)) == null) {
            return null;
        }
        try {
            List<MessageMicro> listM42023a = C7803d.m42023a(bArrGetProtobufResult);
            if (listM42023a.size() >= 1) {
                return new C7802c(0, 31, listM42023a);
            }
        } catch (IOException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Bundle m41942e(int i10) {
        C7799a.m42019c("WNaviGuidance.getParagraphBound", "");
        Bundle bundle = new Bundle();
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.getParagraphBound(this.f38003b, i10, bundle);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: f */
    public Bundle m41946f(int i10) {
        C7799a.m42019c("WNaviGuidance.getRoutePlanResult", "" + i10);
        Bundle bundle = new Bundle();
        if (this.f38002a.getRouteResult(this.f38003b, i10, bundle)) {
            return bundle;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public void m41950g(Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.getTravelData(this.f38003b, bundle);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m41952h(int i10) {
        C7799a.m42019c("WNaviGuidance.setGuideTextMaxWordCnt", "");
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setGuideTextMaxWordCnt(this.f38003b, i10);
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m41955i(Bundle bundle) {
        C7799a.m42019c("WNaviGuidance.getGPSMatchResult", "" + bundle.toString());
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.getGPSMatchResult(this.f38003b, bundle);
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public void m41959j(Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.getMatchRouteInfo(this.f38003b, bundle);
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m41962k(int i10) {
        C7799a.m42019c("WNaviGuidance.setRotateMode", "" + i10);
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.setRotateMode(this.f38003b, i10);
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC7800a m41963l() {
        byte[] routeDataBuffer;
        C7799a.m42019c("WNaviGuidance.getRouteDataBuffer()", "");
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl == null || (routeDataBuffer = jNIGuidanceControl.getRouteDataBuffer(this.f38003b)) == null) {
            return null;
        }
        try {
            List<MessageMicro> listM42023a = C7803d.m42023a(routeDataBuffer);
            if (listM42023a.size() >= 1) {
                return new C7802c(0, 31, listM42023a);
            }
        } catch (IOException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public boolean m41966m(Bundle bundle) {
        C7799a.m42019c("WNaviGuidance.getSimpleGuideInfo", "" + bundle.toString());
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.getSimpleMapInfo(this.f38003b, bundle);
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public GeoPoint m41968n() {
        int i10;
        GeoPoint geoPoint = new GeoPoint(0, 0);
        int[] iArr = {0};
        int[] iArr2 = {0};
        if (!m41927a(iArr, iArr2) || (i10 = iArr[0]) == 0 || iArr2[0] == 0) {
            return C7699b.m41013m().m41114p().m42008c();
        }
        geoPoint.setLongitudeE6(i10);
        geoPoint.setLatitudeE6(iArr2[0]);
        return geoPoint;
    }

    /* JADX INFO: renamed from: o */
    public Point m41969o() {
        int i10;
        Point point = new Point(0, 0);
        int[] iArr = {0};
        int[] iArr2 = {0};
        if (m41934b(iArr, iArr2) && (i10 = iArr[0]) != 0 && iArr2[0] != 0) {
            point.setIntX(i10);
            point.setIntY(iArr2[0]);
        }
        return point;
    }

    /* JADX INFO: renamed from: p */
    public boolean m41970p() {
        return this.f38005d;
    }

    /* JADX INFO: renamed from: q */
    public int m41971q() {
        return 0;
    }

    /* JADX INFO: renamed from: r */
    public boolean m41972r() {
        C7799a.m42019c("WNaviGuidance.isBrowseStatus", "");
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.isBrowseStatus(this.f38003b);
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
        m41938c(true);
        this.f38002a = null;
        this.f38010i = null;
        this.f38004c = 0;
    }

    /* JADX INFO: renamed from: s */
    public boolean m41973s() {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.isEngineIndoorNaviDefine(this.f38003b);
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public boolean m41974t() {
        return this.f38007f;
    }

    /* JADX INFO: renamed from: u */
    public boolean m41975u() {
        C7799a.m42019c("WNaviGuidance.pauseRouteGuide", "");
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.pauseRouteGuide(this.f38003b);
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public void m41976v() {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.registerGetLaunchSystemTime(this.f38003b);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m41977w() {
        C7799a.m42019c("WNaviGuidance.resumeReRouteCalcRoute", "");
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.resumeReRouteCalcRoute(this.f38003b);
        }
    }

    /* JADX INFO: renamed from: x */
    public boolean m41978x() {
        C7799a.m42019c("WNaviGuidance.resumeRouteGuide", "");
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.resumeRouteGuide(this.f38003b);
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public boolean m41979y() {
        C7799a.m42019c("WNaviGuidance.startRouteGuide", "");
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl == null) {
            return false;
        }
        this.f38005d = true;
        return jNIGuidanceControl.startRouteGuide(this.f38003b);
    }

    /* JADX INFO: renamed from: z */
    public boolean m41980z() {
        C7799a.m42019c("WNaviGuidance.stopRouteGuide", "");
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.stopRouteGuide(this.f38003b);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m41937c(int i10) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setNaviType(this.f38003b, i10);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m41949g(int i10) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setGuidanceSpeed(this.f38003b, i10);
        }
    }

    /* JADX INFO: renamed from: j */
    public int m41957j() {
        return this.f38006e;
    }

    /* JADX INFO: renamed from: j */
    public void m41958j(int i10) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setNaviMode(this.f38003b, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public Point m41936c() {
        return this.f38010i;
    }

    /* JADX INFO: renamed from: g */
    public String m41948g() {
        return this.f38008g;
    }

    /* JADX INFO: renamed from: h */
    public boolean m41953h(Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.getCurViaPoiPanoImage(this.f38003b, bundle);
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public String m41951h() {
        return this.f38009h;
    }

    /* JADX INFO: renamed from: e */
    public byte[] m41944e() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public void m41943e(boolean z10) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setViewAllStatus(this.f38003b, z10);
        }
    }

    /* JADX INFO: renamed from: k */
    public int m41960k(Bundle bundle) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl == null) {
            return -1;
        }
        return jNIGuidanceControl.getRealTimeInfo(this.f38003b, bundle);
    }

    /* JADX INFO: renamed from: k */
    public Bundle m41961k() {
        C7799a.m42019c("WNaviGuidance.getNaviRouteBoundWithNoMargin", "");
        Bundle bundle = new Bundle();
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl == null || !jNIGuidanceControl.getNaviRouteBoundWithNoMargin(this.f38003b, bundle)) {
            return null;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public int m41939d() {
        C7799a.m42019c("WNaviGuidance.getCurCorrectDirection", "");
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return (int) jNIGuidanceControl.getCurCorrectDirection(this.f38003b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m41954i(int i10) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.setLocateMode(this.f38003b, i10);
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public Bundle[] m41967m() {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl == null) {
            return null;
        }
        return jNIGuidanceControl.getRouteSegments(this.f38003b);
    }

    /* JADX INFO: renamed from: f */
    public Bundle m41945f() {
        C7799a.m42019c("WNaviGuidance.getFirstParagraph", "");
        Bundle bundle = new Bundle();
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.getFirstParagraph(this.f38003b, bundle);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: i */
    public Bundle[] m41956i() {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl == null) {
            return null;
        }
        return jNIGuidanceControl.getLightInfos(this.f38003b);
    }

    /* JADX INFO: renamed from: d */
    public boolean m41941d(boolean z10) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.setShowLight(this.f38003b, z10);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m41947f(boolean z10) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.supportIndoorNavi(this.f38003b, z10);
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean m41965l(Bundle bundle) {
        C7799a.m42019c("WNaviGuidance.getRouteIDInfo", "" + bundle.toString());
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.getRouteIDInfo(this.f38003b, bundle);
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public void m41964l(int i10) {
        C7799a.m42019c("WNaviGuidance.setRouteStepFocus", "");
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setParagraphFocus(this.f38003b, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m41935b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (this.f38002a == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("x", iArr);
        bundle.putIntArray("y", iArr2);
        bundle.putIntArray("serial", iArr3);
        return this.f38002a.getViaNaviNodes(this.f38003b, bundle);
    }

    /* JADX INFO: renamed from: b */
    public boolean m41933b(String str) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.setNetStatistics(this.f38003b, str);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m41931b() {
        C7799a.m42019c("WNaviGuidance.PrepareRouteGuide", "");
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.prepareRouteGuide(this.f38003b);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m41932b(boolean z10) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.needShowPoiPanoImage(this.f38003b, z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m41930a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, String[] strArr, String[] strArr2, String[] strArr3) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl == null) {
            return false;
        }
        this.f38006e = iArr.length;
        return jNIGuidanceControl.setNaviNodes(this.f38003b, iArr, iArr2, iArr3, iArr4, strArr, strArr2, strArr3, null);
    }

    /* JADX INFO: renamed from: a */
    public boolean m41928a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (this.f38002a == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("type", iArr3);
        bundle.putIntArray("x", iArr);
        bundle.putIntArray("y", iArr2);
        return this.f38002a.getTrafficFacilities(this.f38003b, bundle);
    }

    /* JADX INFO: renamed from: a */
    public int m41917a(int i10, int i11, int i12, int i13, byte[] bArr, MapLanguage mapLanguage, String str) {
        C7799a.m42019c("WNaviGuidance.calcRoute_rtBusData", "" + bArr);
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.calcRoute(this.f38003b, i10, i11, i12, i13, bArr, (mapLanguage == null ? MapLanguage.CHINESE : mapLanguage).ordinal(), str);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public int m41918a(String str) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.SearchRoutePlan(this.f38003b, str);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public void m41919a(double d10, double d11, double d12, double d13, double d14, double d15) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.updateSensor(this.f38003b, d10, d11, d12, d13, d14, d15);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m41927a(int[] iArr, int[] iArr2) {
        C7799a.m42019c("WNaviGuidance.getShowPoint", "" + iArr.toString() + " " + iArr2.toString());
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.getCarPoint(this.f38003b, iArr, iArr2);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m41924a(double d10, double d11, float f10, float f11, float f12, float f13, String str, String str2, int i10, int i11, int i12, int i13, String str3, int i14) {
        int i15;
        Point point;
        this.f38008g = str;
        if (this.f38002a == null) {
            return false;
        }
        int i16 = 1;
        int i17 = i12 == 1 ? 1 : 0;
        if (i13 == 61 || i13 != 161) {
            i15 = i16;
        } else {
            if (TextUtils.equals("wf", str3)) {
                i16 = 2;
            } else if (TextUtils.equals("ml", str3)) {
                i15 = 4;
            } else if (TextUtils.equals("cl", str3)) {
                i16 = 8;
            }
            i15 = i16;
        }
        boolean zTriggerGPSDataChange = this.f38002a.triggerGPSDataChange(this.f38003b, d10, d11, f10, f11, f12, f13, str, str2, i10, i11, i17, i15, i14, LlmConfig.TEMPERATURE_MIN);
        Bundle bundle = new Bundle();
        C7699b.m41013m().m41116r().m41959j(bundle);
        int i18 = bundle.getInt("status");
        if (i18 == 4) {
            point = C7699b.m41013m().m41116r().m41969o();
        } else {
            point = new Point(bundle.getDouble("x"), bundle.getDouble("y"));
        }
        if (!(C7699b.m41013m().m41020G() instanceof C7759b)) {
            return zTriggerGPSDataChange;
        }
        m41916a(point, f12, i18);
        return zTriggerGPSDataChange;
    }

    /* JADX INFO: renamed from: a */
    public boolean m41925a(int i10, int i11, Bundle bundle) {
        C7799a.m42019c("WNaviGuidance.getStepGuideText", "");
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.getGuideParagraph(this.f38003b, i10, i11, bundle);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m41921a(int i10, int i11, int i12, String str, String str2) {
        C7799a.m42019c("WNaviGuidance.setVehiclePos", " " + i10 + " " + i11 + " " + i12);
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setVehiclePos(this.f38003b, i10, i11, i12, str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m41926a(OverLookingMode overLookingMode) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            return jNIGuidanceControl.setOriNaviOverlooking(this.f38003b, overLookingMode.getValue());
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m41922a(String str, String str2) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.showFloor(this.f38003b, str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41923a(boolean z10) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.showNPCModel(this.f38003b, z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41920a(int i10, int i11) {
        JNIGuidanceControl jNIGuidanceControl = this.f38002a;
        if (jNIGuidanceControl != null) {
            jNIGuidanceControl.setARRouteResID(this.f38003b, i10, i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m41929a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, String[] strArr) {
        if (this.f38002a == null) {
            return false;
        }
        int length = iArr.length;
        this.f38006e = length;
        String[] strArr2 = new String[length];
        String[] strArr3 = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr2[i10] = "";
        }
        for (int i11 = 0; i11 < length; i11++) {
            strArr3[i11] = "";
        }
        if (strArr != null && strArr.length > 0) {
            for (int i12 = 0; i12 < strArr.length; i12++) {
                if (strArr[i12] == null) {
                    strArr[i12] = "";
                }
            }
        }
        return this.f38002a.setNaviNodes(this.f38003b, iArr, iArr2, iArr3, iArr4, strArr2, strArr3, strArr, null);
    }
}
