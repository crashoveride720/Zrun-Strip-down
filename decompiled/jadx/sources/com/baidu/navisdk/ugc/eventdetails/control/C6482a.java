package com.baidu.navisdk.ugc.eventdetails.control;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.ugc.AbstractC4625a;
import com.baidu.navisdk.comapi.ugc.C4626b;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.ugc.C5359a;
import com.baidu.navisdk.module.ugc.eventdetails.control.C5360a;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.TwoStateScrollView;
import com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6489b;
import com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c;
import com.baidu.navisdk.ugc.eventdetails.model.C6491a;
import com.baidu.navisdk.ugc.eventdetails.model.C6492b;
import com.baidu.navisdk.ugc.eventdetails.model.C6493c;
import com.baidu.navisdk.ugc.eventdetails.model.C6495e;
import com.baidu.navisdk.ugc.eventdetails.model.C6496f;
import com.baidu.navisdk.ugc.eventdetails.view.C6502d;
import com.baidu.navisdk.ugc.eventdetails.view.C6504f;
import com.baidu.navisdk.ugc.eventdetails.view.ViewOnClickListenerC6503e;
import com.baidu.navisdk.ugc.https.C6513a;
import com.baidu.navisdk.ugc.https.C6516d;
import com.baidu.navisdk.ugc.https.C6520e;
import com.baidu.navisdk.ugc.https.InterfaceC6515c;
import com.baidu.navisdk.ugc.quickinput.tags.C6543b;
import com.baidu.navisdk.ugc.utils.C6611b;
import com.baidu.navisdk.ugc.utils.C6613d;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6482a {

    /* JADX INFO: renamed from: a */
    private TwoStateScrollView.DragState f29997a;

    /* JADX INFO: renamed from: b */
    private WeakReference<Context> f29998b;

    /* JADX INFO: renamed from: c */
    private final C6491a f29999c;

    /* JADX INFO: renamed from: d */
    private InterfaceC6490c f30000d;

    /* JADX INFO: renamed from: e */
    private final C6493c f30001e;

    /* JADX INFO: renamed from: f */
    private Handler f30002f;

    /* JADX INFO: renamed from: g */
    private int f30003g;

    /* JADX INFO: renamed from: h */
    private g f30004h;

    /* JADX INFO: renamed from: i */
    private boolean f30005i;

    /* JADX INFO: renamed from: j */
    private boolean f30006j;

    /* JADX INFO: renamed from: k */
    private boolean f30007k;

    /* JADX INFO: renamed from: l */
    private boolean f30008l;

    /* JADX INFO: renamed from: m */
    private boolean f30009m;

    /* JADX INFO: renamed from: n */
    private C6487f f30010n;

    /* JADX INFO: renamed from: o */
    private C4626b f30011o;

    /* JADX INFO: renamed from: p */
    private AbstractC4625a f30012p;

    /* JADX INFO: renamed from: q */
    private long f30013q;

    /* JADX INFO: renamed from: r */
    private boolean f30014r;

    /* JADX INFO: renamed from: s */
    private C6496f f30015s;

    /* JADX INFO: renamed from: t */
    private C6492b f30016t;

    /* JADX INFO: renamed from: u */
    private boolean f30017u;

    /* JADX INFO: renamed from: v */
    private boolean f30018v;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.a$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "handleMessage: msg.what --> " + message.what + ", msg.arg1: " + message.arg1);
            }
            if (C6482a.this.f30017u) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_EventDetails", "onMessage is destroy");
                }
                return;
            }
            switch (message.what) {
                case 1:
                    C6482a.this.m31727b(message);
                    break;
                case 2:
                    C6482a.this.m31716a(message, true);
                    break;
                case 3:
                    C6482a.this.m31715a(message);
                    break;
                case 4:
                    C6482a.this.m31737d(message);
                    break;
                case 5:
                    C6482a.this.m31793y();
                    break;
                case 6:
                    C6482a.this.m31732c(message);
                    break;
                case 7:
                    C6482a.this.m31716a(message, false);
                    break;
                case 8:
                    C6482a.this.m31744g(message.arg1);
                    break;
                case 9:
                    if (C6482a.this.f30012p != null && C6482a.this.f29999c.f30059f != 7) {
                        C6482a.this.f30012p.m20757a(C6482a.this.f29999c.m31858a(C6482a.this.f30000d.mo31850g()), C6482a.this.f30011o);
                        break;
                    }
                    break;
                case 10:
                    if (C6482a.this.f30012p != null && C6482a.this.f29999c.f30059f != 7) {
                        int i10 = C6482a.this.f29999c.f30059f;
                        C6482a c6482a = C6482a.this;
                        if (i10 != 11) {
                            c6482a.f30012p.mo20758b(C6482a.this.f29999c.m31870i());
                        } else {
                            c6482a.f30012p.mo20758b(C6482a.this.m31700K());
                        }
                        break;
                    }
                    break;
                case 11:
                    if (C6482a.this.f30000d != null) {
                        C6482a.this.f30000d.mo31845a(1, null, true);
                        C6482a.this.f30000d.mo31847b();
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.a$b */
    public class b extends AbstractC6484c {
        public b() {
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.AbstractC6484c
        /* JADX INFO: renamed from: a */
        public void mo31795a() throws UnsupportedEncodingException {
            this.f30032b.add(new C7336j("event_id", C6482a.this.f29999c.f30054a));
            this.f30031a.append("event_id=");
            this.f30031a.append(URLEncoder.encode(C6482a.this.f29999c.f30054a, DataUtil.UTF8));
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "eventId decode  = " + JNIGuidanceControl.getInstance().uidCodecDecode(C6482a.this.f29999c.f30054a));
            }
            String strM32357a = C6516d.m32357a(C6482a.this.m31706Q());
            this.f30032b.add(new C7336j("point", strM32357a));
            this.f30031a.append("&point=");
            this.f30031a.append(URLEncoder.encode(strM32357a, DataUtil.UTF8));
            this.f30032b.add(new C7336j("type", "" + C6482a.this.f29999c.m31864c()));
            this.f30031a.append("&type=");
            this.f30031a.append(URLEncoder.encode(String.valueOf(C6482a.this.f29999c.m31864c()), DataUtil.UTF8));
            String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
            this.f30032b.add(new C7336j("st", strValueOf));
            this.f30031a.append("&st=");
            this.f30031a.append(URLEncoder.encode(strValueOf, DataUtil.UTF8));
            int iM33252b = C6613d.m33252b(C6482a.this.f29999c.f30060g);
            this.f30032b.add(new C7336j("business_trigger", "" + iM33252b));
            this.f30031a.append("&business_trigger=");
            this.f30031a.append(URLEncoder.encode(String.valueOf(iM33252b), DataUtil.UTF8));
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7326b.m38528d().m38534b("UgcGetEventDetail");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.a$c */
    public class c extends AbstractC6484c {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f30021c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f30022d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f30023e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ String f30024f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ String f30025g;

        public c(String str, String str2, String str3, String str4, String str5) {
            this.f30021c = str;
            this.f30022d = str2;
            this.f30023e = str3;
            this.f30024f = str4;
            this.f30025g = str5;
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.AbstractC6484c
        /* JADX INFO: renamed from: a */
        public void mo31795a() throws UnsupportedEncodingException {
            this.f30032b.add(new C7336j("comment_id", this.f30021c));
            this.f30031a.append("comment_id=");
            this.f30031a.append(URLEncoder.encode(this.f30021c, DataUtil.UTF8));
            if (!TextUtils.isEmpty(this.f30022d)) {
                this.f30032b.add(new C7336j("top_ids", this.f30022d));
                this.f30031a.append("top_ids=");
                this.f30031a.append(URLEncoder.encode(this.f30022d, DataUtil.UTF8));
            }
            if (!TextUtils.isEmpty(this.f30023e)) {
                this.f30032b.add(new C7336j("good_ids", this.f30023e));
                this.f30031a.append("good_ids=");
                this.f30031a.append(URLEncoder.encode(this.f30023e, DataUtil.UTF8));
            }
            this.f30032b.add(new C7336j("event_id", this.f30024f));
            this.f30031a.append("event_id=");
            this.f30031a.append(URLEncoder.encode(this.f30024f, DataUtil.UTF8));
            this.f30032b.add(new C7336j("detail_id", this.f30025g));
            this.f30031a.append("&detail_id=");
            this.f30031a.append(URLEncoder.encode(this.f30025g, DataUtil.UTF8));
            int iM33252b = C6613d.m33252b(C6482a.this.f29999c.f30060g);
            this.f30032b.add(new C7336j("business_trigger", "" + iM33252b));
            this.f30031a.append("&business_trigger=");
            this.f30031a.append(URLEncoder.encode(String.valueOf(iM33252b), DataUtil.UTF8));
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7326b.m38528d().m38534b("getUgcNewCommentList");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.a$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void m31798a();

        /* JADX INFO: renamed from: a */
        void m31799a(Bundle bundle);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.a$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        private static final C6482a f30028a = new C6482a(null);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.a$g */
    public static abstract class g {
        /* JADX INFO: renamed from: a */
        public abstract Activity mo31502a();

        /* JADX INFO: renamed from: a */
        public abstract String mo31503a(String str);

        /* JADX INFO: renamed from: a */
        public abstract void mo31504a(int i10, Bundle bundle);

        /* JADX INFO: renamed from: a */
        public boolean mo31505a(int i10) {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public int mo31506b() {
            return 0;
        }

        /* JADX INFO: renamed from: c */
        public boolean mo31507c() {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public boolean mo31508d() {
            return true;
        }

        /* JADX INFO: renamed from: e */
        public boolean mo31509e() {
            return true;
        }

        /* JADX INFO: renamed from: f */
        public abstract void mo31510f();
    }

    private C6482a() {
        this.f29997a = TwoStateScrollView.DragState.BOTTOM;
        this.f30002f = null;
        this.f30003g = 0;
        this.f30004h = null;
        this.f30005i = false;
        this.f30006j = false;
        this.f30007k = true;
        this.f30008l = false;
        this.f30009m = false;
        this.f30013q = -1L;
        this.f30014r = false;
        this.f30017u = false;
        this.f30018v = false;
        this.f30001e = new C6493c();
        this.f29999c = new C6491a();
    }

    /* JADX INFO: renamed from: E */
    private void m31694E() {
        C6492b c6492b = this.f30016t;
        if (c6492b == null) {
            this.f30016t = new C6492b();
        } else {
            c6492b.m31880a();
        }
        this.f30016t.f30081b = this.f30001e.m31898N();
        if (TextUtils.isEmpty(this.f30016t.f30081b)) {
            this.f30016t.f30080a = C6483b.m31801a(this.f29999c.m31864c());
        }
        this.f30016t.f30082c = this.f30001e.m31900P();
        this.f30016t.f30083d = this.f30001e.m31899O();
        C6492b c6492b2 = this.f30016t;
        c6492b2.f30084e = null;
        c6492b2.f30086g = m31785q();
        this.f30016t.f30087h = this.f30001e.m31968w();
        this.f30016t.f30088i = this.f30001e.m31944j();
        this.f30016t.f30085f = this.f30001e.m31969x();
        C6492b c6492b3 = this.f30016t;
        C6493c c6493c = this.f30001e;
        c6492b3.f30089j = c6493c.f30101J;
        c6492b3.f30090k = c6493c.m31957p();
        C6493c.d[] dVarArrM31886B = this.f30001e.m31886B();
        if (dVarArrM31886B != null && dVarArrM31886B.length > 0) {
            C6492b c6492b4 = this.f30016t;
            if (c6492b4.f30091l == null) {
                c6492b4.f30091l = new C6493c.d();
            }
            this.f30016t.f30091l.m31986a(dVarArrM31886B[0]);
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "data model after convert : " + this.f30016t.toString());
        }
    }

    /* JADX INFO: renamed from: F */
    private boolean m31695F() {
        return m31721a((e) null);
    }

    /* JADX INFO: renamed from: G */
    private boolean m31696G() {
        return m31729b((e) null);
    }

    /* JADX INFO: renamed from: H */
    private void m31697H() {
        boolean zM31695F;
        if (this.f29999c.m31865d() == 2) {
            int iM31871j = this.f29999c.m31871j();
            if (iM31871j == 2) {
                zM31695F = m31696G();
            } else {
                zM31695F = iM31871j == 3 ? m31695F() : m31699J();
            }
            if (zM31695F) {
                C6491a c6491a = this.f29999c;
                if (c6491a.f30064k == 3 || c6491a.m31866e() == 1) {
                    m31694E();
                }
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public static C6482a m31698I() {
        return f.f30028a;
    }

    /* JADX INFO: renamed from: J */
    private boolean m31699J() {
        return m31734c((e) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public Bundle m31700K() {
        Bundle bundle = new Bundle();
        bundle.putInt("page", this.f29999c.f30060g);
        C6496f c6496f = this.f30015s;
        bundle.putString("id", c6496f != null ? c6496f.f30197a : "");
        C6496f c6496f2 = this.f30015s;
        bundle.putInt("iid", c6496f2 != null ? c6496f2.f30203g : 0);
        return bundle;
    }

    /* JADX INFO: renamed from: L */
    private int m31701L() {
        C6491a c6491a = this.f29999c;
        int i10 = c6491a.f30059f;
        if (i10 == 7) {
            return 4;
        }
        if (i10 == 8) {
            return 5;
        }
        if (i10 != 9) {
            return c6491a.m31876o() ? 2 : 3;
        }
        return 6;
    }

    /* JADX INFO: renamed from: M */
    private void m31702M() {
        InterfaceC6490c interfaceC6490c = this.f30000d;
        if (interfaceC6490c instanceof InterfaceC6489b) {
            int i10 = this.f30003g;
            if (i10 == 1) {
                ((InterfaceC6489b) interfaceC6490c).mo31841b(true);
            } else if (i10 == 2) {
                ((InterfaceC6489b) interfaceC6490c).mo31841b(false);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    private void m31703N() {
        if (this.f30002f == null) {
            this.f30002f = new a("RCEDVC");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m31704O() {
        C6493c c6493c = this.f30001e;
        c6493c.m31922b(c6493c.m31929d() + 1);
        C6495e.a aVar = new C6495e.a();
        aVar.f30180g = this.f30001e.m31954o();
        aVar.f30174a = "现在";
        aVar.f30178e = this.f30001e.m31966u();
        aVar.f30179f = true;
        g gVar = this.f30004h;
        aVar.f30176c = gVar != null ? gVar.mo31503a("百度地图热心用户") : "百度地图热心用户";
        if (aVar.f30189p == null && this.f30001e.m31905U()) {
            aVar.f30189p = new C6495e.b();
        }
        if (this.f30001e.m31905U()) {
            aVar.f30189p.m31994a(this.f30001e.f30107P);
        }
        aVar.f30190q = true;
        ArrayList arrayList = new ArrayList(2);
        C6543b c6543b = this.f30001e.f30104M;
        if (c6543b != null && c6543b.m32610a()) {
            arrayList.add(this.f30001e.f30104M.f30760a);
        }
        C6543b c6543b2 = this.f30001e.f30105N;
        if (c6543b2 != null && c6543b2.m32610a()) {
            arrayList.add(this.f30001e.f30105N.f30760a);
        }
        if (!arrayList.isEmpty()) {
            aVar.f30181h = (String[]) arrayList.toArray(new String[0]);
        }
        this.f30001e.m31914a(aVar);
    }

    /* JADX INFO: renamed from: P */
    private boolean m31705P() {
        if (TextUtils.isEmpty(this.f30001e.m31899O()) && TextUtils.isEmpty(this.f30001e.m31944j()) && TextUtils.isEmpty(this.f30001e.m31968w()) && TextUtils.isEmpty(this.f30001e.f30101J)) {
            return this.f30001e.m31957p() != null && this.f30001e.m31957p().length > 0;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public boolean m31706Q() {
        return this.f29999c.m31874m();
    }

    /* JADX INFO: renamed from: R */
    private void m31707R() {
        EnumC7268i.UGC.m38122e("UgcModule_EventDetails", "resetUiFlags:  --> ");
        m31708S();
    }

    /* JADX INFO: renamed from: S */
    private void m31708S() {
        this.f30003g = 0;
    }

    /* JADX INFO: renamed from: T */
    private void m31709T() {
        int i10;
        int iM31864c = this.f29999c.m31864c();
        int i11 = this.f29999c.f30060g;
        if (C5359a.m25692b(iM31864c) || this.f29999c.m31878q()) {
            return;
        }
        int i12 = 4;
        if (i11 == 1) {
            i10 = 2;
        } else if (i11 != 2) {
            i10 = i11 != 3 ? 1 : 4;
        } else {
            i10 = 3;
        }
        int i13 = this.f29999c.f30059f;
        if (i13 != 13 && i13 != 7) {
            if (i13 != 8) {
                i12 = i13 != 9 ? 1 : 3;
            } else {
                i12 = 2;
            }
        }
        C7411b.m39083r().m39087a("e.1.6", i10 + "", i12 + "", iM31864c + "");
    }

    /* JADX INFO: renamed from: U */
    private void m31710U() {
        int i10;
        int i11;
        C6491a c6491a = this.f29999c;
        int i12 = c6491a.f30060g;
        if (i12 == 1) {
            i10 = 2;
        } else if (i12 != 2) {
            i10 = i12 != 3 ? 1 : 4;
        } else {
            i10 = 3;
        }
        int i13 = c6491a.f30064k;
        if (i13 == 3) {
            i11 = c6491a.f30059f == 8 ? 1 : 2;
            C7411b.m39083r().m39087a("3.u.a", "" + i10, "" + i11, null);
            return;
        }
        if (i13 == 4) {
            C7411b.m39083r().m39087a("e.1.5", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "3", null);
            return;
        }
        int iM31701L = m31701L();
        i11 = this.f29999c.m31879r() ? 2 : 1;
        C7411b.m39083r().m39087a("3.u.2", "" + i10, "" + iM31701L, "" + i11);
    }

    /* JADX INFO: renamed from: V */
    private void m31711V() {
        int i10 = 1;
        if (this.f29999c.f30060g != 1 || this.f30013q <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i11 = this.f29999c.f30059f;
        if (i11 != 8) {
            i10 = i11 == 9 ? 3 : 2;
        }
        C7411b.m39083r().m39087a("3.u.c", "" + i10, this.f30014r ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "" + ((jCurrentTimeMillis - this.f30013q) / 1000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:58:0x0116  */
    /* JADX INFO: renamed from: b */
    public void m31727b(Message message) {
        boolean z10;
        Handler handler;
        InterfaceC6490c interfaceC6490c;
        if (message.arg1 == 0) {
            try {
                JSONObject jSONObject = (JSONObject) ((C4539j) message.obj).f21758b;
                int i10 = jSONObject.getInt("errno");
                if (i10 == 0) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    boolean z11 = this.f30001e.m31964t() != null && this.f30001e.m31964t().m31980b() == jSONObject;
                    this.f30018v = true;
                    if (C6493c.m31882a(jSONObject2, z11, this.f30001e, this.f29999c)) {
                        this.f29999c.f30070q = this.f30001e.f30110S;
                        m31697H();
                        if (this.f30001e.m31964t() != null) {
                            this.f30001e.m31964t().m31977a(jSONObject);
                        }
                        InterfaceC6490c interfaceC6490c2 = this.f30000d;
                        if (interfaceC6490c2 != null) {
                            interfaceC6490c2.mo31845a(1, null, true);
                            this.f30000d.mo31847b();
                        }
                        if (this.f30005i) {
                            this.f30013q = System.currentTimeMillis();
                        }
                        z10 = true;
                    } else {
                        EnumC7268i enumC7268i = EnumC7268i.UGC;
                        if (enumC7268i.m38117c()) {
                            enumC7268i.m38116c("UgcModule_EventDetails", "MSG_BN_RC_EVENT_DETAILS: -->> error 234");
                        }
                        m31720a(this.f29999c, true, 234);
                    }
                } else {
                    EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                    if (enumC7268i2.m38117c()) {
                        enumC7268i2.m38116c("UgcModule_EventDetails", "MSG_BN_RC_EVENT_DETAILS: -->> error 241");
                    }
                    if (this.f29999c.m31865d() == 0 || this.f29999c.f30064k != 3) {
                        z10 = false;
                    } else {
                        m31697H();
                        this.f30018v = false;
                        InterfaceC6490c interfaceC6490c3 = this.f30000d;
                        if (interfaceC6490c3 != null) {
                            interfaceC6490c3.mo31845a(1, null, true);
                            this.f30000d.mo31847b();
                        }
                        if (this.f30005i) {
                            this.f30013q = System.currentTimeMillis();
                        }
                        z10 = true;
                    }
                    m31720a(this.f29999c, true, i10);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                EnumC7268i enumC7268i3 = EnumC7268i.UGC;
                if (enumC7268i3.m38117c()) {
                    enumC7268i3.m38116c("UgcModule_EventDetails", "MSG_BN_RC_EVENT_DETAILS: -->> error 247");
                }
                m31720a(this.f29999c, true, 247);
            }
            handler = this.f30002f;
            if (handler != null) {
                handler.sendEmptyMessage(9);
            }
            if (!z10 && (interfaceC6490c = this.f30000d) != null) {
                interfaceC6490c.mo31845a(1, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_load_failed_try_again), false);
            }
            this.f30014r = z10;
            this.f30005i = false;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.UGC;
        if (enumC7268i4.m38117c()) {
            enumC7268i4.m38116c("UgcModule_EventDetails", "MSG_BN_RC_EVENT_DETAILS: -->> network (" + message.arg1 + ")");
        }
        m31720a(this.f29999c, true, message.arg1);
        z10 = false;
        handler = this.f30002f;
        if (handler != null) {
            handler.sendEmptyMessage(9);
        }
        if (!z10) {
            interfaceC6490c.mo31845a(1, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_load_failed_try_again), false);
        }
        this.f30014r = z10;
        this.f30005i = false;
    }

    /* JADX INFO: renamed from: c */
    private boolean m31734c(e eVar) {
        C6491a c6491a = this.f29999c;
        if (c6491a.f30060g == 4 || (TextUtils.isEmpty(c6491a.f30054a) && this.f29999c.f30056c < 0)) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                Locale locale = Locale.getDefault();
                C6491a c6491a2 = this.f29999c;
                enumC7268i.m38128g("UgcModule_EventDetails", String.format(locale, "getInterpretJamDataFromEngine  eventId is %s, source is %d, linkIndex is %d", c6491a2.f30054a, Integer.valueOf(c6491a2.f30059f), Integer.valueOf(this.f29999c.f30056c)));
            }
            return false;
        }
        try {
            Bundle bundle = new Bundle();
            m31714a(bundle);
            C6491a c6491a3 = this.f29999c;
            int i10 = c6491a3.f30064k;
            int i11 = 3;
            if (i10 != 2) {
                i11 = i10 != 3 ? 2 : 1;
            }
            bundle.putBoolean("onRoute", c6491a3.m31876o());
            bundle.putInt("jamVer", this.f29999c.f30057d);
            bundle.putInt("jamIdx", this.f29999c.f30056c);
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38123e()) {
                enumC7268i2.m38128g("UgcModule_EventDetails", "getInterpretJamDataFromEngine getRouteInfoInUniform: " + bundle);
            }
            BNRouteGuider.getInstance().getRouteInfoInUniform(16, i11, bundle);
            if (enumC7268i2.m38123e()) {
                enumC7268i2.m38128g("UgcModule_EventDetails", "getInterpretJamDataFromEngine bundle: " + bundle);
            }
            m31736d(bundle);
            if (eVar != null) {
                eVar.m31799a(bundle);
            }
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            EnumC7268i enumC7268i3 = EnumC7268i.UGC;
            if (enumC7268i3.m38117c()) {
                enumC7268i3.m38116c("UgcModule", "getInterpretJamDataFromEngine eventId" + this.f29999c.f30054a + " " + th2.getMessage());
            }
            if (eVar != null) {
                eVar.m31798a();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m31736d(Bundle bundle) {
        String[] strArr;
        int length;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "parseInterpretJamStructData: " + bundle);
        }
        this.f30001e.m31949l(bundle.getString("usPanoramaUrl", null));
        this.f30001e.m31947k(bundle.getString("usRCInfo", null));
        this.f30001e.m31934e(bundle.getString("usETAInfo", null));
        String string = bundle.getString("usCongestType", null);
        int i10 = 1;
        int i11 = !TextUtils.isEmpty(string) ? 1 : 0;
        String string2 = bundle.getString("usTurnExplan", null);
        if (!TextUtils.isEmpty(string2)) {
            i11++;
        }
        this.f30001e.f30102K = bundle.getString("usHasJamedTime", null);
        String string3 = bundle.getString("usJamPassTime", null);
        String[] strArrM31957p = this.f30001e.m31957p();
        if (strArrM31957p == null || strArrM31957p.length == 0) {
            strArr = new String[i11];
            length = 0;
        } else {
            length = strArrM31957p.length;
            strArr = new String[i11 + length];
            System.arraycopy(strArrM31957p, 0, strArr, 0, length);
        }
        if (TextUtils.isEmpty(string)) {
            i10 = 0;
        } else {
            strArr[length] = string;
        }
        if (!TextUtils.isEmpty(string2)) {
            strArr[length + i10] = string2;
        }
        this.f30001e.m31919a(strArr);
        boolean zIsEmpty = TextUtils.isEmpty(this.f30001e.f30102K);
        boolean zIsEmpty2 = TextUtils.isEmpty(string3);
        if (!zIsEmpty && !zIsEmpty2) {
            C6493c c6493c = this.f30001e;
            c6493c.f30101J = String.format("%s，%s", c6493c.f30102K, string3);
        } else if (zIsEmpty) {
            C6493c c6493c2 = this.f30001e;
            if (zIsEmpty2) {
                c6493c2.f30101J = null;
            } else {
                c6493c2.f30101J = string3;
            }
        } else {
            C6493c c6493c3 = this.f30001e;
            c6493c3.f30101J = c6493c3.f30102K;
        }
        String strM31899O = this.f30001e.m31899O();
        if (TextUtils.isEmpty(strM31899O) || strM31899O.contains("当前道路")) {
            String string4 = bundle.getString("usRoadName", null);
            if (!TextUtils.isEmpty(string4)) {
                this.f30001e.m31965t(string4);
            }
        }
        long j10 = bundle.getLong("chatId");
        if (j10 != 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "chatId from engine is " + j10);
            }
            this.f29999c.f30077x = String.valueOf(j10);
        }
        m31726b(bundle);
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule", "getInterpretJamDataFromEngine rc:" + this.f30001e.m31968w() + ",eta:" + this.f30001e.m31944j() + ",congestionTime:" + this.f30001e.f30101J + ",labels:" + Arrays.toString(this.f30001e.m31957p()) + ", jamPassTime" + string3);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m31740e(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (this.f30015s == null) {
            this.f30015s = new C6496f();
        }
        this.f30015s.m32001b(bundle.getInt("wdis", -1));
        this.f30015s.m32003c(bundle.getInt("wt", -1));
        this.f30015s.m32004d(bundle.getInt("pdis", -1));
        this.f30015s.m32005e(bundle.getInt(C11807bt.f67028aL, 0));
        this.f30015s.m32007g(bundle.getInt("wc", -1));
        this.f30015s.f30197a = bundle.getString("id", "");
        this.f30015s.m32006f(bundle.getInt("iid", -1));
        this.f30016t = this.f30015s.m31999a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m31744g(int i10) {
        boolean zM31696G;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "getPanelDetailsOnlyFromEngine: " + i10);
        }
        if (m31705P()) {
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_EventDetails", "getPanelDetailsOnlyFromEngine 数据已存在");
            }
            m31694E();
            InterfaceC6490c interfaceC6490c = this.f30000d;
            if (interfaceC6490c != null) {
                interfaceC6490c.mo31845a(1, null, true);
                this.f30000d.mo31847b();
            }
            this.f30005i = false;
            Handler handler = this.f30002f;
            if (handler != null) {
                handler.sendEmptyMessage(9);
                return;
            }
            return;
        }
        if (i10 == 3) {
            zM31696G = m31695F();
        } else {
            zM31696G = i10 == 2 ? m31696G() : m31699J();
        }
        if (zM31696G) {
            zM31696G = m31705P();
        }
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "getPanelDetailsOnlyFromEngine result: " + zM31696G + "; " + this.f29999c);
        }
        this.f30014r = zM31696G;
        if (zM31696G) {
            this.f30013q = System.currentTimeMillis();
            if (TextUtils.isEmpty(this.f30001e.m31899O())) {
                this.f30001e.m31965t(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_jam_road_default_road_name));
            }
            this.f30001e.m31963s(null);
            C6493c.d[] dVarArr = {new C6493c.d()};
            C6493c.d dVar = dVarArr[0];
            dVar.f30155b = 2;
            dVar.f30154a = "百度地图大数据";
            this.f30001e.m31918a(dVarArr);
            m31694E();
            InterfaceC6490c interfaceC6490c2 = this.f30000d;
            if (interfaceC6490c2 != null) {
                interfaceC6490c2.mo31845a(1, null, true);
                this.f30000d.mo31847b();
            }
        } else {
            InterfaceC6490c interfaceC6490c3 = this.f30000d;
            if (interfaceC6490c3 != null) {
                interfaceC6490c3.mo31845a(1, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_load_failed_try_again), false);
            }
            C6491a c6491a = this.f29999c;
            if (c6491a != null) {
                m31720a(c6491a, false, c6491a.m31864c());
            }
        }
        this.f30005i = false;
        Handler handler2 = this.f30002f;
        if (handler2 != null) {
            handler2.sendEmptyMessage(9);
        }
    }

    /* JADX INFO: renamed from: A */
    public void m31748A() {
        InterfaceC6490c interfaceC6490c = this.f30000d;
        if (interfaceC6490c != null) {
            interfaceC6490c.onResume();
        }
    }

    /* JADX INFO: renamed from: B */
    public boolean m31749B() {
        g gVar;
        if (this.f29999c.m31875n() && C6611b.m33242a(this.f30001e.m31901Q()) && (gVar = this.f30004h) != null) {
            return gVar.mo31505a(6);
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    public void m31750C() {
        C6487f c6487f = this.f30010n;
        if (c6487f != null) {
            c6487f.m31834c();
        }
    }

    /* JADX INFO: renamed from: D */
    public boolean m31751D() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "upload: isUploading --> " + this.f30008l);
        }
        if (this.f30008l) {
            return false;
        }
        this.f30008l = true;
        C6520e.m32406b(this.f30001e, C6613d.m33253c(this.f29999c.f30060g), this.f29999c.f30054a, new d(), C5369b.m25766i().mo21370c());
        return true;
    }

    /* JADX INFO: renamed from: a */
    public View m31752a(Context context, g gVar, int i10, boolean z10) {
        Handler handler;
        InterfaceC6490c interfaceC6490c;
        C6496f c6496f;
        this.f30017u = false;
        this.f30004h = gVar;
        if (context == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_EventDetails", "getView: return null --> context == null");
            }
            return null;
        }
        if (!this.f29999c.m31860a()) {
            return null;
        }
        this.f29999c.m31859a(z10);
        if (this.f29999c.m31878q() && ((c6496f = this.f30015s) == null || !c6496f.m32002b())) {
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("UgcModule_EventDetails", "红绿灯详情面板 getView: return null：");
            }
            return null;
        }
        if (!z10) {
            m31710U();
            m31709T();
        }
        m31707R();
        this.f29998b = new WeakReference<>(context);
        m31703N();
        Handler handler2 = this.f30002f;
        if (handler2 != null) {
            handler2.sendEmptyMessage(10);
        }
        if (!z10 || (interfaceC6490c = this.f30000d) == null) {
            EnumC7268i enumC7268i3 = EnumC7268i.UGC;
            if (enumC7268i3.m38120d() && this.f30001e != null) {
                enumC7268i3.m38122e("UgcModule_EventDetails", "getView: " + this.f30001e);
            }
            C6493c c6493c = this.f30001e;
            if (c6493c != null) {
                c6493c.m31908a();
            }
            int iM31866e = this.f29999c.m31866e();
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("UgcModule_EventDetails", "panelUIType = " + iM31866e);
            }
            if (iM31866e == -1) {
                return null;
            }
            if (iM31866e == 1) {
                this.f30000d = new ViewOnClickListenerC6503e(context, this.f29999c, this);
            } else if (iM31866e == 2) {
                this.f30000d = new C6502d(context, i10, this.f29999c, this);
            } else {
                this.f30000d = new C6504f(context, i10, this.f29999c, this);
            }
        } else {
            interfaceC6490c.mo31848b(context, i10);
        }
        if (this.f30000d.mo31849d() == null && (handler = this.f30002f) != null) {
            handler.sendEmptyMessage(5);
        }
        return this.f30000d.mo31849d();
    }

    /* JADX INFO: renamed from: f */
    public void m31774f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "onClickTruckUgcBtn: " + i10);
        }
        if (this.f30004h != null) {
            Bundle bundle = new Bundle();
            bundle.putString("uid", this.f29999c.f30074u);
            bundle.putString("eventName", this.f29999c.f30073t);
            bundle.putDouble("x", this.f29999c.f30071r);
            bundle.putDouble("y", this.f29999c.f30072s);
            if (enumC7268i.m38120d()) {
                bundle.putString("event_id", this.f29999c.f30054a);
                bundle.putInt(MapParams.PanoramaKeys.EVENT_TYPE, this.f29999c.m31864c());
            }
            this.f30004h.mo31504a(i10, bundle);
        }
    }

    /* JADX INFO: renamed from: h */
    public int m31776h() {
        g gVar = this.f30004h;
        if (gVar != null) {
            return gVar.mo31506b();
        }
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public C6493c m31779k() {
        return this.f30001e;
    }

    /* JADX INFO: renamed from: l */
    public boolean m31780l() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "getTrafficLightData: isGettingOutline --> " + this.f30005i);
        }
        if (this.f30005i) {
            return true;
        }
        this.f30005i = true;
        Handler handler = this.f30002f;
        if (handler == null) {
            this.f30005i = false;
            return false;
        }
        handler.sendEmptyMessageDelayed(11, 500L);
        this.f30005i = false;
        return true;
    }

    /* JADX INFO: renamed from: m */
    public int m31781m() {
        int i10 = this.f29999c.f30060g;
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 3;
        }
        if (i10 != 3) {
            return i10 != 8 ? 1 : 7;
        }
        return 4;
    }

    /* JADX INFO: renamed from: n */
    public void m31782n() {
        C6493c.b bVar = new C6493c.b();
        C6493c c6493c = this.f30001e;
        if (c6493c != null) {
            c6493c.m31911a(bVar);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m31783o() {
        C6493c.c cVar = new C6493c.c();
        C6493c c6493c = this.f30001e;
        if (c6493c != null) {
            c6493c.m31912a(cVar);
        }
    }

    /* JADX INFO: renamed from: p */
    public boolean m31784p() {
        return this.f30007k;
    }

    /* JADX INFO: renamed from: q */
    public boolean m31785q() {
        g gVar = this.f30004h;
        if (gVar == null || !gVar.mo31507c()) {
            return this.f29999c.m31877p();
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public boolean m31786r() {
        g gVar = this.f30004h;
        if (gVar != null) {
            return gVar.mo31508d();
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public boolean m31787s() {
        return this.f30018v;
    }

    /* JADX INFO: renamed from: t */
    public boolean m31788t() {
        g gVar = this.f30004h;
        return gVar != null && gVar.mo31509e();
    }

    /* JADX INFO: renamed from: u */
    public boolean m31789u() {
        return this.f30008l;
    }

    /* JADX INFO: renamed from: v */
    public boolean m31790v() {
        return this.f30003g != 0;
    }

    /* JADX INFO: renamed from: w */
    public boolean m31791w() {
        InterfaceC6490c interfaceC6490c = this.f30000d;
        if (interfaceC6490c == null) {
            return false;
        }
        return interfaceC6490c.onBackPressed();
    }

    /* JADX INFO: renamed from: x */
    public void m31792x() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "onClickAvoidCongestion: --> " + this.f30004h);
        }
        g gVar = this.f30004h;
        C6491a c6491a = this.f29999c;
        String str = c6491a.f30054a;
        int i10 = c6491a.f30060g;
        int i11 = c6491a.f30064k;
        int i12 = c6491a.f30056c;
        int i13 = c6491a.f30057d;
        String str2 = c6491a.f30058e;
        if (i10 == 3) {
            if (gVar != null) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_EventDetails", "onClickAvoidCongestion mEventId: --> " + str + ", mPage:" + C5360a.m25693a(i10) + ", mPanleType:" + C5360a.m25694b(i11));
                }
                gVar.mo31504a(i11 == 3 ? 2 : 1, m31712a(str, i12, i13, str2));
            }
            m31793y();
            return;
        }
        m31793y();
        if (gVar != null) {
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_EventDetails", "onClickAvoidCongestion mEventId: --> " + str + ", mPage:" + C5360a.m25693a(i10) + ", mPanleType:" + C5360a.m25694b(i11));
            }
            gVar.mo31504a(i11 == 3 ? 2 : 1, m31712a(str, i12, i13, str2));
        }
    }

    /* JADX INFO: renamed from: y */
    public void m31793y() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "BNRCEventDetailsViewController onDestroy:  --> ");
        }
        this.f30017u = true;
        m31711V();
        Handler handler = this.f30002f;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f30002f = null;
        }
        C6487f c6487f = this.f30010n;
        if (c6487f != null) {
            c6487f.m31831a();
            this.f30010n = null;
        }
        InterfaceC6490c interfaceC6490c = this.f30000d;
        if (interfaceC6490c != null) {
            interfaceC6490c.onDestroy();
            this.f30000d = null;
        }
        AbstractC4625a abstractC4625a = this.f30012p;
        if (abstractC4625a != null) {
            C6491a c6491a = this.f29999c;
            int i10 = c6491a.f30059f;
            if (i10 == 11) {
                abstractC4625a.mo20756a(m31700K());
            } else if (c6491a.f30060g == 3 || i10 != 7) {
                abstractC4625a.mo20756a(c6491a.m31869h());
            }
            this.f30012p = null;
        }
        this.f30014r = false;
        this.f30007k = true;
        this.f30005i = false;
        this.f30006j = false;
        this.f30009m = false;
        this.f29997a = TwoStateScrollView.DragState.BOTTOM;
        this.f30013q = -1L;
        this.f30011o = null;
        this.f29999c.m31862b();
        this.f30018v = false;
        try {
            ArrayList<String> arrayListM31892H = this.f30001e.m31892H();
            if (arrayListM31892H != null && arrayListM31892H.size() > 0) {
                for (String str : arrayListM31892H) {
                    C7294v.m38312a(str);
                    this.f30001e.m31925b(str);
                }
            }
            if (this.f30001e.m31966u() != null && !this.f30008l) {
                C7294v.m38312a(this.f30001e.m31966u());
            }
        } catch (Throwable unused) {
        }
        if (!this.f30008l && this.f30001e.m31905U()) {
            this.f30001e.f30107P.m31995b();
        }
        C6493c c6493c = this.f30001e;
        if (c6493c != null) {
            c6493c.m31908a();
        }
        g gVar = this.f30004h;
        if (gVar != null) {
            gVar.mo31510f();
            this.f30004h = null;
        }
        this.f30015s = null;
        this.f30016t = null;
        this.f29998b = null;
    }

    /* JADX INFO: renamed from: z */
    public void m31794z() {
        InterfaceC6490c interfaceC6490c = this.f30000d;
        if (interfaceC6490c != null) {
            interfaceC6490c.onPause();
        }
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC6490c m31777i() {
        return this.f30000d;
    }

    /* JADX INFO: renamed from: j */
    public C6492b m31778j() {
        return this.f30016t;
    }

    public /* synthetic */ C6482a(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: e */
    public boolean m31772e(int i10) {
        InterfaceC6490c interfaceC6490c = this.f30000d;
        return interfaceC6490c != null && interfaceC6490c.mo31846a(i10);
    }

    /* JADX INFO: renamed from: f */
    public Context m31773f() {
        WeakReference<Context> weakReference = this.f29998b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public C6491a m31771e() {
        return this.f29999c;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.a$d */
    public class d implements InterfaceC6515c {
        public d() {
        }

        @Override // com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31796a(String str) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_EventDetails", "handleMessage: Error --> " + str);
            }
            if (C6482a.this.f29998b != null) {
                TipTool.onCreateToastDialog((Context) C6482a.this.f29998b.get(), str);
            }
            if (C6482a.this.f30001e.m31905U()) {
                if (!TextUtils.isEmpty(C6482a.this.f30001e.f30107P.f30195d)) {
                    C6482a.this.f30001e.f30107P.f30192a = C6482a.this.f30001e.f30107P.f30195d;
                }
                if (!TextUtils.isEmpty(C6482a.this.f30001e.f30107P.f30196e)) {
                    C6482a.this.f30001e.f30107P.f30193b = C6482a.this.f30001e.f30107P.f30196e;
                }
            }
            C6482a.this.f30008l = false;
        }

        @Override // com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31797a(JSONObject jSONObject) {
            if (C6482a.this.f29998b != null) {
                try {
                    TipTool.onCreateToastDialog((Context) C6482a.this.f29998b.get(), jSONObject.getString("tips"));
                    C6482a.this.m31704O();
                    if (C6482a.this.f30000d instanceof InterfaceC6489b) {
                        ((InterfaceC6489b) C6482a.this.f30000d).mo31840a();
                        ((InterfaceC6489b) C6482a.this.f30000d).mo31842c();
                    }
                    if (C6482a.this.f30001e.f30107P != null) {
                        C6482a.this.f30001e.f30107P.m31993a();
                    }
                } catch (JSONException e10) {
                    e10.printStackTrace();
                    if (C6482a.this.f29998b != null) {
                        TipTool.onCreateToastDialog((Context) C6482a.this.f29998b.get(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_detail_post_comment_fail));
                    }
                }
            }
            C6482a.this.f30008l = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m31732c(Message message) {
        if (this.f30017u || message == null || message.arg1 != 0) {
            return;
        }
        JSONObject jSONObject = (JSONObject) ((C4539j) message.obj).f21758b;
        try {
            if (jSONObject.getInt("errno") == 0) {
                int iOptInt = jSONObject.getJSONObject("data").optInt("new_comment_num");
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_EventDetails", "handlerNewCommentNum new comment num: " + iOptInt);
                }
                if (this.f30001e.f30109R == 0 && iOptInt > 0) {
                    C7411b.m39083r().m39087a("3.u.2.7", m31781m() + "", null, null);
                }
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_EventDetails", "handlerNewCommentNum: " + this.f30017u);
                }
                if (this.f30017u) {
                    return;
                }
                C6493c c6493c = this.f30001e;
                if (iOptInt != c6493c.f30109R) {
                    c6493c.f30109R = iOptInt;
                    InterfaceC6490c interfaceC6490c = this.f30000d;
                    if (interfaceC6490c instanceof InterfaceC6489b) {
                        ((InterfaceC6489b) interfaceC6490c).mo31840a();
                        return;
                    }
                    return;
                }
                return;
            }
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("UgcModule_EventDetails", "handlerNewCommentNum errmsg: " + jSONObject.optString("errmsg"));
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i3 = EnumC7268i.UGC;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("UgcModule_EventDetails", "BNRCEventDetailsViewController handlerNewCommentNum jsonException: " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31755a(AbstractC4625a abstractC4625a) {
        this.f30012p = abstractC4625a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m31715a(Message message) {
        if (message.arg1 == 0) {
            try {
                JSONObject jSONObject = (JSONObject) ((C4539j) message.obj).f21758b;
                if (jSONObject.getInt("errno") == 0) {
                    if (m31724a(jSONObject.getJSONObject("data"), false)) {
                        if (this.f30001e.m31932e() != null) {
                            this.f30001e.m31932e().m31974a(jSONObject);
                        }
                        InterfaceC6490c interfaceC6490c = this.f30000d;
                        if (interfaceC6490c instanceof InterfaceC6489b) {
                            interfaceC6490c.mo31845a(3, null, true);
                            ((InterfaceC6489b) this.f30000d).mo31840a();
                        }
                    } else {
                        EnumC7268i enumC7268i = EnumC7268i.UGC;
                        if (enumC7268i.m38117c()) {
                            enumC7268i.m38116c("UgcModule_EventDetails", "MSG_BN_RC_COMMENTS: -->> error 330");
                        }
                    }
                    this.f30006j = false;
                    m31766c(true);
                }
                String string = jSONObject.getString("errmsg");
                EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                if (enumC7268i2.m38123e()) {
                    enumC7268i2.m38128g("UgcModule_EventDetails", "MSG_BN_RC_COMMENTS: -->> error 337, errMsg:" + string);
                }
            } catch (Exception unused) {
                EnumC7268i enumC7268i3 = EnumC7268i.UGC;
                if (enumC7268i3.m38117c()) {
                    enumC7268i3.m38116c("UgcModule_EventDetails", "MSG_BN_RC_COMMENTS: -->> error 344");
                }
            }
        } else {
            EnumC7268i enumC7268i4 = EnumC7268i.UGC;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("UgcModule_EventDetails", "MSG_BN_RC_COMMENTS: -->> network (" + message.arg1 + ")");
            }
        }
        InterfaceC6490c interfaceC6490c2 = this.f30000d;
        if (interfaceC6490c2 != null) {
            interfaceC6490c2.mo31845a(3, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_load_failed_try_again), false);
        }
        this.f30006j = false;
        m31766c(true);
    }

    /* JADX INFO: renamed from: g */
    public TwoStateScrollView.DragState m31775g() {
        return this.f29997a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m31768c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "getPanelDataFromEngine: isGettingOutline --> " + this.f30005i);
        }
        if (this.f30005i) {
            return true;
        }
        this.f30005i = true;
        if (this.f30002f != null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "getPanelDataFromEngine: " + i10);
            }
            Message messageObtainMessage = this.f30002f.obtainMessage();
            messageObtainMessage.what = 8;
            messageObtainMessage.arg1 = i10;
            this.f30002f.sendMessageDelayed(messageObtainMessage, 500L);
            return true;
        }
        if (enumC7268i.m38117c()) {
            enumC7268i.m38116c("UgcModule_EventDetails", "getPanelDataFromEngine: " + i10);
        }
        this.f30005i = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m31716a(Message message, boolean z10) {
        boolean z11;
        if (message.arg1 == 0) {
            try {
                if (((JSONObject) ((C4539j) message.obj).f21758b).getInt("errno") == 0) {
                    InterfaceC6490c interfaceC6490c = this.f30000d;
                    if (interfaceC6490c != null) {
                        z11 = true;
                        try {
                            interfaceC6490c.mo31845a(2, null, true);
                            if (z10) {
                                m31702M();
                            } else {
                                m31739d(true);
                            }
                        } catch (Exception unused) {
                            EnumC7268i enumC7268i = EnumC7268i.UGC;
                            if (enumC7268i.m38117c()) {
                                enumC7268i.m38116c("UgcModule_EventDetails", "MSG_BN_RC_EVENT_FEEDBACK: -->> error 289");
                            }
                            InterfaceC6490c interfaceC6490c2 = this.f30000d;
                            if (interfaceC6490c2 != null) {
                                interfaceC6490c2.mo31845a(2, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_load_failed), false);
                            }
                        }
                    }
                    if (!z11 && !z10) {
                        m31739d(false);
                    }
                    m31708S();
                }
                EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                if (enumC7268i2.m38117c()) {
                    enumC7268i2.m38116c("UgcModule_EventDetails", "MSG_BN_RC_EVENT_FEEDBACK: -->> error 283");
                }
                InterfaceC6490c interfaceC6490c3 = this.f30000d;
                if (interfaceC6490c3 != null) {
                    interfaceC6490c3.mo31845a(2, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_load_failed), false);
                }
            } catch (Exception unused2) {
                z11 = false;
            }
        } else {
            EnumC7268i enumC7268i3 = EnumC7268i.UGC;
            if (enumC7268i3.m38117c()) {
                enumC7268i3.m38116c("UgcModule_EventDetails", "MSG_BN_RC_EVENT_FEEDBACK: -->> network (" + message.arg1 + ")");
            }
            InterfaceC6490c interfaceC6490c4 = this.f30000d;
            if (interfaceC6490c4 != null) {
                interfaceC6490c4.mo31845a(2, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_network_error), false);
            }
        }
        z11 = false;
        if (!z11) {
            m31739d(false);
        }
        m31708S();
    }

    /* JADX INFO: renamed from: c */
    private void m31731c(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "parseCommonPanelData: " + bundle);
        }
        if (!this.f29999c.m31872k()) {
            String string = bundle.getString("panelTitle", null);
            String string2 = bundle.getString("panelRoad", null);
            String string3 = bundle.getString("panelContent", null);
            String string4 = bundle.getString("usPanoramaUrl", null);
            if (!TextUtils.isEmpty(string)) {
                this.f30001e.m31965t(string);
            }
            if (!TextUtils.isEmpty(string4)) {
                this.f30001e.m31949l(string4);
            }
            if (!TextUtils.isEmpty(string2)) {
                this.f30001e.m31947k(string2);
            }
            if (!TextUtils.isEmpty(string3)) {
                this.f30001e.f30101J = string3;
            }
        } else {
            C6491a c6491a = this.f29999c;
            if (c6491a.f30059f == 13) {
                c6491a.f30071r = bundle.getDouble("x");
                this.f29999c.f30072s = bundle.getDouble("y");
            }
        }
        if (this.f30001e.m31900P() <= 0) {
            this.f30001e.m31936f(this.f29999c.m31864c());
        }
        long j10 = bundle.getLong("chatId");
        if (j10 != 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "chatId from engine is " + j10);
            }
            this.f29999c.f30077x = String.valueOf(j10);
        }
        m31726b(bundle);
    }

    /* JADX INFO: renamed from: a */
    public boolean m31761a() {
        C6493c c6493c = this.f30001e;
        if (c6493c != null && c6493c.m31964t() != null && this.f30001e.m31964t().m31980b() != null) {
            Handler handler = this.f30002f;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.obj = new C4539j(null, this.f30001e.m31964t().m31980b());
                messageObtainMessage.what = 1;
                this.f30002f.sendMessage(messageObtainMessage);
            }
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "asyncGetRCEventDetailsData: --> json data existed");
            }
            return true;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38123e()) {
            enumC7268i2.m38128g("UgcModule_EventDetails", "asyncGetRCEventDetailsData: isGettingOutline --> " + this.f30005i);
        }
        if (this.f30005i) {
            return true;
        }
        this.f30005i = true;
        new b().m31809a(this.f30002f, 1);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m31767c() {
        C7411b.m39083r().m39087a("3.u.2.8", m31781m() + "", null, null);
        StringBuilder sb2 = new StringBuilder("");
        sb2.append(this.f30001e.m31946k());
        return m31723a("0", null, null, sb2.toString(), "" + this.f30001e.m31940h(), 4, true);
    }

    /* JADX INFO: renamed from: c */
    public void m31766c(boolean z10) {
        Handler handler = this.f30002f;
        if (handler == null) {
            return;
        }
        if (z10 && this.f30010n == null) {
            this.f30010n = new C6487f(handler, this.f30001e.m31940h(), this.f30001e.m31946k(), this.f30001e.m31921b());
        }
        C6487f c6487f = this.f30010n;
        if (c6487f != null) {
            c6487f.m31832a(this.f30001e.m31921b());
        }
        C6487f c6487f2 = this.f30010n;
        if (c6487f2 != null) {
            c6487f2.m31833b();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m31726b(Bundle bundle) {
        if (this.f30011o == null) {
            this.f30011o = new C4626b();
        }
        this.f30011o.f22108a = bundle.getDouble("usBoundTop", -1.0d);
        this.f30011o.f22109b = bundle.getDouble("usBoundBottom", -1.0d);
        this.f30011o.f22110c = bundle.getDouble("usBoundLeft", -1.0d);
        this.f30011o.f22111d = bundle.getDouble("usBoundRight", -1.0d);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule", "parseBound:" + this.f30011o.toString());
        }
        if (this.f30011o.m20759a()) {
            return;
        }
        this.f30011o = null;
    }

    /* JADX INFO: renamed from: a */
    public void m31757a(InterfaceC6515c interfaceC6515c) {
        if (this.f30009m) {
            return;
        }
        this.f30009m = true;
        C6513a.f30593a.m32353a(this.f29999c.f30054a, interfaceC6515c);
    }

    /* JADX INFO: renamed from: a */
    private boolean m31723a(String str, String str2, String str3, String str4, String str5, int i10, boolean z10) {
        C6493c c6493c;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "asyncGetCommentsData: firstPage --> " + this.f30001e.m31906V());
        }
        if (!this.f30006j) {
            m31750C();
        }
        C6493c c6493c2 = this.f30001e;
        c6493c2.f30109R = 0;
        if (c6493c2.m31906V() && !z10 && (c6493c = this.f30001e) != null && c6493c.m31932e() != null && this.f30001e.m31932e().m31973a() != null) {
            Handler handler = this.f30002f;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.obj = new C4539j(null, this.f30001e.m31932e().m31973a());
                messageObtainMessage.what = i10;
                this.f30002f.sendMessage(messageObtainMessage);
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "asyncGetCommentsData: --> json data existed");
            }
            return true;
        }
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "asyncGetCommentsData: isGettingComments --> " + this.f30006j);
        }
        if (this.f30006j) {
            return true;
        }
        this.f30006j = true;
        new c(str, str2, str3, str4, str5).m31809a(this.f30002f, i10);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m31765b() {
        String str;
        String str2 = "" + this.f30001e.m31946k();
        String str3 = "" + this.f30001e.m31940h();
        if (this.f30001e.m31906V()) {
            str = "0";
        } else {
            str = "" + this.f30001e.m31958q();
        }
        return m31723a(str, this.f30001e.m31891G(), this.f30001e.m31952n(), str2, str3, 3, false);
    }

    /* JADX INFO: renamed from: b */
    public void m31764b(boolean z10) {
        if (z10) {
            this.f30003g = 1;
        } else {
            this.f30003g = 2;
        }
    }

    /* JADX INFO: renamed from: b */
    public View m31763b(int i10) {
        if (!(this.f30000d instanceof InterfaceC6489b) || m31773f() == null) {
            return null;
        }
        return ((InterfaceC6489b) this.f30000d).mo31839a(m31773f(), i10);
    }

    /* JADX INFO: renamed from: b */
    private boolean m31729b(e eVar) {
        try {
            Bundle bundle = new Bundle();
            m31714a(bundle);
            bundle.putBoolean("onRoute", this.f29999c.m31876o());
            int i10 = this.f29999c.f30064k;
            int i11 = 3;
            if (i10 != 2) {
                i11 = i10 != 3 ? 2 : 1;
            }
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_EventDetails", "getCommonPanelDataFromEngine getRouteInfoInUniform: " + bundle);
            }
            BNRouteGuider.getInstance().getRouteInfoInUniform(30, i11, bundle);
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_EventDetails", "getCommonPanelDataFromEngine bundle: " + bundle);
            }
            m31731c(bundle);
            if (eVar != null) {
                eVar.m31799a(bundle);
            }
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("UgcModule", "getCommonPanelDataFromEngine yellowId" + this.f29999c.f30068o + " " + th2.getMessage());
            }
            if (eVar == null) {
                return false;
            }
            eVar.m31798a();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m31724a(JSONObject jSONObject, boolean z10) {
        if (jSONObject == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (!enumC7268i.m38117c()) {
                return false;
            }
            enumC7268i.m38116c("UgcModule_EventDetails", "parseGetCommentsJSON: data == null");
            return false;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38123e()) {
            enumC7268i2.m38128g("UgcModule_EventDetails", "parseGetCommentsJSON: data --> " + jSONObject);
        }
        boolean zM31920a = this.f30001e.m31920a(jSONObject, z10);
        C6495e c6495e = this.f30001e.f30108Q;
        if (c6495e != null) {
            this.f30007k = c6495e.f30167d;
        }
        return zM31920a;
    }

    /* JADX INFO: renamed from: a */
    public void m31753a(int i10) {
        C6491a c6491a = this.f29999c;
        C6485d.m31813a(c6491a.f30054a, i10, c6491a.f30055b, "" + C6613d.m33252b(this.f29999c.f30060g), this.f30002f, 2, m31706Q());
    }

    /* JADX INFO: renamed from: a */
    public void m31756a(C6495e.a aVar) {
        C6485d.m31815a(aVar.f30182i + "", aVar.f30184k + "", "" + C6613d.m33252b(this.f29999c.f30060g), this.f30002f, 7, m31706Q());
    }

    /* JADX INFO: renamed from: a */
    public void m31754a(int i10, int i11, Intent intent) {
        InterfaceC6490c interfaceC6490c = this.f30000d;
        if (interfaceC6490c != null) {
            interfaceC6490c.onActivityResult(i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: a */
    private Bundle m31712a(String str, int i10, int i11, String str2) {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("event_id", str);
        }
        bundle.putInt(MapItem.KEY_JAM_INDEX, i10);
        bundle.putInt("jamVersion", i11);
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("routeMD5", str2);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public void m31760a(boolean z10) {
        this.f30009m = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m31758a(TwoStateScrollView.DragState dragState) {
        this.f29997a = dragState;
    }

    /* JADX INFO: renamed from: a */
    public void m31759a(String str, Bundle bundle, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "BNRCEventDetailsViewController setBaseDataBundle bundle: " + bundle);
        }
        this.f29999c.m31861a(str, bundle, str2);
        if (this.f29999c.m31878q()) {
            m31740e(bundle);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX INFO: renamed from: a */
    private void m31714a(Bundle bundle) {
        int i10;
        if (bundle == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_EventDetails", "addCommonParamsGetDataEngine bundle == null");
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(this.f29999c.f30054a)) {
            bundle.putString("eventId", this.f29999c.f30054a);
        }
        int i11 = this.f29999c.f30060g;
        int i12 = 0;
        if (i11 == 1) {
            i10 = 1;
        } else if (i11 != 2) {
            i10 = 3;
            if (i11 != 3 && i11 != 6) {
                if (i11 != 7) {
                    i10 = 0;
                } else {
                    i10 = 1;
                }
            }
        } else {
            i10 = 2;
        }
        bundle.putInt("sceneType", i10);
        if (!TextUtils.isEmpty(this.f29999c.f30058e)) {
            bundle.putString("routeMd5", this.f29999c.f30058e);
        }
        int i13 = this.f29999c.f30059f;
        if (i13 == 4) {
            i12 = 1;
        } else if (i13 == 13) {
            i12 = 2;
        }
        bundle.putInt("triggerSource", i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX INFO: renamed from: d */
    public void m31737d(Message message) {
        boolean z10;
        InterfaceC6490c interfaceC6490c;
        EnumC7268i enumC7268i;
        InterfaceC6490c interfaceC6490c2 = this.f30000d;
        if (interfaceC6490c2 instanceof InterfaceC6489b) {
            ((InterfaceC6489b) interfaceC6490c2).mo31844h();
        }
        if (message.arg1 == 0) {
            try {
                JSONObject jSONObject = (JSONObject) ((C4539j) message.obj).f21758b;
                if (jSONObject.getInt("errno") == 0) {
                    if (m31724a(jSONObject.getJSONObject("data"), true)) {
                        if (this.f30001e.m31932e() != null) {
                            this.f30001e.m31932e().m31974a(jSONObject);
                        }
                        InterfaceC6490c interfaceC6490c3 = this.f30000d;
                        if (interfaceC6490c3 instanceof InterfaceC6489b) {
                            interfaceC6490c3.mo31845a(4, null, true);
                            ((InterfaceC6489b) this.f30000d).mo31840a();
                        }
                        z10 = true;
                    } else {
                        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                        if (enumC7268i2.m38120d()) {
                            enumC7268i2.m38122e("UgcModule_EventDetails", "MSG_BN_RC_COMMENTS: -->> error 330");
                        }
                    }
                    if (!z10) {
                        enumC7268i = EnumC7268i.UGC;
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("UgcModule_EventDetails", "BNRCEventDetailsViewController handlerRefreshComments failed");
                        }
                    }
                    if (!z10 && (interfaceC6490c = this.f30000d) != null) {
                        interfaceC6490c.mo31845a(4, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_load_failed), false);
                    }
                    this.f30006j = false;
                    m31766c(true);
                }
                String string = jSONObject.getString("errmsg");
                EnumC7268i enumC7268i3 = EnumC7268i.UGC;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e("UgcModule_EventDetails", "MSG_BN_RC_COMMENTS: -->> error 337, errMsg:" + string);
                }
            } catch (Exception unused) {
                EnumC7268i enumC7268i4 = EnumC7268i.UGC;
                if (enumC7268i4.m38117c()) {
                    enumC7268i4.m38116c("UgcModule_EventDetails", "MSG_BN_RC_COMMENTS: -->> error 344");
                }
            }
        } else {
            EnumC7268i enumC7268i5 = EnumC7268i.UGC;
            if (enumC7268i5.m38117c()) {
                enumC7268i5.m38116c("UgcModule_EventDetails", "MSG_BN_RC_COMMENTS: -->> network (" + message.arg1 + ")");
            }
        }
        z10 = false;
        if (!z10) {
            enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetails", "BNRCEventDetailsViewController handlerRefreshComments failed");
            }
        }
        if (!z10) {
            interfaceC6490c.mo31845a(4, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_load_failed), false);
        }
        this.f30006j = false;
        m31766c(true);
    }

    /* JADX INFO: renamed from: a */
    private boolean m31721a(e eVar) {
        try {
            Bundle bundle = new Bundle();
            m31714a(bundle);
            bundle.putInt("roadNo", this.f29999c.f30069p);
            bundle.putInt("yellowId", this.f29999c.f30068o);
            int i10 = this.f29999c.f30064k;
            int i11 = 3;
            if (i10 != 2) {
                i11 = i10 != 3 ? 2 : 1;
            }
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_EventDetails", "getClickYellowDataFromEngine getRouteInfoInUniform: " + bundle);
            }
            BNRouteGuider.getInstance().getRouteInfoInUniform(31, i11, bundle);
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_EventDetails", "getClickYellowDataFromEngine bundle: " + bundle);
            }
            if (bundle.getInt("parseDataType") == 1) {
                m31731c(bundle);
            } else {
                m31736d(bundle);
            }
            if (eVar != null) {
                eVar.m31799a(bundle);
            }
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("UgcModule", "getClickYellowDataFromEngine yellowId" + this.f29999c.f30068o + " " + th2.getMessage());
            }
            if (eVar == null) {
                return false;
            }
            eVar.m31798a();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m31762a(double d10, double d11, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_EventDetails", "onClickInterdictReportOpen(), poiX = " + d10 + " poiY = " + d11 + " iconId = " + i10);
        }
        Bundle bundle = new Bundle();
        String strM38534b = C7326b.m38528d().m38534b("BlockUploadOpen");
        if (!strM38534b.endsWith(WatchConstant.FAT_FS_ROOT)) {
            strM38534b = strM38534b.concat("/?");
        } else if (!strM38534b.contains("?")) {
            strM38534b = strM38534b.concat("?");
        }
        String strConcat = strM38534b.concat(String.format("business_trigger=18&parent_type=16&point=%s,%s&sub_type=%s", Integer.valueOf((int) d10), Integer.valueOf((int) d11), Integer.valueOf(i10)));
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "onClickInterdictReportOpen url:".concat(strConcat));
        }
        bundle.putString("url", strConcat);
        bundle.putBoolean("isProNavi", this.f29999c.m31874m());
        return C4666b.m21050e(bundle);
    }

    /* JADX INFO: renamed from: d */
    private void m31739d(boolean z10) {
        InterfaceC6490c interfaceC6490c = this.f30000d;
        if (interfaceC6490c instanceof InterfaceC6489b) {
            ((InterfaceC6489b) interfaceC6490c).mo31843c(z10);
        }
    }

    /* JADX INFO: renamed from: d */
    public Activity m31769d() {
        if (m31773f() instanceof Activity) {
            return (Activity) this.f29998b.get();
        }
        g gVar = this.f30004h;
        if (gVar != null) {
            return gVar.mo31502a();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m31770d(int i10) {
        C6496f c6496f;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            StringBuilder sb2 = new StringBuilder("hideTrafficLightPanel lightId: ");
            sb2.append(i10);
            sb2.append(", mPanelType: ");
            sb2.append(this.f29999c.f30064k);
            sb2.append(", ");
            C6496f c6496f2 = this.f30015s;
            sb2.append(c6496f2 != null ? c6496f2.toString() : "null");
            enumC7268i.m38128g("UgcModule_EventDetails", sb2.toString());
        }
        if (this.f29999c.f30064k == 4 && (c6496f = this.f30015s) != null && c6496f.m32000a(i10)) {
            m31793y();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m31720a(C6491a c6491a, boolean z10, int i10) {
        if (c6491a == null) {
            return;
        }
        C7411b.m39083r().m39087a("e.1.b.2", c6491a.f30054a, z10 ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON, i10 + "");
    }
}
