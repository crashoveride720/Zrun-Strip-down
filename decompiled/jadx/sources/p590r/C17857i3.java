package p590r;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.p055ar.C3050d0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p022b0.AbstractC1338a;
import p022b0.InterfaceC1357d3;
import p615s.C18268b0;
import p628t.C18550d;
import p628t.C18553g;
import p630t1.C18595i;
import p742y.C20286d0;
import p742y.C20303h1;

/* JADX INFO: renamed from: r.i3 */
/* JADX INFO: loaded from: classes.dex */
public final class C17857i3 {

    /* JADX INFO: renamed from: a */
    public final C18268b0 f91822a;

    /* JADX INFO: renamed from: b */
    public final C18553g f91823b;

    /* JADX INFO: renamed from: c */
    public final boolean f91824c;

    /* JADX INFO: renamed from: r.i3$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C20286d0 m87283a(C18268b0 c18268b0) {
            Long l10 = (Long) c18268b0.m88811a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l10 != null) {
                return C18550d.m89927b(l10.longValue());
            }
            return null;
        }
    }

    public C17857i3(C18268b0 c18268b0) {
        this.f91822a = c18268b0;
        this.f91823b = C18553g.m89930a(c18268b0);
        int[] iArr = (int[]) c18268b0.m88811a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z10 = false;
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 18) {
                    z10 = true;
                    break;
                }
            }
        }
        this.f91824c = z10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m87273a(C20286d0 c20286d0, C20286d0 c20286d1) {
        C18595i.m90010j(c20286d1.m95758e(), "Fully specified range is not actually fully specified.");
        if (c20286d0.m95756b() == 2 && c20286d1.m95756b() == 1) {
            return false;
        }
        if (c20286d0.m95756b() == 2 || c20286d0.m95756b() == 0 || c20286d0.m95756b() == c20286d1.m95756b()) {
            return c20286d0.m95755a() == 0 || c20286d0.m95755a() == c20286d1.m95755a();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m87274b(C20286d0 c20286d0, C20286d0 c20286d1, Set<C20286d0> set) {
        if (set.contains(c20286d1)) {
            return m87273a(c20286d0, c20286d1);
        }
        C20303h1.m95784a("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", c20286d0, c20286d1));
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static C20286d0 m87275c(C20286d0 c20286d0, Collection<C20286d0> collection, Set<C20286d0> set) {
        if (c20286d0.m95756b() == 1) {
            return null;
        }
        for (C20286d0 c20286d1 : collection) {
            C18595i.m90008h(c20286d1, "Fully specified DynamicRange cannot be null.");
            int iM95756b = c20286d1.m95756b();
            C18595i.m90010j(c20286d1.m95758e(), "Fully specified DynamicRange must have fully defined encoding.");
            if (iM95756b != 1 && m87274b(c20286d0, c20286d1, set)) {
                return c20286d1;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m87276e(C20286d0 c20286d0) {
        return Objects.equals(c20286d0, C20286d0.f100102c);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m87277f(C20286d0 c20286d0) {
        if (c20286d0.m95756b() == 2) {
            return true;
        }
        if (c20286d0.m95756b() == 0 || c20286d0.m95755a() != 0) {
            return c20286d0.m95756b() == 0 && c20286d0.m95755a() != 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static void m87278j(Set<C20286d0> set, C20286d0 c20286d0, C18553g c18553g) {
        C18595i.m90010j(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set<C20286d0> setM89932b = c18553g.m89932b(c20286d0);
        if (setM89932b.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(set);
        set.retainAll(setM89932b);
        if (set.isEmpty()) {
            C3050d0.m13405a("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", new Object[]{c20286d0, TextUtils.join("\n  ", setM89932b), TextUtils.join("\n  ", hashSet)});
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m87279d() {
        return this.f91824c;
    }

    /* JADX INFO: renamed from: g */
    public Map<InterfaceC1357d3<?>, C20286d0> m87280g(List<AbstractC1338a> list, List<InterfaceC1357d3<?>> list2, List<Integer> list3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<AbstractC1338a> it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next().mo7170c());
        }
        Set<C20286d0> setM89933c = this.f91823b.m89933c();
        HashSet hashSet = new HashSet(setM89933c);
        Iterator<C20286d0> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            m87278j(hashSet, it2.next(), this.f91823b);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Integer> it3 = list3.iterator();
        while (it3.hasNext()) {
            InterfaceC1357d3<?> interfaceC1357d3 = list2.get(it3.next().intValue());
            C20286d0 c20286d0M7370F = interfaceC1357d3.m7370F();
            if (m87276e(c20286d0M7370F)) {
                arrayList3.add(interfaceC1357d3);
            } else if (m87277f(c20286d0M7370F)) {
                arrayList2.add(interfaceC1357d3);
            } else {
                arrayList.add(interfaceC1357d3);
            }
        }
        HashMap map = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList<InterfaceC1357d3<?>> arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        for (InterfaceC1357d3<?> interfaceC1357d4 : arrayList4) {
            C20286d0 c20286d0M87282i = m87282i(setM89933c, linkedHashSet, linkedHashSet2, interfaceC1357d4, hashSet);
            map.put(interfaceC1357d4, c20286d0M87282i);
            if (!linkedHashSet.contains(c20286d0M87282i)) {
                linkedHashSet2.add(c20286d0M87282i);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: h */
    public final C20286d0 m87281h(C20286d0 c20286d0, Set<C20286d0> set, Set<C20286d0> set2, Set<C20286d0> set3, String str) {
        C20286d0 c20286d0M87283a;
        if (c20286d0.m95758e()) {
            if (set.contains(c20286d0)) {
                return c20286d0;
            }
            return null;
        }
        int iM95756b = c20286d0.m95756b();
        int iM95755a = c20286d0.m95755a();
        if (iM95756b == 1 && iM95755a == 0) {
            C20286d0 c20286d1 = C20286d0.f100103d;
            if (set.contains(c20286d1)) {
                return c20286d1;
            }
            return null;
        }
        C20286d0 c20286d0M87275c = m87275c(c20286d0, set2, set);
        if (c20286d0M87275c != null) {
            C20303h1.m95784a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, c20286d0, c20286d0M87275c));
            return c20286d0M87275c;
        }
        C20286d0 c20286d0M87275c2 = m87275c(c20286d0, set3, set);
        if (c20286d0M87275c2 != null) {
            C20303h1.m95784a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, c20286d0, c20286d0M87275c2));
            return c20286d0M87275c2;
        }
        C20286d0 c20286d2 = C20286d0.f100103d;
        if (m87274b(c20286d0, c20286d2, set)) {
            C20303h1.m95784a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, c20286d0, c20286d2));
            return c20286d2;
        }
        if (iM95756b == 2 && (iM95755a == 10 || iM95755a == 0)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Build.VERSION.SDK_INT >= 33) {
                c20286d0M87283a = a.m87283a(this.f91822a);
                if (c20286d0M87283a != null) {
                    linkedHashSet.add(c20286d0M87283a);
                }
            } else {
                c20286d0M87283a = null;
            }
            linkedHashSet.add(C20286d0.f100105f);
            C20286d0 c20286d0M87275c3 = m87275c(c20286d0, linkedHashSet, set);
            if (c20286d0M87275c3 != null) {
                C20303h1.m95784a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", str, c20286d0M87275c3.equals(c20286d0M87283a) ? "recommended" : "required", c20286d0, c20286d0M87275c3));
                return c20286d0M87275c3;
            }
        }
        for (C20286d0 c20286d3 : set) {
            C18595i.m90010j(c20286d3.m95758e(), "Candidate dynamic range must be fully specified.");
            if (!c20286d3.equals(C20286d0.f100103d) && m87273a(c20286d0, c20286d3)) {
                C20303h1.m95784a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, c20286d0, c20286d3));
                return c20286d3;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final C20286d0 m87282i(Set<C20286d0> set, Set<C20286d0> set2, Set<C20286d0> set3, InterfaceC1357d3<?> interfaceC1357d3, Set<C20286d0> set4) {
        C20286d0 c20286d0M7370F = interfaceC1357d3.m7370F();
        C20286d0 c20286d0M87281h = m87281h(c20286d0M7370F, set4, set2, set3, interfaceC1357d3.m72094P());
        if (c20286d0M87281h != null) {
            m87278j(set4, c20286d0M87281h, this.f91823b);
            return c20286d0M87281h;
        }
        C3050d0.m13405a("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", new Object[]{interfaceC1357d3.m72094P(), c20286d0M7370F, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)});
        return null;
    }
}
