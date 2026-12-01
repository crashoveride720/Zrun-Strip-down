package com.baidu.navisdk.util.common;

import android.graphics.drawable.Drawable;
import p470m1.C15846a;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C7264g {
    /* JADX INFO: renamed from: a */
    public static Drawable m38081a(Drawable drawable, int i10) {
        if (drawable == null) {
            return null;
        }
        Drawable drawableMutate = C15846a.m81062r(drawable).mutate();
        C15846a.m81058n(drawableMutate, i10);
        return drawableMutate;
    }
}
