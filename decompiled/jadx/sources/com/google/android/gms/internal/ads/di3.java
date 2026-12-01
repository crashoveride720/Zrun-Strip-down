package com.google.android.gms.internal.ads;

import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class di3 implements bi3 {

    /* JADX INFO: renamed from: a */
    public final bi3 f45970a;

    public di3(bi3 bi3Var) {
        this.f45970a = bi3Var;
    }

    @Override // com.google.android.gms.internal.ads.bi3
    /* JADX INFO: renamed from: a */
    public final JSONObject mo47004a(View view) {
        JSONObject jSONObjectM53892b = oi3.m53892b(0, 0, 0, 0);
        int iM55127b = ri3.m55127b();
        int i10 = iM55127b - 1;
        if (iM55127b == 0) {
            throw null;
        }
        try {
            jSONObjectM53892b.put("noOutputDevice", i10 == 0);
            return jSONObjectM53892b;
        } catch (JSONException e10) {
            pi3.m54286a("Error with setting output device status", e10);
            return jSONObjectM53892b;
        }
    }

    @Override // com.google.android.gms.internal.ads.bi3
    /* JADX INFO: renamed from: b */
    public final void mo47005b(View view, JSONObject jSONObject, ai3 ai3Var, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        lh3 lh3VarM52285a = lh3.m52285a();
        if (lh3VarM52285a != null) {
            Collection collectionM52290f = lh3VarM52285a.m52290f();
            int size = collectionM52290f.size();
            IdentityHashMap identityHashMap = new IdentityHashMap(size + size + 3);
            Iterator it = collectionM52290f.iterator();
            while (it.hasNext()) {
                View viewM48210i = ((dg3) it.next()).m48210i();
                if (viewM48210i != null && viewM48210i.isAttachedToWindow() && viewM48210i.isShown()) {
                    View view2 = viewM48210i;
                    while (true) {
                        if (view2 == null) {
                            View rootView = viewM48210i.getRootView();
                            if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                identityHashMap.put(rootView, rootView);
                                float z12 = rootView.getZ();
                                int size2 = arrayList.size();
                                while (size2 > 0) {
                                    int i10 = size2 - 1;
                                    if (((View) arrayList.get(i10)).getZ() <= z12) {
                                        break;
                                    } else {
                                        size2 = i10;
                                    }
                                }
                                arrayList.add(size2, rootView);
                                break;
                            }
                            break;
                        }
                        if (view2.getAlpha() == LlmConfig.TEMPERATURE_MIN) {
                            break;
                        }
                        Object parent = view2.getParent();
                        view2 = parent instanceof View ? (View) parent : null;
                    }
                }
            }
        }
        int size3 = arrayList.size();
        for (int i11 = 0; i11 < size3; i11++) {
            ai3Var.mo46271a((View) arrayList.get(i11), this.f45970a, jSONObject, false);
        }
    }
}
