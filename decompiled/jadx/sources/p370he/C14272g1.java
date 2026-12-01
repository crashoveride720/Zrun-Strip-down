package p370he;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.artillery.wechat.model.ResultKt;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.ads.internal.client.zzc;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.e22;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.l53;
import com.google.android.gms.internal.ads.mb3;
import com.google.android.gms.internal.ads.p22;
import com.google.android.gms.internal.ads.t53;
import com.umeng.ccg.C11902a;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p680vd.C19327a0;

/* JADX INFO: renamed from: he.g1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14272g1 {
    /* JADX INFO: renamed from: a */
    public static boolean m74996a(l53 l53Var) {
        return m75002g(l53Var.f51865a.f49108a) != 1;
    }

    /* JADX INFO: renamed from: b */
    public static String m74997b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "unspecified";
        }
        switch (str.hashCode()) {
            case 1743582862:
                return str.equals("requester_type_0") ? "0" : str;
            case 1743582863:
                return str.equals("requester_type_1") ? "1" : str;
            case 1743582864:
                return str.equals("requester_type_2") ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : str;
            case 1743582865:
                return str.equals("requester_type_3") ? "3" : str;
            case 1743582866:
                return str.equals("requester_type_4") ? "4" : str;
            case 1743582867:
                return str.equals("requester_type_5") ? "5" : str;
            case 1743582868:
                return str.equals("requester_type_6") ? "6" : str;
            case 1743582869:
                return str.equals("requester_type_7") ? "7" : str;
            case 1743582870:
                return str.equals("requester_type_8") ? ResultKt.QUERY_DEVICE_TYPE : str;
            default:
                return str;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m74998c(zzm zzmVar) {
        Bundle bundle;
        return (zzmVar == null || (bundle = zzmVar.zzc) == null) ? "unspecified" : bundle.getString("query_info_type");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d */
    public static mb3 m74999d(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle2 != null) {
            bundle = bundle2;
        }
        String string = bundle.getString("query_info_type");
        if (TextUtils.isEmpty(string)) {
            return mb3.SCAR_REQUEST_TYPE_UNSPECIFIED;
        }
        switch (string.hashCode()) {
            case 1743582862:
                if (string.equals("requester_type_0")) {
                    return mb3.SCAR_REQUEST_TYPE_ADMOB;
                }
                break;
            case 1743582863:
                if (string.equals("requester_type_1")) {
                    return mb3.SCAR_REQUEST_TYPE_INBOUND_MEDIATION;
                }
                break;
            case 1743582864:
                if (string.equals("requester_type_2")) {
                    return mb3.SCAR_REQUEST_TYPE_GBID;
                }
                break;
            case 1743582865:
                if (string.equals("requester_type_3")) {
                    return mb3.SCAR_REQUEST_TYPE_GOLDENEYE;
                }
                break;
            case 1743582866:
                if (string.equals("requester_type_4")) {
                    return mb3.SCAR_REQUEST_TYPE_YAVIN;
                }
                break;
            case 1743582867:
                if (string.equals("requester_type_5")) {
                    return mb3.SCAR_REQUEST_TYPE_UNITY;
                }
                break;
            case 1743582868:
                if (string.equals("requester_type_6")) {
                    return mb3.SCAR_REQUEST_TYPE_PAW;
                }
                break;
            case 1743582869:
                if (string.equals("requester_type_7")) {
                    return mb3.SCAR_REQUEST_TYPE_GUILDER;
                }
                break;
            case 1743582870:
                if (string.equals("requester_type_8")) {
                    return mb3.SCAR_REQUEST_TYPE_GAM_S2S;
                }
                break;
        }
        return mb3.SCAR_REQUEST_TYPE_UNSPECIFIED;
    }

    /* JADX INFO: renamed from: e */
    public static void m75000e(final p22 p22Var, e22 e22Var, final String str, final Pair... pairArr) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43909g8)).booleanValue()) {
            final e22 e22Var2 = null;
            kq0.f51517a.execute(new Runnable(e22Var2, str, pairArr) { // from class: he.f1

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f78823b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Pair[] f78824c;

                {
                    this.f78823b = str;
                    this.f78824c = pairArr;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    C14272g1.m75001f(this.f78822a, null, this.f78823b, this.f78824c);
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m75001f(p22 p22Var, e22 e22Var, String str, Pair[] pairArr) {
        ConcurrentHashMap concurrentHashMapM55951d = p22Var.m55951d();
        m75003h(concurrentHashMapM55951d, C11902a.f67838w, str);
        for (Pair pair : pairArr) {
            m75003h(concurrentHashMapM55951d, (String) pair.first, (String) pair.second);
        }
        p22Var.m55949b(concurrentHashMapM55951d);
    }

    /* JADX INFO: renamed from: g */
    public static int m75002g(t53 t53Var) {
        if (t53Var.f56842s) {
            return 2;
        }
        zzm zzmVar = t53Var.f56827d;
        zzc zzcVar = zzmVar.zzs;
        if (zzcVar == null && zzmVar.zzx == null) {
            return 1;
        }
        if (zzcVar == null || zzmVar.zzx == null) {
            return zzcVar != null ? 3 : 4;
        }
        return 5;
    }

    /* JADX INFO: renamed from: h */
    public static void m75003h(Map map, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }
}
