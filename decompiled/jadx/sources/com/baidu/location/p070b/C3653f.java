package com.baidu.location.p070b;

import android.os.Bundle;

/* JADX INFO: renamed from: com.baidu.location.b.f */
/* JADX INFO: loaded from: classes2.dex */
public class C3653f {

    /* JADX INFO: renamed from: a */
    private static Object f17071a = new Object();

    /* JADX INFO: renamed from: b */
    private static C3653f f17072b;

    /* JADX INFO: renamed from: c */
    private int f17073c = -1;

    /* JADX INFO: renamed from: a */
    public void m15838a(int i10, int i11, String str) {
        if (i11 != this.f17073c) {
            this.f17073c = i11;
            Bundle bundle = new Bundle();
            bundle.putInt("loctype", i10);
            bundle.putInt("diagtype", i11);
            bundle.putByteArray("diagmessage", str.getBytes());
            C3649b.m15771a().m15778a(bundle, 303);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3653f m15837a() {
        C3653f c3653f;
        synchronized (f17071a) {
            try {
                if (f17072b == null) {
                    f17072b = new C3653f();
                }
                c3653f = f17072b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3653f;
    }
}
