package com.baidu.navisdk.ugc.report.p158ui.innavi.main;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.baidu.entity.p068pb.UgcEventDynamicInfo;
import com.baidu.mapframework.location.LocationChangeListener;
import com.baidu.mapframework.location.LocationManager;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4764l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.module.page.C5201a;
import com.baidu.navisdk.module.ugc.C5359a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.ugc.C6466d;
import com.baidu.navisdk.ugc.InterfaceC6512f;
import com.baidu.navisdk.ugc.eventdetails.control.C6485d;
import com.baidu.navisdk.ugc.https.C6516d;
import com.baidu.navisdk.ugc.https.C6520e;
import com.baidu.navisdk.ugc.https.InterfaceC6515c;
import com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d;
import com.baidu.navisdk.ugc.report.data.datarepository.C6560b;
import com.baidu.navisdk.ugc.report.data.datarepository.C6561c;
import com.baidu.navisdk.ugc.report.data.datarepository.C6563e;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.mayi.C6589b;
import com.baidu.navisdk.ugc.report.p158ui.innavi.sub.C6592c;
import com.baidu.navisdk.ugc.report.p158ui.innavi.sub.C6593d;
import com.baidu.navisdk.ugc.report.p158ui.innavi.verifyevent.C6595b;
import com.baidu.navisdk.ugc.utils.C6610a;
import com.baidu.navisdk.ugc.utils.C6612c;
import com.baidu.navisdk.ugc.utils.C6613d;
import com.baidu.navisdk.ugc.utils.C6614e;
import com.baidu.navisdk.ugc.utils.C6618i;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comjni.tools.ProtobufUtils;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.protobuf.micro.MessageMicro;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.i */
/* JADX INFO: loaded from: classes2.dex */
public class C6585i implements InterfaceC6583g {

    /* JADX INFO: renamed from: B */
    public static C6569a f31050B;

    /* JADX INFO: renamed from: A */
    private int f31051A;

    /* JADX INFO: renamed from: a */
    private InterfaceC6584h f31052a;

    /* JADX INFO: renamed from: b */
    private i f31053b;

    /* JADX INFO: renamed from: c */
    private Handler f31054c;

    /* JADX INFO: renamed from: e */
    private final C6563e f31056e;

    /* JADX INFO: renamed from: f */
    private C6563e f31057f;

    /* JADX INFO: renamed from: g */
    private C6569a f31058g;

    /* JADX INFO: renamed from: h */
    private boolean f31059h;

    /* JADX INFO: renamed from: i */
    private final j f31060i;

    /* JADX INFO: renamed from: j */
    private Handler f31061j;

    /* JADX INFO: renamed from: m */
    private C4918x f31064m;

    /* JADX INFO: renamed from: n */
    private C6592c.f f31065n;

    /* JADX INFO: renamed from: o */
    private int f31066o;

    /* JADX INFO: renamed from: s */
    private int f31070s;

    /* JADX INFO: renamed from: t */
    private C6612c f31071t;

    /* JADX INFO: renamed from: u */
    C6587k f31072u;

    /* JADX INFO: renamed from: v */
    private int f31073v;

    /* JADX INFO: renamed from: w */
    private InterfaceC6551d f31074w;

    /* JADX INFO: renamed from: x */
    private C6595b f31075x;

    /* JADX INFO: renamed from: z */
    private boolean f31077z;

    /* JADX INFO: renamed from: d */
    private int f31055d = 0;

    /* JADX INFO: renamed from: k */
    private boolean f31062k = false;

    /* JADX INFO: renamed from: l */
    private boolean f31063l = false;

    /* JADX INFO: renamed from: p */
    private C6592c f31067p = null;

    /* JADX INFO: renamed from: q */
    private C6589b f31068q = null;

    /* JADX INFO: renamed from: r */
    private String f31069r = null;

    /* JADX INFO: renamed from: y */
    private boolean f31076y = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.i$a */
    public class a implements j {
        public a() {
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i.j
        /* JADX INFO: renamed from: a */
        public void mo33024a(int i10) {
            C6585i.this.f31051A = i10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.i$b */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1003) {
                if (message.arg1 == 0) {
                    C6585i.this.f31064m = ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22471b();
                    if (C6585i.this.f31064m != null && !TextUtils.isEmpty(C6585i.this.f31064m.f23487g) && C6585i.this.f31052a != null && C6585i.this.f31058g != null) {
                        C6585i.this.f31058g.f30956s = C6585i.this.f31064m.f23487g;
                    }
                }
                C6585i.this.f31063l = true;
            } else if (i10 == 2000) {
                C6585i.this.f31062k = true;
                C6585i.this.f31065n = (C6592c.f) message.obj;
            }
            if (!C6585i.this.f31062k || !C6585i.this.f31063l || C6585i.this.f31064m == null || C6585i.this.f31065n == null || C6585i.this.f31058g == null) {
                return;
            }
            C6585i.this.f31062k = false;
            C6585i.this.f31063l = false;
            String str = C6585i.this.f31064m != null ? C6585i.this.f31064m.f23487g : "";
            C6585i.this.f31065n.mo33078a(C6585i.this.f31058g.f30939c, TextUtils.isEmpty(str) ? "" : str);
            C6585i.this.f31064m = null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.i$c */
    public class c implements C6612c.c {
        public c() {
        }

        @Override // com.baidu.navisdk.ugc.utils.C6612c.c
        /* JADX INFO: renamed from: a */
        public void mo33025a(String str) {
            C6585i.this.f31058g.f30912D = str;
            C6569a c6569a = C6585i.f31050B;
            if (c6569a != null) {
                c6569a.f30912D = str;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.i$d */
    public class d implements InterfaceC6512f.a {
        public d() {
        }

        @Override // com.baidu.navisdk.ugc.InterfaceC6512f.a
        /* JADX INFO: renamed from: a */
        public void mo32352a(String str, Bitmap bitmap) {
            C6585i.this.f31058g.f30912D = str;
            C6569a c6569a = C6585i.f31050B;
            if (c6569a != null) {
                c6569a.f30912D = str;
            }
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.i$e */
    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1 || C6585i.this.f31054c == null) {
                return;
            }
            C6585i.this.f31054c.removeMessages(1);
            int i10 = message.arg1 - 1;
            C6585i c6585i = C6585i.this;
            if (i10 > 0) {
                c6585i.m33017c(i10);
                C6585i.this.f31052a.mo32969b(i10);
                C6585i.this.f31054c.sendMessageDelayed(C6585i.this.f31054c.obtainMessage(1, i10, 0), 1000L);
                return;
            }
            c6585i.m33017c(i10);
            C6585i.this.f31052a.mo32969b(i10);
            int i11 = C6585i.this.f31073v;
            C6585i c6585i2 = C6585i.this;
            if (i11 == 1) {
                c6585i2.mo32961t();
            } else {
                c6585i2.mo32950a(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.i$f */
    public class f extends AbstractC7333g {
        public f(C6585i c6585i) {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.i$g */
    public class g extends AbstractC7333g {
        public g(C6585i c6585i) {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.i$i */
    public interface i {
        /* JADX INFO: renamed from: a */
        ArrayList<View> mo31521a();

        /* JADX INFO: renamed from: a */
        void mo31522a(String str);

        /* JADX INFO: renamed from: a */
        void mo31523a(boolean z10);

        /* JADX INFO: renamed from: b */
        int mo31524b();

        /* JADX INFO: renamed from: c */
        void mo31525c();

        /* JADX INFO: renamed from: d */
        boolean mo31526d();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.i$j */
    public interface j {
        /* JADX INFO: renamed from: a */
        void mo33024a(int i10);
    }

    public C6585i(InterfaceC6584h interfaceC6584h, C6563e c6563e, i iVar, int i10, boolean z10) {
        this.f31058g = null;
        this.f31072u = null;
        this.f31052a = interfaceC6584h;
        this.f31053b = iVar;
        this.f31056e = c6563e;
        this.f31066o = i10;
        this.f31077z = z10;
        a aVar = new a();
        this.f31060i = aVar;
        this.f31058g = new C6569a();
        this.f31052a.mo32711a(this);
        this.f31072u = new C6587k(this.f31052a, this.f31058g, this, aVar, this.f31061j);
    }

    /* JADX INFO: renamed from: E */
    private void m32974E() {
        try {
            String str = this.f31058g.f30912D;
            if (str != null) {
                C7294v.m38312a(str);
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: F */
    private int m32975F() {
        return C6613d.m33255e(this.f31066o);
    }

    /* JADX INFO: renamed from: G */
    private String m32976G() {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("存在");
        jSONArray.put("不存在");
        jSONArray.put("补充进展");
        return jSONArray.toString();
    }

    /* JADX INFO: renamed from: H */
    private String m32977H() {
        LocationManager.LocData curLocation = LocationManager.getInstance().getCurLocation((LocationChangeListener.CoordType) null);
        if (curLocation == null) {
            return "";
        }
        if (this.f31058g == null) {
            this.f31058g = new C6569a();
        }
        if (f31050B == null) {
            f31050B = new C6569a();
        }
        this.f31058g.f30956s = curLocation.addr;
        C4918x c4918x = new C4918x();
        this.f31064m = c4918x;
        c4918x.f23487g = curLocation.addr;
        GeoPoint geoPoint = new GeoPoint();
        geoPoint.setLongitudeE6((int) curLocation.longitude);
        geoPoint.setLatitudeE6((int) curLocation.latitude);
        this.f31058g.f30926R = geoPoint;
        f31050B.f30926R = geoPoint;
        this.f31063l = true;
        return ((int) curLocation.longitude) + SystemInfoUtil.COMMA + ((int) curLocation.latitude);
    }

    /* JADX INFO: renamed from: I */
    private String m32978I() {
        C6595b c6595b = this.f31075x;
        return c6595b == null ? "" : C7080b.m37785a(C4662R.string.nsdk_ugc_event_verify_panel_title, c6595b.f31152c);
    }

    /* JADX INFO: renamed from: J */
    private String m32979J() {
        int i10 = this.f31066o;
        if (i10 == 1) {
            return "1";
        }
        if (i10 == 2) {
            return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        }
        if (i10 != 3) {
            return i10 != 4 ? "0" : "4";
        }
        return "3";
    }

    /* JADX INFO: renamed from: K */
    private void m32980K() {
        if (this.f31061j == null) {
            this.f31061j = new b(Looper.getMainLooper());
        }
    }

    /* JADX INFO: renamed from: L */
    private void m32981L() {
        if (this.f31054c == null) {
            this.f31054c = new e(Looper.getMainLooper());
        }
        this.f31052a.mo32969b(10);
        this.f31054c.removeMessages(1);
        Handler handler = this.f31054c;
        handler.sendMessageDelayed(handler.obtainMessage(1, 10, 0), 1000L);
    }

    /* JADX INFO: renamed from: a */
    private void m32987a(ViewGroup viewGroup, boolean z10, boolean z11, int i10, String str, boolean z12) {
        C6563e c6563eM32731f;
        C6592c c6592c;
        if (viewGroup == null || this.f31076y) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", "gotoUgcDetailsPanel mMenuViewContainer: " + viewGroup + ", isOnDestroy:" + this.f31076y);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", "gotoUgcDetailsPanel isOrientateChange: " + z10 + ", isNeedGetPoint:" + z11 + ", detailsPanelType: " + i10 + ", eventId: " + str);
        }
        m33001g(true);
        this.f31059h = false;
        this.f31073v = 2;
        this.f31069r = str;
        m33005C();
        C6593d c6593d = new C6593d(this.f31052a.mo32968b(), this.f31052a.mo32970c(), i10, z12);
        int i11 = this.f31051A;
        if (i10 == 4) {
            c6563eM32731f = C6561c.m32729e(i11);
        } else {
            boolean zM25692b = C5359a.m25692b(i11);
            int i12 = this.f31051A;
            c6563eM32731f = zM25692b ? C6561c.m32731f(i12) : C6561c.m32732g(i12);
        }
        C6563e c6563e = c6563eM32731f;
        if (!z10 || (c6592c = this.f31067p) == null) {
            this.f31067p = new C6592c(this.f31052a.mo32968b(), c6563e, c6593d, this, this.f31058g, this.f31061j, this.f31066o, z11, i10, str);
        } else {
            c6592c.mo32883a(c6593d);
        }
        this.f31067p.m33075c(this.f31066o);
        c6593d.mo32711a((InterfaceC6572a) this.f31067p);
        View viewM32902h = c6593d.m32902h();
        if (viewM32902h != null) {
            viewGroup.removeAllViews();
            viewGroup.addView(viewM32902h, new FrameLayout.LayoutParams(-1, -1));
            C6592c c6592c2 = this.f31067p;
            if (z10) {
                c6592c2.mo32882a((Configuration) null);
                return;
            }
            c6592c2.mo32880D();
            if (c6563e != null) {
                C7411b.m39083r().m39087a("3.u.5", m32979J(), c6563e.m32765j() + "", null);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m32994d(boolean z10) {
        if (!C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail_badwet));
            return false;
        }
        if (this.f31058g == null) {
            this.f31058g = new C6569a();
        }
        m32980K();
        int i10 = this.f31066o;
        if (i10 == 4 || i10 == 7) {
            this.f31058g.f30937b = m32977H();
        } else {
            this.f31058g.f30937b = m32995e(z10);
        }
        if (C6520e.m32405a(this.f31058g.f30937b)) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_open_gpc));
            return false;
        }
        C6569a c6569a = f31050B;
        C6569a c6569a2 = this.f31058g;
        c6569a.f30937b = c6569a2.f30937b;
        c6569a2.f30939c = C6516d.m32359b();
        if (C6520e.m32405a(this.f31058g.f30939c)) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_open_gpc));
            return false;
        }
        f31050B.f30939c = this.f31058g.f30939c;
        return true;
    }

    /* JADX INFO: renamed from: e */
    private String m32995e(boolean z10) {
        C4906l c4906lM33281c = C6618i.f31303a.m33281c();
        String str = "";
        if (c4906lM33281c != null) {
            GeoPoint geoPointM22382c = c4906lM33281c.m22382c();
            if (this.f31058g == null) {
                this.f31058g = new C6569a();
            }
            if (f31050B == null) {
                f31050B = new C6569a();
            }
            this.f31058g.f30926R = geoPointM22382c;
            f31050B.f30926R = geoPointM22382c;
            Bundle bundleM38260b = C7286r.m38260b(c4906lM33281c.f23359b, c4906lM33281c.f23358a);
            if (bundleM38260b != null) {
                str = bundleM38260b.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38260b.getInt("MCy");
            }
            if (z10 && geoPointM22382c != null) {
                C5412c.m26021a(geoPointM22382c, (C4665a.m20958c().m20959a() == null || C7259d0.m38033a(C4665a.m20958c().m20959a())) ? 1 : 0, 3000, this.f31061j);
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: f */
    private void m32999f(boolean z10) {
        if (this.f31052a == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("report panel go to rootView = null");
                return;
            }
            return;
        }
        m33005C();
        this.f31052a.mo32966a(this.f31074w);
        this.f31052a.mo32965a(this.f31066o, m33021x());
        this.f31073v = 0;
        C6569a c6569a = f31050B;
        if (c6569a == null) {
            f31050B = new C6569a();
        } else if (!z10) {
            c6569a.m32826a();
        }
        this.f31052a.mo32712g();
        m32981L();
        this.f31052a.updateView(this.f31066o);
    }

    /* JADX INFO: renamed from: A */
    public void m33003A() {
        i iVar = this.f31053b;
        if (iVar != null) {
            iVar.mo31525c();
        }
    }

    /* JADX INFO: renamed from: B */
    public void m33004B() {
        if (this.f31052a == null) {
            return;
        }
        this.f31073v = 0;
        m32999f(false);
    }

    /* JADX INFO: renamed from: C */
    public void m33005C() {
        Handler handler = this.f31054c;
        if (handler != null) {
            handler.removeMessages(1);
            this.f31054c = null;
        }
    }

    /* JADX INFO: renamed from: D */
    public void m33006D() {
        InterfaceC6584h interfaceC6584h = this.f31052a;
        if (interfaceC6584h == null || this.f31073v != 0) {
            return;
        }
        interfaceC6584h.mo32973f();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: b */
    public void mo32952b(boolean z10) {
        if (f31050B == null) {
            f31050B = new C6569a();
        }
        m32987a(this.f31052a.mo32971d(), z10, true, 1, this.f31069r, false);
    }

    /* JADX INFO: renamed from: c */
    public void m33018c(boolean z10) {
        if (z10) {
            C6612c c6612c = this.f31071t;
            if (c6612c != null) {
                c6612c.m33248a();
            }
            C6569a c6569a = f31050B;
            if (c6569a != null) {
                c6569a.f30912D = null;
            }
            m32974E();
        }
        i iVar = this.f31053b;
        ArrayList<View> arrayListMo31521a = iVar != null ? iVar.mo31521a() : null;
        if (arrayListMo31521a != null && !arrayListMo31521a.isEmpty()) {
            C6618i.f31303a.m33279a(arrayListMo31521a, 1, new d());
            return;
        }
        C6612c c6612c2 = new C6612c();
        this.f31071t = c6612c2;
        c6612c2.m33250a(this.f31052a.mo32970c(), new c(), 2000L);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: g */
    public void mo32954g() {
        String strM19339a;
        if (C4338e.m19198E().m19251l() != null) {
            C4354a c4354aMo19328a = C4338e.m19198E().m19251l().mo19328a("report_from_button");
            c4354aMo19328a.m19336a("您要上报什么");
            strM19339a = c4354aMo19328a.m19339a();
        } else {
            strM19339a = null;
        }
        C4338e.m19198E().m19236b(new C4675a.a().m21143c(true).m21145e(true).m21140b("您要上报什么").m21142c(strM19339a).m21139a());
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: i */
    public int mo32955i() {
        return this.f31055d;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: k */
    public int mo32956k() {
        return this.f31073v;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: l */
    public ArrayList<C6560b> mo32957l() {
        return this.f31056e.m32759e();
    }

    /* JADX INFO: renamed from: n */
    public C6587k m33019n() {
        return this.f31072u;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: p */
    public String mo32958p() {
        C6563e c6563e;
        boolean z10 = this.f31059h;
        C6563e c6563e2 = this.f31056e;
        if (!z10) {
            String strM32754c = c6563e2 != null ? c6563e2.m32754c(this.f31051A) : null;
            return (!TextUtils.isEmpty(strM32754c) || (c6563e = this.f31057f) == null) ? strM32754c : c6563e.m32754c(this.f31051A);
        }
        if (c6563e2 != null) {
            return c6563e2.m32757d(this.f31051A);
        }
        return null;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: r */
    public C6563e mo32959r() {
        return this.f31056e;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: s */
    public int mo32960s() {
        return this.f31066o;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: t */
    public void mo32961t() {
        i iVar;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", "simpleUpload --> reportInfo: name = " + mo32958p() + ", type = " + this.f31058g.f30942e + ", point = " + this.f31058g.f30939c);
        }
        C6516d.m32358a(this.f31058g);
        C6569a c6569a = this.f31058g;
        if (c6569a.f30941d <= 0) {
            c6569a.f30941d = m32975F();
        }
        String strM32979J = m32979J();
        if ("4".equals(strM32979J)) {
            strM32979J = "6";
        }
        C6569a c6569a2 = this.f31058g;
        if (c6569a2.f30942e <= -1) {
            c6569a2.f30942e = this.f31070s;
        }
        C7411b.m39083r().m39087a("3.u.1", strM32979J, this.f31058g.f30942e + "", null);
        if (this.f31066o == 2 && (iVar = this.f31053b) != null) {
            iVar.mo31525c();
        }
        C6520e.m32402a(this.f31058g, (InterfaceC6515c) new h(this, this.f31066o, mo32958p()), false, this.f31066o);
        mo32950a(true);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: v */
    public ArrayList<C6560b> mo32962v() {
        if (this.f31066o == 2) {
            return this.f31056e.m32760f();
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public boolean m33020w() {
        if (this.f31073v == 4) {
            return true;
        }
        C6592c c6592c = this.f31067p;
        return c6592c != null && c6592c.m33077k() == 3;
    }

    /* JADX INFO: renamed from: x */
    public boolean m33021x() {
        i iVar = this.f31053b;
        if (iVar != null) {
            return iVar.mo31526d();
        }
        return this.f31066o == 2;
    }

    /* JADX INFO: renamed from: y */
    public boolean m33022y() {
        C6589b c6589b = this.f31068q;
        if (c6589b != null) {
            c6589b.m33039n();
            throw null;
        }
        C6592c c6592c = this.f31067p;
        if (c6592c != null) {
            c6592c.m33074F();
        }
        m33005C();
        return false;
    }

    /* JADX INFO: renamed from: z */
    public void m33023z() {
        this.f31076y = true;
        m33001g(false);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("onDestroy: mSubPrensenter = ");
            Object obj = this.f31067p;
            if (obj == null) {
                obj = "null";
            }
            sb2.append(obj);
            enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", sb2.toString());
        }
        if (this.f31067p != null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", "mSubPrensenter.onDestroy");
            }
            this.f31067p.mo32879C();
            this.f31067p = null;
        }
        if (enumC7268i.m38120d()) {
            StringBuilder sb3 = new StringBuilder("UgcReportNaviMainPresenter.onDestroy: mMayiPresenter = ");
            C6589b c6589b = this.f31068q;
            sb3.append(c6589b != null ? c6589b : "null");
            enumC7268i.m38122e("UgcReportNaviMainPresenter", sb3.toString());
        }
        if (this.f31068q != null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", "mMayiPresenter.onDestroy");
            }
            this.f31068q.m33040w();
            throw null;
        }
        m33005C();
        f31050B = null;
        Handler handler = this.f31054c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f31054c = null;
        }
        this.f31055d = 0;
        Handler handler2 = this.f31061j;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.f31061j = null;
        }
        C6612c c6612c = this.f31071t;
        if (c6612c != null) {
            c6612c.m33248a();
            this.f31071t = null;
        }
        this.f31073v = 0;
        this.f31075x = null;
        this.f31053b = null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m33016b(int i10) {
        C6592c c6592c = this.f31067p;
        return c6592c != null && c6592c.m32884b(i10);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: b */
    public int mo32951b() {
        i iVar = this.f31053b;
        if (iVar != null) {
            return iVar.mo31524b();
        }
        return 0;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.i$h */
    public class h extends AbstractC6576a {
        public h(C6585i c6585i, int i10, String str) {
            super(i10, str);
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a, com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31797a(JSONObject jSONObject) {
            super.mo31797a(jSONObject);
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (!enumC7268i.m38120d() || jSONObject == null) {
                return;
            }
            enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", "simpleUpload onUgcInfoReportUpLoadSuccess: " + jSONObject);
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a, com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31796a(String str) {
            super.mo31796a(str);
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", "simpleUpload onUgcInfoReportUpLoadFail: " + str);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m33001g(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", "setIsUserOperating: " + z10 + ", comeFrom: " + this.f31066o);
        }
        int i10 = this.f31066o;
        if (i10 == 2 || i10 == 4) {
            C6466d.m31543a(z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m33017c(int i10) {
        this.f31055d = i10;
    }

    /* JADX INFO: renamed from: e */
    private void m32996e(int i10) {
        this.f31051A = i10;
        this.f31059h = false;
        InterfaceC6584h interfaceC6584h = this.f31052a;
        if (interfaceC6584h != null) {
            interfaceC6584h.mo32964a(i10);
        }
        C6569a c6569a = this.f31058g;
        if (c6569a != null) {
            c6569a.f30942e = i10;
            C6569a c6569a2 = f31050B;
            c6569a2.f30942e = i10;
            c6569a2.f30922N = c6569a.f30922N;
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: d */
    public ArrayList<C6560b> mo32953d() {
        C6563e c6563e = this.f31057f;
        if (c6563e != null) {
            return c6563e.m32759e();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private UgcEventDynamicInfo m32992d(int i10) {
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getUgcDynamicVerifyConfig(bundle, i10);
        if (!bundle.containsKey("pb_data")) {
            return null;
        }
        MessageMicro messageLite = ProtobufUtils.getMessageLite(UgcEventDynamicInfo.class.getSimpleName(), bundle.getByteArray("pb_data"));
        if (messageLite instanceof UgcEventDynamicInfo) {
            return (UgcEventDynamicInfo) messageLite;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m33011a(C6563e c6563e) {
        this.f31057f = c6563e;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: a */
    public void mo32945a(int i10, ImageView imageView) {
        if (imageView != null) {
            C6614e.m33261b(i10, imageView);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33015a(boolean z10, String str, C6569a c6569a, boolean z11, int i10) {
        C6592c c6592c;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("gotoReplenishDetailsView: ");
            sb2.append(str);
            sb2.append(", ");
            sb2.append(c6569a == null ? "null" : c6569a.toString());
            enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", sb2.toString());
        }
        if (!z11) {
            if (c6569a == null) {
                return;
            }
            this.f31069r = str;
            int i11 = c6569a.f30942e;
            this.f31070s = i11;
            this.f31051A = i11;
            if (f31050B == null) {
                f31050B = new C6569a();
            }
            f31050B.m32832a(c6569a);
            if (this.f31058g == null) {
                this.f31058g = new C6569a();
            }
            this.f31058g.m32832a(c6569a);
        }
        this.f31059h = false;
        m32987a(this.f31052a.mo32971d(), z11, false, 2, str, z10);
        if (z11 || (c6592c = this.f31067p) == null) {
            return;
        }
        c6592c.m33076d(i10);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: a */
    public void mo32946a(int i10, C6569a c6569a) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("gotoMayiReplenishDetailsView: ");
            sb2.append(i10);
            sb2.append(", ");
            sb2.append(c6569a == null ? "null" : c6569a.toString());
            enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", sb2.toString());
        }
        if (c6569a == null) {
            return;
        }
        int i11 = c6569a.f30942e;
        this.f31070s = i11;
        this.f31051A = i11;
        if (f31050B == null) {
            f31050B = new C6569a();
        }
        f31050B.m32832a(c6569a);
        if (this.f31058g == null) {
            this.f31058g = new C6569a();
        }
        this.f31058g.m32832a(c6569a);
        m32987a(this.f31052a.mo32971d(), false, false, 2, null, false);
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: a */
    public void mo32948a(String str, int i10, String str2, boolean z10, int i11) {
        C6592c c6592c;
        if (!z10) {
            if (f31050B == null) {
                f31050B = new C6569a();
            }
            if (!m32994d(false)) {
                mo32950a(true);
                return;
            }
            this.f31073v = 2;
            this.f31059h = false;
            this.f31051A = i10;
            this.f31070s = i10;
            this.f31069r = str;
            C6569a c6569a = f31050B;
            c6569a.f30942e = i10;
            c6569a.f30956s = str2;
            C6569a c6569a2 = this.f31058g;
            if (c6569a2 != null) {
                c6569a2.f30942e = i10;
                c6569a2.f30956s = str2;
            }
        }
        m32987a(this.f31052a.mo32971d(), z10, false, 3, str, false);
        if (z10 || (c6592c = this.f31067p) == null) {
            return;
        }
        c6592c.m33076d(i11);
    }

    /* JADX INFO: renamed from: a */
    public void m33013a(C6595b c6595b, boolean z10) {
        if (c6595b == null) {
            mo32950a(true);
            return;
        }
        if (!z10) {
            this.f31073v = 4;
            this.f31059h = false;
            this.f31069r = c6595b.f31150a;
            this.f31070s = c6595b.f31151b;
            m32981L();
            this.f31075x = c6595b;
        }
        InterfaceC6584h interfaceC6584h = this.f31052a;
        if (!(interfaceC6584h != null ? interfaceC6584h.mo32967a(c6595b) : false)) {
            mo32950a(true);
        } else {
            C6610a.f31289a.m33238e(this.f31069r);
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: a */
    public void mo32950a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", "finish: ");
        }
        if (this.f31053b != null) {
            m33005C();
            this.f31053b.mo31523a(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33008a(int i10, int i11, Intent intent) {
        C6589b c6589b;
        C6592c c6592c;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", "onActivityResult: " + i10 + SystemInfoUtil.COMMA + i11 + SystemInfoUtil.COMMA + this.f31059h);
        }
        if (!this.f31059h && (c6592c = this.f31067p) != null) {
            c6592c.mo32881a(i10, i11, intent);
        }
        if (!this.f31059h || (c6589b = this.f31068q) == null) {
            return;
        }
        c6589b.m33038a(i10, i11, intent);
        throw null;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: a */
    public void mo32944a(int i10) {
        if (!C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.ugc_network_not_available));
            return;
        }
        if (this.f31077z) {
            C4751a.m21395a().m21403a(new C4764l("ugc_select_page", 28));
            Bundle bundle = new Bundle();
            bundle.putInt("bundle_event_type", i10);
            bundle.putInt("ugc_select_point_source", this.f31066o);
            C5201a.m24611b().m24614a(28, bundle, this.f31052a.mo32968b());
            mo32950a(false);
            return;
        }
        if (m32994d(true)) {
            C6563e c6563e = this.f31056e;
            if (c6563e != null && !c6563e.m32761f(i10)) {
                this.f31059h = false;
                this.f31073v = 1;
                m33005C();
                C7411b.m39083r().m39087a("3.u.4", m32979J(), i10 + "", null);
                f31050B.f30942e = i10;
                m32996e(i10);
                m32981L();
                return;
            }
            if (this.f31072u != null) {
                m33005C();
                this.f31072u.m33035a(i10);
                this.f31073v = 3;
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: a */
    public void mo32947a(String str, int i10, int i11) {
        String str2;
        String str3;
        UgcEventDynamicInfo ugcEventDynamicInfoM32992d = m32992d(-2);
        HashMap map = new HashMap();
        map.put("panel_content", m32978I());
        map.put("panel_buttons_text", m32976G());
        String poiName = "";
        if (ugcEventDynamicInfoM32992d == null) {
            str2 = "";
        } else {
            str2 = ugcEventDynamicInfoM32992d.getType() + "";
        }
        map.put("broker_type", str2);
        if (ugcEventDynamicInfoM32992d == null) {
            str3 = "";
        } else {
            str3 = ugcEventDynamicInfoM32992d.getSubType() + "";
        }
        map.put("broker_sub_type", str3);
        if (ugcEventDynamicInfoM32992d != null && ugcEventDynamicInfoM32992d.getUgcExtInfo() != null) {
            poiName = ugcEventDynamicInfoM32992d.getUgcExtInfo().getPoiName();
        }
        map.put("address", poiName);
        map.put("point", m32986a(ugcEventDynamicInfoM32992d));
        if (i11 == 0) {
            i iVar = this.f31053b;
            if (iVar != null) {
                iVar.mo31522a(C7080b.m37807g(C4662R.string.ugc_string_rg_common_notification_report_success_content));
            }
            map.put("click_button", "不存在");
            map.put("event_id", str);
            map.put("vote_type", "4");
            map.put("vote_way", "0");
            C6485d.m31816a((HashMap<String, String>) map, new g(this));
            mo32950a(false);
            return;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C6595b c6595b = this.f31075x;
                mo32948a(str, i10, c6595b != null ? c6595b.f31154e : null, false, 5);
                return;
            } else {
                if (i11 != 3) {
                    return;
                }
                C6485d.m31811a(str, 5);
                mo32950a(true);
                return;
            }
        }
        i iVar2 = this.f31053b;
        if (iVar2 != null) {
            iVar2.mo31522a(C7080b.m37807g(C4662R.string.ugc_string_rg_common_notification_report_success_content));
        }
        map.put("click_button", "存在");
        map.put("event_id", str);
        map.put("vote_type", "3");
        map.put("vote_way", "0");
        C6485d.m31816a((HashMap<String, String>) map, new f(this));
        mo32950a(false);
    }

    /* JADX INFO: renamed from: a */
    private String m32986a(UgcEventDynamicInfo ugcEventDynamicInfo) {
        if (ugcEventDynamicInfo == null || ugcEventDynamicInfo.getUgcExtInfo() == null || ugcEventDynamicInfo.getUgcExtInfo().getPos() == null) {
            return "";
        }
        Bundle bundleM38260b = C7286r.m38260b(ugcEventDynamicInfo.getUgcExtInfo().getPos().getX(), ugcEventDynamicInfo.getUgcExtInfo().getPos().getY());
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReportUgcReportNaviMainPresenter", "墨卡托坐标为：" + bundleM38260b.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38260b.getInt("MCy"));
        }
        return bundleM38260b.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38260b.getInt("MCy");
    }

    /* JADX INFO: renamed from: a */
    public void m33009a(int i10, ViewGroup viewGroup) {
        int i11 = this.f31073v;
        if (i11 == 0) {
            m32999f(true);
            return;
        }
        if (i11 == 1) {
            m32996e(f31050B.f30942e);
            C6569a c6569a = this.f31058g;
            C6569a c6569a2 = f31050B;
            c6569a.f30926R = c6569a2.f30926R;
            c6569a.f30937b = c6569a2.f30937b;
            c6569a.f30939c = c6569a2.f30939c;
            return;
        }
        if (i11 != 2) {
            if (i11 == 3) {
                this.f31072u.m33037a(true);
                return;
            } else if (i11 != 4) {
                m32999f(true);
                return;
            } else {
                m33013a(this.f31075x, true);
                return;
            }
        }
        C6592c c6592c = this.f31067p;
        if (c6592c != null) {
            int iM33077k = c6592c.m33077k();
            if (iM33077k == 1) {
                mo32952b(true);
            } else if (iM33077k == 2) {
                m33015a(false, this.f31069r, (C6569a) null, true, 0);
            } else {
                if (iM33077k != 3) {
                    return;
                }
                mo32948a(this.f31069r, this.f31070s, f31050B.f30956s, true, 0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33012a(ViewOnClickListenerC6586j viewOnClickListenerC6586j) {
        this.f31052a = viewOnClickListenerC6586j;
    }

    /* JADX INFO: renamed from: a */
    public Activity m33007a() {
        InterfaceC6584h interfaceC6584h = this.f31052a;
        if (interfaceC6584h == null) {
            return null;
        }
        return interfaceC6584h.mo32963a();
    }

    /* JADX INFO: renamed from: a */
    public void m33010a(InterfaceC6551d interfaceC6551d) {
        this.f31074w = interfaceC6551d;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g
    /* JADX INFO: renamed from: a */
    public void mo32949a(String str, C6569a c6569a) {
        InterfaceC6551d interfaceC6551d = this.f31074w;
        if (interfaceC6551d != null) {
            interfaceC6551d.mo32323a(str, c6569a, this.f31066o);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33014a(String str, Object obj, boolean z10) {
        if (this.f31073v != 0) {
            return;
        }
        if (z10) {
            InterfaceC6584h interfaceC6584h = this.f31052a;
            if (interfaceC6584h != null) {
                interfaceC6584h.mo32972e();
                return;
            }
            return;
        }
        m33015a(false, str, (C6569a) obj, false, 2);
    }
}
