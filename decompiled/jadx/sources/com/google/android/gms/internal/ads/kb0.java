package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import java.util.Map;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class kb0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final Context f51288a;

    /* JADX INFO: renamed from: b */
    public final Map f51289b;

    public kb0(Context context, Map map) {
        this.f51288a = context;
        this.f51289b = map;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        to0 to0VarM92438d = C19070s.m92438d();
        Context context = this.f51288a;
        if (to0VarM92438d.m56283b(context)) {
            String str = (String) map.get("eventName");
            String str2 = (String) map.get("eventId");
            int iHashCode = str.hashCode();
            if (iHashCode != 94399) {
                if (iHashCode != 94401) {
                    if (iHashCode == 94407 && str.equals("_ai")) {
                        C19070s.m92438d().m56294m(context, str2, (Map) this.f51289b.get("_ai"));
                        return;
                    }
                } else if (str.equals("_ac")) {
                    C19070s.m92438d().m56293l(context, str2, (Map) this.f51289b.get("_ac"));
                    return;
                }
            } else if (str.equals("_aa")) {
                C19070s.m92438d().m56296o(context, str2);
                return;
            }
            int i10 = C21183m1.f102850b;
            C0195o.m904c("logScionEvent gmsg contained unsupported eventName");
        }
    }
}
