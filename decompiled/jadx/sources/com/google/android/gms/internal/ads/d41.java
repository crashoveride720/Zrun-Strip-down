package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class d41 implements z21 {

    /* JADX INFO: renamed from: a */
    public final CookieManager f45715a;

    public d41(Context context) {
        this.f45715a = C19070s.m92444j().mo98860a(context);
    }

    @Override // com.google.android.gms.internal.ads.z21
    /* JADX INFO: renamed from: a */
    public final void mo46014a(Map map) {
        CookieManager cookieManager = this.f45715a;
        if (cookieManager == null) {
            return;
        }
        if (((String) map.get("clear")) == null) {
            String str = (String) map.get("cookie");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            cookieManager.setCookie((String) C19327a0.m93451c().m58502d(b40.f43471H1), str);
            return;
        }
        String str2 = (String) C19327a0.m93451c().m58502d(b40.f43471H1);
        String cookie = cookieManager.getCookie(str2);
        if (cookie != null) {
            List listM57268g = w64.m57262a(u54.m56421d(';')).m57268g(cookie);
            for (int i10 = 0; i10 < listM57268g.size(); i10++) {
                Iterator it = w64.m57262a(u54.m56421d('=')).m57267f((String) listM57268g.get(i10)).iterator();
                it.getClass();
                if (!it.hasNext()) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(0).length() + 70);
                    sb2.append("position (0) must be less than the number of elements that remained (");
                    sb2.append(0);
                    sb2.append(")");
                    throw new IndexOutOfBoundsException(sb2.toString());
                }
                cookieManager.setCookie(str2, String.valueOf((String) it.next()).concat(String.valueOf((String) C19327a0.m93451c().m58502d(b40.f44099r1))));
            }
        }
    }
}
