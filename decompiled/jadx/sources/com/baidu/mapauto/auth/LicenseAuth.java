package com.baidu.mapauto.auth;

import android.content.Context;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.data.license.impl.C3938b;
import com.baidu.mapauto.auth.process.C4032a;
import com.baidu.mapauto.auth.process.C4033b;
import com.baidu.mapauto.auth.store.C4038a;
import com.baidu.mapauto.auth.util.LogUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class LicenseAuth {

    /* JADX INFO: renamed from: b */
    public static volatile LicenseAuth f19922b;

    /* JADX INFO: renamed from: a */
    public final AuthCore f19923a = new AuthCore();

    public static LicenseAuth getInstance() {
        if (f19922b == null) {
            synchronized (LicenseAuth.class) {
                try {
                    if (f19922b == null) {
                        f19922b = new LicenseAuth();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f19922b;
    }

    public void loadAuth(Context context, String str, String str2, String str3, String str4, String str5, int i10, Map<String, Object> map, ILicenseAuthListener iLicenseAuthListener) {
        AuthCore authCore = this.f19923a;
        Context applicationContext = context.getApplicationContext();
        AuthCore.AuthParam authParam = new AuthCore.AuthParam(str, str2, str3, str4, str5, map);
        authCore.getClass();
        LogUtil.getInstance().mo17297i(AuthCore.TAG, "开始授权");
        AuthCore.C3929b c3929b = new AuthCore.C3929b(iLicenseAuthListener);
        if (applicationContext == null) {
            c3929b.onError(-1002, "context 不可以为空");
            return;
        }
        if (!authParam.m17280a(i10)) {
            c3929b.onError(-1002, "参数错误, 请确保 ak, channel, serviceName 、 file 类型下时的 deviceId 不为空");
            return;
        }
        authCore.f19912g = authParam.m17281b();
        authCore.f19913h = authParam.m17283d();
        authCore.f19914i = authParam.m17282c();
        if (authCore.f19907b == null) {
            synchronized (AuthCore.class) {
                try {
                    if (authCore.f19907b == null) {
                        authCore.f19907b = new C3938b(new C4038a(applicationContext));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (authCore.f19910e == null) {
            synchronized (AuthCore.class) {
                try {
                    if (authCore.f19910e == null) {
                        authCore.f19910e = new C4032a(3, authCore.f19906a, authCore.f19907b);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        if (authCore.f19911f == null) {
            synchronized (AuthCore.class) {
                try {
                    if (authCore.f19911f == null) {
                        authCore.f19911f = new C4033b(3, authCore.f19906a, authCore.f19907b);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        if (authCore.f19907b != null) {
            C3938b c3938b = authCore.f19907b;
            String strM17281b = authParam.m17281b();
            authParam.m17282c();
            authParam.m17284e();
            authParam.get("function_name");
            String strM17283d = authParam.m17283d();
            c3938b.getClass();
            c3938b.f19941b = strM17281b + strM17283d;
        }
        authCore.f19908c.submit(new RunnableC3931b(authCore, i10, c3929b, authParam));
    }

    public Map<String, Integer> loadLocalAuth(Context context, String str, String str2, int i10) throws BaseLicenseAuthDataStandardProcess.ProcessException {
        return this.f19923a.m17278a(context, null, null, null, str, str2, i10);
    }

    public void setDebug(Boolean bool) {
        LogUtil.getInstance().openLog(bool);
    }

    public Map<String, Integer> loadLocalAuth(Context context, String str, String str2, String str3, int i10) throws BaseLicenseAuthDataStandardProcess.ProcessException {
        return this.f19923a.m17278a(context, null, null, str, str2, str3, i10);
    }

    public Map<String, Integer> loadLocalAuth(Context context, String str, String str2, String str3, String str4, String str5, int i10) throws BaseLicenseAuthDataStandardProcess.ProcessException {
        return this.f19923a.m17278a(context, str, str3, str2, str4, str5, i10);
    }

    public void loadAuth(Context context, String str, String str2, String str3, String str4, int i10, Map<String, Object> map, ILicenseAuthListener iLicenseAuthListener) {
        loadAuth(context, str, str2, str3, str4, null, i10, map, iLicenseAuthListener);
    }

    public void loadAuth(Context context, String str, String str2, String str3, String str4, int i10, ILicenseAuthListener iLicenseAuthListener) {
        loadAuth(context, str, str2, str3, str4, null, i10, null, iLicenseAuthListener);
    }
}
