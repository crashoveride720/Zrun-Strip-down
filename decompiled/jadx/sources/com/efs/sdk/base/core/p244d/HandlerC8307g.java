package com.efs.sdk.base.core.p244d;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.efs.sdk.base.core.controller.ControllerCenter;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.efs.sdk.base.core.d.g */
/* JADX INFO: loaded from: classes3.dex */
public final class HandlerC8307g extends AbstractHandlerC8301a {

    /* JADX INFO: renamed from: b */
    private ConcurrentHashMap<String, a> f40206b = new ConcurrentHashMap<>(10);

    /* JADX INFO: renamed from: com.efs.sdk.base.core.d.g$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        String f40207a;

        /* JADX INFO: renamed from: b */
        String f40208b;

        /* JADX INFO: renamed from: c */
        String f40209c;

        /* JADX INFO: renamed from: d */
        AtomicInteger f40210d = new AtomicInteger(0);

        public a(String str, String str2, String str3) {
            this.f40207a = str;
            this.f40208b = str2;
            this.f40209c = str3;
        }
    }

    @Override // com.efs.sdk.base.core.p244d.AbstractHandlerC8301a
    /* JADX INFO: renamed from: a */
    public final void mo44008a() {
        try {
            if (this.f40186a != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                Iterator<Map.Entry<String, a>> it = this.f40206b.entrySet().iterator();
                while (it.hasNext()) {
                    a value = it.next().getValue();
                    int i10 = value.f40210d.get();
                    if (i10 > 0) {
                        ControllerCenter controllerCenter = this.f40186a;
                        String str = value.f40207a;
                        String str2 = value.f40208b;
                        String str3 = value.f40209c;
                        C8302b c8302b = new C8302b("efs_core", "req_succ_rate", C8306f.a.f40205a.f40201a.f40195c);
                        c8302b.put("rep_code", str);
                        c8302b.put("px_code", str2);
                        c8302b.put("path", str3);
                        c8302b.put("cnt", Integer.valueOf(i10));
                        controllerCenter.send(c8302b);
                        value.f40210d.addAndGet(i10 * (-1));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m44018a(String str, String str2, String str3) {
        String str4 = str + JNISearchConst.LAYER_ID_DIVIDER + str2 + JNISearchConst.LAYER_ID_DIVIDER + str3.trim();
        if (!this.f40206b.containsKey(str4) || this.f40206b.get(str4) == null) {
            this.f40206b.putIfAbsent(str4, new a(str, str2, str3));
        }
        this.f40206b.get(str4).f40210d.incrementAndGet();
    }
}
