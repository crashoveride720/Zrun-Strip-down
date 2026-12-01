package com.baidu.navisdk.pronavi.logic.service.asr;

import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.p123i.InterfaceC4345c;
import com.baidu.navisdk.comapi.tts.C4623e;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.C4667c;
import com.baidu.navisdk.framework.lifecycle.C4747a;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.module.routeresultbase.view.support.module.msg.bean.C5315a;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.C6759f;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.EnumC6760g;
import com.baidu.navisdk.pronavi.data.model.C5459b;
import com.baidu.navisdk.pronavi.data.model.C5483x;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class RGAsrService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: u */
    public static final C5797c f27798u = new C5797c(null);

    /* JADX INFO: renamed from: v */
    private static final int f27799v = 3000;

    /* JADX INFO: renamed from: q */
    private final C5459b f27800q;

    /* JADX INFO: renamed from: r */
    private final C5483x f27801r;

    /* JADX INFO: renamed from: s */
    private final AbstractRunnableC7425b f27802s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC4345c f27803t;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.asr.RGAsrService$a */
    public static final class C5795a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGAsrService<C> f27804a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5795a(RGAsrService<C> rGAsrService) {
            super(AbstractCallableC7422g.TAG);
            this.f27804a = rGAsrService;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6759f value = ((RGAsrService) this.f27804a).f27800q.m26402c().getValue();
            if ((value != null ? value.m34055d() : null) == EnumC6760g.REJECT) {
                ((RGAsrService) this.f27804a).f27800q.m26402c().setValue(new C6759f(EnumC6760g.RELISTEN, null, null, null, 0, null, 62, null));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.asr.RGAsrService$b */
    public static final class C5796b implements InterfaceC4345c {
        public C5796b(RGAsrService<C> rGAsrService) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.asr.RGAsrService$d */
    public static final class C5798d implements C4747a.a<C6759f> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGAsrService<C> f27805a;

        public C5798d(RGAsrService<C> rGAsrService) {
            this.f27805a = rGAsrService;
        }

        @Override // com.baidu.navisdk.framework.lifecycle.C4747a.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C6759f c6759f) {
            EnumC6760g enumC6760gM34055d = c6759f != null ? c6759f.m34055d() : null;
            EnumC6760g enumC6760g = EnumC6760g.REJECT;
            RGAsrService<C> rGAsrService = this.f27805a;
            if (enumC6760gM34055d == enumC6760g) {
                C7424a.m39134a(((RGAsrService) rGAsrService).f27802s, RGAsrService.f27798u.m28300a());
            } else {
                C7424a.m39130a(((RGAsrService) rGAsrService).f27802s);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGAsrService(C c10) {
        super(c10);
        c10.getClass();
        this.f27800q = (C5459b) c10.m25951b(C5459b.class);
        this.f27801r = (C5483x) c10.m25951b(C5483x.class);
        this.f27802s = new C5795a(this);
        this.f27803t = new C5796b(this);
    }

    /* JADX INFO: renamed from: A */
    private final void m28293A() {
        C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("xdRecommendPanel"), m28299z(), new C5799e(this), null);
    }

    /* JADX INFO: renamed from: z */
    private final HashMap<String, String> m28299z() {
        String string;
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(new C7336j("cuid", URLEncoder.encode(C7261e0.m38054e(), DataUtil.UTF8)));
            arrayList.add(new C7336j("tm", new Date().getTime() + ""));
            arrayList.add(new C7336j(C11807bt.f67116x, AnalyticsConstants.SDK_TYPE));
            arrayList.add(new C7336j("sv", URLEncoder.encode(C7261e0.m38065k(), DataUtil.UTF8)));
            C4906l c4906lM38691a = C7369k.m38753r().m38691a();
            if (c4906lM38691a == null || !c4906lM38691a.m22381b()) {
                c4906lM38691a = C7365g.m38703j().m38704a();
            }
            GeoPoint geoPointM22382c = c4906lM38691a != null ? c4906lM38691a.m22382c() : null;
            if (geoPointM22382c == null) {
                string = "0,0";
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(geoPointM22382c.getLongitudeE6());
                sb2.append(',');
                sb2.append(geoPointM22382c.getLatitudeE6());
                string = sb2.toString();
            }
            arrayList.add(new C7336j("loc", string));
            arrayList.add(new C7336j("city_id", C4666b.m21085p() + ""));
            arrayList.add(new C7336j("map_cityid", C4666b.m21085p() + ""));
            arrayList.add(new C7336j("device", URLEncoder.encode(C7261e0.f34691a, DataUtil.UTF8)));
            arrayList.add(new C7336j("phone_brand", URLEncoder.encode(C7261e0.m38049b(), DataUtil.UTF8)));
            arrayList.add(new C7336j("pgtype", "NaviPage"));
            arrayList.add(new C7336j("qt", "wakeup"));
            arrayList.add(new C7336j("j_mode", C4623e.f22099f.m20753a().m20751a() ? "1" : "0"));
            arrayList.add(new C7336j("duplex_mode", C4666b.m20981S() ? "1" : "0"));
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        return C7329c.m38542a(arrayList);
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1) {
            C4338e.m19198E().m19223a(this.f27803t);
            C4667c.m21096b().m21099a(15, 16);
            return null;
        }
        if (iM19143f == 2 || iM19143f != 3) {
            return null;
        }
        this.f27800q.m26401b().setValue((C4866b) c4323a.m19127a("paramA"));
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m28293A();
        this.f27800q.m26403d().addSource(this.f27801r.m26676c(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.logic.service.asr.a
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGAsrService.m28295a(this.f27810a, (C5483x.a) obj);
            }
        });
        this.f27800q.m26402c().m21381a(new C5798d(this));
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGAsrService";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.asr.RGAsrService$c */
    public static final class C5797c {
        public /* synthetic */ C5797c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m28300a() {
            return RGAsrService.f27799v;
        }

        private C5797c() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.asr.RGAsrService$e */
    public static final class C5799e extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGAsrService<C> f27806a;

        public C5799e(RGAsrService<C> rGAsrService) {
            this.f27806a = rGAsrService;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            str.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f27806a.mo19430m(), "onSuccess, string = " + str);
            }
            C5315a c5315aM25388a = C5315a.m25388a(str);
            if (c5315aM25388a != null) {
                ((RGAsrService) this.f27806a).f27800q.m26403d().setValue(c5315aM25388a.f25988a);
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f27806a.mo19430m(), "onFailure, string = " + str + " cose = " + i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28295a(RGAsrService rGAsrService, C5483x.a aVar) {
        rGAsrService.getClass();
        rGAsrService.m28293A();
    }
}
