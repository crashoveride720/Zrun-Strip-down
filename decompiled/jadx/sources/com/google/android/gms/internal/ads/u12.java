package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class u12 {
    /* JADX INFO: renamed from: a */
    public static Bundle m56400a(Pair... pairArr) {
        Bundle bundle = new Bundle();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue()) {
            for (int i10 = 0; i10 < 2; i10++) {
                Pair pair = pairArr[i10];
                if (!TextUtils.isEmpty((CharSequence) pair.first) && ((Long) pair.second).longValue() > 0) {
                    bundle.putLong((String) pair.first, ((Long) pair.second).longValue());
                }
            }
        }
        return bundle;
    }
}
