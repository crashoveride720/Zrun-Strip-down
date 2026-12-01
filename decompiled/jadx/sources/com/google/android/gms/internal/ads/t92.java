package com.google.android.gms.internal.ads;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Map;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class t92 implements x92 {

    /* JADX INFO: renamed from: a */
    public final Map f56901a;

    /* JADX INFO: renamed from: b */
    public final tf4 f56902b;

    /* JADX INFO: renamed from: c */
    public final yh1 f56903c;

    public t92(Map map, tf4 tf4Var, yh1 yh1Var) {
        this.f56901a = map;
        this.f56902b = tf4Var;
        this.f56903c = yh1Var;
    }

    @Override // com.google.android.gms.internal.ads.x92
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo53755a(final zzcch zzcchVar) {
        this.f56903c.mo46269M(zzcchVar);
        InterfaceFutureC16850n interfaceFutureC16850nM51320c = jf4.m51320c(new g72(3));
        for (String str : ((String) C19327a0.m93451c().m58502d(b40.f43547L9)).split(SystemInfoUtil.COMMA)) {
            final gi5 gi5Var = (gi5) this.f56901a.get(str.trim());
            if (gi5Var != null) {
                interfaceFutureC16850nM51320c = jf4.m51325h(interfaceFutureC16850nM51320c, g72.class, new pe4() { // from class: com.google.android.gms.internal.ads.s92
                    @Override // com.google.android.gms.internal.ads.pe4
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                        return ((x92) gi5Var.mo45900p()).mo53755a(zzcchVar);
                    }
                }, this.f56902b);
            }
        }
        jf4.m51336s(interfaceFutureC16850nM51320c, new r92(this), kq0.f51524h);
        return interfaceFutureC16850nM51320c;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yh1 m56050b() {
        return this.f56903c;
    }
}
