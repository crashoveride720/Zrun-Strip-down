package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.JsonReader;
import com.google.android.gms.ads.internal.client.zzm;
import com.umeng.ccg.C11902a;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p515od.C16765r;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19447t4;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class a42 extends ic0 {

    /* JADX INFO: renamed from: a */
    public final d42 f42568a;

    /* JADX INFO: renamed from: b */
    public final y32 f42569b;

    /* JADX INFO: renamed from: c */
    public final Map f42570c = new HashMap();

    public a42(d42 d42Var, y32 y32Var) {
        this.f42568a = d42Var;
        this.f42569b = y32Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a6 */
    public static zzm m46015a6(Map map) {
        C19447t4 c19447t4 = new C19447t4();
        String str = (String) map.get("ad_request");
        if (str == null) {
            return c19447t4.m93585a();
        }
        JsonReader jsonReader = new JsonReader(new StringReader(Uri.decode(str)));
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                switch (strNextName.hashCode()) {
                    case -1289032093:
                        if (!strNextName.equals("extras")) {
                            jsonReader.skipValue();
                        } else {
                            jsonReader.beginObject();
                            Bundle bundle = new Bundle();
                            while (jsonReader.hasNext()) {
                                bundle.putString(jsonReader.nextName(), jsonReader.nextString());
                            }
                            jsonReader.endObject();
                            c19447t4.m93586b(bundle);
                        }
                        break;
                    case -839117230:
                        if (!strNextName.equals("isTestDevice")) {
                            jsonReader.skipValue();
                        } else {
                            c19447t4.m93588d(jsonReader.nextBoolean());
                        }
                        break;
                    case -733436947:
                        if (!strNextName.equals("tagForUnderAgeOfConsent")) {
                            jsonReader.skipValue();
                        } else if (!jsonReader.nextBoolean()) {
                            c19447t4.m93590f(0);
                        } else {
                            c19447t4.m93590f(1);
                        }
                        break;
                    case -99890337:
                        if (!strNextName.equals("httpTimeoutMillis")) {
                            jsonReader.skipValue();
                        } else {
                            c19447t4.m93592h(jsonReader.nextInt());
                        }
                        break;
                    case 523149226:
                        if (!strNextName.equals("keywords")) {
                            jsonReader.skipValue();
                        } else {
                            jsonReader.beginArray();
                            ArrayList arrayList = new ArrayList();
                            while (jsonReader.hasNext()) {
                                arrayList.add(jsonReader.nextString());
                            }
                            jsonReader.endArray();
                            c19447t4.m93587c(arrayList);
                        }
                        break;
                    case 597632527:
                        if (!strNextName.equals("maxAdContentRating")) {
                            jsonReader.skipValue();
                        } else {
                            String strNextString = jsonReader.nextString();
                            if (C16765r.f87036g.contains(strNextString)) {
                                c19447t4.m93591g(strNextString);
                            }
                        }
                        break;
                    case 1411582723:
                        if (!strNextName.equals("tagForChildDirectedTreatment")) {
                            jsonReader.skipValue();
                        } else if (!jsonReader.nextBoolean()) {
                            c19447t4.m93589e(0);
                        } else {
                            c19447t4.m93589e(1);
                        }
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
        } catch (IOException unused) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Ad Request json was malformed, parsing ended early.");
        }
        zzm zzmVarM93585a = c19447t4.m93585a();
        Bundle bundle2 = zzmVarM93585a.zzm;
        Bundle bundle3 = bundle2.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle3 == null) {
            bundle3 = zzmVarM93585a.zzc;
            bundle2.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle3);
        }
        return new zzm(zzmVarM93585a.zza, zzmVarM93585a.zzb, bundle3, zzmVarM93585a.zzd, zzmVarM93585a.zze, zzmVarM93585a.zzf, zzmVarM93585a.zzg, zzmVarM93585a.zzh, zzmVarM93585a.zzi, zzmVarM93585a.zzj, zzmVarM93585a.zzk, zzmVarM93585a.zzl, bundle2, zzmVarM93585a.zzn, zzmVarM93585a.zzo, zzmVarM93585a.zzp, zzmVarM93585a.zzq, zzmVarM93585a.zzr, zzmVarM93585a.zzs, zzmVarM93585a.zzt, zzmVarM93585a.zzu, zzmVarM93585a.zzv, zzmVarM93585a.zzw, zzmVarM93585a.zzx, zzmVarM93585a.zzy, zzmVarM93585a.zzz, zzmVarM93585a.zzA, zzmVarM93585a.zzB);
    }

    @Override // com.google.android.gms.internal.ads.jc0
    /* JADX INFO: renamed from: G0 */
    public final void mo46016G0() {
        this.f42570c.clear();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.jc0
    /* JADX INFO: renamed from: s */
    public final void mo46017s(String str) throws RemoteException {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43515Jb)).booleanValue()) {
            C21183m1.m98902k("Received H5 gmsg: ".concat(String.valueOf(str)));
            Uri uri = Uri.parse(str);
            C19070s.m92441g();
            Map mapM98842t = C21148d2.m98842t(uri);
            String str2 = (String) mapM98842t.get(C11902a.f67838w);
            if (TextUtils.isEmpty(str2)) {
                C0195o.m902a("H5 gmsg did not contain an action");
                return;
            }
            int iHashCode = str2.hashCode();
            if (iHashCode != 579053441) {
                if (iHashCode == 871091088 && str2.equals("initialize")) {
                    this.f42570c.clear();
                    this.f42569b.m58101a();
                    return;
                }
            } else if (str2.equals("dispose_all")) {
                Map map = this.f42570c;
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((u32) it.next()).zzc();
                }
                map.clear();
                return;
            }
            String str3 = (String) mapM98842t.get("obj_id");
            try {
                Objects.requireNonNull(str3);
                long j10 = Long.parseLong(str3);
                switch (str2.hashCode()) {
                    case -1790951212:
                        if (str2.equals("show_interstitial_ad")) {
                            u32 u32Var = (u32) this.f42570c.get(Long.valueOf(j10));
                            if (u32Var != null) {
                                u32Var.mo49052p();
                                return;
                            } else {
                                C0195o.m902a("Could not show H5 ad, object ID does not exist");
                                this.f42569b.m58104d(j10);
                                return;
                            }
                        }
                        break;
                    case -1266374734:
                        if (str2.equals("show_rewarded_ad")) {
                            u32 u32Var2 = (u32) this.f42570c.get(Long.valueOf(j10));
                            if (u32Var2 != null) {
                                u32Var2.mo49052p();
                                return;
                            } else {
                                C0195o.m902a("Could not show H5 ad, object ID does not exist");
                                this.f42569b.m58110j(j10);
                                return;
                            }
                        }
                        break;
                    case -257098725:
                        if (str2.equals("load_rewarded_ad")) {
                            u32 u32Var3 = (u32) this.f42570c.get(Long.valueOf(j10));
                            if (u32Var3 != null) {
                                u32Var3.mo49050a(m46015a6(mapM98842t));
                                return;
                            } else {
                                C0195o.m902a("Could not load H5 ad, object ID does not exist");
                                this.f42569b.m58110j(j10);
                                return;
                            }
                        }
                        break;
                    case 393881811:
                        if (str2.equals("create_interstitial_ad")) {
                            Map map2 = this.f42570c;
                            if (map2.size() >= ((Integer) C19327a0.m93451c().m58502d(b40.f43532Kb)).intValue()) {
                                C0195o.m907f("Could not create H5 ad, too many existing objects");
                                this.f42569b.m58103c(j10);
                                return;
                            }
                            Long lValueOf = Long.valueOf(j10);
                            if (map2.containsKey(lValueOf)) {
                                C0195o.m902a("Could not create H5 ad, object ID already exists");
                                this.f42569b.m58103c(j10);
                                return;
                            }
                            String str4 = (String) mapM98842t.get("ad_unit");
                            if (TextUtils.isEmpty(str4)) {
                                C0195o.m907f("Could not create H5 ad, missing ad unit id");
                                this.f42569b.m58103c(j10);
                                return;
                            }
                            v32 v32VarZzc = this.f42568a.zzc();
                            v32VarZzc.mo53692a(j10);
                            v32VarZzc.mo53694o(str4);
                            map2.put(lValueOf, v32VarZzc.mo53693k().mo54067k());
                            this.f42569b.m58102b(j10);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 39 + String.valueOf(str4).length());
                            sb2.append("Created H5 interstitial #");
                            sb2.append(j10);
                            sb2.append(" with ad unit ");
                            sb2.append(str4);
                            C21183m1.m98902k(sb2.toString());
                            return;
                        }
                        break;
                    case 585513149:
                        if (str2.equals("load_interstitial_ad")) {
                            u32 u32Var4 = (u32) this.f42570c.get(Long.valueOf(j10));
                            if (u32Var4 != null) {
                                u32Var4.mo49050a(m46015a6(mapM98842t));
                                return;
                            } else {
                                C0195o.m902a("Could not load H5 ad, object ID does not exist");
                                this.f42569b.m58104d(j10);
                                return;
                            }
                        }
                        break;
                    case 1671767583:
                        if (str2.equals("dispose")) {
                            Map map3 = this.f42570c;
                            Long lValueOf2 = Long.valueOf(j10);
                            u32 u32Var5 = (u32) map3.get(lValueOf2);
                            if (u32Var5 == null) {
                                C0195o.m902a("Could not dispose H5 ad, object ID does not exist");
                                return;
                            }
                            u32Var5.zzc();
                            map3.remove(lValueOf2);
                            StringBuilder sb3 = new StringBuilder(String.valueOf(j10).length() + 16);
                            sb3.append("Disposed H5 ad #");
                            sb3.append(j10);
                            C21183m1.m98902k(sb3.toString());
                            return;
                        }
                        break;
                    case 2109237041:
                        if (str2.equals("create_rewarded_ad")) {
                            Map map4 = this.f42570c;
                            if (map4.size() >= ((Integer) C19327a0.m93451c().m58502d(b40.f43532Kb)).intValue()) {
                                C0195o.m907f("Could not create H5 ad, too many existing objects");
                                this.f42569b.m58103c(j10);
                                return;
                            }
                            Long lValueOf3 = Long.valueOf(j10);
                            if (map4.containsKey(lValueOf3)) {
                                C0195o.m902a("Could not create H5 ad, object ID already exists");
                                this.f42569b.m58103c(j10);
                                return;
                            }
                            String str5 = (String) mapM98842t.get("ad_unit");
                            if (TextUtils.isEmpty(str5)) {
                                C0195o.m907f("Could not create H5 ad, missing ad unit id");
                                this.f42569b.m58103c(j10);
                                return;
                            }
                            v32 v32VarZzc2 = this.f42568a.zzc();
                            v32VarZzc2.mo53692a(j10);
                            v32VarZzc2.mo53694o(str5);
                            map4.put(lValueOf3, v32VarZzc2.mo53693k().mo54068p());
                            this.f42569b.m58102b(j10);
                            StringBuilder sb4 = new StringBuilder(String.valueOf(j10).length() + 35 + String.valueOf(str5).length());
                            sb4.append("Created H5 rewarded #");
                            sb4.append(j10);
                            sb4.append(" with ad unit ");
                            sb4.append(str5);
                            C21183m1.m98902k(sb4.toString());
                            return;
                        }
                        break;
                }
                C0195o.m902a("H5 gmsg contained invalid action: ".concat(str2));
            } catch (NullPointerException | NumberFormatException unused) {
                C0195o.m902a("H5 gmsg did not contain a valid object id: ".concat(String.valueOf(str3)));
            }
        }
    }
}
