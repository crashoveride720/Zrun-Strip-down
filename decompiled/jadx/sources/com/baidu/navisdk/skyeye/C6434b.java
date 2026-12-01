package com.baidu.navisdk.skyeye;

import com.baidu.navisdk.framework.message.AbstractC4752b;

/* JADX INFO: renamed from: com.baidu.navisdk.skyeye.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6434b extends AbstractC4752b {

    /* JADX INFO: renamed from: c */
    private static C6434b f29716c;

    private C6434b() {
    }

    /* JADX INFO: renamed from: a */
    public static C6434b m31382a() {
        if (f29716c == null) {
            synchronized (C6434b.class) {
                f29716c = new C6434b();
            }
        }
        return f29716c;
    }
}
