package com.google.android.gms.internal.ads;

import android.os.Build;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.HashMap;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;
import p781zd.C21171j1;

/* JADX INFO: loaded from: classes4.dex */
public final class sz2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f56713a;

    public sz2(tf4 tf4Var) {
        this.f56713a = tf4Var;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f56713a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.rz2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                HashMap map = new HashMap();
                String str = (String) C19327a0.m93451c().m58502d(b40.f43402D0);
                if (str != null && !str.isEmpty()) {
                    if (Build.VERSION.SDK_INT >= ((Integer) C19327a0.m93451c().m58502d(b40.f43419E0)).intValue()) {
                        for (String str2 : str.split(SystemInfoUtil.COMMA, -1)) {
                            map.put(str2, C21171j1.m98883a(str2));
                        }
                    }
                }
                return new tz2(map);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 51;
    }
}
