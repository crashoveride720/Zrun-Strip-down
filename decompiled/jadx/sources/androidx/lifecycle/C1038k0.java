package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import p035bp.InterfaceC2058w;
import p382i1.C14435a;
import p430k5.C15239d;
import p566q1.C17535e;
import p614rp.C18248r0;
import p739xn.C20238t;
import p765yn.C20795m0;

/* JADX INFO: renamed from: androidx.lifecycle.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1038k0 {

    /* JADX INFO: renamed from: f */
    public static final a f4538f = new a(null);

    /* JADX INFO: renamed from: g */
    public static final Class<? extends Object>[] f4539g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> f4540a;

    /* JADX INFO: renamed from: b */
    public final Map<String, C15239d.c> f4541b;

    /* JADX INFO: renamed from: c */
    public final Map<String, Object> f4542c;

    /* JADX INFO: renamed from: d */
    public final Map<String, InterfaceC2058w<Object>> f4543d;

    /* JADX INFO: renamed from: e */
    public final C15239d.c f4544e;

    public C1038k0(Map<String, ? extends Object> map) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f4540a = linkedHashMap;
        this.f4541b = new LinkedHashMap();
        this.f4542c = new LinkedHashMap();
        this.f4543d = new LinkedHashMap();
        this.f4544e = new C15239d.c() { // from class: androidx.lifecycle.j0
            @Override // p430k5.C15239d.c
            /* JADX INFO: renamed from: e */
            public final Bundle mo1958e() {
                return C1038k0.m5306a(this.f4537a);
            }
        };
        linkedHashMap.putAll(map);
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m5306a(C1038k0 c1038k0) {
        c1038k0.getClass();
        for (Map.Entry entry : C20795m0.m97655u(c1038k0.f4541b).entrySet()) {
            c1038k0.m5309d((String) entry.getKey(), ((C15239d.c) entry.getValue()).mo1958e());
        }
        Set<String> setKeySet = c1038k0.f4540a.keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : setKeySet) {
            arrayList.add(str);
            arrayList2.add(c1038k0.f4540a.get(str));
        }
        return C17535e.m85572a(C20238t.m95628a("keys", arrayList), C20238t.m95628a("values", arrayList2));
    }

    /* JADX INFO: renamed from: c */
    public final C15239d.c m5308c() {
        return this.f4544e;
    }

    /* JADX INFO: renamed from: d */
    public final <T> void m5309d(String str, T t10) {
        str.getClass();
        if (!f4538f.m5311b(t10)) {
            t10.getClass();
            C14435a.m75372a("Can't put value with type ", t10.getClass(), " into saved state");
            return;
        }
        Object obj = this.f4542c.get(str);
        C1014a0 c1014a0 = obj instanceof C1014a0 ? (C1014a0) obj : null;
        if (c1014a0 != null) {
            c1014a0.setValue(t10);
        } else {
            this.f4540a.put(str, t10);
        }
        InterfaceC2058w<Object> interfaceC2058w = this.f4543d.get(str);
        if (interfaceC2058w == null) {
            return;
        }
        interfaceC2058w.setValue(t10);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.k0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1038k0 m5310a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new C1038k0();
                }
                HashMap map = new HashMap();
                for (String str : bundle2.keySet()) {
                    str.getClass();
                    map.put(str, bundle2.get(str));
                }
                return new C1038k0(map);
            }
            ClassLoader classLoader = C1038k0.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                C18248r0.m88772a("Invalid bundle passed as restored state");
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = parcelableArrayList.get(i10);
                obj.getClass();
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i10));
            }
            return new C1038k0(linkedHashMap);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m5311b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : C1038k0.f4539g) {
                cls.getClass();
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        public a() {
        }
    }

    public C1038k0() {
        this.f4540a = new LinkedHashMap();
        this.f4541b = new LinkedHashMap();
        this.f4542c = new LinkedHashMap();
        this.f4543d = new LinkedHashMap();
        this.f4544e = new C15239d.c() { // from class: androidx.lifecycle.j0
            @Override // p430k5.C15239d.c
            /* JADX INFO: renamed from: e */
            public final Bundle mo1958e() {
                return C1038k0.m5306a(this.f4537a);
            }
        };
    }
}
