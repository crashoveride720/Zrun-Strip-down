package com.baidu.navisdk.p159ui.routeguide.model;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.p159ui.routeguide.subview.util.C7035b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.k */
/* JADX INFO: loaded from: classes3.dex */
public class C6940k {

    /* JADX INFO: renamed from: b */
    private String f33669b;

    /* JADX INFO: renamed from: e */
    private Drawable f33672e;

    /* JADX INFO: renamed from: f */
    private String f33673f;

    /* JADX INFO: renamed from: a */
    private int f33668a = 0;

    /* JADX INFO: renamed from: c */
    private int f33670c = 1000;

    /* JADX INFO: renamed from: d */
    private boolean f33671d = false;

    /* JADX INFO: renamed from: a */
    public void m36587a(Bundle bundle, HashMap<String, Integer> map) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFollowGuideModel", "update: " + bundle);
        }
        this.f33668a = 0;
        this.f33669b = null;
        this.f33670c = 1000;
        this.f33671d = false;
        this.f33672e = null;
        this.f33673f = null;
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.NextTurnKind)) {
            this.f33668a = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.NextTurnKind, 0);
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.NextNextRoadName)) {
            this.f33669b = bundle.getString(RouteGuideParams.RGKey.SimpleGuideInfo.NextNextRoadName, null);
        }
        if (this.f33668a == 24 && TextUtils.isEmpty(this.f33669b)) {
            this.f33669b = "目的地";
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.DistCur2NextGP)) {
            this.f33670c = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.DistCur2NextGP, 1000);
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.HighwayExCur2NextGP)) {
            this.f33671d = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.HighwayExCur2NextGP) > 0;
        }
        int iM36584a = m36584a(map);
        if (iM36584a != -1) {
            if (C7035b.m37503a()) {
                try {
                    this.f33672e = JarUtils.getResources().getDrawable(iM36584a);
                } catch (Exception e10) {
                    e10.printStackTrace();
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (enumC7268i2.m38117c()) {
                        enumC7268i2.m38116c("RGFollowGuideModel", "update: ResourceNotFoundException" + this.f33668a);
                        enumC7268i2.m38108a("ResourceNotFoundException" + this.f33668a, new Throwable());
                    }
                }
            } else {
                this.f33672e = C7035b.m37501a(iM36584a);
            }
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("RGFollowGuideModel", "update: " + toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public String m36589b() {
        return this.f33669b;
    }

    /* JADX INFO: renamed from: c */
    public int m36590c() {
        return this.f33668a;
    }

    /* JADX INFO: renamed from: d */
    public Drawable m36591d() {
        return this.f33672e;
    }

    /* JADX INFO: renamed from: e */
    public void m36592e() {
        this.f33668a = 0;
        this.f33669b = null;
        this.f33670c = 1000;
        this.f33671d = false;
        this.f33672e = null;
        this.f33673f = null;
    }

    public String toString() {
        return "RGFollowGuideModel{mNextTurnKind=" + this.f33668a + ", mFollowRoadName='" + this.f33669b + "', mDistCur2NextGP=" + this.f33670c + ", mIsHighwayExCur2NextGP=" + this.f33671d + ", mExitCode=" + this.f33673f + "， mTurnNextIcon" + this.f33672e + '}';
    }

    /* JADX INFO: renamed from: a */
    public void m36586a(Drawable drawable, String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFollowGuideModel", "update: " + str);
        }
        this.f33668a = 0;
        this.f33670c = 1000;
        this.f33671d = false;
        this.f33673f = null;
        this.f33669b = str;
        this.f33672e = drawable;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFollowGuideModel", "update: " + toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m36588a(int i10) {
        int i11;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFollowGuideModel", "isShowFollowInfo() remainDist=" + i10 + ", mIsHighwayExCur2NextGP=" + this.f33671d + ", mDistCur2NextGP=" + this.f33670c + ", " + this.f33669b);
        }
        if (i10 >= 0 && (i11 = this.f33668a) > 0 && i11 < RouteGuideParams.sManeuverKindEnum.length && i10 <= 2000) {
            boolean z10 = this.f33671d;
            int i12 = this.f33670c;
            if (z10) {
                return i12 >= 0 && i12 <= 300;
            }
            if (i12 >= 0 && i12 <= 200) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private int m36584a(HashMap<String, Integer> map) {
        int i10;
        String str;
        if (map != null && !map.isEmpty() && (i10 = this.f33668a) > 0) {
            String[] strArr = RouteGuideParams.sManeuverKindEnum;
            if (i10 < strArr.length && (str = strArr[i10]) != null && map.containsKey(str)) {
                return map.get(strArr[this.f33668a]).intValue();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public String m36585a() {
        return this.f33673f;
    }
}
