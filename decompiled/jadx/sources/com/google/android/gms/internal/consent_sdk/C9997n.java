package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p641te.C18881c;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.n */
/* JADX INFO: loaded from: classes4.dex */
public final class C9997n {

    /* JADX INFO: renamed from: a */
    public final Context f61960a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference f61961b = new AtomicReference();

    /* JADX INFO: renamed from: c */
    public final AtomicReference f61962c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    public final AtomicReference f61963d = new AtomicReference();

    /* JADX INFO: renamed from: e */
    public final AtomicReference f61964e = new AtomicReference();

    /* JADX INFO: renamed from: f */
    public final AtomicReference f61965f = new AtomicReference();

    /* JADX INFO: renamed from: g */
    public final AtomicReference f61966g = new AtomicReference();

    public C9997n(Application application) {
        this.f61960a = application.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final Object m59204a(String str) {
        Object obj;
        AtomicReference atomicReference = this.f61965f;
        if (atomicReference.get() == null || (obj = ((Bundle) atomicReference.get()).get(str)) == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m59205b(Context context) {
        AtomicReference atomicReference = this.f61965f;
        if (atomicReference.get() == null) {
            try {
                atomicReference.set(C18881c.m91789a(context).m91784c(context.getPackageName(), 128).metaData);
            } catch (PackageManager.NameNotFoundException | NullPointerException e10) {
                Log.w("UserMessagingPlatform", "Failed to get metadata. ", e10);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m59206c(Map map) {
        Log.d("UserMessagingPlatform", "Update Firebase: ".concat(map.toString()));
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            try {
                map2.put((Enum) ((Method) this.f61964e.get()).invoke(null, str), (Enum) ((Method) this.f61963d.get()).invoke(null, map.get(str)));
            } catch (Exception e10) {
                Log.w("UserMessagingPlatform", "Failed to invoke the Firebase static method.", e10);
            }
        }
        AtomicReference atomicReference = this.f61962c;
        if (atomicReference.get() == null || map2.isEmpty()) {
            return;
        }
        try {
            ((Method) atomicReference.get()).invoke(this.f61961b.get(), map2);
        } catch (Exception e11) {
            Log.w("UserMessagingPlatform", "Failed to invoke Firebase method. ", e11);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m59207d() {
        AtomicReference atomicReference = this.f61966g;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        Context context = this.f61960a;
        if (context == null) {
            atomicReference.set(Boolean.FALSE);
            return false;
        }
        try {
            Class<?> cls = Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
            this.f61961b.set(cls.getDeclaredMethod("getInstance", Context.class).invoke(null, context));
            this.f61962c.set(cls.getDeclaredMethod("setConsent", Map.class));
            Class<?> cls2 = Class.forName("com.google.firebase.analytics.FirebaseAnalytics$ConsentStatus");
            Class<?> cls3 = Class.forName("com.google.firebase.analytics.FirebaseAnalytics$ConsentType");
            Method declaredMethod = cls2.getDeclaredMethod("valueOf", String.class);
            Method declaredMethod2 = cls3.getDeclaredMethod("valueOf", String.class);
            this.f61963d.set(declaredMethod);
            this.f61964e.set(declaredMethod2);
            this.f61966g.set(Boolean.TRUE);
            return true;
        } catch (Exception e10) {
            Log.w("UserMessagingPlatform", "No Firebase class found. ", e10);
            this.f61966g.set(Boolean.FALSE);
            return false;
        }
    }
}
