package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15526s;
import p382i1.AbstractC14459y;
import p621s5.C18372e;
import p743y0.C20363a;
import p765yn.C20771a0;

/* JADX INFO: renamed from: androidx.fragment.app.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0996r0 {

    /* JADX INFO: renamed from: a */
    public static final C0996r0 f4379a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC1000t0 f4380b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC1000t0 f4381c;

    static {
        C0996r0 c0996r0 = new C0996r0();
        f4379a = c0996r0;
        f4380b = new C0998s0();
        f4381c = c0996r0.m5128c();
    }

    /* JADX INFO: renamed from: a */
    public static final void m5124a(Fragment fragment, Fragment fragment2, boolean z10, C20363a<String, View> c20363a, boolean z11) {
        fragment.getClass();
        fragment2.getClass();
        c20363a.getClass();
        AbstractC14459y enterTransitionCallback = z10 ? fragment2.getEnterTransitionCallback() : fragment.getEnterTransitionCallback();
        if (enterTransitionCallback != null) {
            ArrayList arrayList = new ArrayList(c20363a.size());
            Iterator<Map.Entry<String, View>> it = c20363a.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue());
            }
            ArrayList arrayList2 = new ArrayList(c20363a.size());
            Iterator<Map.Entry<String, View>> it2 = c20363a.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().getKey());
            }
            if (z11) {
                enterTransitionCallback.m75581g(arrayList2, arrayList, null);
            } else {
                enterTransitionCallback.m75580f(arrayList2, arrayList, null);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m5125b(C20363a<String, String> c20363a, String str) {
        c20363a.getClass();
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : c20363a.entrySet()) {
            if (C15526s.m79938b(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        return (String) C20771a0.m97534Z(arrayList);
    }

    /* JADX INFO: renamed from: d */
    public static final void m5126d(C20363a<String, String> c20363a, C20363a<String, View> c20363a2) {
        c20363a.getClass();
        c20363a2.getClass();
        int size = c20363a.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!c20363a2.containsKey(c20363a.m96047l(size))) {
                c20363a.mo74628j(size);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m5127e(List<? extends View> list, int i10) {
        list.getClass();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC1000t0 m5128c() {
        try {
            return (AbstractC1000t0) C18372e.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
