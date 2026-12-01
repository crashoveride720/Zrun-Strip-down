package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.umeng.analytics.pro.C11807bt;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import se.C18465d;

/* JADX INFO: loaded from: classes4.dex */
public final class yl0 extends vl0 {

    /* JADX INFO: renamed from: b */
    public final Context f60332b;

    /* JADX INFO: renamed from: c */
    public SharedPreferences f60333c;

    /* JADX INFO: renamed from: d */
    public final gf0 f60334d;

    /* JADX INFO: renamed from: e */
    public final VersionInfoParcel f60335e;

    /* JADX INFO: renamed from: g */
    public final Executor f60337g;

    /* JADX INFO: renamed from: a */
    public final Object f60331a = new Object();

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f60336f = new AtomicBoolean(false);

    public yl0(Context context, gf0 gf0Var, VersionInfoParcel versionInfoParcel, Executor executor) {
        this.f60332b = context.getApplicationContext();
        this.f60335e = versionInfoParcel;
        this.f60334d = gf0Var;
        this.f60337g = executor;
    }

    /* JADX INFO: renamed from: c */
    public static JSONObject m58272c(Context context, VersionInfoParcel versionInfoParcel) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (((Boolean) e60.f46778f.m53280e()).booleanValue()) {
                jSONObject.put(C11807bt.f67107o, context.getPackageName());
            }
            jSONObject.put("js", versionInfoParcel.afmaVersion);
            jSONObject.put("mf", e60.f46779g.m53280e());
            jSONObject.put("cl", "982601081");
            jSONObject.put("rapid_rc", "dev");
            jSONObject.put("rapid_rollup", "HEAD");
            jSONObject.put("admob_module_version", 12451001);
            jSONObject.put("dynamite_local_version", ModuleDescriptor.MODULE_VERSION);
            jSONObject.put("dynamite_version", DynamiteModule.m45865c(context, ModuleDescriptor.MODULE_ID));
            jSONObject.put("container_version", 12451000);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.vl0
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo56997a() {
        synchronized (this.f60331a) {
            try {
                if (this.f60333c == null) {
                    this.f60333c = this.f60332b.getSharedPreferences("google_ads_flags_meta", 0);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        SharedPreferences sharedPreferences = this.f60333c;
        if (C19070s.m92449o().mo89628b() - (sharedPreferences != null ? sharedPreferences.getLong("js_last_update", 0L) : 0L) < ((Long) e60.f46780h.m53280e()).longValue()) {
            return jf4.m51318a(null);
        }
        return jf4.m51328k(this.f60334d.mo49707b(m58272c(this.f60332b, this.f60335e)), new x54() { // from class: com.google.android.gms.internal.ads.wl0
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                this.f59165a.m58274e((JSONObject) obj);
                return null;
            }
        }, ((Boolean) e60.f46785m.m53280e()).booleanValue() ? this.f60337g : kq0.f51524h);
    }

    @Override // com.google.android.gms.internal.ads.vl0
    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n mo56998b() {
        if (!((Boolean) e60.f46773a.m53280e()).booleanValue()) {
            return mo56997a();
        }
        if (!this.f60336f.compareAndSet(false, true)) {
            return jf4.m51319b();
        }
        InterfaceFutureC16850n interfaceFutureC16850nMo56997a = mo56997a();
        interfaceFutureC16850nMo56997a.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.xl0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f59794a.m58273d();
            }
        }, kq0.f51524h);
        return interfaceFutureC16850nMo56997a;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m58273d() {
        this.f60336f.set(false);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Void m58274e(JSONObject jSONObject) {
        s30 s30Var = b40.f43792a;
        C19327a0.m93449a();
        Context context = this.f60332b;
        SharedPreferences sharedPreferencesM56413b = u30.m56413b(context);
        if (sharedPreferencesM56413b == null) {
            return null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesM56413b.edit();
        Objects.requireNonNull(C19327a0.m93450b());
        int i10 = u50.f57778a;
        C19327a0.m93450b().m55959d(editorEdit, 1, jSONObject);
        if ((((Boolean) e60.f46787o.m53280e()).booleanValue() || ((Boolean) e60.f46788p.m53280e()).booleanValue()) && !C18465d.m89626a()) {
            C19327a0.m93449a();
            editorEdit.apply();
        } else {
            C19327a0.m93449a();
            editorEdit.commit();
        }
        if (((Boolean) e60.f46777e.m53280e()).booleanValue() && !TextUtils.equals(context.getPackageName(), "com.google.android.gms")) {
            C19327a0.m93449a();
            SharedPreferences sharedPreferencesM56412a = u30.m56412a(context);
            if (sharedPreferencesM56412a != null) {
                SharedPreferences.Editor editorEdit2 = sharedPreferencesM56412a.edit();
                C19327a0.m93450b();
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next.startsWith("adapter:")) {
                        try {
                            jSONObject2.put(next, jSONObject.get(next));
                        } catch (JSONException unused) {
                        }
                    }
                }
                editorEdit2.putString("flag_configuration", jSONObject2.toString());
                editorEdit2.apply();
            }
        }
        SharedPreferences sharedPreferences = this.f60333c;
        if (sharedPreferences == null) {
            return null;
        }
        sharedPreferences.edit().putLong("js_last_update", C19070s.m92449o().mo89628b()).apply();
        return null;
    }
}
