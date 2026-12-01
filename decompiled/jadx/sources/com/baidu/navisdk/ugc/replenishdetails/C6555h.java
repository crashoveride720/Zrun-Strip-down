package com.baidu.navisdk.ugc.replenishdetails;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.ugc.report.C6558c;
import com.baidu.navisdk.ugc.report.data.datarepository.C6561c;
import com.baidu.navisdk.ugc.report.data.datarepository.C6564f;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Locale;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.replenishdetails.h */
/* JADX INFO: loaded from: classes2.dex */
public class C6555h {

    /* JADX INFO: renamed from: b */
    private long f30810b;

    /* JADX INFO: renamed from: c */
    public String f30811c;

    /* JADX INFO: renamed from: d */
    int f30812d;

    /* JADX INFO: renamed from: e */
    String f30813e;

    /* JADX INFO: renamed from: f */
    int f30814f;

    /* JADX INFO: renamed from: i */
    private Handler f30817i;

    /* JADX INFO: renamed from: j */
    private int f30818j;

    /* JADX INFO: renamed from: k */
    private InterfaceC6550c f30819k;

    /* JADX INFO: renamed from: g */
    public int f30815g = 0;

    /* JADX INFO: renamed from: h */
    boolean f30816h = false;

    /* JADX INFO: renamed from: l */
    boolean f30820l = false;

    /* JADX INFO: renamed from: m */
    String f30821m = null;

    /* JADX INFO: renamed from: n */
    private int f30822n = -1;

    /* JADX INFO: renamed from: o */
    int f30823o = 0;

    /* JADX INFO: renamed from: a */
    C6569a f30809a = new C6569a();

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.replenishdetails.h$a */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                C6555h.this.m32702a(false, false);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m32695b(boolean z10) {
        if (this.f30814f != 2) {
            return;
        }
        boolean zM32717c = C6558c.m32713a().m32717c(z10);
        InterfaceC6550c interfaceC6550c = this.f30819k;
        if (interfaceC6550c != null) {
            interfaceC6550c.mo32645a(zM32717c);
        }
    }

    /* JADX INFO: renamed from: f */
    private String m32696f() {
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f30810b) / 60000);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Replenish", "getTime time: " + iCurrentTimeMillis + "分钟");
        }
        if (iCurrentTimeMillis <= 0) {
            return "1分钟";
        }
        if (iCurrentTimeMillis < 60) {
            return iCurrentTimeMillis + "分钟";
        }
        int i10 = iCurrentTimeMillis / 60;
        int i11 = iCurrentTimeMillis - (i10 * 60);
        String str = i10 + "小时";
        if (i11 <= 0) {
            return str;
        }
        return str + i11 + "分钟";
    }

    /* JADX INFO: renamed from: g */
    private void m32697g() {
        if (this.f30817i == null) {
            this.f30817i = new a();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m32706a(String str, int i10, C6569a c6569a, int i11) {
        this.f30820l = false;
        if (c6569a == null) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Replenish", "addOrUpdateData eventId:" + str + ", current eventId: " + this.f30811c + c6569a);
        }
        this.f30823o = i10;
        if (!TextUtils.isEmpty(str) && !str.equals("2bfcb14cf5cb2cfcc23644f2") && str.equals(this.f30811c)) {
            this.f30809a.m32836b(c6569a);
            this.f30814f = i11;
        } else {
            if (m32705a(c6569a.f30941d, str, i10)) {
                m32701a(false);
                return false;
            }
            this.f30809a.m32826a();
            this.f30809a.m32836b(c6569a);
            String strM32769a = C6564f.m32767e().m32769a(this.f30809a.f30942e);
            this.f30813e = strM32769a;
            if (TextUtils.isEmpty(strM32769a)) {
                return false;
            }
            this.f30822n = this.f30809a.f30942e;
            this.f30810b = System.currentTimeMillis();
            this.f30811c = str;
            this.f30812d = C6561c.m32720a(this.f30809a.f30942e, false);
            this.f30818j = C6553f.m32662c(this.f30809a.f30942e);
            this.f30814f = i11;
            this.f30815g = this.f30809a.f30941d;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Replenish", "addOrUpdateData: " + toString());
            }
            if (m32693a(i11, c6569a)) {
                m32697g();
                this.f30816h = true;
                this.f30817i.removeMessages(1);
                this.f30817i.sendEmptyMessageDelayed(1, 600000L);
                m32702a(true, false);
                C7411b.m39083r().m39087a("8.8.1.5", m32694b(i11), "1", this.f30809a.f30942e + "");
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m32708c() {
        boolean z10 = this.f30820l;
        String str = this.f30811c;
        if (z10) {
            return (TextUtils.isEmpty(str) || this.f30811c.equals("2bfcb14cf5cb2cfcc23644f2") || TextUtils.isEmpty(this.f30821m)) ? false : true;
        }
        return (TextUtils.isEmpty(str) || this.f30811c.equals("2bfcb14cf5cb2cfcc23644f2") || this.f30809a == null) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public void m32709d() {
        if (this.f30814f == 2) {
            Handler handler = this.f30817i;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f30817i = null;
            }
            m32702a(false, false);
            this.f30816h = false;
            this.f30819k = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m32710e() {
        this.f30811c = null;
    }

    public String toString() {
        return "UgcReportDetailsData{ugcReportInfo=" + this.f30809a + ", reportTime=" + this.f30810b + ", eventId='" + this.f30811c + "', eventIconId=" + this.f30812d + ", eventName='" + this.f30813e + "', reportFrom=" + this.f30814f + ", businessTrigger=" + this.f30815g + ", isShowReplenishDetailsButton=" + this.f30816h + ", reportBtnIconId=" + this.f30818j + ", isTalosReport=" + this.f30820l + ", uploadContentByTalos=" + this.f30821m + '}';
    }

    /* JADX INFO: renamed from: b */
    private String m32694b(int i10) {
        if (i10 == 8) {
            return "4";
        }
        return i10 == 3 ? "5" : C6615f.f31298a.m33266a();
    }

    /* JADX INFO: renamed from: b */
    public int m32707b() {
        return this.f30822n;
    }

    /* JADX INFO: renamed from: a */
    public boolean m32704a(int i10, String str, int i11, String str2, int i12) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Replenish", "setDataByTalos eventId:" + str + ", current eventId: " + this.f30811c + i11 + SystemInfoUtil.COMMA + i12 + ", " + str2 + ", eventType:" + i10);
        }
        this.f30809a.m32826a();
        if (!this.f30820l && this.f30816h) {
            m32701a(false);
        }
        this.f30820l = true;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && (!str.equals("2bfcb14cf5cb2cfcc23644f2") || i11 > 0)) {
            this.f30822n = i10;
            this.f30823o = i11;
            this.f30821m = str2;
            if (TextUtils.equals(this.f30811c, str)) {
                this.f30814f = i12;
            } else {
                this.f30813e = C6564f.m32767e().m32769a(i10);
                this.f30810b = System.currentTimeMillis();
                this.f30811c = str;
                this.f30812d = C6561c.m32720a(i10, false);
                this.f30818j = C6553f.m32662c(i10);
                this.f30814f = i12;
                m32697g();
                this.f30816h = true;
                this.f30817i.removeMessages(1);
                this.f30817i.sendEmptyMessageDelayed(1, 600000L);
                m32702a(true, false);
                C7411b.m39083r().m39087a("8.8.1.5", m32694b(i12), "1", i10 + "");
            }
            return true;
        }
        m32701a(false);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m32700a(InterfaceC6550c interfaceC6550c) {
        this.f30819k = interfaceC6550c;
    }

    /* JADX INFO: renamed from: a */
    public boolean m32705a(int i10, String str, long j10) {
        if (i10 == 31 || i10 == 32 || i10 == 33 || i10 == 34) {
            return true;
        }
        return (TextUtils.isEmpty(str) || str.equals("2bfcb14cf5cb2cfcc23644f2")) && j10 <= 0;
    }

    /* JADX INFO: renamed from: a */
    public String m32698a() {
        if (TextUtils.isEmpty(this.f30813e)) {
            return null;
        }
        return String.format(Locale.getDefault(), "最近上报%s事件，%s前", this.f30813e, m32696f());
    }

    /* JADX INFO: renamed from: a */
    public void m32701a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Replenish", "clearAllData: " + z10);
        }
        C6569a c6569a = this.f30809a;
        if (c6569a != null) {
            c6569a.m32833b();
            this.f30809a.m32826a();
        }
        m32703a(false, false, z10);
        Handler handler = this.f30817i;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f30817i = null;
        }
        this.f30816h = false;
        this.f30810b = 0L;
        this.f30811c = null;
        this.f30812d = 0;
        this.f30813e = null;
        this.f30814f = 0;
        this.f30815g = 0;
        this.f30821m = null;
        this.f30822n = -1;
    }

    /* JADX INFO: renamed from: a */
    public void m32702a(boolean z10, boolean z11) {
        m32703a(z10, z11, false);
    }

    /* JADX INFO: renamed from: a */
    public void m32703a(boolean z10, boolean z11, boolean z12) {
        boolean z13;
        int i10 = this.f30814f;
        if (i10 == 2 || i10 == 3 || i10 == 8) {
            if (!z10) {
                if (this.f30816h) {
                    EnumC7268i enumC7268i = EnumC7268i.UGC;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("UgcModule_Replenish", "sendChangeUploadButtonStatus: ");
                    }
                    if (z12) {
                        z13 = z10;
                    } else {
                        z13 = z10;
                        C4751a.m21395a().m21403a(new C6554g(z13, this.f30814f, 0, null, 2));
                    }
                    if (!z11) {
                        m32695b(false);
                    }
                } else {
                    z13 = z10;
                }
            } else {
                z13 = z10;
                C4751a.m21395a().m21403a(new C6554g(z13, this.f30814f, this.f30818j, "补充详情", 2));
                if (!z11) {
                    m32695b(true);
                }
            }
            this.f30816h = z13;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m32693a(int i10, C6569a c6569a) {
        if ((i10 != 2 && i10 != 8 && i10 != 3) || c6569a == null) {
            return false;
        }
        int i11 = c6569a.f30941d;
        if ((i11 == 1 || i11 == 30) && c6569a.f30915G <= 0 && c6569a.f30913E <= 0 && TextUtils.isEmpty(c6569a.f30946i) && TextUtils.isEmpty(c6569a.f30951n) && TextUtils.isEmpty(c6569a.m32838d()) && !c6569a.m32839e()) {
            return c6569a.f30941d != 1 || TextUtils.isEmpty(c6569a.f30945h);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m32699a(int i10) {
        if (this.f30816h) {
            Handler handler = this.f30817i;
            if (handler != null) {
                handler.removeMessages(1);
            }
            m32702a(false, false);
            this.f30816h = false;
        }
    }
}
