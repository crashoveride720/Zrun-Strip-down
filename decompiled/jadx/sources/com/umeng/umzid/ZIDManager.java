package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.artillery.ctc.uitls.TimeConstants;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ZIDManager {

    /* JADX INFO: renamed from: d */
    public static ZIDManager f68756d;

    /* JADX INFO: renamed from: a */
    public boolean f68757a = false;

    /* JADX INFO: renamed from: b */
    public boolean f68758b = false;

    /* JADX INFO: renamed from: c */
    public boolean f68759c;

    /* JADX INFO: renamed from: com.umeng.umzid.ZIDManager$a */
    public class RunnableC12043a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f68760a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ IZIDCompletionCallback f68761b;

        public RunnableC12043a(Context context, IZIDCompletionCallback iZIDCompletionCallback) {
            this.f68760a = context;
            this.f68761b = iZIDCompletionCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM66067a = ZIDManager.m66067a(ZIDManager.this, this.f68760a);
            boolean zIsEmpty = TextUtils.isEmpty(strM66067a);
            IZIDCompletionCallback iZIDCompletionCallback = this.f68761b;
            if (zIsEmpty) {
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onFailure("1002", "获取zid失败");
                }
            } else if (iZIDCompletionCallback != null) {
                iZIDCompletionCallback.onSuccess(strM66067a);
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.umzid.ZIDManager$b */
    public class RunnableC12044b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f68763a;

        public RunnableC12044b(Context context) {
            this.f68763a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ZIDManager.this.m66070b(this.f68763a);
        }
    }

    /* JADX INFO: renamed from: com.umeng.umzid.ZIDManager$c */
    public class RunnableC12045c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f68765a;

        public RunnableC12045c(Context context) {
            this.f68765a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ZIDManager.m66067a(ZIDManager.this, this.f68765a);
        }
    }

    public static void configureDomain(Context context, String str) {
        SharedPreferences sharedPreferencesM66071a;
        SharedPreferences.Editor editorEdit;
        String strM66080b = C12049d.m66080b(str);
        if (context == null || strM66080b == null || TextUtils.isEmpty(strM66080b) || (sharedPreferencesM66071a = C12046a.m66071a(context)) == null || (editorEdit = sharedPreferencesM66071a.edit()) == null) {
            return;
        }
        editorEdit.putString("inputDomain", strM66080b).commit();
    }

    public static synchronized ZIDManager getInstance() {
        try {
            if (f68756d == null) {
                f68756d = new ZIDManager();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f68756d;
    }

    public static String getSDKVersion() {
        return "1.8.6";
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0042 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #9 {all -> 0x004f, blocks: (B:9:0x0038, B:10:0x003c, B:12:0x0042), top: B:105:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX INFO: renamed from: a */
    public final JSONObject m66068a(Context context, JSONObject jSONObject) throws JSONException {
        Locale locale;
        Calendar calendar;
        int rawOffset;
        Object obj;
        String string;
        Object obj2;
        Object objValueOf;
        Object country;
        SharedPreferences sharedPreferencesM66071a;
        Object obj3 = "";
        jSONObject.putOpt("z_v", Spy.getVersion());
        jSONObject.putOpt("a_id", C12049d.m66076a(context));
        jSONObject.putOpt("os_v", Build.VERSION.RELEASE);
        Object string2 = null;
        if (context == null) {
            rawOffset = 8;
        } else {
            try {
                Configuration configuration = new Configuration();
                configuration.setToDefaults();
                Settings.System.getConfiguration(context.getContentResolver(), configuration);
                locale = configuration.locale;
            } catch (Throwable unused) {
                locale = null;
            }
            if (locale == null) {
                try {
                    locale = Locale.getDefault();
                    calendar = Calendar.getInstance(locale);
                    if (calendar != null) {
                        rawOffset = calendar.getTimeZone().getRawOffset() / TimeConstants.HOUR;
                    } else {
                        rawOffset = 8;
                    }
                } catch (Throwable unused2) {
                }
            } else {
                calendar = Calendar.getInstance(locale);
                if (calendar != null) {
                    rawOffset = calendar.getTimeZone().getRawOffset() / TimeConstants.HOUR;
                } else {
                    rawOffset = 8;
                }
            }
        }
        jSONObject.putOpt("tz", Integer.valueOf(rawOffset));
        jSONObject.putOpt("m", Build.MODEL);
        try {
            String str = DeviceConfig.UNKNOW;
            Method declaredMethod = DeviceConfig.class.getDeclaredMethod("getImeiNew", Context.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(DeviceConfig.class, context);
                if (objInvoke == null || !(objInvoke instanceof String)) {
                    obj = "";
                } else {
                    obj = (String) objInvoke;
                }
            } else {
                obj = "";
            }
        } catch (Throwable unused3) {
        }
        jSONObject.putOpt("im", obj);
        try {
            Method declaredMethod2 = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod2.setAccessible(true);
            string = declaredMethod2.invoke(null, "net.hostname").toString();
            if (string != null) {
                try {
                    if (!string.equalsIgnoreCase("")) {
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            messageDigest.update(string.getBytes());
                            byte[] bArrDigest = messageDigest.digest();
                            StringBuffer stringBuffer = new StringBuffer();
                            for (byte b10 : bArrDigest) {
                                stringBuffer.append(Integer.toHexString(b10 & 255));
                            }
                            string = stringBuffer.toString();
                        } catch (Throwable unused4) {
                            string = "";
                        }
                    }
                } catch (Exception unused5) {
                }
            }
        } catch (Exception unused6) {
            string = null;
        }
        jSONObject.putOpt("hn", string);
        jSONObject.putOpt("s_v", "1.8.6");
        jSONObject.putOpt("pkg", context == null ? null : context.getPackageName());
        jSONObject.putOpt("s_t", AnalyticsConstants.SDK_TYPE);
        SharedPreferences sharedPreferencesM66071a2 = C12046a.m66071a(context);
        jSONObject.putOpt("uid", sharedPreferencesM66071a2 != null ? sharedPreferencesM66071a2.getString("uuid", "") : "");
        jSONObject.putOpt("s_id", "umeng");
        try {
            obj2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e10) {
            e10.printStackTrace();
            obj2 = null;
        }
        jSONObject.putOpt("a_v", obj2);
        try {
            objValueOf = String.valueOf(context.getPackageManager().getApplicationLabel(context.getApplicationInfo()));
        } catch (Exception e11) {
            e11.printStackTrace();
            objValueOf = null;
        }
        jSONObject.putOpt("a_n", objValueOf);
        try {
            country = context.getResources().getConfiguration().locale.getCountry();
        } catch (Exception e12) {
            e12.printStackTrace();
            country = null;
        }
        jSONObject.putOpt(C11807bt.f67028aL, country);
        if (context != null && (sharedPreferencesM66071a = C12046a.m66071a(context)) != null) {
            string2 = sharedPreferencesM66071a.getString("appkey", null);
        }
        jSONObject.putOpt("ak", string2);
        try {
            String str2 = DeviceConfig.UNKNOW;
            Method declaredMethod3 = DeviceConfig.class.getDeclaredMethod("getIdfa", Context.class);
            if (declaredMethod3 != null) {
                declaredMethod3.setAccessible(true);
                Object objInvoke2 = declaredMethod3.invoke(DeviceConfig.class, context);
                if (objInvoke2 != null && (objInvoke2 instanceof String)) {
                    obj3 = (String) objInvoke2;
                }
            }
        } catch (Throwable unused7) {
        }
        jSONObject.putOpt("gd", obj3);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c6 A[Catch: all -> 0x015a, TRY_LEAVE, TryCatch #0 {all -> 0x015a, blocks: (B:14:0x0035, B:16:0x003b, B:18:0x0043, B:20:0x0053, B:22:0x0059, B:24:0x0065, B:26:0x006b, B:28:0x007b, B:30:0x0081, B:32:0x008d, B:34:0x0093, B:37:0x00b6, B:39:0x00bc, B:40:0x00c0, B:42:0x00c6, B:57:0x00f6, B:58:0x00fb, B:62:0x0108, B:64:0x011a, B:66:0x0127, B:68:0x013a, B:69:0x013d, B:71:0x0147, B:72:0x014a, B:74:0x0154, B:75:0x0157, B:55:0x00f1), top: B:79:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6 A[Catch: all -> 0x015a, TryCatch #0 {all -> 0x015a, blocks: (B:14:0x0035, B:16:0x003b, B:18:0x0043, B:20:0x0053, B:22:0x0059, B:24:0x0065, B:26:0x006b, B:28:0x007b, B:30:0x0081, B:32:0x008d, B:34:0x0093, B:37:0x00b6, B:39:0x00bc, B:40:0x00c0, B:42:0x00c6, B:57:0x00f6, B:58:0x00fb, B:62:0x0108, B:64:0x011a, B:66:0x0127, B:68:0x013a, B:69:0x013d, B:71:0x0147, B:72:0x014a, B:74:0x0154, B:75:0x0157, B:55:0x00f1), top: B:79:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0106  */
    /* JADX WARN: Code duplicated, block: B:64:0x011a A[Catch: all -> 0x015a, TryCatch #0 {all -> 0x015a, blocks: (B:14:0x0035, B:16:0x003b, B:18:0x0043, B:20:0x0053, B:22:0x0059, B:24:0x0065, B:26:0x006b, B:28:0x007b, B:30:0x0081, B:32:0x008d, B:34:0x0093, B:37:0x00b6, B:39:0x00bc, B:40:0x00c0, B:42:0x00c6, B:57:0x00f6, B:58:0x00fb, B:62:0x0108, B:64:0x011a, B:66:0x0127, B:68:0x013a, B:69:0x013d, B:71:0x0147, B:72:0x014a, B:74:0x0154, B:75:0x0157, B:55:0x00f1), top: B:79:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0127 A[Catch: all -> 0x015a, TryCatch #0 {all -> 0x015a, blocks: (B:14:0x0035, B:16:0x003b, B:18:0x0043, B:20:0x0053, B:22:0x0059, B:24:0x0065, B:26:0x006b, B:28:0x007b, B:30:0x0081, B:32:0x008d, B:34:0x0093, B:37:0x00b6, B:39:0x00bc, B:40:0x00c0, B:42:0x00c6, B:57:0x00f6, B:58:0x00fb, B:62:0x0108, B:64:0x011a, B:66:0x0127, B:68:0x013a, B:69:0x013d, B:71:0x0147, B:72:0x014a, B:74:0x0154, B:75:0x0157, B:55:0x00f1), top: B:79:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013a A[Catch: all -> 0x015a, TryCatch #0 {all -> 0x015a, blocks: (B:14:0x0035, B:16:0x003b, B:18:0x0043, B:20:0x0053, B:22:0x0059, B:24:0x0065, B:26:0x006b, B:28:0x007b, B:30:0x0081, B:32:0x008d, B:34:0x0093, B:37:0x00b6, B:39:0x00bc, B:40:0x00c0, B:42:0x00c6, B:57:0x00f6, B:58:0x00fb, B:62:0x0108, B:64:0x011a, B:66:0x0127, B:68:0x013a, B:69:0x013d, B:71:0x0147, B:72:0x014a, B:74:0x0154, B:75:0x0157, B:55:0x00f1), top: B:79:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0147 A[Catch: all -> 0x015a, TryCatch #0 {all -> 0x015a, blocks: (B:14:0x0035, B:16:0x003b, B:18:0x0043, B:20:0x0053, B:22:0x0059, B:24:0x0065, B:26:0x006b, B:28:0x007b, B:30:0x0081, B:32:0x008d, B:34:0x0093, B:37:0x00b6, B:39:0x00bc, B:40:0x00c0, B:42:0x00c6, B:57:0x00f6, B:58:0x00fb, B:62:0x0108, B:64:0x011a, B:66:0x0127, B:68:0x013a, B:69:0x013d, B:71:0x0147, B:72:0x014a, B:74:0x0154, B:75:0x0157, B:55:0x00f1), top: B:79:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0154 A[Catch: all -> 0x015a, TryCatch #0 {all -> 0x015a, blocks: (B:14:0x0035, B:16:0x003b, B:18:0x0043, B:20:0x0053, B:22:0x0059, B:24:0x0065, B:26:0x006b, B:28:0x007b, B:30:0x0081, B:32:0x008d, B:34:0x0093, B:37:0x00b6, B:39:0x00bc, B:40:0x00c0, B:42:0x00c6, B:57:0x00f6, B:58:0x00fb, B:62:0x0108, B:64:0x011a, B:66:0x0127, B:68:0x013a, B:69:0x013d, B:71:0x0147, B:72:0x014a, B:74:0x0154, B:75:0x0157, B:55:0x00f1), top: B:79:0x0035 }] */
    /* JADX INFO: renamed from: b */
    public final String m66070b(Context context) {
        Object string;
        String id2;
        String string2;
        String strM66089f;
        String string3;
        String strM66087e;
        Throwable th2;
        JSONObject jSONObject;
        String strM66079b;
        String strM66072a;
        JSONObject jSONObject2;
        String strOptString;
        String strOptString2;
        SharedPreferences sharedPreferencesM66071a;
        SharedPreferences sharedPreferencesM66071a2;
        SharedPreferences sharedPreferencesM66071a3;
        String strOptString3 = null;
        try {
            if (new JSONObject(C12049d.m66082c(context)).optLong("ets") > System.currentTimeMillis()) {
                return null;
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        if (this.f68758b) {
            return null;
        }
        this.f68758b = true;
        JSONObject jSONObject3 = new JSONObject();
        String string4 = "";
        if (context != null) {
            try {
                SharedPreferences sharedPreferencesM66071a4 = C12046a.m66071a(context);
                if (sharedPreferencesM66071a4 != null) {
                    string = sharedPreferencesM66071a4.getString("zdata", null);
                } else {
                    string = "";
                }
                id2 = Spy.getID();
                jSONObject3.put("z", id2);
                jSONObject3.put("o_z", string);
                if (context != null || (sharedPreferencesM66071a3 = C12046a.m66071a(context)) == null) {
                    string2 = "";
                } else {
                    string2 = sharedPreferencesM66071a3.getString("oaid", "");
                    if (C12049d.m66084c(string2)) {
                        string2 = C12049d.m66077a(string2);
                    }
                }
                strM66089f = C12049d.m66089f(context);
                jSONObject3.put("o_o", string2);
                jSONObject3.put("o", strM66089f);
                if (context != null || (sharedPreferencesM66071a2 = C12046a.m66071a(context)) == null) {
                    string3 = "";
                } else {
                    string3 = sharedPreferencesM66071a2.getString("mac", "");
                    if (C12049d.m66084c(string3)) {
                        string3 = C12049d.m66077a(string3);
                    }
                }
                strM66087e = C12049d.m66087e(context);
                jSONObject3.put(C11807bt.f66990A, strM66087e);
                jSONObject3.put("o_mc", string3);
                m66068a(context, jSONObject3);
                jSONObject3.put("aaid", C12049d.m66085d(context));
                jSONObject3.put("uabc", C12049d.m66082c(context));
                if (context != null && (sharedPreferencesM66071a = C12046a.m66071a(context)) != null) {
                    string4 = sharedPreferencesM66071a.getString("resetToken", "");
                }
                if (!TextUtils.isEmpty(string4)) {
                    jSONObject3.put("rt", string4);
                }
                try {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("vpn_pxy", C12049d.m66093i(context));
                        jSONObject.put("wifi_pxy", C12049d.m66094j(context));
                        jSONObject.put("double", C12049d.m66091g(context));
                    } catch (Throwable th3) {
                        th2 = th3;
                        th2.printStackTrace();
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONObject3.put("anti", jSONObject);
                }
                strM66079b = C12049d.m66079b(context);
                if (strM66079b.length() <= 0) {
                    strM66079b = "https://utoken.umeng.com";
                }
                strM66072a = C12046a.m66072a(strM66079b.concat("/anti/updateZdata"), jSONObject3.toString());
                if (!TextUtils.isEmpty(strM66072a)) {
                    jSONObject2 = new JSONObject(strM66072a);
                    if (jSONObject2.optBoolean("suc")) {
                        C12049d.m66090f(context, id2);
                        C12049d.m66078a(context, strM66087e);
                        C12049d.m66081b(context, strM66089f);
                        strOptString3 = jSONObject2.optString("aaid");
                        if (!TextUtils.isEmpty(strOptString3)) {
                            C12049d.m66088e(context, strOptString3);
                        }
                        strOptString = jSONObject2.optString("uabc");
                        if (!TextUtils.isEmpty(strOptString)) {
                            C12049d.m66086d(context, strOptString);
                        }
                        strOptString2 = jSONObject2.optString("resetToken");
                        if (!TextUtils.isEmpty(strOptString2)) {
                            C12049d.m66083c(context, strOptString2);
                        }
                    }
                }
                m66069a(context);
            } catch (Throwable unused) {
            }
        } else {
            string = "";
            id2 = Spy.getID();
            jSONObject3.put("z", id2);
            jSONObject3.put("o_z", string);
            if (context != null) {
                string2 = "";
            } else {
                string2 = "";
            }
            strM66089f = C12049d.m66089f(context);
            jSONObject3.put("o_o", string2);
            jSONObject3.put("o", strM66089f);
            if (context != null) {
                string3 = "";
            } else {
                string3 = "";
            }
            strM66087e = C12049d.m66087e(context);
            jSONObject3.put(C11807bt.f66990A, strM66087e);
            jSONObject3.put("o_mc", string3);
            m66068a(context, jSONObject3);
            jSONObject3.put("aaid", C12049d.m66085d(context));
            jSONObject3.put("uabc", C12049d.m66082c(context));
            if (context != null) {
                string4 = sharedPreferencesM66071a.getString("resetToken", "");
            }
            if (!TextUtils.isEmpty(string4)) {
                jSONObject3.put("rt", string4);
            }
            jSONObject = new JSONObject();
            jSONObject.put("vpn_pxy", C12049d.m66093i(context));
            jSONObject.put("wifi_pxy", C12049d.m66094j(context));
            jSONObject.put("double", C12049d.m66091g(context));
            if (jSONObject != null) {
                jSONObject3.put("anti", jSONObject);
            }
            strM66079b = C12049d.m66079b(context);
            if (strM66079b.length() <= 0) {
                strM66079b = "https://utoken.umeng.com";
            }
            strM66072a = C12046a.m66072a(strM66079b.concat("/anti/updateZdata"), jSONObject3.toString());
            if (!TextUtils.isEmpty(strM66072a)) {
                jSONObject2 = new JSONObject(strM66072a);
                if (jSONObject2.optBoolean("suc")) {
                    C12049d.m66090f(context, id2);
                    C12049d.m66078a(context, strM66087e);
                    C12049d.m66081b(context, strM66089f);
                    strOptString3 = jSONObject2.optString("aaid");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        C12049d.m66088e(context, strOptString3);
                    }
                    strOptString = jSONObject2.optString("uabc");
                    if (!TextUtils.isEmpty(strOptString)) {
                        C12049d.m66086d(context, strOptString);
                    }
                    strOptString2 = jSONObject2.optString("resetToken");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        C12049d.m66083c(context, strOptString2);
                    }
                }
            }
            m66069a(context);
        }
        this.f68758b = false;
        return strOptString3;
    }

    public synchronized String getZID(Context context) {
        if (context == null) {
            return "";
        }
        Context applicationContext = context.getApplicationContext();
        String strM66085d = C12049d.m66085d(applicationContext);
        if (!TextUtils.isEmpty(strM66085d)) {
            return strM66085d;
        }
        C12048c.m66075a(new RunnableC12045c(applicationContext));
        return "";
    }

    public synchronized void init(Context context, String str, IZIDCompletionCallback iZIDCompletionCallback) {
        SharedPreferences sharedPreferencesM66071a;
        SharedPreferences.Editor editorEdit;
        boolean zM66092h = C12049d.m66092h(context);
        this.f68759c = zM66092h;
        if (zM66092h) {
            if (context == null) {
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onFailure("1001", "传入参数Context为null");
                }
                return;
            }
            if (TextUtils.isEmpty(str)) {
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onFailure("1003", "传入参数appkey为空");
                }
                return;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null && str != null && !TextUtils.isEmpty(str) && (sharedPreferencesM66071a = C12046a.m66071a(applicationContext)) != null && (editorEdit = sharedPreferencesM66071a.edit()) != null) {
                editorEdit.putString("appkey", str).commit();
            }
            String strM66085d = C12049d.m66085d(applicationContext);
            if (strM66085d == null || TextUtils.isEmpty(strM66085d)) {
                C12048c.m66075a(new RunnableC12043a(applicationContext, iZIDCompletionCallback));
            } else {
                C12048c.m66075a(new RunnableC12044b(applicationContext));
                if (iZIDCompletionCallback != null) {
                    iZIDCompletionCallback.onSuccess(strM66085d);
                }
            }
            SharedPreferences sharedPreferencesM66071a2 = C12046a.m66071a(context);
            if (TextUtils.isEmpty(sharedPreferencesM66071a2 != null ? sharedPreferencesM66071a2.getString("uuid", "") : "")) {
                String string = "";
                SharedPreferences sharedPreferencesM66071a3 = C12046a.m66071a(context);
                try {
                    string = UUID.randomUUID().toString();
                } catch (Throwable unused) {
                }
                if (sharedPreferencesM66071a3 != null) {
                    sharedPreferencesM66071a3.edit().putString("uuid", string).commit();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m66067a(ZIDManager zIDManager, Context context) {
        Throwable th2;
        JSONObject jSONObject;
        String strOptString = null;
        if (zIDManager.f68757a) {
            return null;
        }
        zIDManager.f68757a = true;
        JSONObject jSONObject2 = new JSONObject();
        try {
            String id2 = Spy.getID();
            jSONObject2.put("z", id2);
            String strM66087e = C12049d.m66087e(context);
            jSONObject2.put(C11807bt.f66990A, strM66087e);
            String strM66089f = C12049d.m66089f(context);
            jSONObject2.put("o", strM66089f);
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("vpn_pxy", C12049d.m66093i(context));
                    jSONObject.put("wifi_pxy", C12049d.m66094j(context));
                    jSONObject.put("double", C12049d.m66091g(context));
                } catch (Throwable th3) {
                    th2 = th3;
                    th2.printStackTrace();
                }
            } catch (Throwable th4) {
                th2 = th4;
                jSONObject = null;
            }
            if (jSONObject != null) {
                jSONObject2.put("anti", jSONObject);
            }
            zIDManager.m66068a(context, jSONObject2);
            String strM66079b = C12049d.m66079b(context);
            if (strM66079b.length() <= 0) {
                strM66079b = "https://utoken.umeng.com";
            }
            String strM66072a = C12046a.m66072a(strM66079b.concat("/anti/postZdata"), jSONObject2.toString());
            if (!TextUtils.isEmpty(strM66072a)) {
                JSONObject jSONObject3 = new JSONObject(strM66072a);
                if (jSONObject3.optBoolean("suc")) {
                    C12049d.m66090f(context, id2);
                    C12049d.m66078a(context, strM66087e);
                    C12049d.m66081b(context, strM66089f);
                    strOptString = jSONObject3.optString("aaid");
                    if (!TextUtils.isEmpty(strOptString)) {
                        C12049d.m66088e(context, strOptString);
                    }
                    String strOptString2 = jSONObject3.optString("uabc");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        C12049d.m66086d(context, strOptString2);
                    }
                    String strOptString3 = jSONObject3.optString("resetToken");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        C12049d.m66083c(context, strOptString3);
                    }
                }
            }
            zIDManager.m66069a(context);
        } catch (Throwable th5) {
            try {
                th5.printStackTrace();
            } finally {
                zIDManager.f68757a = false;
            }
        }
        return strOptString;
    }

    /* JADX INFO: renamed from: a */
    public final void m66069a(Context context) {
        Object objInvoke;
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName("com.uyumao.sdk.UYMManager");
            Method declaredMethod2 = cls.getDeclaredMethod("getInstance", null);
            if (declaredMethod2 == null || (objInvoke = declaredMethod2.invoke(cls, null)) == null || (declaredMethod = cls.getDeclaredMethod("init", Context.class)) == null) {
                return;
            }
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(objInvoke, context);
        } catch (Exception unused) {
        }
    }
}
