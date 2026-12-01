package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class t30 {

    /* JADX INFO: renamed from: a */
    public final List f56771a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final List f56772b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final List f56773c = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m55956a(s30 s30Var) {
        this.f56771a.add(s30Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m55957b(s30 s30Var) {
        this.f56772b.add(s30Var);
    }

    /* JADX INFO: renamed from: c */
    public final void m55958c(s30 s30Var) {
        this.f56773c.add(s30Var);
    }

    /* JADX INFO: renamed from: d */
    public final void m55959d(SharedPreferences.Editor editor, int i10, JSONObject jSONObject) {
        for (s30 s30Var : this.f56771a) {
            if (s30Var.m55434m() == 1) {
                s30Var.mo53254b(editor, s30Var.mo53255c(jSONObject));
            }
        }
        if (jSONObject != null) {
            editor.putString("flag_configuration", jSONObject.toString());
        } else {
            C0195o.m904c("Flag Json is null.");
        }
    }

    /* JADX INFO: renamed from: e */
    public final List m55960e() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f56772b.iterator();
        while (it.hasNext()) {
            String str = (String) C19327a0.m93451c().m58502d((s30) it.next());
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        arrayList.addAll(c40.m47589a());
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final List m55961f() {
        List listM55960e = m55960e();
        Iterator it = this.f56773c.iterator();
        while (it.hasNext()) {
            String str = (String) C19327a0.m93451c().m58502d((s30) it.next());
            if (!TextUtils.isEmpty(str)) {
                listM55960e.add(str);
            }
        }
        listM55960e.addAll(c40.m47590b());
        return listM55960e;
    }
}
