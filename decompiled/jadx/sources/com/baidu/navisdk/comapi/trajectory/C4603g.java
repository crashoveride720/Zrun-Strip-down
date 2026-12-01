package com.baidu.navisdk.comapi.trajectory;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.geolocate.AbstractC4553a;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4773u;
import com.baidu.navisdk.jni.model.TrajectoryRecordConfig;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.naviresult.C5390c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.logic.C7361c;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.UUID;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4603g extends AbstractC4597a {

    /* JADX INFO: renamed from: i */
    private C4602f f22010i;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.g$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f22011a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f22012b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ EnumC4608l f22013c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f22014d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f22015e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3, String str4, EnumC4608l enumC4608l, boolean z10, String str5) {
            super(str, str2);
            this.f22011a = str3;
            this.f22012b = str4;
            this.f22013c = enumC4608l;
            this.f22014d = z10;
            this.f22015e = str5;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            try {
                C4603g c4603g = C4603g.this;
                String str = this.f22011a;
                if (str == null) {
                    str = "";
                }
                String str2 = this.f22012b;
                if (str2 == null) {
                    str2 = "";
                }
                int iM20659a = c4603g.m20659a(str, str2, this.f22013c, this.f22014d, this.f22015e);
                C7411b c7411bM39083r = C7411b.m39083r();
                c7411bM39083r.m39086a("8.2.3", "" + this.f22013c.m20687a(), "" + iM20659a);
                EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(C4603g.this.mo20631b(), "startRecordInner,ret:" + iM20659a);
                }
                C4751a.m21395a().m21396d(new C4773u(1));
                return null;
            } catch (Throwable th2) {
                EnumC7268i enumC7268i2 = EnumC7268i.TRAJECTORY;
                if (!enumC7268i2.m38117c()) {
                    return null;
                }
                enumC7268i2.m38116c(C4603g.this.mo20631b(), "startRecordInner,e:" + th2);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.g$b */
    public class b extends AbstractC4553a {
        public b() {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onLocationChange(C4906l c4906l) {
            EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
            if (enumC7268i.m38114b()) {
                enumC7268i.m38113b(C4603g.this.mo20631b(), "navi-onLocationChange: " + c4906l);
            }
            if (c4906l != null) {
                long jCurrentTimeMillis = c4906l.f23367j;
                if (!(C4603g.this.f22010i != null ? C4603g.this.f22010i.m20655a(c4906l) : true)) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                C4603g.this.m20656a(c4906l.f23359b, c4906l.f23358a, c4906l.f23360c, c4906l.f23362e, c4906l.f23363f, jCurrentTimeMillis, c4906l.f23368k, c4906l.f23372o, c4906l.m22379a());
            }
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onWGS84LocationChange(C4906l c4906l, C4906l c4906l2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m20659a(String str, String str2, EnumC4608l enumC4608l, boolean z10, String str3) {
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo20631b(), "startRecordInner-->userId:" + str + "\n,startPointName:" + str2 + "\n,fromType:" + enumC4608l + "\n,extraJson:" + str3 + "\n,selfRegisterLocation:" + z10 + "\n,mIsMonkey:" + this.f21975e + "\n,mIsStartRecord:" + this.f21977g + "\n,mIsNeedRecordTrack:" + this.f21974d);
        }
        if (this.f21976f) {
            return -10;
        }
        if (!this.f21974d) {
            return -11;
        }
        if (this.f21975e) {
            return -12;
        }
        if (this.f21977g) {
            return -13;
        }
        this.f21977g = true;
        boolean zM20986X = C4666b.m20986X();
        String string = UUID.randomUUID().toString();
        int iStartRecord = JNITrajectoryControl.sInstance.startRecord(new TrajectoryRecordConfig(string, str, str2, enumC4608l.m20687a(), zM20986X, str3, false));
        C4605i.f22024a.m20681a(string);
        this.f22010i = new C4602f(enumC4608l.m20687a());
        if (z10) {
            if (this.f21972b == null) {
                this.f21972b = new b();
            }
            C7361c.m38661l().m38692a(this.f21972b);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo20631b(), "startRecordInner,engine-ret:" + iStartRecord);
        }
        return iStartRecord;
    }

    /* JADX INFO: renamed from: b */
    private int m20661b(String str, EnumC4608l enumC4608l) {
        String str2;
        String str3;
        int iEndRecord;
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo20631b(), "endRecord: --> endPointName: " + str + "\n, endType: " + enumC4608l + "\nmIsStartRecord = " + this.f21977g + "\n,mIsMonkey:" + this.f21975e + "\n,mIsNeedRecordTrack:" + this.f21974d);
        }
        if (this.f21976f) {
            return -10;
        }
        if (!this.f21974d) {
            return -11;
        }
        if (this.f21975e) {
            return -12;
        }
        if (!this.f21977g) {
            return -13;
        }
        this.f21977g = false;
        if (this.f21972b != null) {
            C7361c.m38661l().m38699b(this.f21972b);
            this.f21972b = null;
        }
        C4927f c4927fM20502h = BNRoutePlaner.getInstance().m20502h();
        RoutePlanNode routePlanNodeM22508g = c4927fM20502h != null ? c4927fM20502h.m22508g() : null;
        if (BNRoutePlaner.getInstance().m20494d() == 20) {
            str2 = "1";
        } else if (BNRoutePlaner.getInstance().m20494d() == 21) {
            str2 = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        } else {
            str2 = (routePlanNodeM22508g == null || (str3 = routePlanNodeM22508g.mUID) == null || str3.length() <= 0) ? "" : routePlanNodeM22508g.mUID;
        }
        Bundle bundle = new Bundle();
        try {
            iEndRecord = JNITrajectoryControl.sInstance.endRecord(str, str2, C5255k.f25693c, bundle);
        } catch (Throwable th2) {
            EnumC7268i enumC7268i2 = EnumC7268i.TRAJECTORY;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(mo20631b(), "endRecord,e:" + th2);
            }
            iEndRecord = -100;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.TRAJECTORY;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(mo20631b(), "endRecord,engine-ret:" + iEndRecord);
        }
        if (bundle.containsKey("trajectory_requestid")) {
            bundle.getInt("trajectory_requestid");
        }
        try {
            JNITrajectoryControl.sInstance.updateEndName(m20628a(), str);
        } catch (Throwable unused) {
        }
        if (!m20633c() && iEndRecord == 0) {
            C4666b.m21078k0();
            m20663f();
        }
        C4751a.m21395a().m21396d(new C4773u(2));
        return iEndRecord;
    }

    /* JADX INFO: renamed from: c */
    private String m20662c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return "{" + str + "}";
    }

    /* JADX INFO: renamed from: f */
    private void m20663f() {
        ArrayList<NaviTrajectoryGPSData> arrayListM20632b = m20632b(m20628a());
        int iMo21370c = C5369b.m25766i().mo21370c();
        if (arrayListM20632b == null || !C5390c.m25940a(iMo21370c, arrayListM20632b.size())) {
            return;
        }
        m20630a(C5390c.m25938a(m20628a(), iMo21370c, 3));
    }

    /* JADX INFO: renamed from: e */
    public int m20667e() {
        return this.f21971a;
    }

    /* JADX INFO: renamed from: a */
    public int m20665a(String str, String str2, EnumC4608l enumC4608l, boolean z10) {
        return m20666a(str, str2, enumC4608l, z10, true, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public int m20666a(String str, String str2, EnumC4608l enumC4608l, boolean z10, boolean z11, String str3) {
        String strM20662c = m20662c(str3);
        this.f21974d = z11;
        this.f21975e = m20634d();
        this.f21976f = m20633c();
        this.f21971a = -1;
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo20631b(), "startRecord-->userId:" + str + "\n,startPointName:" + str2 + "\n,trajectoryType:" + enumC4608l + "\n,selfRegisterLocation:" + z10 + "\n,mIsNeedRecordTrack:" + this.f21974d + "\n,mIsAnalogNavi:" + this.f21976f + "\n,mIsMonkey):" + this.f21975e);
        }
        C7418c.m39119a().mo39126c(new a("startRecord-in-navi", null, str, str2, enumC4608l, z10, strM20662c), new C7420e(200, 0));
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public int m20664a(String str, EnumC4608l enumC4608l) {
        int iM20661b = m20661b(str, enumC4608l);
        C7411b.m39083r().m39086a("8.2.4", "" + enumC4608l.m20687a(), "" + iM20661b);
        this.f21971a = iM20661b;
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo20631b(), "endRecord,ret:" + iM20661b + ",trajectoryType:" + enumC4608l);
        }
        C4602f c4602f = this.f22010i;
        if (c4602f != null) {
            c4602f.m20654a();
        }
        return iM20661b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m20656a(double d10, double d11, float f10, float f11, float f12, long j10, int i10, int i11, String str) {
        double d12;
        double d13;
        float f13;
        float f14;
        float f15;
        long j11;
        int i12;
        int i13;
        if (!this.f21974d || this.f21975e || this.f21976f) {
            return 0;
        }
        EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
        if (enumC7268i.m38114b()) {
            String strMo20631b = mo20631b();
            StringBuilder sb2 = new StringBuilder("recording,longitude:");
            d12 = d10;
            sb2.append(d12);
            sb2.append("\n,latitude:");
            d13 = d11;
            sb2.append(d13);
            sb2.append("\n,speed:");
            f13 = f10;
            sb2.append(f13);
            sb2.append("\n,bearing:");
            f14 = f11;
            sb2.append(f14);
            sb2.append("\n,accuracy:");
            f15 = f12;
            sb2.append(f15);
            sb2.append("\n,time:");
            j11 = j10;
            sb2.append(j11);
            sb2.append("\n,locType:");
            i12 = i10;
            sb2.append(i12);
            sb2.append("\n,gpsType:");
            i13 = i11;
            sb2.append(i13);
            sb2.append(",jsonData:");
            sb2.append(str);
            enumC7268i.m38113b(strMo20631b, sb2.toString());
        } else {
            d12 = d10;
            d13 = d11;
            f13 = f10;
            f14 = f11;
            f15 = f12;
            j11 = j10;
            i12 = i10;
            i13 = i11;
        }
        return JNITrajectoryControl.sInstance.recording(d12, d13, f13, f14, f15, j11, i12, i13, str);
    }

    @Override // com.baidu.navisdk.comapi.trajectory.AbstractC4597a
    /* JADX INFO: renamed from: b */
    public String mo20631b() {
        return "BNTrajectoryRecordInNaviLogicController";
    }
}
