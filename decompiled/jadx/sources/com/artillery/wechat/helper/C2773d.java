package com.artillery.wechat.helper;

import android.os.SystemClock;
import android.util.Base64;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.wechat.AbstractC2745c;
import com.artillery.wechat.C2760e;
import com.artillery.wechat.C2765f;
import com.artillery.wechat.C2766g;
import com.artillery.wechat.base.MediaConst;
import com.artillery.wechat.diagnostics.C2749c;
import com.artillery.wechat.exts.AbstractC2762a;
import com.artillery.wechat.exts.AbstractC2763b;
import com.artillery.wechat.exts.BasicTypeExtsKt;
import com.artillery.wechat.exts.SerializationExtsKt;
import com.artillery.wechat.helper.C2773d;
import com.artillery.wechat.model.AccountTokenResult;
import com.artillery.wechat.model.AudioFile2TextBody;
import com.artillery.wechat.model.AudioJson2TextBody;
import com.artillery.wechat.model.BWrapResult;
import com.artillery.wechat.model.ChatRoomInfoDetailBody;
import com.artillery.wechat.model.CheckOnlineResult;
import com.artillery.wechat.model.ContractDetailBody;
import com.artillery.wechat.model.DataStr;
import com.artillery.wechat.model.DownloadImageCDNBody;
import com.artillery.wechat.model.DownloadVideoBody;
import com.artillery.wechat.model.DownloadVoiceBody;
import com.artillery.wechat.model.InitBody;
import com.artillery.wechat.model.Language;
import com.artillery.wechat.model.LoginCheckBody;
import com.artillery.wechat.model.LoginQrCodeBody;
import com.artillery.wechat.model.MessageBody;
import com.artillery.wechat.model.MessageImageBody;
import com.artillery.wechat.model.MessageSyncBody;
import com.artillery.wechat.model.MessageSyncResult;
import com.artillery.wechat.model.MessageType;
import com.artillery.wechat.model.MessageVoiceBody;
import com.artillery.wechat.model.ProxyResult;
import com.artillery.wechat.model.QueryQRData;
import com.artillery.wechat.model.QueryQRResult;
import com.artillery.wechat.model.ReceiveType;
import com.artillery.wechat.model.ResultKt;
import com.artillery.wechat.model.SetProxyBody;
import com.artillery.wechat.model.WxAccountStatus;
import com.artillery.wechat.model.WxImageMessage;
import com.artillery.wechat.model.WxLocationInfo;
import com.artillery.wechat.model.WxLoginRecord;
import com.artillery.wechat.model.WxMessage;
import com.artillery.wechat.model.WxRedPacketInfo;
import com.artillery.wechat.model.WxTransferInfo;
import com.artillery.wechat.model.WxVoiceMessage;
import com.artillery.wechat.verification.C2872d;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.p259uc.crashsdk.export.CrashStatKey;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.baidu.location.BaiduLocationProvider;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.net.ssl.SSLException;
import jo.C15099c;
import jo.C15108l;
import jp.C15114a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15526s;
import mq.C16369a;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import np.AbstractC16581b;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16590f0;
import np.C16601l;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p035bp.C2030f;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p291dq.C13222b;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p409j8.C14792n;
import p490n6.C16412h0;
import p508o6.C16666h;
import p614rp.C18248r0;
import p614rp.C18264z0;
import p687vo.C19604b0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p713wo.C19781c;
import p713wo.EnumC19782d;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.C20237s;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20802q;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20834e1;
import p766yo.C20847h;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p766yo.InterfaceC20905u0;
import p767yp.C20928a;
import to.C18912h;

/* JADX INFO: renamed from: com.artillery.wechat.helper.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2773d {

    /* JADX INFO: renamed from: r */
    public static final b f13165r = new b(null);

    /* JADX INFO: renamed from: s */
    public static final InterfaceC20227i f13166s = C20228j.m95604b(EnumC20229k.NONE, new InterfaceC16556a() { // from class: i8.e
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2773d.m12079h();
        }
    });

    /* JADX INFO: renamed from: a */
    public final InterfaceC20227i f13167a;

    /* JADX INFO: renamed from: b */
    public final C2813x f13168b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i f13169c;

    /* JADX INFO: renamed from: d */
    public InterfaceC20820b2 f13170d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f13171e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f13172f;

    /* JADX INFO: renamed from: g */
    public final CopyOnWriteArrayList f13173g;

    /* JADX INFO: renamed from: h */
    public final CopyOnWriteArrayList f13174h;

    /* JADX INFO: renamed from: i */
    public InterfaceC20820b2 f13175i;

    /* JADX INFO: renamed from: j */
    public final AtomicLong f13176j;

    /* JADX INFO: renamed from: k */
    public volatile a f13177k;

    /* JADX INFO: renamed from: l */
    public InterfaceC20820b2 f13178l;

    /* JADX INFO: renamed from: m */
    public int f13179m;

    /* JADX INFO: renamed from: n */
    public List f13180n;

    /* JADX INFO: renamed from: o */
    public C2817z f13181o;

    /* JADX INFO: renamed from: p */
    public InterfaceC20820b2 f13182p;

    /* JADX INFO: renamed from: q */
    public volatile boolean f13183q;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f13184a;

        /* JADX INFO: renamed from: b */
        public final String f13185b;

        /* JADX INFO: renamed from: c */
        public final AccountTokenResult f13186c;

        public a(String str, String str2, AccountTokenResult accountTokenResult) {
            str.getClass();
            str2.getClass();
            accountTokenResult.getClass();
            this.f13184a = str;
            this.f13185b = str2;
            this.f13186c = accountTokenResult;
        }

        /* JADX INFO: renamed from: a */
        public final String m12165a() {
            return this.f13184a;
        }

        /* JADX INFO: renamed from: b */
        public final String m12166b() {
            return this.f13185b;
        }

        /* JADX INFO: renamed from: c */
        public final AccountTokenResult m12167c() {
            return this.f13186c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f13184a, aVar.f13184a) && C15526s.m79938b(this.f13185b, aVar.f13185b) && C15526s.m79938b(this.f13186c, aVar.f13186c);
        }

        public int hashCode() {
            return (((this.f13184a.hashCode() * 31) + this.f13185b.hashCode()) * 31) + this.f13186c.hashCode();
        }

        public String toString() {
            return "CachedAsrToken(appKey=" + this.f13184a + ", appSecret=" + this.f13185b + ", result=" + this.f13186c + ")";
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f13187a = new c();

        /* JADX INFO: renamed from: b */
        public static final C2773d f13188b = new C2773d(null);

        /* JADX INFO: renamed from: a */
        public final C2773d m12170a() {
            return f13188b;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$d */
    public static final class d extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13189a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ DownloadImageCDNBody f13190b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16567l f13191c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f13192d;

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$d$a */
        public static final class a extends AbstractC13442m implements InterfaceC16572q {

            /* JADX INFO: renamed from: a */
            public int f13193a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f13194b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC16567l f13195c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(3, interfaceC2014e);
                this.f13195c = interfaceC16567l;
            }

            @Override // no.InterfaceC16572q
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2028e interfaceC2028e, Throwable th2, InterfaceC2014e interfaceC2014e) {
                a aVar = new a(this.f13195c, interfaceC2014e);
                aVar.f13194b = th2;
                return aVar.invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f13193a != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f13195c.invoke((Throwable) this.f13194b);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$d$b */
        public static final class b implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC16567l f13196a;

            public b(InterfaceC16567l interfaceC16567l) {
                this.f13196a = interfaceC16567l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e interfaceC2014e) {
                try {
                    this.f13196a.invoke(str);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(DownloadImageCDNBody downloadImageCDNBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13190b = downloadImageCDNBody;
            this.f13191c = interfaceC16567l;
            this.f13192d = interfaceC16567l2;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new d(this.f13190b, this.f13191c, this.f13192d, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13189a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM12384d = AbstractC2799q.m12384d();
                C2766g c2766g = (C2766g) AbstractC2745c.f13045i.m11866d("api/Tools/CdnDownloadImage", new Object[0]).m11860j();
                DownloadImageCDNBody downloadImageCDNBodyCopy$default = DownloadImageCDNBody.copy$default(this.f13190b, null, null, strM12384d, 3, null);
                AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                defaultJson.m83166d();
                InterfaceC2026d interfaceC2026dM8699e = C2030f.m8699e(C20928a.m98083c(c2766g.m11989b(defaultJson.m83164b(C15114a.m78173t(DownloadImageCDNBody.Companion.serializer()), downloadImageCDNBodyCopy$default))), new a(this.f13191c, null));
                b bVar = new b(this.f13192d);
                this.f13189a = 1;
                if (interfaceC2026dM8699e.mo1397a(bVar, this) == objM10689f) {
                    return objM10689f;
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

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$e */
    public static final class e extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13197a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ DownloadVideoBody f13198b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16567l f13199c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f13200d;

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$e$a */
        public static final class a extends AbstractC13442m implements InterfaceC16572q {

            /* JADX INFO: renamed from: a */
            public int f13201a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f13202b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC16567l f13203c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(3, interfaceC2014e);
                this.f13203c = interfaceC16567l;
            }

            @Override // no.InterfaceC16572q
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2028e interfaceC2028e, Throwable th2, InterfaceC2014e interfaceC2014e) {
                a aVar = new a(this.f13203c, interfaceC2014e);
                aVar.f13202b = th2;
                return aVar.invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f13201a != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                try {
                    this.f13203c.invoke((Throwable) this.f13202b);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$e$b */
        public static final class b implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC16567l f13204a;

            public b(InterfaceC16567l interfaceC16567l) {
                this.f13204a = interfaceC16567l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e interfaceC2014e) {
                try {
                    this.f13204a.invoke(str);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(DownloadVideoBody downloadVideoBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13198b = downloadVideoBody;
            this.f13199c = interfaceC16567l;
            this.f13200d = interfaceC16567l2;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new e(this.f13198b, this.f13199c, this.f13200d, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13197a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM12384d = AbstractC2799q.m12384d();
                C2766g c2766g = (C2766g) AbstractC2745c.f13045i.m11866d("api/Tools/DownloadVideo", new Object[0]).m11860j();
                DownloadVideoBody downloadVideoBodyCopy$default = DownloadVideoBody.copy$default(this.f13198b, null, null, null, null, strM12384d, null, 47, null);
                AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                defaultJson.m83166d();
                InterfaceC2026d interfaceC2026dM8699e = C2030f.m8699e(C20928a.m98083c(c2766g.m11989b(defaultJson.m83164b(C15114a.m78173t(DownloadVideoBody.Companion.serializer()), downloadVideoBodyCopy$default))), new a(this.f13199c, null));
                b bVar = new b(this.f13200d);
                this.f13197a = 1;
                if (interfaceC2026dM8699e.mo1397a(bVar, this) == objM10689f) {
                    return objM10689f;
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

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$f */
    public static final class f extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13205a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ DownloadVoiceBody f13206b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16567l f13207c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f13208d;

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$f$a */
        public static final class a extends AbstractC13442m implements InterfaceC16572q {

            /* JADX INFO: renamed from: a */
            public int f13209a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f13210b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC16567l f13211c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(3, interfaceC2014e);
                this.f13211c = interfaceC16567l;
            }

            @Override // no.InterfaceC16572q
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2028e interfaceC2028e, Throwable th2, InterfaceC2014e interfaceC2014e) {
                a aVar = new a(this.f13211c, interfaceC2014e);
                aVar.f13210b = th2;
                return aVar.invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f13209a != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                try {
                    this.f13211c.invoke((Throwable) this.f13210b);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$f$b */
        public static final class b implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC16567l f13212a;

            public b(InterfaceC16567l interfaceC16567l) {
                this.f13212a = interfaceC16567l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e interfaceC2014e) {
                try {
                    this.f13212a.invoke(str);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(DownloadVoiceBody downloadVoiceBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13206b = downloadVoiceBody;
            this.f13207c = interfaceC16567l;
            this.f13208d = interfaceC16567l2;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new f(this.f13206b, this.f13207c, this.f13208d, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13205a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM12384d = AbstractC2799q.m12384d();
                C2766g c2766g = (C2766g) AbstractC2745c.f13045i.m11866d("api/Tools/DownloadVoice", new Object[0]).m11860j();
                DownloadVoiceBody downloadVoiceBodyCopy$default = DownloadVoiceBody.copy$default(this.f13206b, null, null, null, null, strM12384d, 15, null);
                AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                defaultJson.m83166d();
                InterfaceC2026d interfaceC2026dM8699e = C2030f.m8699e(C20928a.m98083c(c2766g.m11989b(defaultJson.m83164b(C15114a.m78173t(DownloadVoiceBody.Companion.serializer()), downloadVoiceBodyCopy$default))), new a(this.f13207c, null));
                b bVar = new b(this.f13208d);
                this.f13205a = 1;
                if (interfaceC2026dM8699e.mo1397a(bVar, this) == objM10689f) {
                    return objM10689f;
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

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$g */
    public static final class g extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13213a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f13214b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ WxMessage f13215c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f13216d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC16567l f13217e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C2773d f13218f;

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$g$a */
        public static final class a extends AbstractC13442m implements InterfaceC16572q {

            /* JADX INFO: renamed from: a */
            public int f13219a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f13220b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC16567l f13221c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(3, interfaceC2014e);
                this.f13221c = interfaceC16567l;
            }

            @Override // no.InterfaceC16572q
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2028e interfaceC2028e, Throwable th2, InterfaceC2014e interfaceC2014e) {
                a aVar = new a(this.f13221c, interfaceC2014e);
                aVar.f13220b = th2;
                return aVar.invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f13219a != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f13221c.invoke((Throwable) this.f13220b);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$g$b */
        public static final class b implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC20877n0 f13222a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC16567l f13223b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC16567l f13224c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C2773d f13225d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C2814x0 f13226e;

            public b(InterfaceC20877n0 interfaceC20877n0, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, C2773d c2773d, C2814x0 c2814x0) {
                this.f13222a = interfaceC20877n0;
                this.f13223b = interfaceC16567l;
                this.f13224c = interfaceC16567l2;
                this.f13225d = c2773d;
                this.f13226e = c2814x0;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e interfaceC2014e) {
                Object objM95611b;
                byte[] bArrM12144c;
                C2773d c2773d = this.f13225d;
                C2814x0 c2814x0 = this.f13226e;
                try {
                    C20233o.a aVar = C20233o.f100018b;
                    C2808u0 c2808u0M12451a = AbstractC2810v0.m12451a(str);
                    String str2 = "语音下载结果为空";
                    if (c2808u0M12451a == null) {
                        String strM12458b = AbstractC2810v0.m12458b(str);
                        if (strM12458b != null) {
                            str2 = strM12458b;
                        }
                        throw new IllegalStateException(str2);
                    }
                    String strM12441a = c2808u0M12451a.m12441a();
                    if (strM12441a == null || C19614g0.m93923o0(strM12441a)) {
                        String strM12442b = c2808u0M12451a.m12442b();
                        if (strM12442b == null || C19614g0.m93923o0(strM12442b)) {
                            throw new IllegalStateException("语音下载结果为空");
                        }
                        bArrM12144c = c2773d.m12144c(c2808u0M12451a.m12442b());
                    } else {
                        bArrM12144c = c2773d.m12139b(c2808u0M12451a.m12441a());
                    }
                    objM95611b = C20233o.m95611b(c2773d.m12097a(c2814x0.m12512a(), bArrM12144c));
                    InterfaceC16567l interfaceC16567l = this.f13223b;
                    if (C20233o.m95617h(objM95611b)) {
                        interfaceC16567l.invoke(objM95611b);
                    }
                    InterfaceC16567l interfaceC16567l2 = this.f13224c;
                    Throwable thM95614e = C20233o.m95614e(objM95611b);
                    if (thM95614e != null) {
                        interfaceC16567l2.invoke(thM95614e);
                    }
                    return C20221e0.f100007a;
                } catch (Throwable th2) {
                    C20233o.a aVar2 = C20233o.f100018b;
                    objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(WxMessage wxMessage, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, C2773d c2773d, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13215c = wxMessage;
            this.f13216d = interfaceC16567l;
            this.f13217e = interfaceC16567l2;
            this.f13218f = c2773d;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            g gVar = new g(this.f13215c, this.f13216d, this.f13217e, this.f13218f, interfaceC2014e);
            gVar.f13214b = obj;
            return gVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM95611b;
            String str;
            String string;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13213a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f13214b;
                Integer num = this.f13215c.MsgType;
                int type = MessageType.Audio.INSTANCE.getType();
                if (num == null || num.intValue() != type) {
                    this.f13216d.invoke(new IllegalArgumentException("不是语音消息"));
                    return C20221e0.f100007a;
                }
                InterfaceC2812w0 interfaceC2812w0M12457b = AbstractC2810v0.m12457b(this.f13215c, AbstractC2799q.m12384d());
                if (interfaceC2812w0M12457b == null) {
                    this.f13216d.invoke(new IllegalArgumentException("语音消息下载参数缺失"));
                    return C20221e0.f100007a;
                }
                if (interfaceC2812w0M12457b instanceof InterfaceC2812w0.a) {
                    WxMessage wxMessage = this.f13215c;
                    C2773d c2773d = this.f13218f;
                    try {
                        C20233o.a aVar = C20233o.f100018b;
                        Long l10 = wxMessage.NewMsgId;
                        if (l10 == null || (string = l10.toString()) == null) {
                            Long l11 = wxMessage.MsgSeq;
                            if (l11 != null) {
                                str = "sdk_" + l11.longValue();
                            } else {
                                str = "sdk_" + ((InterfaceC2812w0.a) interfaceC2812w0M12457b).m12498a().hashCode();
                            }
                            string = str;
                        }
                        objM95611b = C20233o.m95611b(c2773d.m12097a(string, c2773d.m12144c(((InterfaceC2812w0.a) interfaceC2812w0M12457b).m12498a())));
                    } catch (Throwable th2) {
                        C20233o.a aVar2 = C20233o.f100018b;
                        objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
                    }
                    InterfaceC16567l interfaceC16567l = this.f13217e;
                    if (C20233o.m95617h(objM95611b)) {
                        interfaceC16567l.invoke(objM95611b);
                    }
                    InterfaceC16567l interfaceC16567l2 = this.f13216d;
                    Throwable thM95614e = C20233o.m95614e(objM95611b);
                    if (thM95614e != null) {
                        interfaceC16567l2.invoke(thM95614e);
                    }
                    C20233o.m95610a(objM95611b);
                } else {
                    if (!(interfaceC2812w0M12457b instanceof InterfaceC2812w0.b)) {
                        C16666h.m83504a();
                        return null;
                    }
                    C2814x0 c2814x0M12499a = ((InterfaceC2812w0.b) interfaceC2812w0M12457b).m12499a();
                    C2766g c2766g = (C2766g) AbstractC2745c.f13045i.m11866d("api/Tools/DownloadVoice", new Object[0]).m11860j();
                    AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                    defaultJson.m83166d();
                    InterfaceC2026d interfaceC2026dM8699e = C2030f.m8699e(C20928a.m98083c(c2766g.m11989b(defaultJson.m83164b(C15114a.m78173t(C2814x0.Companion.serializer()), c2814x0M12499a))), new a(this.f13216d, null));
                    b bVar = new b(interfaceC20877n0, this.f13217e, this.f13216d, this.f13218f, c2814x0M12499a);
                    this.f13213a = 1;
                    if (interfaceC2026dM8699e.mo1397a(bVar, this) == objM10689f) {
                        return objM10689f;
                    }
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

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$i */
    public static final class i extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13234a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16567l f13236c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f13237d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13236c = interfaceC16567l;
            this.f13237d = interfaceC16567l2;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2773d.this.new i(this.f13236c, this.f13237d, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f13234a != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                try {
                    this.f13236c.invoke(C2773d.this.m12132b(AbstractC2799q.m12384d(), "api/contacts/fetchcontactslist"));
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } catch (Throwable th2) {
                try {
                    this.f13237d.invoke(th2);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$m */
    public static final class m extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13259a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ChatRoomInfoDetailBody f13261c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f13262d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC16567l f13263e;

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$m$a */
        public static final class a extends AbstractC13442m implements InterfaceC16572q {

            /* JADX INFO: renamed from: a */
            public int f13264a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f13265b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC16567l f13266c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(3, interfaceC2014e);
                this.f13266c = interfaceC16567l;
            }

            @Override // no.InterfaceC16572q
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2028e interfaceC2028e, Throwable th2, InterfaceC2014e interfaceC2014e) {
                a aVar = new a(this.f13266c, interfaceC2014e);
                aVar.f13265b = th2;
                return aVar.invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f13264a != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                try {
                    this.f13266c.invoke((Throwable) this.f13265b);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$m$b */
        public static final class b implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC16567l f13267a;

            public b(InterfaceC16567l interfaceC16567l) {
                this.f13267a = interfaceC16567l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e interfaceC2014e) {
                try {
                    this.f13267a.invoke(str);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(ChatRoomInfoDetailBody chatRoomInfoDetailBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13261c = chatRoomInfoDetailBody;
            this.f13262d = interfaceC16567l;
            this.f13263e = interfaceC16567l2;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2773d.this.new m(this.f13261c, this.f13262d, this.f13263e, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13259a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d interfaceC2026dM8699e = C2030f.m8699e(C20928a.m98083c(C2766g.m11988a(C2766g.m11988a((C2766g) AbstractC2745c.f13045i.m11866d("api/group/getChatroomInfo", new Object[0]).m11860j(), "appId", (Object) AbstractC2799q.m12384d(), false, 4, (Object) null), "chatroomId", (Object) C2773d.this.m12088a(this.f13261c), false, 4, (Object) null)), new a(this.f13262d, null));
                b bVar = new b(this.f13263e);
                this.f13259a = 1;
                if (interfaceC2026dM8699e.mo1397a(bVar, this) == objM10689f) {
                    return objM10689f;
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

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$n */
    public static final class n extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13268a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ChatRoomInfoDetailBody f13269b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16567l f13270c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f13271d;

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$n$a */
        public static final class a extends AbstractC13442m implements InterfaceC16572q {

            /* JADX INFO: renamed from: a */
            public int f13272a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f13273b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC16567l f13274c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(3, interfaceC2014e);
                this.f13274c = interfaceC16567l;
            }

            @Override // no.InterfaceC16572q
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2028e interfaceC2028e, Throwable th2, InterfaceC2014e interfaceC2014e) {
                a aVar = new a(this.f13274c, interfaceC2014e);
                aVar.f13273b = th2;
                return aVar.invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f13272a != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                try {
                    this.f13274c.invoke((Throwable) this.f13273b);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$n$b */
        public static final class b implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC16567l f13275a;

            public b(InterfaceC16567l interfaceC16567l) {
                this.f13275a = interfaceC16567l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e interfaceC2014e) {
                try {
                    this.f13275a.invoke(str);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(ChatRoomInfoDetailBody chatRoomInfoDetailBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13269b = chatRoomInfoDetailBody;
            this.f13270c = interfaceC16567l;
            this.f13271d = interfaceC16567l2;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new n(this.f13269b, this.f13270c, this.f13271d, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13268a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM12384d = AbstractC2799q.m12384d();
                C2766g c2766g = (C2766g) AbstractC2745c.f13045i.m11866d("api/Group/GetChatRoomMemberDetail", new Object[0]).m11860j();
                ChatRoomInfoDetailBody chatRoomInfoDetailBodyCopy$default = ChatRoomInfoDetailBody.copy$default(this.f13269b, null, null, strM12384d, 3, null);
                AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                defaultJson.m83166d();
                InterfaceC2026d interfaceC2026dM8699e = C2030f.m8699e(C20928a.m98083c(c2766g.m11989b(defaultJson.m83164b(C15114a.m78173t(ChatRoomInfoDetailBody.Companion.serializer()), chatRoomInfoDetailBodyCopy$default))), new a(this.f13270c, null));
                b bVar = new b(this.f13271d);
                this.f13268a = 1;
                if (interfaceC2026dM8699e.mo1397a(bVar, this) == objM10689f) {
                    return objM10689f;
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

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$o */
    public static final class o extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13276a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ContractDetailBody f13277b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16567l f13278c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f13279d;

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$o$a */
        public static final class a extends AbstractC13442m implements InterfaceC16572q {

            /* JADX INFO: renamed from: a */
            public int f13280a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f13281b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC16567l f13282c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(3, interfaceC2014e);
                this.f13282c = interfaceC16567l;
            }

            @Override // no.InterfaceC16572q
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2028e interfaceC2028e, Throwable th2, InterfaceC2014e interfaceC2014e) {
                a aVar = new a(this.f13282c, interfaceC2014e);
                aVar.f13281b = th2;
                return aVar.invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f13280a != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                try {
                    this.f13282c.invoke((Throwable) this.f13281b);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$o$b */
        public static final class b implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC16567l f13283a;

            public b(InterfaceC16567l interfaceC16567l) {
                this.f13283a = interfaceC16567l;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e interfaceC2014e) {
                try {
                    this.f13283a.invoke(str);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(ContractDetailBody contractDetailBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13277b = contractDetailBody;
            this.f13278c = interfaceC16567l;
            this.f13279d = interfaceC16567l2;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new o(this.f13277b, this.f13278c, this.f13279d, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13276a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2766g c2766g = (C2766g) AbstractC2745c.f13045i.m11866d("api/Friend/GetContractDetail", new Object[0]).m11860j();
                ContractDetailBody contractDetailBody = this.f13277b;
                AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                defaultJson.m83166d();
                InterfaceC2026d interfaceC2026dM8699e = C2030f.m8699e(C20928a.m98083c(c2766g.m11989b(defaultJson.m83164b(C15114a.m78173t(ContractDetailBody.Companion.serializer()), contractDetailBody))), new a(this.f13278c, null));
                b bVar = new b(this.f13279d);
                this.f13276a = 1;
                if (interfaceC2026dM8699e.mo1397a(bVar, this) == objM10689f) {
                    return objM10689f;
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

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$q */
    public static final class q extends AbstractC13442m implements InterfaceC16572q {

        /* JADX INFO: renamed from: a */
        public int f13291a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f13292b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ long f13293c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MessageImageBody f13294d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2773d f13295e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(MessageImageBody messageImageBody, C2773d c2773d, InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
            this.f13294d = messageImageBody;
            this.f13295e = c2773d;
        }

        /* JADX INFO: renamed from: a */
        public final Object m12210a(C2767a.b bVar, long j10, InterfaceC2014e interfaceC2014e) {
            q qVar = new q(this.f13294d, this.f13295e, interfaceC2014e);
            qVar.f13292b = bVar;
            qVar.f13293c = j10;
            return qVar.invokeSuspend(C20221e0.f100007a);
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m12210a((C2767a.b) obj, ((Number) obj2).longValue(), (InterfaceC2014e) obj3);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f13291a != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2767a.b bVar = (C2767a.b) this.f13292b;
            long j10 = this.f13293c;
            String strM12015f = bVar.m12015f();
            if (strM12015f.length() == 0) {
                strM12015f = bVar.m12010a();
            }
            String str = strM12015f;
            C2766g c2766g = (C2766g) AbstractC2745c.f13045i.m11866d("api/Msg/UploadImg", new Object[0]).m11860j();
            MessageImageBody messageImageBodyCopy$default = MessageImageBody.copy$default(this.f13294d, null, null, bVar.m12010a(), 3, null);
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            String strM11768b = c2766g.m11989b(defaultJson.m83164b(C15114a.m78173t(MessageImageBody.Companion.serializer()), messageImageBodyCopy$default)).m11768b();
            this.f13295e.m12106a(bVar, strM11768b);
            int type = MessageType.Image.INSTANCE.getType();
            int type2 = ReceiveType.SDKSend.INSTANCE.getType();
            String str2 = this.f13294d.ToWxid;
            String strM12096a = this.f13295e.m12096a(bVar.m12010a(), str);
            AbstractC16581b defaultJson2 = SerializationExtsKt.getDefaultJson();
            defaultJson2.m83166d();
            String str3 = "发送了一张图片";
            WxMessage wxMessage = new WxMessage(str3, C13431b.m71959f(j10), C13431b.m71958e(type2), C13431b.m71958e(type), str, str2, C13431b.m71954a(!BWrapResult.isSucceed$default((BWrapResult) defaultJson2.m83163a(BWrapResult.Companion.serializer(), strM11768b), 0, 1, null)), (DataStr) null, (Long) null, str, strM12096a, (String) null, (String) null, "image", (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268425600, (C15509j) null);
            AbstractC16581b defaultJson3 = SerializationExtsKt.getDefaultJson();
            defaultJson3.m83166d();
            return defaultJson3.m83164b(C15114a.m78173t(WxMessage.Companion.serializer()), wxMessage);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$r */
    public static final class r extends AbstractC13442m implements InterfaceC16572q {

        /* JADX INFO: renamed from: a */
        public Object f13296a;

        /* JADX INFO: renamed from: b */
        public int f13297b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f13298c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ long f13299d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ WxImageMessage f13300e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C2773d f13301f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(WxImageMessage wxImageMessage, C2773d c2773d, InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
            this.f13300e = wxImageMessage;
            this.f13301f = c2773d;
        }

        /* JADX INFO: renamed from: a */
        public final Object m12211a(C2767a.b bVar, long j10, InterfaceC2014e interfaceC2014e) {
            r rVar = new r(this.f13300e, this.f13301f, interfaceC2014e);
            rVar.f13298c = bVar;
            rVar.f13299d = j10;
            return rVar.invokeSuspend(C20221e0.f100007a);
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m12211a((C2767a.b) obj, ((Number) obj2).longValue(), (InterfaceC2014e) obj3);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2767a.b bVar;
            long j10;
            Object objM12521a;
            String str;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13297b;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                bVar = (C2767a.b) this.f13298c;
                j10 = this.f13299d;
                String strM12015f = bVar.m12015f();
                if (strM12015f.length() == 0) {
                    strM12015f = bVar.m12010a();
                }
                if (C19614g0.m93923o0(this.f13300e.toWxid)) {
                    C16412h0.m82600a("接收方 wxid 不能为空");
                    return null;
                }
                byte[] imageData$WeChat_release = this.f13300e.getImageData$WeChat_release();
                if (imageData$WeChat_release == null) {
                    try {
                        String imageBase64$WeChat_release = this.f13300e.getImageBase64$WeChat_release();
                        if (imageBase64$WeChat_release == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        imageData$WeChat_release = Base64.decode(imageBase64$WeChat_release, 0);
                    } catch (IllegalArgumentException e10) {
                        throw new IllegalArgumentException("图片 Base64 格式无效", e10);
                    }
                }
                if (!C2767a.m11991a(C2767a.f13136a, bVar, false, 2, null)) {
                    C18248r0.m88772a("账号或服务配置已变更，请重新确认发送");
                    return null;
                }
                C2815y c2815y = C2815y.f13517a;
                imageData$WeChat_release.getClass();
                this.f13298c = bVar;
                this.f13296a = strM12015f;
                this.f13299d = j10;
                this.f13297b = 1;
                objM12521a = c2815y.m12521a(imageData$WeChat_release, this);
                if (objM12521a == objM10689f) {
                    return objM10689f;
                }
                str = strM12015f;
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j10 = this.f13299d;
                String str2 = (String) this.f13296a;
                bVar = (C2767a.b) this.f13298c;
                C20234p.m95621b(obj);
                objM12521a = obj;
                str = str2;
            }
            String str3 = (String) objM12521a;
            if (!C2767a.m11991a(C2767a.f13136a, bVar, false, 2, null)) {
                C18248r0.m88772a("上传期间账号或服务配置已变更，请重新确认发送");
                return null;
            }
            String strM11768b = C2766g.m11988a(C2766g.m11988a(C2766g.m11988a((C2766g) AbstractC2745c.f13045i.m11866d("api/message/postImage", new Object[0]).m11860j(), "appId", (Object) bVar.m12010a(), false, 4, (Object) null), "toWxid", (Object) this.f13300e.toWxid, false, 4, (Object) null), "imgUrl", (Object) str3, false, 4, (Object) null).m11768b();
            this.f13301f.m12106a(bVar, strM11768b);
            if (!this.f13301f.m12149e(strM11768b)) {
                C18248r0.m88772a("发送图片失败");
                return null;
            }
            int type = MessageType.Image.INSTANCE.getType();
            int type2 = ReceiveType.SDKSend.INSTANCE.getType();
            String str4 = this.f13300e.toWxid;
            String strM12096a = this.f13301f.m12096a(bVar.m12010a(), str);
            String str5 = "发送了一张图片";
            String str6 = str;
            WxMessage wxMessage = new WxMessage(str5, C13431b.m71959f(j10), C13431b.m71958e(type2), C13431b.m71958e(type), str, str4, C13431b.m71954a(false), new DataStr(str3), (Long) null, str6, strM12096a, (String) null, (String) null, "image", (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268425472, (C15509j) null);
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            return defaultJson.m83164b(C15114a.m78173t(WxMessage.Companion.serializer()), wxMessage);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$s */
    public static final class s extends AbstractC13442m implements InterfaceC16572q {

        /* JADX INFO: renamed from: a */
        public int f13302a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f13303b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ long f13304c;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ MessageBody f13306e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(MessageBody messageBody, InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
            this.f13306e = messageBody;
        }

        /* JADX INFO: renamed from: a */
        public final Object m12212a(C2767a.b bVar, long j10, InterfaceC2014e interfaceC2014e) {
            s sVar = C2773d.this.new s(this.f13306e, interfaceC2014e);
            sVar.f13303b = bVar;
            sVar.f13304c = j10;
            return sVar.invokeSuspend(C20221e0.f100007a);
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m12212a((C2767a.b) obj, ((Number) obj2).longValue(), (InterfaceC2014e) obj3);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f13302a != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2767a.b bVar = (C2767a.b) this.f13303b;
            long j10 = this.f13304c;
            String strM12015f = bVar.m12015f();
            if (strM12015f.length() == 0) {
                strM12015f = bVar.m12010a();
            }
            String str = strM12015f;
            String strM12096a = C2773d.this.m12096a(bVar.m12010a(), str);
            C2766g c2766gM11988a = C2766g.m11988a(C2766g.m11988a((C2766g) AbstractC2745c.f13045i.m11866d("api/message/postText", new Object[0]).m11860j(), "appId", (Object) bVar.m12010a(), false, 4, (Object) null), "toWxid", (Object) this.f13306e.ToWxid, false, 4, (Object) null);
            String str2 = this.f13306e.f13546At;
            if (str2 == null || C19614g0.m93923o0(str2) || C15526s.m79938b(str2, "string")) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
            String strM11768b = C2766g.m11988a(C2766g.m11988a(c2766gM11988a, "ats", (Object) str2, false, 4, (Object) null), "content", (Object) this.f13306e.Content, false, 4, (Object) null).m11768b();
            C2773d.this.m12106a(bVar, strM11768b);
            String str3 = this.f13306e.Content;
            int type = ReceiveType.SDKSend.INSTANCE.getType();
            String str4 = this.f13306e.ToWxid;
            boolean z10 = !C2773d.this.m12149e(strM11768b);
            WxMessage wxMessage = new WxMessage(str3, C13431b.m71959f(j10), C13431b.m71958e(type), (Integer) null, str, str4, C13431b.m71954a(z10), (DataStr) null, (Long) null, str, strM12096a, (String) null, (String) null, "sdkText", (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, 268425608, (C15509j) null);
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            return defaultJson.m83164b(C15114a.m78173t(WxMessage.Companion.serializer()), wxMessage);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$t */
    public static final class t extends AbstractC13442m implements InterfaceC16572q {

        /* JADX INFO: renamed from: a */
        public int f13307a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f13308b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ long f13309c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MessageVoiceBody f13310d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2773d f13311e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(MessageVoiceBody messageVoiceBody, C2773d c2773d, InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
            this.f13310d = messageVoiceBody;
            this.f13311e = c2773d;
        }

        /* JADX INFO: renamed from: a */
        public final Object m12213a(C2767a.b bVar, long j10, InterfaceC2014e interfaceC2014e) {
            t tVar = new t(this.f13310d, this.f13311e, interfaceC2014e);
            tVar.f13308b = bVar;
            tVar.f13309c = j10;
            return tVar.invokeSuspend(C20221e0.f100007a);
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m12213a((C2767a.b) obj, ((Number) obj2).longValue(), (InterfaceC2014e) obj3);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f13307a != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C2767a.b bVar = (C2767a.b) this.f13308b;
            long j10 = this.f13309c;
            String strM12015f = bVar.m12015f();
            if (strM12015f.length() == 0) {
                strM12015f = bVar.m12010a();
            }
            C2766g c2766g = (C2766g) AbstractC2745c.f13045i.m11866d("api/Msg/SendVoice", new Object[0]).m11860j();
            MessageVoiceBody messageVoiceBodyCopy$default = MessageVoiceBody.copy$default(this.f13310d, null, null, null, null, bVar.m12010a(), 15, null);
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            String strM11768b = c2766g.m11989b(defaultJson.m83164b(C15114a.m78173t(MessageVoiceBody.Companion.serializer()), messageVoiceBodyCopy$default)).m11768b();
            this.f13311e.m12106a(bVar, strM11768b);
            String str = this.f13310d.ToWxid;
            String strM12096a = this.f13311e.m12096a(bVar.m12010a(), strM12015f);
            AbstractC16581b defaultJson2 = SerializationExtsKt.getDefaultJson();
            defaultJson2.m83166d();
            WxMessage wxMessageM12454a = AbstractC2810v0.m12454a(j10, strM12015f, str, strM12096a, !BWrapResult.isSucceed$default((BWrapResult) defaultJson2.m83163a(BWrapResult.Companion.serializer(), strM11768b), 0, 1, null), null, 32, null);
            AbstractC16581b defaultJson3 = SerializationExtsKt.getDefaultJson();
            defaultJson3.m83166d();
            return defaultJson3.m83164b(C15114a.m78173t(WxMessage.Companion.serializer()), wxMessageM12454a);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$u */
    public static final class u extends AbstractC13442m implements InterfaceC16572q {

        /* JADX INFO: renamed from: a */
        public Object f13312a;

        /* JADX INFO: renamed from: b */
        public int f13313b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f13314c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ long f13315d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ WxVoiceMessage f13316e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C2773d f13317f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(WxVoiceMessage wxVoiceMessage, C2773d c2773d, InterfaceC2014e interfaceC2014e) {
            super(3, interfaceC2014e);
            this.f13316e = wxVoiceMessage;
            this.f13317f = c2773d;
        }

        /* JADX INFO: renamed from: a */
        public final Object m12214a(C2767a.b bVar, long j10, InterfaceC2014e interfaceC2014e) {
            u uVar = new u(this.f13316e, this.f13317f, interfaceC2014e);
            uVar.f13314c = bVar;
            uVar.f13315d = j10;
            return uVar.invokeSuspend(C20221e0.f100007a);
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m12214a((C2767a.b) obj, ((Number) obj2).longValue(), (InterfaceC2014e) obj3);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0094  */
        /* JADX WARN: Code duplicated, block: B:62:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:64:0x0159  */
        /* JADX WARN: Code duplicated, block: B:66:0x0185  */
        /* JADX WARN: Code duplicated, block: B:68:0x018c  */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2767a.b bVar;
            long j10;
            String strM12015f;
            String string;
            String str;
            byte[] bArrM12530a;
            Object objM12532b;
            String str2;
            long j11;
            C2767a.b bVar2;
            String str3;
            String strM11768b;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13313b;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                bVar = (C2767a.b) this.f13314c;
                j10 = this.f13315d;
                strM12015f = bVar.m12015f();
                if (strM12015f.length() == 0) {
                    strM12015f = bVar.m12010a();
                }
                if (C19614g0.m93923o0(this.f13316e.toWxid)) {
                    C16412h0.m82600a("接收方 wxid 不能为空");
                    return null;
                }
                if (C15526s.m79938b(strM12015f, this.f13316e.toWxid)) {
                    C16412h0.m82600a("发送方与接收方 wxid 不能相同");
                    return null;
                }
                WxVoiceMessage wxVoiceMessage = this.f13316e;
                long j12 = wxVoiceMessage.voiceDuration;
                if (500 > j12 || j12 >= 60001) {
                    C16412h0.m82600a("语音时长必须在 500～60000 毫秒之间");
                    return null;
                }
                String str4 = wxVoiceMessage.voiceUrl;
                string = str4 != null ? C19614g0.m93920m1(str4).toString() : null;
                if (string == null) {
                    string = "";
                }
                WxVoiceMessage wxVoiceMessage2 = this.f13316e;
                if (string.length() == 0) {
                    byte[] bArr = wxVoiceMessage2.voiceData;
                    if (bArr == null) {
                        str = wxVoiceMessage2.voiceBase64;
                        if (str != null || C19614g0.m93923o0(str)) {
                            C16412h0.m82600a("SILK 音频数据不能为空");
                            return null;
                        }
                        C2815y c2815y = C2815y.f13517a;
                        String str5 = wxVoiceMessage2.voiceBase64;
                        if (str5 == null) {
                            C16412h0.m82600a("Required value was null.");
                            return null;
                        }
                        bArrM12530a = c2815y.m12530a(str5);
                    } else {
                        if (!(!(bArr.length == 0))) {
                            str = wxVoiceMessage2.voiceBase64;
                            if (str != null) {
                            }
                            C16412h0.m82600a("SILK 音频数据不能为空");
                            return null;
                        }
                        bArrM12530a = C2815y.f13517a.m12531a(bArr);
                    }
                    C2815y c2815y2 = C2815y.f13517a;
                    this.f13314c = bVar;
                    this.f13312a = strM12015f;
                    this.f13315d = j10;
                    this.f13313b = 1;
                    objM12532b = c2815y2.m12532b(bArrM12530a, this);
                    if (objM12532b == objM10689f) {
                        return objM10689f;
                    }
                    str2 = strM12015f;
                    j11 = j10;
                    bVar2 = bVar;
                }
                str3 = string;
                if (C19606c0.m93828U(str3, BNWebViewClient.URL_HTTP_PREFIX, false, 2, null) && !C19606c0.m93828U(str3, BNWebViewClient.URL_HTTPS_PREFIX, false, 2, null)) {
                    C16412h0.m82600a("voiceUrl 必须是公网 HTTP/HTTPS 地址");
                    return null;
                }
                if (C2767a.m11991a(C2767a.f13136a, bVar, false, 2, null)) {
                    C18248r0.m88772a("上传期间账号或服务配置已变更，请重新确认发送");
                    return null;
                }
                strM11768b = C2766g.m11988a(C2766g.m11988a(C2766g.m11988a(C2766g.m11988a((C2766g) AbstractC2745c.f13045i.m11866d("api/message/postVoice", new Object[0]).m11860j(), "appId", (Object) bVar.m12010a(), false, 4, (Object) null), "toWxid", (Object) this.f13316e.toWxid, false, 4, (Object) null), "voiceUrl", (Object) str3, false, 4, (Object) null), "voiceDuration", (Object) C13431b.m71959f(this.f13316e.voiceDuration), false, 4, (Object) null).m11768b();
                this.f13317f.m12106a(bVar, strM11768b);
                if (this.f13317f.m12149e(strM11768b)) {
                    C18248r0.m88772a("发送语音失败");
                    return null;
                }
                WxMessage wxMessageM12453a = AbstractC2810v0.m12453a(j10, strM12015f, this.f13316e.toWxid, this.f13317f.m12096a(bVar.m12010a(), strM12015f), false, str3);
                AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                defaultJson.m83166d();
                return defaultJson.m83164b(C15114a.m78173t(WxMessage.Companion.serializer()), wxMessageM12453a);
            }
            if (i10 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j11 = this.f13315d;
            String str6 = (String) this.f13312a;
            C2767a.b bVar3 = (C2767a.b) this.f13314c;
            C20234p.m95621b(obj);
            bVar2 = bVar3;
            str2 = str6;
            objM12532b = obj;
            string = (String) objM12532b;
            strM12015f = str2;
            bVar = bVar2;
            j10 = j11;
            str3 = string;
            if (C19606c0.m93828U(str3, BNWebViewClient.URL_HTTP_PREFIX, false, 2, null)) {
            }
            if (C2767a.m11991a(C2767a.f13136a, bVar, false, 2, null)) {
                C18248r0.m88772a("上传期间账号或服务配置已变更，请重新确认发送");
                return null;
            }
            strM11768b = C2766g.m11988a(C2766g.m11988a(C2766g.m11988a(C2766g.m11988a((C2766g) AbstractC2745c.f13045i.m11866d("api/message/postVoice", new Object[0]).m11860j(), "appId", (Object) bVar.m12010a(), false, 4, (Object) null), "toWxid", (Object) this.f13316e.toWxid, false, 4, (Object) null), "voiceUrl", (Object) str3, false, 4, (Object) null), "voiceDuration", (Object) C13431b.m71959f(this.f13316e.voiceDuration), false, 4, (Object) null).m11768b();
            this.f13317f.m12106a(bVar, strM11768b);
            if (this.f13317f.m12149e(strM11768b)) {
                C18248r0.m88772a("发送语音失败");
                return null;
            }
            WxMessage wxMessageM12453a2 = AbstractC2810v0.m12453a(j10, strM12015f, this.f13316e.toWxid, this.f13317f.m12096a(bVar.m12010a(), strM12015f), false, str3);
            AbstractC16581b defaultJson2 = SerializationExtsKt.getDefaultJson();
            defaultJson2.m83166d();
            return defaultJson2.m83164b(C15114a.m78173t(WxMessage.Companion.serializer()), wxMessageM12453a2);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$v */
    public static final class v extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13318a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f13319b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C2773d f13320c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f13321d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(String str, C2773d c2773d, long j10, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13319b = str;
            this.f13320c = c2773d;
            this.f13321d = j10;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((v) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new v(this.f13319b, this.f13320c, this.f13321d, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13318a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                if (C19614g0.m93923o0(this.f13319b)) {
                    return C20221e0.f100007a;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            while (this.f13320c.f13168b.m12507b(this.f13321d) && this.f13320c.m12153g()) {
                C2767a.b bVarM11993a = C2767a.f13136a.m11993a();
                if (!C15526s.m79938b(bVarM11993a.m12010a(), this.f13319b)) {
                    return C20221e0.f100007a;
                }
                C2776e0 c2776e0M12069b = C2773d.m12069b(this.f13320c, this.f13319b, null, null, 6, null);
                if (!this.f13320c.f13168b.m12507b(this.f13321d)) {
                    return C20221e0.f100007a;
                }
                C2773d.m12064a(this.f13320c, bVarM11993a, c2776e0M12069b, false, 4, (Object) null);
                long jM94383s = C19781c.m94383s(2, EnumC19782d.MINUTES);
                this.f13318a = 1;
                if (C20917x0.m98063b(jM94383s, this) == objM10689f) {
                    return objM10689f;
                }
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$w */
    public static final class w extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13322a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f13324c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MessageSyncBody f13325d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(long j10, MessageSyncBody messageSyncBody, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13324c = j10;
            this.f13325d = messageSyncBody;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((w) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2773d.this.new w(this.f13324c, this.f13325d, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13322a;
            if (i10 != 0 && i10 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            while (C2773d.this.f13168b.m12507b(this.f13324c) && C2773d.this.m12153g()) {
                C2767a.b bVarM11993a = C2767a.f13136a.m11993a();
                if (!C15526s.m79938b(bVarM11993a.m12010a(), this.f13325d.getWxid())) {
                    return C20221e0.f100007a;
                }
                MessageSyncResult messageSyncResultM12084a = C2773d.this.m12084a(this.f13325d);
                if (!C2773d.this.f13168b.m12507b(this.f13324c)) {
                    return C20221e0.f100007a;
                }
                C2773d.this.m12104a(bVarM11993a, messageSyncResultM12084a);
                if (messageSyncResultM12084a != null && messageSyncResultM12084a.isSucceed()) {
                    C2773d.this.m12117a(messageSyncResultM12084a, this.f13325d.getWxid(), bVarM11993a);
                }
                long jM12016a = AbstractC2768a0.m12016a();
                this.f13322a = 1;
                if (C20917x0.m98062a(jM12016a, this) == objM10689f) {
                    return objM10689f;
                }
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$x */
    public static final class x extends AbstractC13433d {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f13326a;

        /* JADX INFO: renamed from: c */
        public int f13328c;

        public x(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f13326a = obj;
            this.f13328c |= Integer.MIN_VALUE;
            return C2773d.this.m12087a((String) null, false, (InterfaceC2014e) this);
        }
    }

    public C2773d() {
        EnumC20229k enumC20229k = EnumC20229k.NONE;
        this.f13167a = C20228j.m95604b(enumC20229k, new InterfaceC16556a() { // from class: i8.f
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2773d.m12081o();
            }
        });
        this.f13168b = new C2813x();
        this.f13169c = C20228j.m95604b(enumC20229k, new InterfaceC16556a() { // from class: i8.g
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2773d.m12080k();
            }
        });
        this.f13171e = true;
        this.f13172f = new AtomicBoolean(false);
        this.f13173g = new CopyOnWriteArrayList();
        this.f13174h = new CopyOnWriteArrayList();
        this.f13176j = new AtomicLong(1L);
        this.f13179m = 1;
        this.f13181o = new C2817z();
    }

    /* JADX INFO: renamed from: k */
    public static final OkHttpClient m12080k() {
        return C2770b0.f13153b.m12026a().m12024b();
    }

    /* JADX INFO: renamed from: o */
    public static final InterfaceC20877n0 m12081o() {
        return C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));
    }

    /* JADX WARN: Code duplicated, block: B:140:0x021d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0118  */
    /* JADX INFO: renamed from: a */
    public final List m12099a(List list, C2767a.b bVar, C2817z c2817z) throws InterruptedException {
        String strM12253a;
        String str;
        String strM12254b;
        if (c2817z != null && !list.isEmpty() && C2767a.m11991a(C2767a.f13136a, bVar, false, 2, null)) {
            String strM12095a = m12095a(bVar.m12010a());
            String strM12096a = m12096a(bVar.m12010a(), strM12095a);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WxMessage wxMessage = (WxMessage) it.next();
                String strM12131b = m12131b(wxMessage);
                String strM12093a = m12093a(wxMessage, strM12095a);
                if (strM12093a == null) {
                    strM12093a = "";
                }
                if (strM12131b != null) {
                    linkedHashSet.add(strM12131b);
                    Object linkedHashSet2 = linkedHashMap.get(strM12131b);
                    if (linkedHashSet2 == null) {
                        linkedHashSet2 = new LinkedHashSet();
                        linkedHashMap.put(strM12131b, linkedHashSet2);
                    }
                    Set set = (Set) linkedHashSet2;
                    if (!C19614g0.m93923o0(strM12093a) && !C15526s.m79938b(strM12093a, strM12095a)) {
                        linkedHashSet.add(strM12093a);
                        set.add(strM12093a);
                    }
                } else {
                    String str2 = wxMessage.toUserName;
                    for (Object obj : C20803r.m97728o(strM12093a, str2 != null ? str2 : "")) {
                        String str3 = (String) obj;
                        if (!C19614g0.m93923o0(str3) && !C15526s.m79938b(str3, strM12095a)) {
                            linkedHashSet.add(obj);
                        }
                    }
                }
            }
            y yVar = new y(linkedHashMap, c2817z, linkedHashSet, this, bVar, null);
            boolean z10 = true;
            C20847h.m97847b(null, yVar, 1, null);
            if (C2767a.m11991a(C2767a.f13136a, bVar, false, 2, null) && C15526s.m79938b(bVar.m12015f(), AbstractC2799q.m12396j())) {
                ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    WxMessage wxMessage2 = (WxMessage) it2.next();
                    String strM12131b2 = m12131b(wxMessage2);
                    String strM12093a2 = m12093a(wxMessage2, strM12095a);
                    if (strM12093a2 == null) {
                        strM12093a2 = "";
                    }
                    C2781h c2781hM12271a = c2817z.m12550b().m12271a(strM12093a2);
                    C2791m.e eVarM12323a = strM12131b2 != null ? c2817z.m12552d().m12323a(strM12131b2, strM12093a2) : null;
                    if (C15526s.m79938b(strM12093a2, strM12095a)) {
                        if (C19614g0.m93923o0(strM12096a)) {
                            strM12253a = wxMessage2.senderNickName;
                            if (strM12253a == null) {
                                strM12253a = "";
                            }
                        } else {
                            strM12253a = strM12096a;
                        }
                    } else if (strM12131b2 == null) {
                        strM12253a = c2781hM12271a.m12253a();
                        if (C19614g0.m93923o0(strM12253a) && (strM12253a = wxMessage2.senderNickName) == null) {
                            strM12253a = "";
                        }
                    } else if (eVarM12323a == null || eVarM12323a.m12344a() != z10) {
                        String str4 = wxMessage2.senderNickName;
                        if (str4 != null && !C19614g0.m93923o0(str4)) {
                            strM12253a = wxMessage2.senderNickName;
                        } else if (eVarM12323a == null || (strM12253a = eVarM12323a.m12345b()) == null) {
                            strM12253a = c2781hM12271a.m12253a();
                        }
                    } else {
                        strM12253a = eVarM12323a.m12345b();
                    }
                    if (strM12253a == null) {
                        strM12253a = "";
                    }
                    String strM12272a = strM12131b2 != null ? c2817z.m12550b().m12272a(strM12131b2, c2817z.m12552d().m12324a(strM12131b2)) : null;
                    if (strM12272a == null) {
                        strM12272a = "";
                    }
                    if (C19614g0.m93923o0(strM12272a) && (strM12272a = wxMessage2.chatroomNickName) == null) {
                        strM12272a = "";
                    }
                    C2785j c2785jM12550b = c2817z.m12550b();
                    String str5 = wxMessage2.toUserName;
                    if (str5 == null) {
                        str5 = "";
                    }
                    C2781h c2781hM12271a2 = c2785jM12550b.m12271a(str5);
                    String strM12094a = strM12131b2 != null ? m12094a(wxMessage2, strM12093a2, strM12253a) : wxMessage2.Msg;
                    String str6 = C19614g0.m93923o0(strM12093a2) ? wxMessage2.senderWxid : strM12093a2;
                    if (C19614g0.m93923o0(strM12253a)) {
                        strM12253a = wxMessage2.senderNickName;
                    }
                    String str7 = strM12253a;
                    String strM12254b2 = (C19614g0.m93923o0(strM12093a2) || C15526s.m79938b(strM12093a2, strM12095a)) ? "" : c2781hM12271a.m12254b();
                    String str8 = (strM12131b2 == null || C19614g0.m93923o0(strM12272a)) ? null : strM12272a;
                    String strM12254b3 = strM12131b2 != null ? c2817z.m12550b().m12271a(strM12131b2).m12254b() : null;
                    if (strM12131b2 != null) {
                        if (C19614g0.m93923o0(strM12272a)) {
                            strM12272a = wxMessage2.toNickName;
                        }
                    } else if (C15526s.m79938b(wxMessage2.toUserName, strM12095a)) {
                        if (C19614g0.m93923o0(strM12096a)) {
                            strM12272a = wxMessage2.toNickName;
                        } else {
                            str = strM12096a;
                        }
                        if (strM12131b2 == null || C15526s.m79938b(wxMessage2.toUserName, strM12095a)) {
                            strM12254b = "";
                        } else {
                            strM12254b = c2781hM12271a2.m12254b();
                        }
                        arrayList.add(WxMessage.copy$default(wxMessage2, strM12094a, null, null, null, null, null, null, null, null, str6, str7, str8, str, null, null, null, null, null, null, null, null, null, null, null, null, strM12254b3, strM12254b2, strM12254b, 33546750, null));
                        z10 = true;
                    } else {
                        strM12272a = c2781hM12271a2.m12253a();
                        if (C19614g0.m93923o0(strM12272a)) {
                            strM12272a = wxMessage2.toNickName;
                        }
                    }
                    str = strM12272a;
                    if (strM12131b2 == null) {
                        strM12254b = "";
                    } else {
                        strM12254b = "";
                    }
                    arrayList.add(WxMessage.copy$default(wxMessage2, strM12094a, null, null, null, null, null, null, null, null, str6, str7, str8, str, null, null, null, null, null, null, null, null, null, null, null, null, strM12254b3, strM12254b2, strM12254b, 33546750, null));
                    z10 = true;
                }
                return arrayList;
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: b */
    public final C2776e0 m12129b(String str, C2749c c2749c, Long l10) {
        String strString;
        C2776e0 c2776e0M12236a;
        str.getClass();
        if (C19614g0.m93923o0(str)) {
            return new C2776e0(Boolean.FALSE, null, 2, null);
        }
        try {
            Call callNewCall = C2766g.m11988a((C2766g) AbstractC2745c.f13045i.m11866d("login/checkOnline", new Object[0]).m11860j(), "appId", (Object) str, false, 4, (Object) null).newCall();
            if (l10 != null) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(l10.longValue());
                long jTimeoutNanos = callNewCall.timeout().timeoutNanos();
                C18264z0 c18264z0Timeout = callNewCall.timeout();
                if (jTimeoutNanos != 0) {
                    nanos = Math.min(jTimeoutNanos, nanos);
                }
                c18264z0Timeout.timeout(nanos, TimeUnit.NANOSECONDS);
            }
            if (c2749c != null) {
                c2749c.m11883a("check_online", callNewCall.request(), C20802q.m97718e("appId"));
            }
            Response responseExecute = callNewCall.execute();
            if (c2749c != null) {
                try {
                    c2749c.m11886b(responseExecute.code());
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(responseExecute, th2);
                        throw th3;
                    }
                }
            }
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                throw new IOException("在线状态响应体为空");
            }
            if (m12147d(strString)) {
                AbstractC2763b.m11968a("[NetworkOutcome] request=checkOnline category=BUSINESS accountState=LOGGED_OUT", null, 1, null);
                c2776e0M12236a = new C2776e0(Boolean.FALSE, null, 2, null);
            } else if (responseExecute.isSuccessful()) {
                AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                defaultJson.m83166d();
                Object objM83163a = defaultJson.m83163a(CheckOnlineResult.Companion.serializer(), strString);
                CheckOnlineResult checkOnlineResult = (CheckOnlineResult) objM83163a;
                if (!C15526s.m79938b(checkOnlineResult.onlineState(), Boolean.TRUE) && c2749c != null) {
                    Integer ret = checkOnlineResult.getRet();
                    String msg = checkOnlineResult.getMsg();
                    if (msg == null) {
                        msg = "在线状态未确认";
                    }
                    c2749c.m11877a(ret, msg);
                }
                c2776e0M12236a = AbstractC2778f0.m12236a((CheckOnlineResult) objM83163a, str);
            } else {
                AbstractC2763b.m11968a("[NetworkOutcome] request=checkOnline category=HTTP status=" + responseExecute.code(), null, 1, null);
                c2776e0M12236a = new C2776e0(null, null, 2, null);
            }
            C15099c.m78093a(responseExecute, null);
            return c2776e0M12236a;
        } catch (Exception e10) {
            if (c2749c != null) {
                c2749c.m11884a(e10, "PARSE");
            }
            AbstractC2763b.m11968a("[NetworkError] request=checkOnline " + C2772c0.m12044a(C2772c0.f13164a, e10, null, 2, null), null, 1, null);
            return new C2776e0(null, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final C2795o m12140c(String str, String str2) throws IllegalAccessException, InvocationTargetException {
        C2795o c2795oM12349a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() + 10000;
        for (int i10 = 0; i10 < 2; i10++) {
            long jElapsedRealtime2 = jElapsedRealtime - SystemClock.elapsedRealtime();
            if (jElapsedRealtime2 <= 0) {
                return null;
            }
            Call callNewCall = C2766g.m11988a(C2766g.m11988a((C2766g) AbstractC2745c.f13045i.m11866d("api/group/getChatroomMemberList", new Object[0]).m11860j(), "appId", (Object) str, false, 4, (Object) null), "chatroomId", (Object) str2, false, 4, (Object) null).newCall();
            m12126a(callNewCall, Math.min(5000L, jElapsedRealtime2));
            try {
                Response responseExecute = callNewCall.execute();
                try {
                    if (responseExecute.isSuccessful()) {
                        ResponseBody responseBodyBody = responseExecute.body();
                        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                        if (strString == null) {
                            strString = "";
                        }
                        try {
                            c2795oM12349a = AbstractC2793n.m12349a(strString, str2);
                        } catch (Throwable th2) {
                            th = th2;
                            Throwable th3 = th;
                            try {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    C15099c.m78093a(responseExecute, th3);
                                    throw th4;
                                }
                            } catch (IOException e10) {
                                e = e10;
                                if (i10 == 1 || (e instanceof SSLException) || (e instanceof ProtocolException)) {
                                    return null;
                                }
                            }
                        }
                    } else {
                        c2795oM12349a = null;
                    }
                    C15099c.m78093a(responseExecute, null);
                    return c2795oM12349a;
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (IOException e11) {
                e = e11;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12147d(String str) {
        Object objM95611b;
        try {
            C20233o.a aVar = C20233o.f100018b;
            AbstractC16597j abstractC16597jM83168f = SerializationExtsKt.getDefaultJson().m83168f(str);
            objM95611b = C20233o.m95611b(abstractC16597jM83168f instanceof C16590f0 ? (C16590f0) abstractC16597jM83168f : null);
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        if (C20233o.m95616g(objM95611b)) {
            objM95611b = null;
        }
        C16590f0 c16590f0 = (C16590f0) objM95611b;
        if (c16590f0 == null) {
            return false;
        }
        List listM97728o = C20803r.m97728o("msg", "message", "Message");
        if ((listM97728o instanceof Collection) && listM97728o.isEmpty()) {
            return false;
        }
        Iterator it = listM97728o.iterator();
        while (it.hasNext()) {
            Object obj = c16590f0.get((String) it.next());
            AbstractC16596i0 abstractC16596i0 = obj instanceof AbstractC16596i0 ? (AbstractC16596i0) obj : null;
            if (AbstractC2769b.m12019a(abstractC16596i0 != null ? C16601l.m83234g(abstractC16596i0) : null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12149e(String str) {
        String strM83234g;
        String strM83234g2;
        try {
            AbstractC16597j abstractC16597jM83168f = SerializationExtsKt.getDefaultJson().m83168f(str);
            Integer numM93802v = null;
            C16590f0 c16590f0 = abstractC16597jM83168f instanceof C16590f0 ? (C16590f0) abstractC16597jM83168f : null;
            if (c16590f0 == null) {
                return false;
            }
            Object obj = c16590f0.get("ret");
            AbstractC16596i0 abstractC16596i0 = obj instanceof AbstractC16596i0 ? (AbstractC16596i0) obj : null;
            Integer numM93802v2 = (abstractC16596i0 == null || (strM83234g2 = C16601l.m83234g(abstractC16596i0)) == null) ? null : C19604b0.m93802v(strM83234g2);
            Object obj2 = c16590f0.get("Code");
            AbstractC16596i0 abstractC16596i1 = obj2 instanceof AbstractC16596i0 ? (AbstractC16596i0) obj2 : null;
            if (abstractC16596i1 != null && (strM83234g = C16601l.m83234g(abstractC16596i1)) != null) {
                numM93802v = C19604b0.m93802v(strM83234g);
            }
            if (numM93802v2 == null || numM93802v2.intValue() != 200) {
                if (numM93802v == null || numM93802v.intValue() != 1) {
                    if (numM93802v != null && numM93802v.intValue() == 1) {
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final String m12150f(String str) {
        Language languageM12553of = Language.Companion.m12553of(str);
        String fullCode = languageM12553of != null ? languageM12553of.getFullCode() : null;
        if (fullCode == null) {
            fullCode = "";
        }
        return fullCode.length() == 0 ? str : fullCode;
    }

    /* JADX INFO: renamed from: g */
    public final String m12152g(String str) {
        return C2765f.m11986a((C2765f) AbstractC2745c.f13045i.m11865c("api/Login/GetCacheInfo", new Object[0]).m11860j(), "wxid", (Object) str, false, 4, (Object) null).m11768b();
    }

    /* JADX INFO: renamed from: h */
    public final String m12154h(String str) {
        str.getClass();
        return C2765f.m11986a((C2765f) AbstractC2745c.f13045i.m11865c("api/Login/LoginTwiceAutoAuth", new Object[0]).m11860j(), "wxid", (Object) str, false, 4, (Object) null).m11768b();
    }

    /* JADX INFO: renamed from: i */
    public final Boolean m12155i(String str) {
        str.getClass();
        return m12054a(this, str, (C2749c) null, (Long) null, 4, (Object) null);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m12157j() {
        return this.f13172f.get();
    }

    /* JADX INFO: renamed from: l */
    public final void m12158l() {
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            try {
                c2767a.m12003g();
                this.f13168b.m12508c();
                m12162q();
                InterfaceC20820b2 interfaceC20820b2 = this.f13175i;
                if (interfaceC20820b2 != null) {
                    InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                }
                this.f13175i = null;
                InterfaceC20820b2 interfaceC20820b3 = this.f13170d;
                if (interfaceC20820b3 != null) {
                    InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
                }
                this.f13170d = null;
                m12163r();
                m12164s();
                m12160n();
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final String m12159m() {
        return "mac";
    }

    /* JADX INFO: renamed from: n */
    public final void m12160n() {
        this.f13179m = 1;
    }

    /* JADX INFO: renamed from: p */
    public final void m12161p() throws Throwable {
        m12102a(this.f13168b.m12505b());
    }

    /* JADX INFO: renamed from: q */
    public final void m12162q() {
        this.f13171e = false;
    }

    /* JADX INFO: renamed from: r */
    public final void m12163r() {
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                InterfaceC20820b2 interfaceC20820b2 = this.f13182p;
                if (interfaceC20820b2 != null) {
                    InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                }
                this.f13182p = null;
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m12164s() {
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                InterfaceC20820b2 interfaceC20820b2 = this.f13178l;
                if (interfaceC20820b2 != null) {
                    InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                }
                this.f13178l = null;
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2773d m12168a() {
            return m12169b();
        }

        /* JADX INFO: renamed from: b */
        public final C2773d m12169b() {
            return (C2773d) C2773d.f13166s.getValue();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$y */
    public static final class y extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13329a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f13330b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ LinkedHashMap f13331c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C2817z f13332d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LinkedHashSet f13333e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C2773d f13334f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C2767a.b f13335g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(LinkedHashMap linkedHashMap, C2817z c2817z, LinkedHashSet linkedHashSet, C2773d c2773d, C2767a.b bVar, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13331c = linkedHashMap;
            this.f13332d = c2817z;
            this.f13333e = linkedHashSet;
            this.f13334f = c2773d;
            this.f13335g = bVar;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((y) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            y yVar = new y(this.f13331c, this.f13332d, this.f13333e, this.f13334f, this.f13335g, interfaceC2014e);
            yVar.f13330b = obj;
            return yVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Iterator it;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13329a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f13330b;
                ArrayList arrayList = new ArrayList();
                arrayList.add(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b(), null, new a(this.f13332d, this.f13333e, this.f13334f, this.f13335g, null), 2, null));
                for (Map.Entry entry : this.f13331c.entrySet()) {
                    arrayList.add(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b(), null, new b(this.f13332d, (String) entry.getKey(), (Set) entry.getValue(), this.f13334f, this.f13335g, null), 2, null));
                }
                it = arrayList.iterator();
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = (Iterator) this.f13330b;
                C20234p.m95621b(obj);
            }
            while (it.hasNext()) {
                InterfaceC20905u0 interfaceC20905u0 = (InterfaceC20905u0) it.next();
                this.f13330b = it;
                this.f13329a = 1;
                if (interfaceC20905u0.mo76751o0(this) == objM10689f) {
                    return objM10689f;
                }
            }
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$y$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: a */
            public int f13336a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2817z f13337b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ LinkedHashSet f13338c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C2773d f13339d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C2767a.b f13340e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2817z c2817z, LinkedHashSet linkedHashSet, C2773d c2773d, C2767a.b bVar, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f13337b = c2817z;
                this.f13338c = linkedHashSet;
                this.f13339d = c2773d;
                this.f13340e = bVar;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f13337b, this.f13338c, this.f13339d, this.f13340e, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f13336a != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C2785j c2785jM12550b = this.f13337b.m12550b();
                LinkedHashSet linkedHashSet = this.f13338c;
                final C2773d c2773d = this.f13339d;
                final C2767a.b bVar = this.f13340e;
                c2785jM12550b.m12274a(linkedHashSet, new InterfaceC16567l() { // from class: i8.s
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C2773d.y.a.m12218a(c2773d, bVar, (List) obj2);
                    }
                });
                return C20221e0.f100007a;
            }

            /* JADX INFO: renamed from: a */
            public static final Map m12218a(C2773d c2773d, C2767a.b bVar, List list) {
                return c2773d.m12100a(bVar.m12010a(), list);
            }
        }

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$y$b */
        public static final class b extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: a */
            public int f13341a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2817z f13342b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f13343c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ Set f13344d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C2773d f13345e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ C2767a.b f13346f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2817z c2817z, String str, Set set, C2773d c2773d, C2767a.b bVar, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f13342b = c2817z;
                this.f13343c = str;
                this.f13344d = set;
                this.f13345e = c2773d;
                this.f13346f = bVar;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new b(this.f13342b, this.f13343c, this.f13344d, this.f13345e, this.f13346f, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f13341a != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C2791m c2791mM12552d = this.f13342b.m12552d();
                final String str = this.f13343c;
                Set set = this.f13344d;
                final C2773d c2773d = this.f13345e;
                final C2767a.b bVar = this.f13346f;
                c2791mM12552d.m12326a(str, set, new InterfaceC16556a() { // from class: i8.t
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2773d.y.b.m12220a(c2773d, bVar, str);
                    }
                });
                return C20221e0.f100007a;
            }

            /* JADX INFO: renamed from: a */
            public static final C2795o m12220a(C2773d c2773d, C2767a.b bVar, String str) {
                return c2773d.m12140c(bVar.m12010a(), str);
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$j */
    public static final class j extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13238a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2767a.b f13239b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16567l f13240c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f13241d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C2767a.b bVar, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13239b = bVar;
            this.f13240c = interfaceC16567l;
            this.f13241d = interfaceC16567l2;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new j(this.f13239b, this.f13240c, this.f13241d, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f13238a != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                if (C19614g0.m93923o0(this.f13239b.m12010a())) {
                    throw new IllegalArgumentException("当前账号 appId 为空，请先登录");
                }
                C2767a c2767a = C2767a.f13136a;
                if (!C2767a.m11991a(c2767a, this.f13239b, false, 2, null)) {
                    throw new IllegalStateException("账号或服务配置已变更，请重新获取个人二维码");
                }
                final String strM11768b = C2766g.m11988a(C2766g.m11988a((C2766g) AbstractC2745c.f13045i.m11866d("api/personal/getQrCode", new Object[0]).m11860j(), "appId", (Object) this.f13239b.m12010a(), false, 4, (Object) null), "proxyIp", (Object) "", false, 4, (Object) null).m11768b();
                C2767a.b bVar = this.f13239b;
                final InterfaceC16567l interfaceC16567l = this.f13240c;
                if (!C2767a.m11992a(c2767a, bVar, false, new InterfaceC16556a() { // from class: i8.l
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2773d.j.m12188a(interfaceC16567l, strM11768b);
                    }
                }, 2, null)) {
                    try {
                        this.f13241d.invoke(new IllegalStateException("账号或服务配置已变更，请重新获取个人二维码"));
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
                return C20221e0.f100007a;
            } catch (CancellationException e11) {
                throw e11;
            } catch (Exception e12) {
                try {
                    this.f13241d.invoke(e12);
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static final C20221e0 m12188a(InterfaceC16567l interfaceC16567l, String str) {
            try {
                interfaceC16567l.invoke(str);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m12156i() {
        return this.f13183q;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC20877n0 m12151f() {
        return (InterfaceC20877n0) this.f13167a.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12153g() {
        return AbstractC2799q.m12386e().length() > 0 || AbstractC2799q.m12396j().length() > 0;
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$p */
    public static final class p extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13284a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2767a.b f13285b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16572q f13286c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f13287d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2773d f13288e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16567l f13289f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC16567l f13290g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C2767a.b bVar, InterfaceC16572q interfaceC16572q, long j10, C2773d c2773d, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13285b = bVar;
            this.f13286c = interfaceC16572q;
            this.f13287d = j10;
            this.f13288e = c2773d;
            this.f13289f = interfaceC16567l;
            this.f13290g = interfaceC16567l2;
        }

        /* JADX INFO: renamed from: a */
        public static final C20221e0 m12206a(final C2767a.b bVar, final InterfaceC16567l interfaceC16567l, final String str, final InterfaceC16567l interfaceC16567l2) {
            if (!C2767a.m11992a(C2767a.f13136a, bVar, false, new InterfaceC16556a() { // from class: i8.r
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C2773d.p.m12208b(bVar, interfaceC16567l, str, interfaceC16567l2);
                }
            }, 2, null)) {
                try {
                    interfaceC16567l2.invoke(new IllegalStateException("账号会话已变更，发送结果已隔离；请勿自动重发"));
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: b */
        public static final C20221e0 m12208b(C2767a.b bVar, InterfaceC16567l interfaceC16567l, String str, InterfaceC16567l interfaceC16567l2) {
            if (C15526s.m79938b(bVar.m12015f(), AbstractC2799q.m12396j())) {
                try {
                    interfaceC16567l.invoke(str);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } else {
                try {
                    interfaceC16567l2.invoke(new IllegalStateException("账号已切换，发送结果已隔离"));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new p(this.f13285b, this.f13286c, this.f13287d, this.f13288e, this.f13289f, this.f13290g, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13284a;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    if (!C2767a.f13136a.m11996a(this.f13285b, false)) {
                        throw new IllegalStateException("账号会话已变更或未登录");
                    }
                    InterfaceC16572q interfaceC16572q = this.f13286c;
                    C2767a.b bVar = this.f13285b;
                    Long lM71959f = C13431b.m71959f(this.f13287d);
                    this.f13284a = 1;
                    obj = interfaceC16572q.invoke(bVar, lM71959f, this);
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
                String str = (String) obj;
                if (!C2767a.f13136a.m11996a(this.f13285b, false)) {
                    throw new IllegalStateException("账号会话已变更，发送结果已隔离；请勿自动重发");
                }
                C2817z c2817zM12082a = this.f13288e.m12082a(this.f13285b);
                if (c2817zM12082a == null) {
                    throw new IllegalStateException("账号会话已变更");
                }
                InterfaceC16567l interfaceC16567lM12246b = c2817zM12082a.m12551c().m12246b();
                try {
                    C2773d c2773d = this.f13288e;
                    AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                    defaultJson.m83166d();
                    WxMessage.Companion companion = WxMessage.Companion;
                    Object objM97552r0 = C20771a0.m97552r0(c2773d.m12099a(C20802q.m97718e(defaultJson.m83163a(companion.serializer(), str)), this.f13285b, c2817zM12082a));
                    AbstractC16581b defaultJson2 = SerializationExtsKt.getDefaultJson();
                    defaultJson2.m83166d();
                    final String strM83164b = defaultJson2.m83164b(C15114a.m78173t(companion.serializer()), objM97552r0);
                    final C2767a.b bVar2 = this.f13285b;
                    final InterfaceC16567l interfaceC16567l = this.f13289f;
                    final InterfaceC16567l interfaceC16567l2 = this.f13290g;
                    interfaceC16567lM12246b.invoke(new InterfaceC16556a() { // from class: i8.p
                        @Override // no.InterfaceC16556a
                        public final Object invoke() {
                            return C2773d.p.m12206a(bVar2, interfaceC16567l, strM83164b, interfaceC16567l2);
                        }
                    });
                } catch (Exception e10) {
                    final InterfaceC16567l interfaceC16567l3 = this.f13290g;
                    interfaceC16567lM12246b.invoke(new InterfaceC16556a() { // from class: i8.q
                        @Override // no.InterfaceC16556a
                        public final Object invoke() {
                            return C2773d.p.m12207a(interfaceC16567l3, e10);
                        }
                    });
                }
            } catch (Exception e11) {
                try {
                    this.f13290g.invoke(e11);
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((p) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX INFO: renamed from: a */
        public static final C20221e0 m12207a(InterfaceC16567l interfaceC16567l, Exception exc) {
            try {
                interfaceC16567l.invoke(exc);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final C2773d m12079h() {
        return c.f13187a.m12170a();
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$l */
    public static final class l extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13251a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AudioFile2TextBody f13253c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f13254d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC16567l f13255e;

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$l$a */
        public static final class a extends AbstractC13442m implements InterfaceC16567l {

            /* JADX INFO: renamed from: a */
            public int f13256a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2773d f13257b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ AudioFile2TextBody f13258c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2773d c2773d, AudioFile2TextBody audioFile2TextBody, InterfaceC2014e interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f13257b = c2773d;
                this.f13258c = audioFile2TextBody;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(InterfaceC2014e interfaceC2014e) {
                return new a(this.f13257b, this.f13258c, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f13256a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    if (i10 == 2) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                ProxyResult proxyResultM12300d = C2788k0.f13403b.m12301a().m12300d();
                if (proxyResultM12300d == null) {
                    C18248r0.m88772a("配置信息为空");
                    return null;
                }
                if (AbstractC2786j0.m12292a(proxyResultM12300d)) {
                    AbstractC2775e.m12227b(proxyResultM12300d);
                    if (!this.f13258c.addio.isFile() || this.f13258c.addio.length() <= 0) {
                        C16412h0.m82600a("语音识别音频文件不存在或为空");
                        return null;
                    }
                    AbstractC2763b.m11968a("[Audio2TextOverseas] request start, bytes=" + this.f13258c.addio.length() + ", language=" + this.f13257b.m12150f(this.f13258c.language), null, 1, null);
                    C13222b<String> c13222bM98083c = C20928a.m98083c(((C2760e) ((C2760e) ((C2760e) ((C2760e) AbstractC2745c.m11844a(AbstractC2745c.m11844a(AbstractC2745c.m11844a(AbstractC2745c.f13045i.m11864b("https://swapi.yueqizhixiang.com/dmp/mvoice/pro_api", new Object[0]), "ak", proxyResultM12300d.getAk(), false, 4, null), "sn", proxyResultM12300d.getDeviceId(), false, 4, null), C11807bt.f67003N, this.f13257b.m12150f(this.f13258c.language), false, 4, null)).m11845a(BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS)).m11851b(30000L)).m11852c(30000L)).m11961a(this.f13258c.addio, MediaConst.INSTANCE.getOCTET_STREAM()));
                    this.f13256a = 2;
                    Object objM8713s = C2030f.m8713s(c13222bM98083c, this);
                    if (objM8713s != objM10689f) {
                        return objM8713s;
                    }
                } else {
                    boolean zM12156i = this.f13257b.m12156i();
                    C2773d c2773d = this.f13257b;
                    String strM12265a = C2784i0.f13388a.m12265a(this.f13258c.addio);
                    this.f13256a = 1;
                    Object objM12087a = c2773d.m12087a(strM12265a, zM12156i, this);
                    if (objM12087a != objM10689f) {
                        return objM12087a;
                    }
                }
                return objM10689f;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(AudioFile2TextBody audioFile2TextBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13253c = audioFile2TextBody;
            this.f13254d = interfaceC16567l;
            this.f13255e = interfaceC16567l2;
        }

        /* JADX INFO: renamed from: a */
        public static final C20221e0 m12194a(InterfaceC16567l interfaceC16567l, Throwable th2) {
            String simpleName = th2.getClass().getSimpleName();
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            AbstractC2763b.m11968a("[Audio2TextOverseas] request failed: " + simpleName + ": " + message, null, 1, null);
            interfaceC16567l.invoke(th2);
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2773d.this.new l(this.f13253c, this.f13254d, this.f13255e, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13251a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                a aVar = new a(C2773d.this, this.f13253c, null);
                final InterfaceC16567l interfaceC16567l = this.f13254d;
                InterfaceC16567l interfaceC16567l2 = new InterfaceC16567l() { // from class: i8.n
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C2773d.l.m12194a(interfaceC16567l, (Throwable) obj2);
                    }
                };
                final InterfaceC16567l interfaceC16567l3 = this.f13255e;
                InterfaceC16567l interfaceC16567l4 = new InterfaceC16567l() { // from class: i8.o
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C2773d.l.m12193a(interfaceC16567l3, (String) obj2);
                    }
                };
                this.f13251a = 1;
                if (AbstractC2775e.m12225a(30000L, aVar, interfaceC16567l2, interfaceC16567l4, null, this, 16, null) == objM10689f) {
                    return objM10689f;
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

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX INFO: renamed from: a */
        public static final C20221e0 m12193a(InterfaceC16567l interfaceC16567l, String str) {
            AbstractC2763b.m11968a("[Audio2TextOverseas] request success, responseLength=" + str.length(), null, 1, null);
            interfaceC16567l.invoke(str);
            return C20221e0.f100007a;
        }
    }

    public /* synthetic */ C2773d(C15509j c15509j) {
        this();
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$k */
    public static final class k extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13242a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16567l f13244c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l f13245d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AudioJson2TextBody f13246e;

        /* JADX INFO: renamed from: com.artillery.wechat.helper.d$k$a */
        public static final class a extends AbstractC13442m implements InterfaceC16567l {

            /* JADX INFO: renamed from: a */
            public int f13247a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2773d f13248b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ AudioJson2TextBody f13249c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ boolean f13250d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2773d c2773d, AudioJson2TextBody audioJson2TextBody, boolean z10, InterfaceC2014e interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f13248b = c2773d;
                this.f13249c = audioJson2TextBody;
                this.f13250d = z10;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(InterfaceC2014e interfaceC2014e) {
                return new a(this.f13248b, this.f13249c, this.f13250d, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f13247a;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C2773d c2773d = this.f13248b;
                String strM12264a = C2784i0.f13388a.m12264a(this.f13249c);
                boolean z10 = this.f13250d;
                this.f13247a = 1;
                Object objM12087a = c2773d.m12087a(strM12264a, z10, this);
                return objM12087a == objM10689f ? objM10689f : objM12087a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, AudioJson2TextBody audioJson2TextBody, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13244c = interfaceC16567l;
            this.f13245d = interfaceC16567l2;
            this.f13246e = audioJson2TextBody;
        }

        /* JADX INFO: renamed from: a */
        public static final String m12190a(ProxyResult proxyResult, C2773d c2773d, AudioJson2TextBody audioJson2TextBody) {
            AbstractC2775e.m12223a(proxyResult);
            String access_token = c2773d.m12083a(proxyResult).getAccess_token();
            if (access_token == null) {
                access_token = "";
            }
            String str = access_token;
            if (C19614g0.m93923o0(str)) {
                C18248r0.m88772a("token为空");
                return null;
            }
            C2766g c2766gM11866d = AbstractC2745c.f13045i.m11866d("http://vop.baidu.com/server_api", new Object[0]);
            AudioJson2TextBody audioJson2TextBodyCopy$default = AudioJson2TextBody.copy$default(audioJson2TextBody, null, 0L, null, 0, 0, null, null, null, null, str, 511, null);
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            return c2766gM11866d.m11989b(defaultJson.m83164b(C15114a.m78173t(AudioJson2TextBody.Companion.serializer()), audioJson2TextBodyCopy$default)).m11768b();
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2773d.this.new k(this.f13244c, this.f13245d, this.f13246e, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13242a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                try {
                    final ProxyResult proxyResultM12300d = C2788k0.f13403b.m12301a().m12300d();
                    if (proxyResultM12300d == null) {
                        try {
                            throw new IllegalStateException("配置信息为空");
                        } catch (Exception e10) {
                            e = e10;
                            try {
                                this.f13244c.invoke(e);
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                            return C20221e0.f100007a;
                        }
                    }
                    boolean zM12292a = AbstractC2786j0.m12292a(proxyResultM12300d);
                    final C2773d c2773d = C2773d.this;
                    if (zM12292a) {
                        final AudioJson2TextBody audioJson2TextBody = this.f13246e;
                        AbstractC2775e.m12226a(new InterfaceC16556a() { // from class: i8.m
                            @Override // no.InterfaceC16556a
                            public final Object invoke() {
                                return C2773d.k.m12190a(proxyResultM12300d, c2773d, audioJson2TextBody);
                            }
                        }, this.f13244c, this.f13245d);
                        return C20221e0.f100007a;
                    }
                    a aVar = new a(C2773d.this, this.f13246e, c2773d.m12156i(), null);
                    InterfaceC16567l interfaceC16567l = this.f13244c;
                    InterfaceC16567l interfaceC16567l2 = this.f13245d;
                    this.f13242a = 1;
                    if (AbstractC2775e.m12224a(30000L, aVar, interfaceC16567l, interfaceC16567l2, "平台语音识别", this) == objM10689f) {
                        return objM10689f;
                    }
                } catch (Exception e12) {
                    e = e12;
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

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.d$h */
    public static final class h extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13227a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C2767a.b f13228b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C2773d f13229c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f13230d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f13231e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16567l f13232f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC16567l f13233g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C2767a.b bVar, C2773d c2773d, boolean z10, boolean z11, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13228b = bVar;
            this.f13229c = c2773d;
            this.f13230d = z10;
            this.f13231e = z11;
            this.f13232f = interfaceC16567l;
            this.f13233g = interfaceC16567l2;
        }

        /* JADX WARN: Type inference failed for: r6v2, types: [T, java.lang.IllegalStateException] */
        /* JADX INFO: renamed from: a */
        public static final C20221e0 m12185a(Boolean bool, C2773d c2773d, C15510j0 c15510j0, C15510j0 c15510j1, boolean z10, C2767a.b bVar, boolean z11, Throwable th2) throws Throwable {
            if (C15526s.m79938b(bool, Boolean.FALSE)) {
                C2773d.m12067a(c2773d, false, 1, (Object) null);
                c15510j0.f83335a = "{\"Code\":0,\"Message\":\"已确认账号退出\"}";
                c15510j1.f83335a = null;
            } else if (C15526s.m79938b(bool, Boolean.TRUE)) {
                C2767a.f13136a.m11994a(WxAccountStatus.ONLINE);
                if (z10) {
                    C2773d.m12066a(c2773d, new MessageSyncBody(bVar.m12010a(), (Integer) null, (String) null, 6, (C15509j) null), 0L, 2, null);
                    c2773d.m12161p();
                } else if (z11) {
                    C2790l0.f13408e.m12319a().m12313a(bVar.m12010a());
                }
            } else {
                if (bool != null) {
                    C16666h.m83504a();
                    return null;
                }
                c15510j1.f83335a = new IllegalStateException("退出结果待确认，请稍后重试", th2);
            }
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new h(this.f13228b, this.f13229c, this.f13230d, this.f13231e, this.f13232f, this.f13233g, interfaceC2014e);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r5v12, types: [T, java.lang.String] */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM12000d;
            C2524c.m10689f();
            if (this.f13227a != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            final C15510j0 c15510j0 = new C15510j0();
            final C15510j0 c15510j1 = new C15510j0();
            try {
                if (C19614g0.m93923o0(this.f13228b.m12010a())) {
                    C2767a c2767a = C2767a.f13136a;
                    synchronized (c2767a.m12000d()) {
                        c2767a.m11994a(WxAccountStatus.IDLE);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                    }
                    c15510j0.f83335a = "{\"Code\":0,\"Message\":\"当前无登录账号\"}";
                } else {
                    ?? M11768b = C2765f.m11986a((C2765f) AbstractC2745c.f13045i.m11865c("api/Login/LogOut", new Object[0]).m11860j(), "appId", (Object) this.f13228b.m12010a(), false, 4, (Object) null).m11768b();
                    AbstractC2763b.m11968a("退出状态 = " + ((String) M11768b), null, 1, null);
                    AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                    defaultJson.m83166d();
                    BWrapResult bWrapResult = (BWrapResult) defaultJson.m83163a(BWrapResult.Companion.serializer(), M11768b);
                    if (!BWrapResult.isSucceed$default(bWrapResult, 0, 1, null) && !this.f13229c.m12149e(M11768b) && !this.f13229c.m12147d(M11768b)) {
                        String message = bWrapResult.getMessage();
                        if (message == null) {
                            message = "退出登录失败";
                        }
                        throw new IllegalStateException(message);
                    }
                    C2767a c2767a2 = C2767a.f13136a;
                    C2767a.b bVar = this.f13228b;
                    final C2773d c2773d = this.f13229c;
                    if (!C2767a.m11992a(c2767a2, bVar, false, new InterfaceC16556a() { // from class: i8.i
                        @Override // no.InterfaceC16556a
                        public final Object invoke() {
                            return C2773d.h.m12184a(c2773d);
                        }
                    }, 2, null)) {
                        throw new IllegalStateException("账号会话已变更，旧退出结果已隔离");
                    }
                    c15510j0.f83335a = M11768b;
                }
                objM12000d = C2767a.f13136a.m12000d();
                C2773d c2773d2 = this.f13229c;
                synchronized (objM12000d) {
                    c2773d2.f13172f.set(false);
                    C20221e0 c20221e1 = C20221e0.f100007a;
                    T t10 = c15510j0.f83335a;
                    if (t10 != 0) {
                        try {
                            this.f13232f.invoke(t10);
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        InterfaceC16567l interfaceC16567l = this.f13233g;
                        try {
                            Object illegalStateException = (Throwable) c15510j1.f83335a;
                            if (illegalStateException == null) {
                                illegalStateException = new IllegalStateException("退出登录失败");
                            }
                            interfaceC16567l.invoke(illegalStateException);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                    return C20221e0.f100007a;
                }
            } catch (Throwable th2) {
                try {
                    c15510j1.f83335a = th2;
                    C2767a c2767a3 = C2767a.f13136a;
                    if (C2767a.m11992a(c2767a3, this.f13228b, false, new InterfaceC16556a() { // from class: i8.j
                        @Override // no.InterfaceC16556a
                        public final Object invoke() {
                            return C2773d.h.m12183a();
                        }
                    }, 2, null)) {
                        final Boolean boolM12155i = this.f13229c.m12155i(this.f13228b.m12010a());
                        final C2767a.b bVar2 = this.f13228b;
                        final C2773d c2773d3 = this.f13229c;
                        final boolean z10 = this.f13230d;
                        final boolean z11 = this.f13231e;
                        C2767a.m11992a(c2767a3, bVar2, false, new InterfaceC16556a() { // from class: i8.k
                            @Override // no.InterfaceC16556a
                            public final Object invoke() {
                                return C2773d.h.m12185a(boolM12155i, c2773d3, c15510j0, c15510j1, z10, bVar2, z11, th2);
                            }
                        }, 2, null);
                    }
                    Throwable th3 = (Throwable) c15510j1.f83335a;
                    if (th3 != null) {
                        AbstractC2763b.m11968a("退出失败: " + th3.getMessage(), null, 1, null);
                    }
                    objM12000d = c2767a3.m12000d();
                    C2773d c2773d4 = this.f13229c;
                    synchronized (objM12000d) {
                        c2773d4.f13172f.set(false);
                        C20221e0 c20221e2 = C20221e0.f100007a;
                    }
                } catch (Throwable th4) {
                    Object objM12000d2 = C2767a.f13136a.m12000d();
                    C2773d c2773d5 = this.f13229c;
                    synchronized (objM12000d2) {
                        c2773d5.f13172f.set(false);
                        C20221e0 c20221e3 = C20221e0.f100007a;
                        throw th4;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static final C20221e0 m12184a(C2773d c2773d) {
            C2773d.m12067a(c2773d, false, 1, (Object) null);
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: a */
        public static final C20221e0 m12183a() {
            C2767a.f13136a.m11994a(WxAccountStatus.UNKNOWN);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: e */
    public final OkHttpClient m12148e() {
        return (OkHttpClient) this.f13169c.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final String m12145d(String str, String str2) {
        String strM93824Q = C19606c0.m93824Q(str, "\r\n", "\n", false, 4, null);
        String str3 = str2 + ":\n";
        return C19606c0.m93828U(strM93824Q, str3, false, 2, null) ? C19614g0.m93920m1(C19614g0.m93869F0(strM93824Q, str3)).toString() : str;
    }

    /* JADX INFO: renamed from: d */
    public final void m12146d() {
        synchronized (C2767a.f13136a.m12000d()) {
            m12143c(true);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12142c(InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C20852i.m97865d(m12151f(), null, null, new j(C2767a.f13136a.m11993a(), interfaceC16567l2, interfaceC16567l, null), 3, null);
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m12144c(String str) throws IllegalAccessException, IOException, InvocationTargetException {
        byte[] bArrBytes;
        Response responseExecute = m12148e().newCall(new Request.Builder().url(str).get().build()).execute();
        try {
            if (!responseExecute.isSuccessful()) {
                throw new IllegalStateException("语音文件下载失败：HTTP " + responseExecute.code());
            }
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody != null && (bArrBytes = responseBodyBody.bytes()) != null) {
                if (bArrBytes.length == 0) {
                    bArrBytes = null;
                }
                if (bArrBytes != null) {
                    C15099c.m78093a(responseExecute, null);
                    return bArrBytes;
                }
            }
            throw new IllegalStateException("语音文件内容为空");
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(responseExecute, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12141c() {
        synchronized (C2767a.f13136a.m12000d()) {
            this.f13181o.m12549a();
            this.f13181o = new C2817z();
            this.f13180n = null;
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12143c(boolean z10) {
        if (z10) {
            C2811w.f13482a.m12470a();
        }
        m12158l();
        C2790l0.f13408e.m12319a().m12316e();
        C2872d.f13555a.m12602e();
    }

    /* JADX INFO: renamed from: b */
    public final void m12136b(InterfaceC16567l interfaceC16567l) {
        interfaceC16567l.getClass();
        this.f13173g.remove(interfaceC16567l);
    }

    /* JADX INFO: renamed from: b */
    public final void m12135b(InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.getClass();
        this.f13174h.remove(interfaceC16556a);
    }

    /* JADX INFO: renamed from: b */
    public final C2766g m12128b(InitBody initBody, boolean z10) {
        C2766g c2766g = (C2766g) AbstractC2762a.m11966a(AbstractC2745c.f13045i.m11866d("service/botwatch/api/queryDevcie", new Object[0]), z10);
        InitBody initBodyCopy$default = InitBody.copy$default(initBody, null, null, ResultKt.QUERY_DEVICE_TYPE, 3, null);
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        return c2766g.m11989b(defaultJson.m83164b(C15114a.m78173t(InitBody.Companion.serializer()), initBodyCopy$default));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C2776e0 m12069b(C2773d c2773d, String str, C2749c c2749c, Long l10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c2749c = null;
        }
        if ((i10 & 4) != 0) {
            l10 = null;
        }
        return c2773d.m12129b(str, c2749c, l10);
    }

    /* JADX INFO: renamed from: b */
    public final void m12137b(InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C20852i.m97865d(m12151f(), null, null, new i(interfaceC16567l2, interfaceC16567l, null), 3, null);
    }

    /* JADX INFO: renamed from: b */
    public final String m12132b(String str, String str2) {
        return C2766g.m11988a((C2766g) AbstractC2745c.f13045i.m11866d(str2, new Object[0]).m11860j(), "appId", (Object) str, false, 4, (Object) null).m11768b();
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m12139b(String str) {
        byte[] bArrDecode = Base64.decode(C19614g0.m93886V0(str, ',', str), 0);
        bArrDecode.getClass();
        if (bArrDecode.length == 0) {
            bArrDecode = null;
        }
        if (bArrDecode != null) {
            return bArrDecode;
        }
        C18248r0.m88772a("语音 Base64 内容为空");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m12134b(ChatRoomInfoDetailBody chatRoomInfoDetailBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        chatRoomInfoDetailBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C20852i.m97865d(m12151f(), null, null, new n(chatRoomInfoDetailBody, interfaceC16567l, interfaceC16567l2, null), 3, null);
    }

    /* JADX INFO: renamed from: b */
    public final AccountTokenResult m12130b(ProxyResult proxyResult) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM11768b = ((C2766g) AbstractC2745c.m11844a(AbstractC2745c.m11844a(AbstractC2745c.m11844a(AbstractC2745c.f13045i.m11866d("https://aip.baidubce.com/oauth/2.0/token", new Object[0]), "client_id", proxyResult.getTtsAppKey(), false, 4, null), "client_secret", proxyResult.getTtsAppSecret(), false, 4, null), "grant_type", "client_credentials", false, 4, null)).m11768b();
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        AccountTokenResult accountTokenResult = (AccountTokenResult) defaultJson.m83163a(AccountTokenResult.Companion.serializer(), strM11768b);
        return AccountTokenResult.copy$default(accountTokenResult, null, 0, null, null, null, null, jCurrentTimeMillis + (((long) accountTokenResult.getExpires_in()) * 1000), 63, null);
    }

    /* JADX INFO: renamed from: b */
    public static final C20221e0 m12072b(C2767a.b bVar, C2773d c2773d, C15510j0 c15510j0) {
        if (!C15526s.m79938b(bVar.m12015f(), AbstractC2799q.m12396j())) {
            return C20221e0.f100007a;
        }
        Iterator it = c2773d.f13173g.iterator();
        it.getClass();
        while (it.hasNext()) {
            try {
                ((InterfaceC16567l) it.next()).invoke(c15510j0.f83335a);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public final String m12131b(WxMessage wxMessage) {
        Object obj;
        Iterator it = C20803r.m97728o(wxMessage.fromUserName, wxMessage.toUserName).iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            if (str != null && C19606c0.m93814G(str, "@chatroom", false, 2, null)) {
                obj = next;
                break;
            }
        }
        return (String) obj;
    }

    /* JADX INFO: renamed from: b */
    public final void m12138b(boolean z10) {
        this.f13183q = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m12133b() {
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            m12146d();
            AbstractC2799q.m12399k();
            AbstractC2799q.m12400l();
            AbstractC2799q.m12372a();
            AbstractC2799q.m12389f("");
            m12141c();
            c2767a.m11994a(WxAccountStatus.IDLE);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12123a(InterfaceC16567l interfaceC16567l) {
        interfaceC16567l.getClass();
        if (this.f13173g.contains(interfaceC16567l)) {
            return;
        }
        this.f13173g.add(interfaceC16567l);
    }

    /* JADX INFO: renamed from: a */
    public final void m12122a(InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.getClass();
        if (this.f13174h.contains(interfaceC16556a)) {
            return;
        }
        this.f13174h.add(interfaceC16556a);
    }

    /* JADX INFO: renamed from: a */
    public final String m12091a(SetProxyBody setProxyBody) {
        setProxyBody.getClass();
        C2766g c2766gM11866d = AbstractC2745c.f13045i.m11866d("api/Tools/setproxy", new Object[0]);
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        return c2766gM11866d.m11989b(defaultJson.m83164b(C15114a.m78173t(SetProxyBody.Companion.serializer()), setProxyBody)).m11768b();
    }

    /* JADX INFO: renamed from: a */
    public final void m12124a(InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        InterfaceC20820b2 interfaceC20820b2;
        C20237s c20237s;
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            try {
                boolean z10 = false;
                if (this.f13172f.compareAndSet(false, true)) {
                    InterfaceC20820b2 interfaceC20820b3 = this.f13182p;
                    if ((interfaceC20820b3 != null && interfaceC20820b3.isActive()) || ((interfaceC20820b2 = this.f13178l) != null && interfaceC20820b2.isActive())) {
                        z10 = true;
                    }
                    boolean zM12315c = C2790l0.f13408e.m12319a().m12315c();
                    m12146d();
                    c20237s = new C20237s(c2767a.m11998b(), Boolean.valueOf(z10), Boolean.valueOf(zM12315c));
                } else {
                    c20237s = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c20237s == null) {
            try {
                interfaceC16567l2.invoke(new IllegalStateException("退出登录进行中"));
                return;
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        }
        C20852i.m97865d(m12151f(), null, null, new h((C2767a.b) c20237s.m95622a(), this, ((Boolean) c20237s.m95623b()).booleanValue(), ((Boolean) c20237s.m95624c()).booleanValue(), interfaceC16567l, interfaceC16567l2, null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public final QueryQRResult m12085a(ProxyResult proxyResult, C2749c c2749c) {
        proxyResult.getClass();
        try {
            String strM12090a = m12090a(new LoginQrCodeBody(AbstractC2799q.m12386e(), "", "", m12159m()), "login/getLoginQrCode", c2749c);
            AbstractC2763b.m11968a("queryQrByResult = " + strM12090a, null, 1, null);
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            Object objM83163a = defaultJson.m83163a(QueryQRResult.Companion.serializer(), strM12090a);
            QueryQRResult queryQRResult = (QueryQRResult) objM83163a;
            if (!queryQRResult.isSucceed() && c2749c != null) {
                Integer code = queryQRResult.getCode();
                if (code == null) {
                    code = queryQRResult.getRet();
                }
                String message = queryQRResult.getMessage();
                if (message == null) {
                    message = queryQRResult.getMsg();
                }
                c2749c.m11877a(code, message);
            }
            return (QueryQRResult) objM83163a;
        } catch (Exception e10) {
            if (c2749c != null) {
                c2749c.m11884a(e10, "PARSE");
            }
            e10.printStackTrace();
            return new QueryQRResult((Integer) null, (Integer) null, (Boolean) null, (String) null, (String) null, (QueryQRData) null, (String) null, (String) null, 255, (C15509j) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Call m12101a(InitBody initBody, boolean z10) {
        initBody.getClass();
        return m12128b(initBody, z10).newCall();
    }

    /* JADX INFO: renamed from: a */
    public final String m12090a(LoginQrCodeBody loginQrCodeBody, String str, C2749c c2749c) {
        C2766g c2766g = (C2766g) AbstractC2745c.f13045i.m11866d(str, new Object[0]).m11860j();
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        return m12098a(c2766g.m11989b(defaultJson.m83164b(C15114a.m78173t(LoginQrCodeBody.Companion.serializer()), loginQrCodeBody)).newCall(), c2749c, "get_qr", C20803r.m97728o("appId", "proxyIp", "regionId", "type"));
    }

    /* JADX INFO: renamed from: a */
    public final String m12098a(Call call, C2749c c2749c, String str, List list) throws Exception {
        String strString;
        Throwable th2;
        if (c2749c != null) {
            c2749c.m11883a(str, call.request(), list);
        }
        long jNanoTime = System.nanoTime();
        if (C15526s.m79938b(str, "check_login")) {
            AbstractC2763b.m11968a("[LoginHttp] request=checkLogin started", null, 1, null);
        }
        try {
            Response responseExecute = call.execute();
            if (c2749c != null) {
                try {
                    c2749c.m11886b(responseExecute.code());
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        C15099c.m78093a(responseExecute, th3);
                        throw th4;
                    }
                }
            }
            if (!responseExecute.isSuccessful()) {
                if (C15526s.m79938b(str, "check_login")) {
                    AbstractC2763b.m11968a("[LoginHttp] request=checkLogin http=" + responseExecute.code(), null, 1, null);
                }
                throw new IOException("HTTP " + responseExecute.code());
            }
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody != null && (strString = responseBodyBody.string()) != null) {
                if (C15526s.m79938b(str, "check_login")) {
                    AbstractC2763b.m11968a("[LoginHttp] request=checkLogin http=" + responseExecute.code() + " elapsedMs=" + ((System.nanoTime() - jNanoTime) / ((long) CrashStatKey.STATS_REPORT_FINISHED)), null, 1, null);
                    th2 = null;
                } else {
                    th2 = null;
                }
                C15099c.m78093a(responseExecute, th2);
                return strString;
            }
            throw new IOException("响应体为空");
        } catch (Exception e10) {
            if (c2749c != null) {
                C2749c.m11874a(c2749c, e10, null, 2, null);
            }
            if (C15526s.m79938b(str, "check_login")) {
                AbstractC2763b.m11968a("[LoginHttp] request=checkLogin error=" + e10.getClass().getSimpleName() + " elapsedMs=" + ((System.nanoTime() - jNanoTime) / ((long) CrashStatKey.STATS_REPORT_FINISHED)), null, 1, null);
            }
            throw e10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m12089a(LoginCheckBody loginCheckBody, C2749c c2749c, long j10) {
        loginCheckBody.getClass();
        C2766g c2766g = (C2766g) AbstractC2745c.f13045i.m11866d("login/checkLogin", new Object[0]).m11860j();
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        Call callNewCall = c2766g.m11989b(defaultJson.m83164b(C15114a.m78173t(LoginCheckBody.Companion.serializer()), loginCheckBody)).newCall();
        long nanos = TimeUnit.MILLISECONDS.toNanos(C18912h.m91901m(j10, 1L, BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS));
        long jTimeoutNanos = callNewCall.timeout().timeoutNanos();
        C18264z0 c18264z0Timeout = callNewCall.timeout();
        if (jTimeoutNanos != 0) {
            nanos = Math.min(jTimeoutNanos, nanos);
        }
        c18264z0Timeout.timeout(nanos, TimeUnit.NANOSECONDS);
        return m12098a(callNewCall, c2749c, "check_login", C20803r.m97728o("appId", "uuid", "autoSliding", "proxyIp"));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Boolean m12054a(C2773d c2773d, String str, C2749c c2749c, Long l10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            l10 = null;
        }
        return c2773d.m12086a(str, c2749c, l10);
    }

    /* JADX INFO: renamed from: a */
    public final Boolean m12086a(String str, C2749c c2749c, Long l10) {
        str.getClass();
        return m12129b(str, c2749c, l10).m12230b();
    }

    /* JADX INFO: renamed from: a */
    public final void m12110a(ContractDetailBody contractDetailBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        contractDetailBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C20852i.m97865d(m12151f(), null, null, new o(contractDetailBody, interfaceC16567l, interfaceC16567l2, null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public final String m12095a(String str) {
        String strM12398k = AbstractC2799q.m12398k(str);
        if (strM12398k.length() == 0) {
            strM12398k = AbstractC2799q.m12396j();
        }
        return strM12398k.length() == 0 ? str : strM12398k;
    }

    /* JADX INFO: renamed from: a */
    public final String m12096a(String str, String str2) {
        Object next;
        WxLoginRecord wxLoginRecord;
        Iterator it = AbstractC2799q.m12388f().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            wxLoginRecord = (WxLoginRecord) next;
            if (C15526s.m79938b(wxLoginRecord.appId, str)) {
                break;
            }
        } while (!C15526s.m79938b(wxLoginRecord.wxid, str2));
        WxLoginRecord wxLoginRecord2 = (WxLoginRecord) next;
        String str3 = wxLoginRecord2 != null ? wxLoginRecord2.nickName : null;
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: a */
    public final void m12125a(InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16572q interfaceC16572q) {
        C20852i.m97865d(m12151f(), null, null, new p(C2767a.f13136a.m11993a(), interfaceC16572q, this.f13176j.incrementAndGet(), this, interfaceC16567l2, interfaceC16567l, null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m12106a(C2767a.b bVar, String str) {
        bVar.getClass();
        str.getClass();
        if (m12147d(str)) {
            m12065a(this, bVar, Boolean.FALSE, false, 4, (Object) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12114a(MessageBody messageBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        messageBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        m12125a(interfaceC16567l, interfaceC16567l2, new s(messageBody, null));
    }

    /* JADX INFO: renamed from: a */
    public final void m12118a(MessageVoiceBody messageVoiceBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        messageVoiceBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        m12125a(interfaceC16567l, interfaceC16567l2, new t(messageVoiceBody, this, null));
    }

    /* JADX INFO: renamed from: a */
    public final void m12121a(WxVoiceMessage wxVoiceMessage, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        wxVoiceMessage.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        m12125a(interfaceC16567l, interfaceC16567l2, new u(wxVoiceMessage, this, null));
    }

    /* JADX INFO: renamed from: a */
    public final void m12115a(MessageImageBody messageImageBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        messageImageBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        m12125a(interfaceC16567l, interfaceC16567l2, new q(messageImageBody, this, null));
    }

    /* JADX INFO: renamed from: a */
    public final void m12119a(WxImageMessage wxImageMessage, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        wxImageMessage.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        m12125a(interfaceC16567l, interfaceC16567l2, new r(wxImageMessage, this, null));
    }

    /* JADX INFO: renamed from: a */
    public final void m12111a(DownloadImageCDNBody downloadImageCDNBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        downloadImageCDNBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C20852i.m97865d(m12151f(), null, null, new d(downloadImageCDNBody, interfaceC16567l, interfaceC16567l2, null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m12113a(DownloadVoiceBody downloadVoiceBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        downloadVoiceBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C20852i.m97865d(m12151f(), null, null, new f(downloadVoiceBody, interfaceC16567l, interfaceC16567l2, null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m12120a(WxMessage wxMessage, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        wxMessage.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C20852i.m97865d(m12151f(), null, null, new g(wxMessage, interfaceC16567l, interfaceC16567l2, this, null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public final String m12097a(String str, byte[] bArr) throws IllegalAccessException, IOException, InvocationTargetException {
        File file = new File(C14792n.m76668d());
        file.mkdirs();
        File file2 = new File(file, str + ".silk");
        File file3 = new File(file, str + ".mp3");
        C15108l.m78123o(file2, bArr);
        if (file3.exists()) {
            file3.delete();
        }
        if (C16369a.m82461a(file2.getAbsolutePath(), file3.getAbsolutePath()) && file3.isFile() && file3.length() != 0) {
            AbstractC2763b.m11968a("音频文件已成功保存至: " + file3.getAbsolutePath(), null, 1, null);
            String absolutePath = file3.getAbsolutePath();
            absolutePath.getClass();
            return absolutePath;
        }
        C18248r0.m88772a("SILK 语音解码失败");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m12112a(DownloadVideoBody downloadVideoBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        downloadVideoBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C20852i.m97865d(m12151f(), null, null, new e(downloadVideoBody, interfaceC16567l, interfaceC16567l2, null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m12109a(ChatRoomInfoDetailBody chatRoomInfoDetailBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        chatRoomInfoDetailBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C20852i.m97865d(m12151f(), null, null, new m(chatRoomInfoDetailBody, interfaceC16567l, interfaceC16567l2, null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public final String m12088a(ChatRoomInfoDetailBody chatRoomInfoDetailBody) {
        String str = chatRoomInfoDetailBody.ChatroomId;
        if (str == null) {
            str = "";
        }
        if (str.length() != 0) {
            return str;
        }
        String str2 = chatRoomInfoDetailBody.QID;
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: a */
    public final void m12107a(AudioFile2TextBody audioFile2TextBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        audioFile2TextBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C20852i.m97865d(m12151f(), null, null, new l(audioFile2TextBody, interfaceC16567l, interfaceC16567l2, null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public final AccountTokenResult m12083a(ProxyResult proxyResult) {
        a aVar = this.f13177k;
        if (aVar != null && C15526s.m79938b(aVar.m12165a(), proxyResult.getTtsAppKey()) && C15526s.m79938b(aVar.m12166b(), proxyResult.getTtsAppSecret()) && System.currentTimeMillis() < BasicTypeExtsKt.m11963a(Long.valueOf(aVar.m12167c().getExpires_time()), 0L, 1, (Object) null)) {
            return aVar.m12167c();
        }
        AccountTokenResult accountTokenResultM12130b = m12130b(proxyResult);
        this.f13177k = new a(proxyResult.getTtsAppKey(), proxyResult.getTtsAppSecret(), accountTokenResultM12130b);
        return accountTokenResultM12130b;
    }

    /* JADX INFO: renamed from: a */
    public final void m12108a(AudioJson2TextBody audioJson2TextBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2) {
        audioJson2TextBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C20852i.m97865d(m12151f(), null, null, new k(interfaceC16567l, interfaceC16567l2, audioJson2TextBody, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m12087a(String str, boolean z10, InterfaceC2014e interfaceC2014e) throws Throwable {
        x xVar;
        if (interfaceC2014e instanceof x) {
            xVar = (x) interfaceC2014e;
            int i10 = xVar.f13328c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xVar.f13328c = i10 - Integer.MIN_VALUE;
            } else {
                xVar = new x(interfaceC2014e);
            }
        } else {
            xVar = new x(interfaceC2014e);
        }
        Object objM8713s = xVar.f13326a;
        Object objM10689f = C2524c.m10689f();
        int i11 = xVar.f13328c;
        if (i11 == 0) {
            C20234p.m95621b(objM8713s);
            C13222b<String> c13222bM98083c = C20928a.m98083c(((C2766g) ((C2766g) C2766g.m11988a((C2766g) AbstractC2762a.m11966a(AbstractC2745c.f13045i.m11866d("/thrid/app/transcribeAudio", new Object[0]), z10), "audioBase64", (Object) str, false, 4, (Object) null).m11845a(BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS)).m11851b(30000L)).m11852c(30000L));
            xVar.f13328c = 1;
            objM8713s = C2030f.m8713s(c13222bM98083c, xVar);
            if (objM8713s == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objM8713s);
        }
        return AbstractC2786j0.m12291a((String) objM8713s);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m12066a(C2773d c2773d, MessageSyncBody messageSyncBody, long j10, int i10, Object obj) throws Throwable {
        if ((i10 & 2) != 0) {
            j10 = c2773d.f13168b.m12505b();
        }
        c2773d.m12116a(messageSyncBody, j10);
    }

    /* JADX INFO: renamed from: a */
    public final void m12116a(MessageSyncBody messageSyncBody, long j10) throws Throwable {
        Throwable th2;
        messageSyncBody.getClass();
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                if (!this.f13168b.m12507b(j10)) {
                    return;
                }
                InterfaceC20820b2 interfaceC20820b2 = this.f13178l;
                if (interfaceC20820b2 != null) {
                    try {
                        InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
                try {
                    try {
                        this.f13178l = C20852i.m97865d(m12151f(), null, null, new w(j10, messageSyncBody, null), 3, null);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
            th2 = th;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final MessageSyncResult m12084a(MessageSyncBody messageSyncBody) {
        String strString;
        messageSyncBody.getClass();
        try {
            C2766g c2766g = (C2766g) AbstractC2745c.f13045i.m11866d("api/Msg/Sync", new Object[0]).m11860j();
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            Response responseExecute = c2766g.m11989b(defaultJson.m83164b(C15114a.m78173t(MessageSyncBody.Companion.serializer()), messageSyncBody)).newCall().execute();
            try {
                ResponseBody responseBodyBody = responseExecute.body();
                if (responseBodyBody != null && (strString = responseBodyBody.string()) != null) {
                    if (!responseExecute.isSuccessful()) {
                        if (m12147d(strString)) {
                            AbstractC2763b.m11968a("[NetworkOutcome] request=syncMsgByHttp category=BUSINESS accountState=LOGGED_OUT", null, 1, null);
                        } else {
                            AbstractC2763b.m11968a("[NetworkOutcome] request=syncMsgByHttp category=HTTP status=" + responseExecute.code(), null, 1, null);
                            C15099c.m78093a(responseExecute, null);
                            return null;
                        }
                    }
                    C15099c.m78093a(responseExecute, null);
                    AbstractC16581b defaultJson2 = SerializationExtsKt.getDefaultJson();
                    defaultJson2.m83166d();
                    MessageSyncResult messageSyncResult = (MessageSyncResult) defaultJson2.m83163a(MessageSyncResult.Companion.serializer(), strString);
                    AbstractC2763b.m11968a("syncMsgByHttp: Code= " + messageSyncResult.getCode(), null, 1, null);
                    AbstractC2763b.m11968a("syncMsgByHttp: result = ".concat(strString), null, 1, null);
                    if (!messageSyncResult.isSucceed()) {
                        Integer code = messageSyncResult.getCode();
                        String message = messageSyncResult.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        AbstractC2763b.m11968a("[NetworkOutcome] request=syncMsgByHttp category=BUSINESS code=" + code + " message=" + message, null, 1, null);
                    }
                    return messageSyncResult;
                }
                throw new IOException("消息同步响应体为空");
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(responseExecute, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            AbstractC2763b.m11968a("[NetworkError] request=syncMsgByHttp " + C2772c0.m12044a(C2772c0.f13164a, e10, null, 2, null), null, 1, null);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C2817z m12082a(C2767a.b bVar) {
        C2817z c2817z;
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            c2817z = null;
            try {
                if (C2767a.m11991a(c2767a, bVar, false, 2, null) && C15526s.m79938b(bVar.m12015f(), AbstractC2799q.m12396j())) {
                    List listM97728o = C20803r.m97728o(Long.valueOf(bVar.m12012c()), bVar.m12010a(), bVar.m12015f(), Long.valueOf(bVar.m12011b()));
                    if (!C15526s.m79938b(this.f13180n, listM97728o)) {
                        this.f13181o.m12549a();
                        this.f13181o = new C2817z();
                        this.f13180n = listM97728o;
                    }
                    c2817z = this.f13181o;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2817z;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6, types: [T, java.util.ArrayList, java.util.Collection, java.util.List] */
    /* JADX INFO: renamed from: a */
    public final void m12117a(MessageSyncResult messageSyncResult, String str, final C2767a.b bVar) {
        bVar.getClass();
        if (messageSyncResult == null || !messageSyncResult.isSucceed()) {
            return;
        }
        C15510j0 c15510j0 = new C15510j0();
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            try {
                if (c2767a.m11996a(bVar, false) && C15526s.m79938b(bVar.m12015f(), AbstractC2799q.m12396j())) {
                    C2767a.b bVarM11998b = c2767a.m11998b();
                    C2817z c2817zM12082a = m12082a(bVarM11998b);
                    if (c2817zM12082a == null) {
                        return;
                    }
                    List listM12234a = AbstractC2777f.m12234a(messageSyncResult);
                    ArrayList arrayList = new ArrayList(C20804s.m97735v(listM12234a, 10));
                    Iterator it = listM12234a.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Boolean.valueOf(c2817zM12082a.m12550b().m12275a((C2779g) it.next())));
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (((Boolean) it2.next()).booleanValue()) {
                                c2817zM12082a.m12552d().m12325a();
                                break;
                            }
                        }
                    }
                    if (this.f13173g.isEmpty()) {
                        return;
                    }
                    if (str == null) {
                        str = "";
                    }
                    if (str.length() == 0) {
                        str = bVar.m12010a();
                    }
                    String strM12398k = AbstractC2799q.m12398k(str);
                    if (strM12398k.length() == 0) {
                        strM12398k = AbstractC2799q.m12396j();
                    }
                    List<WxMessage> listQueryMessageList = messageSyncResult.queryMessageList(strM12398k);
                    if (listQueryMessageList == null) {
                        listQueryMessageList = C20803r.m97725l();
                    }
                    ?? arrayList2 = new ArrayList();
                    for (Object obj : listQueryMessageList) {
                        if (AbstractC2799q.m12383c(strM12398k.length() == 0 ? str : strM12398k, BasicTypeExtsKt.m11964a(((WxMessage) obj).MsgSeq, (String) null, 1, (Object) null))) {
                            arrayList2.add(obj);
                        }
                    }
                    c15510j0.f83335a = arrayList2;
                    if (arrayList2.isEmpty()) {
                        return;
                    }
                    InterfaceC16567l interfaceC16567lM12246b = c2817zM12082a.m12551c().m12246b();
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    final C15510j0 c15510j1 = new C15510j0();
                    c15510j1.f83335a = c15510j0.f83335a;
                    try {
                        c15510j1.f83335a = m12099a((List) c15510j0.f83335a, bVarM11998b, c2817zM12082a);
                    } finally {
                        interfaceC16567lM12246b.invoke(new InterfaceC16556a() { // from class: i8.c
                            @Override // no.InterfaceC16556a
                            public final Object invoke() {
                                return C2773d.m12061a(bVar, this, c15510j1);
                            }
                        });
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12061a(final C2767a.b bVar, final C2773d c2773d, final C15510j0 c15510j0) {
        C2767a.f13136a.m11997a(bVar, false, new InterfaceC16556a() { // from class: i8.h
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2773d.m12072b(bVar, c2773d, c15510j0);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a */
    public final String m12093a(WxMessage wxMessage, String str) {
        if (m12131b(wxMessage) == null) {
            String str2 = wxMessage.senderWxid;
            return str2 == null ? wxMessage.fromUserName : str2;
        }
        if (C15526s.m79938b(wxMessage.fromUserName, str)) {
            return str;
        }
        String strM12092a = wxMessage.senderWxid;
        if (strM12092a == null && (strM12092a = m12092a(wxMessage)) == null) {
            String str3 = wxMessage.fromUserName;
            strM12092a = null;
            if (str3 != null && !C19606c0.m93814G(str3, "@chatroom", false, 2, null)) {
                return str3;
            }
        }
        return strM12092a;
    }

    /* JADX INFO: renamed from: a */
    public final String m12094a(WxMessage wxMessage, String str, String str2) {
        if (str.length() == 0) {
            return wxMessage.Msg;
        }
        DataStr dataStr = wxMessage.Content;
        String string = dataStr != null ? dataStr.getString() : null;
        if (string == null) {
            string = "";
        }
        String strM12145d = m12145d(string, str);
        Integer num = wxMessage.MsgType;
        int type = MessageType.Text.INSTANCE.getType();
        if (num != null && num.intValue() == type && !C19614g0.m93923o0(strM12145d)) {
            return strM12145d;
        }
        int length = str2.length();
        String str3 = wxMessage.Msg;
        if (length == 0) {
            return str3;
        }
        String str4 = str3 != null ? str3 : "";
        if (C19606c0.m93828U(str4, str, false, 2, null)) {
            return str2 + C19614g0.m93869F0(str4, str);
        }
        return wxMessage.Msg;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0032 A[PHI: r0
      0x0032: PHI (r0v3 java.lang.String) = (r0v2 java.lang.String), (r0v7 java.lang.String) binds: [B:15:0x0027, B:18:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public final String m12092a(WxMessage wxMessage) {
        String string;
        String strM12131b = m12131b(wxMessage);
        if (strM12131b == null || !C15526s.m79938b(wxMessage.fromUserName, strM12131b)) {
            return null;
        }
        DataStr dataStr = wxMessage.Content;
        String string2 = dataStr != null ? dataStr.getString() : null;
        if (string2 == null) {
            string2 = "";
        }
        String str = ":\n";
        if (!C19614g0.m93895a0(string2, ":\n", false, 2, null)) {
            str = ":\r\n";
            if (C19614g0.m93895a0(string2, ":\r\n", false, 2, null)) {
                string = C19614g0.m93920m1(C19614g0.m93908g1(string2, str, null, 2, null)).toString();
                if (string.length() <= 0) {
                }
            }
        } else {
            string = C19614g0.m93920m1(C19614g0.m93908g1(string2, str, null, 2, null)).toString();
            if (string.length() <= 0 && !C19606c0.m93814G(string, "@chatroom", false, 2, null)) {
                return string;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final Map m12100a(String str, List list) throws IllegalAccessException, IOException, InvocationTargetException {
        Map mapM12295a;
        if (list.isEmpty()) {
            return C20795m0.m97642h();
        }
        Call callNewCall = C2766g.m11988a(C2766g.m11988a((C2766g) AbstractC2745c.f13045i.m11866d("api/contacts/getBriefInfo", new Object[0]).m11860j(), "appId", (Object) str, false, 4, (Object) null), "wxids", (Object) list, false, 4, (Object) null).newCall();
        m12126a(callNewCall, 10000L);
        Response responseExecute = callNewCall.execute();
        try {
            if (responseExecute.isSuccessful()) {
                ResponseBody responseBodyBody = responseExecute.body();
                String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                if (strString == null) {
                    strString = "";
                }
                mapM12295a = AbstractC2787k.m12295a(strString);
            } else {
                mapM12295a = null;
            }
            C15099c.m78093a(responseExecute, null);
            return mapM12295a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(responseExecute, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12126a(Call call, long j10) {
        long nanos = TimeUnit.MILLISECONDS.toNanos(C18912h.m91893e(j10, 1L));
        long jTimeoutNanos = call.timeout().timeoutNanos();
        C18264z0 c18264z0Timeout = call.timeout();
        if (jTimeoutNanos != 0) {
            nanos = Math.min(jTimeoutNanos, nanos);
        }
        c18264z0Timeout.timeout(nanos, TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: a */
    public final void m12102a(long j10) throws Throwable {
        Throwable th2;
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                if (!this.f13168b.m12507b(j10)) {
                    return;
                }
                InterfaceC20820b2 interfaceC20820b2 = this.f13182p;
                if (interfaceC20820b2 != null) {
                    try {
                        InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
                try {
                    try {
                        this.f13182p = C20852i.m97865d(m12151f(), null, null, new v(AbstractC2799q.m12384d(), this, j10, null), 3, null);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
            th2 = th;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12127a(boolean z10) {
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            try {
                String strM12384d = AbstractC2799q.m12384d();
                String strM12396j = AbstractC2799q.m12396j();
                m12143c(!z10);
                m12141c();
                AbstractC2799q.m12380b(strM12396j);
                AbstractC2799q.m12401l(strM12384d);
                AbstractC2799q.m12399k();
                AbstractC2799q.m12400l();
                c2767a.m11994a(C19614g0.m93923o0(strM12384d) ? WxAccountStatus.IDLE : WxAccountStatus.LOGGED_OUT);
                if (!C19614g0.m93923o0(strM12384d)) {
                    Iterator it = this.f13174h.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        try {
                            ((InterfaceC16556a) it.next()).invoke();
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m12067a(C2773d c2773d, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        c2773d.m12127a(z10);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m12065a(C2773d c2773d, C2767a.b bVar, Boolean bool, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        c2773d.m12105a(bVar, bool, z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m12105a(C2767a.b bVar, Boolean bool, boolean z10) {
        bVar.getClass();
        m12103a(bVar, new C2776e0(bool, null, 2, null), z10);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m12064a(C2773d c2773d, C2767a.b bVar, C2776e0 c2776e0, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        c2773d.m12103a(bVar, c2776e0, z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m12103a(final C2767a.b bVar, final C2776e0 c2776e0, final boolean z10) {
        bVar.getClass();
        c2776e0.getClass();
        C2767a.f13136a.m11995a(bVar, new InterfaceC16556a() { // from class: i8.d
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2773d.m12062a(c2776e0, this, z10, bVar);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12062a(C2776e0 c2776e0, C2773d c2773d, boolean z10, C2767a.b bVar) {
        Boolean boolM12230b = c2776e0.m12230b();
        if (C15526s.m79938b(boolM12230b, Boolean.FALSE)) {
            c2773d.m12127a(z10);
        } else if (C15526s.m79938b(boolM12230b, Boolean.TRUE)) {
            AbstractC2778f0.m12237a(bVar.m12010a(), c2776e0.m12229a());
            C2767a.f13136a.m11994a(WxAccountStatus.ONLINE);
        } else if (boolM12230b == null) {
            C2767a.f13136a.m11994a(WxAccountStatus.UNKNOWN);
        } else {
            C16666h.m83504a();
            return null;
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a */
    public final void m12104a(C2767a.b bVar, MessageSyncResult messageSyncResult) {
        Integer code;
        bVar.getClass();
        if (C2767a.m11991a(C2767a.f13136a, bVar, false, 2, null)) {
            if (AbstractC2769b.m12019a(messageSyncResult != null ? messageSyncResult.getMessage() : null)) {
                m12065a(this, bVar, Boolean.FALSE, false, 4, (Object) null);
                return;
            }
            if (messageSyncResult != null && messageSyncResult.isSucceed()) {
                m12065a(this, bVar, Boolean.TRUE, false, 4, (Object) null);
            } else if (messageSyncResult == null || (code = messageSyncResult.getCode()) == null || code.intValue() != -13) {
                m12065a(this, bVar, (Boolean) null, false, 4, (Object) null);
            } else {
                m12064a(this, bVar, m12069b(this, bVar.m12010a(), null, null, 6, null), false, 4, (Object) null);
            }
        }
    }
}
