package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.Bundle;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21183m1;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class s90 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final t90 f56310a;

    public s90(t90 t90Var) {
        this.f56310a = t90Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        if (this.f56310a == null) {
            return;
        }
        String str = (String) map.get("name");
        if (str == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m906e("Ad metadata with no name parameter.");
            str = "";
        }
        Bundle bundleM98962l = null;
        if (map.containsKey("info")) {
            try {
                bundleM98962l = C21195q0.m98962l(new JSONObject((String) map.get("info")));
            } catch (JSONException e10) {
                int i11 = C21183m1.f102850b;
                C0195o.m905d("Failed to convert ad metadata to JSON.", e10);
            }
        }
        if (bundleM98962l != null) {
            this.f56310a.mo47973H(str, bundleM98962l);
        } else {
            int i12 = C21183m1.f102850b;
            C0195o.m904c("Failed to convert ad metadata to Bundle.");
        }
    }
}
