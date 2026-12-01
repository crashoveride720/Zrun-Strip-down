package com.baidu.mapauto.auth;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.data.license.impl.C3937a;
import com.baidu.mapauto.auth.data.license.impl.C3938b;
import com.baidu.mapauto.auth.net.C3939a;
import com.baidu.mapauto.auth.net.C3942c;
import com.baidu.mapauto.auth.process.C4032a;
import com.baidu.mapauto.auth.process.C4033b;
import com.baidu.mapauto.auth.store.C4038a;
import com.baidu.mapauto.auth.util.LogUtil;
import com.baidu.p055ar.constants.HttpConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes2.dex */
public class AuthCore {
    public static final String TAG = "AuthCore";
    public static final int TYPE_LICENSE_ALL = 3;
    public static final int TYPE_LICENSE_FILE = 1;
    public static final int TYPE_LICENSE_FUNCTION = 2;

    /* JADX INFO: renamed from: a */
    public final C3937a f19906a;

    /* JADX INFO: renamed from: b */
    public volatile C3938b f19907b;

    /* JADX INFO: renamed from: c */
    public final ThreadPoolExecutor f19908c;

    /* JADX INFO: renamed from: d */
    public final ThreadPoolExecutor f19909d;

    /* JADX INFO: renamed from: e */
    public volatile C4032a f19910e;

    /* JADX INFO: renamed from: f */
    public volatile C4033b f19911f;

    /* JADX INFO: renamed from: g */
    public String f19912g;

    /* JADX INFO: renamed from: h */
    public String f19913h;

    /* JADX INFO: renamed from: i */
    public String f19914i;

    /* JADX INFO: renamed from: com.baidu.mapauto.auth.AuthCore$a */
    public class C3928a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            return !TextUtils.isEmpty(str) && "https://api.map.baidu.com".contains(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapauto.auth.AuthCore$b */
    public static final class C3929b implements ILicenseAuthListener {

        /* JADX INFO: renamed from: a */
        public final WeakReference<ILicenseAuthListener> f19915a;

        /* JADX INFO: renamed from: b */
        public final Handler f19916b = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: com.baidu.mapauto.auth.AuthCore$b$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Map f19917a;

            public a(Map map) {
                this.f19917a = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ILicenseAuthListener iLicenseAuthListener = C3929b.this.f19915a.get();
                LogUtil.getInstance().mo17297i(AuthCore.TAG, "授权成功(回调 " + iLicenseAuthListener + "): " + this.f19917a);
                if (iLicenseAuthListener != null) {
                    iLicenseAuthListener.onSuccess(this.f19917a);
                }
            }
        }

        /* JADX INFO: renamed from: com.baidu.mapauto.auth.AuthCore$b$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f19919a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f19920b;

            public b(int i10, String str) {
                this.f19919a = i10;
                this.f19920b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ILicenseAuthListener iLicenseAuthListener = C3929b.this.f19915a.get();
                LogUtil.getInstance().mo17296e(AuthCore.TAG, "授权失败(回调 " + iLicenseAuthListener + "): code = " + this.f19919a + ", msg = " + this.f19920b);
                if (iLicenseAuthListener != null) {
                    iLicenseAuthListener.onError(this.f19919a, this.f19920b);
                }
            }
        }

        public C3929b(ILicenseAuthListener iLicenseAuthListener) {
            this.f19915a = new WeakReference<>(iLicenseAuthListener);
        }

        @Override // com.baidu.mapauto.auth.ILicenseAuthListener
        public final void onError(int i10, String str) {
            b bVar = new b(i10, str);
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                bVar.run();
            } else {
                this.f19916b.post(bVar);
            }
        }

        @Override // com.baidu.mapauto.auth.ILicenseAuthListener
        public final void onSuccess(Map<String, Integer> map) {
            a aVar = new a(map);
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                aVar.run();
            } else {
                this.f19916b.post(aVar);
            }
        }
    }

    public AuthCore() {
        HashMap map = new HashMap(2);
        map.put(HttpConstants.SDK_VERSION_NAME, "1.0.0");
        map.put(HttpConstants.SDK_VERSION_CODE, 1);
        this.f19906a = new C3937a(new C3939a(new C3942c.a().m17305d().m17304c().m17303b().m17301a(map).m17300a(new C3928a()).m17302a()));
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f19908c = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 60L, timeUnit, linkedBlockingQueue);
        this.f19909d = new ThreadPoolExecutor(3, Integer.MAX_VALUE, 60L, timeUnit, new LinkedBlockingQueue());
    }

    /* JADX INFO: renamed from: a */
    public final HashMap m17278a(Context context, String str, String str2, String str3, String str4, String str5, int i10) throws BaseLicenseAuthDataStandardProcess.ProcessException {
        LogUtil logUtil = LogUtil.getInstance();
        String str6 = TAG;
        logUtil.mo17297i(str6, "本地: 开始授权");
        if (context == null) {
            LogUtil.getInstance().mo17297i(str6, "本地: context 为空");
            throw new BaseLicenseAuthDataStandardProcess.ProcessException(-1002, "context 不可以为空");
        }
        if (TextUtils.isEmpty(str)) {
            str = this.f19912g;
        }
        String str7 = str;
        if (TextUtils.isEmpty(str2)) {
            str2 = this.f19913h;
        }
        String str8 = str2;
        AuthParam authParam = new AuthParam(str7, TextUtils.isEmpty(str3) ? this.f19914i : str3, str8, str4, str5, new HashMap(0));
        if (!authParam.m17280a(i10)) {
            LogUtil.getInstance().mo17297i(str6, "本地: 核心参数检测失败");
            throw new BaseLicenseAuthDataStandardProcess.ProcessException(-1002, "参数错误, 请确保 ak, channel, serviceName 、 file 类型下时的 deviceId 不为空");
        }
        if (this.f19907b == null) {
            synchronized (AuthCore.class) {
                try {
                    if (this.f19907b == null) {
                        this.f19907b = new C3938b(new C4038a(context));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (this.f19907b != null) {
            C3938b c3938b = this.f19907b;
            c3938b.getClass();
            c3938b.f19941b = str7 + str8;
        }
        ArrayList arrayList = new ArrayList(2);
        if ((i10 & 1) == 1) {
            arrayList.add(new C4032a(2, this.f19906a, this.f19907b));
            LogUtil.getInstance().mo17297i(str6, "本地: 添加 license file 授权流程");
        }
        if ((i10 & 2) == 2) {
            arrayList.add(new C4033b(2, this.f19906a, this.f19907b));
            LogUtil.getInstance().mo17297i(str6, "本地: 添加 license function 授权流程");
        }
        if (arrayList.isEmpty()) {
            LogUtil.getInstance().mo17297i(str6, "本地: 没有发现任何授权流程");
            return new HashMap(0);
        }
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                map.putAll(((BaseLicenseAuthDataStandardProcess) it.next()).m17289a(authParam));
            } catch (BaseLicenseAuthDataStandardProcess.ProcessException e10) {
                LogUtil logUtil2 = LogUtil.getInstance();
                String str9 = TAG;
                StringBuilder sbM17285a = C3930a.m17285a("本地: 授权异常结束（");
                sbM17285a.append(e10.getMessage());
                sbM17285a.append(")");
                logUtil2.mo17297i(str9, sbM17285a.toString());
                throw e10;
            }
        }
        LogUtil.getInstance().mo17297i(TAG, "本地: 授权成功结束");
        return map;
    }

    public static class AuthParam extends HashMap<String, Object> {
        public static final String KEY_EXTRA_APP_VERSION = "extra_app_version";
        public static final String KEY_EXTRA_CUID = "extra_cuid";
        public static final String KEY_EXTRA_MODEL = "extra_model";
        public static final String KEY_EXTRA_OS_VERSION = "extra_os_version";

        public AuthParam(String str, String str2, String str3, String str4, String str5, Map<String, Object> map) {
            put("ak", str);
            put("channel", str2);
            put("device_id", str3);
            put("service_name", str4);
            put("function_name", str5);
            if (map != null) {
                putAll(map);
            }
            put(HttpConstants.SDK_VERSION_NAME, "1.0.0");
            put(HttpConstants.SDK_VERSION_CODE, 1);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m17280a(int i10) {
            boolean z10 = (TextUtils.isEmpty(m17281b()) || TextUtils.isEmpty(m17284e())) ? false : true;
            if ((i10 & 2) == 2) {
                z10 = z10 && !TextUtils.isEmpty(m17282c());
            }
            if ((i10 & 1) == 1) {
                return z10 && !TextUtils.isEmpty(m17283d());
            }
            return z10;
        }

        /* JADX INFO: renamed from: b */
        public final String m17281b() {
            Object obj = get("ak");
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final String m17282c() {
            Object obj = get("channel");
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public final String m17283d() {
            Object obj = get("device_id");
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public final String m17284e() {
            Object obj = get("service_name");
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }

        public AuthParam() {
        }

        /* JADX INFO: renamed from: a */
        public final AuthParam m17279a() {
            AuthParam authParam = new AuthParam();
            for (String str : keySet()) {
                authParam.put(str, get(str));
            }
            return authParam;
        }
    }
}
