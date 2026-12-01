package com.baidu.navisdk.pronavi.style;

import android.text.TextUtils;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.style.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5952e {

    /* JADX INFO: renamed from: a */
    public static final C5952e f28160a = new C5952e();

    /* JADX INFO: renamed from: b */
    private static ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> f28161b;

    private C5952e() {
    }

    /* JADX INFO: renamed from: a */
    private final void m29018a(HashSet<WeakReference<InterfaceC5953a>> hashSet, InterfaceC5953a interfaceC5953a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRegisterHelperWrapper", "removeSameNameStyleHelper: " + interfaceC5953a);
        }
        String strMo24560a = interfaceC5953a.mo24560a();
        Iterator<WeakReference<InterfaceC5953a>> it = hashSet.iterator();
        it.getClass();
        while (it.hasNext()) {
            InterfaceC5953a interfaceC5953a2 = it.next().get();
            if (TextUtils.equals(strMo24560a, interfaceC5953a2 != null ? interfaceC5953a2.mo24560a() : null)) {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m29019c(String str, InterfaceC5953a interfaceC5953a) {
        if (TextUtils.isEmpty(str) || interfaceC5953a == null) {
            if (interfaceC5953a != null) {
                interfaceC5953a.mo24561b(str);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRegisterHelperWrapper", "addHelperToCacheMap: " + str + ", helperName: " + interfaceC5953a.mo24560a());
        }
        if (f28161b == null) {
            f28161b = new ConcurrentHashMap<>(8, 1.0f);
        }
        ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> concurrentHashMap = f28161b;
        concurrentHashMap.getClass();
        str.getClass();
        HashSet<WeakReference<InterfaceC5953a>> hashSet = concurrentHashMap.get(str);
        if (hashSet == null) {
            hashSet = new HashSet<>(4, 1.0f);
            ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> concurrentHashMap2 = f28161b;
            concurrentHashMap2.getClass();
            concurrentHashMap2.put(str, hashSet);
        } else {
            m29018a(hashSet, interfaceC5953a);
        }
        hashSet.add(new WeakReference<>(interfaceC5953a));
        interfaceC5953a.mo24561b(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m29025b(String str, InterfaceC5953a interfaceC5953a) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        InterfaceC5954b interfaceC5954bM37590c = C7050b.m37590c();
        if (interfaceC5954bM37590c != null) {
            interfaceC5954bM37590c.mo28965c(str, interfaceC5953a);
        }
        if (interfaceC5953a == null) {
            ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> concurrentHashMap = f28161b;
            if (concurrentHashMap != null) {
                return;
            }
            return;
        }
        ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> concurrentHashMap2 = f28161b;
        if (concurrentHashMap2 == null || concurrentHashMap2.isEmpty()) {
            return;
        }
        ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> concurrentHashMap3 = f28161b;
        concurrentHashMap3.getClass();
        HashSet<WeakReference<InterfaceC5953a>> hashSet = concurrentHashMap3.get(str);
        if (hashSet == null || hashSet.isEmpty()) {
            return;
        }
        Iterator<WeakReference<InterfaceC5953a>> it = hashSet.iterator();
        it.getClass();
        while (it.hasNext()) {
            if (C15526s.m79938b(it.next().get(), interfaceC5953a)) {
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m29028d() {
        ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> concurrentHashMap = f28161b;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, HashSet<WeakReference<InterfaceC5953a>>>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                HashSet<WeakReference<InterfaceC5953a>> value = it.next().getValue();
                if (value != null) {
                    Iterator<T> it2 = value.iterator();
                    while (it2.hasNext()) {
                        InterfaceC5953a interfaceC5953a = (InterfaceC5953a) ((WeakReference) it2.next()).get();
                        if (interfaceC5953a != null) {
                            interfaceC5953a.mo28989b();
                            interfaceC5953a.mo24562c();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29023a(InterfaceC5954b interfaceC5954b, String str, InterfaceC5953a interfaceC5953a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRegisterHelperWrapper", "registerChangeStyleHelper: " + str);
        }
        if (interfaceC5954b == null) {
            interfaceC5954b = C7050b.m37590c();
        }
        if (interfaceC5954b != null) {
            interfaceC5954b.mo28963a(str, interfaceC5953a);
        } else {
            m29019c(str, interfaceC5953a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29021a(InterfaceC5953a interfaceC5953a, String... strArr) {
        strArr.getClass();
        m29022a((InterfaceC5954b) null, interfaceC5953a, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX INFO: renamed from: a */
    public final void m29022a(InterfaceC5954b interfaceC5954b, InterfaceC5953a interfaceC5953a, String... strArr) {
        strArr.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRegisterHelperWrapper", "registerChangeStyleHelper subKey:" + strArr);
        }
        if (interfaceC5953a == null || strArr.length == 0) {
            return;
        }
        if (interfaceC5954b == null) {
            interfaceC5954b = C7050b.m37590c();
        }
        if (interfaceC5954b != null) {
            interfaceC5954b.mo28962a(interfaceC5953a, (String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        for (String str : strArr) {
            f28160a.m29019c(str, interfaceC5953a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29024a(String str, InterfaceC5953a interfaceC5953a) {
        m29023a((InterfaceC5954b) null, str, interfaceC5953a);
    }

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> m29020a() {
        return f28161b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29026b() {
        ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> concurrentHashMap = f28161b;
        return concurrentHashMap != null && concurrentHashMap.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public final void m29027c() {
        ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> concurrentHashMap = f28161b;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
    }
}
