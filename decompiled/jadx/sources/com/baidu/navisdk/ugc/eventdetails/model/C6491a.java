package com.baidu.navisdk.ugc.eventdetails.model;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.ugc.C5359a;
import com.baidu.navisdk.ugc.eventdetails.control.C6483b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.MapItem;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6491a {

    /* JADX INFO: renamed from: t */
    public String f30073t;

    /* JADX INFO: renamed from: u */
    public String f30074u;

    /* JADX INFO: renamed from: v */
    public int f30075v;

    /* JADX INFO: renamed from: w */
    public int f30076w;

    /* JADX INFO: renamed from: x */
    public String f30077x;

    /* JADX INFO: renamed from: y */
    public int f30078y;

    /* JADX INFO: renamed from: a */
    public String f30054a = null;

    /* JADX INFO: renamed from: b */
    public String f30055b = null;

    /* JADX INFO: renamed from: c */
    public int f30056c = -1;

    /* JADX INFO: renamed from: d */
    public int f30057d = -1;

    /* JADX INFO: renamed from: e */
    public String f30058e = null;

    /* JADX INFO: renamed from: f */
    public int f30059f = 10;

    /* JADX INFO: renamed from: g */
    public int f30060g = 4;

    /* JADX INFO: renamed from: h */
    private int f30061h = 0;

    /* JADX INFO: renamed from: i */
    private int f30062i = 0;

    /* JADX INFO: renamed from: j */
    private int f30063j = -1;

    /* JADX INFO: renamed from: k */
    public int f30064k = 1;

    /* JADX INFO: renamed from: l */
    private boolean f30065l = false;

    /* JADX INFO: renamed from: m */
    private boolean f30066m = true;

    /* JADX INFO: renamed from: n */
    private boolean f30067n = true;

    /* JADX INFO: renamed from: o */
    public int f30068o = -1;

    /* JADX INFO: renamed from: p */
    public int f30069p = -1;

    /* JADX INFO: renamed from: q */
    public int f30070q = 1;

    /* JADX INFO: renamed from: r */
    public double f30071r = 0.0d;

    /* JADX INFO: renamed from: s */
    public double f30072s = 0.0d;

    /* JADX INFO: renamed from: z */
    private boolean f30079z = false;

    /* JADX INFO: renamed from: A */
    private boolean f30053A = false;

    /* JADX INFO: renamed from: c */
    private boolean m31855c(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        if (bundle.containsKey(MapParams.PanoramaKeys.EVENT_TYPE)) {
            this.f30061h = bundle.getInt(MapParams.PanoramaKeys.EVENT_TYPE);
        }
        if (bundle.containsKey("source")) {
            this.f30059f = bundle.getInt("source");
        }
        if (bundle.containsKey("page")) {
            this.f30060g = bundle.getInt("page");
        }
        this.f30064k = 4;
        return true;
    }

    /* JADX INFO: renamed from: d */
    private boolean m31856d(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        this.f30066m = true;
        this.f30067n = true;
        if (bundle.containsKey(MapItem.KEY_BZID)) {
            this.f30076w = bundle.getInt(MapItem.KEY_BZID);
        } else {
            this.f30076w = 0;
        }
        if (bundle.containsKey("clickType")) {
            this.f30075v = bundle.getInt("clickType");
        } else {
            this.f30075v = 0;
        }
        if (bundle.containsKey(MapParams.PanoramaKeys.EVENT_TYPE)) {
            this.f30061h = bundle.getInt(MapParams.PanoramaKeys.EVENT_TYPE);
        } else {
            this.f30061h = 0;
        }
        if (bundle.containsKey("source")) {
            this.f30059f = bundle.getInt("source");
        } else {
            this.f30059f = 10;
        }
        if (C5359a.m25692b(this.f30061h)) {
            this.f30059f = 15;
        }
        if (bundle.containsKey("page")) {
            this.f30060g = bundle.getInt("page");
        } else {
            this.f30060g = m31854c(this.f30059f);
        }
        if (bundle.containsKey("inter_role")) {
            this.f30063j = bundle.getInt("inter_role", 0);
        } else {
            this.f30063j = -1;
        }
        this.f30056c = bundle.getInt(MapItem.KEY_JAM_INDEX, -1);
        this.f30057d = bundle.getInt("jamVersion", -1);
        if (bundle.containsKey("routeMD5")) {
            this.f30058e = bundle.getString("routeMD5", "");
        } else {
            this.f30058e = null;
        }
        if (bundle.containsKey("pass")) {
            this.f30065l = bundle.getBoolean("pass", false);
        } else {
            this.f30065l = false;
        }
        if (bundle.containsKey("x") && bundle.containsKey("y")) {
            this.f30071r = bundle.getDouble("x");
            this.f30072s = bundle.getDouble("y");
        } else {
            this.f30071r = 0.0d;
            this.f30072s = 0.0d;
        }
        if (this.f30059f == 13) {
            m31853b(bundle);
        }
        this.f30064k = C6483b.m31803b(this.f30061h);
        if (bundle.containsKey("notShowAvoidCongestion")) {
            this.f30079z = bundle.getBoolean("notShowAvoidCongestion", false);
        } else {
            this.f30079z = false;
        }
        if (C6483b.m31808d(this.f30061h)) {
            this.f30079z = true;
        }
        if (this.f30059f == 15) {
            this.f30064k = 5;
        }
        if (bundle.containsKey("onroute")) {
            this.f30062i = bundle.getInt("onroute");
        } else if (this.f30059f == 4 || this.f30061h == 3101) {
            this.f30062i = 1;
        } else {
            this.f30062i = 0;
        }
        if (bundle.containsKey("eventName")) {
            this.f30073t = bundle.getString("eventName", null);
        } else {
            this.f30073t = null;
        }
        if (bundle.containsKey("uid")) {
            this.f30074u = bundle.getString("uid", null);
        } else {
            this.f30074u = null;
        }
        if (C5359a.m25692b(this.f30061h)) {
            this.f30066m = false;
        } else if (bundle.containsKey("isHighlightedState")) {
            this.f30066m = bundle.getBoolean("isHighlightedState", this.f30066m);
        }
        if (bundle.containsKey("chatId")) {
            this.f30077x = bundle.getString("chatId");
        }
        if (bundle.containsKey("nType")) {
            bundle.getInt("nType");
        }
        if (bundle.containsKey("nFrom")) {
            this.f30078y = bundle.getInt("nFrom");
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", toString());
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    private int m31857s() {
        if (this.f30059f == 13) {
            return 3;
        }
        int i10 = this.f30070q;
        return (i10 == 2 || i10 == 3 || C6483b.m31806c(this.f30061h)) ? 2 : 1;
    }

    /* JADX INFO: renamed from: a */
    public boolean m31860a() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "checkBaseParams: " + toString());
        }
        if (this.f30059f == 13 && this.f30068o < 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "点击黄条 getView: return null yellowId:" + this.f30068o);
            }
            return false;
        }
        int i10 = this.f30064k;
        if ((i10 == 1 || i10 == 2) && TextUtils.isEmpty(this.f30054a)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "ugc 面板 getView: return null； eventId is null");
            }
            return false;
        }
        if (this.f30064k != 3 || this.f30056c >= 0 || !TextUtils.isEmpty(this.f30054a)) {
            return true;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "拥堵详情面板 getView: return null； mJamIndex：" + this.f30056c + ", mEventId:" + this.f30054a);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m31862b() {
        this.f30054a = null;
        this.f30055b = null;
        this.f30061h = 0;
        this.f30059f = 10;
        this.f30060g = 4;
        this.f30062i = 0;
        this.f30063j = -1;
        this.f30064k = 1;
        this.f30056c = -1;
        this.f30057d = -1;
        this.f30058e = null;
        this.f30065l = false;
        this.f30066m = true;
        this.f30067n = true;
        this.f30068o = -1;
        this.f30069p = -1;
        this.f30070q = 1;
        this.f30071r = 0.0d;
        this.f30072s = 0.0d;
        this.f30073t = null;
        this.f30074u = null;
        this.f30075v = 0;
        this.f30076w = 0;
        this.f30079z = false;
        this.f30053A = false;
        this.f30077x = null;
        this.f30078y = 0;
    }

    /* JADX INFO: renamed from: e */
    public int m31866e() {
        if (this.f30064k == 2) {
            return 1;
        }
        if (!TextUtils.isEmpty(this.f30077x) && !"0".equals(this.f30077x)) {
            return 0;
        }
        int i10 = this.f30064k;
        if (i10 == 3) {
            return m31852a(this.f30054a) ? 0 : 1;
        }
        if (i10 == 4) {
            return 1;
        }
        return i10 == 5 ? 2 : 0;
    }

    /* JADX INFO: renamed from: f */
    public int m31867f() {
        return C5359a.m25691a(this.f30061h);
    }

    /* JADX INFO: renamed from: g */
    public int m31868g() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "getTruckViaEndPointBtnType mEventId: " + this.f30054a + ", uid: " + this.f30074u + ", eventName:" + this.f30073t + ", locX:" + this.f30071r + ", locY:" + this.f30072s);
        }
        if (TextUtils.isEmpty(this.f30074u)) {
            double d10 = this.f30071r;
            if ((d10 == 0.0d && this.f30072s == 0.0d) || d10 == Double.MIN_VALUE || this.f30072s == Double.MIN_VALUE) {
                return 0;
            }
        }
        int i10 = this.f30061h;
        if (i10 == 3104 || i10 == 3105) {
            return 0;
        }
        if (m31874m()) {
            return 1;
        }
        int i11 = this.f30060g;
        return (i11 == 8 || i11 == 3) ? 3 : 0;
    }

    /* JADX INFO: renamed from: h */
    public Bundle m31869h() {
        Bundle bundle = new Bundle();
        bundle.putInt("page", this.f30060g);
        bundle.putBoolean("isHighlightedState", this.f30066m);
        bundle.putBoolean("isZoomBaseMap", this.f30067n);
        bundle.putBoolean("isImPanel", true);
        return bundle;
    }

    /* JADX INFO: renamed from: i */
    public Bundle m31870i() {
        Bundle bundle = new Bundle();
        bundle.putInt(MapItem.KEY_JAM_INDEX, this.f30056c);
        bundle.putInt("jamVersion", this.f30057d);
        bundle.putString("event_id", this.f30054a);
        bundle.putString("routeMD5", this.f30058e);
        bundle.putInt("page", this.f30060g);
        bundle.putBoolean("isHighlightedState", this.f30066m);
        bundle.putBoolean("isOrientationChange", this.f30053A);
        bundle.putInt("source", this.f30059f);
        return bundle;
    }

    /* JADX INFO: renamed from: j */
    public int m31871j() {
        if (this.f30076w != 999 || this.f30075v != 8) {
            return m31857s();
        }
        if (C6483b.m31806c(this.f30061h)) {
            return 2;
        }
        return m31857s();
    }

    /* JADX INFO: renamed from: k */
    public boolean m31872k() {
        int i10 = this.f30070q;
        return i10 == 2 || i10 == 3;
    }

    /* JADX INFO: renamed from: l */
    public boolean m31873l() {
        return this.f30060g == 4;
    }

    /* JADX INFO: renamed from: m */
    public boolean m31874m() {
        int i10 = this.f30060g;
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: renamed from: n */
    public boolean m31875n() {
        return this.f30059f == 10;
    }

    /* JADX INFO: renamed from: o */
    public boolean m31876o() {
        int i10 = this.f30062i;
        return i10 == 1 || i10 == 2 || (this.f30059f == 13 && this.f30069p != -1);
    }

    /* JADX INFO: renamed from: p */
    public boolean m31877p() {
        int i10;
        int i11;
        int i12;
        if (!this.f30079z && (i10 = this.f30059f) != 11 && i10 != 13 && i10 != 5 && i10 != 14 && (i11 = this.f30060g) != 4 && (i12 = this.f30070q) != 3 && i12 != 2) {
            if (i11 != 1 && i11 != 2 && i11 != 7) {
                return (i11 == 3 || i11 == 6) && !this.f30065l && this.f30062i == 1;
            }
            if (!this.f30065l && this.f30062i == 1 && this.f30064k != 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public boolean m31878q() {
        return this.f30064k == 4;
    }

    /* JADX INFO: renamed from: r */
    public boolean m31879r() {
        return this.f30064k == 2;
    }

    public String toString() {
        return "BNEventBaseDataModel{mEventId='" + this.f30054a + "', mBduss='" + this.f30055b + "', mJamIndex=" + this.f30056c + ", mJamVersion=" + this.f30057d + ", mRouteMD5='" + this.f30058e + "', mSource=" + this.f30059f + ", mPage=" + this.f30060g + ", mVirtualType=" + this.f30061h + ", onRoute=" + this.f30062i + ", mInteractionRole=" + this.f30063j + ", mPanelType=" + this.f30064k + ", isPassEvent=" + this.f30065l + ", isNeedHighLighted=" + this.f30066m + ", isZoomBaseMap=" + this.f30067n + ", yellowId=" + this.f30068o + ", roadNo=" + this.f30069p + ", eventName=" + this.f30073t + ", uid=" + this.f30074u + '}';
    }

    /* JADX INFO: renamed from: c */
    private int m31854c(int i10) {
        if (i10 == 12) {
            return 5;
        }
        if (i10 == 13) {
            return 3;
        }
        switch (i10) {
            case 1:
            case 3:
            case 4:
                return 1;
            case 2:
                return 2;
            case 5:
            case 6:
                return 3;
            default:
                return 4;
        }
    }

    /* JADX INFO: renamed from: c */
    public int m31864c() {
        return this.f30061h;
    }

    /* JADX INFO: renamed from: b */
    private void m31853b(Bundle bundle) {
        this.f30068o = bundle.getInt("yellow_id", -1);
        this.f30066m = true;
        this.f30067n = bundle.getBoolean("is_jump_flag", true);
        this.f30069p = bundle.getInt("road_no", -1);
    }

    /* JADX INFO: renamed from: b */
    public void m31863b(int i10) {
        if (this.f30061h <= 0) {
            this.f30061h = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m31851a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "parseBundle: " + bundle);
        }
        if (bundle == null) {
            return false;
        }
        if (bundle.containsKey("source")) {
            this.f30059f = bundle.getInt("source");
        }
        if (this.f30059f == 11) {
            return m31855c(bundle);
        }
        return m31856d(bundle);
    }

    /* JADX INFO: renamed from: a */
    public Bundle m31858a(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(MapItem.KEY_JAM_INDEX, this.f30056c);
        bundle.putInt("jamVersion", this.f30057d);
        bundle.putString("event_id", this.f30054a);
        bundle.putString("routeMD5", this.f30058e);
        bundle.putInt("page", this.f30060g);
        bundle.putInt("ugcPanelHeight", i10);
        bundle.putBoolean("isHighlightedState", this.f30066m);
        bundle.putBoolean("isZoomBaseMap", this.f30067n);
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public boolean m31861a(String str, Bundle bundle, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "initBaseData: " + bundle + ",eventId: " + str + ", " + str2);
        }
        m31862b();
        this.f30054a = str;
        if (str2 == null) {
            str2 = "";
        }
        this.f30055b = str2;
        return m31851a(bundle);
    }

    /* JADX INFO: renamed from: a */
    private boolean m31852a(String str) {
        return (TextUtils.isEmpty(str) || JNIGuidanceControl.getInstance().uidCodecDecode(str) == 0 || "0".equals(str)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public void m31859a(boolean z10) {
        this.f30053A = z10;
    }

    /* JADX INFO: renamed from: d */
    public int m31865d() {
        int i10;
        int i11 = this.f30060g;
        if (i11 == 4 || (i10 = this.f30059f) == 5 || i10 == 14 || i10 == 15) {
            return 0;
        }
        int i12 = this.f30064k;
        if (i12 == 4) {
            return 3;
        }
        int i13 = this.f30078y;
        if (i13 == 1) {
            return 1;
        }
        if (i13 == 2) {
            return 0;
        }
        if (i12 == 3) {
            return this.f30061h == 3101 ? 2 : 1;
        }
        int i14 = this.f30070q;
        if (i14 == 2 || i14 == 3) {
            return i11 == 3 ? 2 : 0;
        }
        return (!TextUtils.isEmpty(this.f30054a) || this.f30056c >= 0) ? 2 : 0;
    }
}
