package com.baidu.navisdk.model;

import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4769q;
import com.baidu.navisdk.model.datastruct.C4904j;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.model.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4864a {

    /* JADX INFO: renamed from: b */
    private C4904j f22916b;

    /* JADX INFO: renamed from: d */
    private C4904j f22918d;

    /* JADX INFO: renamed from: f */
    private C4906l f22920f;

    /* JADX INFO: renamed from: h */
    private boolean f22922h;

    /* JADX INFO: renamed from: k */
    private final C4751a.a f22925k;

    /* JADX INFO: renamed from: a */
    private long f22915a = -1;

    /* JADX INFO: renamed from: c */
    private C4904j f22917c = null;

    /* JADX INFO: renamed from: e */
    public C4906l f22919e = null;

    /* JADX INFO: renamed from: g */
    private Boolean f22921g = Boolean.FALSE;

    /* JADX INFO: renamed from: i */
    private final List<c> f22923i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private final HandlerC7426a f22924j = new a("GLM");

    /* JADX INFO: renamed from: com.baidu.navisdk.model.a$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (message.what != 1003) {
                return;
            }
            synchronized (C4864a.this.f22921g) {
                C4864a.this.f22921g = Boolean.FALSE;
            }
            if (message.arg1 == 0) {
                C4539j c4539j = (C4539j) message.obj;
                C4538i c4538i = c4539j.f21757a;
                Bundle bundle = (Bundle) c4539j.f21758b;
                int i10 = bundle.getInt("city");
                int i11 = bundle.getInt("provice");
                C4904j c4904jM26016a = C5412c.m26016a(i10);
                C4904j c4904jM26016a2 = C5412c.m26016a(i11);
                if (c4904jM26016a != null) {
                    C4864a.this.f22922h = true;
                    C4864a.this.f22917c = c4904jM26016a;
                    C4904j c4904j = C4864a.this.f22917c;
                    C4864a c4864a = C4864a.this;
                    c4904j.f23349c = c4864a.m22000a(c4864a.f22917c.f23349c);
                    BNSettingManager.setDistrictId(C4864a.this.f22917c.f23348b);
                    BNSettingManager.setDistrictName(C4864a.this.f22917c.f23349c);
                    C4864a.this.f22916b = c4904jM26016a2;
                    C4864a.this.m22002a(c4904jM26016a, c4904jM26016a2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.a$b */
    public class b implements C4751a.a {
        public b() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if (obj instanceof C4769q) {
                C4769q c4769q = (C4769q) obj;
                C4864a.this.m22008a(c4769q.f22451b, c4769q.f22452c, c4769q.f22453d);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.a$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void m22017a(C4904j c4904j, C4904j c4904j2);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.a$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        private static final C4864a f22928a = new C4864a();
    }

    public C4864a() {
        b bVar = new b();
        this.f22925k = bVar;
        C4751a.m21395a().m21400a(bVar, C4769q.class, new Class[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m22000a(String str) {
        if (str == null) {
            return str;
        }
        if (str.equals("澳门特别行政区")) {
            return "澳门";
        }
        if (str.equals("香港特别行政区")) {
            return "香港";
        }
        if (str.equals("北京市")) {
            return "北京";
        }
        if (str.equals("重庆市")) {
            return "重庆";
        }
        if (str.equals("上海市")) {
            return "上海";
        }
        if (str.equals("天津市")) {
            return "天津";
        }
        if (str.equals("深圳市")) {
            return "深圳";
        }
        if (str.equals("广西壮族自治区")) {
            return "广西";
        }
        if (str.equals("内蒙古自治区")) {
            return "内蒙古";
        }
        if (str.equals("宁夏回族自治区")) {
            return "宁夏";
        }
        if (str.equals("青海省")) {
            return "青海";
        }
        if (str.equals("西藏自治区")) {
            return "西藏";
        }
        return str.equals("新疆维吾尔自治区") ? "新疆" : str;
    }

    /* JADX INFO: renamed from: g */
    public static C4864a m22006g() {
        return d.f22928a;
    }

    /* JADX INFO: renamed from: b */
    public String m22012b() {
        C4904j c4904jM22014d = this.f22918d;
        if (c4904jM22014d == null) {
            c4904jM22014d = m22014d();
        }
        if (c4904jM22014d != null) {
            return m22000a(c4904jM22014d.f23349c);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public int m22013c() {
        C4904j c4904j = this.f22917c;
        if (c4904j != null) {
            return c4904j.f23348b;
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: d */
    public C4904j m22014d() {
        C4904j c4904j = this.f22917c;
        if (c4904j != null) {
            return c4904j;
        }
        int districtId = BNSettingManager.getDistrictId();
        String districtName = BNSettingManager.getDistrictName();
        C4904j c4904j2 = new C4904j();
        c4904j2.f23348b = districtId;
        c4904j2.f23349c = districtName;
        c4904j2.f23347a = 3;
        return c4904j2;
    }

    /* JADX INFO: renamed from: e */
    public GeoPoint m22015e() {
        C4906l c4906l = this.f22919e;
        if (c4906l == null || !c4906l.m22381b()) {
            return null;
        }
        GeoPoint geoPoint = new GeoPoint();
        geoPoint.setLatitudeE6((int) (this.f22919e.f23358a * 100000.0d));
        geoPoint.setLongitudeE6((int) (this.f22919e.f23359b * 100000.0d));
        return geoPoint;
    }

    /* JADX INFO: renamed from: f */
    public C4906l m22016f() {
        return this.f22919e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m22002a(C4904j c4904j, C4904j c4904j2) {
        int i10 = 0;
        while (true) {
            int size = this.f22923i.size();
            List<c> list = this.f22923i;
            if (i10 < size) {
                c cVar = list.get(i10);
                if (cVar != null) {
                    cVar.m22017a(c4904j, c4904j2);
                }
                i10++;
            } else {
                list.clear();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22007a(C4906l c4906l) {
        C4906l c4906l2;
        if (c4906l != null) {
            synchronized (this) {
                this.f22919e = c4906l;
                System.currentTimeMillis();
            }
            if (C7255b0.m38006t()) {
                return;
            }
            if (this.f22917c == null) {
                if (!C4820j.m21710e() || this.f22915a < 0 || SystemClock.elapsedRealtime() - this.f22915a > 300000) {
                    this.f22915a = SystemClock.elapsedRealtime();
                    m22009a();
                    return;
                }
                return;
            }
            C4906l c4906l3 = this.f22920f;
            if (c4906l3 == null || !c4906l3.m22381b() || (c4906l2 = this.f22919e) == null || !c4906l2.m22381b() || m22010a(this.f22920f, this.f22919e)) {
                return;
            }
            m22009a();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m22010a(C4906l c4906l, C4906l c4906l2) {
        double d10 = (c4906l.f23359b * 100000.0d) - (c4906l2.f23359b * 100000.0d);
        double d11 = (c4906l.f23358a * 100000.0d) - (c4906l2.f23358a * 100000.0d);
        return Math.sqrt((d10 * d10) + (d11 * d11)) <= 10000.0d;
    }

    /* JADX INFO: renamed from: a */
    public boolean m22011a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        int longitudeE6 = geoPoint.getLongitudeE6() - geoPoint2.getLongitudeE6();
        int latitudeE6 = geoPoint.getLatitudeE6() - geoPoint2.getLatitudeE6();
        return Math.sqrt((double) ((longitudeE6 * longitudeE6) + (latitudeE6 * latitudeE6))) <= 10000.0d;
    }

    /* JADX INFO: renamed from: a */
    public void m22008a(GeoPoint geoPoint, C4904j c4904j, C4904j c4904j2) {
        if (m22011a(geoPoint, m22015e())) {
            this.f22917c = c4904j;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m22009a() {
        C4906l c4906l = this.f22919e;
        if (c4906l == null || !c4906l.m22381b()) {
            return true;
        }
        synchronized (this.f22921g) {
            try {
                if (this.f22921g.booleanValue()) {
                    return false;
                }
                if (C5412c.m26022a(this.f22919e.m22382c(), 10000, this.f22924j)) {
                    this.f22921g = Boolean.TRUE;
                }
                this.f22920f = this.f22919e;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
