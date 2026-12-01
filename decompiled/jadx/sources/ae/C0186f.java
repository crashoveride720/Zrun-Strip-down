package ae;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import be.AbstractC1586a;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.common.C8648d;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.o60;
import com.google.android.gms.internal.ads.tm3;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p515od.C16753f;
import p559pd.AbstractC17453c;
import p559pd.C17452b;
import p641te.C18881c;
import p680vd.C19327a0;

/* JADX INFO: renamed from: ae.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C0186f {

    /* JADX INFO: renamed from: b */
    public static final Handler f763b = new tm3(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public static final String f764c = AdView.class.getName();

    /* JADX INFO: renamed from: d */
    public static final String f765d = AbstractC1586a.class.getName();

    /* JADX INFO: renamed from: e */
    public static final String f766e = C17452b.class.getName();

    /* JADX INFO: renamed from: f */
    public static final String f767f = AbstractC17453c.class.getName();

    /* JADX INFO: renamed from: g */
    public static final String f768g = C16753f.class.getName();

    /* JADX INFO: renamed from: a */
    public float f769a = -1.0f;

    /* JADX INFO: renamed from: A */
    public static final int m846A(DisplayMetrics displayMetrics, int i10) {
        return (int) TypedValue.applyDimension(1, i10, displayMetrics);
    }

    /* JADX INFO: renamed from: B */
    public static final String m847B(StackTraceElement[] stackTraceElementArr, String str) {
        String className;
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (i11 >= stackTraceElementArr.length) {
                className = null;
                break;
            }
            StackTraceElement stackTraceElement = stackTraceElementArr[i10];
            String className2 = stackTraceElement.getClassName();
            if ("loadAd".equalsIgnoreCase(stackTraceElement.getMethodName()) && (f764c.equalsIgnoreCase(className2) || f765d.equalsIgnoreCase(className2) || f766e.equalsIgnoreCase(className2) || f767f.equalsIgnoreCase(className2) || f768g.equalsIgnoreCase(className2))) {
                className = stackTraceElementArr[i11].getClassName();
                break;
            }
            i10 = i11;
        }
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
            StringBuilder sb2 = new StringBuilder();
            if (stringTokenizer.hasMoreElements()) {
                sb2.append(stringTokenizer.nextToken());
                for (int i12 = 2; i12 > 0 && stringTokenizer.hasMoreElements(); i12--) {
                    sb2.append(".");
                    sb2.append(stringTokenizer.nextToken());
                }
                str = sb2.toString();
            }
            if (className != null && !className.contains(str)) {
                return className;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m848C() {
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f44003ld)).booleanValue();
        if (Build.VERSION.SDK_INT < 31) {
            return Build.DEVICE.startsWith("generic");
        }
        String str = Build.FINGERPRINT;
        if (str.contains("generic") || str.contains("emulator")) {
            return true;
        }
        return zBooleanValue && Build.HARDWARE.contains("ranchu");
    }

    /* JADX INFO: renamed from: D */
    public static final boolean m849D(Context context, int i10) {
        return C8648d.m45663f().mo45649h(context, i10) == 0;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m850a(Context context) {
        int iMo45649h = C8648d.m45663f().mo45649h(context, 12451000);
        return iMo45649h == 0 || iMo45649h == 2;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m851b() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: c */
    public static final int m852c(DisplayMetrics displayMetrics, int i10) {
        return Math.round(i10 / displayMetrics.density);
    }

    /* JADX INFO: renamed from: d */
    public static final void m853d(Context context, String str, String str2, Bundle bundle, boolean z10, InterfaceC0185e interfaceC0185e) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        bundle.putString(C11807bt.f67116x, Build.VERSION.RELEASE);
        bundle.putString("api", String.valueOf(Build.VERSION.SDK_INT));
        bundle.putString(TtsStatsUploadBag.KEY_APP_ID, applicationContext.getPackageName());
        if (str == null) {
            int iM45664a = C8648d.m45663f().m45664a(context);
            StringBuilder sb2 = new StringBuilder(String.valueOf(iM45664a).length() + 10);
            sb2.append(iM45664a);
            sb2.append(".263305000");
            str = sb2.toString();
        }
        bundle.putString("js", str);
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS).path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("id", "gmob-apps");
        for (String str3 : bundle.keySet()) {
            builderAppendQueryParameter.appendQueryParameter(str3, bundle.getString(str3));
        }
        interfaceC0185e.mo845h(builderAppendQueryParameter.toString());
    }

    /* JADX INFO: renamed from: e */
    public static final int m854e(Context context, int i10) {
        return m846A(context.getResources().getDisplayMetrics(), i10);
    }

    /* JADX INFO: renamed from: f */
    public static final String m855f(Context context) {
        b40.m46816a(context);
        ContentResolver contentResolver = context.getContentResolver();
        String string = contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id");
        if (string == null || m848C()) {
            string = "emulator";
        }
        return m856g(string, "MD5");
    }

    /* JADX INFO: renamed from: g */
    public static String m856g(String str, String str2) {
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str2);
                messageDigest.update(str.getBytes());
                return String.format(Locale.US, "%032X", new BigInteger(1, messageDigest.digest()));
            } catch (ArithmeticException unused) {
                return null;
            } catch (NoSuchAlgorithmException unused2) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final void m857k(ViewGroup viewGroup, zzr zzrVar, String str, int i10, int i11) {
        if (viewGroup.getChildCount() != 0) {
            return;
        }
        Context context = viewGroup.getContext();
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setText(str);
        textView.setTextColor(i10);
        textView.setBackgroundColor(i11);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(i10);
        int iM854e = m854e(context, 3);
        int i12 = zzrVar.zzf;
        int i13 = zzrVar.zzc;
        frameLayout.addView(textView, new FrameLayout.LayoutParams(i12 - iM854e, i13 - iM854e, 17));
        viewGroup.addView(frameLayout, i12, i13);
    }

    /* JADX INFO: renamed from: o */
    public static Object m858o(Map map, Object obj, Object obj2) {
        return map.containsKey(obj) ? map.get(obj) : obj2;
    }

    /* JADX INFO: renamed from: p */
    public static ActivityManager.MemoryInfo m859p(Context context) {
        ActivityManager activityManager;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        try {
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo;
        } catch (NullPointerException unused) {
            C0195o.m907f("Error retrieving the memory information.");
            return memoryInfo;
        }
    }

    /* JADX INFO: renamed from: q */
    public static String m860q(Context context) {
        if (context == null) {
            return null;
        }
        try {
            Bundle bundle = C18881c.m91789a(context).m91784c(context.getPackageName(), 128).metaData;
            if (bundle != null && bundle.containsKey("com.google.unity.ads.UNITY_VERSION")) {
                return bundle.getString("com.google.unity.ads.UNITY_VERSION");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static String m861r(String str) {
        return m856g(str, "MD5");
    }

    /* JADX INFO: renamed from: s */
    public static String m862s(String str) {
        return m856g(str, "SHA-256");
    }

    /* JADX INFO: renamed from: u */
    public static String m863u() {
        UUID uuidRandomUUID = UUID.randomUUID();
        byte[] byteArray = BigInteger.valueOf(uuidRandomUUID.getLeastSignificantBits()).toByteArray();
        byte[] byteArray2 = BigInteger.valueOf(uuidRandomUUID.getMostSignificantBits()).toByteArray();
        String string = new BigInteger(1, byteArray).toString();
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(byteArray);
                messageDigest.update(byteArray2);
                byte[] bArr = new byte[8];
                System.arraycopy(messageDigest.digest(), 0, bArr, 0, 8);
                string = new BigInteger(1, bArr).toString();
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m864z(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith((String) o60.f53693d.m53280e());
    }

    /* JADX INFO: renamed from: h */
    public final JSONArray m865h(Collection collection) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m866i(jSONArray, it.next());
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: i */
    public final void m866i(JSONArray jSONArray, Object obj) throws JSONException {
        if (obj instanceof Bundle) {
            jSONArray.put(m874x((Bundle) obj));
            return;
        }
        if (obj instanceof Map) {
            jSONArray.put(m872v((Map) obj));
            return;
        }
        if (obj instanceof Collection) {
            jSONArray.put(m865h((Collection) obj));
        } else if (obj instanceof Object[]) {
            jSONArray.put(m875y((Object[]) obj));
        } else {
            jSONArray.put(obj);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m867j(JSONObject jSONObject, String str, Object obj) throws JSONException {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44151u)).booleanValue()) {
            str = String.valueOf(str);
        }
        if (obj instanceof Bundle) {
            jSONObject.put(str, m874x((Bundle) obj));
            return;
        }
        if (obj instanceof Map) {
            jSONObject.put(str, m872v((Map) obj));
            return;
        }
        if (obj instanceof Collection) {
            jSONObject.put(String.valueOf(str), m865h((Collection) obj));
            return;
        }
        if (obj instanceof Object[]) {
            jSONObject.put(str, m865h(Arrays.asList((Object[]) obj)));
            return;
        }
        int i10 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            Integer[] numArr = new Integer[length];
            while (i10 < length) {
                numArr[i10] = Integer.valueOf(iArr[i10]);
                i10++;
            }
            jSONObject.put(str, m875y(numArr));
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length2 = dArr.length;
            Double[] dArr2 = new Double[length2];
            while (i10 < length2) {
                dArr2[i10] = Double.valueOf(dArr[i10]);
                i10++;
            }
            jSONObject.put(str, m875y(dArr2));
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length3 = jArr.length;
            Long[] lArr = new Long[length3];
            while (i10 < length3) {
                lArr[i10] = Long.valueOf(jArr[i10]);
                i10++;
            }
            jSONObject.put(str, m875y(lArr));
            return;
        }
        if (!(obj instanceof boolean[])) {
            jSONObject.put(str, obj);
            return;
        }
        boolean[] zArr = (boolean[]) obj;
        int length4 = zArr.length;
        Boolean[] boolArr = new Boolean[length4];
        while (i10 < length4) {
            boolArr[i10] = Boolean.valueOf(zArr[i10]);
            i10++;
        }
        jSONObject.put(str, m875y(boolArr));
    }

    /* JADX INFO: renamed from: l */
    public final int m868l(Context context, int i10) {
        if (this.f769a < LlmConfig.TEMPERATURE_MIN) {
            synchronized (this) {
                try {
                    if (this.f769a < LlmConfig.TEMPERATURE_MIN) {
                        WindowManager windowManager = (WindowManager) context.getSystemService("window");
                        if (windowManager == null) {
                            return 0;
                        }
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        defaultDisplay.getMetrics(displayMetrics);
                        this.f769a = displayMetrics.density;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Math.round(i10 / this.f769a);
    }

    /* JADX INFO: renamed from: m */
    public final void m869m(ViewGroup viewGroup, zzr zzrVar, String str, String str2) {
        if (str2 != null) {
            C0195o.m907f(str2);
        }
        m857k(viewGroup, zzrVar, str, -65536, -16777216);
    }

    /* JADX INFO: renamed from: n */
    public final void m870n(ViewGroup viewGroup, zzr zzrVar, String str) {
        m857k(viewGroup, zzrVar, "Ads by Google", -16777216, -1);
    }

    /* JADX INFO: renamed from: t */
    public final void m871t(final Context context, String str, String str2, Bundle bundle, boolean z10) {
        m853d(context, str, "gmob-apps", bundle, true, new InterfaceC0185e() { // from class: ae.d
            @Override // ae.InterfaceC0185e
            /* JADX INFO: renamed from: h */
            public final /* synthetic */ EnumC0200t mo845h(String str3) {
                new C0183c(this.f761a, context, str3).start();
                return EnumC0200t.SUCCESS;
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public final JSONObject m872v(Map map) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                m867j(jSONObject, str, map.get(str));
            }
            return jSONObject;
        } catch (ClassCastException e10) {
            throw new JSONException("Could not convert map to JSON: ".concat(String.valueOf(e10.getMessage())));
        }
    }

    /* JADX INFO: renamed from: w */
    public final JSONObject m873w(Bundle bundle, JSONObject jSONObject) {
        if (bundle != null) {
            try {
                return m874x(bundle);
            } catch (JSONException e10) {
                C0195o.m905d("Error converting Bundle to JSON", e10);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: x */
    public final JSONObject m874x(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            m867j(jSONObject, str, bundle.get(str));
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: y */
    public final JSONArray m875y(Object[] objArr) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : objArr) {
            m866i(jSONArray, obj);
        }
        return jSONArray;
    }
}
