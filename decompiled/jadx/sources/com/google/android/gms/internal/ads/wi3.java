package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class wi3 {

    /* JADX INFO: renamed from: a */
    public final HashMap f59098a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f59099b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f59100c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashSet f59101d = new HashSet();

    /* JADX INFO: renamed from: e */
    public final HashSet f59102e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final HashSet f59103f = new HashSet();

    /* JADX INFO: renamed from: g */
    public final HashMap f59104g = new HashMap();

    /* JADX INFO: renamed from: h */
    public final HashSet f59105h = new HashSet();

    /* JADX INFO: renamed from: i */
    public final Map f59106i = new WeakHashMap();

    /* JADX INFO: renamed from: j */
    public boolean f59107j;

    /* JADX INFO: renamed from: a */
    public final HashSet m57419a() {
        return this.f59102e;
    }

    /* JADX INFO: renamed from: b */
    public final HashSet m57420b() {
        return this.f59103f;
    }

    /* JADX INFO: renamed from: c */
    public final String m57421c(String str) {
        return (String) this.f59104g.get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final void m57422d() {
        String str;
        Activity activity;
        Boolean bool;
        lh3 lh3VarM52285a = lh3.m52285a();
        if (lh3VarM52285a != null) {
            for (dg3 dg3Var : lh3VarM52285a.m52290f()) {
                View viewM48210i = dg3Var.m48210i();
                if (dg3Var.m48211j()) {
                    String strM48209h = dg3Var.m48209h();
                    if (viewM48210i != null) {
                        Context context = viewM48210i.getContext();
                        while (true) {
                            str = null;
                            if (!(context instanceof ContextWrapper)) {
                                activity = null;
                                break;
                            } else {
                                if (context instanceof Activity) {
                                    activity = (Activity) context;
                                    break;
                                }
                                context = ((ContextWrapper) context).getBaseContext();
                            }
                        }
                        boolean zIsInPictureInPictureMode = activity != null ? activity.isInPictureInPictureMode() : false;
                        if (zIsInPictureInPictureMode) {
                            this.f59105h.add(strM48209h);
                        }
                        if (viewM48210i.isAttachedToWindow()) {
                            boolean zHasWindowFocus = viewM48210i.hasWindowFocus();
                            Map map = this.f59106i;
                            if (zHasWindowFocus) {
                                map.remove(viewM48210i);
                                bool = Boolean.FALSE;
                            } else if (map.containsKey(viewM48210i)) {
                                bool = (Boolean) map.get(viewM48210i);
                            } else {
                                bool = Boolean.FALSE;
                                map.put(viewM48210i, bool);
                            }
                            if (!bool.booleanValue() || zIsInPictureInPictureMode) {
                                HashSet hashSet = new HashSet();
                                View view = viewM48210i;
                                while (true) {
                                    if (view == null) {
                                        this.f59101d.addAll(hashSet);
                                        break;
                                    }
                                    String strM56151a = ti3.m56151a(view);
                                    if (strM56151a != null) {
                                        str = strM56151a;
                                        break;
                                    } else {
                                        hashSet.add(view);
                                        Object parent = view.getParent();
                                        view = parent instanceof View ? (View) parent : null;
                                    }
                                }
                            } else {
                                str = "noWindowFocus";
                            }
                        } else {
                            str = "notAttached";
                        }
                        if (str == null) {
                            this.f59102e.add(strM48209h);
                            this.f59098a.put(viewM48210i, strM48209h);
                            for (oh3 oh3Var : dg3Var.m48207f()) {
                                View view2 = (View) oh3Var.m53882a().get();
                                if (view2 != null) {
                                    HashMap map2 = this.f59099b;
                                    ui3 ui3Var = (ui3) map2.get(view2);
                                    if (ui3Var != null) {
                                        ui3Var.m56601a(dg3Var.m48209h());
                                    } else {
                                        map2.put(view2, new ui3(oh3Var, dg3Var.m48209h()));
                                    }
                                }
                            }
                        } else if (str != "noWindowFocus") {
                            this.f59103f.add(strM48209h);
                            this.f59100c.put(strM48209h, viewM48210i);
                            this.f59104g.put(strM48209h, str);
                        }
                    } else {
                        this.f59103f.add(strM48209h);
                        this.f59104g.put(strM48209h, "noAdView");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m57423e() {
        this.f59098a.clear();
        this.f59099b.clear();
        this.f59100c.clear();
        this.f59101d.clear();
        this.f59102e.clear();
        this.f59103f.clear();
        this.f59104g.clear();
        this.f59107j = false;
        this.f59105h.clear();
    }

    /* JADX INFO: renamed from: f */
    public final void m57424f() {
        this.f59107j = true;
    }

    /* JADX INFO: renamed from: g */
    public final String m57425g(View view) {
        HashMap map = this.f59098a;
        if (map.size() == 0) {
            return null;
        }
        String str = (String) map.get(view);
        if (str != null) {
            map.remove(view);
        }
        return str;
    }

    /* JADX INFO: renamed from: h */
    public final View m57426h(String str) {
        return (View) this.f59100c.get(str);
    }

    /* JADX INFO: renamed from: i */
    public final ui3 m57427i(View view) {
        HashMap map = this.f59099b;
        ui3 ui3Var = (ui3) map.get(view);
        if (ui3Var != null) {
            map.remove(view);
        }
        return ui3Var;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m57428j(View view) {
        Map map = this.f59106i;
        if (!map.containsKey(view)) {
            return true;
        }
        map.put(view, Boolean.TRUE);
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m57429k(String str) {
        return this.f59105h.contains(str);
    }

    /* JADX INFO: renamed from: l */
    public final int m57430l(View view) {
        if (this.f59101d.contains(view)) {
            return 1;
        }
        return this.f59107j ? 2 : 3;
    }
}
