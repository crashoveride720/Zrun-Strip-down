package com.baidu.navisdk.ugc.https;

import android.os.Bundle;
import android.text.TextUtils;
import com.artillery.wechat.model.ResultKt;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.ugc.C5359a;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.ugc.eventdetails.model.C6493c;
import com.baidu.navisdk.ugc.eventdetails.model.C6495e;
import com.baidu.navisdk.ugc.quickinput.tags.C6543b;
import com.baidu.navisdk.ugc.replenishdetails.C6553f;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.utils.C6613d;
import com.baidu.navisdk.ugc.utils.C6622m;
import com.baidu.navisdk.ugc.video.C6629d;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.C7332f;
import com.baidu.navisdk.util.http.center.EnumC7341o;
import com.baidu.navisdk.util.http.center.EnumC7342p;
import com.baidu.navisdk.util.http.center.InterfaceC7340n;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11869f;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e */
/* JADX INFO: loaded from: classes2.dex */
public class C6520e {

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$f */
    public class f implements C6629d.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6515c f30618a;

        public f(InterfaceC6515c interfaceC6515c, C6569a c6569a, int i10, String str, int i11, int i12) {
            this.f30618a = interfaceC6515c;
        }

        @Override // com.baidu.navisdk.ugc.video.C6629d.b
        /* JADX INFO: renamed from: a */
        public void mo32413a(int i10) {
            EnumC7268i.UGC.m38122e("UgcModule", "onVideoUploadFailed");
            InterfaceC6515c interfaceC6515c = this.f30618a;
            if (interfaceC6515c != null) {
                interfaceC6515c.mo31796a(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$h */
    public class h implements C6629d.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6515c f30624a;

        public h(InterfaceC6515c interfaceC6515c, C6493c c6493c, int i10, String str, int i11) {
            this.f30624a = interfaceC6515c;
        }

        @Override // com.baidu.navisdk.ugc.video.C6629d.b
        /* JADX INFO: renamed from: a */
        public void mo32413a(int i10) {
            EnumC7268i.UGC.m38122e("UgcModule", "onVideoUploadFailed");
            InterfaceC6515c interfaceC6515c = this.f30624a;
            if (interfaceC6515c != null) {
                interfaceC6515c.mo31796a(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_detail_post_comment_fail));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$m */
    public interface m {
        /* JADX INFO: renamed from: a */
        void mo31074a(int i10);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m32401a(C6569a c6569a, InterfaceC6515c interfaceC6515c, int i10, String str, int i11, int i12) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "ugcReport(), infoPackage = " + c6569a + " reportFrom = " + i10 + " eventId = " + str + " eventPass = " + i11 + " vehicle = " + i12);
        }
        if (enumC7268i.m38120d()) {
            c6569a.m32835b("upload2");
        }
        C6569a c6569aM32822c = C6569a.m32822c(c6569a);
        if (c6569aM32822c == null) {
            enumC7268i.m38122e("UgcModule", "post ugc report new format ugcPackage == null");
            if (interfaceC6515c != null) {
                interfaceC6515c.mo31796a(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail));
            }
            return false;
        }
        if (enumC7268i.m38120d()) {
            c6569aM32822c.m32835b("upload3");
        }
        C6521f c6521fM32417b = C6521f.m32417b(false);
        m32396a(c6569aM32822c);
        c6521fM32417b.m32439e(c6569aM32822c.f30935a);
        c6521fM32417b.m32424C(c6569aM32822c.f30937b);
        c6521fM32417b.m32461r(c6569aM32822c.f30939c);
        c6521fM32417b.m32426a(c6569aM32822c.f30941d);
        c6521fM32417b.m32430b(i12);
        int iM25691a = C5359a.m25691a(c6569aM32822c.f30942e);
        c6521fM32417b.m32458o(C6516d.m32355a(iM25691a));
        c6521fM32417b.m32467x(C6516d.m32355a(c6569aM32822c.f30943f));
        c6521fM32417b.m32448i(c6569aM32822c.f30944g);
        c6521fM32417b.m32427a(c6569aM32822c.f30945h);
        c6521fM32417b.m32459p(c6569aM32822c.f30947j);
        c6521fM32417b.m32462s(c6569aM32822c.f30948k);
        c6521fM32417b.m32441f(c6569aM32822c.f30949l);
        c6521fM32417b.m32431b(c6569aM32822c.f30950m);
        c6521fM32417b.m32457n(c6569aM32822c.f30956s);
        c6521fM32417b.m32463t(c6569aM32822c.f30957t);
        c6521fM32417b.m32456m(c6569aM32822c.f30958u);
        c6521fM32417b.m32444g(c6569aM32822c.f30960w);
        c6521fM32417b.m32442f(c6569aM32822c.f30959v);
        c6521fM32417b.m32446h(c6569aM32822c.f30962y);
        c6521fM32417b.m32422A(c6569aM32822c.f30961x);
        c6521fM32417b.m32469z(c6569aM32822c.f30911C);
        c6521fM32417b.m32423B(c6569aM32822c.f30910B);
        c6521fM32417b.m32443g(c6569aM32822c.f30913E);
        c6521fM32417b.m32433c(c6569aM32822c.f30915G);
        c6521fM32417b.m32451k(c6569aM32822c.f30917I);
        c6521fM32417b.m32466w(c6569aM32822c.f30918J);
        c6521fM32417b.m32465v(c6569aM32822c.f30920L);
        c6521fM32417b.m32437d(c6569aM32822c.f30919K);
        c6521fM32417b.m32434c(c6569aM32822c.f30921M);
        c6521fM32417b.m32445h(c6569aM32822c.f30922N);
        c6521fM32417b.m32453l(c6569aM32822c.f30923O);
        c6521fM32417b.m32450j(c6569aM32822c.f30924P);
        c6521fM32417b.m32454l(c6569aM32822c.f30925Q);
        c6521fM32417b.m32468y(c6569aM32822c.f30927S);
        c6521fM32417b.m32464u(c6569aM32822c.f30928T);
        c6521fM32417b.m32455m(c6569aM32822c.f30938b0);
        c6521fM32417b.m32436d(i11);
        c6521fM32417b.m32440e(str);
        c6521fM32417b.m32425D(c6569aM32822c.m32838d());
        c6521fM32417b.m32452k(c6569aM32822c.f30930V);
        c6521fM32417b.m32447i(c6569aM32822c.f30940c0);
        C6521f.a aVarM32470b = C6521f.a.m32470b();
        aVarM32470b.m32475b(c6569aM32822c.f30912D);
        aVarM32470b.m32472a(c6569aM32822c.f30946i);
        aVarM32470b.m32476c(c6569aM32822c.f30951n);
        aVarM32470b.m32473a(c6569aM32822c.m32837c(), c6521fM32417b);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "ugc report: " + c6521fM32417b.m32438d());
        }
        if (i12 == 3 && ((i10 == 2 || i10 == 7) && C5359a.m25692b(c6569a.f30942e))) {
            C7411b.m39083r().m39087a("e.1.9", i10 == 2 ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1", String.valueOf(iM25691a), "");
        }
        m32408b(c6569aM32822c);
        m32398a(c6521fM32417b.m32435c(), aVarM32470b.m32474a(), new g(interfaceC6515c, i11, str, c6569a, i10));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static void m32406b(C6493c c6493c, int i10, String str, InterfaceC6515c interfaceC6515c, int i11) {
        if (c6493c == null) {
            EnumC7268i.UGC.m38122e("UgcModule", "post details comments model == null");
            if (interfaceC6515c != null) {
                interfaceC6515c.mo31796a(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_detail_post_comment_fail));
                return;
            }
            return;
        }
        if (!c6493c.m31905U()) {
            m32393a(c6493c, i10, str, interfaceC6515c, i11);
            return;
        }
        C6629d c6629d = new C6629d();
        c6629d.m33326a(new h(interfaceC6515c, c6493c, i10, str, i11));
        c6629d.m33325a(c6493c.f30107P);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$l */
    public static abstract class l implements InterfaceC6515c {
        private l() {
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo32414a(int i10, String str);

        @Override // com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31796a(String str) {
        }

        public /* synthetic */ l(e eVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$b */
    public class b implements InterfaceC7340n {
        @Override // com.baidu.navisdk.util.http.center.InterfaceC7340n
        /* JADX INFO: renamed from: a */
        public String mo32411a(String str) {
            return JNITrajectoryControl.sInstance.getUrlParamsSign(str);
        }

        @Override // com.baidu.navisdk.util.http.center.InterfaceC7340n
        /* JADX INFO: renamed from: b */
        public String mo32412b() {
            return HttpConstants.SIGN;
        }

        @Override // com.baidu.navisdk.util.http.center.InterfaceC7340n
        /* JADX INFO: renamed from: a */
        public EnumC7341o mo32410a() {
            return EnumC7341o.UGC_REPORT;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$d */
    public class d implements InterfaceC7340n {
        @Override // com.baidu.navisdk.util.http.center.InterfaceC7340n
        /* JADX INFO: renamed from: a */
        public String mo32411a(String str) {
            return JNITrajectoryControl.sInstance.getUrlParamsSign(str);
        }

        @Override // com.baidu.navisdk.util.http.center.InterfaceC7340n
        /* JADX INFO: renamed from: b */
        public String mo32412b() {
            return HttpConstants.SIGN;
        }

        @Override // com.baidu.navisdk.util.http.center.InterfaceC7340n
        /* JADX INFO: renamed from: a */
        public EnumC7341o mo32410a() {
            return EnumC7341o.UGC_REPORTED_COUNT;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$k */
    public class k implements InterfaceC7340n {
        @Override // com.baidu.navisdk.util.http.center.InterfaceC7340n
        /* JADX INFO: renamed from: a */
        public String mo32411a(String str) {
            return JNITrajectoryControl.sInstance.getUrlParamsSign(str);
        }

        @Override // com.baidu.navisdk.util.http.center.InterfaceC7340n
        /* JADX INFO: renamed from: b */
        public String mo32412b() {
            return HttpConstants.SIGN;
        }

        @Override // com.baidu.navisdk.util.http.center.InterfaceC7340n
        /* JADX INFO: renamed from: a */
        public EnumC7341o mo32410a() {
            return EnumC7341o.UGC_REPORT;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$i */
    public class i extends l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6515c f30625a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC6515c interfaceC6515c) {
            super(null);
            this.f30625a = interfaceC6515c;
        }

        @Override // com.baidu.navisdk.ugc.https.C6520e.l
        /* JADX INFO: renamed from: a */
        public void mo32414a(int i10, String str) {
            InterfaceC6515c interfaceC6515c = this.f30625a;
            if (interfaceC6515c != null) {
                if (i10 == 422) {
                    interfaceC6515c.mo31796a(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail_badwet));
                } else {
                    interfaceC6515c.mo31796a(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_detail_post_comment_fail));
                }
            }
        }

        @Override // com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31797a(JSONObject jSONObject) {
            InterfaceC6515c interfaceC6515c = this.f30625a;
            if (interfaceC6515c != null) {
                interfaceC6515c.mo31797a(jSONObject);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$g */
    public class g extends l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6515c f30619a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f30620b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f30621c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C6569a f30622d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ int f30623e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC6515c interfaceC6515c, int i10, String str, C6569a c6569a, int i11) {
            super(null);
            this.f30619a = interfaceC6515c;
            this.f30620b = i10;
            this.f30621c = str;
            this.f30622d = c6569a;
            this.f30623e = i11;
        }

        @Override // com.baidu.navisdk.ugc.https.C6520e.l
        /* JADX INFO: renamed from: a */
        public void mo32414a(int i10, String str) {
            String string;
            InterfaceC6515c interfaceC6515c = this.f30619a;
            if (interfaceC6515c != null) {
                if (i10 == 422) {
                    interfaceC6515c.mo31796a(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail_badwet));
                    return;
                }
                if (i10 == 20001 && this.f30620b == 0) {
                    C6553f.m32663s().m32672b(this.f30621c);
                    string = JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_event_offline_hint);
                } else {
                    string = JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail);
                }
                this.f30619a.mo31796a(string);
            }
        }

        @Override // com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31797a(JSONObject jSONObject) {
            C6553f.m32663s().m32669a(jSONObject, this.f30622d, this.f30623e);
            if (this.f30623e == 2) {
                C6622m.f31316a.m33294a(jSONObject);
            }
            InterfaceC6515c interfaceC6515c = this.f30619a;
            if (interfaceC6515c != null) {
                interfaceC6515c.mo31797a(jSONObject);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m32407b(C6521f c6521f) {
        Bundle bundle = new Bundle();
        BNRoutePlaner.getInstance().m20357d(bundle);
        String string = bundle.getString(C11869f.f67403aC);
        String string2 = bundle.getString("mrsl");
        c6521f.m32463t(string);
        c6521f.m32456m(string2);
    }

    /* JADX INFO: renamed from: b */
    private static void m32408b(C6569a c6569a) {
        String str;
        if (c6569a == null) {
            return;
        }
        boolean zM32405a = m32405a(c6569a.f30939c);
        boolean zM32405a2 = m32405a(c6569a.f30937b);
        if (zM32405a || zM32405a2) {
            if (zM32405a && zM32405a2) {
                str = "3";
            } else {
                str = zM32405a ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
            }
            C7411b.m39083r().m39087a("e.1.b.1", String.valueOf(c6569a.f30941d), ResultKt.QUERY_DEVICE_TYPE, str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$j */
    public class j extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ l f30626a;

        public j(l lVar) {
            this.f30626a = lVar;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_UgcReport", "ugc report on success: " + str);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                int i11 = jSONObject.getInt("errno");
                if (i11 != 0) {
                    l lVar = this.f30626a;
                    if (lVar != null) {
                        lVar.mo32414a(i11, null);
                        return;
                    }
                    return;
                }
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                l lVar2 = this.f30626a;
                if (lVar2 != null) {
                    if (jSONObject2 == null) {
                        lVar2.mo32414a(10001, null);
                    } else {
                        lVar2.mo31797a(jSONObject2);
                    }
                }
            } catch (Throwable th2) {
                EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                if (enumC7268i2.m38117c()) {
                    enumC7268i2.m38116c("UgcModule_UgcReport", "onSuccess throwable:" + str + ", " + th2.getMessage());
                }
                l lVar3 = this.f30626a;
                if (lVar3 != null) {
                    lVar3.mo32414a(10001, null);
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_UgcReport", "ugc report on Failure status code: " + i10 + "; response:" + str);
            }
            l lVar = this.f30626a;
            if (lVar != null) {
                lVar.mo32414a(422, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$c */
    public class c extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ m f30615a;

        public c(m mVar) {
            this.f30615a = mVar;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_UgcReport", "requestUserReportedCount on success: " + str);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("errno") != 0) {
                    m mVar = this.f30615a;
                    if (mVar != null) {
                        mVar.mo31074a(-1);
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                m mVar2 = this.f30615a;
                if (mVar2 != null) {
                    if (jSONObjectOptJSONObject == null) {
                        mVar2.mo31074a(-1);
                    } else {
                        mVar2.mo31074a(jSONObjectOptJSONObject.optInt("count"));
                    }
                }
            } catch (Throwable th2) {
                EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                if (enumC7268i2.m38117c()) {
                    enumC7268i2.m38116c("UgcModule_UgcReport", "requestUserReportedCount onSuccess throwable:" + str + ", " + th2.getMessage());
                }
                m mVar3 = this.f30615a;
                if (mVar3 != null) {
                    mVar3.mo31074a(-1);
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_UgcReport", "requestUserReportedCount on Failure status code: " + i10 + "; response:" + str);
            }
            m mVar = this.f30615a;
            if (mVar != null) {
                mVar.mo31074a(-1);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$a */
    public class a extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6515c f30614a;

        public a(InterfaceC6515c interfaceC6515c) {
            this.f30614a = interfaceC6515c;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_UgcReport", "postReportedByTalos on success: " + str);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("errno");
                if (iOptInt != 0) {
                    InterfaceC6515c interfaceC6515c = this.f30614a;
                    if (interfaceC6515c != null) {
                        interfaceC6515c.mo31796a(m32409a(iOptInt));
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                InterfaceC6515c interfaceC6515c2 = this.f30614a;
                if (interfaceC6515c2 != null) {
                    if (jSONObjectOptJSONObject == null) {
                        interfaceC6515c2.mo31796a(m32409a(10001));
                    } else {
                        interfaceC6515c2.mo31797a(jSONObjectOptJSONObject);
                    }
                }
            } catch (Throwable th2) {
                EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                if (enumC7268i2.m38117c()) {
                    enumC7268i2.m38116c("UgcModule_UgcReport", "onSuccess throwable:" + str + ", " + th2.getMessage());
                }
                InterfaceC6515c interfaceC6515c3 = this.f30614a;
                if (interfaceC6515c3 != null) {
                    interfaceC6515c3.mo31796a(m32409a(10001));
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_UgcReport", "postReportedByTalos on Failure status code: " + i10 + "; response:" + str);
            }
            InterfaceC6515c interfaceC6515c = this.f30614a;
            if (interfaceC6515c != null) {
                interfaceC6515c.mo31796a(m32409a(422));
            }
        }

        /* JADX INFO: renamed from: a */
        private String m32409a(int i10) {
            if (i10 == 422) {
                return JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail_badwet);
            }
            if (i10 == 20001) {
                return JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_event_offline_hint);
            }
            return JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.e$e */
    public class e extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6514b f30616a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f30617b;

        public e(InterfaceC6514b interfaceC6514b, String str) {
            this.f30616a = interfaceC6514b;
            this.f30617b = str;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_UgcReport", "asyncQueryEventIsOffline ugc report on success: " + jSONObject);
                }
                if (jSONObject.getInt("errno") != 0) {
                    InterfaceC6514b interfaceC6514b = this.f30616a;
                    if (interfaceC6514b != null) {
                        interfaceC6514b.mo32348a(this.f30617b, true);
                    }
                    if (enumC7268i.m38120d()) {
                        TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), jSONObject.toString());
                        return;
                    }
                    return;
                }
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                boolean zOptBoolean = jSONObject2.optBoolean("online");
                String strOptString = jSONObject2.optString("event_id");
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = this.f30617b;
                }
                InterfaceC6514b interfaceC6514b2 = this.f30616a;
                if (interfaceC6514b2 != null) {
                    interfaceC6514b2.mo32348a(strOptString, !zOptBoolean);
                }
            } catch (Throwable unused) {
                InterfaceC6514b interfaceC6514b3 = this.f30616a;
                if (interfaceC6514b3 != null) {
                    interfaceC6514b3.mo32348a(this.f30617b, false);
                }
                if (EnumC7268i.UGC.m38120d()) {
                    TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), i10 + SystemInfoUtil.COMMA + str);
                }
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_UgcReport", "asyncQueryEventIsOffline report on Failure status code: " + i10 + "; response:" + str);
            }
            InterfaceC6514b interfaceC6514b = this.f30616a;
            if (interfaceC6514b != null) {
                interfaceC6514b.mo32348a(this.f30617b, true);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m32400a(C6569a c6569a, InterfaceC6515c interfaceC6515c, int i10, String str) {
        if (c6569a == null || TextUtils.isEmpty(str)) {
            if (interfaceC6515c == null) {
                return false;
            }
            interfaceC6515c.mo31796a((String) null);
            return false;
        }
        int iM33251a = C6613d.m33251a(i10);
        C6493c c6493c = new C6493c();
        c6493c.m31961r(c6569a.f30937b);
        c6493c.m31945j(c6569a.f30939c);
        c6493c.m31936f(c6569a.f30942e);
        c6493c.m31939g(c6569a.f30945h);
        c6493c.m31943i(c6569a.f30946i);
        c6493c.m31941h(c6569a.f30956s);
        C6495e.b bVar = c6569a.f30929U;
        if (bVar != null) {
            c6493c.m31917a(bVar.f30192a, bVar.f30193b, bVar.f30194c);
        }
        c6493c.m31923b(c6569a.f30913E, c6569a.f30914F);
        c6493c.m31909a(c6569a.f30915G, c6569a.f30916H);
        m32406b(c6493c, iM33251a, str, interfaceC6515c, C5369b.m25766i().mo21370c());
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m32402a(C6569a c6569a, InterfaceC6515c interfaceC6515c, boolean z10, int i10) {
        return m32404a(c6569a, interfaceC6515c, z10, i10, null, -1, C5369b.m25766i().mo21370c());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m32403a(C6569a c6569a, InterfaceC6515c interfaceC6515c, boolean z10, int i10, String str) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_UgcReport", "bs = " + c6569a.f30941d + " ugcSupply = " + c6569a.f30938b0 + " mark = " + c6569a.f30922N + " id = " + c6569a.f30935a + " supply = " + c6569a.f30923O + " subType = " + c6569a.f30943f);
        }
        int iMo21370c = C5369b.m25766i().mo21370c();
        if (!z10) {
            return m32404a(c6569a, interfaceC6515c, z10, i10, str, !TextUtils.isEmpty(str) ? 0 : -1, iMo21370c);
        }
        return m32404a(c6569a, interfaceC6515c, z10, i10, null, -1, iMo21370c);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m32404a(C6569a c6569a, InterfaceC6515c interfaceC6515c, boolean z10, int i10, String str, int i11, int i12) {
        if (c6569a == null) {
            EnumC7268i.UGC.m38122e("UgcModule", "post ugc report infoPackage == null");
            if (interfaceC6515c == null) {
                return false;
            }
            interfaceC6515c.mo31796a(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail));
            return false;
        }
        if (c6569a.m32839e()) {
            C6629d c6629d = new C6629d();
            c6629d.m33326a(new f(interfaceC6515c, c6569a, i10, str, i11, i12));
            c6629d.m33325a(c6569a.f30929U);
            return true;
        }
        return m32401a(c6569a, interfaceC6515c, i10, str, i11, i12);
    }

    /* JADX INFO: renamed from: a */
    public static void m32397a(String str, InterfaceC6514b interfaceC6514b, int i10) {
        if (TextUtils.isEmpty(str)) {
            if (interfaceC6514b != null) {
                interfaceC6514b.mo32348a(str, true);
            }
        } else {
            C6521f c6521fM32421f = C6521f.m32421f();
            c6521fM32421f.m32440e(C6516d.m32356a(str));
            c6521fM32421f.m32426a(C6613d.m33254d(i10));
            C7328b.m38537a().mo18694b(C7326b.m38528d().m38534b("getEventOnlineState"), c6521fM32421f.m32432b(), new e(interfaceC6514b, str), null);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m32393a(C6493c c6493c, int i10, String str, InterfaceC6515c interfaceC6515c, int i11) {
        C6521f c6521fM32417b = C6521f.m32417b(false);
        c6521fM32417b.m32424C(c6493c.m31895K());
        c6521fM32417b.m32461r(c6493c.m31967v() == null ? "" : c6493c.m31967v());
        c6521fM32417b.m32426a(i10);
        c6521fM32417b.m32458o(C6516d.m32355a(c6493c.m31900P()));
        if (!TextUtils.isEmpty(c6493c.m31954o())) {
            c6521fM32417b.m32427a(c6493c.m31954o());
        }
        C6521f.a aVarM32470b = C6521f.a.m32470b();
        if (!TextUtils.isEmpty(c6493c.m31966u())) {
            c6493c.m31915a(c6493c.m31966u());
            aVarM32470b.m32472a(c6493c.m31966u());
        }
        c6521fM32417b.m32457n(c6493c.m31962s());
        if (i10 == 21) {
            m32407b(c6521fM32417b);
            m32395a(c6521fM32417b);
        }
        c6521fM32417b.m32440e(str);
        c6521fM32417b.m32468y(c6493c.m31888D());
        c6521fM32417b.m32425D(c6493c.m31896L());
        c6521fM32417b.m32430b(i11);
        C6543b c6543b = c6493c.f30104M;
        if (c6543b != null) {
            c6521fM32417b.m32443g(c6543b.f30761b);
        }
        C6543b c6543b2 = c6493c.f30105N;
        if (c6543b2 != null) {
            c6521fM32417b.m32433c(c6543b2.f30761b);
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "post event detail comment: " + c6521fM32417b.m32438d());
        }
        m32398a(c6521fM32417b.m32435c(), aVarM32470b.m32474a(), new i(interfaceC6515c));
    }

    /* JADX INFO: renamed from: a */
    private static void m32395a(C6521f c6521f) {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        RoutePlanNode routePlanNodeM22523o = c4927f.m22523o();
        if (routePlanNodeM22523o != null) {
            String strM38263c = C7286r.m38263c(routePlanNodeM22523o.getLongitudeE6() / 100000.0f, routePlanNodeM22523o.getLatitudeE6() / 100000.0f);
            String name = routePlanNodeM22523o.getName();
            String uid = routePlanNodeM22523o.getUID();
            c6521f.m32444g(strM38263c);
            c6521f.m32442f(name);
            c6521f.m32446h(uid);
        }
        RoutePlanNode routePlanNodeM22508g = c4927f.m22508g();
        if (routePlanNodeM22508g != null) {
            String strM38263c2 = C7286r.m38263c(routePlanNodeM22508g.getLongitudeE6() / 100000.0f, routePlanNodeM22508g.getLatitudeE6() / 100000.0f);
            String name2 = routePlanNodeM22508g.getName();
            String uid2 = routePlanNodeM22508g.getUID();
            c6521f.m32422A(strM38263c2);
            c6521f.m32469z(name2);
            c6521f.m32423B(uid2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m32398a(HashMap<String, String> map, C7331e c7331e, l lVar) {
        C7328b.m38537a().mo18693b(new C7332f.a(C7326b.m38528d().m38534b("UGCEventUpload")).m38570b(!c7331e.f35023a).m38564a(EnumC7342p.ENGINE).m38567a(true).m38565a(c7331e.f35024b, c7331e.f35025c).m38566a(c7331e.f35026d).m38571c(map).m38563a(new k()).m38562a(new j(lVar)).m38568a());
    }

    /* JADX INFO: renamed from: a */
    private static void m32396a(C6569a c6569a) {
        if (C5359a.m25692b(c6569a.f30942e)) {
            int i10 = c6569a.f30915G;
            switch (i10) {
                case 3107:
                case 3108:
                case 3109:
                case 3110:
                case 3111:
                case 3112:
                    c6569a.f30942e = i10;
                    c6569a.f30915G = -1;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m32391a(int i10, String str) {
        m32392a(i10, str, "1");
    }

    /* JADX INFO: renamed from: a */
    public static void m32392a(int i10, String str, String str2) {
        C7411b.m39083r().m39087a("e.1.b.1", String.valueOf(C6613d.m33255e(i10)), str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m32405a(String str) {
        return TextUtils.isEmpty(str) || str.contains("-") || str.equals("0,0");
    }

    /* JADX INFO: renamed from: a */
    public static void m32399a(HashMap<String, String> map, HashMap<String, File> map2, boolean z10, boolean z11, int i10, InterfaceC6515c interfaceC6515c) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "postReportedByTalos: " + z11 + SystemInfoUtil.COMMA + i10 + SystemInfoUtil.COMMA + map + ", " + map2);
        }
        C7328b.m38537a().mo18693b(new C7332f.a(C7326b.m38528d().m38534b("UGCEventUpload")).m38570b(!z10).m38564a(EnumC7342p.ENGINE).m38567a(true).m38566a(map2).m38571c(map).m38563a(new b()).m38562a(new a(interfaceC6515c)).m38568a());
    }

    /* JADX INFO: renamed from: a */
    public static void m32394a(m mVar) {
        C7328b.m38537a().mo18691a(new C7332f.a(C7326b.m38528d().m38534b("ugcGetEventCount")).m38569b(C6521f.m32421f().m32428a()).m38564a(EnumC7342p.ENGINE).m38567a(true).m38563a(new d()).m38562a(new c(mVar)).m38568a());
    }
}
