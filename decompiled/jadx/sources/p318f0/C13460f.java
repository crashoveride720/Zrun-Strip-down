package p318f0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageCapture;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p022b0.AbstractC1338a;
import p022b0.AbstractC1369g1;
import p022b0.AbstractC1418s2;
import p022b0.C1351c2;
import p022b0.C1377i1;
import p022b0.C1386k2;
import p022b0.C1390l2;
import p022b0.C1398n2;
import p022b0.C1425u1;
import p022b0.InterfaceC1349c0;
import p022b0.InterfaceC1354d0;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1362e3;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1368g0;
import p022b0.InterfaceC1420t0;
import p022b0.InterfaceC1439y;
import p038c0.C2083q;
import p270d0.C12936a;
import p425k0.C15174z0;
import p490n6.C16412h0;
import p502o0.C16627f;
import p630t1.C18595i;
import p630t1.InterfaceC18587a;
import p742y.AbstractC20312j2;
import p742y.AbstractC20324n;
import p742y.C20286d0;
import p742y.C20299g1;
import p742y.C20303h1;
import p742y.C20308i2;
import p742y.C20316k2;
import p742y.C20332p1;
import p742y.InterfaceC20317l;
import p742y.InterfaceC20321m;
import p742y.InterfaceC20336r;
import p768z.InterfaceC20931a;

/* JADX INFO: renamed from: f0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C13460f implements InterfaceC20317l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1368g0 f75394a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1368g0 f75395b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1354d0 f75396c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1362e3 f75397d;

    /* JADX INFO: renamed from: e */
    public final b f75398e;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20931a f75401h;

    /* JADX INFO: renamed from: i */
    public C20316k2 f75402i;

    /* JADX INFO: renamed from: k */
    public final InterfaceC1439y f75404k;

    /* JADX INFO: renamed from: o */
    public AbstractC20312j2 f75408o;

    /* JADX INFO: renamed from: p */
    public C16627f f75409p;

    /* JADX INFO: renamed from: q */
    public final C1386k2 f75410q;

    /* JADX INFO: renamed from: r */
    public final C1390l2 f75411r;

    /* JADX INFO: renamed from: s */
    public final C1390l2 f75412s;

    /* JADX INFO: renamed from: t */
    public final C20299g1 f75413t;

    /* JADX INFO: renamed from: u */
    public final C20299g1 f75414u;

    /* JADX INFO: renamed from: f */
    public final List<AbstractC20312j2> f75399f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final List<AbstractC20312j2> f75400g = new ArrayList();

    /* JADX INFO: renamed from: j */
    public List<AbstractC20324n> f75403j = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: l */
    public final Object f75405l = new Object();

    /* JADX INFO: renamed from: m */
    public boolean f75406m = true;

    /* JADX INFO: renamed from: n */
    public InterfaceC1420t0 f75407n = null;

    /* JADX INFO: renamed from: f0.f$a */
    public static final class a extends Exception {
        public a(Throwable th2) {
            super(th2);
        }
    }

    /* JADX INFO: renamed from: f0.f$b */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public static b m72060a(String str, AbstractC1369g1 abstractC1369g1) {
            return new C13455a(str, abstractC1369g1);
        }

        /* JADX INFO: renamed from: b */
        public abstract AbstractC1369g1 mo72008b();

        /* JADX INFO: renamed from: c */
        public abstract String mo72009c();
    }

    /* JADX INFO: renamed from: f0.f$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public InterfaceC1357d3<?> f75415a;

        /* JADX INFO: renamed from: b */
        public InterfaceC1357d3<?> f75416b;

        public c(InterfaceC1357d3<?> interfaceC1357d3, InterfaceC1357d3<?> interfaceC1357d4) {
            this.f75415a = interfaceC1357d3;
            this.f75416b = interfaceC1357d4;
        }
    }

    public C13460f(InterfaceC1368g0 interfaceC1368g0, InterfaceC1368g0 interfaceC1368g1, C1390l2 c1390l2, C1390l2 c1390l3, C20299g1 c20299g1, C20299g1 c20299g2, InterfaceC20931a interfaceC20931a, InterfaceC1354d0 interfaceC1354d0, InterfaceC1362e3 interfaceC1362e3) {
        this.f75394a = interfaceC1368g0;
        this.f75395b = interfaceC1368g1;
        this.f75413t = c20299g1;
        this.f75414u = c20299g2;
        this.f75401h = interfaceC20931a;
        this.f75396c = interfaceC1354d0;
        this.f75397d = interfaceC1362e3;
        InterfaceC1439y interfaceC1439yM7401l = c1390l2.m7401l();
        this.f75404k = interfaceC1439yM7401l;
        this.f75410q = new C1386k2(interfaceC1368g0.mo7293e(), interfaceC1439yM7401l.m7626o(null));
        this.f75411r = c1390l2;
        this.f75412s = c1390l3;
        this.f75398e = m72015B(c1390l2, c1390l3);
    }

    /* JADX INFO: renamed from: B */
    public static b m72015B(C1390l2 c1390l2, C1390l2 c1390l3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c1390l2.mo7276b());
        sb2.append(c1390l3 == null ? "" : c1390l3.mo7276b());
        return b.m72060a(sb2.toString(), c1390l2.m7401l().mo7185S());
    }

    /* JADX INFO: renamed from: C */
    public static InterfaceC1357d3<?> m72016C(InterfaceC1362e3 interfaceC1362e3, C16627f c16627f) {
        InterfaceC1357d3<?> interfaceC1357d3Mo3020k = new C20332p1.a().m95958c().mo3020k(false, interfaceC1362e3);
        if (interfaceC1357d3Mo3020k == null) {
            return null;
        }
        C1425u1 c1425u1M7594c0 = C1425u1.m7594c0(interfaceC1357d3Mo3020k);
        c1425u1M7594c0.m7595d0(InterfaceC13467m.f75434G);
        return c16627f.mo3035z(c1425u1M7594c0).mo3050b();
    }

    /* JADX INFO: renamed from: E */
    private int m72017E() {
        synchronized (this.f75405l) {
            try {
                return this.f75401h.mo94014b() == 2 ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public static Map<AbstractC20312j2, c> m72018F(Collection<AbstractC20312j2> collection, InterfaceC1362e3 interfaceC1362e3, InterfaceC1362e3 interfaceC1362e4) {
        HashMap map = new HashMap();
        for (AbstractC20312j2 abstractC20312j2 : collection) {
            map.put(abstractC20312j2, new c(C16627f.m83358r0(abstractC20312j2) ? m72016C(interfaceC1362e3, (C16627f) abstractC20312j2) : abstractC20312j2.mo3020k(false, interfaceC1362e3), abstractC20312j2.mo3020k(true, interfaceC1362e4)));
        }
        return map;
    }

    /* JADX INFO: renamed from: L */
    public static boolean m72019L(AbstractC1418s2 abstractC1418s2, C1398n2 c1398n2) {
        InterfaceC1420t0 interfaceC1420t0Mo7357d = abstractC1418s2.mo7357d();
        InterfaceC1420t0 interfaceC1420t0M7436f = c1398n2.m7436f();
        if (interfaceC1420t0Mo7357d.mo7347a().size() != c1398n2.m7436f().mo7347a().size()) {
            return true;
        }
        for (InterfaceC1420t0.a<?> aVar : interfaceC1420t0Mo7357d.mo7347a()) {
            if (!interfaceC1420t0M7436f.mo7350e(aVar) || !Objects.equals(interfaceC1420t0M7436f.mo7351f(aVar), interfaceC1420t0Mo7357d.mo7351f(aVar))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m72020M(Collection<AbstractC20312j2> collection) {
        Iterator<AbstractC20312j2> it = collection.iterator();
        while (it.hasNext()) {
            if (m72026T(it.next().m95860j().m7370F())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: N */
    public static boolean m72021N(Collection<AbstractC20312j2> collection) {
        for (AbstractC20312j2 abstractC20312j2 : collection) {
            if (m72025S(abstractC20312j2)) {
                InterfaceC1357d3<?> interfaceC1357d3M95860j = abstractC20312j2.m95860j();
                InterfaceC1420t0.a<?> aVar = C1377i1.f6353N;
                if (interfaceC1357d3M95860j.mo7350e(aVar) && ((Integer) C18595i.m90007g((Integer) interfaceC1357d3M95860j.mo7351f(aVar))).intValue() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: O */
    public static boolean m72022O(Collection<AbstractC20312j2> collection) {
        Iterator<AbstractC20312j2> it = collection.iterator();
        while (it.hasNext()) {
            if (m72029W(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m72023Q(Collection<AbstractC20312j2> collection) {
        boolean z10 = false;
        boolean z11 = false;
        for (AbstractC20312j2 abstractC20312j2 : collection) {
            if (m72027U(abstractC20312j2) || C16627f.m83358r0(abstractC20312j2)) {
                z10 = true;
            } else if (m72025S(abstractC20312j2)) {
                z11 = true;
            }
        }
        return z10 && !z11;
    }

    /* JADX INFO: renamed from: R */
    public static boolean m72024R(Collection<AbstractC20312j2> collection) {
        boolean z10 = false;
        boolean z11 = false;
        for (AbstractC20312j2 abstractC20312j2 : collection) {
            if (m72027U(abstractC20312j2) || C16627f.m83358r0(abstractC20312j2)) {
                z11 = true;
            } else if (m72025S(abstractC20312j2)) {
                z10 = true;
            }
        }
        return z10 && !z11;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m72025S(AbstractC20312j2 abstractC20312j2) {
        return abstractC20312j2 instanceof ImageCapture;
    }

    /* JADX INFO: renamed from: T */
    public static boolean m72026T(C20286d0 c20286d0) {
        return (c20286d0.m95755a() == 10) || (c20286d0.m95756b() != 1 && c20286d0.m95756b() != 0);
    }

    /* JADX INFO: renamed from: U */
    public static boolean m72027U(AbstractC20312j2 abstractC20312j2) {
        return abstractC20312j2 instanceof C20332p1;
    }

    /* JADX INFO: renamed from: V */
    public static boolean m72028V(Collection<AbstractC20312j2> collection) {
        int[] iArr = {1, 2, 4};
        HashSet hashSet = new HashSet();
        for (AbstractC20312j2 abstractC20312j2 : collection) {
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = iArr[i10];
                if (abstractC20312j2.m95836B(i11)) {
                    if (hashSet.contains(Integer.valueOf(i11))) {
                        return false;
                    }
                    hashSet.add(Integer.valueOf(i11));
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: W */
    public static boolean m72029W(AbstractC20312j2 abstractC20312j2) {
        if (abstractC20312j2 != null) {
            if (abstractC20312j2.m95860j().mo7350e(InterfaceC1357d3.f6276B)) {
                return abstractC20312j2.m95860j().mo7255O() == InterfaceC1362e3.b.VIDEO_CAPTURE;
            }
            Log.e("CameraUseCaseAdapter", abstractC20312j2 + " UseCase does not have capture type.");
        }
        return false;
    }

    /* JADX INFO: renamed from: a0 */
    public static List<AbstractC20324n> m72030a0(List<AbstractC20324n> list, Collection<AbstractC20312j2> collection) {
        ArrayList arrayList = new ArrayList(list);
        for (AbstractC20312j2 abstractC20312j2 : collection) {
            abstractC20312j2.m95844R(null);
            for (AbstractC20324n abstractC20324n : list) {
                if (abstractC20312j2.m95836B(abstractC20324n.m95918g())) {
                    C18595i.m90010j(abstractC20312j2.m95861l() == null, abstractC20312j2 + " already has effect" + abstractC20312j2.m95861l());
                    abstractC20312j2.m95844R(abstractC20324n);
                    arrayList.remove(abstractC20324n);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m72031c(C20308i2 c20308i2) {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(c20308i2.m95813o().getWidth(), c20308i2.m95813o().getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        c20308i2.m95817s(surface, C12936a.m69824a(), new InterfaceC18587a() { // from class: f0.e
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                C13460f.m72033d(surface, surfaceTexture, (C20308i2.g) obj);
            }
        });
    }

    /* JADX INFO: renamed from: c0 */
    public static void m72032c0(List<AbstractC20324n> list, Collection<AbstractC20312j2> collection, Collection<AbstractC20312j2> collection2) {
        List<AbstractC20324n> listM72030a0 = m72030a0(list, collection);
        ArrayList arrayList = new ArrayList(collection2);
        arrayList.removeAll(collection);
        List<AbstractC20324n> listM72030a1 = m72030a0(listM72030a0, arrayList);
        if (listM72030a1.size() > 0) {
            C20303h1.m95795l("CameraUseCaseAdapter", "Unused effects: " + listM72030a1);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m72033d(Surface surface, SurfaceTexture surfaceTexture, C20308i2.g gVar) {
        surface.release();
        surfaceTexture.release();
    }

    /* JADX INFO: renamed from: s */
    public static Collection<AbstractC20312j2> m72034s(Collection<AbstractC20312j2> collection, AbstractC20312j2 abstractC20312j2, C16627f c16627f) {
        ArrayList arrayList = new ArrayList(collection);
        if (abstractC20312j2 != null) {
            arrayList.add(abstractC20312j2);
        }
        if (c16627f != null) {
            arrayList.add(c16627f);
            arrayList.removeAll(c16627f.m83365i0());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: u */
    public static Matrix m72035u(Rect rect, Size size) {
        C18595i.m90002b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    /* JADX INFO: renamed from: A */
    public void m72036A() {
        synchronized (this.f75405l) {
            try {
                if (this.f75406m) {
                    this.f75394a.mo7298j(new ArrayList(this.f75400g));
                    InterfaceC1368g0 interfaceC1368g0 = this.f75395b;
                    if (interfaceC1368g0 != null) {
                        interfaceC1368g0.mo7298j(new ArrayList(this.f75400g));
                    }
                    m72053r();
                    this.f75406m = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public b m72037D() {
        return this.f75398e;
    }

    /* JADX INFO: renamed from: G */
    public InterfaceC20336r m72038G() {
        return this.f75412s;
    }

    /* JADX INFO: renamed from: H */
    public final int m72039H(boolean z10) {
        int iM95918g;
        synchronized (this.f75405l) {
            try {
                Iterator<AbstractC20324n> it = this.f75403j.iterator();
                AbstractC20324n abstractC20324n = null;
                while (true) {
                    iM95918g = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    AbstractC20324n next = it.next();
                    if (C15174z0.m78322b(next.m95918g()) > 1) {
                        C18595i.m90010j(abstractC20324n == null, "Can only have one sharing effect.");
                        abstractC20324n = next;
                    }
                }
                if (abstractC20324n != null) {
                    iM95918g = abstractC20324n.m95918g();
                }
                if (z10) {
                    iM95918g |= 3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iM95918g;
    }

    /* JADX INFO: renamed from: I */
    public final Set<AbstractC20312j2> m72040I(Collection<AbstractC20312j2> collection, boolean z10) {
        HashSet hashSet = new HashSet();
        int iM72039H = m72039H(z10);
        for (AbstractC20312j2 abstractC20312j2 : collection) {
            C18595i.m90002b(!C16627f.m83358r0(abstractC20312j2), "Only support one level of sharing for now.");
            if (abstractC20312j2.m95836B(iM72039H)) {
                hashSet.add(abstractC20312j2);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: J */
    public List<AbstractC20312j2> m72041J() {
        ArrayList arrayList;
        synchronized (this.f75405l) {
            arrayList = new ArrayList(this.f75399f);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m72042K() {
        boolean z10;
        synchronized (this.f75405l) {
            z10 = this.f75404k.m7626o(null) != null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m72043P() {
        boolean z10;
        synchronized (this.f75405l) {
            z10 = true;
            if (this.f75404k.m7627u() != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: X */
    public void m72044X(Collection<AbstractC20312j2> collection) {
        synchronized (this.f75405l) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f75399f);
            linkedHashSet.removeAll(collection);
            InterfaceC1368g0 interfaceC1368g0 = this.f75395b;
            m72048d0(linkedHashSet, interfaceC1368g0 != null, interfaceC1368g0 != null);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m72045Y() {
        synchronized (this.f75405l) {
            try {
                if (this.f75407n != null) {
                    this.f75394a.mo7293e().mo7202c(this.f75407n);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m72046Z(List<AbstractC20324n> list) {
        synchronized (this.f75405l) {
            this.f75403j = list;
        }
    }

    @Override // p742y.InterfaceC20317l
    /* JADX INFO: renamed from: a */
    public InterfaceC20321m mo7291a() {
        return this.f75410q;
    }

    @Override // p742y.InterfaceC20317l
    /* JADX INFO: renamed from: b */
    public InterfaceC20336r mo7292b() {
        return this.f75411r;
    }

    /* JADX INFO: renamed from: b0 */
    public void m72047b0(C20316k2 c20316k2) {
        synchronized (this.f75405l) {
            this.f75402i = c20316k2;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public void m72048d0(Collection<AbstractC20312j2> collection, boolean z10, boolean z11) {
        AbstractC1418s2 abstractC1418s2;
        InterfaceC1420t0 interfaceC1420t0Mo7357d;
        synchronized (this.f75405l) {
            try {
                m72056w(collection);
                if (!z10 && m72042K() && m72022O(collection)) {
                    m72048d0(collection, true, z11);
                    return;
                }
                C16627f c16627fM72059z = m72059z(collection, z10);
                AbstractC20312j2 abstractC20312j2M72054t = m72054t(collection, c16627fM72059z);
                Collection<AbstractC20312j2> collectionM72034s = m72034s(collection, abstractC20312j2M72054t, c16627fM72059z);
                ArrayList<AbstractC20312j2> arrayList = new ArrayList(collectionM72034s);
                arrayList.removeAll(this.f75400g);
                ArrayList<AbstractC20312j2> arrayList2 = new ArrayList(collectionM72034s);
                arrayList2.retainAll(this.f75400g);
                ArrayList<AbstractC20312j2> arrayList3 = new ArrayList(this.f75400g);
                arrayList3.removeAll(collectionM72034s);
                Map<AbstractC20312j2, c> mapM72018F = m72018F(arrayList, this.f75404k.m7625m(), this.f75397d);
                Map<AbstractC20312j2, AbstractC1418s2> mapM72055v = Collections.EMPTY_MAP;
                try {
                    Map<AbstractC20312j2, AbstractC1418s2> mapM72055v2 = m72055v(m72017E(), this.f75394a.mo7299k(), arrayList, arrayList2, mapM72018F);
                    if (this.f75395b != null) {
                        int iM72017E = m72017E();
                        InterfaceC1368g0 interfaceC1368g0 = this.f75395b;
                        Objects.requireNonNull(interfaceC1368g0);
                        mapM72055v = m72055v(iM72017E, interfaceC1368g0.mo7299k(), arrayList, arrayList2, mapM72018F);
                    }
                    m72049e0(mapM72055v2, collectionM72034s);
                    m72032c0(this.f75403j, collectionM72034s, collection);
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        ((AbstractC20312j2) it.next()).m95847U(this.f75394a);
                    }
                    this.f75394a.mo7298j(arrayList3);
                    if (this.f75395b != null) {
                        for (AbstractC20312j2 abstractC20312j2 : arrayList3) {
                            InterfaceC1368g0 interfaceC1368g1 = this.f75395b;
                            Objects.requireNonNull(interfaceC1368g1);
                            abstractC20312j2.m95847U(interfaceC1368g1);
                        }
                        InterfaceC1368g0 interfaceC1368g2 = this.f75395b;
                        Objects.requireNonNull(interfaceC1368g2);
                        interfaceC1368g2.mo7298j(arrayList3);
                    }
                    if (arrayList3.isEmpty()) {
                        for (AbstractC20312j2 abstractC20312j3 : arrayList2) {
                            if (mapM72055v2.containsKey(abstractC20312j3) && (interfaceC1420t0Mo7357d = (abstractC1418s2 = mapM72055v2.get(abstractC20312j3)).mo7357d()) != null && m72019L(abstractC1418s2, abstractC20312j3.m95872w())) {
                                abstractC20312j3.m95850X(interfaceC1420t0Mo7357d);
                                if (this.f75406m) {
                                    this.f75394a.mo83381l(abstractC20312j3);
                                    InterfaceC1368g0 interfaceC1368g3 = this.f75395b;
                                    if (interfaceC1368g3 != null) {
                                        Objects.requireNonNull(interfaceC1368g3);
                                        interfaceC1368g3.mo83381l(abstractC20312j3);
                                    }
                                }
                            }
                        }
                    }
                    for (AbstractC20312j2 abstractC20312j4 : arrayList) {
                        c cVar = mapM72018F.get(abstractC20312j4);
                        Objects.requireNonNull(cVar);
                        InterfaceC1368g0 interfaceC1368g4 = this.f75395b;
                        InterfaceC1368g0 interfaceC1368g5 = this.f75394a;
                        if (interfaceC1368g4 != null) {
                            Objects.requireNonNull(interfaceC1368g4);
                            abstractC20312j4.m95852b(interfaceC1368g5, interfaceC1368g4, cVar.f75415a, cVar.f75416b);
                            abstractC20312j4.m95849W((AbstractC1418s2) C18595i.m90007g(mapM72055v2.get(abstractC20312j4)), mapM72055v.get(abstractC20312j4));
                        } else {
                            abstractC20312j4.m95852b(interfaceC1368g5, null, cVar.f75415a, cVar.f75416b);
                            abstractC20312j4.m95849W((AbstractC1418s2) C18595i.m90007g(mapM72055v2.get(abstractC20312j4)), null);
                        }
                    }
                    if (this.f75406m) {
                        this.f75394a.mo7296h(arrayList);
                        InterfaceC1368g0 interfaceC1368g6 = this.f75395b;
                        if (interfaceC1368g6 != null) {
                            Objects.requireNonNull(interfaceC1368g6);
                            interfaceC1368g6.mo7296h(arrayList);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((AbstractC20312j2) it2.next()).m95842H();
                    }
                    this.f75399f.clear();
                    this.f75399f.addAll(collection);
                    this.f75400g.clear();
                    this.f75400g.addAll(collectionM72034s);
                    this.f75408o = abstractC20312j2M72054t;
                    this.f75409p = c16627fM72059z;
                } catch (IllegalArgumentException e10) {
                    if (z10 || m72042K() || this.f75401h.mo94014b() == 2) {
                        throw e10;
                    }
                    m72048d0(collection, true, z11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m72049e0(Map<AbstractC20312j2, AbstractC1418s2> map, Collection<AbstractC20312j2> collection) {
        Map<AbstractC20312j2, AbstractC1418s2> map2;
        synchronized (this.f75405l) {
            try {
                if (this.f75402i == null || collection.isEmpty()) {
                    map2 = map;
                } else {
                    map2 = map;
                    Map<AbstractC20312j2, Rect> mapM72097a = C13469o.m72097a(this.f75394a.mo7293e().mo7203d(), this.f75394a.mo7299k().mo7283d() == 0, this.f75402i.m95876a(), this.f75394a.mo7299k().mo7286j(this.f75402i.m95878c()), this.f75402i.m95879d(), this.f75402i.m95877b(), map2);
                    for (AbstractC20312j2 abstractC20312j2 : collection) {
                        abstractC20312j2.mo95846T((Rect) C18595i.m90007g(mapM72097a.get(abstractC20312j2)));
                    }
                }
                for (AbstractC20312j2 abstractC20312j3 : collection) {
                    abstractC20312j3.mo95845S(m72035u(this.f75394a.mo7293e().mo7203d(), ((AbstractC1418s2) C18595i.m90007g(map2.get(abstractC20312j3))).mo7358e()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m72050g(boolean z10) {
        this.f75394a.mo7295g(z10);
    }

    /* JADX INFO: renamed from: l */
    public void m72051l(Collection<AbstractC20312j2> collection) throws a {
        synchronized (this.f75405l) {
            try {
                this.f75394a.mo7297i(this.f75404k);
                InterfaceC1368g0 interfaceC1368g0 = this.f75395b;
                if (interfaceC1368g0 != null) {
                    interfaceC1368g0.mo7297i(this.f75404k);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f75399f);
                linkedHashSet.addAll(collection);
                try {
                    InterfaceC1368g0 interfaceC1368g1 = this.f75395b;
                    m72048d0(linkedHashSet, interfaceC1368g1 != null, interfaceC1368g1 != null);
                } catch (IllegalArgumentException e10) {
                    throw new a(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m72052q() {
        synchronized (this.f75405l) {
            try {
                if (!this.f75406m) {
                    if (!this.f75400g.isEmpty()) {
                        this.f75394a.mo7297i(this.f75404k);
                        InterfaceC1368g0 interfaceC1368g0 = this.f75395b;
                        if (interfaceC1368g0 != null) {
                            interfaceC1368g0.mo7297i(this.f75404k);
                        }
                    }
                    this.f75394a.mo7296h(this.f75400g);
                    InterfaceC1368g0 interfaceC1368g1 = this.f75395b;
                    if (interfaceC1368g1 != null) {
                        interfaceC1368g1.mo7296h(this.f75400g);
                    }
                    m72045Y();
                    Iterator<AbstractC20312j2> it = this.f75400g.iterator();
                    while (it.hasNext()) {
                        it.next().m95842H();
                    }
                    this.f75406m = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m72053r() {
        synchronized (this.f75405l) {
            InterfaceC1349c0 interfaceC1349c0Mo7293e = this.f75394a.mo7293e();
            this.f75407n = interfaceC1349c0Mo7293e.mo7205g();
            interfaceC1349c0Mo7293e.mo7208j();
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX INFO: renamed from: t */
    public final AbstractC20312j2 m72054t(Collection<AbstractC20312j2> collection, C16627f c16627f) {
        AbstractC20312j2 abstractC20312j2M72057x;
        synchronized (this.f75405l) {
            try {
                ArrayList arrayList = new ArrayList(collection);
                if (c16627f != null) {
                    arrayList.add(c16627f);
                    arrayList.removeAll(c16627f.m83365i0());
                }
                if (!m72043P()) {
                    abstractC20312j2M72057x = null;
                } else if (m72024R(arrayList)) {
                    abstractC20312j2M72057x = m72027U(this.f75408o) ? this.f75408o : m72058y();
                } else if (m72023Q(arrayList)) {
                    abstractC20312j2M72057x = m72025S(this.f75408o) ? this.f75408o : m72057x();
                } else {
                    abstractC20312j2M72057x = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC20312j2M72057x;
    }

    /* JADX INFO: renamed from: v */
    public final Map<AbstractC20312j2, AbstractC1418s2> m72055v(int i10, InterfaceC1364f0 interfaceC1364f0, Collection<AbstractC20312j2> collection, Collection<AbstractC20312j2> collection2, Map<AbstractC20312j2, c> map) {
        Rect rectMo7203d;
        ArrayList arrayList = new ArrayList();
        String strMo7276b = interfaceC1364f0.mo7276b();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Iterator<AbstractC20312j2> it = collection2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC20312j2 next = it.next();
            AbstractC1338a abstractC1338aM7168a = AbstractC1338a.m7168a(this.f75396c.mo7246b(i10, strMo7276b, next.m95862m(), next.m95856f()), next.m95862m(), next.m95856f(), ((AbstractC1418s2) C18595i.m90007g(next.m95855e())).mo7355b(), C16627f.m83354g0(next), next.m95855e().mo7357d(), next.m95860j().m7260x(null));
            arrayList.add(abstractC1338aM7168a);
            map3.put(abstractC1338aM7168a, next);
            map2.put(next, next.m95855e());
        }
        if (!collection.isEmpty()) {
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            try {
                rectMo7203d = this.f75394a.mo7293e().mo7203d();
            } catch (NullPointerException unused) {
                rectMo7203d = null;
            }
            C13465k c13465k = new C13465k(interfaceC1364f0, rectMo7203d != null ? C2083q.m8949m(rectMo7203d) : null);
            boolean z10 = false;
            for (AbstractC20312j2 abstractC20312j2 : collection) {
                c cVar = map.get(abstractC20312j2);
                InterfaceC1357d3<?> interfaceC1357d3M95838D = abstractC20312j2.m95838D(interfaceC1364f0, cVar.f75415a, cVar.f75416b);
                map4.put(interfaceC1357d3M95838D, abstractC20312j2);
                map5.put(interfaceC1357d3M95838D, c13465k.m72087m(interfaceC1357d3M95838D));
                if (abstractC20312j2.m95860j() instanceof C1351c2) {
                    z10 = ((C1351c2) abstractC20312j2.m95860j()).m7250C() == 2;
                }
            }
            Pair<Map<InterfaceC1357d3<?>, AbstractC1418s2>, Map<AbstractC1338a, AbstractC1418s2>> pairMo7245a = this.f75396c.mo7245a(i10, strMo7276b, arrayList, map5, z10, m72022O(collection));
            for (Map.Entry entry : map4.entrySet()) {
                map2.put((AbstractC20312j2) entry.getValue(), (AbstractC1418s2) ((Map) pairMo7245a.first).get(entry.getKey()));
            }
            for (Map.Entry entry2 : ((Map) pairMo7245a.second).entrySet()) {
                if (map3.containsKey(entry2.getKey())) {
                    map2.put((AbstractC20312j2) map3.get(entry2.getKey()), (AbstractC1418s2) entry2.getValue());
                }
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: w */
    public final void m72056w(Collection<AbstractC20312j2> collection) throws IllegalArgumentException {
        if (m72042K()) {
            if (m72020M(collection)) {
                C16412h0.m82600a("Extensions are only supported for use with standard dynamic range.");
                return;
            } else if (m72021N(collection)) {
                C16412h0.m82600a("Extensions are not supported for use with Ultra HDR image capture.");
                return;
            }
        }
        synchronized (this.f75405l) {
            try {
                if (!this.f75403j.isEmpty() && m72021N(collection)) {
                    throw new IllegalArgumentException("Ultra HDR image capture does not support for use with CameraEffect.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final ImageCapture m72057x() {
        return new ImageCapture.C0656b().m3061n("ImageCapture-Extra").m3051c();
    }

    /* JADX INFO: renamed from: y */
    public final C20332p1 m72058y() {
        C20332p1 c20332p1M95958c = new C20332p1.a().m95966l("Preview-Extra").m95958c();
        c20332p1M95958c.m95954j0(new C20332p1.c() { // from class: f0.d
            @Override // p742y.C20332p1.c
            /* JADX INFO: renamed from: a */
            public final void mo3186a(C20308i2 c20308i2) {
                C13460f.m72031c(c20308i2);
            }
        });
        return c20332p1M95958c;
    }

    /* JADX INFO: renamed from: z */
    public final C16627f m72059z(Collection<AbstractC20312j2> collection, boolean z10) {
        synchronized (this.f75405l) {
            try {
                Set<AbstractC20312j2> setM72040I = m72040I(collection, z10);
                if (setM72040I.size() >= 2 || (m72042K() && m72022O(setM72040I))) {
                    C16627f c16627f = this.f75409p;
                    if (c16627f != null && c16627f.m83365i0().equals(setM72040I)) {
                        C16627f c16627f2 = this.f75409p;
                        Objects.requireNonNull(c16627f2);
                        return c16627f2;
                    }
                    if (!m72028V(setM72040I)) {
                        return null;
                    }
                    return new C16627f(this.f75394a, this.f75395b, this.f75413t, this.f75414u, setM72040I, this.f75397d);
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
