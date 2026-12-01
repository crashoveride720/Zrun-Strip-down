package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class yt0 implements eb0 {
    /* JADX INFO: renamed from: b */
    public static final Integer m58364b(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt((String) map.get(str)));
        } catch (NumberFormatException unused) {
            String str2 = (String) map.get(str);
            StringBuilder sb2 = new StringBuilder(str.length() + 39 + String.valueOf(str2).length());
            sb2.append("Precache invalid numeric parameter '");
            sb2.append(str);
            sb2.append("': ");
            sb2.append(str2);
            String string = sb2.toString();
            int i10 = C21183m1.f102850b;
            C0195o.m907f(string);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        xt0 au0Var;
        int i10;
        is0 is0Var = (is0) obj;
        if (C0195o.m911j(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            C0195o.m902a("Precache GMSG: ".concat(jSONObject.toString()));
        }
        pt0<ot0> pt0VarM92436b = C19070s.m92436b();
        if (map.containsKey("abort")) {
            if (pt0VarM92436b.m54379e(is0Var)) {
                return;
            }
            C0195o.m907f("Precache abort but no precache task running.");
            return;
        }
        String str = (String) map.get("src");
        Integer numM58364b = m58364b(map, "periodicReportIntervalMs");
        Integer numM58364b2 = m58364b(map, "exoPlayerRenderingIntervalMs");
        Integer numM58364b3 = m58364b(map, "exoPlayerIdleIntervalMs");
        hs0 hs0Var = new hs0((String) map.get("flags"));
        boolean z10 = hs0Var.f49454k;
        if (str != null) {
            String[] strArr = {str};
            String str2 = (String) map.get("demuxed");
            ot0 ot0VarM54380g = null;
            if (str2 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    String[] strArr2 = new String[jSONArray.length()];
                    i10 = 0;
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        try {
                            strArr2[i11] = jSONArray.getString(i11);
                        } catch (JSONException unused) {
                            C0195o.m907f("Malformed demuxed URL list for precache: ".concat(str2));
                            strArr = null;
                        }
                    }
                    strArr = strArr2;
                } catch (JSONException unused2) {
                    i10 = 0;
                }
            } else {
                i10 = 0;
            }
            if (strArr == null) {
                strArr = new String[1];
                strArr[i10] = str;
            }
            if (z10) {
                for (ot0 ot0Var : pt0VarM92436b) {
                    if (ot0Var.f54044c == is0Var && str.equals(ot0Var.m54003d())) {
                        ot0VarM54380g = ot0Var;
                        break;
                    }
                }
            } else {
                ot0VarM54380g = pt0VarM92436b.m54380g(is0Var);
            }
            if (ot0VarM54380g != null) {
                C0195o.m907f("Precache task is already running.");
                return;
            }
            if (is0Var.mo50850J0() == null) {
                C0195o.m907f("Precache requires a dependency provider.");
                return;
            }
            Integer numM58364b4 = m58364b(map, "player");
            if (numM58364b4 == null) {
                numM58364b4 = Integer.valueOf(i10);
            }
            if (numM58364b != null) {
                is0Var.mo50856P0(numM58364b.intValue());
            }
            if (numM58364b2 != null) {
                is0Var.mo50866v0(numM58364b2.intValue());
            }
            if (numM58364b3 != null) {
                is0Var.mo50863k0(numM58364b3.intValue());
            }
            int iIntValue = numM58364b4.intValue();
            gt0 gt0Var = is0Var.mo50850J0().f96650b;
            if (iIntValue > 0) {
                int i12 = hs0Var.f49450g;
                int iM58782H = zr0.m58782H();
                if (iM58782H < i12) {
                    au0Var = new gu0(is0Var, hs0Var);
                } else {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f44115s)).booleanValue()) {
                        iM58782H = du0.m48358v();
                    }
                    au0Var = iM58782H < hs0Var.f49445b ? new du0(is0Var, hs0Var) : new bu0(is0Var);
                }
            } else {
                au0Var = new au0(is0Var);
            }
            new ot0(is0Var, au0Var, str, strArr).mo54002b();
        } else {
            ot0 ot0VarM54380g2 = pt0VarM92436b.m54380g(is0Var);
            if (ot0VarM54380g2 == null) {
                C0195o.m907f("Precache must specify a source.");
                return;
            }
            au0Var = ot0VarM54380g2.f54045d;
        }
        Integer numM58364b5 = m58364b(map, "minBufferMs");
        if (numM58364b5 != null) {
            au0Var.mo50039i(numM58364b5.intValue());
        }
        Integer numM58364b6 = m58364b(map, "maxBufferMs");
        if (numM58364b6 != null) {
            au0Var.mo50038g(numM58364b6.intValue());
        }
        Integer numM58364b7 = m58364b(map, "bufferForPlaybackMs");
        if (numM58364b7 != null) {
            au0Var.mo50040j(numM58364b7.intValue());
        }
        Integer numM58364b8 = m58364b(map, "bufferForPlaybackAfterRebufferMs");
        if (numM58364b8 != null) {
            au0Var.mo50041k(numM58364b8.intValue());
        }
    }
}
