package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public abstract class sv3 implements rv3 {

    /* JADX INFO: renamed from: a */
    public final String f56648a;

    /* JADX INFO: renamed from: b */
    public final String f56649b;

    /* JADX INFO: renamed from: c */
    public final ju3 f56650c;

    /* JADX INFO: renamed from: d */
    public final C9497to f56651d;

    /* JADX INFO: renamed from: e */
    public final y24 f56652e;

    public sv3(String str, String str2, C9497to c9497to, ju3 ju3Var, y24 y24Var) {
        this.f56648a = str;
        this.f56649b = str2;
        this.f56651d = c9497to;
        this.f56650c = ju3Var;
        this.f56652e = y24Var;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException;

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        try {
            this.f56652e.m58087a();
            Method methodMo51485a = this.f56650c.mo51485a(this.f56648a, this.f56649b);
            if (methodMo51485a != null) {
                mo47367a(methodMo51485a, this.f56651d);
            }
            this.f56652e.m58089c();
            return null;
        } catch (Throwable th2) {
            try {
                this.f56652e.m58088b(th2);
                throw th2;
            } catch (Throwable th3) {
                this.f56652e.m58089c();
                throw th3;
            }
        }
    }
}
