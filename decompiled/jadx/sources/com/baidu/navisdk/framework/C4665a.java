package com.baidu.navisdk.framework;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4665a {

    /* JADX INFO: renamed from: c */
    private static volatile C4665a f22290c;

    /* JADX INFO: renamed from: a */
    private Context f22291a = null;

    /* JADX INFO: renamed from: b */
    private a f22292b;

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        Activity m20962a();
    }

    /* JADX INFO: renamed from: c */
    public static C4665a m20958c() {
        if (f22290c == null) {
            synchronized (C4665a.class) {
                try {
                    if (f22290c == null) {
                        f22290c = new C4665a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f22290c;
    }

    /* JADX INFO: renamed from: a */
    public void m20960a(Context context) {
        this.f22291a = context;
    }

    /* JADX INFO: renamed from: b */
    public Activity m20961b() {
        a aVar = this.f22292b;
        if (aVar == null || aVar.m20962a() == null) {
            return null;
        }
        return this.f22292b.m20962a();
    }

    /* JADX INFO: renamed from: a */
    public Context m20959a() {
        return this.f22291a;
    }
}
