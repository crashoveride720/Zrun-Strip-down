package com.google.android.gms.common.internal;

import android.util.Log;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.n0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8697n0 {

    /* JADX INFO: renamed from: a */
    public Object f42339a;

    /* JADX INFO: renamed from: b */
    public boolean f42340b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC8669c f42341c;

    public AbstractC8697n0(AbstractC8669c abstractC8669c, Object obj) {
        Objects.requireNonNull(abstractC8669c);
        this.f42341c = abstractC8669c;
        this.f42339a = obj;
        this.f42340b = false;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo45775a(Object obj);

    /* JADX INFO: renamed from: b */
    public final void m45811b() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f42339a;
                if (this.f42340b) {
                    String string = toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 47);
                    sb2.append("Callback proxy ");
                    sb2.append(string);
                    sb2.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb2.toString());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (obj != null) {
            mo45775a(obj);
        }
        synchronized (this) {
            this.f42340b = true;
        }
        m45812c();
    }

    /* JADX INFO: renamed from: c */
    public final void m45812c() {
        m45813d();
        AbstractC8669c abstractC8669c = this.f42341c;
        synchronized (abstractC8669c.m45714X()) {
            abstractC8669c.m45714X().remove(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m45813d() {
        synchronized (this) {
            this.f42339a = null;
        }
    }
}
