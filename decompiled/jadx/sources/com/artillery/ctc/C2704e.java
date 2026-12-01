package com.artillery.ctc;

import android.util.Base64;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.ctc.base.AsrSilkyModel;
import com.artillery.ctc.base.KeyResult;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.gson.JsonObject;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import com.umeng.ccg.C11902a;
import java.io.UnsupportedEncodingException;
import java.net.Proxy;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15506h0;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p020ap.C1314j;
import p020ap.InterfaceC1311g;
import p278d8.AbstractC13035l;
import p278d8.C13026c;
import p301e8.C13295b;
import p301e8.C13298e;
import p301e8.C13300g;
import p301e8.C13303j;
import p301e8.C13304k;
import p301e8.C13306m;
import p301e8.C13307n;
import p301e8.C13309p;
import p314eo.AbstractC13442m;
import p614rp.C18241o;
import p614rp.C18248r0;
import p687vo.C19604b0;
import p687vo.C19605c;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19618i0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.C20238t;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20804s;
import p765yn.C20808w;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.artillery.ctc.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2704e {

    /* JADX INFO: renamed from: u */
    public static final c f12246u = new c(null);

    /* JADX INFO: renamed from: v */
    public static String f12247v = "";

    /* JADX INFO: renamed from: a */
    public final InterfaceC20227i f12248a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20227i f12249b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i f12250c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20227i f12251d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20227i f12252e;

    /* JADX INFO: renamed from: f */
    public WebSocket f12253f;

    /* JADX INFO: renamed from: g */
    public AsrSilkyModel f12254g;

    /* JADX INFO: renamed from: h */
    public boolean f12255h;

    /* JADX INFO: renamed from: i */
    public OkHttpClient f12256i;

    /* JADX INFO: renamed from: j */
    public int f12257j;

    /* JADX INFO: renamed from: k */
    public InterfaceC20820b2 f12258k;

    /* JADX INFO: renamed from: l */
    public boolean f12259l;

    /* JADX INFO: renamed from: m */
    public AsrSilkyModel f12260m;

    /* JADX INFO: renamed from: n */
    public C13295b f12261n;

    /* JADX INFO: renamed from: o */
    public OkHttpClient f12262o;

    /* JADX INFO: renamed from: p */
    public int f12263p;

    /* JADX INFO: renamed from: q */
    public boolean f12264q;

    /* JADX INFO: renamed from: r */
    public WebSocket f12265r;

    /* JADX INFO: renamed from: s */
    public int f12266s;

    /* JADX INFO: renamed from: t */
    public InterfaceC16567l f12267t;

    /* JADX INFO: renamed from: com.artillery.ctc.e$a */
    public static final class a extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public Object f12268h;

        /* JADX INFO: renamed from: i */
        public int f12269i;

        /* JADX INFO: renamed from: com.artillery.ctc.e$a$a, reason: collision with other inner class name */
        public static final class C21495a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12271h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ byte[] f12272i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C2704e f12273j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21495a(byte[] bArr, C2704e c2704e, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12272i = bArr;
                this.f12273j = c2704e;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((C21495a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new C21495a(this.f12272i, this.f12273j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12271h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                byte[] bArr = this.f12272i;
                if (bArr == null) {
                    C2704e c2704e = this.f12273j;
                    c2704e.m11162A(c2704e.f12260m, new byte[0]);
                } else {
                    boolean z10 = bArr.length == 0;
                    C2704e c2704e2 = this.f12273j;
                    if (z10) {
                        c2704e2.m11179i(c2704e2.f12260m);
                    } else {
                        c2704e2.m11180j(c2704e2.f12260m, this.f12272i);
                    }
                }
                return C20221e0.f100007a;
            }
        }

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
            return C2704e.this.new a(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0032 A[PHI: r1
          0x0032: PHI (r1v3 ap.i) = (r1v8 ap.i), (r1v9 ap.i), (r1v10 ap.i) binds: [B:10:0x0025, B:17:0x005f, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:14:0x003d A[PHI: r1 r9
          0x003d: PHI (r1v2 ap.i) = (r1v11 ap.i), (r1v12 ap.i) binds: [B:12:0x003a, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]
          0x003d: PHI (r9v3 java.lang.Object) = (r9v10 java.lang.Object), (r9v0 java.lang.Object) binds: [B:12:0x003a, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:16:0x0045  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005f -> B:11:0x0032). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r8.f12269i
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L25
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L16
                java.lang.Object r1 = r8.f12268h
                ap.i r1 = (p020ap.InterfaceC1313i) r1
                p739xn.C20234p.m95621b(r9)
                goto L32
            L16:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r9)
                r9 = 0
                return r9
            L1d:
                java.lang.Object r1 = r8.f12268h
                ap.i r1 = (p020ap.InterfaceC1313i) r1
                p739xn.C20234p.m95621b(r9)
                goto L3d
            L25:
                p739xn.C20234p.m95621b(r9)
                com.artillery.ctc.e r9 = com.artillery.ctc.C2704e.this
                ap.g r9 = com.artillery.ctc.C2704e.m11161x(r9)
                ap.i r1 = r9.iterator()
            L32:
                r8.f12268h = r1
                r8.f12269i = r3
                java.lang.Object r9 = r1.mo7060b(r8)
                if (r9 != r0) goto L3d
                goto L61
            L3d:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L62
                java.lang.Object r9 = r1.next()
                byte[] r9 = (byte[]) r9
                yo.j0 r4 = p766yo.C20834e1.m97804b()
                com.artillery.ctc.e$a$a r5 = new com.artillery.ctc.e$a$a
                com.artillery.ctc.e r6 = com.artillery.ctc.C2704e.this
                r7 = 0
                r5.<init>(r9, r6, r7)
                r8.f12268h = r1
                r8.f12269i = r2
                java.lang.Object r9 = p766yo.C20842g.m97842g(r4, r5, r8)
                if (r9 != r0) goto L32
            L61:
                return r0
            L62:
                xn.e0 r9 = p739xn.C20221e0.f100007a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artillery.ctc.C2704e.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$b */
    public static final class b extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public Object f12274h;

        /* JADX INFO: renamed from: i */
        public Object f12275i;

        /* JADX INFO: renamed from: j */
        public int f12276j;

        /* JADX INFO: renamed from: com.artillery.ctc.e$b$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12278h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ byte[] f12279i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C15506h0 f12280j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C2704e f12281k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(byte[] bArr, C15506h0 c15506h0, C2704e c2704e, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12279i = bArr;
                this.f12280j = c15506h0;
                this.f12281k = c2704e;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12279i, this.f12280j, this.f12281k, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f12278h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                byte[] bArr = this.f12279i;
                if (bArr == null) {
                    this.f12280j.f83332a = 0;
                    C2704e c2704e = this.f12281k;
                    c2704e.m11184u(c2704e.f12261n, new byte[0], this.f12280j.f83332a);
                } else {
                    boolean z10 = bArr.length == 0;
                    C2704e c2704e2 = this.f12281k;
                    if (z10) {
                        c2704e2.m11182s(c2704e2.f12261n, this.f12280j.f83332a);
                    } else {
                        c2704e2.m11164F(c2704e2.f12261n, this.f12279i, this.f12280j.f83332a);
                    }
                }
                this.f12280j.f83332a++;
                return C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2704e.this.new b(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x003f A[PHI: r1 r4
          0x003f: PHI (r1v3 ap.i) = (r1v8 ap.i), (r1v9 ap.i), (r1v10 ap.i) binds: [B:10:0x002d, B:17:0x0070, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]
          0x003f: PHI (r4v2 kotlin.jvm.internal.h0) = (r4v0 kotlin.jvm.internal.h0), (r4v1 kotlin.jvm.internal.h0), (r4v6 kotlin.jvm.internal.h0) binds: [B:10:0x002d, B:17:0x0070, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:14:0x004c A[PHI: r1 r4 r10
          0x004c: PHI (r1v2 ap.i) = (r1v11 ap.i), (r1v12 ap.i) binds: [B:12:0x0049, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]
          0x004c: PHI (r4v1 kotlin.jvm.internal.h0) = (r4v2 kotlin.jvm.internal.h0), (r4v4 kotlin.jvm.internal.h0) binds: [B:12:0x0049, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]
          0x004c: PHI (r10v3 java.lang.Object) = (r10v10 java.lang.Object), (r10v0 java.lang.Object) binds: [B:12:0x0049, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:16:0x0054  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0070 -> B:11:0x003f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r9.f12276j
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2d
                if (r1 == r3) goto L21
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r9.f12275i
                ap.i r1 = (p020ap.InterfaceC1313i) r1
                java.lang.Object r4 = r9.f12274h
                kotlin.jvm.internal.h0 r4 = (kotlin.jvm.internal.C15506h0) r4
                p739xn.C20234p.m95621b(r10)
                goto L3f
            L1a:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r10)
                r10 = 0
                return r10
            L21:
                java.lang.Object r1 = r9.f12275i
                ap.i r1 = (p020ap.InterfaceC1313i) r1
                java.lang.Object r4 = r9.f12274h
                kotlin.jvm.internal.h0 r4 = (kotlin.jvm.internal.C15506h0) r4
                p739xn.C20234p.m95621b(r10)
                goto L4c
            L2d:
                p739xn.C20234p.m95621b(r10)
                kotlin.jvm.internal.h0 r4 = new kotlin.jvm.internal.h0
                r4.<init>()
                com.artillery.ctc.e r10 = com.artillery.ctc.C2704e.this
                ap.g r10 = com.artillery.ctc.C2704e.m11142I(r10)
                ap.i r1 = r10.iterator()
            L3f:
                r9.f12274h = r4
                r9.f12275i = r1
                r9.f12276j = r3
                java.lang.Object r10 = r1.mo7060b(r9)
                if (r10 != r0) goto L4c
                goto L72
            L4c:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto L73
                java.lang.Object r10 = r1.next()
                byte[] r10 = (byte[]) r10
                yo.j0 r5 = p766yo.C20834e1.m97804b()
                com.artillery.ctc.e$b$a r6 = new com.artillery.ctc.e$b$a
                com.artillery.ctc.e r7 = com.artillery.ctc.C2704e.this
                r8 = 0
                r6.<init>(r10, r4, r7, r8)
                r9.f12274h = r4
                r9.f12275i = r1
                r9.f12276j = r2
                java.lang.Object r10 = p766yo.C20842g.m97842g(r5, r6, r9)
                if (r10 != r0) goto L3f
            L72:
                return r0
            L73:
                xn.e0 r10 = p739xn.C20221e0.f100007a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artillery.ctc.C2704e.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final d f12282a = new d();

        /* JADX INFO: renamed from: b */
        public static final C2704e f12283b = new C2704e(null);

        /* JADX INFO: renamed from: a */
        public final C2704e m11193a() {
            return f12283b;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$e */
    public final class e extends WebSocketListener {

        /* JADX INFO: renamed from: q */
        public final C13295b f12284q;

        /* JADX INFO: renamed from: r */
        public final InterfaceC16567l f12285r;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ C2704e f12286s;

        /* JADX INFO: renamed from: com.artillery.ctc.e$e$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12287h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2704e f12288i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ e f12289j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2704e c2704e, e eVar, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12288i = c2704e;
                this.f12289j = eVar;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12288i, this.f12289j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f12287h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f12288i.f12261n = this.f12289j.m11194f();
                    this.f12288i.f12263p = 0;
                    InterfaceC1311g interfaceC1311gM11167K = this.f12288i.m11167K();
                    this.f12287h = 1;
                    if (interfaceC1311gM11167K.mo7048t(null, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f12288i.f12264q = true;
                if (!this.f12288i.f12255h) {
                    this.f12288i.f12266s = 0;
                }
                return C20221e0.f100007a;
            }
        }

        public e(C2704e c2704e, C13295b c13295b, InterfaceC16567l interfaceC16567l) {
            c13295b.getClass();
            interfaceC16567l.getClass();
            this.f12286s = c2704e;
            this.f12284q = c13295b;
            this.f12285r = interfaceC16567l;
        }

        /* JADX INFO: renamed from: f */
        public final C13295b m11194f() {
            return this.f12284q;
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i10, String str) {
            webSocket.getClass();
            str.getClass();
            super.onClosing(webSocket, i10, str);
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable th2, Response response) {
            webSocket.getClass();
            th2.getClass();
            super.onFailure(webSocket, th2, response);
            InterfaceC16567l interfaceC16567l = this.f12285r;
            String string = response != null ? response.toString() : null;
            if (string == null) {
                string = "";
            }
            interfaceC16567l.invoke(string);
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            Map mapM97642h;
            Integer numM93802v;
            webSocket.getClass();
            str.getClass();
            super.onMessage(webSocket, str);
            AbstractC2712m.m11521g(AbstractC2712m.m11516b(str, C2708i.f12386d.m11281a().m11274d()), "onMessage");
            if (C19614g0.m93923o0(str)) {
                AbstractC2712m.m11518d("【接收异常】消息内容为空", null, 1, null);
                return;
            }
            AbstractC2712m.m11518d("【接收消息】" + str, null, 1, null);
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("msg_type");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject == null || (mapM97642h = this.f12286s.m11178h(jSONObjectOptJSONObject)) == null) {
                    mapM97642h = C20795m0.m97642h();
                }
                Object obj = mapM97642h.get(C11902a.f67838w);
                String str2 = obj instanceof String ? (String) obj : null;
                Object obj2 = mapM97642h.get("code");
                String str3 = obj2 instanceof String ? (String) obj2 : null;
                Object obj3 = mapM97642h.get(MapParams.PanoramaKeys.DESC);
                String str4 = obj3 instanceof String ? (String) obj3 : null;
                Object obj4 = mapM97642h.get(MapItem.KEY_ITEM_SID);
                String str5 = obj4 instanceof String ? (String) obj4 : null;
                if (str5 == null) {
                    Object obj5 = mapM97642h.get("sessionId");
                    str5 = obj5 instanceof String ? (String) obj5 : null;
                }
                if (C15526s.m79938b(str2, "started")) {
                    if (str5 != null) {
                        C2704e.f12247v = str5;
                        AbstractC2712m.m11518d("sessionId：" + C2704e.f12247v, null, 1, null);
                        this.f12286s.f12264q = true;
                        return;
                    }
                    return;
                }
                if (C15526s.m79938b(str2, "end")) {
                    return;
                }
                if (C15526s.m79938b(str2, C11869f.f67394U)) {
                    int iIntValue = (str3 == null || (numM93802v = C19604b0.m93802v(str3)) == null) ? -1 : numM93802v.intValue();
                    StringBuilder sb2 = new StringBuilder("ASR Error (code: ");
                    sb2.append(iIntValue);
                    sb2.append("): ");
                    if (str4 == null) {
                        str4 = "未知错误";
                    }
                    sb2.append(str4);
                    this.f12285r.invoke(new Exception(sb2.toString()).toString());
                    return;
                }
                if (!C15526s.m79938b(strOptString, "result") && !C15526s.m79938b(str2, "result")) {
                    AbstractC2712m.m11518d("【未处理消息】msgType=" + strOptString + ", action=" + str2 + ", sid=" + str5, null, 1, null);
                    return;
                }
                C13303j c13303jM71571a = ((C13304k) AbstractC13035l.m70199c(str, C13304k.class)).m71571a();
                List<C13307n> listM71577b = c13303jM71571a.m71570a().m71572a().m71577b();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listM71577b.iterator();
                while (it.hasNext()) {
                    C20808w.m97740A(arrayList, ((C13307n) it.next()).m71575a());
                }
                ArrayList<C13306m> arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C20808w.m97740A(arrayList2, ((C13309p) it2.next()).m71578a());
                }
                ArrayList arrayList3 = new ArrayList(C20804s.m97735v(arrayList2, 10));
                String str6 = "";
                for (C13306m c13306m : arrayList2) {
                    String strM71573a = c13306m.m71573a();
                    arrayList3.add(c13306m.m71574b());
                    str6 = strM71573a;
                }
                String strM97542h0 = C20771a0.m97542h0(arrayList3, "", null, null, 0, null, null, 62, null);
                StringBuilder sb3 = new StringBuilder("识别词语：");
                sb3.append(strM97542h0);
                sb3.append(" 识别状态： ");
                sb3.append(C15526s.m79938b(c13303jM71571a.m71570a().m71572a().m71576a(), "0") ? "识别完成" : "识别中");
                sb3.append(" language:");
                sb3.append(str6);
                System.out.println((Object) sb3.toString());
                if (strM97542h0.length() > 0) {
                    InterfaceC16567l interfaceC16567l = this.f12285r;
                    JsonObject jsonObject = new JsonObject();
                    C2704e c2704e = this.f12286s;
                    jsonObject.addProperty(TextBundle.TEXT_ENTRY, strM97542h0);
                    jsonObject.addProperty("status", c13303jM71571a.m71570a().m71572a().m71576a());
                    jsonObject.addProperty(C11807bt.f67003N, str6);
                    jsonObject.addProperty("index", Integer.valueOf(c2704e.f12266s));
                    String strM70201e = AbstractC13035l.m70201e(jsonObject);
                    strM70201e.getClass();
                    interfaceC16567l.invoke(strM70201e);
                    if (C15526s.m79938b(c13303jM71571a.m71570a().m71572a().m71576a(), "0")) {
                        this.f12286s.f12266s++;
                    }
                }
            } catch (Exception unused) {
                AbstractC2712m.m11518d("【接收异常】非JSON文本消息：" + str.substring(0, Math.min(50, str.length())) + "...", null, 1, null);
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            webSocket.getClass();
            response.getClass();
            super.onOpen(webSocket, response);
            C2704e c2704e = this.f12286s;
            c2704e.f12258k = C20852i.m97865d(c2704e.m11169P(), null, null, new a(this.f12286s, this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$f */
    public final class f extends WebSocketListener {

        /* JADX INFO: renamed from: q */
        public final C13295b f12290q;

        /* JADX INFO: renamed from: r */
        public final InterfaceC16567l f12291r;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ C2704e f12292s;

        /* JADX INFO: renamed from: com.artillery.ctc.e$f$a */
        public static final class a extends AbstractC13442m implements InterfaceC16571p {

            /* JADX INFO: renamed from: h */
            public int f12293h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2704e f12294i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ f f12295j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2704e c2704e, f fVar, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f12294i = c2704e;
                this.f12295j = fVar;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
                return new a(this.f12294i, this.f12295j, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f12293h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f12294i.f12261n = this.f12295j.m11196f();
                    this.f12294i.f12257j = 0;
                    InterfaceC1311g interfaceC1311gM11166H = this.f12294i.m11166H();
                    this.f12293h = 1;
                    if (interfaceC1311gM11166H.mo7048t(null, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f12294i.f12259l = true;
                return C20221e0.f100007a;
            }
        }

        public f(C2704e c2704e, C13295b c13295b, InterfaceC16567l interfaceC16567l) {
            c13295b.getClass();
            interfaceC16567l.getClass();
            this.f12292s = c2704e;
            this.f12290q = c13295b;
            this.f12291r = interfaceC16567l;
        }

        /* JADX INFO: renamed from: f */
        public final C13295b m11196f() {
            return this.f12290q;
        }

        /* JADX INFO: renamed from: g */
        public final Map m11197g(String str) {
            StringBuilder sb2 = new StringBuilder();
            try {
                JSONObject jSONObject = new JSONObject(str).getJSONObject("cn").getJSONObject("st");
                String string = jSONObject.getString("type");
                JSONArray jSONArray = jSONObject.getJSONArray("rt");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONArray jSONArray2 = jSONArray.getJSONObject(i10).getJSONArray("ws");
                    int length2 = jSONArray2.length();
                    for (int i11 = 0; i11 < length2; i11++) {
                        JSONArray jSONArray3 = jSONArray2.getJSONObject(i11).getJSONArray("cw");
                        int length3 = jSONArray3.length();
                        for (int i12 = 0; i12 < length3; i12++) {
                            sb2.append(jSONArray3.getJSONObject(i12).getString("w"));
                        }
                    }
                }
                String string2 = sb2.toString();
                if (string2.length() > 0 && m11198h(C19618i0.m93938q1(string2))) {
                    string2 = C19618i0.m93937p1(string2, 1);
                }
                return C20795m0.m97645k(C20238t.m95628a(TextBundle.TEXT_ENTRY, string2), C20238t.m95628a("type", string));
            } catch (Exception e10) {
                AbstractC2712m.m11518d("RTASR解析异常: " + e10.getMessage(), null, 1, null);
                return C20795m0.m97642h();
            }
        }

        /* JADX INFO: renamed from: h */
        public final boolean m11198h(char c10) {
            return C19614g0.m93893Z("，。！？；：、“”‘’（）《》〈〉【】『』〔〕—…,.!?;:\"'()[]{}<>", c10, false, 2, null);
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i10, String str) {
            webSocket.getClass();
            str.getClass();
            super.onClosing(webSocket, i10, str);
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable th2, Response response) {
            webSocket.getClass();
            th2.getClass();
            super.onFailure(webSocket, th2, response);
            InterfaceC16567l interfaceC16567l = this.f12291r;
            String string = response != null ? response.toString() : null;
            if (string == null) {
                string = "";
            }
            interfaceC16567l.invoke(string);
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            JSONObject jSONObject;
            webSocket.getClass();
            str.getClass();
            super.onMessage(webSocket, str);
            String strM11516b = AbstractC2712m.m11516b(str, C2708i.f12386d.m11281a().m11274d());
            AbstractC2712m.m11521g(strM11516b, "onMessage");
            try {
                JSONObject jSONObject2 = new JSONObject(strM11516b);
                String strOptString = jSONObject2.optString(C11902a.f67838w);
                if (strOptString != null) {
                    int iHashCode = strOptString.hashCode();
                    if (iHashCode != -1897185151) {
                        if (iHashCode != -934426595) {
                            if (iHashCode == 96784904 && strOptString.equals(C11869f.f67394U)) {
                                AbstractC2712m.m11518d("RTASR Error: " + str, null, 1, null);
                                return;
                            }
                        } else if (strOptString.equals("result")) {
                            String strOptString2 = jSONObject2.optString("data");
                            try {
                                jSONObject = new JSONObject(strOptString2);
                            } catch (Exception unused) {
                                strOptString2.getClass();
                                jSONObject = new JSONObject(C19606c0.m93824Q(C19614g0.m93870G0(C19614g0.m93869F0(C19614g0.m93920m1(strOptString2).toString(), "\""), "\""), "\\\"", "\"", false, 4, null));
                            }
                            String string = jSONObject.toString();
                            string.getClass();
                            Map mapM11197g = m11197g(string);
                            AbstractC2712m.m11518d("RTASR result: " + mapM11197g, null, 1, null);
                            InterfaceC16567l interfaceC16567l = this.f12291r;
                            JsonObject jsonObject = new JsonObject();
                            C2704e c2704e = this.f12292s;
                            jsonObject.addProperty(TextBundle.TEXT_ENTRY, String.valueOf(mapM11197g.get(TextBundle.TEXT_ENTRY)));
                            jsonObject.addProperty("status", String.valueOf(mapM11197g.get("type")));
                            jsonObject.addProperty(C11807bt.f67003N, "");
                            jsonObject.addProperty("index", Integer.valueOf(c2704e.f12266s));
                            String strM70201e = AbstractC13035l.m70201e(jsonObject);
                            strM70201e.getClass();
                            interfaceC16567l.invoke(strM70201e);
                            if (C15526s.m79938b(String.valueOf(mapM11197g.get("type")), "0")) {
                                this.f12292s.f12266s++;
                                return;
                            }
                            return;
                        }
                    } else if (strOptString.equals("started")) {
                        AbstractC2712m.m11518d("RTASR握手成功 sid=" + jSONObject2.optString(MapItem.KEY_ITEM_SID), null, 1, null);
                        return;
                    }
                }
                AbstractC2712m.m11518d("RTASR 未知 action: " + strOptString, null, 1, null);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            webSocket.getClass();
            response.getClass();
            super.onOpen(webSocket, response);
            AbstractC2712m.m11518d(response.toString(), null, 1, null);
            C2704e c2704e = this.f12292s;
            c2704e.f12258k = C20852i.m97865d(c2704e.m11169P(), null, null, new a(this.f12292s, this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$g */
    public static final class g extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public static final g f12296f = new g();

        public g() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m11200b(String str) {
            str.getClass();
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m11200b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final h f12297f = new h();

        public h() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1311g invoke() {
            return C1314j.m7104b(Integer.MAX_VALUE, null, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final i f12298f = new i();

        public i() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1311g invoke() {
            return C1314j.m7104b(Integer.MAX_VALUE, null, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$j */
    public static final class j extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final j f12299f = new j();

        public j() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$k */
    public static final class k extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final k f12300f = new k();

        public k() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC20877n0 invoke() {
            return C20881o0.m98017a(C20834e1.m97804b());
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$l */
    public static final class l extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final l f12301f = new l();

        public l() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$m */
    public static final class m extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12302h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ byte[] f12304j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f12305k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(byte[] bArr, boolean z10, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12304j = bArr;
            this.f12305k = z10;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2704e.this.new m(this.f12304j, this.f12305k, interfaceC2014e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
        
            if (r6.f12303i.m11167K().mo7048t(new byte[0], r6) == r0) goto L29;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12302h;
            if (i10 != 0 && i10 != 1) {
                if (i10 == 2) {
                    C20234p.m95621b(obj);
                } else {
                    if (i10 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            while (!C2704e.this.m11170R().isEmpty()) {
                byte[] bArr = (byte[]) C20808w.m97747H(C2704e.this.m11170R());
                InterfaceC1311g interfaceC1311gM11167K = C2704e.this.m11167K();
                this.f12302h = 1;
                if (interfaceC1311gM11167K.mo7048t(bArr, this) == objM10689f) {
                    return objM10689f;
                }
            }
            if (!(this.f12304j.length == 0)) {
                InterfaceC1311g interfaceC1311gM11167K2 = C2704e.this.m11167K();
                byte[] bArr2 = this.f12304j;
                this.f12302h = 2;
                if (interfaceC1311gM11167K2.mo7048t(bArr2, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (this.f12305k) {
                this.f12302h = 3;
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$n */
    public static final class n extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12306h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ byte[] f12308j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f12309k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(byte[] bArr, boolean z10, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12308j = bArr;
            this.f12309k = z10;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2704e.this.new n(this.f12308j, this.f12309k, interfaceC2014e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
        
            if (r6.f12307i.m11166H().mo7048t(new byte[0], r6) == r0) goto L29;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12306h;
            if (i10 != 0 && i10 != 1) {
                if (i10 == 2) {
                    C20234p.m95621b(obj);
                } else {
                    if (i10 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            while (!C2704e.this.m11168M().isEmpty()) {
                byte[] bArr = (byte[]) C20808w.m97747H(C2704e.this.m11168M());
                InterfaceC1311g interfaceC1311gM11166H = C2704e.this.m11166H();
                this.f12306h = 1;
                if (interfaceC1311gM11166H.mo7048t(bArr, this) == objM10689f) {
                    return objM10689f;
                }
            }
            if (!(this.f12308j.length == 0)) {
                InterfaceC1311g interfaceC1311gM11166H2 = C2704e.this.m11166H();
                byte[] bArr2 = this.f12308j;
                this.f12306h = 2;
                if (interfaceC1311gM11166H2.mo7048t(bArr2, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (this.f12309k) {
                this.f12306h = 3;
            }
            return C20221e0.f100007a;
        }
    }

    public C2704e() {
        EnumC20229k enumC20229k = EnumC20229k.NONE;
        this.f12248a = C20228j.m95604b(enumC20229k, k.f12300f);
        this.f12249b = C20228j.m95604b(enumC20229k, h.f12297f);
        this.f12250c = C20228j.m95604b(enumC20229k, i.f12298f);
        this.f12251d = C20228j.m95604b(enumC20229k, j.f12299f);
        this.f12252e = C20228j.m95604b(enumC20229k, l.f12301f);
        this.f12254g = new AsrSilkyModel(null, null, null, 0, null, null, null, 0, 255, null);
        C20852i.m97865d(m11169P(), null, null, new a(null), 3, null);
        C20852i.m97865d(m11169P(), null, null, new b(null), 3, null);
        this.f12260m = new AsrSilkyModel(null, null, null, 0, null, null, null, 0, 255, null);
        this.f12261n = new C13295b(null, null, null, 7, null);
        this.f12267t = g.f12296f;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m11152c(C2704e c2704e, String str, Charset charset, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            charset = StandardCharsets.UTF_8;
            charset.getClass();
        }
        return c2704e.m11176f(str, charset);
    }

    /* JADX INFO: renamed from: A */
    public final void m11162A(AsrSilkyModel asrSilkyModel, byte[] bArr) {
        WebSocket webSocket = this.f12253f;
        if (webSocket != null) {
            webSocket.send(C18241o.a.m88744f(C18241o.f93358d, bArr, 0, 0, 3, null));
            this.f12257j = 1;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m11163E(C13295b c13295b, InterfaceC16567l interfaceC16567l) {
        String str;
        C13300g c13300gM71567a;
        C13300g c13300gM71567a2;
        C13300g c13300gM71567a3;
        C13300g c13300gM71567a4;
        interfaceC16567l.getClass();
        if (c13295b == null) {
            c13295b = this.f12261n;
        }
        this.f12261n = c13295b;
        this.f12267t = interfaceC16567l;
        KeyResult keyResultM11276f = C2708i.f12386d.m11281a().m11276f();
        if (keyResultM11276f.getXfAsrAppId() == null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("code", "-1");
            jsonObject.addProperty("message", "appId不存在");
            String strM70201e = AbstractC13035l.m70201e(jsonObject);
            strM70201e.getClass();
            interfaceC16567l.invoke(strM70201e);
            return;
        }
        C13298e c13298eM71566a = c13295b.m71566a();
        String strM71568a = null;
        if (C15526s.m79938b((c13298eM71566a == null || (c13300gM71567a4 = c13298eM71566a.m71567a()) == null) ? null : c13300gM71567a4.m71568a(), "zh-CN")) {
            str = "cn";
        } else {
            C13298e c13298eM71566a2 = c13295b.m71566a();
            String strM71568a2 = (c13298eM71566a2 == null || (c13300gM71567a3 = c13298eM71566a2.m71567a()) == null) ? null : c13300gM71567a3.m71568a();
            if (strM71568a2 == null) {
                strM71568a2 = "";
            }
            if (C19614g0.m93895a0(strM71568a2, "-", false, 2, null)) {
                C13298e c13298eM71566a3 = c13295b.m71566a();
                if (c13298eM71566a3 != null && (c13300gM71567a2 = c13298eM71566a3.m71567a()) != null) {
                    strM71568a = c13300gM71567a2.m71568a();
                }
                str = (String) C20771a0.m97532X(C19614g0.m93879P0(strM71568a == null ? "" : strM71568a, new String[]{"-"}, false, 0, 6, null));
            } else {
                C13298e c13298eM71566a4 = c13295b.m71566a();
                if (c13298eM71566a4 != null && (c13300gM71567a = c13298eM71566a4.m71567a()) != null) {
                    strM71568a = c13300gM71567a.m71568a();
                }
                str = strM71568a == null ? "" : strM71568a;
            }
        }
        String xfAsrStdAppId = keyResultM11276f.getXfAsrStdAppId();
        if (xfAsrStdAppId == null) {
            xfAsrStdAppId = "";
        }
        String xfAsrStdAPIKey = keyResultM11276f.getXfAsrStdAPIKey();
        String str2 = "wss://rtasr.xfyun.cn/v1/ws" + m11175e(xfAsrStdAppId, xfAsrStdAPIKey != null ? xfAsrStdAPIKey : "", str);
        this.f12256i = new OkHttpClient.Builder().proxy(Proxy.NO_PROXY).connectTimeout(5000L, TimeUnit.MILLISECONDS).build();
        Request requestBuild = new Request.Builder().url(str2).build();
        OkHttpClient okHttpClient = this.f12256i;
        if (okHttpClient != null) {
            this.f12263p = 0;
            this.f12259l = false;
            this.f12253f = okHttpClient.newWebSocket(requestBuild, new f(this, this.f12261n, interfaceC16567l));
            okHttpClient.dispatcher().executorService().shutdown();
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m11164F(C13295b c13295b, byte[] bArr, int i10) {
        WebSocket webSocket = this.f12265r;
        if (webSocket != null) {
            webSocket.send(C18241o.a.m88744f(C18241o.f93358d, bArr, 0, 0, 3, null));
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m11165G(byte[] bArr, boolean z10) {
        bArr.getClass();
        if (this.f12259l) {
            C20852i.m97865d(m11169P(), null, null, new n(bArr, z10, null), 3, null);
        } else {
            m11168M().add(bArr);
        }
    }

    /* JADX INFO: renamed from: H */
    public final InterfaceC1311g m11166H() {
        return (InterfaceC1311g) this.f12249b.getValue();
    }

    /* JADX INFO: renamed from: K */
    public final InterfaceC1311g m11167K() {
        return (InterfaceC1311g) this.f12250c.getValue();
    }

    /* JADX INFO: renamed from: M */
    public final List m11168M() {
        return (List) this.f12251d.getValue();
    }

    /* JADX INFO: renamed from: P */
    public final InterfaceC20877n0 m11169P() {
        return (InterfaceC20877n0) this.f12248a.getValue();
    }

    /* JADX INFO: renamed from: R */
    public final List m11170R() {
        return (List) this.f12252e.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final String m11171S() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        String str = simpleDateFormat.format(new Date());
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: U */
    public final void m11172U() {
        m11185w(new byte[0], true);
    }

    /* JADX INFO: renamed from: W */
    public final void m11173W() {
        m11185w(new byte[0], true);
        this.f12255h = false;
        this.f12266s = 0;
    }

    /* JADX INFO: renamed from: d */
    public final String m11174d(String str, String str2) throws SignatureException {
        try {
            Charset charset = C19605c.f98122b;
            byte[] bytes = str2.getBytes(charset);
            bytes.getClass();
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            byte[] bytes2 = str.getBytes(charset);
            bytes2.getClass();
            byte[] bArrDoFinal = mac.doFinal(bytes2);
            bArrDoFinal.getClass();
            String strEncodeToString = Base64.encodeToString(bArrDoFinal, 2);
            strEncodeToString.getClass();
            return strEncodeToString;
        } catch (UnsupportedEncodingException e10) {
            throw new SignatureException("UnsupportedEncodingException:" + e10.getMessage());
        } catch (InvalidKeyException e11) {
            throw new SignatureException("InvalidKeyException:" + e11.getMessage());
        } catch (NoSuchAlgorithmException e12) {
            throw new SignatureException("NoSuchAlgorithmException:" + e12.getMessage());
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m11175e(String str, String str2, String str3) {
        String strValueOf = String.valueOf(System.currentTimeMillis() / ((long) 1000));
        try {
            return "?appid=" + str + "&ts=" + strValueOf + "&signa=" + URLEncoder.encode(m11174d(String.valueOf(m11152c(this, str + strValueOf, null, 2, null)), str2), "UTF-8") + "&vadMdn=2&lang=" + str3;
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    public final String m11176f(String str, Charset charset) {
        Object objM95611b;
        str.getClass();
        charset.getClass();
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            C20233o.a aVar = C20233o.f100018b;
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            byte[] bArrDigest = messageDigest.digest(bytes);
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i10 = 0;
            for (byte b10 : bArrDigest) {
                int i11 = i10 + 1;
                cArr2[i10] = cArr[(b10 & 255) >>> 4];
                i10 += 2;
                cArr2[i11] = cArr[b10 & 15];
            }
            objM95611b = C20233o.m95611b(new String(cArr2));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        if (C20233o.m95616g(objM95611b)) {
            objM95611b = null;
        }
        return (String) objM95611b;
    }

    /* JADX INFO: renamed from: g */
    public final String m11177g(Map map) {
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (!z10) {
                sb2.append("&");
            }
            try {
                Charset charset = StandardCharsets.UTF_8;
                sb2.append(URLEncoder.encode(str, charset.name()));
                sb2.append("=");
                sb2.append(URLEncoder.encode(str2, charset.name()));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            z10 = false;
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    public final Map m11178h(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.getClass();
            Object obj = jSONObject.get(next);
            obj.getClass();
            linkedHashMap.put(next, obj);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: i */
    public final void m11179i(AsrSilkyModel asrSilkyModel) {
        asrSilkyModel.getClass();
        WebSocket webSocket = this.f12253f;
        if (webSocket != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("end", Boolean.TRUE);
            String strM70201e = AbstractC13035l.m70201e(jsonObject);
            strM70201e.getClass();
            webSocket.send(strM70201e);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m11180j(AsrSilkyModel asrSilkyModel, byte[] bArr) {
        asrSilkyModel.getClass();
        bArr.getClass();
        WebSocket webSocket = this.f12253f;
        if (webSocket != null) {
            webSocket.send(C18241o.a.m88744f(C18241o.f93358d, bArr, 0, 0, 3, null));
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m11181r(C13295b c13295b) {
        c13295b.getClass();
        this.f12255h = true;
        this.f12261n = c13295b;
        m11183t(c13295b, this.f12267t);
    }

    /* JADX INFO: renamed from: s */
    public final void m11182s(C13295b c13295b, int i10) {
        WebSocket webSocket = this.f12265r;
        if (webSocket != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("end", Boolean.TRUE);
            String strM70201e = AbstractC13035l.m70201e(jsonObject);
            strM70201e.getClass();
            webSocket.send(strM70201e);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m11183t(C13295b c13295b, InterfaceC16567l interfaceC16567l) {
        interfaceC16567l.getClass();
        if (c13295b == null) {
            c13295b = this.f12261n;
        }
        this.f12261n = c13295b;
        this.f12267t = interfaceC16567l;
        if (C2708i.f12386d.m11281a().m11276f().getXfAsrAppId() == null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("code", "-1");
            jsonObject.addProperty("message", "appId不存在");
            String strM70201e = AbstractC13035l.m70201e(jsonObject);
            strM70201e.getClass();
            interfaceC16567l.invoke(strM70201e);
            return;
        }
        String str = "wss://office-api-ast-dx.iflyaisol.com/ast/communicate/v1?" + m11177g(m11187z());
        this.f12262o = new OkHttpClient.Builder().proxy(Proxy.NO_PROXY).connectTimeout(5000L, TimeUnit.MILLISECONDS).build();
        Request requestBuild = new Request.Builder().url(str).build();
        OkHttpClient okHttpClient = this.f12262o;
        if (okHttpClient != null) {
            this.f12263p = 0;
            this.f12264q = false;
            this.f12265r = okHttpClient.newWebSocket(requestBuild, new e(this, c13295b, interfaceC16567l));
            okHttpClient.dispatcher().executorService().shutdown();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m11184u(C13295b c13295b, byte[] bArr, int i10) {
        WebSocket webSocket = this.f12265r;
        if (webSocket != null) {
            webSocket.send(C18241o.a.m88744f(C18241o.f93358d, bArr, 0, 0, 3, null));
            this.f12263p = 1;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m11185w(byte[] bArr, boolean z10) {
        bArr.getClass();
        if (this.f12264q) {
            C20852i.m97865d(m11169P(), null, null, new m(bArr, z10, null), 3, null);
        } else {
            m11170R().add(bArr);
        }
    }

    /* JADX INFO: renamed from: y */
    public final String m11186y(Map map) {
        try {
            KeyResult keyResultM11276f = C2708i.f12386d.m11281a().m11276f();
            StringBuilder sb2 = new StringBuilder();
            boolean z10 = true;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (!C15526s.m79938b(C11902a.f67839x, str) && str2 != null && !C19614g0.m93923o0(str2)) {
                    if (!z10) {
                        sb2.append("&");
                    }
                    Charset charset = StandardCharsets.UTF_8;
                    sb2.append(URLEncoder.encode(str, charset.name()));
                    sb2.append("=");
                    sb2.append(URLEncoder.encode(str2, charset.name()));
                    z10 = false;
                }
            }
            Mac mac = Mac.getInstance("HmacSHA1");
            String strValueOf = String.valueOf(keyResultM11276f.getXfAsrAPISecret());
            Charset charset2 = StandardCharsets.UTF_8;
            charset2.getClass();
            byte[] bytes = strValueOf.getBytes(charset2);
            bytes.getClass();
            mac.init(new SecretKeySpec(bytes, "HmacSHA1"));
            String string = sb2.toString();
            charset2.getClass();
            byte[] bytes2 = string.getBytes(charset2);
            bytes2.getClass();
            String strEncodeToString = Base64.encodeToString(mac.doFinal(bytes2), 2);
            strEncodeToString.getClass();
            return strEncodeToString;
        } catch (Exception e10) {
            C13026c.m70180a("计算签名失败", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: z */
    public final Map m11187z() {
        TreeMap treeMap = new TreeMap();
        KeyResult keyResultM11276f = C2708i.f12386d.m11281a().m11276f();
        treeMap.put("audio_encode", "pcm_s16le");
        treeMap.put("lang", "autominor");
        treeMap.put("samplerate", "16000");
        treeMap.put("accessKeyId", String.valueOf(keyResultM11276f.getXfAsrAPIKey()));
        treeMap.put("appId", String.valueOf(keyResultM11276f.getXfAsrAppId()));
        String string = UUID.randomUUID().toString();
        string.getClass();
        treeMap.put("uuid", C19606c0.m93824Q(string, "-", "", false, 4, null));
        treeMap.put("utc", m11171S());
        treeMap.put("eng_vad_mdn", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        treeMap.put(C11902a.f67839x, m11186y(treeMap));
        return treeMap;
    }

    /* JADX INFO: renamed from: com.artillery.ctc.e$c */
    public static final class c {
        public c() {
        }

        /* JADX INFO: renamed from: a */
        public final C2704e m11192a() {
            return d.f12282a.m11193a();
        }

        public /* synthetic */ c(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ C2704e(C15509j c15509j) {
        this();
    }
}
