package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.InputEvent;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import okhttp3.internal.p524ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes4.dex */
public final class dv3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public final Map f46224f;

    /* JADX INFO: renamed from: g */
    public final Context f46225g;

    public dv3(C9497to c9497to, ju3 ju3Var, Map map, Context context, a34 a34Var) {
        super("dPrB1FLd/Bbo5RxKgSdvfibnIOv6FMtX1AY/D2kPsF68xRbDLjx5GOOKLLT66SVV", "W8iCLPrCMGpmWfg7tHbzyws4cx7ybwue/Yte0DtmBT8=", c9497to, ju3Var, a34Var.m46005a(WebSocketProtocol.PAYLOAD_SHORT));
        this.f46224f = map;
        this.f46225g = context;
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = method.invoke("", (InputEvent) this.f46224f.get("evt"), this.f46225g);
        objInvoke.getClass();
        Object[] objArr = (Object[]) objInvoke;
        C8864cp c8864cpM48303f0 = C8901dp.m48303f0();
        c8864cpM48303f0.m47875A(((Long) objArr[0]).longValue());
        EnumC9015gq enumC9015gqM49834a = EnumC9015gq.m49834a(((Long) objArr[1]).intValue());
        enumC9015gqM49834a.getClass();
        c8864cpM48303f0.m47876B(enumC9015gqM49834a);
        EnumC9015gq enumC9015gqM49834a2 = EnumC9015gq.m49834a(((Long) objArr[2]).intValue());
        enumC9015gqM49834a2.getClass();
        c8864cpM48303f0.m47877C(enumC9015gqM49834a2);
        synchronized (c9497to) {
            c9497to.m56262i0((C8901dp) c8864cpM48303f0.m48133v());
        }
    }
}
