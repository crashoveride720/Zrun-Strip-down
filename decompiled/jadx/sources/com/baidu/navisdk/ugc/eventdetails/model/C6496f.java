package com.baidu.navisdk.ugc.eventdetails.model;

import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.Locale;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.f */
/* JADX INFO: loaded from: classes2.dex */
public class C6496f {

    /* JADX INFO: renamed from: a */
    public String f30197a = null;

    /* JADX INFO: renamed from: b */
    private int f30198b = -1;

    /* JADX INFO: renamed from: c */
    private int f30199c = -1;

    /* JADX INFO: renamed from: d */
    private int f30200d = -1;

    /* JADX INFO: renamed from: e */
    private int f30201e = 0;

    /* JADX INFO: renamed from: f */
    private int f30202f = 0;

    /* JADX INFO: renamed from: g */
    public int f30203g = 0;

    /* JADX INFO: renamed from: c */
    private String m31998c() {
        int i10 = this.f30198b;
        if (i10 == 1) {
            return "路口畅通";
        }
        if (i10 == 2) {
            return "路况缓行";
        }
        if (i10 == 3) {
            return "路口拥堵";
        }
        if (i10 != 4) {
            return null;
        }
        return "路口极度拥堵";
    }

    /* JADX INFO: renamed from: a */
    public C6492b m31999a() {
        int i10;
        int i11;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_TrafficLight", "convertToFixedPanelDataModel trafficLightdata: " + toString());
        }
        C6492b c6492b = new C6492b();
        c6492b.f30082c = 4101;
        c6492b.f30080a = C4662R.drawable.ndk_ic_honglvdeng;
        c6492b.f30083d = m31998c();
        c6492b.f30084e = null;
        c6492b.f30086g = false;
        int i12 = this.f30199c;
        if (i12 >= 0 || this.f30200d >= 0 || this.f30201e >= 0 || this.f30202f <= 0) {
            if (i12 == 0 || (((i10 = this.f30200d) < 60 && i10 >= 0) || ((i11 = this.f30201e) <= C5044f.l1.f24329a && i11 >= 0))) {
                c6492b.f30087h = "即将通过当前路口，请注意安全驾驶";
                c6492b.f30088i = null;
            } else {
                if (i12 > 0) {
                    if (i10 > 0) {
                        c6492b.f30087h = String.format(Locale.getDefault(), "前方路口预计还需等待%d次", Integer.valueOf(this.f30199c));
                    } else {
                        c6492b.f30087h = String.format(Locale.getDefault(), "前方路口预计还需停车等待%d次通过", Integer.valueOf(this.f30199c));
                    }
                }
                if (this.f30200d > 0) {
                    if (TextUtils.isEmpty(c6492b.f30087h)) {
                        c6492b.f30087h = String.format(Locale.getDefault(), "前方路口预计还需等待%d分钟通过", Integer.valueOf(Math.round(this.f30200d / 60.0f)));
                    } else {
                        c6492b.f30088i = String.format(Locale.getDefault(), "%d分钟通过", Integer.valueOf(Math.round(this.f30200d / 60.0f)));
                    }
                }
            }
            String str = this.f30201e > 0 ? String.format(Locale.getDefault(), "前方队伍长度约%d米", Integer.valueOf(this.f30201e)) : null;
            String str2 = this.f30202f > 0 ? String.format(Locale.getDefault(), "红绿灯一次放行约%d米", Integer.valueOf(this.f30202f)) : null;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                c6492b.f30089j = String.format(Locale.getDefault(), "%s，%s", str, str2);
            } else if (TextUtils.isEmpty(str)) {
                c6492b.f30089j = str2;
            } else {
                c6492b.f30089j = str;
            }
        } else {
            c6492b.f30087h = String.format(Locale.getDefault(), "前方红绿灯一次放行约%d米", Integer.valueOf(this.f30202f));
        }
        C6493c.d dVar = new C6493c.d();
        c6492b.f30091l = dVar;
        dVar.f30155b = 0;
        boolean zIsEmpty = TextUtils.isEmpty(C5044f.l1.f24330b);
        C6493c.d dVar2 = c6492b.f30091l;
        if (zIsEmpty) {
            dVar2.f30154a = "上述信息仅供参考，请以实际道路情况为准，安全驾驶。";
        } else {
            dVar2.f30154a = C5044f.l1.f24330b;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_TrafficLight", "convertToFixedPanelDataModel BNFixedPanelDataModel: " + c6492b.toString());
        }
        return c6492b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m32002b() {
        if (TextUtils.isEmpty(this.f30197a)) {
            return false;
        }
        return this.f30199c > -1 || this.f30200d >= 0 || this.f30202f > 0;
    }

    /* JADX INFO: renamed from: d */
    public void m32004d(int i10) {
        this.f30202f = i10;
    }

    /* JADX INFO: renamed from: e */
    public void m32005e(int i10) {
        this.f30198b = i10;
    }

    /* JADX INFO: renamed from: f */
    public void m32006f(int i10) {
        this.f30203g = i10;
    }

    /* JADX INFO: renamed from: g */
    public void m32007g(int i10) {
        this.f30199c = i10;
    }

    public String toString() {
        return "TrafficLightData{lightId='" + this.f30197a + "', roadType=" + this.f30198b + ", waitCount=" + this.f30199c + ", passTime=" + this.f30200d + ", lineDistance=" + this.f30201e + ", prePassDistance=" + this.f30202f + ", trafficLightId=" + this.f30203g + '}';
    }

    /* JADX INFO: renamed from: b */
    public void m32001b(int i10) {
        this.f30201e = i10;
    }

    /* JADX INFO: renamed from: c */
    public void m32003c(int i10) {
        this.f30200d = i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m32000a(int i10) {
        return i10 > 0 && this.f30203g == i10;
    }
}
