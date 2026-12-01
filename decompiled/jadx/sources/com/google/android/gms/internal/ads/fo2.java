package com.google.android.gms.internal.ads;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import p370he.C14272g1;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class fo2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f47672a;

    /* JADX INFO: renamed from: b */
    public final t53 f47673b;

    public fo2(tf4 tf4Var, t53 t53Var, j63 j63Var) {
        this.f47672a = tf4Var;
        this.f47673b = t53Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ go2 m49407a() {
        List listAsList;
        String strM51113a = null;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43998l8)).booleanValue()) {
            String strM74998c = C14272g1.m74998c(this.f47673b.f56827d);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44034n8)).booleanValue()) {
                listAsList = Arrays.asList(((String) C19327a0.m93451c().m58502d(b40.f44052o8)).split(SystemInfoUtil.COMMA));
            } else {
                listAsList = Arrays.asList(((String) C19327a0.m93451c().m58502d(b40.f44016m8)).split(SystemInfoUtil.COMMA));
            }
            if (listAsList.contains(C14272g1.m74997b(strM74998c))) {
                strM51113a = j63.m51113a();
            }
        }
        return new go2(strM51113a);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f47672a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.eo2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f47056a.m49407a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 5;
    }
}
