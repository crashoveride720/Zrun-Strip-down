package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p332fe.C13666c;
import p515od.C16754g;
import p515od.C16756i;
import p515od.C16769v;
import p559pd.C17451a;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ub0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final q62 f57866a;

    public ub0(q62 q62Var) {
        this.f57866a = q62Var;
    }

    /* JADX INFO: renamed from: b */
    public static final Bundle m56493b(Map map) {
        Bundle bundle = new Bundle();
        bundle.putString("request_origin", "inspector_ooct");
        if (map.containsKey("networkExtras")) {
            try {
                JSONObject jSONObject = new JSONObject((String) map.get("networkExtras"));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    if (obj instanceof String) {
                        bundle.putString(next, (String) obj);
                    } else if (obj instanceof Integer) {
                        bundle.putInt(next, ((Integer) obj).intValue());
                    } else if (obj instanceof Boolean) {
                        bundle.putBoolean(next, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Float) {
                        bundle.putFloat(next, ((Float) obj).floatValue());
                    } else if (obj instanceof Double) {
                        bundle.putDouble(next, ((Double) obj).doubleValue());
                    } else if (obj instanceof Long) {
                        bundle.putLong(next, ((Long) obj).longValue());
                    }
                }
            } catch (JSONException e10) {
                C19070s.m92446l().m57511l(e10, "OutOfContextTestingGmsgHandler.generateNetworkExtras");
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: c */
    public static final List m56494c(String str, String str2) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                arrayList.add(jSONArray.getString(i10));
            }
            return arrayList;
        } catch (JSONException e10) {
            C19070s.m92446l().m57511l(e10, "OutOfContextTestingGmsgHandler.stringArrayToList.".concat(str2));
            return new ArrayList();
        }
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        C16754g c16754gM83885k;
        C16756i c16756i;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43822bb)).booleanValue()) {
            s62 s62Var = new s62();
            String str = (String) map.get("adUnitId");
            if (!TextUtils.isEmpty(str)) {
                s62Var.m55514h(str);
            }
            String str2 = (String) map.get("format");
            if (!TextUtils.isEmpty(str2)) {
                s62Var.m55515i(str2);
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43858db)).booleanValue()) {
                boolean z10 = false;
                if (map.containsKey("isGamRequest") && ((String) map.get("isGamRequest")).equals("1")) {
                    z10 = true;
                }
                s62Var.m55520n(z10);
                if (s62Var.m55513g()) {
                    C17451a.a aVar = new C17451a.a();
                    if (map.containsKey("keywords")) {
                        Iterator it = m56494c((String) map.get("keywords"), "keywords").iterator();
                        while (it.hasNext()) {
                            aVar.m83857b((String) it.next());
                        }
                    }
                    aVar.m83858c(AdMobAdapter.class, m56493b(map));
                    if (map.containsKey("customTargeting")) {
                        try {
                            JSONObject jSONObject = new JSONObject((String) map.get("customTargeting"));
                            Iterator<String> itKeys = jSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                aVar.m83856a(next, jSONObject.getString(next));
                            }
                        } catch (JSONException e10) {
                            C19070s.m92446l().m57511l(e10, "OutOfContextTestingGmsgHandler.generateAdManagerAdRequest");
                        }
                    }
                    if (map.containsKey("contentUrl") && !TextUtils.isEmpty((CharSequence) map.get("contentUrl"))) {
                        aVar.m83860e((String) map.get("contentUrl"));
                    }
                    if (map.containsKey("neighboringContentUrlStrings")) {
                        aVar.m83861f(m56494c((String) map.get("neighboringContentUrlStrings"), "neighboringContentUrlStrings"));
                    }
                    if (map.containsKey("requestAgent")) {
                        aVar.m83862g((String) map.get("requestAgent"));
                    }
                    if (map.containsKey("publisherProvidedId")) {
                        aVar.m85335m((String) map.get("publisherProvidedId"));
                    }
                    if (map.containsKey("categoryExclusions")) {
                        Iterator it2 = m56494c((String) map.get("categoryExclusions"), "categoryExclusions").iterator();
                        while (it2.hasNext()) {
                            aVar.m85333k((String) it2.next());
                        }
                    }
                    c16754gM83885k = aVar.m85334l();
                } else {
                    C16754g.a aVar2 = new C16754g.a();
                    if (map.containsKey("keywords")) {
                        Iterator it3 = m56494c((String) map.get("keywords"), "keywords").iterator();
                        while (it3.hasNext()) {
                            aVar2.m83857b((String) it3.next());
                        }
                    }
                    aVar2.m83858c(AdMobAdapter.class, m56493b(map));
                    if (map.containsKey("customTargeting")) {
                        try {
                            JSONObject jSONObject2 = new JSONObject((String) map.get("customTargeting"));
                            Iterator<String> itKeys2 = jSONObject2.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                aVar2.m83856a(next2, jSONObject2.getString(next2));
                            }
                        } catch (JSONException e11) {
                            C19070s.m92446l().m57511l(e11, "OutOfContextTestingGmsgHandler.generateAdMobAdRequest");
                        }
                    }
                    if (map.containsKey("contentUrl") && !TextUtils.isEmpty((CharSequence) map.get("contentUrl"))) {
                        aVar2.m83860e((String) map.get("contentUrl"));
                    }
                    if (map.containsKey("neighboringContentUrlStrings")) {
                        aVar2.m83861f(m56494c((String) map.get("neighboringContentUrlStrings"), "neighboringContentUrlStrings"));
                    }
                    if (map.containsKey("requestAgent")) {
                        aVar2.m83862g((String) map.get("requestAgent"));
                    }
                    c16754gM83885k = aVar2.m83885k();
                }
                s62Var.m55516j(c16754gM83885k);
                String str3 = (String) map.get("width");
                String str4 = (String) map.get("height");
                if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                    c16756i = C16756i.f87008j;
                } else {
                    try {
                        c16756i = new C16756i(Integer.parseInt(str3), Integer.parseInt(str4));
                    } catch (NumberFormatException e12) {
                        C19070s.m92446l().m57511l(e12, "OutOfContextTestingGmsgHandler.generateAdSize");
                        c16756i = C16756i.f87008j;
                    }
                }
                s62Var.m55517k(c16756i);
                if (map.containsKey("clickToExpandRequested") || map.containsKey("customControlsRequested") || map.containsKey("startMuted")) {
                    C16769v.a aVar3 = new C16769v.a();
                    if (map.containsKey("startMuted")) {
                        aVar3.m83946d(((String) map.get("startMuted")).equals("1"));
                    }
                    if (map.containsKey("customControlsRequested")) {
                        aVar3.m83945c(((String) map.get("customControlsRequested")).equals("1"));
                    }
                    if (map.containsKey("clickToExpandRequested")) {
                        aVar3.m83944b(((String) map.get("clickToExpandRequested")).equals("1"));
                    }
                    s62Var.m55519m(aVar3.m83943a());
                }
                if (map.containsKey("customMuteThisAdRequested") || map.containsKey("disableImageLoading") || map.containsKey("mediaAspectRatio") || map.containsKey("preferredAdChoicesPosition") || map.containsKey("shouldRequestMultipleImages") || (s62Var.m55512f() != null && s62Var.m55508b().equals("NATIVE"))) {
                    C13666c.a aVar4 = new C13666c.a();
                    if (map.containsKey("disableImageLoading")) {
                        aVar4.m72968g(((String) map.get("disableImageLoading")).equals("1"));
                    }
                    if (map.containsKey("mediaAspectRatio")) {
                        String str5 = (String) map.get("mediaAspectRatio");
                        if (!TextUtils.isEmpty(str5)) {
                            try {
                                aVar4.m72965d(Integer.parseInt(str5));
                            } catch (NumberFormatException e13) {
                                C19070s.m92446l().m57511l(e13, "OutOfContextTestingGmsgHandler.generateNativeAdOptionsBuilder.mediaAspectRatio");
                            }
                        }
                    }
                    if (map.containsKey("shouldRequestMultipleImages")) {
                        aVar4.m72967f(((String) map.get("shouldRequestMultipleImages")).equals("1"));
                    }
                    if (map.containsKey("preferredAdChoicesPosition")) {
                        String str6 = (String) map.get("preferredAdChoicesPosition");
                        if (!TextUtils.isEmpty(str6)) {
                            try {
                                aVar4.m72964c(Integer.parseInt(str6));
                            } catch (NumberFormatException e14) {
                                C19070s.m92446l().m57511l(e14, "OutOfContextTestingGmsgHandler.generateNativeAdOptionsBuilder.preferredAdChoicesPosition");
                            }
                        }
                    }
                    if (map.containsKey("customMuteThisAdRequested")) {
                        aVar4.m72966e(((String) map.get("customMuteThisAdRequested")).equals("1"));
                    }
                    C16769v c16769vM55512f = s62Var.m55512f();
                    if (c16769vM55512f != null) {
                        aVar4.m72969h(c16769vM55512f);
                    }
                    s62Var.m55518l(aVar4.m72962a());
                }
            }
            String str7 = (String) map.get(C11902a.f67838w);
            if (TextUtils.isEmpty(str7) || TextUtils.isEmpty(s62Var.m55507a())) {
                return;
            }
            if (str7.equals("load") && !TextUtils.isEmpty(s62Var.m55508b())) {
                this.f57866a.m54602b6(s62Var);
            } else if (str7.equals("show")) {
                this.f57866a.m54603c6(s62Var.m55507a());
            }
        }
    }
}
