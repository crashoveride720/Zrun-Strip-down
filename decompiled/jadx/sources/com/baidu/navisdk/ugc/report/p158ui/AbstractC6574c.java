package com.baidu.navisdk.ugc.report.p158ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.ugc.eventdetails.model.C6495e;
import com.baidu.navisdk.ugc.https.C6520e;
import com.baidu.navisdk.ugc.listener.InterfaceC6525a;
import com.baidu.navisdk.ugc.report.data.datarepository.C6560b;
import com.baidu.navisdk.ugc.report.data.datarepository.C6563e;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i;
import com.baidu.navisdk.ugc.report.p158ui.innavi.sub.AbstractC6591b;
import com.baidu.navisdk.ugc.utils.C6611b;
import com.baidu.navisdk.ugc.utils.C6618i;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6574c implements InterfaceC6572a, InterfaceC6525a {

    /* JADX INFO: renamed from: a */
    private InterfaceC6573b f30975a;

    /* JADX INFO: renamed from: b */
    private final C6563e f30976b;

    /* JADX INFO: renamed from: c */
    private final Handler f30977c;

    /* JADX INFO: renamed from: e */
    private boolean f30979e;

    /* JADX INFO: renamed from: f */
    private final int f30980f;

    /* JADX INFO: renamed from: g */
    protected int f30981g = 1;

    /* JADX INFO: renamed from: h */
    private final Handler f30982h = new b(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    protected C6569a f30978d = new C6569a();

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.c$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            AbstractC6574c.this.f30975a.mo32870a(AbstractC6574c.this.f30978d.f30956s, null);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.c$b */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C6569a c6569a;
            if (message.what != 1003) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("SubContentPrensenter", "handleMessage: " + message.arg1);
            }
            if (message.arg1 != 0) {
                C6520e.m32391a(AbstractC6574c.this.f30980f, "3");
                return;
            }
            C4918x c4918xM22471b = ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22471b();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("SubContentPrensenter", "handleMessage: " + c4918xM22471b);
            }
            if (c4918xM22471b == null || c4918xM22471b.f23487g.length() <= 0) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("SubContentPrensenter", "handleMessage: poi == null");
                }
                C6520e.m32391a(AbstractC6574c.this.f30980f, "9");
                return;
            }
            if (AbstractC6574c.this.f30975a == null || (c6569a = AbstractC6574c.this.f30978d) == null) {
                return;
            }
            if (c4918xM22471b.f23490j == null || c4918xM22471b.f23487g == null) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("SubContentPrensenter", "handleMessage: poi guide point == null or address == null");
                }
                C6520e.m32391a(AbstractC6574c.this.f30980f, "10");
                return;
            }
            if (TextUtils.isEmpty(c6569a.f30939c) || TextUtils.isEmpty(AbstractC6574c.this.f30978d.f30956s)) {
                Bundle bundleM38262c = C7286r.m38262c(c4918xM22471b.f23490j.getLongitudeE6(), c4918xM22471b.f23490j.getLatitudeE6());
                C6569a c6569a2 = AbstractC6574c.this.f30978d;
                if (c6569a2.f30939c == null) {
                    c6569a2.f30939c = bundleM38262c.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38262c.getInt("MCy");
                }
                C6569a c6569a3 = AbstractC6574c.this.f30978d;
                if (c6569a3.f30937b == null) {
                    c6569a3.f30937b = c6569a3.f30939c;
                }
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("SubContentPrensenter", "handleMessage: " + AbstractC6574c.this.f30978d.f30939c);
                }
                AbstractC6574c abstractC6574c = AbstractC6574c.this;
                C6569a c6569a4 = abstractC6574c.f30978d;
                String str = c4918xM22471b.f23487g;
                c6569a4.f30956s = str;
                abstractC6574c.mo32885d(c6569a4.f30939c, str);
            }
        }
    }

    public AbstractC6574c(Context context, InterfaceC6573b interfaceC6573b, C6563e c6563e, Handler handler, int i10, boolean z10) {
        this.f30979e = true;
        this.f30975a = interfaceC6573b;
        this.f30976b = c6563e;
        this.f30977c = handler;
        this.f30980f = i10;
        this.f30979e = z10;
        interfaceC6573b.mo32711a(this);
    }

    /* JADX INFO: renamed from: E */
    private void m32873E() {
        C4906l c4906lM33275a = C6618i.f31303a.m33275a();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("SubContentPrensenter", "getCurrentPositionInfo: " + c4906lM33275a);
        }
        if (c4906lM33275a == null) {
            C6520e.m32391a(this.f30980f, "1");
            return;
        }
        GeoPoint geoPointM22382c = c4906lM33275a.m22382c();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("SubContentPrensenter", "getCurrentPositionInfo: " + geoPointM22382c);
        }
        if (geoPointM22382c != null) {
            C5412c.m26021a(geoPointM22382c, (C4665a.m20958c().m20959a() == null || C7257c0.m38017d(C4665a.m20958c().m20959a())) ? 1 : 0, 3000, this.f30982h);
        } else {
            C7418c.m39119a().mo39124a(new a("UGC-".concat(getClass().getSimpleName()), null), new C7420e(99, 0), 3000L);
            C6520e.m32391a(this.f30980f, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }
    }

    /* JADX INFO: renamed from: F */
    private void m32874F() {
        InterfaceC6573b interfaceC6573b;
        if (this.f30978d == null || (interfaceC6573b = this.f30975a) == null) {
            return;
        }
        interfaceC6573b.mo32871a(!m32888y() || (m32888y() && !m32878B()));
    }

    /* JADX INFO: renamed from: A */
    public boolean m32877A() {
        int i10 = this.f30978d.f30942e;
        return i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7 || i10 == 51 || i10 == 10 || i10 == 53 || i10 == 54 || i10 == 55;
    }

    /* JADX INFO: renamed from: B */
    public boolean m32878B() {
        C6569a c6569a = this.f30978d;
        return c6569a.f30915G <= -1 && c6569a.f30913E <= -1 && c6569a.f30943f <= -1 && c6569a.f30917I <= -1 && TextUtils.isEmpty(c6569a.f30945h) && TextUtils.isEmpty(this.f30978d.f30951n) && TextUtils.isEmpty(this.f30978d.f30946i);
    }

    /* JADX INFO: renamed from: C */
    public void mo32879C() {
        this.f30975a.onDestroy();
    }

    /* JADX INFO: renamed from: D */
    public void mo32880D() {
        InterfaceC6573b interfaceC6573b = this.f30975a;
        if (interfaceC6573b == null) {
            return;
        }
        interfaceC6573b.mo32712g();
        if (this.f30979e && this.f30977c == null) {
            m32873E();
        }
        m32874F();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: a */
    public void mo32853a(int i10, int i11) {
        C6569a c6569a;
        C6569a c6569a2;
        C6569a c6569a3;
        switch (i11) {
            case 2000:
                if (mo32866m() == null || (c6569a = this.f30978d) == null) {
                    return;
                }
                c6569a.f30932X = i10;
                c6569a.m32834b(this.f30976b.m32753b(i10));
                this.f30978d.m32835b("laneType change" + this.f30978d.f30913E);
                if (C6585i.f31050B != null && m32886w()) {
                    C6585i.f31050B.f30932X = i10;
                }
                break;
            case 2001:
                if (mo32863f() == null || (c6569a2 = this.f30978d) == null) {
                    return;
                }
                c6569a2.f30943f = this.f30976b.m32758e(i10);
                C6569a c6569a4 = this.f30978d;
                c6569a4.f30934Z = i10;
                if (c6569a4.f30942e == 15) {
                    c6569a4.f30917I = c6569a4.f30943f;
                    c6569a4.f30943f = -1;
                }
                if (C6585i.f31050B != null && m32886w()) {
                    C6585i.f31050B.f30934Z = i10;
                }
                break;
            case 2002:
                if (mo32864h() == null || (c6569a3 = this.f30978d) == null) {
                    return;
                }
                c6569a3.m32828a(this.f30976b.m32750a(i10));
                C6569a c6569a5 = this.f30978d;
                c6569a5.f30933Y = i10;
                c6569a5.m32835b("detailType change" + this.f30978d.f30915G);
                if (C6585i.f31050B != null && m32886w()) {
                    C6585i.f31050B.f30933Y = i10;
                }
                break;
        }
        m32874F();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: b */
    public void mo32859b(String str, String str2) {
        if (this.f30978d != null) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            C6569a c6569a = this.f30978d;
            if (zIsEmpty) {
                c6569a.f30946i = null;
                c6569a.f30947j = null;
                if (C6585i.f31050B != null && m32886w()) {
                    C6569a c6569a2 = C6585i.f31050B;
                    c6569a2.f30946i = null;
                    c6569a2.f30947j = null;
                }
            } else {
                c6569a.f30946i = str;
                c6569a.f30947j = str2;
                if (C6585i.f31050B != null && m32886w()) {
                    C6569a c6569a3 = C6585i.f31050B;
                    C6569a c6569a4 = this.f30978d;
                    c6569a3.f30946i = c6569a4.f30946i;
                    c6569a3.f30947j = c6569a4.f30947j;
                }
            }
        }
        m32874F();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: c */
    public void mo32861c(String str, String str2) {
        C6569a c6569a = this.f30978d;
        if (c6569a != null) {
            c6569a.m32830a(str, str2);
            if (C6585i.f31050B == null || !m32886w()) {
                return;
            }
            C6585i.f31050B.m32830a(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo32885d(String str, String str2);

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: e */
    public int mo32862e() {
        return this.f30980f;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: f */
    public ArrayList<C6560b> mo32863f() {
        C6563e c6563e = this.f30976b;
        if (c6563e == null || c6563e.m32762g() == null) {
            return null;
        }
        return this.f30976b.m32762g();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: h */
    public ArrayList<C6560b> mo32864h() {
        C6563e c6563e = this.f30976b;
        if (c6563e == null || c6563e.m32751a() == null) {
            return null;
        }
        return this.f30976b.m32751a();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: j */
    public String mo32865j() {
        C6563e c6563e = this.f30976b;
        if (c6563e != null) {
            return c6563e.m32764i();
        }
        return null;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: m */
    public ArrayList<C6560b> mo32866m() {
        C6563e c6563e = this.f30976b;
        if (c6563e == null || c6563e.m32755c() == null) {
            return null;
        }
        return this.f30976b.m32755c();
    }

    @Override // com.baidu.navisdk.ugc.listener.InterfaceC6525a
    /* JADX INFO: renamed from: n */
    public void mo32119n() {
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: o */
    public int mo32867o() {
        return 0;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: q */
    public int mo32868q() {
        C6563e c6563e = this.f30976b;
        if (c6563e != null) {
            return c6563e.m32765j();
        }
        return -1;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: u */
    public boolean mo32869u() {
        return this.f30980f == 1;
    }

    /* JADX INFO: renamed from: w */
    public boolean m32886w() {
        int i10 = this.f30980f;
        return i10 == 4 || i10 == 2 || i10 == 3 || i10 == 7;
    }

    /* JADX INFO: renamed from: x */
    public boolean m32887x() {
        int i10 = this.f30978d.f30942e;
        return i10 == 13 || i10 == 40 || i10 == 2 || i10 == 15 || i10 == 47 || i10 == 46 || i10 == 48 || i10 == 12 || i10 == 45;
    }

    /* JADX INFO: renamed from: y */
    public boolean m32888y() {
        return this.f30981g == 2;
    }

    /* JADX INFO: renamed from: z */
    public boolean m32889z() {
        C6569a c6569a = this.f30978d;
        return c6569a.f30917I <= -1 && c6569a.f30943f <= -1 && TextUtils.isEmpty(c6569a.f30945h) && TextUtils.isEmpty(this.f30978d.f30951n) && TextUtils.isEmpty(this.f30978d.f30946i);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: c */
    public C6569a mo32860c() {
        C6569a c6569a = this.f30978d;
        return c6569a != null ? c6569a : new C6569a();
    }

    @Override // com.baidu.navisdk.ugc.listener.InterfaceC6525a
    /* JADX INFO: renamed from: c */
    public void mo32107c(String str) {
    }

    /* JADX INFO: renamed from: b */
    public boolean m32884b(int i10) {
        if (C6611b.m33241a(i10)) {
            return true;
        }
        InterfaceC6573b interfaceC6573b = this.f30975a;
        return interfaceC6573b != null && interfaceC6573b.mo32872c(i10);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: b */
    public void mo32858b(String str) {
        C6569a c6569a = this.f30978d;
        if (c6569a != null) {
            c6569a.f30945h = str;
        }
        if (C6585i.f31050B != null && m32886w()) {
            C6585i.f31050B.f30945h = this.f30978d.f30945h;
        }
        m32874F();
    }

    /* JADX INFO: renamed from: a */
    public void mo32883a(AbstractC6591b abstractC6591b) {
        this.f30975a = abstractC6591b;
    }

    /* JADX INFO: renamed from: a */
    public void mo32881a(int i10, int i11, Intent intent) {
        if (C6611b.m33241a(i10)) {
            C6611b.m33240a(i10, i11, intent, this);
        } else {
            this.f30975a.onActivityResult(i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo32882a(Configuration configuration) {
        mo32880D();
        C6569a c6569a = C6585i.f31050B;
        if (c6569a != null) {
            String str = c6569a.f30956s;
            if (str != null) {
                mo32885d(null, str);
            }
            InterfaceC6573b interfaceC6573b = this.f30975a;
            if (interfaceC6573b != null) {
                interfaceC6573b.onConfigurationChanged(configuration);
            }
            m32874F();
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: a */
    public Activity mo32852a() {
        return null;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: a */
    public void mo32856a(String str, int i10) {
        C6569a c6569a = this.f30978d;
        if (c6569a != null) {
            if (!TextUtils.isEmpty(c6569a.f30951n)) {
                try {
                    C7294v.m38312a(this.f30978d.f30951n);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(str);
            C6569a c6569a2 = this.f30978d;
            if (zIsEmpty) {
                c6569a2.f30951n = null;
                c6569a2.f30931W = -1;
                if (C6585i.f31050B != null && m32886w()) {
                    C6569a c6569a3 = C6585i.f31050B;
                    c6569a3.f30951n = null;
                    c6569a3.f30931W = -1;
                }
            } else {
                c6569a2.f30951n = str;
                c6569a2.f30931W = i10;
                if (C6585i.f31050B != null && m32886w()) {
                    C6569a c6569a4 = C6585i.f31050B;
                    C6569a c6569a5 = this.f30978d;
                    c6569a4.f30951n = c6569a5.f30951n;
                    c6569a4.f30931W = c6569a5.f30931W;
                }
            }
        }
        m32874F();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: a */
    public void mo32855a(String str) {
        C6569a c6569a = this.f30978d;
        if (c6569a != null) {
            c6569a.m32829a(str);
        }
        if (C6585i.f31050B == null || !m32886w()) {
            return;
        }
        C6585i.f31050B.m32829a(str);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: a */
    public void mo32857a(String str, String str2) {
        if (this.f30978d != null) {
            if (!TextUtils.isEmpty(str)) {
                boolean zIsEmpty = TextUtils.isEmpty(str2);
                C6569a c6569a = this.f30978d;
                if (!zIsEmpty) {
                    c6569a.f30927S = String.format("%s|%s", str2, str);
                    return;
                } else {
                    c6569a.f30927S = String.format("|%s", str);
                    return;
                }
            }
            this.f30978d.f30927S = null;
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a
    /* JADX INFO: renamed from: a */
    public void mo32854a(C6495e.b bVar) {
        C6569a c6569a = this.f30978d;
        if (c6569a != null) {
            c6569a.m32827a(bVar);
            if (C6585i.f31050B != null && m32886w()) {
                C6585i.f31050B.m32827a(bVar);
            }
        }
        m32874F();
    }
}
