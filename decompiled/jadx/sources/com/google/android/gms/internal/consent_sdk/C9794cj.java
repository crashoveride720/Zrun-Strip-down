package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import android.util.JsonReader;
import android.util.JsonWriter;
import android.util.Log;
import android.webkit.WebSettings;
import com.baidu.p055ar.constants.HttpConstants;
import com.umeng.analytics.pro.C11807bt;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.concurrent.Executor;
import p394ig.C14618a;
import p394ig.C14621d;
import p394ig.InterfaceC14620c;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.cj */
/* JADX INFO: loaded from: classes4.dex */
public final class C9794cj {

    /* JADX INFO: renamed from: a */
    public final Application f61688a;

    /* JADX INFO: renamed from: b */
    public final Handler f61689b;

    /* JADX INFO: renamed from: c */
    public final Executor f61690c;

    /* JADX INFO: renamed from: d */
    public final C10077r f61691d;

    /* JADX INFO: renamed from: e */
    public final C9998n0 f61692e;

    /* JADX INFO: renamed from: f */
    public final C9871gc f61693f;

    /* JADX INFO: renamed from: g */
    public final C9857fj f61694g;

    /* JADX INFO: renamed from: h */
    public final C10240z2 f61695h;

    /* JADX INFO: renamed from: i */
    public final C10039p1 f61696i;

    public C9794cj(Application application, C9816e c9816e, Handler handler, Executor executor, C10077r c10077r, C9998n0 c9998n0, C9871gc c9871gc, C9857fj c9857fj, C10240z2 c10240z2, C10039p1 c10039p1) {
        this.f61688a = application;
        this.f61689b = handler;
        this.f61690c = executor;
        this.f61691d = c10077r;
        this.f61692e = c9998n0;
        this.f61693f = c9871gc;
        this.f61694g = c9857fj;
        this.f61695h = c10240z2;
        this.f61696i = c10039p1;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m58942a(final C9794cj c9794cj, Activity activity, C14621d c14621d, final InterfaceC14620c.b bVar, final InterfaceC14620c.a aVar) {
        try {
            C14618a c14618aM76136a = c14621d.m76136a();
            if (c14618aM76136a == null || !c14618aM76136a.m76133b()) {
                Log.i("UserMessagingPlatform", "Use new ConsentDebugSettings.Builder().addTestDeviceHashedId(\"" + C10079r1.m59309a(c9794cj.f61688a) + "\") to set this as a debug device.");
            }
            final C9774c c9774cM59038b = c9794cj.f61694g.m59038b(c9794cj.m58945d(c9794cj.f61693f.m59059c(activity, c14621d)));
            C10077r c10077r = c9794cj.f61691d;
            c10077r.m59304e(c9774cM59038b.f61669a);
            c10077r.m59306g(c9774cM59038b.f61670b);
            c9794cj.f61692e.m59211d(c9774cM59038b.f61671c);
            c9794cj.f61696i.m59239g(null);
            c9794cj.f61695h.m59490a().execute(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.aj
                @Override // java.lang.Runnable
                public final void run() {
                    C9794cj.m58943b(this.f61640a, bVar, c9774cM59038b);
                }
            });
        } catch (C9759b5 e10) {
            c9794cj.f61696i.m59239g("RequestConsentUpdate exception. Error: " + e10.getMessage() + ", cause: " + String.valueOf(e10.getCause()));
            c9794cj.f61689b.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.lg
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo71952a(e10.m58893a());
                }
            });
        } catch (RuntimeException e11) {
            c9794cj.f61696i.m59239g("RequestConsentUpdate RuntimeException. ".concat(String.valueOf(e11.getMessage())));
            final C9759b5 c9759b5 = new C9759b5(1, "Caught exception when trying to request consent info update: ".concat(String.valueOf(Log.getStackTraceString(e11))));
            c9794cj.f61689b.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.mh
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo71952a(c9759b5.m58893a());
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m58943b(C9794cj c9794cj, final InterfaceC14620c.b bVar, C9774c c9774c) {
        Objects.requireNonNull(bVar);
        c9794cj.f61689b.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.ni
            @Override // java.lang.Runnable
            public final void run() {
                bVar.mo71951a();
            }
        });
        if (c9774c.f61670b != InterfaceC14620c.c.NOT_REQUIRED) {
            c9794cj.f61692e.m59210c();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m58944c(final Activity activity, final C14621d c14621d, final InterfaceC14620c.b bVar, final InterfaceC14620c.a aVar) {
        this.f61690c.execute(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.bj
            @Override // java.lang.Runnable
            public final void run() {
                C9794cj.m58942a(this.f61664a, activity, c14621d, bVar, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final C9959l1 m58945d(C9919j1 c9919j1) throws C9759b5 {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://fundingchoicesmessages.google.com/a/consent").openConnection();
            httpURLConnection.setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent(this.f61688a));
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
            try {
                JsonWriter jsonWriter = new JsonWriter(outputStreamWriter);
                try {
                    jsonWriter.beginObject();
                    String str = c9919j1.f61856a;
                    if (str != null) {
                        jsonWriter.name("admob_app_id");
                        jsonWriter.value(str);
                    }
                    String str2 = c9919j1.f61857b;
                    if (str2 != null) {
                        jsonWriter.name("consent_syncing_id");
                        jsonWriter.value(str2);
                    }
                    C9839f1 c9839f1 = c9919j1.f61858c;
                    if (c9839f1 != null) {
                        jsonWriter.name("device_info");
                        jsonWriter.beginObject();
                        int i10 = c9839f1.f61754c;
                        if (i10 != 1) {
                            jsonWriter.name(HttpConstants.HTTP_OS_TYPE);
                            int i11 = i10 - 1;
                            if (i11 == 0) {
                                jsonWriter.value("UNKNOWN");
                            } else if (i11 == 1) {
                                jsonWriter.value("ANDROID");
                            }
                        }
                        String str3 = c9839f1.f61752a;
                        if (str3 != null) {
                            jsonWriter.name("model");
                            jsonWriter.value(str3);
                        }
                        Integer num = c9839f1.f61753b;
                        if (num != null) {
                            jsonWriter.name("android_api_level");
                            jsonWriter.value(num);
                        }
                        jsonWriter.endObject();
                    }
                    String str4 = c9919j1.f61859d;
                    if (str4 != null) {
                        jsonWriter.name("language_code");
                        jsonWriter.value(str4);
                    }
                    Boolean bool = c9919j1.f61860e;
                    if (bool != null) {
                        jsonWriter.name("tag_for_under_age_of_consent");
                        jsonWriter.value(bool.booleanValue());
                    }
                    Map map = c9919j1.f61861f;
                    if (!map.isEmpty()) {
                        jsonWriter.name("stored_infos_map");
                        jsonWriter.beginObject();
                        for (Map.Entry entry : map.entrySet()) {
                            jsonWriter.name((String) entry.getKey());
                            jsonWriter.value((String) entry.getValue());
                        }
                        jsonWriter.endObject();
                    }
                    C9880h1 c9880h1 = c9919j1.f61862g;
                    if (c9880h1 != null) {
                        jsonWriter.name("screen_info");
                        jsonWriter.beginObject();
                        Integer num2 = c9880h1.f61825a;
                        if (num2 != null) {
                            jsonWriter.name("width");
                            jsonWriter.value(num2);
                        }
                        Integer num3 = c9880h1.f61826b;
                        if (num3 != null) {
                            jsonWriter.name("height");
                            jsonWriter.value(num3);
                        }
                        Double d10 = c9880h1.f61827c;
                        if (d10 != null) {
                            jsonWriter.name("density");
                            jsonWriter.value(d10);
                        }
                        List<C9860g1> list = c9880h1.f61828d;
                        if (!list.isEmpty()) {
                            jsonWriter.name("screen_insets");
                            jsonWriter.beginArray();
                            for (C9860g1 c9860g1 : list) {
                                jsonWriter.beginObject();
                                Integer num4 = c9860g1.f61794a;
                                if (num4 != null) {
                                    jsonWriter.name("top");
                                    jsonWriter.value(num4);
                                }
                                Integer num5 = c9860g1.f61795b;
                                if (num5 != null) {
                                    jsonWriter.name("left");
                                    jsonWriter.value(num5);
                                }
                                Integer num6 = c9860g1.f61796c;
                                if (num6 != null) {
                                    jsonWriter.name("right");
                                    jsonWriter.value(num6);
                                }
                                Integer num7 = c9860g1.f61797d;
                                if (num7 != null) {
                                    jsonWriter.name("bottom");
                                    jsonWriter.value(num7);
                                }
                                jsonWriter.endObject();
                            }
                            jsonWriter.endArray();
                        }
                        jsonWriter.endObject();
                    }
                    C9797d1 c9797d1 = c9919j1.f61863h;
                    if (c9797d1 != null) {
                        jsonWriter.name("app_info");
                        jsonWriter.beginObject();
                        String str5 = c9797d1.f61703a;
                        if (str5 != null) {
                            jsonWriter.name(C11807bt.f67107o);
                            jsonWriter.value(str5);
                        }
                        String str6 = c9797d1.f61704b;
                        if (str6 != null) {
                            jsonWriter.name("publisher_display_name");
                            jsonWriter.value(str6);
                        }
                        String str7 = c9797d1.f61705c;
                        if (str7 != null) {
                            jsonWriter.name("version");
                            jsonWriter.value(str7);
                        }
                        jsonWriter.endObject();
                    }
                    C9900i1 c9900i1 = c9919j1.f61864i;
                    if (c9900i1 != null) {
                        jsonWriter.name("sdk_info");
                        jsonWriter.beginObject();
                        String str8 = c9900i1.f61849a;
                        if (str8 != null) {
                            jsonWriter.name("version");
                            jsonWriter.value(str8);
                        }
                        jsonWriter.endObject();
                    }
                    List list2 = c9919j1.f61865j;
                    if (!list2.isEmpty()) {
                        jsonWriter.name("debug_params");
                        jsonWriter.beginArray();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            switch ((EnumC9818e1) it.next()) {
                                case DEBUG_PARAM_UNKNOWN:
                                    jsonWriter.value("DEBUG_PARAM_UNKNOWN");
                                    break;
                                case ALWAYS_SHOW:
                                    jsonWriter.value("ALWAYS_SHOW");
                                    break;
                                case GEO_OVERRIDE_EEA:
                                    jsonWriter.value("GEO_OVERRIDE_EEA");
                                    break;
                                case GEO_OVERRIDE_REGULATED_US_STATE:
                                    jsonWriter.value("GEO_OVERRIDE_REGULATED_US_STATE");
                                    break;
                                case GEO_OVERRIDE_OTHER:
                                    jsonWriter.value("GEO_OVERRIDE_OTHER");
                                    break;
                                case GEO_OVERRIDE_NON_EEA:
                                    jsonWriter.value("GEO_OVERRIDE_NON_EEA");
                                    break;
                                case PREVIEWING_DEBUG_MESSAGES:
                                    jsonWriter.value("PREVIEWING_DEBUG_MESSAGES");
                                    break;
                                case GEO_OVERRIDE_USFL:
                                    jsonWriter.value("GEO_OVERRIDE_USFL");
                                    break;
                            }
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.endObject();
                    jsonWriter.close();
                    outputStreamWriter.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        throw new IOException("Http error code - " + responseCode + ".\n" + new Scanner(httpURLConnection.getErrorStream()).useDelimiter("\\A").next());
                    }
                    String headerField = httpURLConnection.getHeaderField("x-ump-using-header");
                    if (headerField != null) {
                        C9959l1 c9959l1M59180a = C9959l1.m59180a(new JsonReader(new StringReader(headerField)));
                        c9959l1M59180a.f61902a = new Scanner(httpURLConnection.getInputStream()).useDelimiter("\\A").next();
                        return c9959l1M59180a;
                    }
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                    try {
                        bufferedReader.readLine();
                        JsonReader jsonReader = new JsonReader(bufferedReader);
                        try {
                            C9959l1 c9959l1M59180a2 = C9959l1.m59180a(jsonReader);
                            jsonReader.close();
                            bufferedReader.close();
                            return c9959l1M59180a2;
                        } catch (Throwable th2) {
                            try {
                                jsonReader.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                } catch (Throwable th6) {
                    try {
                        jsonWriter.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                    throw th6;
                }
            } catch (Throwable th8) {
                try {
                    outputStreamWriter.close();
                } catch (Throwable th9) {
                    th8.addSuppressed(th9);
                }
                throw th8;
            }
        } catch (SocketTimeoutException e10) {
            throw new C9759b5(4, "The server timed out.", e10);
        } catch (IOException e11) {
            throw new C9759b5(2, "Error making request.", e11);
        }
    }
}
