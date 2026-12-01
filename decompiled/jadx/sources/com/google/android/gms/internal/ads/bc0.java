package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.Map;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import p657ud.C19070s;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class bc0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final Context f44395a;

    public bc0(Context context) {
        this.f44395a = context;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        if (!map.containsKey(TextBundle.TEXT_ENTRY) || TextUtils.isEmpty((CharSequence) map.get(TextBundle.TEXT_ENTRY))) {
            return;
        }
        C21183m1.m98902k("Opening Share Sheet with text: ".concat(String.valueOf((String) map.get(TextBundle.TEXT_ENTRY))));
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", (String) map.get(TextBundle.TEXT_ENTRY));
        if (map.containsKey(MessageBundle.TITLE_ENTRY)) {
            intent.putExtra("android.intent.extra.TITLE", (String) map.get(MessageBundle.TITLE_ENTRY));
        }
        try {
            C19070s.m92441g();
            C21148d2.m98847y(this.f44395a, intent);
        } catch (RuntimeException e10) {
            C0195o.m908g("Failed to open Share Sheet", e10);
            C19070s.m92446l().m57511l(e10, "ShareSheetGmsgHandler.onGmsg");
        }
    }
}
