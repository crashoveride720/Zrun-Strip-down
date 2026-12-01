package com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4349g;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.C4864a;
import com.baidu.navisdk.model.datastruct.C4904j;
import com.baidu.navisdk.module.asr.C4977g;
import com.baidu.navisdk.module.asr.C4978h;
import com.baidu.navisdk.module.asr.instructions.C4980b;
import com.baidu.navisdk.module.base.C4984b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.search.EnumC7070c;
import com.baidu.navisdk.p159ui.search.InterfaceC7069b;
import com.baidu.navisdk.p159ui.search.model.C7071a;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6768a {

    /* JADX INFO: renamed from: a */
    protected int f32044a;

    /* JADX INFO: renamed from: b */
    protected String f32045b;

    /* JADX INFO: renamed from: c */
    protected String f32046c;

    /* JADX INFO: renamed from: d */
    protected List<C7071a> f32047d;

    /* JADX INFO: renamed from: e */
    protected boolean f32048e;

    /* JADX INFO: renamed from: f */
    protected int f32049f;

    /* JADX INFO: renamed from: g */
    protected boolean f32050g;

    /* JADX INFO: renamed from: h */
    protected boolean f32051h;

    /* JADX INFO: renamed from: i */
    protected String f32052i;

    /* JADX INFO: renamed from: j */
    protected C4338e f32053j;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.a$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f32054a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f32055b;

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.a$c$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c cVar = c.this;
                AbstractC6768a.this.m34060a(cVar.f32054a, cVar.f32055b);
            }
        }

        public c(String str, String str2) {
            this.f32054a = str;
            this.f32055b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6768a.this.m34062i();
            C4978h.m22788b(AbstractC6768a.class.getSimpleName(), new a());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.a$d */
    public class d implements InterfaceC7069b {
        public d(AbstractC6768a abstractC6768a) {
        }
    }

    public AbstractC6768a(C4338e c4338e) {
        this.f32053j = c4338e;
    }

    /* JADX INFO: renamed from: h */
    private boolean m34061h() {
        EnumC7268i.ASR.m38122e("XDVoiceModifyDestination", "exit()");
        this.f32048e = false;
        return mo34076e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m34062i() {
        GeoPoint geoPointM22015e = C4864a.m22006g().m22015e();
        C4904j c4904jM26017a = geoPointM22015e != null ? C5412c.m26017a(geoPointM22015e, 0) : null;
        if (c4904jM26017a == null) {
            this.f32049f = C4984b.m22813a();
        } else {
            this.f32049f = c4904jM26017a.f23350d;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo34065a();

    /* JADX INFO: renamed from: a */
    public abstract void mo34067a(C7071a c7071a, int i10);

    /* JADX INFO: renamed from: a */
    public void m34068a(String str, String str2, String str3, String str4) {
        this.f32045b = str;
        this.f32046c = str4;
        this.f32052i = str3;
        if (!C4977g.m22784a()) {
            C4978h.m22786a(AbstractC6768a.class.getSimpleName(), new c(str, str2));
            return;
        }
        String string = JarUtils.getResources().getString(C4662R.string.asr_rg_pref_change_route_not_use);
        C4978h.m22789c(string);
        C6823s.m34780f0().m34854a(string, false);
    }

    /* JADX INFO: renamed from: b */
    public void m34071b(String str) {
        this.f32046c = "";
        this.f32052i = str;
        Bundle bundleM21081m = C4666b.m21081m();
        if (bundleM21081m == null) {
            C4980b.m22798a("3.c.j.3.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, mo34072c());
            C4338e.m19198E().m19222a(new C4343a(C4338e.m19198E().m19255p() ? "我还不知道你的公司地址，你要去哪里呢?" : "我还不知道你的公司地址，滴声后告诉我你要去哪里呢?", new b(this)));
            return;
        }
        String string = bundleM21081m.getString("addr");
        int i10 = bundleM21081m.getInt("LLx");
        int i11 = bundleM21081m.getInt("LLy");
        String string2 = bundleM21081m.getString("uid");
        if (i10 <= 0 || i11 <= 0) {
            C6741d.m33915k().m33933i();
            return;
        }
        C7071a c7071a = new C7071a();
        c7071a.f34461l = new GeoPoint(i10, i11);
        c7071a.f34452c = string;
        c7071a.f34451b = string;
        c7071a.f34450a = string2;
        C4980b.m22798a("3.c.j.3.1", "1", mo34072c());
        this.f32045b = string;
        mo34067a(c7071a, 5);
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo34072c();

    /* JADX INFO: renamed from: c */
    public void m34073c(String str) {
        this.f32046c = "";
        this.f32052i = str;
        Bundle bundleM21087r = C4666b.m21087r();
        if (bundleM21087r == null) {
            C4980b.m22798a("3.c.j.2.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, mo34072c());
            C4338e.m19198E().m19222a(new C4343a(C4338e.m19198E().m19255p() ? "我还不知道你家地址，你要去哪里呢?" : "我还不知道你家地址，滴声后告诉我你要去哪里呢?", new a(this)));
            return;
        }
        String string = bundleM21087r.getString("addr");
        int i10 = bundleM21087r.getInt("LLx");
        int i11 = bundleM21087r.getInt("LLy");
        String string2 = bundleM21087r.getString("uid");
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        C7071a c7071a = new C7071a();
        c7071a.f34461l = new GeoPoint(i10, i11);
        c7071a.f34452c = string;
        c7071a.f34451b = string;
        c7071a.f34450a = string2;
        C4980b.m22798a("3.c.j.2.1", "1", mo34072c());
        this.f32045b = string;
        mo34067a(c7071a, 4);
    }

    /* JADX INFO: renamed from: d */
    public void m34074d(String str) {
        C4978h.m22787b(str);
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo34076e();

    /* JADX INFO: renamed from: f */
    public abstract void mo34077f();

    /* JADX INFO: renamed from: g */
    public void m34078g() {
        this.f32053j.m19241d();
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(4, 1, bundle);
        String string = bundle.getString("usWayRoadName");
        String string2 = !TextUtils.isEmpty(string) ? JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_voice_change_route_success_adapt_yueyu, this.f32045b, string) : JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_voice_change_route_success, this.f32045b);
        int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        Bundle bundle2 = new Bundle();
        JNIGuidanceControl.getInstance().getRouteInfo(selectRouteIdx, bundle2);
        if (bundle2.getInt("totaldistance", 0) >= 100000) {
            string2 = string2 + JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_voice_change_route_long_tip);
        }
        C4338e.m19198E().m19229a(string2);
        if (TextUtils.equals(this.f32046c, "home")) {
            C7411b.m39083r().m39087a("3.c.j.2.2", "1", mo34072c(), this.f32053j.m19261v() ? "1" : "0");
        } else if (TextUtils.equals(this.f32046c, "company")) {
            C7411b.m39083r().m39087a("3.c.j.3.2", "1", mo34072c(), this.f32053j.m19261v() ? "1" : "0");
        }
        if (this.f32050g) {
            C7411b.m39083r().m39087a("3.c.h.2", null, "3", mo34072c());
        } else {
            C7411b.m39083r().m39087a("3.c.h.2", null, null, mo34072c());
        }
        mo34065a();
    }

    /* JADX INFO: renamed from: d */
    public boolean m34075d() {
        return this.f32048e;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.a$a */
    public class a extends AbstractC4349g {
        public a(AbstractC6768a abstractC6768a) {
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return interfaceC4353k.mo19331b().m19358m("change_address").m19340b("home");
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.xdvoice.busi.a$b */
    public class b extends AbstractC4349g {
        public b(AbstractC6768a abstractC6768a) {
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return interfaceC4353k.mo19331b().m19358m("change_address").m19340b("company");
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34066a(int i10) {
        if (i10 >= 0 && i10 < this.f32047d.size()) {
            mo34067a(this.f32047d.get(i10), 1);
            C6741d.m33915k().m33933i();
            m34061h();
            return;
        }
        mo34077f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34060a(String str, String str2) {
        EnumC7070c.INSTANCE.mo37752a(str, str2, this.f32052i, this.f32049f, new d(this));
    }

    /* JADX INFO: renamed from: a */
    public int m34063a(float f10) {
        return (int) ((f10 * JarUtils.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public String m34064a(String str) {
        return (!TextUtils.isEmpty(str) && str.contains(".0")) ? str.replace(".0", "") : str;
    }

    /* JADX INFO: renamed from: a */
    public void m34069a(boolean z10) {
        this.f32050g = z10;
    }

    /* JADX INFO: renamed from: b */
    public String m34070b() {
        return this.f32045b;
    }
}
