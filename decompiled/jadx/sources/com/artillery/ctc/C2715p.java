package com.artillery.ctc;

import bo.AbstractC2010a;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import ca.C2158a;
import ca.C2159b;
import co.C2524c;
import com.artillery.ctc.base.AsrSilkyModel;
import com.artillery.ctc.base.Audio2TextBodyRaw;
import com.artillery.ctc.base.KeyResult;
import com.artillery.ctc.base.Language;
import com.artillery.ctc.base.OverseasConfigModel;
import com.artillery.ctc.base.Text2AudioSilkyBody;
import com.artillery.ctc.base.Text2AudioSilkyConfig;
import com.artillery.ctc.base.Text2MusicBody;
import com.artillery.ctc.base.TranslateBody;
import com.artillery.ctc.uitls.PathUtils;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.drake.net.exception.ConvertException;
import com.drake.net.exception.NetException;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.internal.LinkedTreeMap;
import com.umeng.analytics.pro.C11807bt;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import jo.C15098b;
import jo.C15099c;
import jo.C15113q;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.reflect.C15552r;
import ma.AbstractC15934a;
import ma.C15935b;
import ma.C15936c;
import ma.C15938e;
import ma.C15939f;
import ma.EnumC15937d;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.WebSocket;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONException;
import org.json.JSONObject;
import p020ap.C1314j;
import p020ap.InterfaceC1311g;
import p278d8.AbstractC13034k;
import p278d8.AbstractC13035l;
import p278d8.C13024a;
import p278d8.C13028e;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p411ja.C14805a;
import p614rp.C18241o;
import p614rp.C18248r0;
import p687vo.C19605c;
import p687vo.C19606c0;
import p687vo.C19633v;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20232n;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20795m0;
import p766yo.AbstractC20858j0;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.artillery.ctc.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2715p {

    /* JADX INFO: renamed from: q */
    public static final b f12832q = new b(null);

    /* JADX INFO: renamed from: r */
    public static final int f12833r = 10000;

    /* JADX INFO: renamed from: s */
    public static final int f12834s = 30000;

    /* JADX INFO: renamed from: a */
    public final InterfaceC20227i f12835a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20227i f12836b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i f12837c;

    /* JADX INFO: renamed from: d */
    public WebSocket f12838d;

    /* JADX INFO: renamed from: e */
    public AsrSilkyModel f12839e;

    /* JADX INFO: renamed from: f */
    public boolean f12840f;

    /* JADX INFO: renamed from: g */
    public String f12841g;

    /* JADX INFO: renamed from: h */
    public String f12842h;

    /* JADX INFO: renamed from: i */
    public String f12843i;

    /* JADX INFO: renamed from: j */
    public String f12844j;

    /* JADX INFO: renamed from: k */
    public long f12845k;

    /* JADX INFO: renamed from: l */
    public AsrSilkyModel f12846l;

    /* JADX INFO: renamed from: m */
    public BufferedOutputStream f12847m;

    /* JADX INFO: renamed from: n */
    public String f12848n;

    /* JADX INFO: renamed from: o */
    public String f12849o;

    /* JADX INFO: renamed from: p */
    public InterfaceC16567l f12850p;

    /* JADX INFO: renamed from: com.artillery.ctc.p$a */
    public static final class a extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public Object f12851h;

        /* JADX INFO: renamed from: i */
        public int f12852i;

        public a(InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2715p.this.new a(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0032 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x003b  */
        /* JADX WARN: Code duplicated, block: B:16:0x0049  */
        /* JADX WARN: Code duplicated, block: B:17:0x0051  */
        /* JADX WARN: Code duplicated, block: B:20:0x0069  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0030 -> B:12:0x0033). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x0069
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r5.f12852i
                r2 = 1
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L13
                java.lang.Object r1 = r5.f12851h
                ap.i r1 = (p020ap.InterfaceC1313i) r1
                p739xn.C20234p.m95621b(r6)
                goto L33
            L13:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r6)
                r6 = 0
                return r6
            L1a:
                p739xn.C20234p.m95621b(r6)
                com.artillery.ctc.p r6 = com.artillery.ctc.C2715p.this
                ap.g r6 = com.artillery.ctc.C2715p.m11637r(r6)
                ap.i r6 = r6.iterator()
                r1 = r6
            L28:
                r5.f12851h = r1
                r5.f12852i = r2
                java.lang.Object r6 = r1.mo7060b(r5)
                if (r6 != r0) goto L33
                return r0
            L33:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L8b
                java.lang.Object r6 = r1.next()
                xn.n r6 = (p739xn.C20232n) r6
                java.lang.Object r3 = r6.m95608c()
                com.artillery.ctc.p r4 = com.artillery.ctc.C2715p.this
                if (r3 != 0) goto L51
                com.artillery.ctc.base.AsrSilkyModel r3 = com.artillery.ctc.C2715p.m11639y(r4)
                com.artillery.ctc.C2715p.m11635k(r4, r3)
                goto L5d
            L51:
                java.lang.Object r3 = r6.m95608c()
                r3.getClass()
                byte[] r3 = (byte[]) r3
                r4.m11657o(r3)
            L5d:
                java.lang.Object r3 = r6.m95609d()
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                if (r3 == 0) goto L6e
                com.artillery.ctc.p r3 = com.artillery.ctc.C2715p.this
                r3.m11644L()
            L6e:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "是否最后一包 -> "
                r3.<init>(r4)
                java.lang.Object r6 = r6.m95609d()
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                r3.append(r6)
                java.lang.String r6 = r3.toString()
                r3 = 0
                com.artillery.ctc.AbstractC2712m.m11518d(r6, r3, r2, r3)
                goto L28
            L8b:
                xn.e0 r6 = p739xn.C20221e0.f100007a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artillery.ctc.C2715p.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f12854a = new c();

        /* JADX INFO: renamed from: b */
        public static final C2715p f12855b = new C2715p(null);

        /* JADX INFO: renamed from: a */
        public final C2715p m11668a() {
            return f12855b;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$d */
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f12856h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12857i;

        /* JADX INFO: renamed from: k */
        public int f12859k;

        public d(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f12857i = obj;
            this.f12859k |= Integer.MIN_VALUE;
            return C2715p.this.m11648a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$e */
    public static final class e extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12860h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l f12861i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f12862j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC16567l interfaceC16567l, String str, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12861i = interfaceC16567l;
            this.f12862j = str;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new e(this.f12861i, this.f12862j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12860h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            this.f12861i.invoke(this.f12862j);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$f */
    public static final class f extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12863h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l f12864i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Exception f12865j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC16567l interfaceC16567l, Exception exc, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12864i = interfaceC16567l;
            this.f12865j = exc;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new f(this.f12864i, this.f12865j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12863h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            InterfaceC16567l interfaceC16567l = this.f12864i;
            String message = this.f12865j.getMessage();
            if (message == null) {
                message = "";
            }
            interfaceC16567l.invoke(message);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$g */
    public static final class g extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ OverseasConfigModel f12866f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C2715p f12867g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Audio2TextBodyRaw f12868h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(OverseasConfigModel overseasConfigModel, C2715p c2715p, Audio2TextBodyRaw audio2TextBodyRaw) {
            super(1);
            this.f12866f = overseasConfigModel;
            this.f12867g = c2715p;
            this.f12868h = audio2TextBodyRaw;
        }

        /* JADX INFO: renamed from: b */
        public final void m11671b(C15935b c15935b) {
            c15935b.getClass();
            AbstractC15934a.m81385e(c15935b, "ak", this.f12866f.getAk(), false, 4, null);
            AbstractC15934a.m81385e(c15935b, "sn", this.f12866f.getSn(), false, 4, null);
            AbstractC15934a.m81385e(c15935b, C11807bt.f67003N, this.f12867g.m11650e(this.f12868h.language), false, 4, null);
            c15935b.m81413G(AbstractC13034k.m70195a(this.f12868h.rawFile, C15936c.f84447a.m81420c()));
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11671b((C15935b) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$h */
    public static final class h extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12869h;

        public h(InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2715p.this.new h(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12869h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2715p.this.m11644L();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final i f12871f = new i();

        public i() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1311g invoke() {
            return C1314j.m7104b(Integer.MAX_VALUE, null, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$j */
    public static final class j extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final j f12872f = new j();

        public j() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$k */
    public static final class k extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final k f12873f = new k();

        public k() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC20877n0 invoke() {
            return C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$l */
    public static final class l extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final l f12874f = new l();

        public l() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11676b(String str) {
            str.getClass();
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11676b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$m */
    public static final class m extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12875h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f12877j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC16567l f12878k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12877j = str;
            this.f12878k = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2715p.this.new m(this.f12877j, this.f12878k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12875h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                C2715p.this.f12848n = PathUtils.getExternalAppCachePath() + "/app_logs/asr_" + System.currentTimeMillis() + ".pcm";
                C2715p.this.f12845k = 0L;
                C2708i.b bVar = C2708i.f12386d;
                KeyResult keyResultM11276f = bVar.m11281a().m11276f();
                C2715p c2715p = C2715p.this;
                String string = UUID.randomUUID().toString();
                string.getClass();
                c2715p.f12841g = C19606c0.m93824Q(string, "-", "", false, 4, null);
                C2715p c2715p2 = C2715p.this;
                C13024a c13024a = C13024a.f73492a;
                String str = c2715p2.f12841g;
                if (str == null) {
                    str = "";
                }
                c2715p2.f12842h = c13024a.m70173a(str, AbstractC2716q.a.f12923b.m11691a(), keyResultM11276f, "", bVar.m11281a().m11276f().getOverseasConfig().getAk(), AbstractC2590a.a.f12162b.m10956a());
                bVar.m11281a().m11276f().getOverseasConfig();
                C2715p.this.f12849o = C2715p.this.m11650e(this.f12877j);
                C2715p.this.f12850p = this.f12878k;
            } catch (Exception e10) {
                e10.printStackTrace();
                AbstractC2712m.m11518d(C20221e0.f100007a.toString(), null, 1, null);
                this.f12878k.invoke("{\"RecognitionStatus\":\"Failed\",\"DisplayText\":\"\"}");
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$n */
    public static final class n extends AbstractC2010a implements InterfaceC20863k0 {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16567l f12879b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(InterfaceC20863k0.a aVar, InterfaceC16567l interfaceC16567l) {
            super(aVar);
            this.f12879b = interfaceC16567l;
        }

        @Override // p766yo.InterfaceC20863k0
        /* JADX INFO: renamed from: A0 */
        public void mo11678A0(InterfaceC2018i interfaceC2018i, Throwable th2) {
            AbstractC2712m.m11521g("协程异常: " + th2.getMessage(), "startText2Speech");
            this.f12879b.invoke("{\"code\":500,\"path\":\"\"}");
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$o */
    public static final class o extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final o f12880f = new o();

        public o() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11679b(Throwable th2) {
            if (th2 == null) {
                AbstractC2712m.m11521g("协程正常结束", "startText2Speech");
                return;
            }
            AbstractC2712m.m11521g("协程异常结束: " + th2, "startText2Speech");
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11679b((Throwable) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$p */
    public static final class p extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12881h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f12882i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2715p f12883j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f12884k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC16567l f12885l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str, C2715p c2715p, String str2, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12882i = str;
            this.f12883j = c2715p;
            this.f12884k = str2;
            this.f12885l = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((p) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new p(this.f12882i, this.f12883j, this.f12884k, this.f12885l, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            String str = null;
            if (this.f12881h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (this.f12882i.length() == 0) {
                AbstractC2712m.m11521g("text is isEmpty", "startText2Speech");
                return C20221e0.f100007a;
            }
            C2715p c2715p = this.f12883j;
            String string = UUID.randomUUID().toString();
            string.getClass();
            c2715p.f12844j = C19606c0.m93824Q(string, "-", "", false, 4, null);
            C2708i.b bVar = C2708i.f12386d;
            KeyResult keyResultM11276f = bVar.m11281a().m11276f();
            C2715p c2715p2 = this.f12883j;
            C13024a c13024a = C13024a.f73492a;
            String str2 = c2715p2.f12844j;
            if (str2 == null) {
                str2 = "";
            }
            c2715p2.f12843i = c13024a.m70173a(str2, AbstractC2716q.b.f12924b.m11691a(), keyResultM11276f, "", keyResultM11276f.getOverseasConfig().getAk(), AbstractC2590a.a.f12162b.m10956a());
            OverseasConfigModel overseasConfig = bVar.m11281a().m11276f().getOverseasConfig();
            URL url = new URL(BNWebViewClient.URL_HTTPS_PREFIX + overseasConfig.getSn() + ".tts.speech.microsoft.com/cognitiveservices/v1");
            File file = new File(PathUtils.join(PathUtils.getInternalAppCachePath(), "speech/" + System.currentTimeMillis() + ".wav"));
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            AbstractC2712m.m11521g("languageStr=" + this.f12883j.m11650e(this.f12884k), "startText2Speech");
            AbstractC2712m.m11521g("language2LanguageVoiceName = " + this.f12883j.m11661u(this.f12884k), "startText2Speech");
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Ocp-Apim-Subscription-Key", overseasConfig.getAk());
            httpURLConnection.setRequestProperty("Content-Type", "application/ssml+xml");
            httpURLConnection.setRequestProperty("X-Microsoft-OutputFormat", "ogg-16khz-16bit-mono-opus");
            httpURLConnection.setRequestProperty("User-Agent", "AzureTTSClient");
            httpURLConnection.setDoOutput(true);
            String strM94005n = C19633v.m94005n("\n            <speak version='1.0' xml:lang='en-US'>\n              <voice xml:lang='en-US' xml:gender='Female' name='" + this.f12883j.m11661u(this.f12884k) + "'>\n                " + this.f12882i + "\n              </voice>\n            </speak>\n        ");
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                Charset charset = C19605c.f98122b;
                byte[] bytes = strM94005n.getBytes(charset);
                bytes.getClass();
                outputStream.write(bytes);
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(outputStream, null);
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200) {
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream != null) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, charset), 8192);
                        try {
                            String strM78142e = C15113q.m78142e(bufferedReader);
                            C15099c.m78093a(bufferedReader, null);
                            str = strM78142e;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                C15099c.m78093a(bufferedReader, th2);
                                throw th3;
                            }
                        }
                    }
                    throw new IOException("TTS request failed. ResponseCode=" + responseCode + ", Error=" + str);
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        inputStream.getClass();
                        C15098b.m78091b(inputStream, fileOutputStream, 0, 2, null);
                        C15099c.m78093a(fileOutputStream, null);
                        C15099c.m78093a(inputStream, null);
                        System.out.println((Object) ("TTS succeeded, audio saved to " + file.getAbsolutePath()));
                        String str3 = this.f12883j.f12843i;
                        c13024a.m70174b(str3 == null ? "" : str3, null, C13431b.m71958e(this.f12882i.length()), null, null);
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("path", file.getAbsolutePath());
                        String string2 = jsonObject.toString();
                        string2.getClass();
                        AbstractC2712m.m11521g(string2, "startText2Speech");
                        InterfaceC16567l interfaceC16567l = this.f12885l;
                        String string3 = jsonObject.toString();
                        string3.getClass();
                        interfaceC16567l.invoke(string3);
                        return C20221e0.f100007a;
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            C15099c.m78093a(fileOutputStream, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        C15099c.m78093a(inputStream, th6);
                        throw th7;
                    }
                }
            } catch (Throwable th8) {
                try {
                    throw th8;
                } catch (Throwable th9) {
                    C15099c.m78093a(outputStream, th8);
                    throw th9;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$q */
    public static final class q extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f12886h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12887i;

        /* JADX INFO: renamed from: k */
        public int f12889k;

        public q(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f12887i = obj;
            this.f12889k |= Integer.MIN_VALUE;
            return C2715p.this.m11649b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$r */
    public static final class r extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12890h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l f12891i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12891i = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((r) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new r(this.f12891i, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12890h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            AbstractC2712m.m11521g("文本不能为空", "text2AudioOverseasHttp");
            this.f12891i.invoke("");
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$s */
    public static final class s extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12892h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OverseasConfigModel f12893i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Text2AudioSilkyBody f12894j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2715p f12895k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC16567l f12896l;

        /* JADX INFO: renamed from: com.artillery.ctc.p$s$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12897h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f12898i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC16567l f12899j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12898i = str;
                this.f12899j = interfaceC16567l;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12898i, this.f12899j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12897h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                AbstractC2712m.m11521g("text2Audio result = " + this.f12898i, "text2AudioOverseasHttp");
                this.f12899j.invoke(this.f12898i);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.p$s$b */
        public static final class b extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ OverseasConfigModel f12900f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ Text2AudioSilkyBody f12901g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ C2715p f12902h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OverseasConfigModel overseasConfigModel, Text2AudioSilkyBody text2AudioSilkyBody, C2715p c2715p) {
                super(1);
                this.f12900f = overseasConfigModel;
                this.f12901g = text2AudioSilkyBody;
                this.f12902h = c2715p;
            }

            /* JADX INFO: renamed from: b */
            public final void m11684b(C15935b c15935b) {
                String str;
                c15935b.getClass();
                AbstractC15934a.m81385e(c15935b, "ak", this.f12900f.getAk(), false, 4, null);
                AbstractC15934a.m81385e(c15935b, "sn", this.f12900f.getSn(), false, 4, null);
                C20232n c20232n = new C20232n(TextBundle.TEXT_ENTRY, this.f12901g.text);
                Text2AudioSilkyConfig text2AudioSilkyConfig = this.f12901g.config;
                String strM11650e = (text2AudioSilkyConfig == null || (str = text2AudioSilkyConfig.language) == null) ? null : this.f12902h.m11650e(str);
                if (strM11650e == null) {
                    strM11650e = "";
                }
                if (strM11650e.length() == 0) {
                    strM11650e = "zh-CN";
                }
                c15935b.m81408B(C20795m0.m97644j(c20232n, new C20232n(C11807bt.f67003N, strM11650e)));
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11684b((C15935b) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(OverseasConfigModel overseasConfigModel, Text2AudioSilkyBody text2AudioSilkyBody, C2715p c2715p, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12893i = overseasConfigModel;
            this.f12894j = text2AudioSilkyBody;
            this.f12895k = c2715p;
            this.f12896l = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((s) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new s(this.f12893i, this.f12894j, this.f12895k, this.f12896l, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12892h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C15935b c15935bM9163f = C2158a.m9163f(C2591b.f12163a.m10961e("tts"), null, new b(this.f12893i, this.f12894j, this.f12895k), 2, null);
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79901j(String.class));
                Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(String.class)), responseExecute);
                    if (objMo73705a == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    String str = (String) objMo73705a;
                    AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                    a aVar = new a(str, this.f12896l, null);
                    this.f12892h = 1;
                    if (C20842g.m97842g(abstractC20875m2M97805c, aVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                    return null;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$t */
    public static final class t extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12903h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Exception f12904i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12905j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(Exception exc, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12904i = exc;
            this.f12905j = interfaceC16567l;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((t) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new t(this.f12904i, this.f12905j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12903h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            AbstractC2712m.m11521g("Exception = " + this.f12904i.getStackTrace(), "text2AudioOverseas");
            this.f12905j.invoke("");
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$u */
    public static final class u extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12906h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12907i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f12908j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Text2MusicBody f12909k;

        /* JADX INFO: renamed from: com.artillery.ctc.p$u$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12910h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f12911i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f12912j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f12913k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f12914l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12912j = str;
                this.f12913k = obj;
                this.f12914l = interfaceC16567l;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                a aVar = new a(this.f12912j, this.f12913k, this.f12914l, interfaceC2014e);
                aVar.f12911i = obj;
                return aVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12910h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f12911i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15935b c15935b = new C15935b();
                String str = this.f12912j;
                Object obj2 = this.f12913k;
                InterfaceC16567l interfaceC16567l = this.f12914l;
                c15935b.m81405u(str);
                c15935b.mo81404t(EnumC15937d.POST);
                c15935b.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15935b.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15935b);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935b.m81395k(), C15512k0.m79896e(String.class));
                Response responseExecute = c15935b.m81394j().newCall(c15935b.mo81390f()).execute();
                try {
                    return (String) C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79896e(String.class)), responseExecute);
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                    return null;
                }
            }
        }

        /* JADX INFO: renamed from: com.artillery.ctc.p$u$b */
        public static final class b extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ OverseasConfigModel f12915f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ Text2MusicBody f12916g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OverseasConfigModel overseasConfigModel, Text2MusicBody text2MusicBody) {
                super(1);
                this.f12915f = overseasConfigModel;
                this.f12916g = text2MusicBody;
            }

            /* JADX INFO: renamed from: b */
            public final void m11688b(C15935b c15935b) {
                c15935b.getClass();
                AbstractC15934a.m81385e(c15935b, "ak", this.f12915f.getAk(), false, 4, null);
                AbstractC15934a.m81385e(c15935b, "sn", this.f12915f.getSn(), false, 4, null);
                c15935b.m81407A(new Gson().toJson(this.f12916g));
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11688b((C15935b) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(InterfaceC16567l interfaceC16567l, Text2MusicBody text2MusicBody, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12908j = interfaceC16567l;
            this.f12909k = text2MusicBody;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((u) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            u uVar = new u(this.f12908j, this.f12909k, interfaceC2014e);
            uVar.f12907i = obj;
            return uVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12906h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f12907i;
                    OverseasConfigModel azureConfig = C2708i.f12386d.m11281a().m11276f().getAzureConfig();
                    C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new a(C2591b.f12163a.m10961e("generate_audio"), null, new b(azureConfig, this.f12909k), null), 2, null));
                    this.f12906h = 1;
                    obj = c14805a.mo76751o0(this);
                    if (obj == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f12908j.invoke((String) obj);
            } catch (Exception e10) {
                e10.printStackTrace();
                this.f12908j.invoke("");
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$v */
    public static final class v extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12917h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l f12918i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TranslateBody f12919j;

        /* JADX INFO: renamed from: com.artillery.ctc.p$v$a */
        public static final class a extends AbstractC15528u implements InterfaceC16567l {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ OverseasConfigModel f12920f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ TranslateBody f12921g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OverseasConfigModel overseasConfigModel, TranslateBody translateBody) {
                super(1);
                this.f12920f = overseasConfigModel;
                this.f12921g = translateBody;
            }

            /* JADX INFO: renamed from: b */
            public final void m11690b(C15935b c15935b) {
                c15935b.getClass();
                AbstractC15934a.m81385e(c15935b, "ak", this.f12920f.getAk(), false, 4, null);
                AbstractC15934a.m81385e(c15935b, "sn", this.f12920f.getSn(), false, 4, null);
                String json = new Gson().toJson(this.f12921g);
                json.getClass();
                c15935b.m81407A(AbstractC2712m.m11517c(json, "type", "tid"));
            }

            @Override // no.InterfaceC16567l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m11690b((C15935b) obj);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(InterfaceC16567l interfaceC16567l, TranslateBody translateBody, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12918i = interfaceC16567l;
            this.f12919j = translateBody;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((v) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new v(this.f12918i, this.f12919j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f12917h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                C15935b c15935bM9163f = C2158a.m9163f("https://swapi.yueqizhixiang.com/dmp/llm/translate-1", null, new a(C2708i.f12386d.m11281a().m11276f().getAzureConfig(), this.f12919j), 2, null);
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79901j(String.class));
                Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
                try {
                    try {
                        try {
                            Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(String.class)), responseExecute);
                            if (objMo73705a == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            String str = (String) objMo73705a;
                            int length = str.length();
                            InterfaceC16567l interfaceC16567l = this.f12918i;
                            if (length == 0) {
                                interfaceC16567l.invoke("");
                            } else {
                                interfaceC16567l.invoke(str);
                            }
                            return C20221e0.f100007a;
                        } catch (CancellationException e10) {
                            throw e10;
                        }
                    } catch (Throwable th2) {
                        throw new ConvertException(responseExecute, "An unexpected error occurred in the converter", th2, null, 8, null);
                    }
                } catch (NetException e11) {
                    throw e11;
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                this.f12918i.invoke("");
            }
        }
    }

    public C2715p() {
        EnumC20229k enumC20229k = EnumC20229k.NONE;
        this.f12835a = C20228j.m95604b(enumC20229k, k.f12873f);
        this.f12836b = C20228j.m95604b(enumC20229k, i.f12871f);
        this.f12837c = C20228j.m95604b(enumC20229k, j.f12872f);
        this.f12839e = new AsrSilkyModel("zh-CN", null, null, 0, null, null, null, 0, 254, null);
        C20852i.m97865d(m11641F(), C20834e1.m97804b(), null, new a(null), 2, null);
        this.f12846l = new AsrSilkyModel(null, null, null, 0, null, null, null, 0, 255, null);
        this.f12848n = "";
        this.f12849o = "";
        this.f12850p = l.f12874f;
    }

    /* JADX INFO: renamed from: B */
    public final InterfaceC1311g m11640B() {
        return (InterfaceC1311g) this.f12836b.getValue();
    }

    /* JADX INFO: renamed from: F */
    public final InterfaceC20877n0 m11641F() {
        return (InterfaceC20877n0) this.f12835a.getValue();
    }

    /* JADX INFO: renamed from: I */
    public final boolean m11642I() {
        return false;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m11643K() {
        return C2708i.f12386d.m11281a().m11276f().getOverseasConfig().isEmpty();
    }

    /* JADX INFO: renamed from: L */
    public final void m11644L() throws JSONException {
        String strM11665z = m11665z();
        WebSocket webSocket = this.f12838d;
        AbstractC2712m.m11518d("发送最后完成包 -> " + (webSocket != null ? Boolean.valueOf(webSocket.send(strM11665z)) : null), null, 1, null);
    }

    /* JADX INFO: renamed from: N */
    public final void m11645N() {
        String string;
        C2708i.b bVar = C2708i.f12386d;
        KeyResult keyResultM11276f = bVar.m11281a().m11276f();
        String string2 = UUID.randomUUID().toString();
        string2.getClass();
        String strM93824Q = C19606c0.m93824Q(string2, "-", "", false, 4, null);
        this.f12841g = strM93824Q;
        this.f12842h = C13024a.f73492a.m70173a(strM93824Q == null ? "" : strM93824Q, AbstractC2716q.a.f12923b.m11691a(), keyResultM11276f, "", bVar.m11281a().m11276f().getOverseasConfig().getAk(), AbstractC2590a.a.f12162b.m10956a());
        OverseasConfigModel overseasConfig = bVar.m11281a().m11276f().getOverseasConfig();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient okHttpClientBuild = builder.connectTimeout(30L, timeUnit).readTimeout(60L, timeUnit).writeTimeout(30L, timeUnit).build();
        String str = (BNWebViewClient.URL_HTTPS_PREFIX + overseasConfig.getSn() + ".stt.speech.microsoft.com/speech/recognition/conversation/cognitiveservices/v1") + "?language=" + this.f12849o + "&format=detailed";
        File file = new File(this.f12848n);
        if (!file.exists()) {
            System.out.println((Object) ("PCM 文件不存在 → " + file.getAbsolutePath()));
        }
        try {
            Response responseExecute = okHttpClientBuild.newCall(new Request.Builder().url(str).header("Ocp-Apim-Subscription-Key", overseasConfig.getAk()).header("Content-Type", "audio/pcm").post(RequestBody.Companion.create(file, MediaType.Companion.get("audio/pcm"))).build()).execute();
            try {
                ResponseBody responseBodyBody = responseExecute.body();
                Object objM70199c = AbstractC13035l.m70199c(responseBodyBody != null ? responseBodyBody.string() : null, Map.class);
                objM70199c.getClass();
                LinkedTreeMap linkedTreeMap = (LinkedTreeMap) objM70199c;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("reason", "RecognizedSpeech");
                for (Map.Entry entry : linkedTreeMap.entrySet()) {
                    entry.getClass();
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof Number) {
                        String lowerCase = key.toString().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        jsonObject.addProperty(lowerCase, Long.valueOf(((Number) value).longValue()));
                    } else if (value instanceof Boolean) {
                        String lowerCase2 = key.toString().toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        jsonObject.addProperty(lowerCase2, (Boolean) value);
                    } else if (value instanceof String) {
                        String lowerCase3 = key.toString().toLowerCase(Locale.ROOT);
                        lowerCase3.getClass();
                        jsonObject.addProperty(lowerCase3, (String) value);
                    } else {
                        jsonObject.addProperty(key.toString(), new Gson().toJson(value));
                    }
                }
                V v10 = linkedTreeMap.get("DisplayText");
                if (v10 == 0 || (string = v10.toString()) == null) {
                    string = "";
                }
                jsonObject.addProperty(TextBundle.TEXT_ENTRY, string);
                jsonObject.addProperty("resultId", "");
                InterfaceC16567l interfaceC16567l = this.f12850p;
                String strM70201e = AbstractC13035l.m70201e(jsonObject);
                strM70201e.getClass();
                interfaceC16567l.invoke(strM70201e);
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(responseExecute, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(responseExecute, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            System.out.println((Object) ("语音识别失败：" + e10.getMessage()));
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m11646O() {
    }

    /* JADX INFO: renamed from: P */
    public final void m11647P() {
        m11646O();
        BufferedOutputStream bufferedOutputStream = this.f12847m;
        if (bufferedOutputStream != null) {
            bufferedOutputStream.flush();
        }
        BufferedOutputStream bufferedOutputStream2 = this.f12847m;
        if (bufferedOutputStream2 != null) {
            bufferedOutputStream2.close();
        }
        this.f12840f = false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c5, code lost:
    
        if (p766yo.C20842g.m97842g(r3, r6, r4) == r5) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fa, code lost:
    
        if (p766yo.C20842g.m97842g(r3, r6, r4) == r5) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00fc, code lost:
    
        return r5;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11648a(Audio2TextBodyRaw audio2TextBodyRaw, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) throws Throwable {
        d dVar;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f12859k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f12859k = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object obj = dVar.f12857i;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f12859k;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                C2708i.b bVar = C2708i.f12386d;
                bVar.m11281a().m11276f();
                OverseasConfigModel azureConfig = bVar.m11281a().m11276f().getAzureConfig();
                if (azureConfig.isEmpty()) {
                    interfaceC16567l.invoke("");
                    return C20221e0.f100007a;
                }
                C15935b c15935bM9163f = C2158a.m9163f("https://swapi.yueqizhixiang.com/dmp/mvoice/pro_api", null, new g(azureConfig, this, audio2TextBodyRaw), 2, null);
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935bM9163f.m81395k(), C15512k0.m79901j(String.class));
                Response responseExecute = c15935bM9163f.m81394j().newCall(c15935bM9163f.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(String.class)), responseExecute);
                    if (objMo73705a == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    String str = (String) objMo73705a;
                    AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                    e eVar = new e(interfaceC16567l, str, null);
                    dVar.f12856h = interfaceC16567l;
                    dVar.f12859k = 1;
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    throw new ConvertException(responseExecute, "An unexpected error occurred in the converter", th2, null, 8, null);
                }
            } else if (i11 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            AbstractC20875m2 abstractC20875m2M97805c2 = C20834e1.m97805c();
            f fVar = new f(interfaceC16567l, e12, null);
            dVar.f12856h = null;
            dVar.f12859k = 2;
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
    
        if (p766yo.C20842g.m97842g(r11, r0, r6) == r7) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b7, code lost:
    
        if (p766yo.C20842g.m97842g(r1, r2, r6) == r7) goto L39;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11649b(Text2AudioSilkyBody text2AudioSilkyBody, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) throws Throwable {
        q qVar;
        InterfaceC16567l interfaceC16567l2;
        if (interfaceC2014e instanceof q) {
            qVar = (q) interfaceC2014e;
            int i10 = qVar.f12889k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f12889k = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(interfaceC2014e);
            }
        } else {
            qVar = new q(interfaceC2014e);
        }
        q qVar2 = qVar;
        Object obj = qVar2.f12887i;
        Object objM10689f = C2524c.m10689f();
        int i11 = qVar2.f12889k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            try {
                if (text2AudioSilkyBody.text.length() == 0) {
                    AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                    r rVar = new r(interfaceC16567l, null);
                    qVar2.f12886h = interfaceC16567l;
                    qVar2.f12889k = 1;
                    if (C20842g.m97842g(abstractC20875m2M97805c, rVar, qVar2) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    OverseasConfigModel azureConfig = C2708i.f12386d.m11281a().m11276f().getAzureConfig();
                    if (azureConfig.isEmpty()) {
                        AbstractC2712m.m11521g("没有找到AzureConfig", "text2AudioOverseasHttp");
                        interfaceC16567l.invoke("");
                        return C20221e0.f100007a;
                    }
                    AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                    s sVar = new s(azureConfig, text2AudioSilkyBody, this, interfaceC16567l, null);
                    qVar2.f12886h = interfaceC16567l;
                    qVar2.f12889k = 2;
                }
            } catch (Exception e10) {
                e = e10;
                interfaceC16567l2 = interfaceC16567l;
                e.printStackTrace();
                AbstractC20875m2 abstractC20875m2M97805c2 = C20834e1.m97805c();
                t tVar = new t(e, interfaceC16567l2, null);
                qVar2.f12886h = null;
                qVar2.f12889k = 3;
            }
        } else if (i11 == 1 || i11 == 2) {
            InterfaceC16567l interfaceC16567l3 = (InterfaceC16567l) qVar2.f12886h;
            try {
                C20234p.m95621b(obj);
            } catch (Exception e11) {
                e = e11;
                interfaceC16567l2 = interfaceC16567l3;
                e.printStackTrace();
                AbstractC20875m2 abstractC20875m2M97805c3 = C20834e1.m97805c();
                t tVar2 = new t(e, interfaceC16567l2, null);
                qVar2.f12886h = null;
                qVar2.f12889k = 3;
            }
        } else {
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: e */
    public final String m11650e(String str) {
        Language languageM11034of = Language.Companion.m11034of(str);
        String fullCode = languageM11034of != null ? languageM11034of.getFullCode() : null;
        if (fullCode == null) {
            fullCode = "";
        }
        return fullCode.length() == 0 ? str : fullCode;
    }

    /* JADX INFO: renamed from: f */
    public final void m11651f() {
        C20852i.m97865d(m11641F(), C20834e1.m97804b(), null, new h(null), 2, null);
    }

    /* JADX INFO: renamed from: g */
    public final void m11652g(AsrSilkyModel asrSilkyModel) throws JSONException {
        OverseasConfigModel azureConfig = C2708i.f12386d.m11281a().m11276f().getAzureConfig();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "START");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ak", azureConfig.getAk());
        jSONObject2.put("sn", azureConfig.getSn());
        jSONObject2.put(C11807bt.f67003N, m11650e(asrSilkyModel.language));
        C20221e0 c20221e0 = C20221e0.f100007a;
        jSONObject.put("data", jSONObject2);
        AbstractC2712m.m11518d("第一帧 => " + jSONObject, null, 1, null);
        WebSocket webSocket = this.f12838d;
        if (webSocket != null) {
            String string = jSONObject.toString();
            string.getClass();
            webSocket.send(string);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m11653h(Text2MusicBody text2MusicBody, InterfaceC16567l interfaceC16567l) {
        text2MusicBody.getClass();
        interfaceC16567l.getClass();
        try {
            C20852i.m97865d(m11641F(), C20834e1.m97804b(), null, new u(interfaceC16567l, text2MusicBody, null), 2, null);
        } catch (Exception unused) {
            interfaceC16567l.invoke("");
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m11654i(TranslateBody translateBody, InterfaceC16567l interfaceC16567l) {
        translateBody.getClass();
        interfaceC16567l.getClass();
        try {
            C20852i.m97865d(m11641F(), C20834e1.m97804b(), null, new v(interfaceC16567l, translateBody, null), 2, null);
        } catch (Exception unused) {
            interfaceC16567l.invoke("");
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m11655m(String str, String str2, InterfaceC16567l interfaceC16567l) {
        str.getClass();
        str2.getClass();
        interfaceC16567l.getClass();
        if (m11642I()) {
            return;
        }
        if (m11643K()) {
            AbstractC2712m.m11521g("configEmpty", "startText2Speech");
            interfaceC16567l.invoke("");
            return;
        }
        AbstractC2712m.m11521g("language = " + str + ", text => " + str2, "startText2Speech");
        C20852i.m97865d(m11641F(), C20834e1.m97804b().mo6503f1(new n(InterfaceC20863k0.f102079o1, interfaceC16567l)), null, new p(str2, this, str, interfaceC16567l, null), 2, null).mo76749h1(o.f12880f);
    }

    /* JADX INFO: renamed from: n */
    public final void m11656n(String str, InterfaceC16567l interfaceC16567l) {
        str.getClass();
        interfaceC16567l.getClass();
        if (m11642I()) {
            interfaceC16567l.invoke("");
        } else if (m11643K()) {
            interfaceC16567l.invoke("");
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m11657o(byte[] bArr) {
        bArr.getClass();
        WebSocket webSocket = this.f12838d;
        if (webSocket != null) {
            C18241o c18241oM88744f = C18241o.a.m88744f(C18241o.f93358d, bArr, 0, 0, 3, null);
            AbstractC2712m.m11518d("status => " + webSocket.send(c18241oM88744f) + ", 实时语音发送第二帧" + System.currentTimeMillis() + ", 发送数据 sendMiddleFrame:" + c18241oM88744f, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m11658p(byte[] bArr, boolean z10) {
        bArr.getClass();
        if (m11642I() || m11643K()) {
            return;
        }
        m11659q(bArr, this.f12848n);
        this.f12845k += (long) bArr.length;
        if (z10) {
            m11647P();
            m11645N();
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m11659q(byte[] bArr, String str) {
        File parentFile;
        bArr.getClass();
        str.getClass();
        if (bArr.length == 0) {
            return false;
        }
        File file = new File(str);
        try {
            File parentFile2 = file.getParentFile();
            Boolean boolValueOf = parentFile2 != null ? Boolean.valueOf(parentFile2.exists()) : null;
            boolValueOf.getClass();
            if (!boolValueOf.booleanValue() && (parentFile = file.getParentFile()) != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(fileOutputStream, null);
                return true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: s */
    public final AsrSilkyModel m11660s() {
        return this.f12839e;
    }

    /* JADX INFO: renamed from: u */
    public final String m11661u(String str) {
        Language languageM11034of = Language.Companion.m11034of(str);
        String voiceName = languageM11034of != null ? languageM11034of.getVoiceName() : null;
        if (voiceName == null) {
            voiceName = "";
        }
        return voiceName.length() == 0 ? str : voiceName;
    }

    /* JADX INFO: renamed from: v */
    public final void m11662v(AsrSilkyModel asrSilkyModel) {
        asrSilkyModel.getClass();
        this.f12839e = asrSilkyModel;
    }

    /* JADX INFO: renamed from: w */
    public final void m11663w(String str, String str2, InterfaceC16567l interfaceC16567l) {
        str.getClass();
        str2.getClass();
        interfaceC16567l.getClass();
        if (!m11642I() && m11643K()) {
            interfaceC16567l.invoke("");
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m11664x(String str, InterfaceC16567l interfaceC16567l) {
        str.getClass();
        interfaceC16567l.getClass();
        if (m11642I()) {
            return;
        }
        if (m11643K()) {
            interfaceC16567l.invoke("");
        } else {
            C20852i.m97865d(m11641F(), null, null, new m(str, interfaceC16567l, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: z */
    public final String m11665z() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "FINISH");
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: com.artillery.ctc.p$b */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final C2715p m11667a() {
            return c.f12854a.m11668a();
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ C2715p(C15509j c15509j) {
        this();
    }
}
