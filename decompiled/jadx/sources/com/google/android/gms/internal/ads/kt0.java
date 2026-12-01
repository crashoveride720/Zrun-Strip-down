package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21171j1;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class kt0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public boolean f51602a;

    /* JADX INFO: renamed from: b */
    public static int m51949b(Context context, Map map, String str, int i10) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            try {
                C19466x.m93622a();
                i10 = C0186f.m854e(context, Integer.parseInt(str2));
            } catch (NumberFormatException unused) {
                StringBuilder sb2 = new StringBuilder(str.length() + 34 + str2.length());
                sb2.append("Could not parse ");
                sb2.append(str);
                sb2.append(" in a video GMSG: ");
                sb2.append(str2);
                String string = sb2.toString();
                int i11 = C21183m1.f102850b;
                C0195o.m907f(string);
            }
        }
        if (C21183m1.m98904m()) {
            int length = str.length();
            StringBuilder sb3 = new StringBuilder(length + 30 + String.valueOf(str2).length() + 6 + String.valueOf(i10).length() + 1);
            sb3.append("Parse pixels for ");
            sb3.append(str);
            sb3.append(", got string ");
            sb3.append(str2);
            sb3.append(", int ");
            sb3.append(i10);
            sb3.append(".");
            C21183m1.m98902k(sb3.toString());
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static void m51950c(wr0 wr0Var, Map map) {
        String str = (String) map.get("minBufferMs");
        String str2 = (String) map.get("maxBufferMs");
        String str3 = (String) map.get("bufferForPlaybackMs");
        String str4 = (String) map.get("bufferForPlaybackAfterRebufferMs");
        String str5 = (String) map.get("socketReceiveBufferSize");
        if (str != null) {
            try {
                wr0Var.m57555F(Integer.parseInt(str));
            } catch (NumberFormatException unused) {
                String str6 = String.format("Could not parse buffer parameters in loadControl video GMSG: (%s, %s)", str, str2);
                int i10 = C21183m1.f102850b;
                C0195o.m907f(str6);
                return;
            }
        }
        if (str2 != null) {
            wr0Var.m57556G(Integer.parseInt(str2));
        }
        if (str3 != null) {
            wr0Var.m57557H(Integer.parseInt(str3));
        }
        if (str4 != null) {
            wr0Var.m57558d(Integer.parseInt(str4));
        }
        if (str5 != null) {
            wr0Var.m57559e(Integer.parseInt(str5));
        }
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        int iMin;
        int iMin2;
        Integer numValueOf;
        int i10;
        is0 is0Var = (is0) obj;
        String str = (String) map.get(C11902a.f67838w);
        if (str == null) {
            int i11 = C21183m1.f102850b;
            C0195o.m907f("Action missing from video GMSG.");
            return;
        }
        Integer numValueOf2 = map.containsKey("playerId") ? Integer.valueOf(Integer.parseInt((String) map.get("playerId"))) : null;
        Integer numM57951a = is0Var.mo50848G0() != null ? is0Var.mo50848G0().m57951a() : null;
        if (numValueOf2 != null && numM57951a != null && !numValueOf2.equals(numM57951a) && !str.equals("load")) {
            String str2 = String.format(Locale.US, "Event intended for player %s, but sent to player %d - event ignored", numValueOf2, numM57951a);
            int i12 = C21183m1.f102850b;
            C0195o.m906e(str2);
            return;
        }
        if (C0195o.m911j(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            String string = jSONObject.toString();
            StringBuilder sb2 = new StringBuilder(str.length() + 13 + String.valueOf(string).length());
            sb2.append("Video GMSG: ");
            sb2.append(str);
            sb2.append(" ");
            sb2.append(string);
            C0195o.m902a(sb2.toString());
        }
        if (str.equals(StyleAttr.NAME_BACKGROUND)) {
            String str3 = (String) map.get("color");
            if (TextUtils.isEmpty(str3)) {
                C0195o.m907f("Color parameter missing from background video GMSG.");
                return;
            }
            try {
                is0Var.setBackgroundColor(Color.parseColor(str3));
                return;
            } catch (IllegalArgumentException unused) {
                C0195o.m907f("Invalid color parameter in background video GMSG.");
                return;
            }
        }
        if (str.equals("playerBackground")) {
            String str4 = (String) map.get("color");
            if (TextUtils.isEmpty(str4)) {
                C0195o.m907f("Color parameter missing from playerBackground video GMSG.");
                return;
            }
            try {
                is0Var.mo50858c0(Color.parseColor(str4));
                return;
            } catch (IllegalArgumentException unused2) {
                C0195o.m907f("Invalid color parameter in playerBackground video GMSG.");
                return;
            }
        }
        int i13 = 0;
        if (str.equals("decoderProps")) {
            String str5 = (String) map.get("mimeTypes");
            if (str5 == null) {
                C0195o.m907f("No MIME types specified for decoder properties inspection.");
                HashMap map2 = new HashMap();
                map2.put("event", "decoderProps");
                map2.put(C11869f.f67394U, "missingMimeTypes");
                is0Var.mo54430i("onVideoEvent", map2);
                return;
            }
            HashMap map3 = new HashMap();
            String[] strArrSplit = str5.split(SystemInfoUtil.COMMA);
            int length = strArrSplit.length;
            while (i13 < length) {
                String str6 = strArrSplit[i13];
                map3.put(str6, C21171j1.m98883a(str6.trim()));
                i13++;
            }
            HashMap map4 = new HashMap();
            map4.put("event", "decoderProps");
            map4.put("mimeTypes", map3);
            is0Var.mo54430i("onVideoEvent", map4);
            return;
        }
        xr0 xr0VarMo50848G0 = is0Var.mo50848G0();
        if (xr0VarMo50848G0 == null) {
            C0195o.m907f("Could not get underlay container for a video GMSG.");
            return;
        }
        boolean zEquals = str.equals("new");
        boolean zEquals2 = str.equals("position");
        if (zEquals || zEquals2) {
            Context context = is0Var.getContext();
            int iM51949b = m51949b(context, map, "x", 0);
            int iM51949b2 = m51949b(context, map, "y", 0);
            int iM51949b3 = m51949b(context, map, "w", -1);
            s30 s30Var = b40.f43780Z4;
            if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                iMin = iM51949b3 == -1 ? is0Var.mo50865t() : Math.min(iM51949b3, is0Var.mo50865t());
            } else {
                if (C21183m1.m98904m()) {
                    int iMo50865t = is0Var.mo50865t();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(iM51949b3).length() + 72 + String.valueOf(iMo50865t).length() + 4 + String.valueOf(iM51949b).length() + 1);
                    sb3.append("Calculate width with original width ");
                    sb3.append(iM51949b3);
                    sb3.append(", videoHost.getVideoBoundingWidth() ");
                    sb3.append(iMo50865t);
                    sb3.append(", x ");
                    sb3.append(iM51949b);
                    sb3.append(".");
                    C21183m1.m98902k(sb3.toString());
                }
                iMin = Math.min(iM51949b3, is0Var.mo50865t() - iM51949b);
            }
            int i14 = iMin;
            int iM51949b4 = m51949b(context, map, C11807bt.f67029aM, -1);
            if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                iMin2 = iM51949b4 == -1 ? is0Var.mo50857R0() : Math.min(iM51949b4, is0Var.mo50857R0());
            } else {
                if (C21183m1.m98904m()) {
                    int iMo50857R0 = is0Var.mo50857R0();
                    StringBuilder sb4 = new StringBuilder(String.valueOf(iM51949b4).length() + 75 + String.valueOf(iMo50857R0).length() + 4 + String.valueOf(iM51949b2).length() + 1);
                    sb4.append("Calculate height with original height ");
                    sb4.append(iM51949b4);
                    sb4.append(", videoHost.getVideoBoundingHeight() ");
                    sb4.append(iMo50857R0);
                    sb4.append(", y ");
                    sb4.append(iM51949b2);
                    sb4.append(".");
                    C21183m1.m98902k(sb4.toString());
                }
                iMin2 = Math.min(iM51949b4, is0Var.mo50857R0() - iM51949b2);
            }
            int i15 = iMin2;
            try {
                i13 = Integer.parseInt((String) map.get("player"));
            } catch (NumberFormatException unused3) {
            }
            int i16 = i13;
            boolean z10 = Boolean.parseBoolean((String) map.get("spherical"));
            if (!zEquals || xr0VarMo50848G0.m57954d() != null) {
                xr0VarMo50848G0.m57952b(iM51949b, iM51949b2, i14, i15);
                return;
            }
            xr0VarMo50848G0.m57953c(iM51949b, iM51949b2, i14, i15, i16, z10, new hs0((String) map.get("flags")));
            wr0 wr0VarM57954d = xr0VarMo50848G0.m57954d();
            if (wr0VarM57954d != null) {
                m51950c(wr0VarM57954d, map);
                return;
            }
            return;
        }
        bx0 bx0VarMo50849H0 = is0Var.mo50849H0();
        if (bx0VarMo50849H0 != null) {
            if (str.equals("timeupdate")) {
                String str7 = (String) map.get("currentTime");
                if (str7 == null) {
                    C0195o.m907f("currentTime parameter missing from timeupdate video GMSG.");
                    return;
                }
                try {
                    bx0VarMo50849H0.m47378c6(Float.parseFloat(str7));
                    return;
                } catch (NumberFormatException unused4) {
                    C0195o.m907f("Could not parse currentTime parameter from timeupdate video GMSG: ".concat(str7));
                    return;
                }
            }
            if (str.equals("skip")) {
                bx0VarMo50849H0.m47385j();
                return;
            }
        }
        wr0 wr0VarM57954d2 = xr0VarMo50848G0.m57954d();
        if (wr0VarM57954d2 == null) {
            HashMap map5 = new HashMap();
            map5.put("event", "no_video_view");
            is0Var.mo54430i("onVideoEvent", map5);
            return;
        }
        if (str.equals("click")) {
            Context context2 = is0Var.getContext();
            int iM51949b5 = m51949b(context2, map, "x", 0);
            float fM51949b = m51949b(context2, map, "y", 0);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, iM51949b5, fM51949b, 0);
            wr0VarM57954d2.m57560f(motionEventObtain);
            motionEventObtain.recycle();
            return;
        }
        if (str.equals("currentTime")) {
            String str8 = (String) map.get("time");
            if (str8 == null) {
                C0195o.m907f("Time parameter missing from currentTime video GMSG.");
                return;
            }
            try {
                wr0VarM57954d2.m57551B((int) (Float.parseFloat(str8) * 1000.0f));
                return;
            } catch (NumberFormatException unused5) {
                C0195o.m907f("Could not parse time parameter from currentTime video GMSG: ".concat(str8));
                return;
            }
        }
        if (str.equals("hide")) {
            wr0VarM57954d2.setVisibility(4);
            return;
        }
        if (str.equals("remove")) {
            wr0VarM57954d2.setVisibility(8);
            return;
        }
        if (str.equals("load")) {
            wr0VarM57954d2.m57575y(numValueOf2);
            return;
        }
        if (str.equals("loadControl")) {
            m51950c(wr0VarM57954d2, map);
            return;
        }
        if (str.equals("muted")) {
            if (Boolean.parseBoolean((String) map.get("muted"))) {
                wr0VarM57954d2.m57552C();
                return;
            } else {
                wr0VarM57954d2.m57553D();
                return;
            }
        }
        if (str.equals("pause")) {
            wr0VarM57954d2.m57576z();
            return;
        }
        if (str.equals("play")) {
            wr0VarM57954d2.m57550A();
            return;
        }
        if (str.equals("show")) {
            wr0VarM57954d2.setVisibility(0);
            return;
        }
        if (!str.equals("src")) {
            if (str.equals("touchMove")) {
                Context context3 = is0Var.getContext();
                wr0VarM57954d2.m57574x(m51949b(context3, map, "dx", 0), m51949b(context3, map, "dy", 0));
                if (this.f51602a) {
                    return;
                }
                is0Var.mo50851K0();
                this.f51602a = true;
                return;
            }
            if (!str.equals("volume")) {
                if (str.equals("watermark")) {
                    wr0VarM57954d2.m57561g();
                    return;
                } else {
                    C0195o.m907f("Unknown video action: ".concat(str));
                    return;
                }
            }
            String str9 = (String) map.get("volume");
            if (str9 == null) {
                C0195o.m907f("Level parameter missing from volume video GMSG.");
                return;
            }
            try {
                wr0VarM57954d2.m57554E(Float.parseFloat(str9));
                return;
            } catch (NumberFormatException unused6) {
                C0195o.m907f("Could not parse volume parameter from volume video GMSG: ".concat(str9));
                return;
            }
        }
        String str10 = (String) map.get("src");
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43693U2)).booleanValue() && TextUtils.isEmpty(str10)) {
            C0195o.m907f("Src parameter missing from src video GMSG.");
            return;
        }
        if (map.containsKey("periodicReportIntervalMs")) {
            try {
                numValueOf = Integer.valueOf(Integer.parseInt((String) map.get("periodicReportIntervalMs")));
                i10 = 1;
            } catch (NumberFormatException unused7) {
                C0195o.m907f("Video gmsg invalid numeric parameter 'periodicReportIntervalMs': ".concat(String.valueOf((String) map.get("periodicReportIntervalMs"))));
                i10 = 1;
                numValueOf = null;
            }
        } else {
            i10 = 1;
            numValueOf = null;
        }
        String[] strArr = new String[i10];
        strArr[0] = str10;
        String str11 = (String) map.get("demuxed");
        if (str11 != null) {
            try {
                JSONArray jSONArray = new JSONArray(str11);
                ArrayList arrayList = new ArrayList();
                for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                    String string2 = jSONArray.getString(i17);
                    if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43693U2)).booleanValue() || !TextUtils.isEmpty(string2)) {
                        arrayList.add(string2);
                    }
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43693U2)).booleanValue() && arrayList.isEmpty()) {
                    StringBuilder sb5 = new StringBuilder(str11.length() + 41);
                    sb5.append("All demuxed URLs are empty for playback: ");
                    sb5.append(str11);
                    C0195o.m907f(sb5.toString());
                    return;
                }
                strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            } catch (JSONException unused8) {
                C0195o.m907f("Malformed demuxed URL list for playback: ".concat(str11));
                strArr = new String[]{str10};
            }
        }
        if (numValueOf != null) {
            is0Var.mo50856P0(numValueOf.intValue());
        }
        wr0VarM57954d2.m57573w(str10, strArr);
    }
}
