package com.baidu.mapauto.auth.org.spongycastle.util;

import java.security.PrivilegedAction;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.util.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4021b implements PrivilegedAction {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f20064a = "org.spongycastle.asn1.allow_unsafe_integer";

    @Override // java.security.PrivilegedAction
    public final Object run() {
        Map map = (Map) C4022c.f20065a.get();
        String str = this.f20064a;
        return map != null ? map.get(str) : System.getProperty(str);
    }
}
