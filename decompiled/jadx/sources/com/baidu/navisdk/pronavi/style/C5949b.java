package com.baidu.navisdk.pronavi.style;

import android.text.TextUtils;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.style.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5949b implements InterfaceC5233a, InterfaceC5954b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f28135a = C20228j.m95603a(b.f28138a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f28136b = C20228j.m95603a(d.f28140a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f28137c = C20228j.m95603a(c.f28139a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.style.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<HashMap<String, C5948a>> {

        /* JADX INFO: renamed from: a */
        public static final b f28138a = new b();

        public b() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final HashMap<String, C5948a> invoke() {
            return new HashMap<>(8);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.style.b$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>>> {

        /* JADX INFO: renamed from: a */
        public static final c f28139a = new c();

        public c() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> invoke() {
            return new ConcurrentHashMap<>(8);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.style.b$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<HashMap<String, String>> {

        /* JADX INFO: renamed from: a */
        public static final d f28140a = new d();

        public d() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final HashMap<String, String> invoke() {
            return new HashMap<>(8);
        }
    }

    static {
        new a(null);
    }

    public C5949b() {
        m28955b();
    }

    /* JADX INFO: renamed from: a */
    private final void m28953a(String str, InterfaceC5953a interfaceC5953a, boolean z10) {
        if (TextUtils.isEmpty(str) || interfaceC5953a == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnableChangeStyleController", "registerChangeStyleView: " + str + ", helperName: " + interfaceC5953a.mo24560a());
        }
        ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> concurrentHashMapM28957d = m28957d();
        str.getClass();
        HashSet<WeakReference<InterfaceC5953a>> hashSet = concurrentHashMapM28957d.get(str);
        if (hashSet == null) {
            hashSet = new HashSet<>(4, 1.0f);
            m28957d().put(str, hashSet);
        } else {
            m28954a(hashSet, interfaceC5953a);
        }
        hashSet.add(new WeakReference<>(interfaceC5953a));
        if (z10) {
            m28958d(str, interfaceC5953a);
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m28958d(String str, InterfaceC5953a interfaceC5953a) {
        if (interfaceC5953a == null || TextUtils.isEmpty(str)) {
            return;
        }
        String strMo28994c = interfaceC5953a.mo28994c(str);
        C5948a c5948a = TextUtils.isEmpty(strMo28994c) ? m28956c().get(str) : m28956c().get(strMo28994c);
        if (c5948a == null) {
            interfaceC5953a.mo28987a(str, (HashMap<String, ? super AbstractC5951d>) null);
            return;
        }
        if (c5948a.m28952a(interfaceC5953a.mo28998d())) {
            interfaceC5953a.mo28987a(str, c5948a.m28951a());
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnableChangeStyleController", "updateStyle " + str + ", " + interfaceC5953a + " not support scenes");
        }
    }

    /* JADX INFO: renamed from: e */
    private final HashMap<String, String> m28959e() {
        return (HashMap) this.f28136b.getValue();
    }

    /* JADX INFO: renamed from: f */
    private final void m28960f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        enumC7268i.m38122e("RGEnableChangeStyleController", "printAll mChangedStyleItemMap size: " + m28956c().size());
        enumC7268i.m38122e("RGEnableChangeStyleController", "printAll mStyleItemMainSubKeyMap size: " + m28959e().size());
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, HashSet<WeakReference<InterfaceC5953a>>> entry : m28957d().entrySet()) {
            arrayList.add(entry.getKey() + " -> " + entry.getValue().size());
        }
        EnumC7268i.PRO_NAV.m38122e("RGEnableChangeStyleController", "printAll mNeedChangeStyleHelperMap size:" + m28957d().size() + ", " + arrayList);
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b
    /* JADX INFO: renamed from: b */
    public void mo28964b(String str, InterfaceC5953a interfaceC5953a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnableChangeStyleController", "refreshItemStyle: " + str + ", " + interfaceC5953a);
        }
        if (TextUtils.isEmpty(str)) {
            if (interfaceC5953a != null) {
                interfaceC5953a.mo24561b(str);
            }
        } else {
            if (interfaceC5953a != null) {
                m28958d(str, interfaceC5953a);
                return;
            }
            HashSet<WeakReference<InterfaceC5953a>> hashSet = m28957d().get(str);
            if (hashSet != null) {
                Iterator<T> it = hashSet.iterator();
                while (it.hasNext()) {
                    m28958d(str, (InterfaceC5953a) ((WeakReference) it.next()).get());
                }
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b
    /* JADX INFO: renamed from: c */
    public void mo28965c(String str, InterfaceC5953a interfaceC5953a) {
        ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> concurrentHashMapM28957d;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("unregisterChangeStyleView: ");
            sb2.append(str);
            sb2.append(", {");
            sb2.append(interfaceC5953a != null ? interfaceC5953a.mo24560a() : null);
            sb2.append('}');
            enumC7268i.m38122e("RGEnableChangeStyleController", sb2.toString());
        }
        if (TextUtils.isEmpty(str) || (concurrentHashMapM28957d = m28957d()) == null || concurrentHashMapM28957d.isEmpty()) {
            return;
        }
        if (interfaceC5953a == null) {
            C15520o0.m79915d(m28957d()).remove(str);
            return;
        }
        HashSet<WeakReference<InterfaceC5953a>> hashSet = m28957d().get(str);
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

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
        m28956c().clear();
        m28959e().clear();
        try {
            Iterator<Map.Entry<String, HashSet<WeakReference<InterfaceC5953a>>>> it = m28957d().entrySet().iterator();
            while (it.hasNext()) {
                Iterator<T> it2 = it.next().getValue().iterator();
                while (it2.hasNext()) {
                    InterfaceC5953a interfaceC5953a = (InterfaceC5953a) ((WeakReference) it2.next()).get();
                    if (interfaceC5953a != null) {
                        interfaceC5953a.onDestroy();
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        m28957d().clear();
        C5952e.f28160a.m29027c();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.style.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m28955b() {
        ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> concurrentHashMapM29020a;
        C5952e c5952e = C5952e.f28160a;
        if (c5952e.m29026b() || (concurrentHashMapM29020a = c5952e.m29020a()) == null || concurrentHashMapM29020a.isEmpty()) {
            return;
        }
        m28957d().putAll(concurrentHashMapM29020a);
        if (concurrentHashMapM29020a != null) {
            concurrentHashMapM29020a.clear();
        }
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b
    /* JADX INFO: renamed from: a */
    public void mo28962a(InterfaceC5953a interfaceC5953a, String... strArr) {
        strArr.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnableChangeStyleController", "registerChangeStyleHelper subKey:" + strArr);
        }
        if (interfaceC5953a == null || strArr.length == 0) {
            return;
        }
        for (String str : strArr) {
            m28953a(str, interfaceC5953a, true);
        }
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b
    /* JADX INFO: renamed from: a */
    public void mo28963a(String str, InterfaceC5953a interfaceC5953a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnableChangeStyleController", "registerChangeStyleHelper: " + str);
        }
        m28953a(str, interfaceC5953a, true);
    }

    /* JADX INFO: renamed from: a */
    private final void m28954a(HashSet<WeakReference<InterfaceC5953a>> hashSet, InterfaceC5953a interfaceC5953a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnableChangeStyleController", "removeSameNameStyleHelper: " + interfaceC5953a);
        }
        String strMo24560a = interfaceC5953a.mo24560a();
        Iterator<WeakReference<InterfaceC5953a>> it = hashSet.iterator();
        it.getClass();
        while (it.hasNext()) {
            InterfaceC5953a interfaceC5953a2 = it.next().get();
            if (interfaceC5953a2 == null || TextUtils.equals(strMo24560a, interfaceC5953a2.mo24560a())) {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final ConcurrentHashMap<String, HashSet<WeakReference<InterfaceC5953a>>> m28957d() {
        return (ConcurrentHashMap) this.f28137c.getValue();
    }

    @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b
    /* JADX INFO: renamed from: a */
    public void mo28961a() {
        for (Map.Entry<String, HashSet<WeakReference<InterfaceC5953a>>> entry : m28957d().entrySet()) {
            Iterator<T> it = entry.getValue().iterator();
            while (it.hasNext()) {
                InterfaceC5953a interfaceC5953a = (InterfaceC5953a) ((WeakReference) it.next()).get();
                if (interfaceC5953a != null) {
                    interfaceC5953a.mo28989b();
                    interfaceC5953a.mo24562c();
                    m28958d(entry.getKey(), interfaceC5953a);
                }
            }
        }
        if (EnumC7268i.PRO_NAV.m38120d()) {
            m28960f();
        }
    }

    /* JADX INFO: renamed from: c */
    private final HashMap<String, C5948a> m28956c() {
        return (HashMap) this.f28135a.getValue();
    }
}
