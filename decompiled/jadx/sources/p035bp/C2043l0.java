package p035bp;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C15526s;
import p020ap.EnumC1304a;
import p267cp.AbstractC12880b;
import p267cp.C12900t;
import p267cp.InterfaceC12897q;
import p290dp.C13185e0;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p739xn.C20221e0;

/* JADX INFO: renamed from: bp.l0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2043l0<T> extends AbstractC12880b<C2047n0> implements InterfaceC2058w<T>, InterfaceC2026d, InterfaceC12897q<T> {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9355f = AtomicReferenceFieldUpdater.newUpdater(C2043l0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e */
    public int f9356e;

    /* JADX INFO: renamed from: bp.l0$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.StateFlowImpl", m71961f = "StateFlow.kt", m71962l = {389, ARPMessageType.MSG_SWITCH_APP_TYPE, 406}, m71963m = "collect")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f9357h;

        /* JADX INFO: renamed from: i */
        public Object f9358i;

        /* JADX INFO: renamed from: j */
        public Object f9359j;

        /* JADX INFO: renamed from: k */
        public Object f9360k;

        /* JADX INFO: renamed from: l */
        public Object f9361l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f9362m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C2043l0<T> f9363n;

        /* JADX INFO: renamed from: o */
        public int f9364o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2043l0<T> c2043l0, InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
            this.f9363n = c2043l0;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f9362m = obj;
            this.f9364o |= Integer.MIN_VALUE;
            return this.f9363n.mo1397a(null, this);
        }
    }

    public C2043l0(Object obj) {
        this._state$volatile = obj;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ab A[Catch: all -> 0x0043, PHI: r2 r6 r7 r8 r11
      0x00ab: PHI (r2v8 yo.b2) = (r2v6 yo.b2), (r2v7 yo.b2), (r2v7 yo.b2), (r2v13 yo.b2) binds: [B:35:0x009c, B:51:0x00df, B:53:0x00f1, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r6v7 ??) = (r6v14 ??), (r6v15 ??), (r6v16 ??), (r6v17 ??) binds: [B:35:0x009c, B:51:0x00df, B:53:0x00f1, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r7v2 ??) = (r7v0 ??), (r7v7 ??), (r7v8 ??), (r7v9 ??) binds: [B:35:0x009c, B:51:0x00df, B:53:0x00f1, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r8v6 bp.l0<T>) = (r8v4 bp.l0<T>), (r8v5 bp.l0<T>), (r8v5 bp.l0<T>), (r8v12 bp.l0<T>) binds: [B:35:0x009c, B:51:0x00df, B:53:0x00f1, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r11v7 java.lang.Object) = (r11v5 java.lang.Object), (r11v6 java.lang.Object), (r11v6 java.lang.Object), (r11v20 java.lang.Object) binds: [B:35:0x009c, B:51:0x00df, B:53:0x00f1, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00b5, B:40:0x00ba, B:50:0x00db, B:52:0x00e1, B:42:0x00c0, B:46:0x00c7, B:21:0x005f, B:24:0x0072, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00b5, B:40:0x00ba, B:50:0x00db, B:52:0x00e1, B:42:0x00c0, B:46:0x00c7, B:21:0x005f, B:24:0x0072, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00b5, B:40:0x00ba, B:50:0x00db, B:52:0x00e1, B:42:0x00c0, B:46:0x00c7, B:21:0x005f, B:24:0x0072, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00b5, B:40:0x00ba, B:50:0x00db, B:52:0x00e1, B:42:0x00c0, B:46:0x00c7, B:21:0x005f, B:24:0x0072, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00da  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e1 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00b5, B:40:0x00ba, B:50:0x00db, B:52:0x00e1, B:42:0x00c0, B:46:0x00c7, B:21:0x005f, B:24:0x0072, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [cp.d] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6, types: [bp.n0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [bp.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00df -> B:36:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f1 -> B:36:0x00ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p035bp.InterfaceC2021a0, p035bp.InterfaceC2026d
    /* JADX INFO: renamed from: a */
    public java.lang.Object mo1397a(p035bp.InterfaceC2028e<? super T> r11, bo.InterfaceC2014e<?> r12) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p035bp.C2043l0.mo1397a(bp.e, bo.e):java.lang.Object");
    }

    @Override // p035bp.InterfaceC2057v
    /* JADX INFO: renamed from: b */
    public boolean mo8667b(T t10) {
        setValue(t10);
        return true;
    }

    @Override // p267cp.InterfaceC12897q
    /* JADX INFO: renamed from: c */
    public InterfaceC2026d<T> mo8668c(InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        return C2045m0.m8762d(this, interfaceC2018i, i10, enumC1304a);
    }

    @Override // p035bp.InterfaceC2058w
    /* JADX INFO: renamed from: e */
    public boolean mo8749e(T t10, T t11) {
        if (t10 == null) {
            t10 = (T) C12900t.f73137a;
        }
        if (t11 == null) {
            t11 = (T) C12900t.f73137a;
        }
        return m8752r(t10, t11);
    }

    @Override // p035bp.InterfaceC2057v, p035bp.InterfaceC2028e
    public Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        setValue(t10);
        return C20221e0.f100007a;
    }

    @Override // p035bp.InterfaceC2057v
    /* JADX INFO: renamed from: f */
    public void mo8669f() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // p035bp.InterfaceC2058w, p035bp.InterfaceC2041k0
    public T getValue() {
        C13185e0 c13185e0 = C12900t.f73137a;
        T t10 = (T) f9355f.get(this);
        if (t10 == c13185e0) {
            return null;
        }
        return t10;
    }

    @Override // p267cp.AbstractC12880b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C2047n0 mo8670j() {
        return new C2047n0();
    }

    @Override // p267cp.AbstractC12880b
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public C2047n0[] mo8671k(int i10) {
        return new C2047n0[i10];
    }

    /* JADX INFO: renamed from: r */
    public final boolean m8752r(Object obj, Object obj2) {
        int i10;
        C2047n0[] c2047n0ArrM69713n;
        synchronized (this) {
            Object obj3 = f9355f.get(this);
            if (obj != null && !C15526s.m79938b(obj3, obj)) {
                return false;
            }
            if (C15526s.m79938b(obj3, obj2)) {
                return true;
            }
            f9355f.set(this, obj2);
            int i11 = this.f9356e;
            if ((i11 & 1) != 0) {
                this.f9356e = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.f9356e = i12;
            C2047n0[] c2047n0ArrM69713n2 = m69713n();
            C20221e0 c20221e0 = C20221e0.f100007a;
            while (true) {
                C2047n0[] c2047n0Arr = c2047n0ArrM69713n2;
                if (c2047n0Arr != null) {
                    for (C2047n0 c2047n0 : c2047n0Arr) {
                        if (c2047n0 != null) {
                            c2047n0.m8768g();
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.f9356e;
                    if (i10 == i12) {
                        this.f9356e = i12 + 1;
                        return true;
                    }
                    c2047n0ArrM69713n = m69713n();
                    C20221e0 c20221e1 = C20221e0.f100007a;
                }
                c2047n0ArrM69713n2 = c2047n0ArrM69713n;
                i12 = i10;
            }
        }
    }

    @Override // p035bp.InterfaceC2058w
    public void setValue(T t10) {
        if (t10 == null) {
            t10 = (T) C12900t.f73137a;
        }
        m8752r(null, t10);
    }
}
