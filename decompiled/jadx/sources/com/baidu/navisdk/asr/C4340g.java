package com.baidu.navisdk.asr;

import android.text.TextUtils;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4340g {
    /* JADX INFO: renamed from: a */
    public static C4675a m19268a(String str, String str2, boolean z10) {
        C4675a.a aVarM21144d = new C4675a.a().m21143c(false).m21145e(true).m21140b(str).m21138a(z10).m21144d(z10);
        if (!TextUtils.isEmpty(str2)) {
            aVarM21144d = aVarM21144d.m21137a(str2);
        }
        return aVarM21144d.m21139a();
    }

    /* JADX INFO: renamed from: a */
    public static C4675a m19269a(String str, boolean z10) {
        return m19268a(str, null, z10);
    }

    /* JADX INFO: renamed from: a */
    public static C4675a m19267a(String str) {
        return m19269a(str, false);
    }

    /* JADX INFO: renamed from: a */
    public static C4675a m19266a() {
        return new C4675a.a().m21141b(true).m21139a();
    }
}
