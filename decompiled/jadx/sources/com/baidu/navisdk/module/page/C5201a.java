package com.baidu.navisdk.module.page;

import android.os.Bundle;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.page.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5201a {

    /* JADX INFO: renamed from: c */
    private static final String f25345c = "a";

    /* JADX INFO: renamed from: d */
    private static C5201a f25346d;

    /* JADX INFO: renamed from: a */
    private int f25347a = 0;

    /* JADX INFO: renamed from: b */
    private InterfaceC5202b f25348b = null;

    private C5201a() {
    }

    /* JADX INFO: renamed from: b */
    public static C5201a m24611b() {
        if (f25346d == null) {
            synchronized (C5201a.class) {
                f25346d = new C5201a();
            }
        }
        return f25346d;
    }

    /* JADX INFO: renamed from: a */
    public boolean m24614a(int i10, Bundle bundle, Object... objArr) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f25345c, "jumpTo: cb=" + this.f25348b + "pt=" + i10 + ", pp=" + bundle);
        }
        InterfaceC5202b interfaceC5202b = this.f25348b;
        if (interfaceC5202b != null) {
            return interfaceC5202b.m24615a(i10, bundle, objArr);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public int m24612a() {
        return this.f25347a;
    }

    /* JADX INFO: renamed from: a */
    public void m24613a(InterfaceC5202b interfaceC5202b) {
        this.f25348b = interfaceC5202b;
    }
}
