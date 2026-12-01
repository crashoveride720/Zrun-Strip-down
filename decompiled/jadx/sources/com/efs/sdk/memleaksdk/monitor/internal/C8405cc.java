package com.efs.sdk.memleaksdk.monitor.internal;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cc */
/* JADX INFO: loaded from: classes3.dex */
public final class C8405cc {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8368au f40894a;

    public C8405cc(InterfaceC8368au interfaceC8368au) {
        interfaceC8368au.getClass();
        this.f40894a = interfaceC8368au;
    }

    /* JADX INFO: renamed from: a */
    public final Map<Long, Integer> m44432a() {
        C8367at c8367atM44282b;
        C8370aw c8370aw;
        Long lM44303c;
        C8370aw c8370aw2;
        C8370aw c8370aw3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AbstractC8369av.b bVarMo44247a = this.f40894a.mo44247a("sun.misc.Cleaner");
        if (bVarMo44247a != null) {
            for (AbstractC8369av.c cVar : bVarMo44247a.m44270l()) {
                C8367at c8367atM44282b2 = cVar.m44282b("sun.misc.Cleaner", "thunk");
                Long lM44304d = null;
                Long lM44304d2 = (c8367atM44282b2 == null || (c8370aw3 = c8367atM44282b2.f40591c) == null) ? null : c8370aw3.m44304d();
                C8367at c8367atM44282b3 = cVar.m44282b("java.lang.ref.Reference", "referent");
                if (c8367atM44282b3 != null && (c8370aw2 = c8367atM44282b3.f40591c) != null) {
                    lM44304d = c8370aw2.m44304d();
                }
                if (lM44304d2 != null && lM44304d != null) {
                    AbstractC8369av abstractC8369avM44306f = c8367atM44282b2.f40591c.m44306f();
                    if (abstractC8369avM44306f instanceof AbstractC8369av.c) {
                        AbstractC8369av.c cVar2 = (AbstractC8369av.c) abstractC8369avM44306f;
                        if (cVar2.m44281a("libcore.util.NativeAllocationRegistry$CleanerThunk") && (c8367atM44282b = cVar2.m44282b("libcore.util.NativeAllocationRegistry$CleanerThunk", "this$0")) != null && c8367atM44282b.f40591c.m44305e()) {
                            AbstractC8369av abstractC8369avM44306f2 = c8367atM44282b.f40591c.m44306f();
                            if (abstractC8369avM44306f2 instanceof AbstractC8369av.c) {
                                AbstractC8369av.c cVar3 = (AbstractC8369av.c) abstractC8369avM44306f2;
                                if (cVar3.m44281a("libcore.util.NativeAllocationRegistry")) {
                                    Integer num = (Integer) linkedHashMap.get(lM44304d);
                                    int iLongValue = 0;
                                    int iIntValue = num != null ? num.intValue() : 0;
                                    C8367at c8367atM44282b4 = cVar3.m44282b("libcore.util.NativeAllocationRegistry", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE);
                                    if (c8367atM44282b4 != null && (c8370aw = c8367atM44282b4.f40591c) != null && (lM44303c = c8370aw.m44303c()) != null) {
                                        iLongValue = (int) lM44303c.longValue();
                                    }
                                    linkedHashMap.put(lM44304d, Integer.valueOf(iIntValue + iLongValue));
                                }
                            }
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
