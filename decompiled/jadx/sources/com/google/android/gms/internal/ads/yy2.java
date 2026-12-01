package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class yy2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final List f60606a;

    public yy2(List list) {
        this.f60606a = list;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        try {
            ((JSONObject) obj).put("eid", TextUtils.join(SystemInfoUtil.COMMA, this.f60606a));
        } catch (JSONException unused) {
            C21183m1.m98902k("Failed putting experiment ids.");
        }
    }
}
