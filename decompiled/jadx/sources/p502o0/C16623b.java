package p502o0;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import com.baidu.p055ar.C2968b0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1368g0;
import p022b0.InterfaceC1385k1;
import p022b0.InterfaceC1421t1;
import p038c0.C2067a;
import p038c0.C2070d;
import p038c0.C2083q;
import p318f0.C13465k;
import p484n0.C16373c;
import p742y.C20303h1;

/* JADX INFO: renamed from: o0.b */
/* JADX INFO: loaded from: classes.dex */
public class C16623b {

    /* JADX INFO: renamed from: h */
    public static final double f86428h = Math.sqrt(2.3703703703703702d);

    /* JADX INFO: renamed from: a */
    public final Size f86429a;

    /* JADX INFO: renamed from: b */
    public final Rational f86430b;

    /* JADX INFO: renamed from: c */
    public final Rational f86431c;

    /* JADX INFO: renamed from: d */
    public final Set<InterfaceC1357d3<?>> f86432d;

    /* JADX INFO: renamed from: e */
    public final C13465k f86433e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1364f0 f86434f;

    /* JADX INFO: renamed from: g */
    public final Map<InterfaceC1357d3<?>, List<Size>> f86435g;

    /* JADX INFO: renamed from: o0.b$a */
    public static class a implements Comparator<Rational> {

        /* JADX INFO: renamed from: a */
        public final Rational f86436a;

        /* JADX INFO: renamed from: b */
        public final boolean f86437b;

        public a(Rational rational, boolean z10) {
            this.f86436a = rational;
            this.f86437b = z10;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            float fM83315c = C16623b.m83315c(rational, this.f86436a);
            float fM83315c2 = C16623b.m83315c(rational2, this.f86436a);
            return this.f86437b ? Float.compare(fM83315c2, fM83315c) : Float.compare(fM83315c, fM83315c2);
        }
    }

    public C16623b(Size size, InterfaceC1364f0 interfaceC1364f0, Set<InterfaceC1357d3<?>> set, C13465k c13465k) {
        this.f86435g = new HashMap();
        this.f86429a = size;
        Rational rationalM83324u = m83324u(size);
        this.f86430b = rationalM83324u;
        this.f86431c = m83322n(rationalM83324u);
        this.f86434f = interfaceC1364f0;
        this.f86432d = set;
        this.f86433e = c13465k;
    }

    /* JADX INFO: renamed from: A */
    public static boolean m83308A(Collection<Size> collection, Size size) {
        Iterator<Size> it = collection.iterator();
        while (it.hasNext()) {
            if (!m83326y(it.next(), size)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public static List<Size> m83309E(List<Size> list) {
        return list.isEmpty() ? list : new ArrayList(new LinkedHashSet(list));
    }

    /* JADX INFO: renamed from: F */
    public static Rect m83310F(Rect rect) {
        return new Rect(rect.top, rect.left, rect.bottom, rect.right);
    }

    /* JADX INFO: renamed from: L */
    public static void m83311L(List<Size> list) {
        Collections.sort(list, new C2070d(true));
    }

    /* JADX INFO: renamed from: M */
    public static Rational m83312M(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    /* JADX INFO: renamed from: N */
    public static Rational m83313N(Size size) {
        Rational rational = C2067a.f9489a;
        if (C2067a.m8831a(size, rational)) {
            return rational;
        }
        Rational rational2 = C2067a.f9491c;
        return C2067a.m8831a(size, rational2) ? rational2 : m83312M(size);
    }

    /* JADX INFO: renamed from: c */
    public static float m83315c(Rational rational, Rational rational2) {
        float fFloatValue = rational.floatValue();
        float fFloatValue2 = rational2.floatValue();
        return fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
    }

    /* JADX INFO: renamed from: e */
    public static List<Size> m83316e(List<Size> list) {
        Rational rationalM83312M;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            Iterator it = map.keySet().iterator();
            do {
                if (!it.hasNext()) {
                    rationalM83312M = null;
                    break;
                }
                rationalM83312M = (Rational) it.next();
            } while (!C2067a.m8831a(size, rationalM83312M));
            if (rationalM83312M != null) {
                Size size2 = (Size) map.get(rationalM83312M);
                Objects.requireNonNull(size2);
                if (size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth() || (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight())) {
                }
            } else {
                rationalM83312M = m83312M(size);
            }
            arrayList.add(size);
            map.put(rationalM83312M, size);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static List<Size> m83317f(Collection<Size> collection, List<Size> list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (m83308A(collection, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static List<Size> m83318g(Rational rational, List<Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (C2067a.m8831a(size, rational)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static Rational m83319h(Size size) {
        return ((double) size.getWidth()) / ((double) size.getHeight()) > f86428h ? C2067a.f9491c : C2067a.f9489a;
    }

    /* JADX INFO: renamed from: k */
    public static Rect m83320k(Rational rational, Size size) {
        RectF rectF;
        RectF rectF2;
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rationalM83312M = m83312M(size);
        if (rational.floatValue() == rationalM83312M.floatValue()) {
            rectF2 = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, width, height);
        } else {
            if (rational.floatValue() > rationalM83312M.floatValue()) {
                float f10 = width;
                float fFloatValue = f10 / rational.floatValue();
                float f11 = (height - fFloatValue) / 2.0f;
                rectF = new RectF(LlmConfig.TEMPERATURE_MIN, f11, f10, fFloatValue + f11);
            } else {
                float f12 = height;
                float fFloatValue2 = rational.floatValue() * f12;
                float f13 = (width - fFloatValue2) / 2.0f;
                rectF = new RectF(f13, LlmConfig.TEMPERATURE_MIN, fFloatValue2 + f13, f12);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    /* JADX INFO: renamed from: m */
    public static Rect m83321m(Size size, Size size2) {
        return m83320k(m83312M(size2), size);
    }

    /* JADX INFO: renamed from: n */
    public static Rational m83322n(Rational rational) {
        Rational rational2 = C2067a.f9489a;
        if (rational.equals(rational2)) {
            return C2067a.f9491c;
        }
        if (rational.equals(C2067a.f9491c)) {
            return rational2;
        }
        C2968b0.m13077a("Invalid sensor aspect-ratio: ", rational);
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static List<Size> m83323p(Collection<Size> collection, List<Size> list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        List<Size> listM83309E = m83309E(list);
        ArrayList arrayList = new ArrayList();
        for (Size size : listM83309E) {
            if (m83327z(collection, size)) {
                arrayList.add(size);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: u */
    public static Rational m83324u(Size size) {
        Rational rationalM83319h = m83319h(size);
        C20303h1.m95784a("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + size + ") is " + rationalM83319h + ".");
        return rationalM83319h;
    }

    /* JADX INFO: renamed from: w */
    public static List<Size> m83325w(List<Pair<Integer, Size[]>> list) {
        for (Pair<Integer, Size[]> pair : list) {
            if (((Integer) pair.first).equals(34)) {
                return Arrays.asList((Size[]) pair.second);
            }
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m83326y(Size size, Size size2) {
        return size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth();
    }

    /* JADX INFO: renamed from: z */
    public static boolean m83327z(Collection<Size> collection, Size size) {
        Iterator<Size> it = collection.iterator();
        while (it.hasNext()) {
            if (m83326y(it.next(), size)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m83328B(Rational rational, Size size) {
        if (this.f86430b.equals(rational) || C2067a.m8831a(size, rational)) {
            return false;
        }
        return m83336b(this.f86430b.floatValue(), rational.floatValue(), m83313N(size).floatValue());
    }

    /* JADX INFO: renamed from: C */
    public final boolean m83329C(Size size, Size size2) {
        return m83328B(m83313N(size), size2);
    }

    /* JADX INFO: renamed from: D */
    public final boolean m83330D() {
        Iterator<Size> it = m83340l().iterator();
        while (it.hasNext()) {
            if (!C2067a.m8831a(it.next(), this.f86431c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public final List<Size> m83331G(List<Size> list, boolean z10) {
        Map<Rational, List<Size>> mapM83347x = m83347x(list);
        ArrayList arrayList = new ArrayList(mapM83347x.keySet());
        m83335K(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Rational rational : arrayList) {
            if (!rational.equals(C2067a.f9491c) && !rational.equals(C2067a.f9489a)) {
                List<Size> list2 = mapM83347x.get(rational);
                Objects.requireNonNull(list2);
                arrayList2.addAll(m83333I(rational, list2, z10));
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: H */
    public final List<Size> m83332H(List<Size> list) {
        ArrayList arrayList = new ArrayList();
        if (m83330D()) {
            arrayList.addAll(m83333I(this.f86430b, list, false));
        }
        arrayList.addAll(m83333I(this.f86431c, list, false));
        arrayList.addAll(m83331G(list, false));
        if (arrayList.isEmpty()) {
            C20303h1.m95795l("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(m83331G(list, true));
        }
        C20303h1.m95784a("ResolutionsMerger", "Parent resolutions: " + arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: I */
    public final List<Size> m83333I(Rational rational, List<Size> list, boolean z10) {
        List<Size> listM83318g = m83318g(rational, list);
        m83311L(listM83318g);
        HashSet hashSet = new HashSet(listM83318g);
        Iterator<InterfaceC1357d3<?>> it = this.f86432d.iterator();
        while (it.hasNext()) {
            List<Size> listM83346v = m83346v(it.next());
            if (!z10) {
                listM83346v = m83337d(rational, listM83346v);
            }
            if (listM83346v.isEmpty()) {
                return new ArrayList();
            }
            listM83318g = m83317f(listM83346v, listM83318g);
            hashSet.retainAll(m83323p(listM83346v, listM83318g));
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : listM83318g) {
            if (!hashSet.contains(size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m83334J() {
        boolean z10;
        C16373c c16373cM7385I;
        Iterator<InterfaceC1357d3<?>> it = this.f86432d.iterator();
        while (true) {
            z10 = false;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1357d3<?> next = it.next();
            if (!next.m7256V(false) && (next instanceof InterfaceC1385k1) && (c16373cM7385I = ((InterfaceC1385k1) next).m7385I(null)) != null) {
                z10 = true;
                if (c16373cM7385I.m82467a() == 1) {
                    break;
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: K */
    public final void m83335K(List<Rational> list) {
        Collections.sort(list, new a(m83312M(this.f86429a), true));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m83336b(float f10, float f11, float f12) {
        if (f10 != f11 && f11 != f12) {
            if (f10 > f11) {
                return f11 < f12;
            }
            if (f11 > f12) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final List<Size> m83337d(Rational rational, List<Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Size size : list) {
            if (!m83328B(rational, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final List<Size> m83338i() {
        return this.f86434f.mo7278e(34);
    }

    /* JADX INFO: renamed from: j */
    public final List<Size> m83339j() {
        return this.f86434f.mo7280h(34);
    }

    /* JADX INFO: renamed from: l */
    public final Set<Size> m83340l() {
        HashSet hashSet = new HashSet();
        Iterator<InterfaceC1357d3<?>> it = this.f86432d.iterator();
        while (it.hasNext()) {
            hashSet.addAll(m83346v(it.next()));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: o */
    public List<Size> m83341o(InterfaceC1421t1 interfaceC1421t1) {
        List<Size> listM83339j = m83339j();
        if (m83334J()) {
            ArrayList arrayList = new ArrayList(listM83339j);
            arrayList.addAll(m83338i());
            listM83339j = arrayList;
        }
        List list = (List) interfaceC1421t1.mo7353h(InterfaceC1385k1.f6392q, null);
        if (list != null) {
            listM83339j = m83325w(list);
        }
        return m83332H(listM83339j);
    }

    /* JADX INFO: renamed from: q */
    public Size m83342q(Size size, InterfaceC1357d3<?> interfaceC1357d3) {
        List<Size> listM83346v = m83346v(interfaceC1357d3);
        for (Size size2 : listM83346v) {
            if (!m83329C(size, size2) && !m83326y(size2, size)) {
                return size2;
            }
        }
        for (Size size3 : listM83346v) {
            if (!m83326y(size3, size)) {
                return size3;
            }
        }
        return size;
    }

    /* JADX INFO: renamed from: r */
    public Size m83343r(Size size, InterfaceC1357d3<?> interfaceC1357d3) {
        Iterator<Size> it = m83346v(interfaceC1357d3).iterator();
        while (it.hasNext()) {
            Size sizeM8949m = C2083q.m8949m(m83321m(it.next(), size));
            if (!m83326y(sizeM8949m, size)) {
                return sizeM8949m;
            }
        }
        return size;
    }

    /* JADX INFO: renamed from: s */
    public Pair<Rect, Size> m83344s(InterfaceC1357d3<?> interfaceC1357d3, Rect rect, int i10, boolean z10) {
        boolean z11;
        if (C2083q.m8945i(i10)) {
            rect = m83310F(rect);
            z11 = true;
        } else {
            z11 = false;
        }
        Pair<Rect, Size> pairM83345t = m83345t(rect, interfaceC1357d3, z10);
        Rect rectM83310F = (Rect) pairM83345t.first;
        Size sizeM8950n = (Size) pairM83345t.second;
        if (z11) {
            sizeM8950n = C2083q.m8950n(sizeM8950n);
            rectM83310F = m83310F(rectM83310F);
        }
        return new Pair<>(rectM83310F, sizeM8950n);
    }

    /* JADX INFO: renamed from: t */
    public final Pair<Rect, Size> m83345t(Rect rect, InterfaceC1357d3<?> interfaceC1357d3, boolean z10) {
        Size sizeM83342q;
        if (z10) {
            sizeM83342q = m83343r(C2083q.m8949m(rect), interfaceC1357d3);
        } else {
            Size sizeM8949m = C2083q.m8949m(rect);
            sizeM83342q = m83342q(sizeM8949m, interfaceC1357d3);
            rect = m83321m(sizeM8949m, sizeM83342q);
        }
        return new Pair<>(rect, sizeM83342q);
    }

    /* JADX INFO: renamed from: v */
    public final List<Size> m83346v(InterfaceC1357d3<?> interfaceC1357d3) {
        if (!this.f86432d.contains(interfaceC1357d3)) {
            C2968b0.m13077a("Invalid child config: ", interfaceC1357d3);
            return null;
        }
        if (this.f86435g.containsKey(interfaceC1357d3)) {
            List<Size> list = this.f86435g.get(interfaceC1357d3);
            Objects.requireNonNull(list);
            return list;
        }
        List<Size> listM83316e = m83316e(this.f86433e.m72087m(interfaceC1357d3));
        this.f86435g.put(interfaceC1357d3, listM83316e);
        return listM83316e;
    }

    /* JADX INFO: renamed from: x */
    public final Map<Rational, List<Size>> m83347x(List<Size> list) {
        List arrayList;
        HashMap map = new HashMap();
        Rational rational = C2067a.f9489a;
        map.put(rational, new ArrayList());
        Rational rational2 = C2067a.f9491c;
        map.put(rational2, new ArrayList());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(rational);
        arrayList2.add(rational2);
        for (Size size : list) {
            if (size.getHeight() > 0) {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList = null;
                        break;
                    }
                    Rational rational3 = (Rational) it.next();
                    if (C2067a.m8831a(size, rational3)) {
                        arrayList = (List) map.get(rational3);
                        break;
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    Rational rationalM83312M = m83312M(size);
                    arrayList2.add(rationalM83312M);
                    map.put(rationalM83312M, arrayList);
                }
                arrayList.add(size);
            }
        }
        return map;
    }

    public C16623b(Size size, InterfaceC1364f0 interfaceC1364f0, Set<InterfaceC1357d3<?>> set) {
        this(size, interfaceC1364f0, set, new C13465k(interfaceC1364f0, size));
    }

    public C16623b(InterfaceC1368g0 interfaceC1368g0, Set<InterfaceC1357d3<?>> set) {
        this(C2083q.m8949m(interfaceC1368g0.mo7293e().mo7203d()), interfaceC1368g0.mo7299k(), set);
    }
}
