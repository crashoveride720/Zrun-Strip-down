package com.artillery.wechat.helper;

import android.graphics.BitmapFactory;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.wechat.C2744b;
import com.artillery.wechat.base.Urls;
import com.artillery.wechat.exts.SerializationExtsKt;
import com.artillery.wechat.helper.C2815y;
import com.artillery.wechat.model.ProxyResult;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.baidu.p055ar.C3119f0;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.blankj.utilcode.util.C8196h;
import com.google.gson.C10591b;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.ccg.C11902a;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import jo.C15099c;
import kotlinx.coroutines.sync.Mutex;
import no.InterfaceC16567l;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16590f0;
import np.C16601l;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p314eo.AbstractC13433d;
import p378hp.C14410g;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p687vo.C19604b0;
import p687vo.C19605c;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19626o;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.AbstractC20787i0;
import p765yn.C20771a0;
import p765yn.C20792l;
import p765yn.C20795m0;
import p765yn.C20796n;

/* JADX INFO: renamed from: com.artillery.wechat.helper.y */
/* JADX INFO: loaded from: classes.dex */
public final class C2815y {

    /* JADX INFO: renamed from: a */
    public static final C2815y f13517a = new C2815y();

    /* JADX INFO: renamed from: b */
    public static final OkHttpClient f13518b;

    /* JADX INFO: renamed from: c */
    public static final Mutex f13519c;

    /* JADX INFO: renamed from: d */
    public static volatile String f13520d;

    /* JADX INFO: renamed from: e */
    public static volatile String f13521e;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.y$a */
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: a */
        public Object f13522a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f13523b;

        /* JADX INFO: renamed from: d */
        public int f13525d;

        public a(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f13523b = obj;
            this.f13525d |= Integer.MIN_VALUE;
            return C2815y.this.m12520a(this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.y$b */
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: a */
        public Object f13526a;

        /* JADX INFO: renamed from: b */
        public Object f13527b;

        /* JADX INFO: renamed from: c */
        public Object f13528c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f13529d;

        /* JADX INFO: renamed from: f */
        public int f13531f;

        public b(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f13529d = obj;
            this.f13531f |= Integer.MIN_VALUE;
            return C2815y.this.m12522a(null, null, null, this);
        }
    }

    static {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f13518b = builder.connectTimeout(30L, timeUnit).readTimeout(60L, timeUnit).writeTimeout(60L, timeUnit).build();
        f13519c = C14410g.m75290b(false, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: a */
    public final Object m12522a(byte[] bArr, String str, String str2, InterfaceC2014e interfaceC2014e) throws Throwable {
        b bVar;
        String str3;
        byte[] bArr2;
        String str4;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i10 = bVar.f13531f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f13531f = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2014e);
            }
        } else {
            bVar = new b(interfaceC2014e);
        }
        Object obj = bVar.f13529d;
        Object objM10689f = C2524c.m10689f();
        int i11 = bVar.f13531f;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            bVar.f13526a = bArr;
            str3 = str;
            bVar.f13527b = str3;
            bVar.f13528c = str2;
            bVar.f13531f = 1;
            Object objM12520a = m12520a(bVar);
            if (objM12520a == objM10689f) {
                return objM10689f;
            }
            bArr2 = bArr;
            obj = objM12520a;
            str4 = str2;
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str4 = (String) bVar.f13528c;
            str3 = (String) bVar.f13527b;
            byte[] bArr3 = (byte[]) bVar.f13526a;
            C20234p.m95621b(obj);
            bArr2 = bArr3;
        }
        C2782h0 c2782h0 = (C2782h0) obj;
        String strM11824e = C2744b.f13014j.m11828a().m11824e();
        if (strM11824e == null) {
            strM11824e = "";
        }
        if (strM11824e.length() == 0) {
            strM11824e = HttpConstants.OS_TYPE_VALUE;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c2782h0.m12256b());
        sb2.append(strM11824e);
        sb2.append('_');
        sb2.append(System.currentTimeMillis());
        sb2.append('_');
        String string = UUID.randomUUID().toString();
        string.getClass();
        sb2.append(C19606c0.m93824Q(string, "-", "", false, 4, null));
        sb2.append('.');
        sb2.append(str3);
        String string2 = sb2.toString();
        Response responseExecute = f13518b.newCall(new Request.Builder().url(c2782h0.m12257c()).post(new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM).addFormDataPart("key", string2).addFormDataPart(C11807bt.f67094by, c2782h0.m12258d()).addFormDataPart("OSSAccessKeyId", c2782h0.m12255a()).addFormDataPart(C11902a.f67839x, c2782h0.m12259e()).addFormDataPart("success_action_status", "200").addFormDataPart("file", string2, RequestBody.Companion.create$default(RequestBody.Companion, bArr2, MediaType.Companion.get(str4), 0, 0, 6, (Object) null)).build()).build()).execute();
        try {
            if (responseExecute.isSuccessful()) {
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(responseExecute, null);
                return HttpUrl.Companion.get(c2782h0.m12257c()).newBuilder().addPathSegments(string2).build().toString();
            }
            throw new IllegalStateException("OSS 上传失败：HTTP " + responseExecute.code());
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(responseExecute, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m12533b(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\t') {
                sb2.append("\\t");
            } else if (cCharAt == '\n') {
                sb2.append("\\n");
            } else if (cCharAt == '\r') {
                sb2.append("\\r");
            } else if (cCharAt == '\"') {
                sb2.append("\\\"");
            } else if (cCharAt != '\\') {
                sb2.append(cCharAt);
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public final String m12537c(String str) {
        String strM12523a = m12523a();
        if (AbstractC2799q.m12377b().m76681c(str + "_expires" + strM12523a, 0L) <= (System.currentTimeMillis() / ((long) 1000)) + 60) {
            return null;
        }
        String strM76683e = AbstractC2799q.m12377b().m76683e(str + strM12523a, "");
        strM76683e.getClass();
        if (strM76683e.length() > 0) {
            return strM76683e;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m12539d() {
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        HttpUrl.Companion companion = HttpUrl.Companion;
        String strM12536c = m12536c();
        C16590f0 c16590f0M12526a = m12526a(m12527a(new Request.Builder().url(companion.get(strM12536c + "/auth/config/oauth2").newBuilder().addQueryParameter("app_key", "nbraceletawse123").addQueryParameter("timestamp", String.valueOf(jCurrentTimeMillis)).addQueryParameter(C11807bt.f67027aK, "100").addQueryParameter(HttpConstants.SIGN, m12538d("nbraceletawse123" + jCurrentTimeMillis + "100d7b7010e74c1ce07fe04729441fd30fce0472944")).build()).get().build()), "获取 appsign 失败");
        f13520d = m12534b(c16590f0M12526a, "access_token");
        String str = f13520d;
        if (str != null) {
            m12528a("voice_mlc_appsign", str, m12519a(c16590f0M12526a, "expires_in", 3600L));
        } else {
            C16412h0.m82600a("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m12540e() {
        Object objM95611b;
        ProxyResult proxyResultM12394i = AbstractC2799q.m12394i();
        String deviceId = proxyResultM12394i != null ? proxyResultM12394i.getDeviceId() : null;
        if (deviceId == null) {
            deviceId = "";
        }
        if (deviceId.length() == 0 && (deviceId = C2744b.f13014j.m11828a().m11824e()) == null) {
            deviceId = "";
        }
        if (deviceId.length() == 0) {
            deviceId = UUID.randomUUID().toString();
            deviceId.getClass();
        }
        String str = deviceId;
        String strM11822d = C2744b.f13014j.m11828a().m11822d();
        String str2 = strM11822d != null ? strM11822d : "";
        String strM12524a = m12524a(C20795m0.m97645k(C20238t.m95628a("channel", str2), C20238t.m95628a("deviceId", str), C20238t.m95628a("platform", AnalyticsConstants.SDK_TYPE), C20238t.m95628a("appPackName", C8196h.m43469a().getPackageName()), C20238t.m95628a("nickName", "default_android")));
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(m12526a(m12525a("service/user/login", strM12524a), "登录 MLC 用户失败"));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        if (C20233o.m95614e(objM95611b) != null) {
            C2815y c2815y = f13517a;
            objM95611b = c2815y.m12526a(c2815y.m12525a("service/user/regiestr", c2815y.m12524a(C20795m0.m97645k(C20238t.m95628a("channel", str2), C20238t.m95628a("deviceId", str), C20238t.m95628a("platform", AnalyticsConstants.SDK_TYPE), C20238t.m95628a("appPackName", C8196h.m43469a().getPackageName()), C20238t.m95628a("nickName", "default_android"), C20238t.m95628a("gender", "1"), C20238t.m95628a("britherDay", "1990-01-01"), C20238t.m95628a("height", "175"), C20238t.m95628a("weight", "65")))), "注册 MLC 用户失败");
        }
        C16590f0 c16590f0 = (C16590f0) objM95611b;
        f13521e = m12534b(c16590f0, "accessKey");
        String str3 = f13521e;
        if (str3 != null) {
            m12528a("voice_mlc_authsign", str3, m12519a(c16590f0, "accessKeyTime", 3600L));
        } else {
            C16412h0.m82600a("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12535b() {
        String str = f13520d;
        if (str == null || str.length() == 0) {
            f13520d = m12537c("voice_mlc_appsign");
        }
        String str2 = f13521e;
        if (str2 == null || str2.length() == 0) {
            f13521e = m12537c("voice_mlc_authsign");
        }
        String str3 = f13520d;
        if (str3 == null || str3.length() == 0) {
            m12539d();
        }
        String str4 = f13521e;
        if (str4 == null || str4.length() == 0) {
            m12540e();
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m12534b(C16590f0 c16590f0, String str) {
        AbstractC16596i0 abstractC16596i0M83240m;
        String strM83234g;
        AbstractC16597j abstractC16597j = (AbstractC16597j) c16590f0.get(str);
        if (abstractC16597j != null && (abstractC16596i0M83240m = C16601l.m83240m(abstractC16597j)) != null && (strM83234g = C16601l.m83234g(abstractC16596i0M83240m)) != null) {
            if (strM83234g.length() <= 0) {
                strM83234g = null;
            }
            if (strM83234g != null) {
                return strM83234g;
            }
        }
        C10591b.m61653a("OSS/鉴权配置缺少字段：", str);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final Object m12532b(byte[] bArr, InterfaceC2014e interfaceC2014e) {
        if (bArr.length != 0) {
            return m12522a(bArr, "silk", "application/octet-stream", interfaceC2014e);
        }
        C16412h0.m82600a("SILK 音频数据不能为空");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final String m12536c() {
        return C19614g0.m93922n1(C2773d.f13165r.m12168a().m12156i() ? Urls.INSTANCE.getBASE_MLC_DEBUG_URL() : Urls.INSTANCE.getBASE_MLC_URL(), '/');
    }

    /* JADX INFO: renamed from: d */
    public final String m12538d(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = str.getBytes(C19605c.f98122b);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return C20796n.m97684Z(bArrDigest, "", null, null, 0, null, new InterfaceC16567l() { // from class: i8.y0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2815y.m12515a(((Byte) obj).byteValue());
            }
        }, 30, null);
    }

    /* JADX INFO: renamed from: a */
    public final Object m12521a(byte[] bArr, InterfaceC2014e interfaceC2014e) {
        if (bArr.length != 0) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(new ByteArrayInputStream(bArr), null, options);
            String str = options.outMimeType;
            if (options.outWidth > 0 && options.outHeight > 0 && str != null && C19606c0.m93828U(str, "image/", false, 2, null)) {
                String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
                if (extensionFromMimeType == null) {
                    extensionFromMimeType = C19614g0.m93890X0(str, '/', null, 2, null);
                }
                return m12522a(bArr, extensionFromMimeType, str, interfaceC2014e);
            }
            C16412h0.m82600a("无法识别图片格式");
            return null;
        }
        C16412h0.m82600a("图片数据不能为空");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m12530a(String str) {
        str.getClass();
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            bArrDecode.getClass();
            return m12531a(bArrDecode);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("SILK Base64 格式无效", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m12531a(byte[] bArr) {
        bArr.getClass();
        if (bArr.length != 0) {
            byte[] bArr2 = {2, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, CommandCode.COMMAND_MASSIVE_DIAL_INFO, 95, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_REQ_TEMP_TEST};
            byte[] bArrM97624k = C20792l.m97624k(bArr2, 1, 10);
            if (m12529a(bArr, bArr2)) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            if (m12529a(bArr, bArrM97624k)) {
                return C20792l.m97633t(new byte[]{2}, bArr);
            }
            C16412h0.m82600a("无效的 SILK 文件头，需要完整的 \\x02#!SILK_V3 数据");
            return null;
        }
        C16412h0.m82600a("SILK 音频数据不能为空");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m12520a(InterfaceC2014e interfaceC2014e) throws Throwable {
        a aVar;
        Mutex mutex;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f13525d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f13525d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object obj = aVar.f13523b;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f13525d;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            mutex = f13519c;
            aVar.f13522a = mutex;
            aVar.f13525d = 1;
            if (mutex.mo73556c(null, aVar) == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) aVar.f13522a;
            C20234p.m95621b(obj);
            mutex = mutex2;
        }
        try {
            C2815y c2815y = f13517a;
            c2815y.m12535b();
            Request.Builder builderUrl = new Request.Builder().url(c2815y.m12536c() + "/thrid/app/stsUpload");
            String str = f13520d;
            if (str != null) {
                Request.Builder builderHeader = builderUrl.header("appsign", str);
                String str2 = f13521e;
                if (str2 != null) {
                    C16590f0 c16590f0M12526a = c2815y.m12526a(c2815y.m12527a(builderHeader.header("authsign", str2).get().build()), "获取 OSS 上传配置失败");
                    C2782h0 c2782h0 = new C2782h0(c2815y.m12534b(c16590f0M12526a, MapBundleKey.MapObjKey.OBJ_DIR), c2815y.m12534b(c16590f0M12526a, "ossAccessKeyId"), c2815y.m12534b(c16590f0M12526a, C11902a.f67839x), new C19626o("^https//(?!:)").m93976h(c2815y.m12534b(c16590f0M12526a, "host"), BNWebViewClient.URL_HTTPS_PREFIX), c2815y.m12534b(c16590f0M12526a, C11807bt.f67094by));
                    mutex.mo73557d(null);
                    return c2782h0;
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalArgumentException("Required value was null.");
        } catch (Throwable th2) {
            mutex.mo73557d(null);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C16590f0 m12525a(String str, String str2) {
        Request.Builder builderUrl = new Request.Builder().url(m12536c() + WatchConstant.FAT_FS_ROOT + str);
        String str3 = f13520d;
        if (str3 != null) {
            return m12527a(builderUrl.header("appsign", str3).post(RequestBody.Companion.create(str2, MediaType.Companion.get("application/json; charset=utf-8"))).build());
        }
        C16412h0.m82600a("Required value was null.");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final C16590f0 m12527a(Request request) throws IllegalAccessException, IOException, InvocationTargetException {
        Object objM95611b;
        AbstractC16596i0 abstractC16596i0M83240m;
        AbstractC16596i0 abstractC16596i0M83240m2;
        String strM83234g;
        Integer numM93802v;
        Response responseExecute = f13518b.newCall(request).execute();
        try {
            ResponseBody responseBodyBody = responseExecute.body();
            String strM83234g2 = null;
            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
            String str = "";
            if (strString == null) {
                strString = "";
            }
            if (!responseExecute.isSuccessful()) {
                throw new IllegalStateException("请求失败：HTTP " + responseExecute.code());
            }
            try {
                C20233o.a aVar = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C16601l.m83239l(SerializationExtsKt.getDefaultJson().m83168f(strString)));
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
            }
            Throwable thM95614e = C20233o.m95614e(objM95611b);
            if (thM95614e == null) {
                C16590f0 c16590f0 = (C16590f0) objM95611b;
                AbstractC16597j abstractC16597j = (AbstractC16597j) c16590f0.get("code");
                int iIntValue = (abstractC16597j == null || (abstractC16596i0M83240m2 = C16601l.m83240m(abstractC16597j)) == null || (strM83234g = C16601l.m83234g(abstractC16596i0M83240m2)) == null || (numM93802v = C19604b0.m93802v(strM83234g)) == null) ? -1 : numM93802v.intValue();
                if (iIntValue != 0) {
                    AbstractC16597j abstractC16597j2 = (AbstractC16597j) c16590f0.get("message");
                    if (abstractC16597j2 != null && (abstractC16596i0M83240m = C16601l.m83240m(abstractC16597j2)) != null) {
                        strM83234g2 = C16601l.m83234g(abstractC16596i0M83240m);
                    }
                    if (strM83234g2 != null) {
                        str = strM83234g2;
                    }
                    if (str.length() == 0) {
                        str = "服务器返回错误：" + iIntValue;
                    }
                    throw new IllegalStateException(str);
                }
                C15099c.m78093a(responseExecute, null);
                return c16590f0;
            }
            throw new IllegalStateException("服务器返回不是有效 JSON", thM95614e);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                C15099c.m78093a(responseExecute, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C16590f0 m12526a(C16590f0 c16590f0, String str) {
        Object objM95611b;
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C16601l.m83239l((AbstractC16597j) C20795m0.m97643i(c16590f0, "data")));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        Throwable thM95614e = C20233o.m95614e(objM95611b);
        if (thM95614e == null) {
            return (C16590f0) objM95611b;
        }
        C3119f0.m13693a(str, thM95614e);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final long m12519a(C16590f0 c16590f0, String str, long j10) {
        AbstractC16596i0 abstractC16596i0M83240m;
        Long lM83243p;
        AbstractC16597j abstractC16597j = (AbstractC16597j) c16590f0.get(str);
        return (abstractC16597j == null || (abstractC16596i0M83240m = C16601l.m83240m(abstractC16597j)) == null || (lM83243p = C16601l.m83243p(abstractC16596i0M83240m)) == null) ? j10 : lM83243p.longValue();
    }

    /* JADX INFO: renamed from: a */
    public final String m12523a() {
        return C2773d.f13165r.m12168a().m12156i() ? "_debug" : "_release";
    }

    /* JADX INFO: renamed from: a */
    public final void m12528a(String str, String str2, long j10) {
        long jCurrentTimeMillis = (System.currentTimeMillis() / ((long) 1000)) + j10;
        AbstractC2799q.m12377b().m76686i(str + m12523a(), str2);
        AbstractC2799q.m12377b().m76684g(str + "_expires" + m12523a(), jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: a */
    public static final CharSequence m12515a(byte b10) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
    }

    /* JADX INFO: renamed from: a */
    public final String m12524a(Map map) {
        return C20771a0.m97542h0(map.entrySet(), SystemInfoUtil.COMMA, "{", "}", 0, null, new InterfaceC16567l() { // from class: i8.z0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2815y.m12516a((Map.Entry) obj);
            }
        }, 24, null);
    }

    /* JADX INFO: renamed from: a */
    public static final CharSequence m12516a(Map.Entry entry) {
        entry.getClass();
        String str = (String) entry.getKey();
        String str2 = (String) entry.getValue();
        C2815y c2815y = f13517a;
        return "\"" + c2815y.m12533b(str) + "\":\"" + c2815y.m12533b(str2) + "\"";
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12529a(byte[] bArr, byte[] bArr2) {
        if (bArr.length < bArr2.length) {
            return false;
        }
        Iterable iterableM97666H = C20796n.m97666H(bArr2);
        if ((iterableM97666H instanceof Collection) && ((Collection) iterableM97666H).isEmpty()) {
            return true;
        }
        Iterator it = iterableM97666H.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC20787i0) it).nextInt();
            if (bArr[iNextInt] != bArr2[iNextInt]) {
                return false;
            }
        }
        return true;
    }
}
