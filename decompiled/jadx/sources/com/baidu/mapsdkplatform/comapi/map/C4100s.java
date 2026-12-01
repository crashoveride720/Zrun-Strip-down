package com.baidu.mapsdkplatform.comapi.map;

import android.os.Bundle;
import com.baidu.mapapi.map.WinRound;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.s */
/* JADX INFO: loaded from: classes2.dex */
public class C4100s {

    /* JADX INFO: renamed from: m */
    public double f20508m;

    /* JADX INFO: renamed from: n */
    public double f20509n;

    /* JADX INFO: renamed from: o */
    public int f20510o;

    /* JADX INFO: renamed from: p */
    public String f20511p;

    /* JADX INFO: renamed from: q */
    public float f20512q;

    /* JADX INFO: renamed from: r */
    public boolean f20513r;

    /* JADX INFO: renamed from: s */
    public int f20514s;

    /* JADX INFO: renamed from: a */
    public float f20496a = 12.0f;

    /* JADX INFO: renamed from: b */
    public int f20497b = 0;

    /* JADX INFO: renamed from: c */
    public int f20498c = 0;

    /* JADX INFO: renamed from: d */
    public double f20499d = 1.2958162E7d;

    /* JADX INFO: renamed from: e */
    public double f20500e = 4825907.0d;

    /* JADX INFO: renamed from: h */
    public float f20503h = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: i */
    public float f20504i = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: f */
    public int f20501f = -1;

    /* JADX INFO: renamed from: g */
    public int f20502g = -1;

    /* JADX INFO: renamed from: j */
    public WinRound f20505j = new WinRound();

    /* JADX INFO: renamed from: k */
    public a f20506k = new a();

    /* JADX INFO: renamed from: l */
    public boolean f20507l = false;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.s$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public long f20515a = 0;

        /* JADX INFO: renamed from: b */
        public long f20516b = 0;

        /* JADX INFO: renamed from: c */
        public long f20517c = 0;

        /* JADX INFO: renamed from: d */
        public long f20518d = 0;

        /* JADX INFO: renamed from: e */
        public Point f20519e = new Point(0, 0);

        /* JADX INFO: renamed from: f */
        public Point f20520f = new Point(0, 0);

        /* JADX INFO: renamed from: g */
        public Point f20521g = new Point(0, 0);

        /* JADX INFO: renamed from: h */
        public Point f20522h = new Point(0, 0);

        public a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public Bundle m17777a(C4083b c4083b) {
        int i10;
        int i11;
        WinRound winRound;
        int i12;
        int i13;
        float f10 = this.f20496a;
        float f11 = c4083b.f20400e;
        if (f10 < f11) {
            this.f20496a = f11;
        }
        float f12 = this.f20496a;
        float f13 = c4083b.f20399d;
        if (f12 > f13) {
            if (f12 == 1096.0f || C4083b.f20371a == 26.0f) {
                this.f20496a = 26.0f;
                C4083b.f20371a = 26.0f;
            } else {
                this.f20496a = f13;
            }
        }
        while (true) {
            i10 = this.f20497b;
            if (i10 >= 0) {
                break;
            }
            this.f20497b = i10 + 360;
        }
        this.f20497b = i10 % 360;
        if (this.f20498c > 0) {
            this.f20498c = 0;
        }
        if (this.f20498c < -45) {
            this.f20498c = -45;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, this.f20496a);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, this.f20497b);
        bundle.putDouble("overlooking", this.f20498c);
        bundle.putDouble("centerptx", this.f20499d);
        bundle.putDouble("centerpty", this.f20500e);
        bundle.putInt("left", this.f20505j.left);
        bundle.putInt("right", this.f20505j.right);
        bundle.putInt("top", this.f20505j.top);
        bundle.putInt("bottom", this.f20505j.bottom);
        int i14 = this.f20501f;
        if (i14 >= 0 && (i11 = this.f20502g) >= 0 && i14 <= (i12 = (winRound = this.f20505j).right) && i11 <= (i13 = winRound.bottom) && i12 > 0 && i13 > 0) {
            int i15 = (i12 - winRound.left) / 2;
            int i16 = i11 - ((i13 - winRound.top) / 2);
            float f14 = i14 - i15;
            this.f20503h = f14;
            this.f20504i = -i16;
            bundle.putFloat("xoffset", f14);
            bundle.putFloat("yoffset", this.f20504i);
        }
        bundle.putInt("lbx", this.f20506k.f20519e.getIntX());
        bundle.putInt("lby", this.f20506k.f20519e.getIntY());
        bundle.putInt("ltx", this.f20506k.f20520f.getIntX());
        bundle.putInt("lty", this.f20506k.f20520f.getIntY());
        bundle.putInt("rtx", this.f20506k.f20521g.getIntX());
        bundle.putInt("rty", this.f20506k.f20521g.getIntY());
        bundle.putInt("rbx", this.f20506k.f20522h.getIntX());
        bundle.putInt("rby", this.f20506k.f20522h.getIntY());
        bundle.putLong("gleft", this.f20506k.f20515a);
        bundle.putLong("gbottom", this.f20506k.f20518d);
        bundle.putLong("gtop", this.f20506k.f20517c);
        bundle.putLong("gright", this.f20506k.f20516b);
        bundle.putInt("bfpp", this.f20507l ? 1 : 0);
        bundle.putInt("animation", 1);
        bundle.putInt("animatime", this.f20510o);
        bundle.putString("panoid", this.f20511p);
        bundle.putInt("autolink", 0);
        bundle.putFloat("siangle", this.f20512q);
        bundle.putInt("isbirdeye", this.f20513r ? 1 : 0);
        bundle.putInt("ssext", this.f20514s);
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public void m17778a(Bundle bundle) {
        int i10;
        if (bundle == null) {
            return;
        }
        this.f20496a = (float) bundle.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
        this.f20497b = (int) bundle.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
        this.f20498c = (int) bundle.getDouble("overlooking");
        this.f20499d = bundle.getDouble("centerptx");
        this.f20500e = bundle.getDouble("centerpty");
        this.f20505j.left = bundle.getInt("left");
        this.f20505j.right = bundle.getInt("right");
        this.f20505j.top = bundle.getInt("top");
        this.f20505j.bottom = bundle.getInt("bottom");
        this.f20503h = bundle.getFloat("xoffset");
        float f10 = bundle.getFloat("yoffset");
        this.f20504i = f10;
        WinRound winRound = this.f20505j;
        int i11 = winRound.right;
        if (i11 != 0 && (i10 = winRound.bottom) != 0) {
            int i12 = (i11 - winRound.left) / 2;
            int i13 = (i10 - winRound.top) / 2;
            this.f20501f = ((int) this.f20503h) + i12;
            this.f20502g = ((int) (-f10)) + i13;
        }
        this.f20506k.f20515a = bundle.getLong("gleft");
        this.f20506k.f20516b = bundle.getLong("gright");
        this.f20506k.f20517c = bundle.getLong("gtop");
        this.f20506k.f20518d = bundle.getLong("gbottom");
        a aVar = this.f20506k;
        if (aVar.f20515a <= -20037508) {
            aVar.f20515a = -20037508L;
        }
        if (aVar.f20516b >= 20037508) {
            aVar.f20516b = 20037508L;
        }
        if (aVar.f20517c >= 20037508) {
            aVar.f20517c = 20037508L;
        }
        if (aVar.f20518d <= -20037508) {
            aVar.f20518d = -20037508L;
        }
        Point point = aVar.f20519e;
        double d10 = aVar.f20515a;
        point.doubleX = d10;
        double d11 = aVar.f20518d;
        point.doubleY = d11;
        Point point2 = aVar.f20520f;
        point2.doubleX = d10;
        double d12 = aVar.f20517c;
        point2.doubleY = d12;
        Point point3 = aVar.f20521g;
        double d13 = aVar.f20516b;
        point3.doubleX = d13;
        point3.doubleY = d12;
        Point point4 = aVar.f20522h;
        point4.doubleX = d13;
        point4.doubleY = d11;
        this.f20507l = bundle.getInt("bfpp") == 1;
        this.f20508m = bundle.getFloat("adapterZoomUnits");
        this.f20509n = bundle.getDouble("zoomunit");
        this.f20511p = bundle.getString("panoid");
        this.f20512q = bundle.getFloat("siangle");
        this.f20513r = bundle.getInt("isbirdeye") != 0;
        this.f20514s = bundle.getInt("ssext");
    }
}
