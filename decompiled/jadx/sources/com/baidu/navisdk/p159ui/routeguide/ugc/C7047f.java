package com.baidu.navisdk.p159ui.routeguide.ugc;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ugc.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7047f {

    /* JADX INFO: renamed from: c */
    private static volatile C7047f f34320c;

    /* JADX INFO: renamed from: a */
    private C7048g f34321a;

    /* JADX INFO: renamed from: b */
    private HashMap<Integer, String> f34322b;

    private C7047f(Context context) {
        this.f34321a = new C7048g(context, "ugc_verify_freq");
        HashMap<Integer, String> map = new HashMap<>();
        this.f34322b = map;
        map.put(110, "road_build");
        this.f34322b.put(5015, "may_be_stopped");
        this.f34322b.put(5012, "abnormal_gate");
        this.f34322b.put(128, "common_verify");
    }

    /* JADX INFO: renamed from: a */
    public static C7047f m37564a(Context context) {
        if (f34320c == null) {
            f34320c = new C7047f(context);
        }
        return f34320c;
    }

    /* JADX INFO: renamed from: a */
    public String m37565a(int i10) {
        return this.f34322b.get(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: a */
    public void m37566a(String str) {
        C7048g c7048g = this.f34321a;
        if (c7048g != null) {
            c7048g.m37567a(str);
        }
    }
}
