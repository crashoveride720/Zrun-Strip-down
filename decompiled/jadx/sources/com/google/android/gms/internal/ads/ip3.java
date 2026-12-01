package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import java.util.List;
import java.util.concurrent.ExecutorService;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class ip3 {

    /* JADX INFO: renamed from: b */
    public static final Object f50022b = new Object();

    /* JADX INFO: renamed from: c */
    public static ip3 f50023c;

    /* JADX INFO: renamed from: a */
    public final gp3 f50024a;

    public ip3(Context context, ExecutorService executorService, np3 np3Var) {
        wp3 wp3Var = new wp3(null);
        wp3Var.m57528b(context);
        wp3Var.m57527a(executorService);
        wp3Var.m57529c(np3Var);
        this.f50024a = (gp3) ((vp3) wp3Var.mo51449k()).f58689L.mo45900p();
    }

    /* JADX INFO: renamed from: a */
    public static ip3 m50803a(Context context, ExecutorService executorService, np3 np3Var) {
        ip3 ip3Var;
        synchronized (f50022b) {
            try {
                if (f50023c == null) {
                    f50023c = new ip3(context, executorService, np3Var);
                }
                ip3Var = f50023c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ip3Var;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m50804b() {
        return this.f50024a.m49824a();
    }

    /* JADX INFO: renamed from: c */
    public final String m50805c(Context context) {
        return this.f50024a.m49825b(context);
    }

    /* JADX INFO: renamed from: d */
    public final String m50806d(Context context, String str, View view, Activity activity) {
        return this.f50024a.m49826c(context, null, view, activity);
    }

    /* JADX INFO: renamed from: e */
    public final String m50807e(Context context, String str, View view, Activity activity) {
        return this.f50024a.m49827d(context, str, view, null);
    }

    /* JADX INFO: renamed from: f */
    public final void m50808f(List list) {
        this.f50024a.m49828e(list);
    }

    /* JADX INFO: renamed from: g */
    public final void m50809g(InputEvent inputEvent) {
        this.f50024a.m49829f(inputEvent);
    }

    /* JADX INFO: renamed from: h */
    public final int m50810h() {
        return this.f50024a.m49833j();
    }
}
