package com.baidu.navisdk.p159ui.routeguide.ace;

import com.baidu.mapapi.http.HttpClient;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ace.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C6727e {

    /* JADX INFO: renamed from: a */
    public static final C6727e f31810a = new C6727e();

    private C6727e() {
    }

    /* JADX INFO: renamed from: a */
    public final int m33842a(String str, int i10, int i11, int i12) {
        str.getClass();
        if (C15526s.m79938b(HttpClient.ENDFLAG, str)) {
            return 1;
        }
        int i13 = Integer.parseInt(str);
        if (i10 > i13 || i13 > i11) {
            return (Integer.parseInt(str) <= i12 || i12 <= 0) ? 1 : 3;
        }
        return 2;
    }
}
