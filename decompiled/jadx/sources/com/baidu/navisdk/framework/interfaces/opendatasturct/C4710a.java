package com.baidu.navisdk.framework.interfaces.opendatasturct;

import android.os.Bundle;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.opendatasturct.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4710a {

    /* JADX INFO: renamed from: A */
    public static String f22346A = "nViaductYawPosition";

    /* JADX INFO: renamed from: B */
    public static String f22347B = "bIsOriPosInPOI";

    /* JADX INFO: renamed from: C */
    public static String f22348C = "bIsMatchPosInPOI";

    /* JADX INFO: renamed from: D */
    public static String f22349D = "unHARResult";

    /* JADX INFO: renamed from: E */
    public static String f22350E = "nCurViaductState";

    /* JADX INFO: renamed from: F */
    public static String f22351F = "LongitudeOri";

    /* JADX INFO: renamed from: G */
    public static String f22352G = "LatitudeOri";

    /* JADX INFO: renamed from: H */
    public static String f22353H = "LongitudeDest";

    /* JADX INFO: renamed from: I */
    public static String f22354I = "LatitudeDest";

    /* JADX INFO: renamed from: J */
    public static String f22355J = "fPrjDist";

    /* JADX INFO: renamed from: K */
    public static String f22356K = "bIsVehicleFree";

    /* JADX INFO: renamed from: L */
    public static String f22357L = "bIsYawState";

    /* JADX INFO: renamed from: M */
    public static String f22358M = "fSpeed";

    /* JADX INFO: renamed from: N */
    public static String f22359N = "sExt";

    /* JADX INFO: renamed from: u */
    public static String f22360u = "enOriDRType";

    /* JADX INFO: renamed from: v */
    public static String f22361v = "nNextCrossDist";

    /* JADX INFO: renamed from: w */
    public static String f22362w = "bIsViaductYaw";

    /* JADX INFO: renamed from: x */
    public static String f22363x = "bIsMatchAtViaductArea";

    /* JADX INFO: renamed from: y */
    public static String f22364y = "bIsMatchAtTunnelArea";

    /* JADX INFO: renamed from: z */
    public static String f22365z = "nMatchPoiAreaType";

    /* JADX INFO: renamed from: a */
    public int f22366a;

    /* JADX INFO: renamed from: b */
    public int f22367b;

    /* JADX INFO: renamed from: c */
    public boolean f22368c;

    /* JADX INFO: renamed from: d */
    @Deprecated
    public boolean f22369d;

    /* JADX INFO: renamed from: e */
    @Deprecated
    public boolean f22370e;

    /* JADX INFO: renamed from: f */
    public int f22371f;

    /* JADX INFO: renamed from: g */
    public int f22372g;

    /* JADX INFO: renamed from: h */
    public boolean f22373h;

    /* JADX INFO: renamed from: i */
    public boolean f22374i;

    /* JADX INFO: renamed from: j */
    public int f22375j;

    /* JADX INFO: renamed from: k */
    public int f22376k;

    /* JADX INFO: renamed from: l */
    public double f22377l;

    /* JADX INFO: renamed from: m */
    public double f22378m;

    /* JADX INFO: renamed from: n */
    public double f22379n;

    /* JADX INFO: renamed from: o */
    public double f22380o;

    /* JADX INFO: renamed from: p */
    public float f22381p;

    /* JADX INFO: renamed from: q */
    public boolean f22382q;

    /* JADX INFO: renamed from: r */
    public boolean f22383r;

    /* JADX INFO: renamed from: s */
    public float f22384s;

    /* JADX INFO: renamed from: t */
    public String f22385t;

    /* JADX INFO: renamed from: a */
    public static C4710a m21245a(Bundle bundle) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMatchResultForVDR", "parseInstance bundle:" + bundle.toString());
        }
        C4710a c4710a = new C4710a();
        c4710a.f22366a = bundle.getInt(f22360u, -1);
        c4710a.f22367b = bundle.getInt(f22361v, -1);
        c4710a.f22368c = bundle.getBoolean(f22362w, false);
        c4710a.f22369d = bundle.getBoolean(f22363x, false);
        c4710a.f22370e = bundle.getBoolean(f22364y, false);
        c4710a.f22371f = bundle.getInt(f22365z, 0);
        c4710a.f22372g = bundle.getInt(f22346A, -1);
        c4710a.f22373h = bundle.getBoolean(f22347B, false);
        c4710a.f22374i = bundle.getBoolean(f22348C, false);
        c4710a.f22375j = bundle.getInt(f22349D, -1);
        c4710a.f22376k = bundle.getInt(f22350E, -1);
        c4710a.f22377l = bundle.getDouble(f22351F, -1.0d);
        c4710a.f22378m = bundle.getDouble(f22352G, -1.0d);
        c4710a.f22379n = bundle.getDouble(f22353H, -1.0d);
        c4710a.f22380o = bundle.getDouble(f22354I, -1.0d);
        c4710a.f22381p = bundle.getFloat(f22355J, -1.0f);
        c4710a.f22382q = bundle.getBoolean(f22356K, false);
        c4710a.f22383r = bundle.getBoolean(f22357L, false);
        c4710a.f22384s = bundle.getFloat(f22358M, -1.0f);
        c4710a.f22385t = bundle.getString(f22359N, null);
        return c4710a;
    }

    public String toString() {
        return "mEnOriDRType=" + this.f22366a + ",mNextCrossDist=" + this.f22367b + ",isViaductYaw=" + this.f22368c + ",isMatchAtViaductArea=" + this.f22369d + ",isMatchAtTunnelArea=" + this.f22370e + ",mMatchPoiAreaType=" + this.f22371f + ",mViaductYawPosition=" + this.f22372g + ",isOriPosInPOI=" + this.f22373h + ",isMatchPosInPOI=" + this.f22374i + ",mHARResult=" + this.f22375j + ",mCurViaductState=" + this.f22376k + ",mLongitudeOri=" + this.f22377l + ",mLatitudeOri=" + this.f22378m + ",mLongitudeDest=" + this.f22379n + ",mLatitudeDest=" + this.f22380o + ",mPrjDist=" + this.f22381p + ",isVehicleFree=" + this.f22382q + ",isYawState=" + this.f22383r + ",mSpeed=" + this.f22384s + ",mExt=" + this.f22385t;
    }
}
