package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.Base64;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class cv2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final Map f45556a;

    public cv2(Map map) {
        this.f45556a = map;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        Map map = this.f45556a;
        if (map.isEmpty()) {
            return;
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43802a9)).booleanValue()) {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry entry : map.entrySet()) {
                ArrayDeque arrayDeque = (ArrayDeque) entry.getValue();
                if (!arrayDeque.isEmpty()) {
                    r32 r32Var = (r32) entry.getKey();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", r32Var.mo52612a());
                        jSONObject.put("event_type", r32Var.mo52613b());
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator it = arrayDeque.iterator();
                        while (it.hasNext()) {
                            jSONArray2.put((Long) it.next());
                        }
                        jSONObject.put("timestamps", jSONArray2);
                        jSONArray.put(jSONObject);
                    } catch (JSONException e10) {
                        C21183m1.m98903l("Failed putting the on-device storage record.", e10);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                bundle.putString("on_device_storage_records", jSONArray.toString());
                return;
            }
            return;
        }
        Map map2 = this.f45556a;
        vg4 vg4VarM58217g0 = yg4.m58217g0();
        for (Map.Entry entry2 : map2.entrySet()) {
            ArrayDeque arrayDeque2 = (ArrayDeque) entry2.getValue();
            if (!arrayDeque2.isEmpty()) {
                r32 r32Var2 = (r32) entry2.getKey();
                int iM55663a = sg4.m55663a(r32Var2.mo52613b());
                if (iM55663a != 0) {
                    tg4 tg4VarM56592f0 = ug4.m56592f0();
                    tg4VarM56592f0.m56133A(r32Var2.mo52612a());
                    tg4VarM56592f0.m56134B(iM55663a);
                    ug4 ug4Var = (ug4) tg4VarM56592f0.m48133v();
                    wg4 wg4VarM57846f0 = xg4.m57846f0();
                    wg4VarM57846f0.m57402A(ug4Var);
                    wg4VarM57846f0.m57403B(arrayDeque2);
                    vg4VarM58217g0.m56970A(wg4VarM57846f0);
                }
            }
        }
        yg4 yg4Var = (yg4) vg4VarM58217g0.m48133v();
        if (yg4Var.m58219f0() > 0) {
            bundle.putString("ods", Base64.encodeToString(yg4Var.m51687e(), 11));
        }
    }
}
