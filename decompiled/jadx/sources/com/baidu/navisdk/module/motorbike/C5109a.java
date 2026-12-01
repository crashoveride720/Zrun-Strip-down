package com.baidu.navisdk.module.motorbike;

import android.os.Bundle;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.module.motorbike.logic.plate.C5112b;

/* JADX INFO: renamed from: com.baidu.navisdk.module.motorbike.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5109a {
    /* JADX INFO: renamed from: a */
    public static void m23476a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("is_new_energy", String.valueOf(0));
        bundle.putString("source", str);
        C4814h.m21685a(2, bundle);
    }

    /* JADX INFO: renamed from: b */
    public static void m23477b(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("is_new_energy", String.valueOf(0));
        bundle.putString("source", str);
        C4814h.m21686a(2, false, bundle);
    }

    /* JADX INFO: renamed from: a */
    public static String m23474a() {
        return C5112b.m23492d().mo23489a();
    }

    /* JADX INFO: renamed from: a */
    public static void m23475a(Bundle bundle) {
        C4814h.m21691b(2, bundle);
    }
}
