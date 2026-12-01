package p590r;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.fragment.app.C0986m0;
import com.baidu.p055ar.C3050d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p022b0.AbstractC1338a;
import p022b0.AbstractC1418s2;
import p022b0.AbstractC1426u2;
import p022b0.AbstractC1430v2;
import p022b0.C1372h0;
import p022b0.C1422t2;
import p022b0.InterfaceC1357d3;
import p038c0.C2067a;
import p038c0.C2070d;
import p401j0.C14713d;
import p490n6.C16412h0;
import p615s.C18268b0;
import p615s.C18277g;
import p615s.C18294o0;
import p630t1.C18595i;
import p668v.C19150f;
import p668v.C19164t;
import p668v.C19168x;
import p742y.C20286d0;
import p742y.C20351w;

/* JADX INFO: renamed from: r.h4 */
/* JADX INFO: loaded from: classes.dex */
public final class C17851h4 {

    /* JADX INFO: renamed from: i */
    public final String f91780i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC17832f f91781j;

    /* JADX INFO: renamed from: k */
    public final C18268b0 f91782k;

    /* JADX INFO: renamed from: l */
    public final C19150f f91783l;

    /* JADX INFO: renamed from: m */
    public final int f91784m;

    /* JADX INFO: renamed from: n */
    public boolean f91785n;

    /* JADX INFO: renamed from: o */
    public boolean f91786o;

    /* JADX INFO: renamed from: p */
    public boolean f91787p;

    /* JADX INFO: renamed from: q */
    public boolean f91788q;

    /* JADX INFO: renamed from: r */
    public boolean f91789r;

    /* JADX INFO: renamed from: s */
    public boolean f91790s;

    /* JADX INFO: renamed from: t */
    public AbstractC1430v2 f91791t;

    /* JADX INFO: renamed from: v */
    public final C17850h3 f91793v;

    /* JADX INFO: renamed from: y */
    public final C17857i3 f91796y;

    /* JADX INFO: renamed from: a */
    public final List<C1422t2> f91772a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final List<C1422t2> f91773b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final List<C1422t2> f91774c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final List<C1422t2> f91775d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final Map<b, List<C1422t2>> f91776e = new HashMap();

    /* JADX INFO: renamed from: f */
    public final List<C1422t2> f91777f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final List<C1422t2> f91778g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final List<C1422t2> f91779h = new ArrayList();

    /* JADX INFO: renamed from: u */
    public List<Integer> f91792u = new ArrayList();

    /* JADX INFO: renamed from: w */
    public final C19168x f91794w = new C19168x();

    /* JADX INFO: renamed from: x */
    public final C19164t f91795x = new C19164t();

    /* JADX INFO: renamed from: r.h4$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Size[] m87260a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    /* JADX INFO: renamed from: r.h4$b */
    public static abstract class b {
        /* JADX INFO: renamed from: e */
        public static b m87261e(int i10, int i11, boolean z10, boolean z11) {
            return new C17825e(i10, i11, z10, z11);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo87161a();

        /* JADX INFO: renamed from: b */
        public abstract int mo87162b();

        /* JADX INFO: renamed from: c */
        public abstract boolean mo87163c();

        /* JADX INFO: renamed from: d */
        public abstract boolean mo87164d();
    }

    public C17851h4(Context context, String str, C18294o0 c18294o0, InterfaceC17832f interfaceC17832f) throws C20351w {
        this.f91785n = false;
        this.f91786o = false;
        this.f91787p = false;
        this.f91788q = false;
        this.f91789r = false;
        this.f91790s = false;
        String str2 = (String) C18595i.m90007g(str);
        this.f91780i = str2;
        this.f91781j = (InterfaceC17832f) C18595i.m90007g(interfaceC17832f);
        this.f91783l = new C19150f();
        this.f91793v = C17850h3.m87211c(context);
        try {
            C18268b0 c18268b0M88859c = c18294o0.m88859c(str2);
            this.f91782k = c18268b0M88859c;
            Integer num = (Integer) c18268b0M88859c.m88811a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f91784m = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) c18268b0M88859c.m88811a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 3) {
                        this.f91785n = true;
                    } else if (i10 == 6) {
                        this.f91786o = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i10 == 16) {
                        this.f91789r = true;
                    }
                }
            }
            C17857i3 c17857i3 = new C17857i3(this.f91782k);
            this.f91796y = c17857i3;
            m87248k();
            if (this.f91789r) {
                m87251n();
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.f91787p = zHasSystemFeature;
            if (zHasSystemFeature) {
                m87245h();
            }
            if (c17857i3.m87279d()) {
                m87244g();
            }
            if (m87232J()) {
                m87250m();
            }
            boolean zM87200h = C17837f4.m87200h(this.f91782k);
            this.f91788q = zM87200h;
            if (zM87200h) {
                m87247j();
            }
            boolean zM87569a = C17961z4.m87569a(this.f91782k);
            this.f91790s = zM87569a;
            if (zM87569a) {
                m87246i();
            }
            m87249l();
            m87240b();
        } catch (C18277g e10) {
            throw C17911r2.m87426a(e10);
        }
    }

    /* JADX INFO: renamed from: H */
    public static List<Integer> m87218H(List<InterfaceC1357d3<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<InterfaceC1357d3<?>> it = list.iterator();
        while (it.hasNext()) {
            int iM7249A = it.next().m7249A(0);
            if (!arrayList2.contains(Integer.valueOf(iM7249A))) {
                arrayList2.add(Integer.valueOf(iM7249A));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            for (InterfaceC1357d3<?> interfaceC1357d3 : list) {
                if (iIntValue == interfaceC1357d3.m7249A(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(interfaceC1357d3)));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m87219I(List<AbstractC1338a> list, Map<InterfaceC1357d3<?>, List<Size>> map) {
        Iterator<AbstractC1338a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().mo7171d() == 4101) {
                return true;
            }
        }
        Iterator<InterfaceC1357d3<?>> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().mo7212c() == 4101) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static Range<Integer> m87220d(Range<Integer> range, Range<Integer> range2, Range<Integer> range3) {
        double dM87223v = m87223v(range2.intersect(range));
        double dM87223v2 = m87223v(range3.intersect(range));
        double dM87223v3 = dM87223v2 / ((double) m87223v(range3));
        double dM87223v4 = dM87223v / ((double) m87223v(range2));
        return (dM87223v2 <= dM87223v ? dM87223v2 != dM87223v ? dM87223v4 >= 0.5d || dM87223v3 <= dM87223v4 : dM87223v3 <= dM87223v4 && (dM87223v3 != dM87223v4 || ((Integer) range3.getLower()).intValue() <= ((Integer) range2.getLower()).intValue()) : dM87223v3 < 0.5d && dM87223v3 < dM87223v4) ? range2 : range3;
    }

    /* JADX INFO: renamed from: q */
    public static int m87221q(C18268b0 c18268b0, int i10, Size size) {
        try {
            return (int) (1.0E9d / ((StreamConfigurationMap) c18268b0.m88811a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(i10, size));
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: u */
    public static int m87222u(Range<Integer> range, Range<Integer> range2) {
        C18595i.m90010j((range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    /* JADX INFO: renamed from: v */
    public static int m87223v(Range<Integer> range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    /* JADX INFO: renamed from: z */
    public static int m87224z(Map<InterfaceC1357d3<?>, C20286d0> map) {
        Iterator<C20286d0> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next().m95755a() == 10) {
                return 10;
            }
        }
        return 8;
    }

    /* JADX INFO: renamed from: A */
    public Pair<Map<InterfaceC1357d3<?>, AbstractC1418s2>, Map<AbstractC1338a, AbstractC1418s2>> m87225A(int i10, List<AbstractC1338a> list, Map<InterfaceC1357d3<?>, List<Size>> map, boolean z10, boolean z11) {
        C17851h4 c17851h4;
        HashMap map2;
        int i11;
        HashMap map3;
        HashMap map4;
        HashMap map5;
        List<AbstractC1426u2> listM87256t;
        HashMap map6;
        List<AbstractC1426u2> list2;
        HashMap map7;
        String str;
        String str2;
        List<AbstractC1338a> list3;
        List<Size> next;
        List<Size> list4;
        boolean z12;
        String str3;
        C17851h4 c17851h5 = this;
        List<AbstractC1338a> list5 = list;
        c17851h5.m87234L();
        ArrayList arrayList = new ArrayList(map.keySet());
        List<Integer> listM87218H = m87218H(arrayList);
        Map<InterfaceC1357d3<?>, C20286d0> mapM87280g = c17851h5.f91796y.m87280g(list5, arrayList, listM87218H);
        b bVarM87242e = c17851h5.m87242e(i10, mapM87280g, z10, m87219I(list, map));
        boolean zM87233K = c17851h5.m87233K(bVarM87242e, list5, map);
        String str4 = ".  May be attempting to bind too many use cases. Existing surfaces: ";
        String str5 = " New configs: ";
        String str6 = "No supported surface combination is found for camera device - Id : ";
        if (!zM87233K) {
            C0986m0.m5057a("No supported surface combination is found for camera device - Id : ", c17851h5.f91780i, ".  May be attempting to bind too many use cases. Existing surfaces: ", list5, " New configs: ", arrayList);
            return null;
        }
        Range<Integer> rangeM87228D = c17851h5.m87228D(list5, arrayList, listM87218H);
        Map<InterfaceC1357d3<?>, List<Size>> mapM87243f = c17851h5.m87243f(map, bVarM87242e, rangeM87228D);
        ArrayList arrayList2 = new ArrayList();
        Iterator<Integer> it = listM87218H.iterator();
        while (it.hasNext()) {
            InterfaceC1357d3<?> interfaceC1357d3 = arrayList.get(it.next().intValue());
            arrayList2.add(c17851h5.m87239a(mapM87243f.get(interfaceC1357d3), interfaceC1357d3.mo7212c()));
            mapM87243f = mapM87243f;
        }
        List<List<Size>> listM87252o = c17851h5.m87252o(arrayList2);
        HashMap map8 = new HashMap();
        HashMap map9 = new HashMap();
        HashMap map10 = new HashMap();
        HashMap map11 = new HashMap();
        boolean zM87196d = C17837f4.m87196d(list5, arrayList);
        int iM87255s = c17851h5.m87255s(list5);
        HashMap map12 = map8;
        if (!c17851h5.f91788q || zM87196d) {
            c17851h4 = c17851h5;
            map2 = map10;
            i11 = iM87255s;
            map3 = map12;
            map4 = map9;
            map5 = map11;
            listM87256t = null;
        } else {
            Iterator<List<Size>> it2 = listM87252o.iterator();
            listM87256t = null;
            while (true) {
                if (!it2.hasNext()) {
                    int i12 = iM87255s;
                    c17851h4 = c17851h5;
                    map2 = map10;
                    i11 = i12;
                    map5 = map11;
                    z12 = zM87233K;
                    str3 = str4;
                    map3 = map12;
                    map4 = map9;
                    break;
                }
                z12 = zM87233K;
                str3 = str4;
                map3 = map12;
                map4 = map9;
                Pair<List<AbstractC1426u2>, Integer> pairM87227C = c17851h5.m87227C(i10, list5, it2.next(), arrayList, listM87218H, iM87255s, map10, map11);
                int i13 = iM87255s;
                c17851h4 = c17851h5;
                map2 = map10;
                i11 = i13;
                map5 = map11;
                listM87256t = c17851h4.m87256t(bVarM87242e, (List) pairM87227C.first);
                if (listM87256t != null && !C17837f4.m87193a(map2, map5, listM87256t)) {
                    listM87256t = null;
                }
                if (listM87256t != null) {
                    if (C17837f4.m87195c(c17851h4.f91782k, listM87256t)) {
                        break;
                    }
                    listM87256t = null;
                }
                map2.clear();
                map5.clear();
                map10 = map2;
                c17851h5 = c17851h4;
                iM87255s = i11;
                map11 = map5;
                map12 = map3;
                map9 = map4;
                str4 = str3;
                list5 = list;
                zM87233K = z12;
            }
            if (listM87256t == null && !z12) {
                C0986m0.m5057a("No supported surface combination is found for camera device - Id : ", c17851h4.f91780i, str3, list, " New configs: ", arrayList);
                return null;
            }
        }
        Iterator<List<Size>> it3 = listM87252o.iterator();
        int i14 = Integer.MAX_VALUE;
        int iIntValue = Integer.MAX_VALUE;
        int i15 = Integer.MAX_VALUE;
        boolean z13 = false;
        boolean z14 = false;
        List<Size> list6 = null;
        List<Size> list7 = null;
        while (true) {
            if (it3.hasNext()) {
                int i16 = i11;
                String str7 = str6;
                int i17 = i14;
                next = it3.next();
                str2 = str7;
                list2 = listM87256t;
                map7 = map5;
                str = str5;
                int i18 = iIntValue;
                list3 = list;
                map6 = map2;
                Pair<List<AbstractC1426u2>, Integer> pairM87227C2 = m87227C(i10, list3, next, arrayList, listM87218H, i16, null, null);
                c17851h4 = this;
                List<AbstractC1426u2> list8 = (List) pairM87227C2.first;
                iIntValue = ((Integer) pairM87227C2.second).intValue();
                boolean z15 = rangeM87228D == null || i16 <= iIntValue || iIntValue >= ((Integer) rangeM87228D.getLower()).intValue();
                if (!z13 && c17851h4.m87241c(bVarM87242e, list8)) {
                    if (i18 == i17 || i18 < iIntValue) {
                        list6 = next;
                        i18 = iIntValue;
                    }
                    if (z15) {
                        if (!z14) {
                            list6 = next;
                            i18 = iIntValue;
                            z13 = true;
                        }
                    }
                }
                if (list2 == null || z14 || c17851h4.m87256t(bVarM87242e, list8) == null) {
                    i15 = i15;
                } else {
                    int i19 = i15;
                    if (i19 != i17 && i19 >= iIntValue) {
                        i15 = i19;
                    } else {
                        list7 = next;
                        i15 = iIntValue;
                    }
                    if (!z15) {
                        continue;
                    } else {
                        if (z13) {
                            list4 = next;
                            i15 = iIntValue;
                            iIntValue = i18;
                            next = list6;
                            break;
                        }
                        list7 = next;
                        i15 = iIntValue;
                        z14 = true;
                    }
                }
                listM87256t = list2;
                i11 = i16;
                iIntValue = i18;
                i14 = i17;
                str6 = str2;
                map2 = map6;
                map5 = map7;
                str5 = str;
            } else {
                map6 = map2;
                list2 = listM87256t;
                map7 = map5;
                str = str5;
                str2 = str6;
                list3 = list;
                next = list6;
            }
            list4 = list7;
            break;
        }
        if (next == null) {
            throw new IllegalArgumentException(str2 + c17851h4.f91780i + " and Hardware level: " + c17851h4.f91784m + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list3 + str + arrayList);
        }
        Range<Integer> rangeM87253p = rangeM87228D != null ? c17851h4.m87253p(rangeM87228D, iIntValue) : null;
        for (InterfaceC1357d3<?> interfaceC1357d4 : arrayList) {
            AbstractC1418s2.a aVarMo7366f = AbstractC1418s2.m7576a(next.get(listM87218H.indexOf(Integer.valueOf(arrayList.indexOf(interfaceC1357d4))))).mo7362b((C20286d0) C18595i.m90007g(mapM87280g.get(interfaceC1357d4))).mo7364d(C17837f4.m87197e(interfaceC1357d4)).mo7366f(z11);
            if (rangeM87253p != null) {
                aVarMo7366f.mo7363c(rangeM87253p);
            }
            map4.put(interfaceC1357d4, aVarMo7366f.mo7361a());
        }
        if (list2 != null && iIntValue == i15 && next.size() == list4.size()) {
            for (int i20 = 0; i20 < next.size(); i20++) {
                if (next.get(i20).equals(list4.get(i20))) {
                }
            }
            if (!C17837f4.m87203k(c17851h4.f91782k, list3, map4, map3)) {
                C17837f4.m87204l(map4, map3, map6, map7, list2);
            }
        }
        return new Pair<>(map4, map3);
    }

    /* JADX INFO: renamed from: B */
    public final List<C1422t2> m87226B(b bVar) {
        if (this.f91776e.containsKey(bVar)) {
            return this.f91776e.get(bVar);
        }
        List<C1422t2> arrayList = new ArrayList<>();
        if (bVar.mo87164d()) {
            if (bVar.mo87161a() == 0) {
                arrayList.addAll(this.f91778g);
            }
        } else if (bVar.mo87162b() == 8) {
            int iMo87161a = bVar.mo87161a();
            if (iMo87161a == 1) {
                arrayList = this.f91774c;
            } else if (iMo87161a != 2) {
                arrayList.addAll(bVar.mo87163c() ? this.f91775d : this.f91772a);
            } else {
                arrayList.addAll(this.f91773b);
                arrayList.addAll(this.f91772a);
            }
        } else if (bVar.mo87162b() == 10 && bVar.mo87161a() == 0) {
            arrayList.addAll(this.f91777f);
        }
        this.f91776e.put(bVar, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: C */
    public final Pair<List<AbstractC1426u2>, Integer> m87227C(int i10, List<AbstractC1338a> list, List<Size> list2, List<InterfaceC1357d3<?>> list3, List<Integer> list4, int i11, Map<Integer, AbstractC1338a> map, Map<Integer, InterfaceC1357d3<?>> map2) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC1338a abstractC1338a : list) {
            arrayList.add(abstractC1338a.mo7174g());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), abstractC1338a);
            }
        }
        for (int i12 = 0; i12 < list2.size(); i12++) {
            Size size = list2.get(i12);
            InterfaceC1357d3<?> interfaceC1357d3 = list3.get(list4.get(i12).intValue());
            int iMo7212c = interfaceC1357d3.mo7212c();
            arrayList.add(AbstractC1426u2.m7599h(i10, iMo7212c, size, m87230F(iMo7212c)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), interfaceC1357d3);
            }
            i11 = m87229E(i11, interfaceC1357d3.mo7212c(), size);
        }
        return new Pair<>(arrayList, Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: D */
    public final Range<Integer> m87228D(List<AbstractC1338a> list, List<InterfaceC1357d3<?>> list2, List<Integer> list3) {
        Iterator<AbstractC1338a> it = list.iterator();
        Range<Integer> rangeM87231G = null;
        while (it.hasNext()) {
            rangeM87231G = m87231G(it.next().mo7175h(), rangeM87231G);
        }
        Iterator<Integer> it2 = list3.iterator();
        while (it2.hasNext()) {
            rangeM87231G = m87231G(list2.get(it2.next().intValue()).m7260x(null), rangeM87231G);
        }
        return rangeM87231G;
    }

    /* JADX INFO: renamed from: E */
    public final int m87229E(int i10, int i11, Size size) {
        return Math.min(i10, m87221q(this.f91782k, i11, size));
    }

    /* JADX INFO: renamed from: F */
    public AbstractC1430v2 m87230F(int i10) {
        if (!this.f91792u.contains(Integer.valueOf(i10))) {
            m87237O(this.f91791t.mo7399j(), C14713d.f80320e, i10);
            m87237O(this.f91791t.mo7398h(), C14713d.f80322g, i10);
            m87236N(this.f91791t.mo7395d(), i10);
            m87238P(this.f91791t.mo7400l(), i10);
            this.f91792u.add(Integer.valueOf(i10));
        }
        return this.f91791t;
    }

    /* JADX INFO: renamed from: G */
    public final Range<Integer> m87231G(Range<Integer> range, Range<Integer> range2) {
        if (range2 == null) {
            return range;
        }
        if (range != null) {
            try {
                return range2.intersect(range);
            } catch (IllegalArgumentException unused) {
            }
        }
        return range2;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m87232J() {
        int[] iArrM88883b = this.f91782k.m88812b().m88883b();
        if (iArrM88883b == null) {
            return false;
        }
        for (int i10 : iArrM88883b) {
            if (i10 == 4101) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m87233K(b bVar, List<AbstractC1338a> list, Map<InterfaceC1357d3<?>, List<Size>> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC1338a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().mo7174g());
        }
        C2070d c2070d = new C2070d();
        for (InterfaceC1357d3<?> interfaceC1357d3 : map.keySet()) {
            List<Size> list2 = map.get(interfaceC1357d3);
            C18595i.m90002b((list2 == null || list2.isEmpty()) ? false : true, "No available output size is found for " + interfaceC1357d3 + ".");
            Size size = (Size) Collections.min(list2, c2070d);
            int iMo7212c = interfaceC1357d3.mo7212c();
            arrayList.add(AbstractC1426u2.m7599h(bVar.mo87161a(), iMo7212c, size, m87230F(iMo7212c)));
        }
        return m87241c(bVar, arrayList);
    }

    /* JADX INFO: renamed from: L */
    public final void m87234L() {
        this.f91793v.m87217g();
        if (this.f91791t == null) {
            m87249l();
        } else {
            this.f91791t = AbstractC1430v2.m7607a(this.f91791t.mo7394b(), this.f91791t.mo7399j(), this.f91793v.m87216f(), this.f91791t.mo7398h(), this.f91791t.mo7397f(), this.f91791t.mo7395d(), this.f91791t.mo7400l());
        }
    }

    /* JADX INFO: renamed from: M */
    public AbstractC1426u2 m87235M(int i10, int i11, Size size) {
        return AbstractC1426u2.m7599h(i10, i11, size, m87230F(i11));
    }

    /* JADX INFO: renamed from: N */
    public final void m87236N(Map<Integer, Size> map, int i10) {
        Size sizeM87254r = m87254r(this.f91782k.m88812b().m88885d(), i10, true);
        if (sizeM87254r != null) {
            map.put(Integer.valueOf(i10), sizeM87254r);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m87237O(Map<Integer, Size> map, Size size, int i10) {
        if (this.f91787p) {
            Size sizeM87254r = m87254r(this.f91782k.m88812b().m88885d(), i10, false);
            Integer numValueOf = Integer.valueOf(i10);
            if (sizeM87254r != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeM87254r), new C2070d());
            }
            map.put(numValueOf, size);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m87238P(Map<Integer, Size> map, int i10) {
        StreamConfigurationMap streamConfigurationMap;
        if (Build.VERSION.SDK_INT < 31 || !this.f91789r || (streamConfigurationMap = (StreamConfigurationMap) this.f91782k.m88811a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) == null) {
            return;
        }
        map.put(Integer.valueOf(i10), m87254r(streamConfigurationMap, i10, true));
    }

    /* JADX INFO: renamed from: a */
    public List<Size> m87239a(List<Size> list, int i10) {
        Rational rational;
        int iM92663a = this.f91794w.m92663a(this.f91780i, this.f91782k);
        if (iM92663a == 0) {
            rational = C2067a.f9489a;
        } else if (iM92663a == 1) {
            rational = C2067a.f9491c;
        } else if (iM92663a != 2) {
            rational = null;
        } else {
            Size sizeM7608c = m87230F(256).m7608c(256);
            rational = new Rational(sizeM7608c.getWidth(), sizeM7608c.getHeight());
        }
        if (rational != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Size size : list) {
                if (C2067a.m8831a(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.f91795x.m92659a(AbstractC1426u2.m7598e(i10), list);
    }

    /* JADX INFO: renamed from: b */
    public final void m87240b() {
    }

    /* JADX INFO: renamed from: c */
    public boolean m87241c(b bVar, List<AbstractC1426u2> list) {
        Iterator<C1422t2> it = m87226B(bVar).iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            z10 = it.next().m7590d(list) != null;
            if (z10) {
                break;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: e */
    public final b m87242e(int i10, Map<InterfaceC1357d3<?>, C20286d0> map, boolean z10, boolean z11) {
        int iM87224z = m87224z(map);
        if (i10 != 0 && z11) {
            C3050d0.m13405a("Camera device id is %s. Ultra HDR is not currently supported in %s camera mode.", new Object[]{this.f91780i, C1372h0.m7325a(i10)});
            return null;
        }
        if (i10 == 0 || iM87224z != 10) {
            return b.m87261e(i10, iM87224z, z10, z11);
        }
        C3050d0.m13405a("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", new Object[]{this.f91780i, C1372h0.m7325a(i10)});
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final Map<InterfaceC1357d3<?>, List<Size>> m87243f(Map<InterfaceC1357d3<?>, List<Size>> map, b bVar, Range<Integer> range) {
        HashMap map2 = new HashMap();
        for (InterfaceC1357d3<?> interfaceC1357d3 : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap map3 = new HashMap();
            for (Size size : map.get(interfaceC1357d3)) {
                int iMo7212c = interfaceC1357d3.mo7212c();
                AbstractC1426u2.a aVarMo7376c = AbstractC1426u2.m7599h(bVar.mo87161a(), iMo7212c, size, m87230F(iMo7212c)).mo7376c();
                int iM87221q = range != null ? m87221q(this.f91782k, iMo7212c, size) : Integer.MAX_VALUE;
                Set hashSet = (Set) map3.get(aVarMo7376c);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map3.put(aVarMo7376c, hashSet);
                }
                if (!hashSet.contains(Integer.valueOf(iM87221q))) {
                    arrayList.add(size);
                    hashSet.add(Integer.valueOf(iM87221q));
                }
            }
            map2.put(interfaceC1357d3, arrayList);
        }
        return map2;
    }

    /* JADX INFO: renamed from: g */
    public final void m87244g() {
        this.f91777f.addAll(C17918s3.m87456b());
    }

    /* JADX INFO: renamed from: h */
    public final void m87245h() {
        this.f91774c.addAll(C17918s3.m87458d());
    }

    /* JADX INFO: renamed from: i */
    public final void m87246i() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f91775d.addAll(C17918s3.m87463i());
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m87247j() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f91779h.addAll(C17918s3.m87465k());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m87248k() {
        this.f91772a.addAll(C17918s3.m87455a(this.f91784m, this.f91785n, this.f91786o));
        this.f91772a.addAll(this.f91783l.m92631a(this.f91780i));
    }

    /* JADX INFO: renamed from: l */
    public final void m87249l() {
        this.f91791t = AbstractC1430v2.m7607a(C14713d.f80318c, new HashMap(), this.f91793v.m87216f(), new HashMap(), m87257w(), new HashMap(), new HashMap());
    }

    /* JADX INFO: renamed from: m */
    public final void m87250m() {
        this.f91778g.addAll(C17918s3.m87466l());
    }

    /* JADX INFO: renamed from: n */
    public final void m87251n() {
        this.f91773b.addAll(C17918s3.m87467m());
    }

    /* JADX INFO: renamed from: o */
    public final List<List<Size>> m87252o(List<List<Size>> list) {
        Iterator<List<Size>> it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= it.next().size();
        }
        if (size == 0) {
            C16412h0.m82600a("Failed to find supported resolutions.");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / list.get(0).size();
        int i11 = size;
        for (int i12 = 0; i12 < list.size(); i12++) {
            List<Size> list2 = list.get(i12);
            for (int i13 = 0; i13 < size; i13++) {
                ((List) arrayList.get(i13)).add(list2.get((i13 % i11) / size2));
            }
            if (i12 < list.size() - 1) {
                i11 = size2;
                size2 /= list.get(i12 + 1).size();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    public final Range<Integer> m87253p(Range<Integer> range, int i10) {
        if (range != null) {
            Range<Integer> rangeM87220d = AbstractC1418s2.f6537a;
            if (!range.equals(rangeM87220d)) {
                Range<Integer>[] rangeArr = (Range[]) this.f91782k.m88811a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                if (rangeArr == null) {
                    return rangeM87220d;
                }
                Range<T> range2 = new Range<>(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i10)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i10)));
                int iM87223v = 0;
                for (Range<Integer> range3 : rangeArr) {
                    if (i10 >= ((Integer) range3.getLower()).intValue()) {
                        if (rangeM87220d.equals(AbstractC1418s2.f6537a)) {
                            rangeM87220d = range3;
                        }
                        if (range3.equals(range2)) {
                            return range3;
                        }
                        try {
                            int iM87223v2 = m87223v(range3.intersect(range2));
                            if (iM87223v == 0) {
                                iM87223v = iM87223v2;
                            } else {
                                if (iM87223v2 >= iM87223v) {
                                    rangeM87220d = m87220d(range2, rangeM87220d, range3);
                                    iM87223v = m87223v(range2.intersect(rangeM87220d));
                                }
                                range3 = rangeM87220d;
                            }
                        } catch (IllegalArgumentException unused) {
                            if (iM87223v != 0 || (m87222u(range3, range2) >= m87222u(rangeM87220d, range2) && (m87222u(range3, range2) != m87222u(rangeM87220d, range2) || (((Integer) range3.getLower()).intValue() <= ((Integer) rangeM87220d.getUpper()).intValue() && m87223v(range3) >= m87223v(rangeM87220d))))) {
                            }
                        }
                        rangeM87220d = range3;
                    }
                }
                return rangeM87220d;
            }
        }
        return AbstractC1418s2.f6537a;
    }

    /* JADX INFO: renamed from: r */
    public final Size m87254r(StreamConfigurationMap streamConfigurationMap, int i10, boolean z10) {
        Size[] sizeArrM87260a;
        Size[] outputSizes = i10 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i10);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        C2070d c2070d = new C2070d();
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), c2070d);
        Size size2 = C14713d.f80316a;
        if (z10 && (sizeArrM87260a = a.m87260a(streamConfigurationMap, i10)) != null && sizeArrM87260a.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(sizeArrM87260a), c2070d);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), c2070d);
    }

    /* JADX INFO: renamed from: s */
    public final int m87255s(List<AbstractC1338a> list) {
        int iM87229E = Integer.MAX_VALUE;
        for (AbstractC1338a abstractC1338a : list) {
            iM87229E = m87229E(iM87229E, abstractC1338a.mo7171d(), abstractC1338a.mo7173f());
        }
        return iM87229E;
    }

    /* JADX INFO: renamed from: t */
    public List<AbstractC1426u2> m87256t(b bVar, List<AbstractC1426u2> list) {
        if (!C17837f4.m87206n(bVar)) {
            return null;
        }
        Iterator<C1422t2> it = this.f91779h.iterator();
        while (it.hasNext()) {
            List<AbstractC1426u2> listM7590d = it.next().m7590d(list);
            if (listM7590d != null) {
                return listM7590d;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public final Size m87257w() {
        try {
            int i10 = Integer.parseInt(this.f91780i);
            CamcorderProfile camcorderProfileMo87174a = this.f91781j.mo87175b(i10, 1) ? this.f91781j.mo87174a(i10, 1) : null;
            return camcorderProfileMo87174a != null ? new Size(camcorderProfileMo87174a.videoFrameWidth, camcorderProfileMo87174a.videoFrameHeight) : m87258x(i10);
        } catch (NumberFormatException unused) {
            return m87259y();
        }
    }

    /* JADX INFO: renamed from: x */
    public final Size m87258x(int i10) {
        CamcorderProfile camcorderProfileMo87174a;
        Size size = C14713d.f80319d;
        boolean zMo87175b = this.f91781j.mo87175b(i10, 10);
        InterfaceC17832f interfaceC17832f = this.f91781j;
        if (zMo87175b) {
            camcorderProfileMo87174a = interfaceC17832f.mo87174a(i10, 10);
        } else {
            boolean zMo87175b2 = interfaceC17832f.mo87175b(i10, 8);
            InterfaceC17832f interfaceC17832f2 = this.f91781j;
            if (zMo87175b2) {
                camcorderProfileMo87174a = interfaceC17832f2.mo87174a(i10, 8);
            } else {
                boolean zMo87175b3 = interfaceC17832f2.mo87175b(i10, 12);
                InterfaceC17832f interfaceC17832f3 = this.f91781j;
                if (zMo87175b3) {
                    camcorderProfileMo87174a = interfaceC17832f3.mo87174a(i10, 12);
                } else {
                    boolean zMo87175b4 = interfaceC17832f3.mo87175b(i10, 6);
                    InterfaceC17832f interfaceC17832f4 = this.f91781j;
                    if (zMo87175b4) {
                        camcorderProfileMo87174a = interfaceC17832f4.mo87174a(i10, 6);
                    } else {
                        boolean zMo87175b5 = interfaceC17832f4.mo87175b(i10, 5);
                        InterfaceC17832f interfaceC17832f5 = this.f91781j;
                        if (zMo87175b5) {
                            camcorderProfileMo87174a = interfaceC17832f5.mo87174a(i10, 5);
                        } else {
                            camcorderProfileMo87174a = interfaceC17832f5.mo87175b(i10, 4) ? this.f91781j.mo87174a(i10, 4) : null;
                        }
                    }
                }
            }
        }
        return camcorderProfileMo87174a != null ? new Size(camcorderProfileMo87174a.videoFrameWidth, camcorderProfileMo87174a.videoFrameHeight) : size;
    }

    /* JADX INFO: renamed from: y */
    public final Size m87259y() {
        Size[] outputSizes = this.f91782k.m88812b().m88885d().getOutputSizes(MediaRecorder.class);
        if (outputSizes == null) {
            return C14713d.f80319d;
        }
        Arrays.sort(outputSizes, new C2070d(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = C14713d.f80321f;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return C14713d.f80319d;
    }
}
