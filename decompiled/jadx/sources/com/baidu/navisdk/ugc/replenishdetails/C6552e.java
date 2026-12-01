package com.baidu.navisdk.ugc.replenishdetails;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.ugc.report.C6558c;
import com.baidu.navisdk.ugc.report.data.datarepository.C6561c;
import com.baidu.navisdk.ugc.report.data.datarepository.C6564f;
import com.baidu.navisdk.ugc.report.data.datarepository.C6566h;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.Locale;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.replenishdetails.e */
/* JADX INFO: loaded from: classes2.dex */
public class C6552e {

    /* JADX INFO: renamed from: a */
    int f30783a;

    /* JADX INFO: renamed from: b */
    int f30784b;

    /* JADX INFO: renamed from: c */
    String f30785c;

    /* JADX INFO: renamed from: e */
    String f30787e;

    /* JADX INFO: renamed from: f */
    private int f30788f;

    /* JADX INFO: renamed from: g */
    public int f30789g;

    /* JADX INFO: renamed from: i */
    String f30791i;

    /* JADX INFO: renamed from: j */
    private int f30792j;

    /* JADX INFO: renamed from: k */
    int f30793k;

    /* JADX INFO: renamed from: o */
    private InterfaceC6550c f30797o;

    /* JADX INFO: renamed from: d */
    private int f30786d = 0;

    /* JADX INFO: renamed from: h */
    boolean f30790h = false;

    /* JADX INFO: renamed from: l */
    private Handler f30794l = null;

    /* JADX INFO: renamed from: m */
    public double f30795m = -1.0d;

    /* JADX INFO: renamed from: n */
    public double f30796n = -1.0d;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.replenishdetails.e$a */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C4918x c4918xM22471b;
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Replenish", "handleMessage: " + message.toString());
            }
            if (C6552e.this.f30788f > 0 && message.what == 1003 && message.arg1 == 0 && (c4918xM22471b = ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22471b()) != null && !TextUtils.isEmpty(c4918xM22471b.f23487g)) {
                C6552e.this.f30791i = c4918xM22471b.f23487g;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m32648a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38114b() && i10 == 7) {
            m32649b(i10);
            this.f30796n = 113.85923d;
            this.f30795m = 22.61073d;
        } else {
            Bundle bundle = new Bundle();
            BNRouteGuider.getInstance().getRouteInfoInUniform(12, i10, bundle);
            this.f30785c = bundle.getString("usEncodeUgcID");
            int i11 = bundle.getInt("enUgcType");
            this.f30783a = C6566h.m32783b(i11);
            this.f30796n = bundle.getDouble("gcjLongitude", -1.0d);
            this.f30795m = bundle.getDouble("gcjLatitude", -1.0d);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Replenish", "getUgcDetailsDataFromEngine: eventType " + this.f30783a + " ,encryptedEventId:" + this.f30785c + " ,longitude: " + this.f30796n + " ,latitude:" + this.f30795m + ",busEventType: " + i11);
            }
        }
        return !TextUtils.isEmpty(this.f30785c) && this.f30783a > 0;
    }

    /* JADX INFO: renamed from: b */
    private void m32649b(int i10) {
        if (EnumC7268i.UGC.m38114b() && i10 == 7) {
            this.f30785c = "853f2deee30ad8582ab97c18";
            this.f30783a = 4;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m32650e() {
        Handler handler = this.f30794l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (this.f30795m <= 0.0d || this.f30796n <= 0.0d) {
            this.f30791i = null;
        } else {
            m32651f();
            C5412c.m26021a(new GeoPoint((int) (this.f30796n * 100000.0d), (int) (this.f30795m * 100000.0d)), (C4665a.m20958c().m20959a() == null || C7257c0.m38017d(C4665a.m20958c().m20959a())) ? 1 : 0, 2000, this.f30794l);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m32651f() {
        if (this.f30794l == null) {
            this.f30794l = new a();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m32659c() {
        if (this.f30790h) {
            m32654a(false, false);
        }
        this.f30790h = false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m32660d() {
        return (TextUtils.isEmpty(this.f30785c) || this.f30788f <= 0 || this.f30786d == 0) ? false : true;
    }

    public String toString() {
        return "PasserEventDetailsData{eventType=" + this.f30783a + ", eventIconId=" + this.f30784b + ", encryptedEventId='" + this.f30785c + "', distanceStatus=" + this.f30786d + ", eventName='" + this.f30787e + "', eventId=" + this.f30788f + ", comeFrom=" + this.f30789g + ", isShowVerifyBtn=" + this.f30790h + ", address='" + this.f30791i + "', reportBtnIconId=" + this.f30792j + ", verifyPanelIconId=" + this.f30793k + ", positionHandler=" + this.f30794l + ", latitude=" + this.f30795m + ", longitude=" + this.f30796n + '}';
    }

    /* JADX INFO: renamed from: b */
    public String m32658b() {
        return String.format(Locale.getDefault(), "当前路段%s", this.f30787e);
    }

    /* JADX INFO: renamed from: a */
    public void m32653a(InterfaceC6550c interfaceC6550c) {
        this.f30797o = interfaceC6550c;
    }

    /* JADX INFO: renamed from: a */
    public boolean m32656a(int i10, int i11, int i12) {
        if (!m32648a(i10)) {
            m32652a();
            return false;
        }
        this.f30788f = i10;
        this.f30789g = i11;
        this.f30786d = i12;
        this.f30784b = C6561c.m32720a(this.f30783a, false);
        this.f30793k = C6561c.m32720a(this.f30783a, true);
        this.f30792j = C6553f.m32662c(this.f30783a);
        this.f30787e = C6564f.m32767e().m32769a(this.f30783a);
        this.f30791i = null;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Replenish", "addEventDetails: " + this);
        }
        if (TextUtils.isEmpty(this.f30787e)) {
            m32652a();
            return false;
        }
        m32650e();
        m32654a(true, false);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m32655a(int i10, int i11) {
        if (this.f30788f != i10 || i10 <= 0 || i11 < this.f30786d) {
            return false;
        }
        if (i11 != 2 && i11 != 3) {
            this.f30786d = i11;
            return true;
        }
        m32652a();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m32657a(String str) {
        if (TextUtils.isEmpty(str) || !str.equals(this.f30785c)) {
            return false;
        }
        m32654a(false, false);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m32652a() {
        if (this.f30790h) {
            m32654a(false, false);
        }
        Handler handler = this.f30794l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f30794l = null;
        }
        this.f30784b = 0;
        this.f30788f = 0;
        this.f30785c = null;
        this.f30787e = null;
        this.f30786d = 0;
        this.f30783a = 0;
        this.f30789g = 0;
        this.f30791i = null;
        this.f30792j = 0;
        this.f30793k = 0;
        this.f30795m = -1.0d;
        this.f30796n = -1.0d;
    }

    /* JADX INFO: renamed from: a */
    public void m32654a(boolean z10, boolean z11) {
        boolean z12;
        int i10 = this.f30789g;
        if (i10 == 3 || i10 == 2) {
            if (!z10) {
                if (this.f30790h) {
                    z12 = z10;
                    C4751a.m21395a().m21403a(new C6554g(z12, this.f30789g, 0, null, 1));
                    if (!z11) {
                        m32647a(false);
                    }
                } else {
                    z12 = z10;
                }
            } else {
                z12 = z10;
                C4751a.m21395a().m21403a(new C6554g(z12, this.f30789g, this.f30792j, "事件反馈", 1));
                if (!z11) {
                    m32647a(true);
                }
            }
            this.f30790h = z12;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m32647a(boolean z10) {
        if (this.f30789g != 2) {
            return;
        }
        boolean zM32716b = C6558c.m32713a().m32716b(z10);
        InterfaceC6550c interfaceC6550c = this.f30797o;
        if (interfaceC6550c != null) {
            interfaceC6550c.mo32645a(zM32716b);
        }
    }
}
