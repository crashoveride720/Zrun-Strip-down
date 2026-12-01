package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class hv3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public final Map f49508f;

    public hv3(C9497to c9497to, ju3 ju3Var, Map map, a34 a34Var) {
        super("GURqWW4QG4REAys/dgFhV2rABuJukglkUpCWgGo2gA8o+tUa4gm5w5mbLTr1WVBG", "PM6sqImGl2uv8ekyTTAKbgbICIvsUCCuiaNt0GnSUZg=", c9497to, ju3Var, a34Var.m46005a(125));
        this.f49508f = map;
    }

    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        List list = (List) this.f49508f.get("vst");
        if (list == null) {
            return;
        }
        Object objInvoke = method.invoke("", list);
        objInvoke.getClass();
        Long l10 = (Long) objInvoke;
        synchronized (c9497to) {
            try {
                EnumC9088ip enumC9088ipM50800a = EnumC9088ip.m50800a(l10.intValue());
                if (enumC9088ipM50800a == null) {
                    throw null;
                }
                c9497to.m56264k0(enumC9088ipM50800a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
