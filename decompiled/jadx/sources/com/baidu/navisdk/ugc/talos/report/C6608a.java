package com.baidu.navisdk.ugc.talos.report;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.modelfactory.AbstractC4922a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.ugc.InterfaceC6512f;
import com.baidu.navisdk.ugc.https.C6520e;
import com.baidu.navisdk.ugc.https.InterfaceC6515c;
import com.baidu.navisdk.ugc.replenishdetails.C6553f;
import com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a;
import com.baidu.navisdk.ugc.utils.C6612c;
import com.baidu.navisdk.ugc.utils.C6618i;
import com.baidu.navisdk.ugc.utils.C6622m;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p057b.C3582i;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import org.json.JSONObject;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.talos.report.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6608a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f31277a = C20228j.m95603a(f.f31287a);

    /* JADX INFO: renamed from: b */
    private Handler f31278b;

    /* JADX INFO: renamed from: c */
    private String f31279c;

    /* JADX INFO: renamed from: d */
    private a f31280d;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.talos.report.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo31073a(String str);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.talos.report.a$c */
    public static final class c implements InterfaceC6512f.a {
        public c() {
        }

        @Override // com.baidu.navisdk.ugc.InterfaceC6512f.a
        /* JADX INFO: renamed from: a */
        public void mo32352a(String str, Bitmap bitmap) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNUgcReportTalos", "getScreenShot bitmapPath:  " + str);
            }
            C6608a.this.f31279c = str;
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.talos.report.a$d */
    public static final class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            a aVar;
            message.getClass();
            if (message.what == 1003 && message.arg1 == 0) {
                AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("PoiSearchModel");
                if (abstractC4922aM22466a == null) {
                    C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.PoiSearchModel");
                    return;
                }
                C4918x c4918xM22471b = ((C4926e) abstractC4922aM22466a).m22471b();
                if (c4918xM22471b == null || (str = c4918xM22471b.f23487g) == null) {
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    str = null;
                }
                if (str == null || (aVar = C6608a.this.f31280d) == null) {
                    return;
                }
                aVar.mo31073a(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.talos.report.a$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C6612c> {

        /* JADX INFO: renamed from: a */
        public static final f f31287a = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C6612c invoke() {
            return new C6612c();
        }
    }

    static {
        new b(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m33222b(C6608a c6608a, String str) {
        c6608a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNUgcReportTalos", "getScreenShot filePath:  " + str);
        }
        c6608a.f31279c = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m33223c() {
        this.f31280d = null;
        Handler handler = this.f31278b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: d */
    private final C6612c m33225d() {
        return (C6612c) this.f31277a.getValue();
    }

    /* JADX INFO: renamed from: e */
    private final void m33226e() {
        if (this.f31278b == null) {
            this.f31278b = new d(Looper.getMainLooper());
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m33227a(boolean z10, a aVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNUgcReportTalos", "getCurrentLocationPoint: " + z10 + ", " + aVar);
        }
        this.f31280d = aVar;
        C4906l c4906lM33281c = C6618i.f31303a.m33281c();
        String string = "";
        if (c4906lM33281c != null) {
            GeoPoint geoPointM22382c = c4906lM33281c.m22382c();
            Bundle bundleM38260b = C7286r.m38260b(c4906lM33281c.f23359b, c4906lM33281c.f23358a);
            if (bundleM38260b != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(bundleM38260b.getInt("MCx"));
                sb2.append(',');
                sb2.append(bundleM38260b.getInt("MCy"));
                string = sb2.toString();
            }
            if (z10 && geoPointM22382c != null) {
                m33226e();
                C5412c.m26021a(geoPointM22382c, (C4665a.m20958c().m20959a() == null || C7259d0.m38033a(C4665a.m20958c().m20959a())) ? 1 : 0, 3000, this.f31278b);
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.talos.report.a$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m33231b() {
        m33225d().m33248a();
        m33228a();
        m33223c();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.talos.report.a$e */
    public static final class e extends AbstractC6576a {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C6608a f31283c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f31284d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ int f31285e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ String f31286f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i10, C6608a c6608a, boolean z10, int i11, String str) {
            super(i10);
            this.f31283c = c6608a;
            this.f31284d = z10;
            this.f31285e = i11;
            this.f31286f = str;
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a, com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31797a(JSONObject jSONObject) {
            super.mo31797a(jSONObject);
            if (jSONObject != null) {
                C6622m.f31316a.m33294a(jSONObject);
            }
            if (this.f31284d) {
                C6553f.m32663s().m32665a(this.f31285e, jSONObject, this.f31286f, 2);
            }
            this.f31283c.m33228a();
            this.f31283c.m33223c();
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNUgcReportTalos", "onUgcInfoReportUpLoadSuccess: " + jSONObject);
            }
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a, com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31796a(String str) {
            super.mo31796a(str);
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNUgcReportTalos", "onUgcInfoReportUpLoadFail: " + str);
            }
            this.f31283c.m33228a();
            this.f31283c.m33223c();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m33230a(int i10, ArrayList<View> arrayList) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNUgcReportTalos", "getScreenShot: " + i10);
        }
        m33228a();
        if (arrayList != null && !arrayList.isEmpty()) {
            C6618i.f31303a.m33279a(arrayList, 1, new c());
        } else {
            m33225d().m33250a(i10, new C6612c.c() { // from class: com.baidu.navisdk.ugc.talos.report.b
                @Override // com.baidu.navisdk.ugc.utils.C6612c.c
                /* JADX INFO: renamed from: a */
                public final void mo33025a(String str) {
                    C6608a.m33222b(this.f31288a, str);
                }
            }, 2000L);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m33228a() {
        String str = this.f31279c;
        if (str != null) {
            try {
                C7294v.m38312a(str);
            } catch (Throwable th2) {
                th2.printStackTrace();
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
        }
        this.f31279c = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m33229a(int i10, String str, String str2, boolean z10, int i11) {
        HashMap map;
        str.getClass();
        str2.getClass();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNUgcReportTalos", "postToServer: " + i10 + ", " + str + ", " + str2 + ", " + z10 + ", " + str + ", " + this.f31279c);
        }
        String str3 = this.f31279c;
        if (str3 == null || str3.length() == 0) {
            map = null;
        } else {
            map = new HashMap();
            try {
                map.put("screenshot_pic", new File(this.f31279c));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        C6520e.m32399a(m33218a(str), (HashMap<String, File>) map, true, z10, i11, (InterfaceC6515c) new e(i11, this, z10, i10, str));
    }

    /* JADX INFO: renamed from: a */
    private final HashMap<String, String> m33218a(String str) {
        HashMap<String, String> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.getClass();
            String strOptString = jSONObject.optString(next, "");
            strOptString.getClass();
            map.put(next, strOptString);
        }
        return map;
    }
}
