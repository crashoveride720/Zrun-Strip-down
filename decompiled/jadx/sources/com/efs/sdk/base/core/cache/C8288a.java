package com.efs.sdk.base.core.cache;

import com.efs.sdk.base.core.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.efs.sdk.base.core.cache.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8288a {

    /* JADX INFO: renamed from: a */
    private ConcurrentHashMap<Byte, InterfaceC8291d> f40119a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public final InterfaceC8291d m43956a(byte b10) {
        if (!this.f40119a.containsKey(Byte.valueOf(b10))) {
            if (b10 == 1) {
                this.f40119a.putIfAbsent(Byte.valueOf(b10), new HandlerC8292e());
            } else if (b10 != 2) {
                Log.m44037w("efs.cache", "Cache module not support protocol ".concat(String.valueOf((int) b10)));
            } else {
                this.f40119a.putIfAbsent(Byte.valueOf(b10), new C8290c());
            }
        }
        return this.f40119a.get(Byte.valueOf(b10));
    }
}
