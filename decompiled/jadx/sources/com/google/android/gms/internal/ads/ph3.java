package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class ph3 {

    /* JADX INFO: renamed from: b */
    public static final Pattern f54492b = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* JADX INFO: renamed from: a */
    public final List f54493a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final List m54267a() {
        return this.f54493a;
    }

    /* JADX INFO: renamed from: b */
    public final void m54268b(View view, jg3 jg3Var, String str) {
        oh3 oh3Var;
        if (view == null) {
            C16412h0.m82600a("FriendlyObstruction is null");
            return;
        }
        if (!f54492b.matcher("Ad overlay").matches()) {
            C16412h0.m82600a("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            return;
        }
        List list = this.f54493a;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                oh3Var = null;
                break;
            }
            oh3Var = (oh3) it.next();
        } while (oh3Var.m53882a().get() != view);
        if (oh3Var == null) {
            list.add(new oh3(view, jg3Var, "Ad overlay"));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m54269c() {
        this.f54493a.clear();
    }
}
