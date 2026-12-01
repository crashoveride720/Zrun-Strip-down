package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zo0 {

    /* JADX INFO: renamed from: a */
    public final Map f61188a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final List f61189b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final Context f61190c;

    /* JADX INFO: renamed from: d */
    public final mo0 f61191d;

    public zo0(Context context, mo0 mo0Var) {
        this.f61190c = context;
        this.f61191d = mo0Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m58755a(xo0 xo0Var) {
        this.f61189b.add(xo0Var);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m58756b(String str) {
        try {
            Map map = this.f61188a;
            if (map.containsKey(str)) {
                return;
            }
            boolean zEquals = Objects.equals(str, "__default__");
            Context context = this.f61190c;
            SharedPreferences defaultSharedPreferences = zEquals ? PreferenceManager.getDefaultSharedPreferences(context) : context.getSharedPreferences(str, 0);
            wo0 wo0Var = new wo0(this, str);
            map.put(str, wo0Var);
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(wo0Var);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m58757c(Map map, SharedPreferences sharedPreferences, String str, String str2) {
        if (map.containsKey(str) && ((Set) map.get(str)).contains(str2)) {
            this.f61191d.m53041b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List m58758d() {
        return this.f61189b;
    }
}
