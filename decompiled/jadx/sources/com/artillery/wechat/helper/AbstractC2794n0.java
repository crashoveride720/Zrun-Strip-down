package com.artillery.wechat.helper;

import android.content.Context;
import android.net.ConnectivityManager;
import p402j1.C14715a;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: com.artillery.wechat.helper.n0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2794n0 {
    /* JADX INFO: renamed from: a */
    public static final Boolean m12350a(Context context) {
        Object objM95611b;
        context.getClass();
        try {
            C20233o.a aVar = C20233o.f100018b;
            if (C14715a.m76420a(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                return null;
            }
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null) {
                return null;
            }
            objM95611b = C20233o.m95611b(Boolean.valueOf(connectivityManager.getActiveNetwork() != null));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        return (Boolean) (C20233o.m95616g(objM95611b) ? null : objM95611b);
    }
}
