package com.baidu.navisdk.asr;

import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4346d;
import com.baidu.navisdk.asr.p123i.AbstractC4349g;
import com.baidu.navisdk.asr.p123i.AbstractC4350h;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.EnumC4344b;
import com.baidu.navisdk.asr.p123i.InterfaceC4345c;
import com.baidu.navisdk.asr.p123i.InterfaceC4347e;
import com.baidu.navisdk.asr.p123i.InterfaceC4348f;
import com.baidu.navisdk.asr.p123i.InterfaceC4351i;
import com.baidu.navisdk.asr.p123i.InterfaceC4352j;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.asr.sceneguide.C4360a;
import com.baidu.navisdk.asr.sceneguide.C4362c;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4757e;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4338e {

    /* JADX INFO: renamed from: q */
    private static final String[] f21282q = {"前方堵不堵", "不走南京路", "走京藏高速", "顺路加个油", "附近的取款机", "顺路加个油", "导航去百度大厦", "今日限号是多少", "下个路口怎么走", "还要多久到", "查看全览", "播报大点声"};

    /* JADX INFO: renamed from: r */
    private static C4338e f21283r;

    /* JADX INFO: renamed from: a */
    private InterfaceC4347e f21284a;

    /* JADX INFO: renamed from: b */
    private InterfaceC4352j f21285b;

    /* JADX INFO: renamed from: c */
    private InterfaceC4345c.b f21286c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4348f f21287d;

    /* JADX INFO: renamed from: e */
    private InterfaceC4351i f21288e;

    /* JADX INFO: renamed from: f */
    private InterfaceC4353k f21289f;

    /* JADX INFO: renamed from: g */
    private boolean f21290g;

    /* JADX INFO: renamed from: h */
    private boolean f21291h;

    /* JADX INFO: renamed from: j */
    private C4675a f21293j;

    /* JADX INFO: renamed from: k */
    private String f21294k;

    /* JADX INFO: renamed from: l */
    private String f21295l;

    /* JADX INFO: renamed from: o */
    private final C4336c f21298o;

    /* JADX INFO: renamed from: i */
    private HashMap<String, AbstractC4334a> f21292i = new HashMap<>();

    /* JADX INFO: renamed from: m */
    private EnumC4335b f21296m = EnumC4335b.INVALID;

    /* JADX INFO: renamed from: n */
    private boolean f21297n = false;

    /* JADX INFO: renamed from: p */
    private C4343a f21299p = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.asr.e$a */
    public class a implements C4751a.a {
        public a() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if (obj instanceof C4757e) {
                EnumC7268i enumC7268i = EnumC7268i.ASR;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("XDVoice", "onEvent(), event = " + ((C4757e) obj).f22418b);
                }
                C4757e.a aVar = ((C4757e) obj).f22418b;
                if (aVar == C4757e.a.START) {
                    C4338e.this.f21291h = true;
                } else if (aVar == C4757e.a.FINISH || aVar == C4757e.a.CANCEL) {
                    C4338e.this.f21291h = false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.asr.e$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4675a f21301a;

        public b(C4675a c4675a) {
            this.f21301a = c4675a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4338e.this.m19210c(this.f21301a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.asr.e$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4675a f21303a;

        public c(C4675a c4675a) {
            this.f21303a = c4675a;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4338e.this.f21284a != null) {
                C4338e.this.f21284a.m19283a(this.f21303a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.asr.e$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4338e.this.f21285b != null) {
                C4338e.this.f21285b.m19325d();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.asr.e$e */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4338e.this.f21285b != null) {
                C4338e.this.f21285b.m19323b();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.asr.e$f */
    public class f extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ EnumC4335b f21307a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f21308b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, String str2, EnumC4335b enumC4335b, String str3) {
            super(str, str2);
            this.f21307a = enumC4335b;
            this.f21308b = str3;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4338e.this.m19204a(this.f21307a, this.f21308b);
            return null;
        }
    }

    public C4338e() {
        new a();
        C4336c c4336c = new C4336c();
        this.f21298o = c4336c;
        c4336c.m19190a();
    }

    /* JADX INFO: renamed from: E */
    public static C4338e m19198E() {
        if (f21283r == null) {
            synchronized (C4338e.class) {
                try {
                    if (f21283r == null) {
                        f21283r = new C4338e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f21283r;
    }

    /* JADX INFO: renamed from: F */
    private String m19199F() {
        if (m19247h() == null || m19247h().f21317c == null) {
            return null;
        }
        return m19247h().f21317c.mo19308a(this.f21289f).m19343b();
    }

    /* JADX INFO: renamed from: G */
    private String m19200G() {
        Random random = new Random();
        String[] strArr = f21282q;
        int iNextInt = random.nextInt(strArr.length);
        return (iNextInt < 0 || iNextInt >= strArr.length) ? strArr[0] : strArr[iNextInt];
    }

    /* JADX INFO: renamed from: H */
    private void m19201H() {
        C4342i.m19276d();
        C4342i.m19271a(new e());
    }

    /* JADX INFO: renamed from: I */
    private void m19202I() {
        C4342i.m19276d();
        C4342i.m19271a(new d());
    }

    /* JADX INFO: renamed from: a */
    private boolean m19208a(String str, C4866b c4866b) {
        AbstractC4349g abstractC4349g;
        C4343a c4343a = this.f21299p;
        if (c4343a != null && (abstractC4349g = c4343a.f21317c) != null) {
            abstractC4349g.m19312a(c4866b);
        }
        if (TextUtils.equals(str, "sel_via_node")) {
            C4343a c4343a2 = this.f21299p;
            if (c4343a2 == null || c4343a2.f21318d != EnumC4344b.SELECT) {
                m19241d();
            } else {
                ((AbstractC4350h) c4343a2.f21317c).mo19314a(c4866b.f22996k0, c4866b.f22971W);
            }
            return true;
        }
        if (TextUtils.equals(str, "list_search") || TextUtils.equals(str, "lbs_search")) {
            C4343a c4343a3 = this.f21299p;
            if (c4343a3 == null || c4343a3.f21318d != EnumC4344b.SELECT) {
                m19241d();
            } else {
                ((AbstractC4350h) c4343a3.f21317c).mo19314a(c4866b.f22996k0, c4866b.f23004o0 - 1);
            }
            return true;
        }
        if (!TextUtils.equals(str, "list_search_general")) {
            return false;
        }
        C4343a c4343a4 = this.f21299p;
        if (c4343a4 == null || c4343a4.f21318d != EnumC4344b.SELECT) {
            m19241d();
        } else {
            ((AbstractC4350h) c4343a4.f21317c).mo19314a(c4866b.f22996k0, c4866b.f22971W);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private void m19211c(C4866b c4866b) {
        C4360a c4360aM19396a = C4362c.m19395a().m19396a(c4866b.f23026z0);
        if (c4360aM19396a == null) {
            m19241d();
            return;
        }
        C4866b c4866bM19390b = c4360aM19396a.m19390b();
        AbstractC4334a abstractC4334a = this.f21292i.get(c4866bM19390b.f22942D);
        if (abstractC4334a == null) {
            m19241d();
            return;
        }
        if (!TextUtils.equals(c4866b.f22968T, "yes")) {
            if (TextUtils.equals(c4866b.f22968T, "no")) {
                m19236b(C4340g.m19269a(c4360aM19396a.f21365k, true));
                return;
            }
            return;
        }
        String str = c4360aM19396a.f21363i;
        C4675a c4675aMo19188a = abstractC4334a.mo19188a(c4866bM19390b);
        if (c4675aMo19188a != null && !c4675aMo19188a.f22328g) {
            m19236b(C4340g.m19269a(str, true));
        } else {
            this.f21294k = c4360aM19396a.f21363i;
            this.f21295l = c4360aM19396a.f21361g;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m19213d(C4866b c4866b) {
        int i10;
        AbstractC4349g abstractC4349g;
        C4343a c4343a = this.f21299p;
        if (c4343a != null && (abstractC4349g = c4343a.f21317c) != null) {
            abstractC4349g.m19312a(c4866b);
        }
        if (TextUtils.equals("yes", c4866b.f22968T)) {
            C4343a c4343a2 = this.f21299p;
            if (c4343a2 != null && c4343a2.f21318d == EnumC4344b.CONFIRM) {
                ((AbstractC4346d) c4343a2.f21317c).mo19280a(c4866b.f22996k0, true);
                return;
            } else if (c4343a2 == null || c4343a2.f21318d != EnumC4344b.SELECT || (i10 = c4866b.f22945E0) == -1) {
                m19236b(C4342i.m19270a("小度没明白，下次说前方堵不堵"));
                return;
            } else {
                ((AbstractC4350h) c4343a2.f21317c).mo19314a(c4866b.f22996k0, i10);
                return;
            }
        }
        if (!TextUtils.equals("no", c4866b.f22968T)) {
            m19241d();
            return;
        }
        C4343a c4343a3 = this.f21299p;
        if (c4343a3 != null && c4343a3.f21318d == EnumC4344b.CONFIRM) {
            ((AbstractC4346d) c4343a3.f21317c).mo19280a(c4866b.f22996k0, false);
        } else if (c4343a3 == null || c4343a3.f21318d != EnumC4344b.SELECT) {
            m19236b(C4342i.m19270a("小度没明白，下次说前方怎么走"));
        } else {
            ((AbstractC4350h) c4343a3.f21317c).mo19315c();
        }
    }

    /* JADX INFO: renamed from: A */
    public void m19214A() {
        InterfaceC4352j interfaceC4352j = this.f21285b;
        if (interfaceC4352j != null) {
            interfaceC4352j.m19327f();
        }
    }

    /* JADX INFO: renamed from: B */
    public void m19215B() {
        InterfaceC4352j interfaceC4352j = this.f21285b;
        if (interfaceC4352j != null) {
            interfaceC4352j.m19320a();
        }
    }

    /* JADX INFO: renamed from: C */
    public void m19216C() {
        InterfaceC4352j interfaceC4352j = this.f21285b;
        if (interfaceC4352j != null) {
            interfaceC4352j.m19326e();
        }
    }

    /* JADX INFO: renamed from: D */
    public void m19217D() {
        EnumC7268i.ASR.m38128g("XDVoice", "wakeUpByClick()");
        C4337d.m19195c();
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            interfaceC4347e.m19292d(false);
        }
        InterfaceC4351i interfaceC4351i = this.f21288e;
        if (interfaceC4351i != null) {
            interfaceC4351i.mo19316a();
        }
        m19220a(EnumC4335b.CLICK);
    }

    /* JADX INFO: renamed from: b */
    public void m19236b(C4675a c4675a) {
        InterfaceC4348f interfaceC4348f;
        if (c4675a != null && c4675a.f22329h && (interfaceC4348f = this.f21287d) != null) {
            interfaceC4348f.mo19306c();
        }
        InterfaceC4348f interfaceC4348f2 = this.f21287d;
        if (interfaceC4348f2 != null) {
            interfaceC4348f2.mo19300a(c4675a);
        }
        InterfaceC4351i interfaceC4351i = this.f21288e;
        if (interfaceC4351i != null) {
            interfaceC4351i.mo19318a(c4675a);
        }
        m19235b();
        C4337d.m19195c();
        C4342i.m19271a(new b(c4675a));
    }

    /* JADX INFO: renamed from: e */
    public String m19243e() {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            return interfaceC4347e.m19295f();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public C4866b m19245f() {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e == null) {
            return null;
        }
        String strM19294e = interfaceC4347e.m19294e();
        if (TextUtils.isEmpty(strM19294e)) {
            return null;
        }
        return C4866b.m22020a(strM19294e);
    }

    /* JADX INFO: renamed from: g */
    public HashMap<String, AbstractC4334a> m19246g() {
        return this.f21292i;
    }

    /* JADX INFO: renamed from: h */
    public C4343a m19247h() {
        return this.f21299p;
    }

    /* JADX INFO: renamed from: i */
    public C4675a m19248i() {
        return this.f21293j;
    }

    /* JADX INFO: renamed from: j */
    public String m19249j() {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        String strM19297h = interfaceC4347e != null ? interfaceC4347e.m19297h() : null;
        if (!TextUtils.isEmpty(strM19297h)) {
            return strM19297h;
        }
        EnumC7268i.ASR.m38122e("XDVoice", "getTipsString is null, use previous tips");
        return m19200G();
    }

    /* JADX INFO: renamed from: k */
    public String m19250k() {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            return interfaceC4347e.m19296g();
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC4353k m19251l() {
        return this.f21289f;
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC4345c.b m19252m() {
        return this.f21286c;
    }

    /* JADX INFO: renamed from: n */
    public boolean m19253n() {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            return interfaceC4347e.m19293d();
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public boolean m19254o() {
        return this.f21287d.mo19303a();
    }

    /* JADX INFO: renamed from: p */
    public boolean m19255p() {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            return interfaceC4347e.m19291c();
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public boolean m19256q() {
        return C4342i.m19274b(m19199F());
    }

    /* JADX INFO: renamed from: r */
    public boolean m19257r() {
        return this.f21297n;
    }

    /* JADX INFO: renamed from: s */
    public boolean m19258s() {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        return interfaceC4347e != null && interfaceC4347e.m19289b() && m19262w();
    }

    /* JADX INFO: renamed from: t */
    public boolean m19259t() {
        return this.f21290g;
    }

    /* JADX INFO: renamed from: u */
    public boolean m19260u() {
        return this.f21291h;
    }

    /* JADX INFO: renamed from: v */
    public boolean m19261v() {
        return this.f21296m == EnumC4335b.CLICK;
    }

    /* JADX INFO: renamed from: w */
    public boolean m19262w() {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            return interfaceC4347e.m19298i();
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public void m19263x() {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38128g("XDVoice", "onPause");
        }
        if (this.f21290g) {
            C4343a c4343a = this.f21299p;
            if (c4343a != null) {
                c4343a.f21317c.mo19310a(EnumC4341h.FINISH);
            }
            this.f21299p = null;
        }
    }

    /* JADX INFO: renamed from: y */
    public void m19264y() {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38128g("XDVoice", "onStop");
        }
        if (this.f21290g) {
            m19263x();
            this.f21290g = false;
            this.f21296m = EnumC4335b.INVALID;
            this.f21293j = null;
            InterfaceC4351i interfaceC4351i = this.f21288e;
            if (interfaceC4351i != null) {
                interfaceC4351i.onStop();
            }
            InterfaceC4348f interfaceC4348f = this.f21287d;
            if (interfaceC4348f != null) {
                interfaceC4348f.onStop();
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m19265z() {
        this.f21299p = null;
    }

    /* JADX INFO: renamed from: e */
    public void m19244e(boolean z10) {
        this.f21291h = z10;
    }

    /* JADX INFO: renamed from: b */
    public String m19234b(boolean z10) {
        return z10 ? this.f21294k : this.f21295l;
    }

    /* JADX INFO: renamed from: b */
    public void m19235b() {
        this.f21294k = null;
        this.f21295l = null;
    }

    /* JADX INFO: renamed from: b */
    public void m19238b(String str) {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            interfaceC4347e.m19284a(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m19237b(C4866b c4866b) {
        if (c4866b == null) {
            return;
        }
        InterfaceC4351i interfaceC4351i = this.f21288e;
        if (interfaceC4351i != null) {
            interfaceC4351i.mo19319a(c4866b);
        }
        InterfaceC4348f interfaceC4348f = this.f21287d;
        if (interfaceC4348f != null) {
            interfaceC4348f.mo19301a(c4866b.f22941C0.m22022a());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m19212c(String str) {
        InterfaceC4352j interfaceC4352j = this.f21285b;
        if (interfaceC4352j != null) {
            interfaceC4352j.m19322a(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m19240c(boolean z10) {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            interfaceC4347e.m19287a(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m19210c(C4675a c4675a) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        enumC7268i.m38128g("XDVoice", "BNAsrResponse = " + c4675a);
        InterfaceC4348f interfaceC4348f = this.f21287d;
        if (interfaceC4348f != null && !interfaceC4348f.mo19303a()) {
            enumC7268i.m38128g("XDVoice", " xd can not work");
            C4337d.m19192a(c4675a.f22325d);
            return;
        }
        this.f21293j = c4675a;
        if (this.f21284a != null) {
            m19204a(EnumC4335b.APP, (String) null);
            m19227a(this.f21293j);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m19239c() {
        InterfaceC4352j interfaceC4352j = this.f21285b;
        if (interfaceC4352j != null) {
            interfaceC4352j.m19324c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19231a(String str, AbstractC4334a abstractC4334a) {
        this.f21292i.put(str, abstractC4334a);
    }

    /* JADX INFO: renamed from: a */
    public void m19218a() {
        this.f21292i.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m19224a(InterfaceC4348f interfaceC4348f) {
        this.f21287d = interfaceC4348f;
    }

    /* JADX INFO: renamed from: a */
    public void m19225a(InterfaceC4351i interfaceC4351i) {
        this.f21288e = interfaceC4351i;
    }

    /* JADX INFO: renamed from: a */
    public void m19226a(InterfaceC4353k interfaceC4353k) {
        this.f21289f = interfaceC4353k;
    }

    /* JADX INFO: renamed from: a */
    public void m19229a(String str) {
        C4675a c4675aM19270a = C4342i.m19270a(str);
        if (c4675aM19270a != null) {
            m19236b(c4675aM19270a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19227a(C4675a c4675a) {
        C4342i.m19271a(new c(c4675a));
    }

    /* JADX INFO: renamed from: d */
    public void m19241d() {
        m19233a(false);
    }

    /* JADX INFO: renamed from: a */
    public void m19223a(InterfaceC4345c interfaceC4345c) {
        InterfaceC4352j interfaceC4352j = this.f21285b;
        if (interfaceC4352j != null) {
            interfaceC4352j.m19321a(interfaceC4345c);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m19242d(boolean z10) {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            interfaceC4347e.m19288b(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19233a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("XDVoice", "finish() isCancelAll = " + z10 + "isDuplex =" + m19255p());
        }
        if (!m19255p()) {
            m19202I();
        } else if (z10) {
            m19201H();
        } else {
            m19263x();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19204a(EnumC4335b enumC4335b, String str) {
        InterfaceC4348f interfaceC4348f;
        EnumC7268i.ASR.m38128g("XDVoice", "onStart() , wakeUpType is " + enumC4335b);
        boolean z10 = enumC4335b == EnumC4335b.CLICK || enumC4335b == EnumC4335b.SPEAK;
        if (this.f21290g) {
            if (z10) {
                m19212c(str);
                return;
            }
            return;
        }
        this.f21290g = true;
        this.f21296m = enumC4335b;
        InterfaceC4348f interfaceC4348f2 = this.f21287d;
        boolean zMo19303a = interfaceC4348f2 != null ? interfaceC4348f2.mo19303a() : true;
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            interfaceC4347e.m19290c(true);
        }
        InterfaceC4348f interfaceC4348f3 = this.f21287d;
        if (interfaceC4348f3 != null) {
            interfaceC4348f3.mo19307d();
        }
        InterfaceC4348f interfaceC4348f4 = this.f21287d;
        if (interfaceC4348f4 != null) {
            interfaceC4348f4.mo19302a(z10, zMo19303a);
        }
        if (z10 || (interfaceC4348f = this.f21287d) == null || interfaceC4348f.mo19305b()) {
            m19212c(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19228a(C4866b c4866b) {
        if (c4866b == null) {
            return;
        }
        InterfaceC4351i interfaceC4351i = this.f21288e;
        if (interfaceC4351i != null) {
            interfaceC4351i.mo19319a(c4866b);
        }
        String str = c4866b.f22942D;
        if (TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(c4866b.f23026z0) && !TextUtils.isEmpty(c4866b.f22968T)) {
                m19211c(c4866b);
                return;
            } else {
                if (TextUtils.isEmpty(c4866b.f22968T)) {
                    return;
                }
                m19213d(c4866b);
                return;
            }
        }
        if (m19208a(str, c4866b)) {
            return;
        }
        AbstractC4334a abstractC4334a = this.f21292i.get(str);
        if (abstractC4334a != null) {
            InterfaceC4348f interfaceC4348f = this.f21287d;
            if (interfaceC4348f != null) {
                interfaceC4348f.mo19304b(str);
            }
            C4675a c4675aMo19188a = abstractC4334a.mo19188a(c4866b);
            if (c4675aMo19188a == null || c4675aMo19188a.f22328g) {
                return;
            }
            m19236b(c4675aMo19188a);
            return;
        }
        m19236b(C4342i.m19270a("小度暂不支持该指令"));
    }

    /* JADX INFO: renamed from: a */
    public void m19220a(EnumC4335b enumC4335b) {
        EnumC7268i.ASR.m38128g("XDVoice", "wakeUp()");
        if (this.f21284a == null) {
            return;
        }
        InterfaceC4348f interfaceC4348f = this.f21287d;
        if (interfaceC4348f != null) {
            interfaceC4348f.mo19299a(enumC4335b == EnumC4335b.CLICK ? 1 : 0);
        }
        String strM19249j = m19249j();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            m19204a(enumC4335b, strM19249j);
        } else {
            C7418c.m39119a().mo18732a((AbstractC7421f) new f("wakeUp".concat(C4338e.class.getSimpleName()), null, enumC4335b, strM19249j), new C7420e(2, 0));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19232a(HashMap<String, String> map) {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            interfaceC4347e.m19286a(map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19230a(String str, Bundle bundle) {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            interfaceC4347e.m19285a(str, bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19219a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("XDVoice", "closeVoiceAudioPanel(), status = " + i10);
        }
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            interfaceC4347e.m19281a(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19221a(C4339f c4339f) {
        InterfaceC4347e interfaceC4347e = this.f21284a;
        if (interfaceC4347e != null) {
            interfaceC4347e.m19282a(c4339f);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19222a(C4343a c4343a) {
        AbstractC4349g abstractC4349g;
        if (!c4343a.f21316b && C4337d.m19193a()) {
            Log.d("XDVoice", "query ||  voice mode is quite, and return");
            return;
        }
        C4343a c4343a2 = this.f21299p;
        if (c4343a2 != null && (abstractC4349g = c4343a2.f21317c) != null) {
            abstractC4349g.mo19310a(EnumC4341h.NEW_ORDER);
        }
        InterfaceC4351i interfaceC4351i = this.f21288e;
        if (interfaceC4351i != null) {
            interfaceC4351i.mo19317a(c4343a);
        }
        AbstractC4349g abstractC4349g2 = c4343a.f21317c;
        C4354a c4354aMo19308a = abstractC4349g2 != null ? abstractC4349g2.mo19308a(this.f21289f) : null;
        if (c4354aMo19308a == null) {
            c4354aMo19308a = new C4354a();
        }
        C4675a c4675aM21139a = new C4675a.a().m21143c(true).m21145e(true).m21140b(c4343a.f21315a).m21142c(c4354aMo19308a.m19339a()).m21139a();
        c4343a.f21317c.mo19311a(c4675aM21139a);
        this.f21299p = c4343a;
        m19236b(c4675aM21139a);
    }
}
