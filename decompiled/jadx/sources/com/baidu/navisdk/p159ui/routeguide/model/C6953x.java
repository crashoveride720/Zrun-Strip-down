package com.baidu.navisdk.p159ui.routeguide.model;

import android.os.Bundle;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.x */
/* JADX INFO: loaded from: classes3.dex */
public class C6953x {
    /* JADX INFO: renamed from: a */
    public static C6953x m36842a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        C6953x c6953x = new C6953x();
        bundle.getInt("jVoiceType");
        bundle.getBoolean("jInterrput");
        bundle.getBoolean("jDisplay");
        bundle.getString("jActionMode");
        bundle.getString("jScene");
        return c6953x;
    }
}
