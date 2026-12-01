package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class dj3 implements ai3 {

    /* JADX INFO: renamed from: h */
    public static final dj3 f45983h = new dj3();

    /* JADX INFO: renamed from: i */
    public static final Handler f45984i = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: j */
    public static Handler f45985j = null;

    /* JADX INFO: renamed from: k */
    public static final Runnable f45986k = new zi3();

    /* JADX INFO: renamed from: l */
    public static final Runnable f45987l = new aj3();

    /* JADX INFO: renamed from: b */
    public int f45989b;

    /* JADX INFO: renamed from: g */
    public long f45994g;

    /* JADX INFO: renamed from: a */
    public final List f45988a = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final List f45990c = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final wi3 f45992e = new wi3();

    /* JADX INFO: renamed from: d */
    public final ci3 f45991d = new ci3();

    /* JADX INFO: renamed from: f */
    public final xi3 f45993f = new xi3(new gj3());

    /* JADX INFO: renamed from: b */
    public static dj3 m48245b() {
        return f45983h;
    }

    /* JADX INFO: renamed from: k */
    public static final void m48249k() {
        Handler handler = f45985j;
        if (handler != null) {
            handler.removeCallbacks(f45987l);
            f45985j = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.ai3
    /* JADX INFO: renamed from: a */
    public final void mo46271a(View view, bi3 bi3Var, JSONObject jSONObject, boolean z10) {
        wi3 wi3Var;
        int iM57430l;
        boolean z11;
        int i10;
        if (ti3.m56151a(view) != null || (iM57430l = (wi3Var = this.f45992e).m57430l(view)) == 3) {
            return;
        }
        JSONObject jSONObjectMo47004a = bi3Var.mo47004a(view);
        oi3.m53895e(jSONObject, jSONObjectMo47004a);
        String strM57425g = wi3Var.m57425g(view);
        if (strM57425g != null) {
            oi3.m53894d(jSONObjectMo47004a, strM57425g);
            try {
                jSONObjectMo47004a.put("hasWindowFocus", Boolean.valueOf(this.f45992e.m57428j(view)));
            } catch (JSONException e10) {
                pi3.m54286a("Error with setting has window focus", e10);
            }
            boolean zM57429k = this.f45992e.m57429k(strM57425g);
            Object objValueOf = Boolean.valueOf(zM57429k);
            if (zM57429k) {
                try {
                    jSONObjectMo47004a.put("isPipActive", objValueOf);
                } catch (JSONException e11) {
                    pi3.m54286a("Error with setting is picture-in-picture active", e11);
                }
            }
            this.f45992e.m57424f();
        } else {
            ui3 ui3VarM57427i = wi3Var.m57427i(view);
            if (ui3VarM57427i != null) {
                oh3 oh3VarM56602b = ui3VarM57427i.m56602b();
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayListM56603c = ui3VarM57427i.m56603c();
                int size = arrayListM56603c.size();
                for (int i11 = 0; i11 < size; i11++) {
                    jSONArray.put((String) arrayListM56603c.get(i11));
                }
                try {
                    jSONObjectMo47004a.put("isFriendlyObstructionFor", jSONArray);
                    jSONObjectMo47004a.put("friendlyObstructionClass", oh3VarM56602b.m53883b());
                    jSONObjectMo47004a.put("friendlyObstructionPurpose", oh3VarM56602b.m53884c());
                    jSONObjectMo47004a.put("friendlyObstructionReason", oh3VarM56602b.m53885d());
                } catch (JSONException e12) {
                    pi3.m54286a("Error with setting friendly obstruction", e12);
                }
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z12 = z10 || z11;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (iM57430l == 1) {
                    HashMap map = new HashMap();
                    for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                        View childAt = viewGroup.getChildAt(i12);
                        ArrayList arrayList = (ArrayList) map.get(Float.valueOf(childAt.getZ()));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            map.put(Float.valueOf(childAt.getZ()), arrayList);
                        }
                        arrayList.add(childAt);
                    }
                    ArrayList arrayList2 = new ArrayList(map.keySet());
                    Collections.sort(arrayList2);
                    int size2 = arrayList2.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        ArrayList arrayList3 = (ArrayList) map.get((Float) arrayList2.get(i13));
                        int size3 = arrayList3.size();
                        int i14 = 0;
                        while (true) {
                            i10 = i13 + 1;
                            if (i14 < size3) {
                                mo46271a((View) arrayList3.get(i14), bi3Var, jSONObjectMo47004a, z12);
                                i14++;
                            }
                        }
                        i13 = i10;
                    }
                } else {
                    for (int i15 = 0; i15 < viewGroup.getChildCount(); i15++) {
                        mo46271a(viewGroup.getChildAt(i15), bi3Var, jSONObjectMo47004a, z12);
                    }
                }
            }
        }
        this.f45989b++;
    }

    /* JADX INFO: renamed from: c */
    public final void m48250c() {
        if (f45985j == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f45985j = handler;
            handler.post(f45986k);
            f45985j.postDelayed(f45987l, 200L);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m48251d() {
        m48249k();
        this.f45988a.clear();
        f45984i.post(new yi3(this));
    }

    /* JADX INFO: renamed from: e */
    public final void m48252e() {
        m48249k();
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m48253f() {
        dj3 dj3Var;
        this.f45989b = 0;
        this.f45990c.clear();
        for (dg3 dg3Var : lh3.m52285a().m52290f()) {
        }
        this.f45994g = System.nanoTime();
        wi3 wi3Var = this.f45992e;
        wi3Var.m57422d();
        ci3 ci3Var = this.f45991d;
        long jNanoTime = System.nanoTime();
        bi3 bi3VarM47802a = ci3Var.m47802a();
        if (wi3Var.m57420b().size() > 0) {
            for (String str : wi3Var.m57420b()) {
                JSONObject jSONObjectMo47004a = bi3VarM47802a.mo47004a(null);
                View viewM57426h = wi3Var.m57426h(str);
                bi3 bi3VarM47803b = ci3Var.m47803b();
                String strM57421c = wi3Var.m57421c(str);
                if (strM57421c != null) {
                    JSONObject jSONObjectMo47004a2 = bi3VarM47803b.mo47004a(viewM57426h);
                    oi3.m53894d(jSONObjectMo47004a2, str);
                    try {
                        jSONObjectMo47004a2.put("notVisibleReason", strM57421c);
                    } catch (JSONException e10) {
                        pi3.m54286a("Error with setting not visible reason", e10);
                    }
                    oi3.m53895e(jSONObjectMo47004a, jSONObjectMo47004a2);
                }
                oi3.m53896f(jSONObjectMo47004a);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                this.f45993f.m57864b(jSONObjectMo47004a, hashSet, jNanoTime);
            }
        }
        wi3 wi3Var2 = this.f45992e;
        if (wi3Var2.m57419a().size() > 0) {
            JSONObject jSONObjectMo47004a3 = bi3VarM47802a.mo47004a(null);
            dj3Var = this;
            bi3VarM47802a.mo47005b(null, jSONObjectMo47004a3, dj3Var, true, false);
            oi3.m53896f(jSONObjectMo47004a3);
            dj3Var.f45993f.m57863a(jSONObjectMo47004a3, wi3Var2.m57419a(), jNanoTime);
        } else {
            dj3Var = this;
            dj3Var.f45993f.m57865c();
        }
        wi3Var2.m57423e();
        System.nanoTime();
        List<cj3> list = dj3Var.f45988a;
        if (list.size() > 0) {
            for (cj3 cj3Var : list) {
                cj3Var.m47813p();
                if (cj3Var instanceof bj3) {
                    ((bj3) cj3Var).m47010k();
                }
            }
        }
        wh3.m57405a().m57407c();
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ xi3 m48254h() {
        return this.f45993f;
    }
}
