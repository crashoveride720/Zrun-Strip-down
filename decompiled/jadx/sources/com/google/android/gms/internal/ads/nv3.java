package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class nv3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public final Context f53534f;

    /* JADX INFO: renamed from: g */
    public final Map f53535g;

    public nv3(C9497to c9497to, ju3 ju3Var, Map map, Context context, a34 a34Var) {
        super("vNyRaB4zU49iDzJI9btlnJqCQsi6E6aIS+iXWanlIyAREoli+vP8FFBlQwxQKV4e", "7M9jM0waRvG3HUTqX6pvU9vQVA2SV4G9z9f3c0DPHGQ=", c9497to, ju3Var, a34Var.m46005a(UMErrorCode.E_UM_BE_NOT_MAINPROCESS));
        this.f53534f = context;
        this.f53535g = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        C9572vp c9572vp;
        Long lValueOf = -1L;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                Long l10 = (Long) method.invoke("", this.f53534f);
                if (l10 == null) {
                    throw null;
                }
                lValueOf = l10;
            } else {
                InterfaceFutureC16850n interfaceFutureC16850n = (InterfaceFutureC16850n) this.f53535g.get("gs");
                if (interfaceFutureC16850n != null && interfaceFutureC16850n.isDone() && (c9572vp = (C9572vp) interfaceFutureC16850n.get()) != null) {
                    lValueOf = Long.valueOf(c9572vp.m57107k1());
                }
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException unused2) {
        }
        synchronized (c9497to) {
            c9497to.m56249U(lValueOf.longValue());
        }
    }
}
