package androidx.room;

import android.database.SQLException;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.mapapi.http.wrapper.HttpManager;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.internal.http.StatusLine;
import p035bp.C2030f;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p323f5.C13572a;
import p406j5.C14758b;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p465lo.C15829a;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p739xn.C20221e0;
import p739xn.C20224g;
import p739xn.C20232n;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20796n;
import p765yn.C20797n0;
import p765yn.C20799o0;
import p766yo.C20852i;
import p766yo.C20873m0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: androidx.room.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1235z0 {

    /* JADX INFO: renamed from: l */
    public static final a f5712l = new a(null);

    /* JADX INFO: renamed from: m */
    public static final String[] f5713m = {"INSERT", "UPDATE", HttpManager.HTTP_DELETE};

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f5714a;

    /* JADX INFO: renamed from: b */
    public final Map<String, String> f5715b;

    /* JADX INFO: renamed from: c */
    public final Map<String, Set<String>> f5716c;

    /* JADX INFO: renamed from: d */
    public final boolean f5717d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC16567l<Set<Integer>, C20221e0> f5718e;

    /* JADX INFO: renamed from: f */
    public final Map<String, Integer> f5719f;

    /* JADX INFO: renamed from: g */
    public final String[] f5720g;

    /* JADX INFO: renamed from: h */
    public final C1218r f5721h;

    /* JADX INFO: renamed from: i */
    public final C1220s f5722i;

    /* JADX INFO: renamed from: j */
    public final AtomicBoolean f5723j;

    /* JADX INFO: renamed from: k */
    public InterfaceC16556a<Boolean> f5724k;

    /* JADX INFO: renamed from: androidx.room.z0$b */
    @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker", m71961f = "InvalidationTracker.kt", m71962l = {445, 453}, m71963m = "checkInvalidatedTables")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f5725h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f5726i;

        /* JADX INFO: renamed from: k */
        public int f5728k;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f5726i = obj;
            this.f5728k |= Integer.MIN_VALUE;
            return C1235z0.this.m6636j(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.room.z0$c */
    @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", m71961f = "InvalidationTracker.kt", m71962l = {239, 239, 243}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC2028e<? super Set<? extends String>>, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f5729h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f5730i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int[] f5732k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f5733l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String[] f5734m;

        /* JADX INFO: renamed from: androidx.room.z0$c$a */
        @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1", m71961f = "InvalidationTracker.kt", m71962l = {239}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f5735h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C1235z0 f5736i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1235z0 c1235z0, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f5736i = c1235z0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f5736i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f5735h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C1235z0 c1235z0 = this.f5736i;
                    this.f5735h = 1;
                    if (c1235z0.m6648v(this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: androidx.room.z0$c$b */
        public static final class b<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C15510j0<int[]> f5737a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ boolean f5738b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC2028e<Set<String>> f5739c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ String[] f5740d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int[] f5741e;

            /* JADX INFO: renamed from: androidx.room.z0$c$b$a */
            @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2", m71961f = "InvalidationTracker.kt", m71962l = {247, 256}, m71963m = "emit")
            public static final class a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public Object f5742h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f5743i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ b<T> f5744j;

                /* JADX INFO: renamed from: k */
                public int f5745k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(b<? super T> bVar, InterfaceC2014e<? super a> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f5744j = bVar;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f5743i = obj;
                    this.f5745k |= Integer.MIN_VALUE;
                    return this.f5744j.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b(C15510j0<int[]> c15510j0, boolean z10, InterfaceC2028e<? super Set<String>> interfaceC2028e, String[] strArr, int[] iArr) {
                this.f5737a = c15510j0;
                this.f5738b = z10;
                this.f5739c = interfaceC2028e;
                this.f5740d = strArr;
                this.f5741e = iArr;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x009a, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x009c, code lost:
            
                return r1;
             */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(int[] iArr, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                a aVar;
                Object obj;
                if (interfaceC2014e instanceof a) {
                    aVar = (a) interfaceC2014e;
                    int i10 = aVar.f5745k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aVar.f5745k = i10 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(this, interfaceC2014e);
                    }
                } else {
                    aVar = new a(this, interfaceC2014e);
                }
                Object obj2 = aVar.f5743i;
                Object objM10689f = C2524c.m10689f();
                int i11 = aVar.f5745k;
                if (i11 == 0) {
                    C20234p.m95621b(obj2);
                    C15510j0<int[]> c15510j0 = this.f5737a;
                    if (c15510j0.f83335a == null) {
                        obj = iArr;
                        if (this.f5738b) {
                            InterfaceC2028e<Set<String>> interfaceC2028e = this.f5739c;
                            Set<String> setM97698n0 = C20796n.m97698n0(this.f5740d);
                            aVar.f5742h = iArr;
                            aVar.f5745k = 1;
                            obj = iArr;
                        }
                    } else {
                        String[] strArr = this.f5740d;
                        int[] iArr2 = this.f5741e;
                        ArrayList arrayList = new ArrayList();
                        int length = strArr.length;
                        int i12 = 0;
                        int i13 = 0;
                        while (i12 < length) {
                            String str = strArr[i12];
                            int i14 = i13 + 1;
                            int[] iArr3 = c15510j0.f83335a;
                            if (iArr3 == null) {
                                C18248r0.m88772a("Required value was null.");
                                return null;
                            }
                            int i15 = iArr2[i13];
                            if (iArr3[i15] != iArr[i15]) {
                                arrayList.add(str);
                            }
                            i12++;
                            i13 = i14;
                        }
                        obj = iArr;
                        if (!arrayList.isEmpty()) {
                            InterfaceC2028e<Set<String>> interfaceC2028e2 = this.f5739c;
                            Set<String> setM97519H0 = C20771a0.m97519H0(arrayList);
                            aVar.f5742h = iArr;
                            aVar.f5745k = 2;
                            obj = iArr;
                        }
                    }
                } else {
                    if (i11 != 1 && i11 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object obj3 = (T) ((int[]) aVar.f5742h);
                    C20234p.m95621b(obj2);
                    obj = obj3;
                }
                this.f5737a.f83335a = (T) obj;
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int[] iArr, boolean z10, String[] strArr, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f5732k = iArr;
            this.f5733l = z10;
            this.f5734m = strArr;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            c cVar = C1235z0.this.new c(this.f5732k, this.f5733l, this.f5734m, interfaceC2014e);
            cVar.f5730i = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
        
            if (p766yo.C20842g.m97842g((bo.InterfaceC2018i) r12, r5, r11) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
        
            if (r12.m6603a(r4, r11) == r0) goto L28;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2028e interfaceC2028e;
            InterfaceC2028e interfaceC2028e2;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f5729h;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        interfaceC2028e2 = (InterfaceC2028e) this.f5730i;
                        C20234p.m95621b(obj);
                    } else if (i10 == 2) {
                        interfaceC2028e2 = (InterfaceC2028e) this.f5730i;
                        C20234p.m95621b(obj);
                        interfaceC2028e = interfaceC2028e2;
                        C15510j0 c15510j0 = new C15510j0();
                        C1220s c1220s = C1235z0.this.f5722i;
                        b bVar = new b(c15510j0, this.f5733l, interfaceC2028e, this.f5734m, this.f5732k);
                        this.f5730i = null;
                        this.f5729h = 3;
                    } else {
                        if (i10 != 3) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    throw new C20224g();
                }
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e3 = (InterfaceC2028e) this.f5730i;
                if (C1235z0.this.f5721h.m6599i(this.f5732k)) {
                    AbstractC1189c0 abstractC1189c0 = C1235z0.this.f5714a;
                    this.f5730i = interfaceC2028e3;
                    this.f5729h = 1;
                    Object objM76507c = C14758b.m76507c(abstractC1189c0, false, this);
                    if (objM76507c != objM10689f) {
                        interfaceC2028e2 = interfaceC2028e3;
                        obj = objM76507c;
                    }
                } else {
                    interfaceC2028e = interfaceC2028e3;
                    C15510j0 c15510j1 = new C15510j0();
                    C1220s c1220s2 = C1235z0.this.f5722i;
                    b bVar2 = new b(c15510j1, this.f5733l, interfaceC2028e, this.f5734m, this.f5732k);
                    this.f5730i = null;
                    this.f5729h = 3;
                }
                return objM10689f;
                a aVar = new a(C1235z0.this, null);
                this.f5730i = interfaceC2028e2;
                this.f5729h = 2;
            } catch (Throwable th2) {
                C1235z0.this.f5721h.m6600j(this.f5732k);
                throw th2;
            }
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super Set<String>> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC2028e, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: androidx.room.z0$d */
    @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker", m71961f = "InvalidationTracker.kt", m71962l = {417}, m71963m = "notifyInvalidation")
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f5746h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f5747i;

        /* JADX INFO: renamed from: k */
        public int f5749k;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f5747i = obj;
            this.f5749k |= Integer.MIN_VALUE;
            return C1235z0.this.m6639m(this);
        }
    }

    /* JADX INFO: renamed from: androidx.room.z0$e */
    @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", m71961f = "InvalidationTracker.kt", m71962l = {418, 425}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC1225u0, InterfaceC2014e<? super Set<? extends Integer>>, Object> {

        /* JADX INFO: renamed from: h */
        public int f5750h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f5751i;

        /* JADX INFO: renamed from: androidx.room.z0$e$a */
        @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1", m71961f = "InvalidationTracker.kt", m71962l = {426}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC1223t0<Set<? extends Integer>>, InterfaceC2014e<? super Set<? extends Integer>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f5753h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f5754i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C1235z0 f5755j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1235z0 c1235z0, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f5755j = c1235z0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f5755j, interfaceC2014e);
                aVar.f5754i = obj;
                return aVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f5753h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC1223t0 interfaceC1223t0 = (InterfaceC1223t0) this.f5754i;
                C1235z0 c1235z0 = this.f5755j;
                this.f5753h = 1;
                Object objM6636j = c1235z0.m6636j(interfaceC1223t0, this);
                return objM6636j == objM10689f ? objM10689f : objM6636j;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC1223t0<Set<Integer>> interfaceC1223t0, InterfaceC2014e<? super Set<Integer>> interfaceC2014e) {
                return ((a) create(interfaceC1223t0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            e eVar = C1235z0.this.new e(interfaceC2014e);
            eVar.f5751i = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
        
            if (r7 == r0) goto L20;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC1225u0 interfaceC1225u0;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f5750h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    interfaceC1225u0 = (InterfaceC1225u0) this.f5751i;
                    this.f5751i = interfaceC1225u0;
                    this.f5750h = 1;
                    obj = interfaceC1225u0.mo6612a(this);
                    if (obj != objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    interfaceC1225u0 = (InterfaceC1225u0) this.f5751i;
                    C20234p.m95621b(obj);
                } else {
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return (Set) obj;
                if (((Boolean) obj).booleanValue()) {
                    return C20799o0.m97709d();
                }
                InterfaceC1225u0.a aVar = InterfaceC1225u0.a.IMMEDIATE;
                a aVar2 = new a(C1235z0.this, null);
                this.f5751i = null;
                this.f5750h = 2;
                obj = interfaceC1225u0.mo6613b(aVar, aVar2, this);
            } catch (SQLException unused) {
                return C20799o0.m97709d();
            }
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1225u0 interfaceC1225u0, InterfaceC2014e<? super Set<Integer>> interfaceC2014e) {
            return ((e) create(interfaceC1225u0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: androidx.room.z0$f */
    @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker$refreshInvalidationAsync$3", m71961f = "InvalidationTracker.kt", m71962l = {394}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f5756h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16556a<C20221e0> f5758j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f5758j = interfaceC16556a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C1235z0.this.new f(this.f5758j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f5756h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C1235z0 c1235z0 = C1235z0.this;
                    this.f5756h = 1;
                    obj = c1235z0.m6639m(this);
                    if (obj == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f5758j.invoke();
                return C20221e0.f100007a;
            } catch (Throwable th2) {
                this.f5758j.invoke();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.z0$g */
    @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker", m71961f = "InvalidationTracker.kt", m71962l = {328, 333}, m71963m = "startTrackingTable")
    public static final class g extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f5759h;

        /* JADX INFO: renamed from: i */
        public Object f5760i;

        /* JADX INFO: renamed from: j */
        public Object f5761j;

        /* JADX INFO: renamed from: k */
        public int f5762k;

        /* JADX INFO: renamed from: l */
        public int f5763l;

        /* JADX INFO: renamed from: m */
        public int f5764m;

        /* JADX INFO: renamed from: n */
        public /* synthetic */ Object f5765n;

        /* JADX INFO: renamed from: p */
        public int f5767p;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f5765n = obj;
            this.f5767p |= Integer.MIN_VALUE;
            return C1235z0.this.m6646t(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: androidx.room.z0$h */
    @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker", m71961f = "InvalidationTracker.kt", m71962l = {347}, m71963m = "stopTrackingTable")
    public static final class h extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f5768h;

        /* JADX INFO: renamed from: i */
        public Object f5769i;

        /* JADX INFO: renamed from: j */
        public Object f5770j;

        /* JADX INFO: renamed from: k */
        public int f5771k;

        /* JADX INFO: renamed from: l */
        public int f5772l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f5773m;

        /* JADX INFO: renamed from: o */
        public int f5775o;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f5773m = obj;
            this.f5775o |= Integer.MIN_VALUE;
            return C1235z0.this.m6647u(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: androidx.room.z0$i */
    @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker", m71961f = "InvalidationTracker.kt", m71962l = {ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA}, m71963m = "syncTriggers$room_runtime")
    public static final class i extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f5776h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f5777i;

        /* JADX INFO: renamed from: k */
        public int f5779k;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f5777i = obj;
            this.f5779k |= Integer.MIN_VALUE;
            return C1235z0.this.m6648v(this);
        }
    }

    /* JADX INFO: renamed from: androidx.room.z0$j */
    @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", m71961f = "InvalidationTracker.kt", m71962l = {StatusLine.HTTP_TEMP_REDIRECT, 314}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC1225u0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f5780h;

        /* JADX INFO: renamed from: i */
        public int f5781i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f5782j;

        /* JADX INFO: renamed from: androidx.room.z0$j$a */
        @InterfaceC13435f(m71960c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1", m71961f = "InvalidationTracker.kt", m71962l = {318, 319}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC1223t0<C20221e0>, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f5784h;

            /* JADX INFO: renamed from: i */
            public Object f5785i;

            /* JADX INFO: renamed from: j */
            public Object f5786j;

            /* JADX INFO: renamed from: k */
            public int f5787k;

            /* JADX INFO: renamed from: l */
            public int f5788l;

            /* JADX INFO: renamed from: m */
            public int f5789m;

            /* JADX INFO: renamed from: n */
            public int f5790n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ C1218r.a[] f5791o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ C1235z0 f5792p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ InterfaceC1225u0 f5793q;

            /* JADX INFO: renamed from: androidx.room.z0$j$a$a, reason: collision with other inner class name */
            public static final /* synthetic */ class C21431a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f5794a;

                static {
                    int[] iArr = new int[C1218r.a.values().length];
                    try {
                        iArr[C1218r.a.NO_OP.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[C1218r.a.ADD.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[C1218r.a.REMOVE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f5794a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1218r.a[] aVarArr, C1235z0 c1235z0, InterfaceC1225u0 interfaceC1225u0, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f5791o = aVarArr;
                this.f5792p = c1235z0;
                this.f5793q = interfaceC1225u0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f5791o, this.f5792p, this.f5793q, interfaceC2014e);
            }

            /* JADX WARN: Code duplicated, block: B:12:0x003d  */
            /* JADX WARN: Code duplicated, block: B:26:0x0083  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0083 -> B:27:0x0084). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // p314eo.AbstractC13430a
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = co.C2524c.m10689f()
                    int r1 = r11.f5790n
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L2b
                    if (r1 == r3) goto Le
                    if (r1 != r2) goto L24
                Le:
                    int r1 = r11.f5789m
                    int r4 = r11.f5788l
                    int r5 = r11.f5787k
                    java.lang.Object r6 = r11.f5786j
                    androidx.room.u0 r6 = (androidx.room.InterfaceC1225u0) r6
                    java.lang.Object r7 = r11.f5785i
                    androidx.room.z0 r7 = (androidx.room.C1235z0) r7
                    java.lang.Object r8 = r11.f5784h
                    androidx.room.r$a[] r8 = (androidx.room.C1218r.a[]) r8
                    p739xn.C20234p.m95621b(r12)
                    goto L67
                L24:
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    p614rp.C18248r0.m88772a(r12)
                L29:
                    r12 = 0
                    return r12
                L2b:
                    p739xn.C20234p.m95621b(r12)
                    androidx.room.r$a[] r12 = r11.f5791o
                    androidx.room.z0 r1 = r11.f5792p
                    androidx.room.u0 r4 = r11.f5793q
                    int r5 = r12.length
                    r6 = 0
                    r8 = r12
                    r7 = r1
                    r12 = r4
                    r1 = r5
                    r4 = r6
                L3b:
                    if (r4 >= r1) goto L86
                    r5 = r8[r4]
                    int r9 = r6 + 1
                    int[] r10 = androidx.room.C1235z0.j.a.C21431a.f5794a
                    int r5 = r5.ordinal()
                    r5 = r10[r5]
                    if (r5 == r3) goto L83
                    if (r5 == r2) goto L6e
                    r10 = 3
                    if (r5 != r10) goto L6a
                    r11.f5784h = r8
                    r11.f5785i = r7
                    r11.f5786j = r12
                    r11.f5787k = r9
                    r11.f5788l = r4
                    r11.f5789m = r1
                    r11.f5790n = r2
                    java.lang.Object r5 = androidx.room.C1235z0.m6635i(r7, r12, r6, r11)
                    if (r5 != r0) goto L65
                    goto L82
                L65:
                    r6 = r12
                    r5 = r9
                L67:
                    r12 = r6
                    r6 = r5
                    goto L84
                L6a:
                    p508o6.C16666h.m83504a()
                    goto L29
                L6e:
                    r11.f5784h = r8
                    r11.f5785i = r7
                    r11.f5786j = r12
                    r11.f5787k = r9
                    r11.f5788l = r4
                    r11.f5789m = r1
                    r11.f5790n = r3
                    java.lang.Object r5 = androidx.room.C1235z0.m6634h(r7, r12, r6, r11)
                    if (r5 != r0) goto L65
                L82:
                    return r0
                L83:
                    r6 = r9
                L84:
                    int r4 = r4 + r3
                    goto L3b
                L86:
                    xn.e0 r12 = p739xn.C20221e0.f100007a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.C1235z0.j.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC1223t0<C20221e0> interfaceC1223t0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC1223t0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            j jVar = C1235z0.this.new j(interfaceC2014e);
            jVar.f5782j = obj;
            return jVar;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0071  */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC1225u0 interfaceC1225u0;
            Object objMo6612a;
            C1218r c1218r;
            ReentrantLock reentrantLock;
            C1218r.a[] aVarArr;
            C1218r.a aVar;
            C1218r c1218r2;
            ReentrantLock reentrantLock2;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f5781i;
            boolean z10 = true;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                interfaceC1225u0 = (InterfaceC1225u0) this.f5782j;
                this.f5782j = interfaceC1225u0;
                this.f5781i = 1;
                objMo6612a = interfaceC1225u0.mo6612a(this);
                if (objMo6612a != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                reentrantLock2 = (ReentrantLock) this.f5780h;
                c1218r2 = (C1218r) this.f5782j;
                try {
                    C20234p.m95621b(obj);
                    reentrantLock = reentrantLock2;
                    c1218r = c1218r2;
                    c1218r.f5675f = false;
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    reentrantLock.unlock();
                    return C20221e0.f100007a;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        c1218r2.f5675f = false;
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        reentrantLock = reentrantLock2;
                        reentrantLock.unlock();
                        throw th;
                    }
                }
            }
            interfaceC1225u0 = (InterfaceC1225u0) this.f5782j;
            C20234p.m95621b(obj);
            objMo6612a = obj;
            if (((Boolean) objMo6612a).booleanValue()) {
                return C20221e0.f100007a;
            }
            c1218r = C1235z0.this.f5721h;
            C1235z0 c1235z0 = C1235z0.this;
            reentrantLock = c1218r.f5674e;
            reentrantLock.lock();
            try {
                c1218r.f5675f = true;
                ReentrantLock reentrantLock3 = c1218r.f5670a;
                reentrantLock3.lock();
                try {
                    if (c1218r.f5673d) {
                        c1218r.f5673d = false;
                        int length = c1218r.f5671b.length;
                        aVarArr = new C1218r.a[length];
                        int i11 = 0;
                        boolean z11 = false;
                        while (i11 < length) {
                            boolean z12 = c1218r.f5671b[i11] > 0 ? z10 : false;
                            if (z12 != c1218r.f5672c[i11]) {
                                c1218r.f5672c[i11] = z12;
                                aVar = z12 ? C1218r.a.ADD : C1218r.a.REMOVE;
                                z11 = true;
                            } else {
                                aVar = C1218r.a.NO_OP;
                            }
                            aVarArr[i11] = aVar;
                            i11++;
                            z10 = true;
                        }
                        if (!z11) {
                            aVarArr = null;
                        }
                    } else {
                        aVarArr = null;
                    }
                    reentrantLock3.unlock();
                    if (aVarArr != null) {
                        try {
                            if (aVarArr.length != 0) {
                                InterfaceC1225u0.a aVar2 = InterfaceC1225u0.a.IMMEDIATE;
                                a aVar3 = new a(aVarArr, c1235z0, interfaceC1225u0, null);
                                this.f5782j = c1218r;
                                this.f5780h = reentrantLock;
                                this.f5781i = 2;
                                if (interfaceC1225u0.mo6613b(aVar2, aVar3, this) != objM10689f) {
                                    c1218r2 = c1218r;
                                    reentrantLock2 = reentrantLock;
                                    reentrantLock = reentrantLock2;
                                    c1218r = c1218r2;
                                }
                                return objM10689f;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            c1218r2 = c1218r;
                            reentrantLock2 = reentrantLock;
                            c1218r2.f5675f = false;
                            throw th;
                        }
                    }
                    c1218r.f5675f = false;
                    C20221e0 c20221e1 = C20221e0.f100007a;
                    reentrantLock.unlock();
                    return C20221e0.f100007a;
                } catch (Throwable th5) {
                    reentrantLock3.unlock();
                    throw th5;
                }
            } catch (Throwable th6) {
                th = th6;
                reentrantLock.unlock();
                throw th;
            }
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1225u0 interfaceC1225u0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC1225u0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1235z0(AbstractC1189c0 abstractC1189c0, Map<String, String> map, Map<String, ? extends Set<String>> map2, String[] strArr, boolean z10, InterfaceC16567l<? super Set<Integer>, C20221e0> interfaceC16567l) {
        String lowerCase;
        abstractC1189c0.getClass();
        map.getClass();
        map2.getClass();
        strArr.getClass();
        interfaceC16567l.getClass();
        this.f5714a = abstractC1189c0;
        this.f5715b = map;
        this.f5716c = map2;
        this.f5717d = z10;
        this.f5718e = interfaceC16567l;
        this.f5723j = new AtomicBoolean(false);
        this.f5724k = new InterfaceC16556a() { // from class: androidx.room.y0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return Boolean.valueOf(C1235z0.m6628b());
            }
        };
        this.f5719f = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            this.f5719f.put(lowerCase2, Integer.valueOf(i10));
            String str2 = this.f5715b.get(strArr[i10]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i10] = lowerCase2;
        }
        this.f5720g = strArr2;
        for (Map.Entry<String, String> entry : this.f5715b.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = value.toLowerCase(locale2);
            lowerCase3.getClass();
            if (this.f5719f.containsKey(lowerCase3)) {
                String lowerCase4 = entry.getKey().toLowerCase(locale2);
                lowerCase4.getClass();
                Map<String, Integer> map3 = this.f5719f;
                map3.put(lowerCase4, (Integer) C20795m0.m97643i(map3, lowerCase3));
            }
        }
        this.f5721h = new C1218r(this.f5720g.length);
        this.f5722i = new C1220s(this.f5720g.length);
    }

    /* JADX INFO: renamed from: a */
    public static Set m6627a(InterfaceC15635d interfaceC15635d) {
        interfaceC15635d.getClass();
        Set setM97706b = C20797n0.m97706b();
        while (interfaceC15635d.mo73568r1()) {
            setM97706b.add(Integer.valueOf((int) interfaceC15635d.getLong(0)));
        }
        return C20797n0.m97705a(setM97706b);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6628b() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m6636j(InterfaceC1224u interfaceC1224u, InterfaceC2014e<? super Set<Integer>> interfaceC2014e) throws Throwable {
        b bVar;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i10 = bVar.f5728k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f5728k = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2014e);
            }
        } else {
            bVar = new b(interfaceC2014e);
        }
        Object objMo6611d = bVar.f5726i;
        Object objM10689f = C2524c.m10689f();
        int i11 = bVar.f5728k;
        if (i11 == 0) {
            C20234p.m95621b(objMo6611d);
            InterfaceC16567l interfaceC16567l = new InterfaceC16567l() { // from class: androidx.room.x0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C1235z0.m6627a((InterfaceC15635d) obj);
                }
            };
            bVar.f5725h = interfaceC1224u;
            bVar.f5728k = 1;
            objMo6611d = interfaceC1224u.mo6611d("SELECT * FROM room_table_modification_log WHERE invalidated = 1", interfaceC16567l, bVar);
            if (objMo6611d != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) bVar.f5725h;
            C20234p.m95621b(objMo6611d);
            return set;
        }
        interfaceC1224u = (InterfaceC1224u) bVar.f5725h;
        C20234p.m95621b(objMo6611d);
        Set set2 = (Set) objMo6611d;
        if (!set2.isEmpty()) {
            bVar.f5725h = set2;
            bVar.f5728k = 2;
            if (C1229w0.m6618b(interfaceC1224u, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", bVar) == objM10689f) {
                return objM10689f;
            }
        }
        return set2;
    }

    /* JADX INFO: renamed from: k */
    public final void m6637k(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("PRAGMA query_only");
        try {
            interfaceC15635dMo73562t1.mo73568r1();
            boolean zMo73564P0 = interfaceC15635dMo73562t1.mo73564P0(0);
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            if (zMo73564P0) {
                return;
            }
            C15632a.m80246a(interfaceC15633b, "PRAGMA temp_store = MEMORY");
            C15632a.m80246a(interfaceC15633b, "PRAGMA recursive_triggers = 1");
            C15632a.m80246a(interfaceC15633b, "DROP TABLE IF EXISTS room_table_modification_log");
            if (this.f5717d) {
                C15632a.m80246a(interfaceC15633b, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            } else {
                C15632a.m80246a(interfaceC15633b, C19606c0.m93824Q("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", "", false, 4, null));
            }
            this.f5721h.m6598h();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC2026d<Set<String>> m6638l(String[] strArr, int[] iArr, boolean z10) {
        strArr.getClass();
        iArr.getClass();
        return C2030f.m8716v(new c(iArr, z10, strArr, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Object m6639m(InterfaceC2014e<? super Set<Integer>> interfaceC2014e) throws Throwable {
        d dVar;
        C13572a c13572a;
        Throwable th2;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f5749k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f5749k = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object obj = dVar.f5747i;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f5749k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C13572a closeBarrier$room_runtime = this.f5714a.getCloseBarrier$room_runtime();
            if (!closeBarrier$room_runtime.m72658a()) {
                return C20799o0.m97709d();
            }
            try {
                if (!this.f5723j.compareAndSet(true, false)) {
                    Set setM97709d = C20799o0.m97709d();
                    closeBarrier$room_runtime.m72661d();
                    return setM97709d;
                }
                if (!this.f5724k.invoke().booleanValue()) {
                    Set setM97709d2 = C20799o0.m97709d();
                    closeBarrier$room_runtime.m72661d();
                    return setM97709d2;
                }
                AbstractC1189c0 abstractC1189c0 = this.f5714a;
                e eVar = new e(null);
                dVar.f5746h = closeBarrier$room_runtime;
                dVar.f5749k = 1;
                Object objUseConnection = abstractC1189c0.useConnection(false, eVar, dVar);
                if (objUseConnection == objM10689f) {
                    return objM10689f;
                }
                c13572a = closeBarrier$room_runtime;
                obj = objUseConnection;
            } catch (Throwable th3) {
                c13572a = closeBarrier$room_runtime;
                th2 = th3;
                c13572a.m72661d();
                throw th2;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c13572a = (C13572a) dVar.f5746h;
            try {
                C20234p.m95621b(obj);
            } catch (Throwable th4) {
                th2 = th4;
                c13572a.m72661d();
                throw th2;
            }
        }
        Set<Integer> set = (Set) obj;
        if (!set.isEmpty()) {
            this.f5722i.m6604b(set);
            this.f5718e.invoke(set);
        }
        c13572a.m72661d();
        return set;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m6640n(int[] iArr) {
        iArr.getClass();
        return this.f5721h.m6599i(iArr);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m6641o(int[] iArr) {
        iArr.getClass();
        return this.f5721h.m6600j(iArr);
    }

    /* JADX INFO: renamed from: p */
    public final void m6642p(InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2) {
        interfaceC16556a.getClass();
        interfaceC16556a2.getClass();
        if (this.f5723j.compareAndSet(false, true)) {
            interfaceC16556a.invoke();
            C20852i.m97865d(this.f5714a.getCoroutineScope(), new C20873m0("Room Invalidation Tracker Refresh"), null, new f(interfaceC16556a2, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m6643q() {
        this.f5721h.m6601k();
    }

    /* JADX INFO: renamed from: r */
    public final String[] m6644r(String[] strArr) {
        Set setM97706b = C20797n0.m97706b();
        for (String str : strArr) {
            Map<String, Set<String>> map = this.f5716c;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Set<String> set = map.get(lowerCase);
            if (set != null) {
                setM97706b.addAll(set);
            } else {
                setM97706b.add(str);
            }
        }
        return (String[]) C20797n0.m97705a(setM97706b).toArray(new String[0]);
    }

    /* JADX INFO: renamed from: s */
    public final void m6645s(InterfaceC16556a<Boolean> interfaceC16556a) {
        interfaceC16556a.getClass();
        this.f5724k = interfaceC16556a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0083  */
    /* JADX WARN: Code duplicated, block: B:23:0x0089  */
    /* JADX WARN: Code duplicated, block: B:24:0x008c  */
    /* JADX WARN: Code duplicated, block: B:29:0x00de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0070, code lost:
    
        if (androidx.room.C1229w0.m6618b(r13, r15, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d9, code lost:
    
        if (androidx.room.C1229w0.m6618b(r7, r15, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00db, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d9 -> B:28:0x00dc). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m6646t(InterfaceC1224u interfaceC1224u, int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        g gVar;
        InterfaceC1224u interfaceC1224u2;
        int length;
        String[] strArr;
        int i11;
        int i12;
        String str;
        String str2;
        if (interfaceC2014e instanceof g) {
            gVar = (g) interfaceC2014e;
            int i13 = gVar.f5767p;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                gVar.f5767p = i13 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC2014e);
            }
        } else {
            gVar = new g(interfaceC2014e);
        }
        Object obj = gVar.f5765n;
        Object objM10689f = C2524c.m10689f();
        int i14 = gVar.f5767p;
        if (i14 != 0) {
            if (i14 == 1) {
                i10 = gVar.f5762k;
                interfaceC1224u = (InterfaceC1224u) gVar.f5759h;
                C20234p.m95621b(obj);
            } else {
                if (i14 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                length = gVar.f5764m;
                i12 = gVar.f5763l;
                i11 = gVar.f5762k;
                strArr = (String[]) gVar.f5761j;
                str = (String) gVar.f5760i;
                interfaceC1224u2 = (InterfaceC1224u) gVar.f5759h;
                C20234p.m95621b(obj);
            }
            i12++;
            if (i12 < length) {
                return C20221e0.f100007a;
            }
            String str3 = strArr[i12];
            if (this.f5717d) {
                str2 = "TEMP";
            } else {
                str2 = "";
            }
            String str4 = "CREATE " + str2 + " TRIGGER IF NOT EXISTS `" + f5712l.m6651b(str, str3) + "` AFTER " + str3 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i11 + " AND invalidated = 0; END";
            gVar.f5759h = interfaceC1224u2;
            gVar.f5760i = str;
            gVar.f5761j = strArr;
            gVar.f5762k = i11;
            gVar.f5763l = i12;
            gVar.f5764m = length;
            gVar.f5767p = 2;
        } else {
            C20234p.m95621b(obj);
            String str5 = "INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)";
            gVar.f5759h = interfaceC1224u;
            gVar.f5762k = i10;
            gVar.f5767p = 1;
        }
        String str6 = this.f5720g[i10];
        String[] strArr2 = f5713m;
        interfaceC1224u2 = interfaceC1224u;
        length = strArr2.length;
        strArr = strArr2;
        i11 = i10;
        i12 = 0;
        str = str6;
        if (i12 < length) {
            return C20221e0.f100007a;
        }
        String str7 = strArr[i12];
        if (this.f5717d) {
            str2 = "TEMP";
        } else {
            str2 = "";
        }
        String str8 = "CREATE " + str2 + " TRIGGER IF NOT EXISTS `" + f5712l.m6651b(str, str7) + "` AFTER " + str7 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i11 + " AND invalidated = 0; END";
        gVar.f5759h = interfaceC1224u2;
        gVar.f5760i = str;
        gVar.f5761j = strArr;
        gVar.f5762k = i11;
        gVar.f5763l = i12;
        gVar.f5764m = length;
        gVar.f5767p = 2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0081 -> B:20:0x0083). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: u */
    public final java.lang.Object m6647u(androidx.room.InterfaceC1224u r10, int r11, bo.InterfaceC2014e<? super p739xn.C20221e0> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof androidx.room.C1235z0.h
            if (r0 == 0) goto L13
            r0 = r12
            androidx.room.z0$h r0 = (androidx.room.C1235z0.h) r0
            int r1 = r0.f5775o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5775o = r1
            goto L18
        L13:
            androidx.room.z0$h r0 = new androidx.room.z0$h
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f5773m
            java.lang.Object r1 = co.C2524c.m10689f()
            int r2 = r0.f5775o
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L3a
            int r10 = r0.f5772l
            int r11 = r0.f5771k
            java.lang.Object r2 = r0.f5770j
            java.lang.String[] r2 = (java.lang.String[]) r2
            java.lang.Object r4 = r0.f5769i
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r0.f5768h
            androidx.room.u r5 = (androidx.room.InterfaceC1224u) r5
            p739xn.C20234p.m95621b(r12)
            r12 = r4
            goto L83
        L3a:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            p614rp.C18248r0.m88772a(r10)
            r10 = 0
            return r10
        L41:
            p739xn.C20234p.m95621b(r12)
            java.lang.String[] r12 = r9.f5720g
            r11 = r12[r11]
            java.lang.String[] r12 = androidx.room.C1235z0.f5713m
            int r2 = r12.length
            r4 = 0
            r8 = r11
            r11 = r10
            r10 = r2
            r2 = r12
            r12 = r8
        L51:
            if (r4 >= r10) goto L87
            r5 = r2[r4]
            androidx.room.z0$a r6 = androidx.room.C1235z0.f5712l
            java.lang.String r5 = androidx.room.C1235z0.a.m6650a(r6, r12, r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "DROP TRIGGER IF EXISTS `"
            r6.<init>(r7)
            r6.append(r5)
            r5 = 96
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r0.f5768h = r11
            r0.f5769i = r12
            r0.f5770j = r2
            r0.f5771k = r4
            r0.f5772l = r10
            r0.f5775o = r3
            java.lang.Object r5 = androidx.room.C1229w0.m6618b(r11, r5, r0)
            if (r5 != r1) goto L81
            return r1
        L81:
            r5 = r11
            r11 = r4
        L83:
            int r4 = r11 + 1
            r11 = r5
            goto L51
        L87:
            xn.e0 r10 = p739xn.C20221e0.f100007a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C1235z0.m6647u(androidx.room.u, int, bo.e):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public final Object m6648v(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        i iVar;
        C13572a c13572a;
        Throwable th2;
        if (interfaceC2014e instanceof i) {
            iVar = (i) interfaceC2014e;
            int i10 = iVar.f5779k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f5779k = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(interfaceC2014e);
            }
        } else {
            iVar = new i(interfaceC2014e);
        }
        Object obj = iVar.f5777i;
        Object objM10689f = C2524c.m10689f();
        int i11 = iVar.f5779k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C13572a closeBarrier$room_runtime = this.f5714a.getCloseBarrier$room_runtime();
            if (closeBarrier$room_runtime.m72658a()) {
                try {
                    AbstractC1189c0 abstractC1189c0 = this.f5714a;
                    j jVar = new j(null);
                    iVar.f5776h = closeBarrier$room_runtime;
                    iVar.f5779k = 1;
                    if (abstractC1189c0.useConnection(false, jVar, iVar) == objM10689f) {
                        return objM10689f;
                    }
                    c13572a = closeBarrier$room_runtime;
                    c13572a.m72661d();
                } catch (Throwable th3) {
                    c13572a = closeBarrier$room_runtime;
                    th2 = th3;
                    c13572a.m72661d();
                    throw th2;
                }
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c13572a = (C13572a) iVar.f5776h;
            try {
                C20234p.m95621b(obj);
                c13572a.m72661d();
            } catch (Throwable th4) {
                th2 = th4;
                c13572a.m72661d();
                throw th2;
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: w */
    public final C20232n<String[], int[]> m6649w(String[] strArr) {
        strArr.getClass();
        String[] strArrM6644r = m6644r(strArr);
        int length = strArrM6644r.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArrM6644r[i10];
            Map<String, Integer> map = this.f5719f;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Integer num = map.get(lowerCase);
            if (num == null) {
                C16412h0.m82600a("There is no table with name ".concat(str));
                return null;
            }
            iArr[i10] = num.intValue();
        }
        return C20238t.m95628a(strArrM6644r, iArr);
    }

    /* JADX INFO: renamed from: androidx.room.z0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final String m6651b(String str, String str2) {
            return "room_table_modification_trigger_" + str + '_' + str2;
        }

        public a() {
        }
    }
}
