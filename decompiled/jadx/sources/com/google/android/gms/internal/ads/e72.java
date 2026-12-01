package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.PatternSyntaxException;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class e72 {

    /* JADX INFO: renamed from: a */
    public final Context f46805a;

    /* JADX INFO: renamed from: b */
    public final VersionInfoParcel f46806b;

    /* JADX INFO: renamed from: c */
    public final Executor f46807c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference f46808d = new AtomicReference("");

    public e72(Context context, VersionInfoParcel versionInfoParcel, Executor executor) {
        this.f46805a = context;
        this.f46806b = versionInfoParcel;
        this.f46807c = executor;
    }

    /* JADX INFO: renamed from: d */
    public static final String m48584d(String str) throws IllegalArgumentException {
        String str2 = new String(Base64.decode((String) C19327a0.m93451c().m58502d(b40.f44150tg), 10), StandardCharsets.UTF_8);
        String str3 = new String(Base64.decode(str, 0));
        tm3 tm3Var = C21148d2.f102776l;
        char[] charArray = str3.toCharArray();
        for (int i10 = 0; i10 < charArray.length; i10++) {
            charArray[i10] = (char) (charArray[i10] ^ str2.charAt(i10 % str2.length()));
        }
        return new String(charArray);
    }

    /* JADX INFO: renamed from: a */
    public final String m48585a() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44078pg)).booleanValue()) {
            if (!((String) C19327a0.m93451c().m58502d(b40.f44114rg)).isEmpty()) {
                if (!((String) C19327a0.m93451c().m58502d(b40.f44132sg)).isEmpty()) {
                    if (!((String) C19327a0.m93451c().m58502d(b40.f44150tg)).isEmpty()) {
                        String str = (String) this.f46808d.get();
                        if (!str.isEmpty()) {
                            return str;
                        }
                        this.f46807c.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.d72
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f45766a.m48586b();
                            }
                        });
                        return null;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m48586b() {
        AtomicReference atomicReference = this.f46808d;
        synchronized (atomicReference) {
            try {
                if (((String) atomicReference.get()).isEmpty()) {
                    atomicReference.set(m48587c());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m48587c() {
        String name;
        VersionInfoParcel versionInfoParcel = this.f46806b;
        String strM48584d = null;
        if (versionInfoParcel.isClientJar) {
            name = ew0.class.getName();
        } else {
            try {
                name = (String) new JSONObject(m48584d((String) C19327a0.m93451c().m58502d(b40.f44114rg))).get(Integer.toString(versionInfoParcel.clientJarVersion));
            } catch (ClassCastException | IllegalArgumentException | NullPointerException | JSONException e10) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44096qg)).booleanValue()) {
                    C19070s.m92446l().m57511l(e10, "SdkIE");
                }
                name = null;
            }
        }
        if (TextUtils.isEmpty(name)) {
            return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        }
        try {
            strM48584d = m48584d((String) C19327a0.m93451c().m58502d(b40.f44132sg));
        } catch (IllegalArgumentException e11) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44096qg)).booleanValue()) {
                C19070s.m92446l().m57511l(e11, "SdkIE");
            }
        }
        if (TextUtils.isEmpty(strM48584d)) {
            return "3";
        }
        try {
            for (Method method : this.f46805a.getClassLoader().loadClass(name).getDeclaredMethods()) {
                if (method.getName().matches(strM48584d)) {
                    return "1";
                }
            }
            return "0";
        } catch (ClassNotFoundException unused) {
            return "4";
        } catch (NoClassDefFoundError unused2) {
            return "6";
        } catch (SecurityException unused3) {
            return "7";
        } catch (PatternSyntaxException unused4) {
            return "5";
        }
    }
}
