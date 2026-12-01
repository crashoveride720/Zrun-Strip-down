package com.baidu.navisdk.ugc.report.p158ui.innavi.sub;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.ugc.https.C6516d;
import com.baidu.navisdk.ugc.https.C6520e;
import com.baidu.navisdk.ugc.replenishdetails.C6548a;
import com.baidu.navisdk.ugc.replenishdetails.C6553f;
import com.baidu.navisdk.ugc.report.data.datarepository.C6563e;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.report.p158ui.AbstractC6574c;
import com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i;
import com.baidu.navisdk.ugc.utils.C6612c;
import com.baidu.navisdk.ugc.utils.C6613d;
import com.baidu.navisdk.ugc.utils.C6622m;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.sub.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6592c extends AbstractC6590a {

    /* JADX INFO: renamed from: i */
    private AbstractC6591b f31109i;

    /* JADX INFO: renamed from: j */
    private C6585i f31110j;

    /* JADX INFO: renamed from: k */
    private Handler f31111k;

    /* JADX INFO: renamed from: l */
    private boolean f31112l;

    /* JADX INFO: renamed from: m */
    private boolean f31113m;

    /* JADX INFO: renamed from: n */
    private int f31114n;

    /* JADX INFO: renamed from: o */
    private String f31115o;

    /* JADX INFO: renamed from: p */
    private int f31116p;

    /* JADX INFO: renamed from: q */
    private Handler f31117q;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.sub.c$a */
    public class a implements f {
        public a() {
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.sub.C6592c.f
        /* JADX INFO: renamed from: a */
        public void mo33078a(String str, String str2) {
            C6592c.this.mo32885d(str, str2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.sub.c$b */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 256 || C6592c.this.f31117q == null) {
                return;
            }
            C6592c.this.f31117q.removeMessages(256);
            if (C6592c.this.f31112l) {
                return;
            }
            int i10 = message.arg1 - 1;
            C6592c c6592c = C6592c.this;
            if (i10 > 0) {
                c6592c.f31109i.mo33045d(i10);
                C6592c.this.f31117q.sendMessageDelayed(C6592c.this.f31117q.obtainMessage(256, i10, 0), 1000L);
                return;
            }
            c6592c.f31109i.mo33045d(i10);
            if ((!C6592c.this.m32877A() || C6592c.this.m32878B()) && (!C6592c.this.m32887x() || C6592c.this.m32889z())) {
                C6592c.this.mo33041E();
            } else {
                C6592c.this.mo33043c(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.sub.c$d */
    public class d implements C6612c.c {
        public d() {
        }

        @Override // com.baidu.navisdk.ugc.utils.C6612c.c
        /* JADX INFO: renamed from: a */
        public void mo33025a(String str) {
            ((AbstractC6574c) C6592c.this).f30978d.f30912D = str;
            C6592c.this.m33050K();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.sub.c$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo33078a(String str, String str2);
    }

    public C6592c(Context context, C6563e c6563e, AbstractC6591b abstractC6591b, C6585i c6585i, C6569a c6569a, Handler handler, int i10, boolean z10, int i11, String str) {
        C6569a c6569a2;
        super(context, abstractC6591b, c6563e, handler, i10, z10);
        this.f31112l = false;
        this.f31117q = null;
        this.f31109i = abstractC6591b;
        this.f31110j = c6585i;
        this.f31111k = handler;
        this.f31114n = i10;
        this.f31113m = z10;
        this.f30981g = i11;
        this.f31115o = str;
        abstractC6591b.mo32711a((InterfaceC6572a) this);
        if (c6569a != null && (c6569a2 = this.f30978d) != null) {
            c6569a2.m32832a(c6569a);
        }
        C6569a c6569a3 = this.f30978d;
        if (c6569a3 == null || i11 != 1) {
            return;
        }
        c6569a3.f30940c0 = -1;
    }

    /* JADX INFO: renamed from: G */
    private void m33046G() {
        C6585i c6585i;
        if (this.f31114n == 2 && (c6585i = this.f31110j) != null) {
            c6585i.m33003A();
        }
        C6520e.m32400a(this.f30978d, new c(this.f31114n, true, this.f31110j.mo32958p()), this.f31114n, this.f31115o);
    }

    /* JADX INFO: renamed from: H */
    private void m33047H() {
        int i10 = this.f31116p;
        if (i10 == 2) {
            C7411b.m39083r().m39087a("e.1.1", this.f31114n + "", "4", null);
            return;
        }
        if (i10 == 3) {
            C7411b.m39083r().m39087a("e.1.2", this.f31114n + "", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            return;
        }
        if (i10 == 4) {
            C7411b.m39083r().m39087a("e.1.3", this.f31114n + "", "3", null);
            return;
        }
        if (i10 != 5) {
            return;
        }
        C7411b.m39083r().m39087a("e.1.4", this.f31114n + "", "5", null);
    }

    /* JADX INFO: renamed from: I */
    private boolean m33048I() {
        int i10 = this.f30981g;
        return i10 == 2 || i10 == 3;
    }

    /* JADX INFO: renamed from: J */
    private void m33049J() {
        C6585i c6585i;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcReportNaviSubDetailP", "realComUpload parPresenter:" + this.f31110j + ", infoPackage:" + this.f30978d.toString());
            enumC7268i.m38122e("UgcReportNaviSubDetailP", "isRoad = " + m32877A() + " is Mayi = " + m32887x() + " isRoadNonReplenish = " + m32878B() + " isMayiNoneReplenish = " + m32889z() + " panelType = " + this.f30981g);
        }
        if (m32877A()) {
            if (m32878B()) {
                this.f30978d.f30941d = 1;
            } else {
                int i10 = this.f30981g;
                if (i10 == 2) {
                    C6569a c6569a = this.f30978d;
                    c6569a.f30938b0 = 1;
                    c6569a.f30941d = 32;
                } else if (i10 == 1) {
                    this.f30978d.f30941d = 1;
                }
            }
        } else if (m32887x()) {
            if (m32889z()) {
                this.f30978d.f30922N = 1;
            } else {
                if (this.f30981g == 2) {
                    this.f30978d.f30935a = C6548a.f30778a.m32639d();
                    this.f30978d.f30923O = 1;
                }
                this.f30978d.f30922N = 0;
            }
            this.f30978d.f30941d = 1;
        }
        C6516d.m32358a(this.f30978d);
        C6569a c6569a2 = this.f30978d;
        if (c6569a2.f30941d <= 0) {
            c6569a2.f30941d = C6613d.m33255e(this.f31114n);
        }
        if (this.f31114n == 2 && (c6585i = this.f31110j) != null) {
            c6585i.m33003A();
        }
        if (this.f30978d.f30912D == null) {
            new C6612c().m33249a(this.f31109i.mo33044c(), new d());
        } else {
            m33050K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public void m33050K() {
        C6520e.m32403a(this.f30978d, new e(this.f31114n, m33048I(), this.f31110j.mo32958p()), m32887x(), this.f31114n, this.f31115o);
    }

    /* JADX INFO: renamed from: L */
    private void m33051L() {
        if (this.f31117q != null || this.f31112l) {
            return;
        }
        this.f31117q = new b(Looper.getMainLooper());
        this.f31109i.mo33045d(10);
        this.f31117q.removeMessages(256);
        Handler handler = this.f31117q;
        handler.sendMessageDelayed(handler.obtainMessage(256, 10, 0), 1000L);
    }

    /* JADX INFO: renamed from: M */
    private void m33052M() {
        this.f31112l = true;
        Handler handler = this.f31117q;
        if (handler != null) {
            handler.removeMessages(256);
            this.f31117q = null;
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6574c
    /* JADX INFO: renamed from: C */
    public void mo32879C() {
        super.mo32879C();
        m33052M();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6574c
    /* JADX INFO: renamed from: D */
    public void mo32880D() {
        super.mo32880D();
        m33051L();
        if (!this.f31113m) {
            C6569a c6569a = this.f30978d;
            if (c6569a != null) {
                mo32885d(c6569a.f30939c, c6569a.f30956s);
                return;
            }
            return;
        }
        Handler handler = this.f31111k;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.what = 2000;
            messageObtainMessage.obj = new a();
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.sub.AbstractC6590a
    /* JADX INFO: renamed from: E */
    public void mo33041E() {
        m33052M();
        C6585i c6585i = this.f31110j;
        if (c6585i != null) {
            c6585i.mo32950a(true);
        }
    }

    /* JADX INFO: renamed from: F */
    public boolean m33074F() {
        m33052M();
        return false;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.sub.AbstractC6590a
    /* JADX INFO: renamed from: a */
    public void mo33042a(MotionEvent motionEvent) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcReportNaviSubDetailP", "mainContentOnTouch: ");
        }
        m33052M();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.sub.AbstractC6590a
    /* JADX INFO: renamed from: c */
    public void mo33043c(boolean z10) {
        if (this.f31109i == null || this.f30978d == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcReportNaviSubDetailP", "comUpload: " + z10);
        }
        if (!C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            if (!z10) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail_badwet));
            }
            C6585i c6585i = this.f31110j;
            if (c6585i != null) {
                c6585i.mo32950a(true);
                return;
            }
            return;
        }
        m33052M();
        if (this.f30981g == 3) {
            m33046G();
        } else {
            m33049J();
        }
        m33047H();
        C6585i c6585i2 = this.f31110j;
        if (c6585i2 != null) {
            c6585i2.mo32950a(true);
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6574c
    /* JADX INFO: renamed from: d */
    public void mo32885d(String str, String str2) {
        this.f31109i.mo32870a(str2, (String) null);
        C6569a c6569a = C6585i.f31050B;
        if (c6569a != null) {
            c6569a.f30956s = str2;
        }
    }

    /* JADX INFO: renamed from: k */
    public int m33077k() {
        return this.f30981g;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6574c, com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: o */
    public int mo32867o() {
        return this.f31114n;
    }

    /* JADX INFO: renamed from: d */
    public void m33076d(int i10) {
        this.f31116p = i10;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6574c
    /* JADX INFO: renamed from: a */
    public void mo32881a(int i10, int i11, Intent intent) {
        super.mo32881a(i10, i11, intent);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6574c
    /* JADX INFO: renamed from: a */
    public void mo32882a(Configuration configuration) {
        super.mo32882a(configuration);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6574c
    /* JADX INFO: renamed from: a */
    public void mo32883a(AbstractC6591b abstractC6591b) {
        super.mo32883a(abstractC6591b);
        this.f31109i = abstractC6591b;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6574c, com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: a */
    public Activity mo32852a() {
        C6585i c6585i = this.f31110j;
        if (c6585i != null) {
            return c6585i.m33007a();
        }
        return null;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.sub.c$c */
    public class c extends AbstractC6576a {
        public c(int i10, boolean z10, String str) {
            super(i10, z10, str);
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a, com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31797a(JSONObject jSONObject) {
            super.mo31797a(jSONObject);
            C6622m.f31316a.m33294a(jSONObject);
            if (((AbstractC6574c) C6592c.this).f30978d != null) {
                ((AbstractC6574c) C6592c.this).f30978d.m32833b();
            }
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a, com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31796a(String str) {
            super.mo31796a(str);
            if (((AbstractC6574c) C6592c.this).f30978d != null) {
                ((AbstractC6574c) C6592c.this).f30978d.m32833b();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.sub.c$e */
    public class e extends AbstractC6576a {
        public e(int i10, boolean z10, String str) {
            super(i10, z10, str);
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a, com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31797a(JSONObject jSONObject) {
            super.mo31797a(jSONObject);
            if (((AbstractC6574c) C6592c.this).f30978d != null) {
                ((AbstractC6574c) C6592c.this).f30978d.m32833b();
            }
            if (((AbstractC6574c) C6592c.this).f30978d != null && ((AbstractC6574c) C6592c.this).f30978d.f30923O == 1) {
                C6548a.f30778a.m32641f();
            }
            if (((AbstractC6574c) C6592c.this).f30978d != null && ((AbstractC6574c) C6592c.this).f30978d.f30938b0 == 1) {
                C6553f.m32663s().m32691r();
            }
            int iOptInt = -1;
            if (jSONObject != null) {
                try {
                    iOptInt = jSONObject.optInt("id", -1);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            C6548a.f30778a.m32636a(iOptInt);
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a, com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31796a(String str) {
            super.mo31796a(str);
            if (((AbstractC6574c) C6592c.this).f30978d != null) {
                ((AbstractC6574c) C6592c.this).f30978d.m32833b();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m33075c(int i10) {
        this.f31114n = i10;
    }
}
