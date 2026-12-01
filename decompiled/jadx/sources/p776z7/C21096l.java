package p776z7;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.android.mltcode.paycertification.call.IQueryDevicesListener;
import com.android.mltcode.paycertification.call.VerificationListener;
import com.android.mltcode.paycertification.entitys.BodyQuerySn;
import com.android.mltcode.paycertification.entitys.DeviceBody;
import com.android.mltcode.paycertification.entitys.JsonData;
import com.android.mltcode.paycertification.entitys.ServerResponse;
import com.android.mltcode.paycertification.entitys.WrapResult;
import com.android.mltcode.paycertification.sm2.SM2Util;
import com.android.mltcode.paycertification.utils.Constant;
import com.android.mltcode.paycertificationapi.IWrite;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.blankj.utilcode.util.C8192d;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.SM2Engine;
import org.json.JSONException;
import org.json.JSONObject;
import p409j8.C14785g;
import p409j8.C14788j;
import p409j8.C14792n;
import p409j8.C14801w;
import retrofit2.C18132v;
import retrofit2.InterfaceC18110b;
import retrofit2.InterfaceC18114d;

/* JADX INFO: renamed from: z7.l */
/* JADX INFO: loaded from: classes.dex */
public class C21096l {

    /* JADX INFO: renamed from: F */
    public static C21096l f102504F;

    /* JADX INFO: renamed from: r */
    public Context f102527r;

    /* JADX INFO: renamed from: w */
    public int f102532w;

    /* JADX INFO: renamed from: a */
    public final byte f102510a = CommandCode.COMMAND_TEST_GET_FLASH;

    /* JADX INFO: renamed from: b */
    public final byte f102511b = -69;

    /* JADX INFO: renamed from: c */
    public final byte f102512c = 0;

    /* JADX INFO: renamed from: d */
    public final byte f102513d = 1;

    /* JADX INFO: renamed from: e */
    public final byte f102514e = 2;

    /* JADX INFO: renamed from: f */
    public final byte f102515f = 3;

    /* JADX INFO: renamed from: g */
    public final byte f102516g = 4;

    /* JADX INFO: renamed from: h */
    public final byte f102517h = 5;

    /* JADX INFO: renamed from: i */
    public final byte f102518i = 6;

    /* JADX INFO: renamed from: j */
    public final byte f102519j = 7;

    /* JADX INFO: renamed from: k */
    public final byte f102520k = 8;

    /* JADX INFO: renamed from: l */
    public final byte f102521l = 11;

    /* JADX INFO: renamed from: m */
    public final byte f102522m = 12;

    /* JADX INFO: renamed from: n */
    public final int f102523n = 0;

    /* JADX INFO: renamed from: o */
    public final int f102524o = 1;

    /* JADX INFO: renamed from: p */
    public int f102525p = 0;

    /* JADX INFO: renamed from: q */
    public int f102526q = 0;

    /* JADX INFO: renamed from: s */
    public String f102528s = "";

    /* JADX INFO: renamed from: t */
    public IWrite f102529t = null;

    /* JADX INFO: renamed from: u */
    public boolean f102530u = false;

    /* JADX INFO: renamed from: v */
    public Map<Integer, byte[]> f102531v = new HashMap();

    /* JADX INFO: renamed from: x */
    public byte f102533x = 2;

    /* JADX INFO: renamed from: y */
    public String f102534y = "";

    /* JADX INFO: renamed from: z */
    public String f102535z = "";

    /* JADX INFO: renamed from: A */
    public String f102505A = "";

    /* JADX INFO: renamed from: B */
    public C21101q f102506B = null;

    /* JADX INFO: renamed from: C */
    public byte[] f102507C = null;

    /* JADX INFO: renamed from: D */
    public int f102508D = 1000;

    /* JADX INFO: renamed from: E */
    public String f102509E = "";

    /* JADX INFO: renamed from: z7.l$a */
    public class a extends C14801w.e<Boolean> {
        public a() {
        }

        @Override // p409j8.C14801w.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground() throws Throwable {
            if (C21096l.this.f102529t == null) {
                return Boolean.FALSE;
            }
            C21100p c21100p = new C21100p(4);
            c21100p.m98566b(CommandCode.COMMAND_TEST_GET_FLASH);
            c21100p.m98566b((byte) -69);
            c21100p.m98566b((byte) 1);
            c21100p.m98566b((byte) 0);
            return Boolean.valueOf(C21096l.this.f102529t.onWrite(c21100p.mo98513a()));
        }

        @Override // p409j8.C14801w.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            C21093i.m98515b("PayCertification", "onResponse: send0x01 -> " + bool);
        }
    }

    /* JADX INFO: renamed from: z7.l$b */
    public class b implements InterfaceC18114d<ServerResponse> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ VerificationListener f102537a;

        public b(VerificationListener verificationListener) {
            this.f102537a = verificationListener;
        }

        @Override // retrofit2.InterfaceC18114d
        /* JADX INFO: renamed from: a */
        public void mo88309a(InterfaceC18110b<ServerResponse> interfaceC18110b, Throwable th2) {
            C21093i.m98515b("PayCertification", "错误信息 -> " + th2.getMessage());
            C21096l.this.m98546v(this.f102537a, Constant.RESULT_CODE_4305);
        }

        @Override // retrofit2.InterfaceC18114d
        /* JADX INFO: renamed from: b */
        public void mo88310b(InterfaceC18110b<ServerResponse> interfaceC18110b, C18132v<ServerResponse> c18132v) {
            JsonData jsonData;
            boolean zM88389d = c18132v.m88389d();
            C21093i.m98515b("PayCertification", "onResponse: post -> " + zM88389d + ", httpCode -> " + c18132v.m88388b());
            if (!zM88389d) {
                C21096l.this.f102508D = c18132v.m88388b();
                C21093i.m98514a("PayCertification", "onResponse: 请求失败, 错误码 = " + C21096l.this.f102508D);
                C21096l.this.m98546v(this.f102537a, Constant.RESULT_CODE_4305);
                return;
            }
            ServerResponse serverResponseM88387a = c18132v.m88387a();
            C21093i.m98514a("PayCertification", "onResponse: 请求数据返回 = " + C14788j.m76656g(serverResponseM88387a));
            C21093i.m98515b("PayCertification", "onResponse: post -> tag 01");
            if (serverResponseM88387a == null) {
                C21093i.m98514a("PayCertification", "onResponse: 解析数据失败， serverResponse == null");
                C21096l.this.m98546v(this.f102537a, Constant.RESULT_CODE_4305);
                return;
            }
            C21093i.m98515b("PayCertification", "onResponse: post -> tag 02");
            try {
                jsonData = (JsonData) C14788j.m76652c(C14785g.m76625c(SM2Util.decrypt(SM2Engine.Mode.C1C2C3, C21086b.m98504a().m98505b(), C14785g.m76629g(serverResponseM88387a.data))), JsonData.class);
            } catch (Exception e10) {
                e10.printStackTrace();
                C21093i.m98515b("PayCertification", "onResponse: post -> tag Exception 02");
                jsonData = null;
            }
            C21093i.m98514a("PayCertification", "onResponse: serverResponse = " + C14788j.m76656g(serverResponseM88387a));
            if (jsonData == null) {
                C21093i.m98514a("PayCertification", "onResponse: dataModel == null， error Code = 3000");
                C21096l.this.m98546v(this.f102537a, 3000);
                return;
            }
            C21093i.m98515b("PayCertification", "onResponse: post -> tag 03");
            C21096l.this.f102526q = jsonData.nextReqTime;
            C21096l.this.f102508D = jsonData.errCode;
            C21093i.m98514a("PayCertification", "onResponse: dataModel = " + C14788j.m76656g(jsonData));
            C21096l c21096l = C21096l.this;
            c21096l.m98540l(c21096l.m98549z((int) (serverResponseM88387a.timestamp / 1000), c21096l.f102533x), (byte) 7);
            C21096l.this.f102509E = jsonData.offlineVoiceKey;
            C21096l c21096l2 = C21096l.this;
            c21096l2.m98540l(c21096l2.m98544r(C14785g.m76629g(jsonData.data)), (byte) 3);
            C21093i.m98515b("PayCertification", "onResponse: post -> tag 04");
        }
    }

    /* JADX INFO: renamed from: z7.l$c */
    public class c implements InterfaceC18114d<ServerResponse> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ VerificationListener f102539a;

        public c(VerificationListener verificationListener) {
            this.f102539a = verificationListener;
        }

        @Override // retrofit2.InterfaceC18114d
        /* JADX INFO: renamed from: a */
        public void mo88309a(InterfaceC18110b<ServerResponse> interfaceC18110b, Throwable th2) {
            C21093i.m98515b("PayCertification", "sendSyncOfflineVoiceStatus error -> " + th2.getMessage());
            C21096l.this.m98538h(this.f102539a, Constant.RESULT_CODE_90001);
            C21093i.m98515b("PayCertification", "end http");
        }

        @Override // retrofit2.InterfaceC18114d
        /* JADX INFO: renamed from: b */
        public void mo88310b(InterfaceC18110b<ServerResponse> interfaceC18110b, C18132v<ServerResponse> c18132v) {
            if (c18132v.m88389d()) {
                C21093i.m98514a("PayCertification", "sendSyncOfflineVoiceStatus 上报 -> " + C14788j.m76656g(c18132v.m88387a()));
                C21096l.this.m98538h(this.f102539a, Integer.MAX_VALUE);
            } else {
                C21093i.m98514a("PayCertification", "sendSyncOfflineVoiceStatus: 上报失败, 错误码 = " + c18132v.m88388b());
                C21096l.this.m98538h(this.f102539a, Constant.RESULT_CODE_90000);
            }
            C21093i.m98515b("PayCertification", "end http");
        }
    }

    /* JADX INFO: renamed from: z7.l$d */
    public class d extends C14801w.e<Boolean> {

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ byte[] f102541j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ byte f102542k;

        public d(byte[] bArr, byte b10) {
            this.f102541j = bArr;
            this.f102542k = b10;
        }

        @Override // p409j8.C14801w.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground() throws Throwable {
            byte[] bArr = this.f102541j;
            int length = bArr == null ? 0 : bArr.length;
            ArrayList arrayList = new ArrayList();
            if (length > 16) {
                int i10 = length % 16;
                boolean z10 = i10 != 0;
                int i11 = z10 ? (length / 16) + 1 : length / 16;
                C21097m c21097m = new C21097m(this.f102541j, length);
                for (int i12 = 0; i12 < i11; i12++) {
                    if (z10 && i12 == i11 - 1) {
                        byte[] bArr2 = new byte[i10];
                        c21097m.m98557c(bArr2, i10);
                        arrayList.add(bArr2);
                        break;
                    }
                    byte[] bArr3 = new byte[16];
                    c21097m.m98557c(bArr3, 16);
                    arrayList.add(bArr3);
                }
            } else {
                arrayList.add(this.f102541j);
            }
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                byte[] bArr4 = (byte[]) arrayList.get(i13);
                C21100p c21100p = new C21100p(bArr4.length + 4);
                c21100p.m98566b(CommandCode.COMMAND_TEST_GET_FLASH);
                c21100p.m98566b((byte) -69);
                c21100p.m98566b(this.f102542k);
                c21100p.m98566b((byte) i13);
                c21100p.m98568d(bArr4);
                byte[] bArrMo98513a = c21100p.mo98513a();
                C21093i.m98515b("PayCertification", "onResponse: sendBle ->" + C21096l.this.f102529t.onWrite(bArrMo98513a) + "\ndata:" + C14785g.m76623a(bArrMo98513a));
            }
            return Boolean.TRUE;
        }

        @Override // p409j8.C14801w.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
        }
    }

    /* JADX INFO: renamed from: z7.l$e */
    public class e extends C14801w.e<Boolean> {

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f102544j;

        public e(int i10) {
            this.f102544j = i10;
        }

        @Override // p409j8.C14801w.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground() throws Throwable {
            C21096l.this.f102525p = this.f102544j;
            C21100p c21100p = new C21100p(4);
            c21100p.m98566b(CommandCode.COMMAND_TEST_GET_FLASH);
            c21100p.m98566b((byte) -69);
            c21100p.m98566b((byte) 5);
            c21100p.m98566b((byte) 0);
            return Boolean.valueOf(C21096l.this.f102529t.onWrite(c21100p.mo98513a()));
        }

        @Override // p409j8.C14801w.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            C21093i.m98515b("PayCertification", "onResponse: send0x05 -> " + bool);
        }
    }

    /* JADX INFO: renamed from: z7.l$f */
    public class f implements InterfaceC18114d<WrapResult> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ IQueryDevicesListener f102546a;

        public f(IQueryDevicesListener iQueryDevicesListener) {
            this.f102546a = iQueryDevicesListener;
        }

        @Override // retrofit2.InterfaceC18114d
        /* JADX INFO: renamed from: a */
        public void mo88309a(InterfaceC18110b<WrapResult> interfaceC18110b, Throwable th2) {
            this.f102546a.onFail(ErrorCode.MSP_ERROR_LOGIN_SUCCESS);
            C21093i.m98515b("PayCertification", "querySn error -> " + th2.getMessage());
            C21093i.m98515b("PayCertification", "end http");
        }

        @Override // retrofit2.InterfaceC18114d
        /* JADX INFO: renamed from: b */
        public void mo88310b(InterfaceC18110b<WrapResult> interfaceC18110b, C18132v<WrapResult> c18132v) {
            try {
                boolean zM88389d = c18132v.m88389d();
                C21093i.m98515b("PayCertification", "querySn: succeed=" + zM88389d);
                if (zM88389d) {
                    WrapResult wrapResultM88387a = c18132v.m88387a();
                    String strM76656g = C14788j.m76656g(wrapResultM88387a);
                    C21093i.m98515b("PayCertification", "querySn: json = " + strM76656g);
                    if (wrapResultM88387a == null) {
                        this.f102546a.onFail(10001);
                        return;
                    }
                    C21093i.m98515b("PayCertification", "querySn: result=" + strM76656g);
                    String strM98509a = C21089e.m98509a(wrapResultM88387a.data);
                    if (TextUtils.isEmpty(strM98509a)) {
                        this.f102546a.onFail(10002);
                        return;
                    }
                    C21093i.m98515b("PayCertification", "querySn: result=2");
                    DeviceBody deviceBody = (DeviceBody) C14788j.m76652c(strM98509a, DeviceBody.class);
                    if (deviceBody == null) {
                        this.f102546a.onFail(10003);
                        return;
                    }
                    C21093i.m98515b("PayCertification", "querySn: body = " + deviceBody.deviceId);
                    this.f102546a.onSuccess(deviceBody.deviceId);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                this.f102546a.onFail(10000);
            }
            C21093i.m98515b("PayCertification", "end http");
        }
    }

    /* JADX INFO: renamed from: e */
    public static synchronized C21096l m98522e() {
        try {
            if (f102504F == null) {
                f102504F = new C21096l();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f102504F;
    }

    /* JADX INFO: renamed from: D */
    public final void m98530D(byte[] bArr, VerificationListener verificationListener) {
        C21097m c21097m = new C21097m(bArr, bArr.length);
        c21097m.m98559e(4);
        m98536f(c21097m.m98558d(), verificationListener);
    }

    /* JADX INFO: renamed from: E */
    public final boolean m98531E() {
        Context context = this.f102527r;
        if (context == null) {
            return false;
        }
        if (this.f102506B == null) {
            this.f102506B = new C21101q(context);
        }
        return this.f102506B.m98571a(m98545u(), System.currentTimeMillis()) - System.currentTimeMillis() > 0;
    }

    /* JADX INFO: renamed from: F */
    public final void m98532F(byte[] bArr, VerificationListener verificationListener) {
        C21097m c21097m = new C21097m(bArr, bArr.length);
        c21097m.m98559e(4);
        byte bM98558d = c21097m.m98558d();
        if (bM98558d == 0) {
            m98537g(this.f102526q);
            if (!TextUtils.isEmpty(this.f102509E)) {
                m98540l(this.f102509E.getBytes(), (byte) 11);
                return;
            } else {
                C21093i.m98514a("PayCertification", "offlineVoiceKey is NULL");
                m98538h(verificationListener, Integer.MAX_VALUE);
                return;
            }
        }
        C21093i.m98514a("PayCertification", "receive0x04cmd: status = " + ((int) bM98558d) + "， 错误码 = " + this.f102508D);
        m98546v(verificationListener, this.f102508D);
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: G */
    public final boolean m98533G() {
        C14801w.m76709h(new a());
        return false;
    }

    /* JADX INFO: renamed from: H */
    public final void m98534H(byte[] bArr, VerificationListener verificationListener) {
        C21097m c21097m = new C21097m(bArr, bArr.length);
        c21097m.m98559e(4);
        if (c21097m.m98558d() == 0) {
            m98538h(verificationListener, Integer.MAX_VALUE);
        } else {
            m98540l(m98544r(this.f102507C), (byte) 1);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m98535a(int i10, int i11) {
        byte b10 = (byte) (((i10 & 255) ^ i11) + 85);
        byte b11 = (byte) ((((i10 >> 8) & 255) ^ i11) + 85);
        byte b12 = (byte) ((((i10 >> 16) & 255) ^ i11) + 85);
        return ((((byte) ((((i10 >> 24) & 255) ^ i11) + 85)) << BTConstants.NOTIFY_TYPE_MEITUAN) & (-16777216)) | (b10 & 255) | ((b11 << 8) & 65280) | ((b12 << 16) & 16711680);
    }

    /* JADX INFO: renamed from: f */
    public final void m98536f(byte b10, VerificationListener verificationListener) {
        int i10 = b10 & 255;
        if (i10 == 0) {
            C21093i.m98515b("PayCertification", "sendSyncOfflineVoiceStatus OfflineVoice check SUCCESS");
            m98538h(verificationListener, Integer.MAX_VALUE);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mac", this.f102534y);
            jSONObject.put("pkg", this.f102505A);
            jSONObject.put(HttpConstants.HTTP_MANUFACTURER, this.f102535z);
            jSONObject.put("offlineStatus", i10);
            jSONObject.put("authorizationKey", this.f102509E);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        C21093i.m98515b("PayCertification", "sendSyncOfflineVoiceStatus body ->" + jSONObject);
        InterfaceC21085a interfaceC21085aM98561a = C21098n.m98560b().m98561a();
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), jSONObject.toString());
        C21093i.m98515b("PayCertification", "start http");
        interfaceC21085aM98561a.m98502b(requestBodyCreate).mo88301e(new c(verificationListener));
    }

    /* JADX INFO: renamed from: g */
    public final void m98537g(int i10) {
        Context context = this.f102527r;
        if (context == null || i10 <= 0) {
            return;
        }
        if (this.f102506B == null) {
            this.f102506B = new C21101q(context);
        }
        this.f102506B.m98572b(m98545u(), System.currentTimeMillis() + (((long) i10) * 1000));
    }

    /* JADX INFO: renamed from: h */
    public final void m98538h(final VerificationListener verificationListener, final int i10) {
        if (i10 != Integer.MAX_VALUE) {
            if (this.f102530u) {
                return;
            }
            C14801w.m76714m(new Runnable() { // from class: z7.k
                @Override // java.lang.Runnable
                public final void run() {
                    verificationListener.onError(i10);
                }
            });
        } else {
            this.f102530u = true;
            C21093i.m98515b("PayCertification", "回调成功");
            Objects.requireNonNull(verificationListener);
            C14801w.m76714m(new Runnable() { // from class: z7.j
                @Override // java.lang.Runnable
                public final void run() {
                    verificationListener.onSuccess();
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public void m98539i(BodyQuerySn bodyQuerySn, IQueryDevicesListener iQueryDevicesListener) {
        InterfaceC21085a interfaceC21085aM98561a = C21098n.m98560b().m98561a();
        C21093i.m98515b("PayCertification", "start http");
        interfaceC21085aM98561a.m98503c(bodyQuerySn).mo88301e(new f(iQueryDevicesListener));
    }

    /* JADX INFO: renamed from: l */
    public final void m98540l(byte[] bArr, byte b10) {
        C14801w.m76709h(new d(bArr, b10));
    }

    /* JADX INFO: renamed from: m */
    public synchronized void m98541m(byte[] bArr, VerificationListener verificationListener) {
        C21093i.m98515b("PayCertification", "start certification");
        C21097m c21097m = new C21097m(bArr, bArr.length);
        byte bM98558d = c21097m.m98558d();
        byte bM98558d2 = c21097m.m98558d();
        byte bM98558d3 = c21097m.m98558d();
        int iM98558d = c21097m.m98558d() & 255;
        if (bM98558d == -86 && bM98558d2 == -69) {
            if (bM98558d3 != 2) {
                C21093i.m98515b("PayCertification", "指令非02错误");
                return;
            }
            int length = bArr.length - 4;
            byte[] bArr2 = new byte[length];
            c21097m.m98557c(bArr2, length);
            this.f102531v.put(Integer.valueOf(iM98558d), bArr2);
            int i10 = this.f102532w + length;
            this.f102532w = i10;
            if (iM98558d == 7 && this.f102531v != null && i10 >= 124) {
                C21100p c21100p = new C21100p(i10);
                for (int i11 = 0; i11 < this.f102531v.size(); i11++) {
                    c21100p.m98568d(this.f102531v.get(Integer.valueOf(i11)));
                }
                C21097m c21097m2 = new C21097m(c21100p.mo98513a(), this.f102532w);
                byte[] bArr3 = new byte[110];
                c21097m2.m98557c(bArr3, 110);
                byte[] bArr4 = new byte[2];
                c21097m2.m98557c(bArr4, 2);
                this.f102535z = new String(bArr4);
                byte bM98558d4 = c21097m2.m98558d();
                this.f102533x = bM98558d4;
                byte bM98558d5 = c21097m2.m98558d();
                byte bM98558d6 = c21097m2.m98558d();
                byte bM98558d7 = c21097m2.m98558d();
                byte[] bArr5 = new byte[2];
                c21097m2.m98557c(bArr5, 2);
                byte[] bArr6 = new byte[6];
                c21097m2.m98557c(bArr6, 6);
                this.f102534y = new String(bArr6);
                this.f102505A = this.f102527r.getPackageName();
                String str = "0";
                try {
                    str = this.f102527r.getPackageManager().getPackageInfo(this.f102527r.getPackageName(), 0).versionName;
                } catch (PackageManager.NameNotFoundException e10) {
                    C21093i.m98515b("PayCertification", "解析appversionname错误");
                    e10.printStackTrace();
                }
                m98542n(bArr3, bArr4, bM98558d4, bM98558d5, bM98558d6, bM98558d7, bArr5, bArr6, this.f102505A, str, C21088d.m98507a(this.f102527r), c21097m2.mo98513a(), verificationListener);
                return;
            }
            C21093i.m98515b("PayCertification", "非07包，或者buffermap为空，或者bufferlen长度小于124错误");
            return;
        }
        C21093i.m98515b("PayCertification", "包头错误");
    }

    /* JADX INFO: renamed from: n */
    public final void m98542n(byte[] bArr, byte[] bArr2, byte b10, byte b11, byte b12, byte b13, byte[] bArr3, byte[] bArr4, String str, String str2, String str3, byte[] bArr5, VerificationListener verificationListener) {
        C21093i.m98515b("PayCertification", "onResponse: authSyncTime -> start time");
        this.f102508D = 1000;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(14);
        try {
            byteBufferAllocate.put(bArr2);
            byteBufferAllocate.put(b10);
            byteBufferAllocate.put(b11);
            byteBufferAllocate.put(b12);
            byteBufferAllocate.put(b13);
            byteBufferAllocate.put(bArr3);
            byteBufferAllocate.put(bArr4);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("data", C14785g.m76623a(bArr));
            jSONObject.put("manufactorCode", new String(bArr2, StandardCharsets.US_ASCII));
            jSONObject.put("productType", (int) b10);
            jSONObject.put("libType", (int) b11);
            jSONObject.put("mac", C14785g.m76623a(bArr4));
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("deviceName", this.f102528s);
            jSONObject.put("packageName", str);
            jSONObject.put("weatchId", str3);
            jSONObject.put("versionInt", 100);
            jSONObject.put("appVersion", str2);
            jSONObject.put("appHexContent", C14785g.m76623a(byteBufferAllocate.array()));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        String string = jSONObject.toString();
        C21093i.m98514a("PayCertification", "authSyncTime: 发送数据参数:" + string);
        byte[] bArrEncrypt = new byte[0];
        try {
            bArrEncrypt = SM2Util.encrypt(SM2Engine.Mode.C1C2C3, C21086b.m98504a().m98506c(), C14785g.m76630h(string));
        } catch (InvalidCipherTextException e12) {
            e12.printStackTrace();
        }
        String str4 = "01" + C14785g.m76623a(bArrEncrypt);
        C21093i.m98514a("PayCertification", "authSyncTime: 加密后的的数据参数 = ".concat(str4));
        C21093i.m98515b("PayCertification", "onResponse: authSyncTime -> start prepare time");
        C21093i.m98515b("PayCertification", "onResponse: authSyncTime -> start url => https://api.lizheng.design/service/sdkConfigure/synTime");
        C21098n.m98560b().m98561a().m98501a(RequestBody.create(MediaType.parse("text/plain"), str4)).mo88301e(new b(verificationListener));
        C21093i.m98515b("PayCertification", "onResponse: authSyncTime -> function end");
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: o */
    public synchronized boolean m98543o(Context context, String str, IWrite iWrite) {
        try {
            this.f102530u = false;
            C21093i.m98514a("PayCertification", "开始初始化");
            this.f102527r = context;
            this.f102528s = str == null ? "" : str.trim().replace(SystemInfoUtil.COLON, "").toUpperCase();
            this.f102531v.clear();
            this.f102529t = iWrite;
            this.f102532w = 0;
            try {
                C8192d.m43400n().m43421B(true).m43440y(C14792n.m76671g(C14792n.m76667c(), "logs")).m43441z(true).m43420A(false).m43439x(false).m43422C(3);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            C21098n.m98560b();
            m98540l(m98549z((int) (System.currentTimeMillis() / 1000), 2), (byte) 8);
            if (m98531E()) {
                C21093i.m98514a("PayCertification", "开始发送数据05");
                return m98548y(0);
            }
            C21093i.m98514a("PayCertification", "开始发送数据01");
            return m98533G();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: r */
    public final byte[] m98544r(byte[] bArr) {
        C21100p c21100p = new C21100p(bArr != null ? bArr.length : 0);
        if (bArr != null) {
            c21100p.m98569e(bArr, bArr.length);
        }
        return c21100p.mo98513a();
    }

    /* JADX INFO: renamed from: u */
    public final String m98545u() {
        return "time_valid_" + this.f102528s;
    }

    /* JADX INFO: renamed from: v */
    public final void m98546v(VerificationListener verificationListener, int i10) {
        if (verificationListener != null) {
            m98538h(verificationListener, i10);
        }
    }

    /* JADX INFO: renamed from: x */
    public synchronized void m98547x(byte[] bArr, VerificationListener verificationListener) {
        try {
            C21093i.m98514a("PayCertification", "distributionData: 接收蓝牙数据 = " + C14785g.m76623a(bArr));
            C21097m c21097m = new C21097m(bArr, bArr.length);
            byte bM98558d = c21097m.m98558d();
            byte bM98558d2 = c21097m.m98558d();
            byte bM98558d3 = c21097m.m98558d();
            c21097m.m98558d();
            if (bM98558d == -86 && bM98558d2 == -69) {
                if (bM98558d3 == 2) {
                    C21093i.m98515b("PayCertification", "02指令，开始执行授权流程");
                    m98541m(bArr, verificationListener);
                } else if (bM98558d3 == 6) {
                    m98534H(bArr, verificationListener);
                } else if (bM98558d3 == 4) {
                    m98532F(bArr, verificationListener);
                } else if (12 == bM98558d3) {
                    m98530D(bArr, verificationListener);
                } else {
                    C21093i.m98514a("PayCertification", "distributionData: 没有匹配到命令 = command == " + ((int) bM98558d3) + ", 错误码 = " + this.f102508D);
                    m98546v(verificationListener, this.f102508D);
                }
                return;
            }
            C21093i.m98514a("PayCertification", "distributionData: 包头不符合，错误码 = 1000");
            m98546v(verificationListener, 1000);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: y */
    public final boolean m98548y(int i10) {
        C14801w.m76709h(new e(i10));
        return false;
    }

    /* JADX INFO: renamed from: z */
    public final byte[] m98549z(int i10, int i11) {
        int iM98535a = m98535a(i10, i11);
        C21100p c21100p = new C21100p(4);
        c21100p.m98570f(iM98535a);
        byte[] bArrMo98513a = c21100p.mo98513a();
        return new byte[]{bArrMo98513a[3], bArrMo98513a[2], bArrMo98513a[1], bArrMo98513a[0]};
    }
}
