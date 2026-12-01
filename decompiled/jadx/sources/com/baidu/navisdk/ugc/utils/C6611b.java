package com.baidu.navisdk.ugc.utils;

import android.content.Intent;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.ugc.listener.InterfaceC6525a;
import com.baidu.navisdk.ugc.report.data.datarepository.C6562d;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6611b {
    /* JADX INFO: renamed from: a */
    public static void m33240a(int i10, int i11, Intent intent, InterfaceC6525a interfaceC6525a) {
        if (i10 != 4640 || interfaceC6525a == null) {
            return;
        }
        if (i11 != -1) {
            interfaceC6525a.mo32107c("用户取消登录");
        } else if (TextUtils.isEmpty(C4666b.m21059g())) {
            interfaceC6525a.mo32107c("登录失败");
        } else {
            interfaceC6525a.mo32119n();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33242a(boolean z10) {
        return C6562d.f30849n && z10 && TextUtils.isEmpty(C4666b.m21059g());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33241a(int i10) {
        return i10 == 4640;
    }
}
