package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.JsonReader;
import android.util.JsonToken;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class c53 {

    /* JADX INFO: renamed from: a */
    public final List f45116a;

    /* JADX INFO: renamed from: b */
    public final String f45117b;

    /* JADX INFO: renamed from: c */
    public final int f45118c;

    /* JADX INFO: renamed from: d */
    public final int f45119d;

    /* JADX INFO: renamed from: e */
    public final String f45120e;

    /* JADX INFO: renamed from: f */
    public final int f45121f;

    /* JADX INFO: renamed from: g */
    public final long f45122g;

    /* JADX INFO: renamed from: h */
    public final boolean f45123h;

    /* JADX INFO: renamed from: i */
    public final String f45124i;

    /* JADX INFO: renamed from: j */
    public final b53 f45125j;

    /* JADX INFO: renamed from: k */
    public final Bundle f45126k;

    /* JADX INFO: renamed from: l */
    public final String f45127l;

    /* JADX INFO: renamed from: m */
    public final String f45128m;

    /* JADX INFO: renamed from: n */
    public final String f45129n;

    /* JADX INFO: renamed from: o */
    public final JSONObject f45130o;

    /* JADX INFO: renamed from: p */
    public final JSONObject f45131p;

    /* JADX INFO: renamed from: q */
    public final String f45132q;

    /* JADX INFO: renamed from: r */
    public final int f45133r;

    /* JADX INFO: renamed from: s */
    public long f45134s;

    /* JADX INFO: renamed from: t */
    public long f45135t;

    public c53(JsonReader jsonReader) throws IllegalStateException, JSONException, IOException, NumberFormatException {
        List listM98952b = Collections.EMPTY_LIST;
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jsonReader.beginObject();
        String strNextString = "";
        String strNextString2 = "";
        String strNextString3 = strNextString2;
        String strNextString4 = strNextString3;
        String strNextString5 = strNextString4;
        int iNextInt = 0;
        int iNextInt2 = 0;
        boolean zNextBoolean = false;
        b53 b53Var = null;
        long jM47635a = -1;
        long jM47635a2 = -1;
        long jNextLong = 0;
        int iNextInt3 = -1;
        int iMax = 1;
        String strNextString6 = strNextString5;
        String strNextString7 = strNextString6;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (Objects.equals(strNextName, "nofill_urls")) {
                listM98952b = C21195q0.m98952b(jsonReader);
            } else if ("refresh_interval".equals(strNextName)) {
                iNextInt = jsonReader.nextInt();
            } else if (Objects.equals(strNextName, "refresh_load_delay_time_interval")) {
                iNextInt3 = jsonReader.nextInt();
            } else if ("gws_query_id".equals(strNextName)) {
                strNextString = jsonReader.nextString();
            } else if ("analytics_query_ad_event_id".equals(strNextName)) {
                strNextString6 = jsonReader.nextString();
            } else if ("is_idless".equals(strNextName)) {
                zNextBoolean = jsonReader.nextBoolean();
            } else if ("response_code".equals(strNextName)) {
                iNextInt2 = jsonReader.nextInt();
            } else if (C11807bt.f67042aZ.equals(strNextName)) {
                jNextLong = jsonReader.nextLong();
            } else {
                String str = strNextString3;
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43615P9)).booleanValue() && "public_error".equals(strNextName) && jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                    b53Var = new b53(jsonReader);
                } else if ("bidding_data".equals(strNextName)) {
                    strNextString7 = jsonReader.nextString();
                } else {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43949ic)).booleanValue() && Objects.equals(strNextName, "topics_should_record_observation")) {
                        jsonReader.nextBoolean();
                    } else if ("adapter_response_replacement_key".equals(strNextName)) {
                        strNextString3 = jsonReader.nextString();
                    } else if ("response_info_extras".equals(strNextName)) {
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43749X7)).booleanValue()) {
                            try {
                                try {
                                    Bundle bundleM98962l = C21195q0.m98962l(C21195q0.m98954d(jsonReader));
                                    if (bundleM98962l != null) {
                                        bundle = bundleM98962l;
                                    }
                                } catch (IOException | JSONException unused) {
                                }
                            } catch (IllegalStateException unused2) {
                                jsonReader.skipValue();
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    } else if ("adRequestPostBody".equals(strNextName)) {
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43735Wa)).booleanValue()) {
                            strNextString5 = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    } else if ("adRequestUrl".equals(strNextName)) {
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43735Wa)).booleanValue()) {
                            strNextString4 = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    } else {
                        s30 s30Var = b40.f43752Xa;
                        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() && Objects.equals(strNextName, "adResponseBody")) {
                            strNextString2 = jsonReader.nextString();
                        } else if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() && Objects.equals(strNextName, "adResponseHeaders")) {
                            jSONObject = C21195q0.m98954d(jsonReader);
                        } else if (Objects.equals(strNextName, "max_parallel_renderers")) {
                            iMax = Math.max(1, jsonReader.nextInt());
                        } else {
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43894fb)).booleanValue() && Objects.equals(strNextName, "inspector_ad_transaction_extras")) {
                                jSONObject2 = C21195q0.m98954d(jsonReader);
                            } else {
                                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43727W2)).booleanValue() && Objects.equals(strNextName, "latency_extras")) {
                                    try {
                                        Bundle bundleM98962l2 = C21195q0.m98962l(C21195q0.m98954d(jsonReader));
                                        if (bundleM98962l2 != null) {
                                            jM47635a2 = m47635a(bundleM98962l2.getDouble(C11869f.f67455p));
                                            jM47635a = m47635a(bundleM98962l2.getDouble(C11869f.f67456q));
                                        }
                                    } catch (IllegalStateException unused3) {
                                        jsonReader.skipValue();
                                    }
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                        }
                    }
                }
                strNextString3 = str;
            }
        }
        String str2 = strNextString3;
        jsonReader.endObject();
        this.f45116a = listM98952b;
        this.f45118c = iNextInt;
        if (((Boolean) k60.f51183e.m53280e()).booleanValue()) {
            this.f45119d = -1;
        } else {
            n50 n50Var = s50.f56218a;
            if (((Long) n50Var.m53280e()).longValue() > -1) {
                this.f45119d = ((Long) n50Var.m53280e()).intValue();
            } else {
                this.f45119d = iNextInt3;
            }
        }
        this.f45117b = strNextString;
        this.f45120e = strNextString6;
        this.f45121f = iNextInt2;
        this.f45122g = jNextLong;
        this.f45125j = b53Var;
        this.f45123h = zNextBoolean;
        this.f45124i = strNextString7;
        this.f45126k = bundle;
        this.f45127l = strNextString4;
        this.f45128m = strNextString5;
        this.f45129n = strNextString2;
        this.f45130o = jSONObject;
        this.f45131p = jSONObject2;
        this.f45132q = str2;
        n50 n50Var2 = i60.f49769a;
        this.f45133r = ((Long) n50Var2.m53280e()).longValue() > 0 ? ((Long) n50Var2.m53280e()).intValue() : iMax;
        this.f45134s = jM47635a2;
        this.f45135t = jM47635a;
    }

    /* JADX INFO: renamed from: a */
    public static final long m47635a(double d10) {
        if (d10 > 9.223372036854776E18d || d10 < -9.223372036854776E18d) {
            return -1L;
        }
        return (long) d10;
    }
}
