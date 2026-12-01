package com.baidu.p055ar;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.ar.at */
/* JADX INFO: loaded from: classes.dex */
public class C2957at extends BroadcastReceiver {
    private static final String TAG = "at";

    /* JADX INFO: renamed from: hZ */
    private static boolean f14107hZ = false;

    /* JADX INFO: renamed from: ia */
    private static C2958au.a f14108ia;

    /* JADX INFO: renamed from: ib */
    private static ArrayList<InterfaceC2940aq> f14109ib = new ArrayList<>();

    /* JADX INFO: renamed from: ic */
    private static volatile BroadcastReceiver f14110ic;

    /* JADX INFO: renamed from: a */
    public static void m13017a(InterfaceC2940aq interfaceC2940aq) {
        if (f14109ib == null) {
            f14109ib = new ArrayList<>();
        }
        f14109ib.add(interfaceC2940aq);
    }

    /* JADX INFO: renamed from: b */
    public static void m13018b(InterfaceC2940aq interfaceC2940aq) {
        ArrayList<InterfaceC2940aq> arrayList = f14109ib;
        if (arrayList == null || !arrayList.contains(interfaceC2940aq)) {
            return;
        }
        f14109ib.remove(interfaceC2940aq);
    }

    /* JADX INFO: renamed from: bf */
    private static BroadcastReceiver m13019bf() {
        if (f14110ic == null) {
            synchronized (C2957at.class) {
                try {
                    if (f14110ic == null) {
                        f14110ic = new C2957at();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14110ic;
    }

    /* JADX INFO: renamed from: bg */
    public static boolean m13020bg() {
        return f14107hZ;
    }

    /* JADX INFO: renamed from: bh */
    private void m13021bh() {
        if (f14109ib.isEmpty()) {
            return;
        }
        int size = f14109ib.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC2940aq interfaceC2940aq = f14109ib.get(i10);
            if (interfaceC2940aq != null) {
                if (m13020bg()) {
                    interfaceC2940aq.mo12895a(f14108ia);
                } else {
                    interfaceC2940aq.mo12896aL();
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m13022c(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.baidu.ar.baiduarsdk.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.getApplicationContext().registerReceiver(m13019bf(), intentFilter);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        f14110ic = this;
        if ("android.net.conn.CONNECTIVITY_CHANGE".equalsIgnoreCase(intent.getAction()) || "com.baidu.ar.baiduarsdk.CONNECTIVITY_CHANGE".equalsIgnoreCase(intent.getAction())) {
            if (C2958au.m13023d(context)) {
                Log.e(getClass().getName(), "<--- network connected --->");
                f14107hZ = true;
                f14108ia = C2958au.m13024e(context);
            } else {
                Log.e(getClass().getName(), "<--- network disconnected --->");
                f14107hZ = false;
            }
            m13021bh();
        }
    }
}
