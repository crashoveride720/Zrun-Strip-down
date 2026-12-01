package com.baidu.navisdk.comapi.trajectory;

import android.text.TextUtils;
import com.baidu.mapframework.location.LocationChangeListener;
import com.baidu.navisdk.comapi.geolocate.AbstractC4553a;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.naviresult.C5388a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4597a {

    /* JADX INFO: renamed from: a */
    protected int f21971a;

    /* JADX INFO: renamed from: b */
    protected AbstractC4553a f21972b = null;

    /* JADX INFO: renamed from: c */
    protected LocationChangeListener f21973c = null;

    /* JADX INFO: renamed from: d */
    protected boolean f21974d = true;

    /* JADX INFO: renamed from: e */
    protected boolean f21975e = false;

    /* JADX INFO: renamed from: f */
    protected boolean f21976f = false;

    /* JADX INFO: renamed from: g */
    protected boolean f21977g = false;

    /* JADX INFO: renamed from: h */
    private C4599c f21978h = new C4599c();

    /* JADX INFO: renamed from: a */
    public NaviTrajectory m20627a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38115c("getTrajectoryById uuid :" + str);
        }
        if (!C5098a.m23421a()) {
            enumC7268i.m38115c("getTrajectoryById fail uuid =" + str);
            return null;
        }
        if (!this.f21974d) {
            enumC7268i.m38115c("getTrajectoryById fail mIsNeedRecordTrack false");
            return null;
        }
        NaviTrajectory naviTrajectory = new NaviTrajectory();
        int trajectoryById = JNITrajectoryControl.sInstance.getTrajectoryById(str, naviTrajectory);
        if (TextUtils.equals(str, "1111111111")) {
            boolean zIsEmpty = TextUtils.isEmpty(naviTrajectory.mDataVersion);
            C4599c c4599c = this.f21978h;
            if (zIsEmpty) {
                naviTrajectory = c4599c.m20640b();
            } else {
                c4599c.m20638a(naviTrajectory);
            }
        }
        if (enumC7268i.m38117c()) {
            enumC7268i.m38115c("getTrajectoryById ret :" + trajectoryById + ", nt :" + naviTrajectory);
        }
        return naviTrajectory;
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo20631b();

    /* JADX INFO: renamed from: b */
    public ArrayList<NaviTrajectoryGPSData> m20632b(String str) {
        if (!this.f21974d) {
            EnumC7268i.TRAJECTORY.m38115c("getTrajectoryGPSList fail mIsNeedRecordTrack false");
            return null;
        }
        ArrayList<NaviTrajectoryGPSData> arrayList = new ArrayList<>();
        C7411b.m39083r().m39086a("17.0.20.1714", JNITrajectoryControl.sInstance.getTrajectoryGPSListDirect(str, arrayList) == 0 ? "1" : "0", String.valueOf(arrayList.size()));
        if (TextUtils.equals(str, "1111111111")) {
            int size = arrayList.size();
            C4599c c4599c = this.f21978h;
            if (size > 0) {
                c4599c.m20639a(arrayList);
            } else {
                arrayList = c4599c.m20637a();
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("getTrajectoryGPSList size :" + arrayList.size());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public boolean m20633c() {
        return C5232a.f25532j == 2;
    }

    /* JADX INFO: renamed from: d */
    public boolean m20634d() {
        return BNSettingManager.isMonkey();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.a$a */
    public class a extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f21979a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ HashMap f21980b;

        public a(String str, HashMap map) {
            this.f21979a = str;
            this.f21980b = map;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i.TRAJECTORY.m38122e(AbstractC4597a.this.mo20631b(), "requestUgcFee success! url=" + this.f21979a + ", resp=" + str + ", params=" + this.f21980b);
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
            if (enumC7268i.m38120d()) {
                String string = th2 != null ? th2.toString() : "";
                enumC7268i.m38116c(AbstractC4597a.this.mo20631b(), "requestUgcFee failed!" + string);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m20628a() {
        if (this.f21974d) {
            return JNITrajectoryControl.sInstance.getCurrentUUID();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m20630a(HashMap<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C7336j("qt", "routefee"));
        String strM38540a = C7329c.m38540a(C7326b.m38528d().m38534b("BNTrackChargeKey"), arrayList);
        C7328b.m38537a().mo18694b(strM38540a, map, new a(strM38540a, map), null);
    }

    /* JADX INFO: renamed from: a */
    public void m20629a(int i10) {
        C5388a.m25907f().m25912c();
        C5388a.m25907f().m25911b();
    }
}
