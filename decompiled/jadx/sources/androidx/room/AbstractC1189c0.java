package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import bo.InterfaceC2014e;
import bo.InterfaceC2015f;
import bo.InterfaceC2018i;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.platform.comapi.UIMsg;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.InterfaceC15538d;
import mo.C16245a;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p323f5.C13572a;
import p346g5.C13868r;
import p361h5.AbstractC14154a;
import p386i5.C14480b;
import p386i5.C14484f;
import p386i5.C14489k;
import p386i5.C14490l;
import p386i5.C14491m;
import p406j5.C14758b;
import p406j5.C14763g;
import p406j5.C14765i;
import p445l.C15585c;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15634c;
import p474m5.C15905a;
import p474m5.InterfaceC15907c;
import p474m5.InterfaceC15908d;
import p474m5.InterfaceC15910f;
import p474m5.InterfaceC15911g;
import p489n5.C16394j;
import p490n6.C16412h0;
import p507o5.C16649a;
import p614rp.C18237m;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20231m;
import p739xn.C20232n;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20793l0;
import p765yn.C20795m0;
import p765yn.C20799o0;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.AbstractC20858j0;
import p766yo.C20881o0;
import p766yo.C20902t1;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import to.C18912h;

/* JADX INFO: renamed from: androidx.room.c0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1189c0 {
    public static final c Companion = new c(null);
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private C14480b autoCloser;
    private C1188c configuration;
    private C1230x connectionManager;
    private InterfaceC20877n0 coroutineScope;
    private Executor internalQueryExecutor;
    private C1214p internalTracker;
    private Executor internalTransactionExecutor;
    protected List<? extends b> mCallbacks;
    protected volatile InterfaceC15907c mDatabase;
    private InterfaceC2018i transactionContext;
    private final C13572a closeBarrier = new C13572a(new g(this));
    private final ThreadLocal<InterfaceC2018i> suspendingTransactionContext = new ThreadLocal<>();
    private final Map<InterfaceC15538d<?>, Object> typeConverters = new LinkedHashMap();
    private boolean useTempTrackingTable = true;

    /* JADX INFO: renamed from: androidx.room.c0$a */
    public static class a<T extends AbstractC1189c0> {

        /* JADX INFO: renamed from: A */
        public boolean f5525A;

        /* JADX INFO: renamed from: a */
        public final InterfaceC15538d<T> f5526a;

        /* JADX INFO: renamed from: b */
        public final Context f5527b;

        /* JADX INFO: renamed from: c */
        public final String f5528c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC16556a<T> f5529d;

        /* JADX INFO: renamed from: e */
        public final List<b> f5530e;

        /* JADX INFO: renamed from: f */
        public final List<Object> f5531f;

        /* JADX INFO: renamed from: g */
        public Executor f5532g;

        /* JADX INFO: renamed from: h */
        public Executor f5533h;

        /* JADX INFO: renamed from: i */
        public InterfaceC15908d.c f5534i;

        /* JADX INFO: renamed from: j */
        public boolean f5535j;

        /* JADX INFO: renamed from: k */
        public d f5536k;

        /* JADX INFO: renamed from: l */
        public Intent f5537l;

        /* JADX INFO: renamed from: m */
        public long f5538m;

        /* JADX INFO: renamed from: n */
        public TimeUnit f5539n;

        /* JADX INFO: renamed from: o */
        public final e f5540o;

        /* JADX INFO: renamed from: p */
        public Set<Integer> f5541p;

        /* JADX INFO: renamed from: q */
        public final Set<Integer> f5542q;

        /* JADX INFO: renamed from: r */
        public final List<Object> f5543r;

        /* JADX INFO: renamed from: s */
        public boolean f5544s;

        /* JADX INFO: renamed from: t */
        public boolean f5545t;

        /* JADX INFO: renamed from: u */
        public boolean f5546u;

        /* JADX INFO: renamed from: v */
        public String f5547v;

        /* JADX INFO: renamed from: w */
        public File f5548w;

        /* JADX INFO: renamed from: x */
        public Callable<InputStream> f5549x;

        /* JADX INFO: renamed from: y */
        public InterfaceC15634c f5550y;

        /* JADX INFO: renamed from: z */
        public InterfaceC2018i f5551z;

        public a(Context context, Class<T> cls, String str) {
            context.getClass();
            cls.getClass();
            this.f5530e = new ArrayList();
            this.f5531f = new ArrayList();
            this.f5536k = d.AUTOMATIC;
            this.f5538m = -1L;
            this.f5540o = new e();
            this.f5541p = new LinkedHashSet();
            this.f5542q = new LinkedHashSet();
            this.f5543r = new ArrayList();
            this.f5544s = true;
            this.f5525A = true;
            this.f5526a = C16245a.m82147c(cls);
            this.f5527b = context;
            this.f5528c = str;
            this.f5529d = null;
        }

        /* JADX INFO: renamed from: a */
        public a<T> m6451a(b bVar) {
            bVar.getClass();
            this.f5530e.add(bVar);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a<T> m6452b(AbstractC14154a... abstractC14154aArr) {
            abstractC14154aArr.getClass();
            for (AbstractC14154a abstractC14154a : abstractC14154aArr) {
                this.f5542q.add(Integer.valueOf(abstractC14154a.startVersion));
                this.f5542q.add(Integer.valueOf(abstractC14154a.endVersion));
            }
            this.f5540o.m6467b((AbstractC14154a[]) Arrays.copyOf(abstractC14154aArr, abstractC14154aArr.length));
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a<T> m6453c() {
            this.f5535j = true;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public T m6454d() {
            InterfaceC15908d.c c14491m;
            InterfaceC15908d.c cVar;
            T tInvoke;
            Executor executor = this.f5532g;
            if (executor == null && this.f5533h == null) {
                Executor executorM80076f = C15585c.m80076f();
                this.f5533h = executorM80076f;
                this.f5532g = executorM80076f;
            } else if (executor != null && this.f5533h == null) {
                this.f5533h = executor;
            } else if (executor == null) {
                this.f5532g = this.f5533h;
            }
            C1191d0.m6481c(this.f5542q, this.f5541p);
            InterfaceC15634c interfaceC15634c = this.f5550y;
            if (interfaceC15634c == null && this.f5534i == null) {
                c14491m = new C16394j();
            } else {
                InterfaceC15908d.c cVar2 = this.f5534i;
                if (interfaceC15634c == null) {
                    c14491m = cVar2;
                } else {
                    if (cVar2 != null) {
                        C16412h0.m82600a("A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory.");
                        return null;
                    }
                    c14491m = null;
                }
            }
            boolean z10 = this.f5538m > 0;
            boolean z11 = (this.f5547v == null && this.f5548w == null && this.f5549x == null) ? false : true;
            if (c14491m != null) {
                if (z10) {
                    if (this.f5528c == null) {
                        C16412h0.m82600a("Cannot create auto-closing database for an in-memory database.");
                        return null;
                    }
                    long j10 = this.f5538m;
                    TimeUnit timeUnit = this.f5539n;
                    if (timeUnit == null) {
                        C16412h0.m82600a("Required value was null.");
                        return null;
                    }
                    c14491m = new C14489k(c14491m, new C14480b(j10, timeUnit, null, 4, null));
                }
                if (z11) {
                    if (this.f5528c == null) {
                        C16412h0.m82600a("Cannot create from asset or file for an in-memory database.");
                        return null;
                    }
                    String str = this.f5547v;
                    int i10 = str == null ? 0 : 1;
                    File file = this.f5548w;
                    int i11 = file == null ? 0 : 1;
                    Callable<InputStream> callable = this.f5549x;
                    if (i10 + i11 + (callable != null ? 1 : 0) != 1) {
                        C16412h0.m82600a("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                        return null;
                    }
                    c14491m = new C14491m(str, file, callable, c14491m);
                }
                cVar = c14491m;
            } else {
                cVar = null;
            }
            if (cVar == null) {
                if (z10) {
                    C16412h0.m82600a("Auto Closing Database is not supported when an SQLiteDriver is configured.");
                    return null;
                }
                if (z11) {
                    C16412h0.m82600a("Pre-Package Database is not supported when an SQLiteDriver is configured.");
                    return null;
                }
            }
            Context context = this.f5527b;
            String str2 = this.f5528c;
            e eVar = this.f5540o;
            List<b> list = this.f5530e;
            boolean z12 = this.f5535j;
            d dVarM6465b = this.f5536k.m6465b(context);
            Executor executor2 = this.f5532g;
            if (executor2 == null) {
                C16412h0.m82600a("Required value was null.");
                return null;
            }
            Executor executor3 = this.f5533h;
            if (executor3 == null) {
                C16412h0.m82600a("Required value was null.");
                return null;
            }
            C1188c c1188c = new C1188c(context, str2, cVar, eVar, list, z12, dVarM6465b, executor2, executor3, this.f5537l, this.f5544s, this.f5545t, this.f5541p, this.f5547v, this.f5548w, this.f5549x, null, this.f5531f, this.f5543r, this.f5546u, this.f5550y, this.f5551z);
            c1188c.m6446g(this.f5525A);
            InterfaceC16556a<T> interfaceC16556a = this.f5529d;
            if (interfaceC16556a == null || (tInvoke = interfaceC16556a.invoke()) == null) {
                tInvoke = (T) C14763g.m76536b(C16245a.m82145a(this.f5526a), null, 2, null);
            }
            tInvoke.init(c1188c);
            return tInvoke;
        }

        /* JADX INFO: renamed from: e */
        public a<T> m6455e() {
            this.f5544s = false;
            this.f5545t = true;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a<T> m6456f(InterfaceC15908d.c cVar) {
            this.f5534i = cVar;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a<T> m6457g(Executor executor) {
            executor.getClass();
            if (this.f5551z == null) {
                this.f5532g = executor;
                return this;
            }
            C16412h0.m82600a("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.room.c0$b */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public void m6458a(InterfaceC15633b interfaceC15633b) {
            interfaceC15633b.getClass();
            if (interfaceC15633b instanceof C16649a) {
                mo6459b(((C16649a) interfaceC15633b).m83460g());
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo6459b(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
        }

        /* JADX INFO: renamed from: c */
        public void m6460c(InterfaceC15633b interfaceC15633b) {
            interfaceC15633b.getClass();
            if (interfaceC15633b instanceof C16649a) {
                m6461d(((C16649a) interfaceC15633b).m83460g());
            }
        }

        /* JADX INFO: renamed from: d */
        public void m6461d(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
        }

        /* JADX INFO: renamed from: e */
        public void m6462e(InterfaceC15633b interfaceC15633b) {
            interfaceC15633b.getClass();
            if (interfaceC15633b instanceof C16649a) {
                mo6463f(((C16649a) interfaceC15633b).m83460g());
            }
        }

        /* JADX INFO: renamed from: f */
        public void mo6463f(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
        }
    }

    /* JADX INFO: renamed from: androidx.room.c0$d */
    public enum d {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f5556e = C13782b.m73170a(m6464a());

        /* JADX INFO: renamed from: b */
        public final d m6465b(Context context) {
            context.getClass();
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* JADX INFO: renamed from: androidx.room.c0$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final Map<Integer, TreeMap<Integer, AbstractC14154a>> f5557a = new LinkedHashMap();

        /* JADX INFO: renamed from: a */
        public final void m6466a(AbstractC14154a abstractC14154a) {
            abstractC14154a.getClass();
            int i10 = abstractC14154a.startVersion;
            int i11 = abstractC14154a.endVersion;
            Map<Integer, TreeMap<Integer, AbstractC14154a>> map = this.f5557a;
            Integer numValueOf = Integer.valueOf(i10);
            TreeMap<Integer, AbstractC14154a> treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                map.put(numValueOf, treeMap);
            }
            TreeMap<Integer, AbstractC14154a> treeMap2 = treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i11))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i11)) + " with " + abstractC14154a);
            }
            treeMap2.put(Integer.valueOf(i11), abstractC14154a);
        }

        /* JADX INFO: renamed from: b */
        public void m6467b(AbstractC14154a... abstractC14154aArr) {
            abstractC14154aArr.getClass();
            for (AbstractC14154a abstractC14154a : abstractC14154aArr) {
                m6466a(abstractC14154a);
            }
        }

        /* JADX INFO: renamed from: c */
        public final boolean m6468c(int i10, int i11) {
            return C14765i.m76537a(this, i10, i11);
        }

        /* JADX INFO: renamed from: d */
        public List<AbstractC14154a> m6469d(int i10, int i11) {
            return C14765i.m76538b(this, i10, i11);
        }

        /* JADX INFO: renamed from: e */
        public Map<Integer, Map<Integer, AbstractC14154a>> m6470e() {
            return this.f5557a;
        }

        /* JADX INFO: renamed from: f */
        public final C20232n<Map<Integer, AbstractC14154a>, Iterable<Integer>> m6471f(int i10) {
            TreeMap<Integer, AbstractC14154a> treeMap = this.f5557a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                return null;
            }
            return C20238t.m95628a(treeMap, treeMap.descendingKeySet());
        }

        /* JADX INFO: renamed from: g */
        public final C20232n<Map<Integer, AbstractC14154a>, Iterable<Integer>> m6472g(int i10) {
            TreeMap<Integer, AbstractC14154a> treeMap = this.f5557a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                return null;
            }
            return C20238t.m95628a(treeMap, treeMap.keySet());
        }
    }

    /* JADX INFO: renamed from: androidx.room.c0$f */
    public static abstract class f {
    }

    /* JADX INFO: renamed from: androidx.room.c0$g */
    public static final /* synthetic */ class g extends C15521p implements InterfaceC16556a<C20221e0> {
        public g(Object obj) {
            super(0, obj, AbstractC1189c0.class, "onClosed", "onClosed()V", 0);
        }

        /* JADX INFO: renamed from: i */
        public final void m6473i() {
            ((AbstractC1189c0) this.receiver).onClosed();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m6473i();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.c0$h */
    public static final /* synthetic */ class h extends C15521p implements InterfaceC16571p<InterfaceC16567l<? super InterfaceC2014e<? super Object>, ? extends Object>, InterfaceC2014e<? super Object>, Object> {
        public h(Object obj) {
            super(2, obj, C1195f0.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC16567l<? super InterfaceC2014e<Object>, ? extends Object> interfaceC16567l, InterfaceC2014e<Object> interfaceC2014e) {
            return C1191d0.m6479a((AbstractC1189c0) this.receiver, interfaceC16567l, interfaceC2014e);
        }
    }

    /* JADX INFO: renamed from: androidx.room.c0$i */
    public static final /* synthetic */ class i extends C15521p implements InterfaceC16571p<InterfaceC16567l<? super InterfaceC2014e<? super Object>, ? extends Object>, InterfaceC2014e<? super Object>, Object> {
        public i(Object obj) {
            super(2, obj, C1195f0.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC16567l<? super InterfaceC2014e<Object>, ? extends Object> interfaceC16567l, InterfaceC2014e<Object> interfaceC2014e) {
            return C1191d0.m6479a((AbstractC1189c0) this.receiver, interfaceC16567l, interfaceC2014e);
        }
    }

    /* JADX INFO: renamed from: androidx.room.c0$j */
    @InterfaceC13435f(m71960c = "androidx.room.RoomDatabase$performClear$1", m71961f = "RoomDatabase.android.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_DYNAMIC_LAYER_ITEM}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f5558h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f5560j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String[] f5561k;

        /* JADX INFO: renamed from: androidx.room.c0$j$a */
        @InterfaceC13435f(m71960c = "androidx.room.RoomDatabase$performClear$1$1", m71961f = "RoomDatabase.android.kt", m71962l = {532, 533, 535, 541, 542, 543}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC1225u0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f5562h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f5563i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AbstractC1189c0 f5564j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f5565k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String[] f5566l;

            /* JADX INFO: renamed from: androidx.room.c0$j$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "androidx.room.RoomDatabase$performClear$1$1$1", m71961f = "RoomDatabase.android.kt", m71962l = {537, UIMsg.MsgDefine.MSG_USERINFO_SECURE}, m71963m = "invokeSuspend")
            public static final class C21425a extends AbstractC13442m implements InterfaceC16571p<InterfaceC1223t0<C20221e0>, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public Object f5567h;

                /* JADX INFO: renamed from: i */
                public int f5568i;

                /* JADX INFO: renamed from: j */
                public int f5569j;

                /* JADX INFO: renamed from: k */
                public int f5570k;

                /* JADX INFO: renamed from: l */
                public /* synthetic */ Object f5571l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ boolean f5572m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ String[] f5573n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21425a(boolean z10, String[] strArr, InterfaceC2014e<? super C21425a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f5572m = z10;
                    this.f5573n = strArr;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    C21425a c21425a = new C21425a(this.f5572m, this.f5573n, interfaceC2014e);
                    c21425a.f5571l = obj;
                    return c21425a;
                }

                /* JADX WARN: Code duplicated, block: B:17:0x0050  */
                /* JADX WARN: Code duplicated, block: B:21:0x0078  */
                /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
                
                    if (androidx.room.C1229w0.m6618b(r1, "PRAGMA defer_foreign_keys = TRUE", r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
                
                    if (androidx.room.C1229w0.m6618b(r6, r10, r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
                
                    return r0;
                 */
                /* JADX WARN: Instruction removed from duplicated block: B:17:0x0050, please report this as an issue */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0073 -> B:20:0x0076). Please report as a decompilation issue!!! */
                @Override // p314eo.AbstractC13430a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    InterfaceC1223t0 interfaceC1223t0;
                    InterfaceC1223t0 interfaceC1223t1;
                    int length;
                    int i10;
                    String[] strArr;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = this.f5570k;
                    if (i11 != 0) {
                        if (i11 == 1) {
                            interfaceC1223t0 = (InterfaceC1223t0) this.f5571l;
                            C20234p.m95621b(obj);
                        } else {
                            if (i11 != 2) {
                                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            length = this.f5569j;
                            i10 = this.f5568i;
                            strArr = (String[]) this.f5567h;
                            interfaceC1223t1 = (InterfaceC1223t0) this.f5571l;
                            C20234p.m95621b(obj);
                        }
                        i10++;
                        if (i10 < length) {
                            return C20221e0.f100007a;
                        }
                        String str = "DELETE FROM `" + strArr[i10] + '`';
                        this.f5571l = interfaceC1223t1;
                        this.f5567h = strArr;
                        this.f5568i = i10;
                        this.f5569j = length;
                        this.f5570k = 2;
                    } else {
                        C20234p.m95621b(obj);
                        interfaceC1223t0 = (InterfaceC1223t0) this.f5571l;
                        if (this.f5572m) {
                            this.f5571l = interfaceC1223t0;
                            this.f5570k = 1;
                        }
                    }
                    String[] strArr2 = this.f5573n;
                    interfaceC1223t1 = interfaceC1223t0;
                    length = strArr2.length;
                    i10 = 0;
                    strArr = strArr2;
                    if (i10 < length) {
                        return C20221e0.f100007a;
                    }
                    String str2 = "DELETE FROM `" + strArr[i10] + '`';
                    this.f5571l = interfaceC1223t1;
                    this.f5567h = strArr;
                    this.f5568i = i10;
                    this.f5569j = length;
                    this.f5570k = 2;
                }

                @Override // no.InterfaceC16571p
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC1223t0<C20221e0> interfaceC1223t0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21425a) create(interfaceC1223t0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC1189c0 abstractC1189c0, boolean z10, String[] strArr, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f5564j = abstractC1189c0;
                this.f5565k = z10;
                this.f5566l = strArr;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f5564j, this.f5565k, this.f5566l, interfaceC2014e);
                aVar.f5563i = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:18:0x005e  */
            /* JADX WARN: Code duplicated, block: B:21:0x0070 A[PHI: r1
              0x0070: PHI (r1v7 androidx.room.u0) = (r1v4 androidx.room.u0), (r1v4 androidx.room.u0), (r1v9 androidx.room.u0) binds: [B:17:0x005c, B:19:0x006d, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:24:0x0087 A[PHI: r1
              0x0087: PHI (r1v10 androidx.room.u0) = (r1v7 androidx.room.u0), (r1v12 androidx.room.u0) binds: [B:22:0x0084, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:27:0x0093 A[PHI: r1 r8
              0x0093: PHI (r1v13 androidx.room.u0) = (r1v10 androidx.room.u0), (r1v15 androidx.room.u0) binds: [B:25:0x0090, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]
              0x0093: PHI (r8v14 java.lang.Object) = (r8v13 java.lang.Object), (r8v0 java.lang.Object) binds: [B:25:0x0090, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:29:0x009b  */
            /* JADX WARN: Code duplicated, block: B:32:0x00a9 A[PHI: r1
              0x00a9: PHI (r1v16 androidx.room.u0) = (r1v13 androidx.room.u0), (r1v18 androidx.room.u0) binds: [B:30:0x00a6, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x00b4, code lost:
            
                if (androidx.room.C1229w0.m6618b(r1, "VACUUM", r7) == r0) goto L34;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC1225u0 interfaceC1225u0;
                C1214p invalidationTracker;
                InterfaceC1225u0.a aVar;
                C21425a c21425a;
                Object objM10689f = C2524c.m10689f();
                switch (this.f5562h) {
                    case 0:
                        C20234p.m95621b(obj);
                        InterfaceC1225u0 interfaceC1225u1 = (InterfaceC1225u0) this.f5563i;
                        this.f5563i = interfaceC1225u1;
                        this.f5562h = 1;
                        Object objMo6612a = interfaceC1225u1.mo6612a(this);
                        if (objMo6612a != objM10689f) {
                            interfaceC1225u0 = interfaceC1225u1;
                            obj = objMo6612a;
                            if (((Boolean) obj).booleanValue()) {
                                aVar = InterfaceC1225u0.a.IMMEDIATE;
                                c21425a = new C21425a(this.f5565k, this.f5566l, null);
                                this.f5563i = interfaceC1225u0;
                                this.f5562h = 3;
                                if (interfaceC1225u0.mo6613b(aVar, c21425a, this) != objM10689f) {
                                    this.f5563i = interfaceC1225u0;
                                    this.f5562h = 4;
                                    obj = interfaceC1225u0.mo6612a(this);
                                    if (obj != objM10689f) {
                                        if (!((Boolean) obj).booleanValue()) {
                                            this.f5563i = interfaceC1225u0;
                                            this.f5562h = 5;
                                            if (C1229w0.m6618b(interfaceC1225u0, "PRAGMA wal_checkpoint(FULL)", this) != objM10689f) {
                                                this.f5563i = null;
                                                this.f5562h = 6;
                                            }
                                            break;
                                        }
                                        return C20221e0.f100007a;
                                    }
                                }
                            } else {
                                invalidationTracker = this.f5564j.getInvalidationTracker();
                                this.f5563i = interfaceC1225u0;
                                this.f5562h = 2;
                                if (invalidationTracker.m6570x(this) != objM10689f) {
                                    aVar = InterfaceC1225u0.a.IMMEDIATE;
                                    c21425a = new C21425a(this.f5565k, this.f5566l, null);
                                    this.f5563i = interfaceC1225u0;
                                    this.f5562h = 3;
                                    if (interfaceC1225u0.mo6613b(aVar, c21425a, this) != objM10689f) {
                                        this.f5563i = interfaceC1225u0;
                                        this.f5562h = 4;
                                        obj = interfaceC1225u0.mo6612a(this);
                                        if (obj != objM10689f) {
                                            if (!((Boolean) obj).booleanValue()) {
                                                this.f5563i = interfaceC1225u0;
                                                this.f5562h = 5;
                                                if (C1229w0.m6618b(interfaceC1225u0, "PRAGMA wal_checkpoint(FULL)", this) != objM10689f) {
                                                    this.f5563i = null;
                                                    this.f5562h = 6;
                                                }
                                                break;
                                            }
                                            return C20221e0.f100007a;
                                        }
                                    }
                                }
                            }
                        }
                        return objM10689f;
                    case 1:
                        interfaceC1225u0 = (InterfaceC1225u0) this.f5563i;
                        C20234p.m95621b(obj);
                        if (((Boolean) obj).booleanValue()) {
                            invalidationTracker = this.f5564j.getInvalidationTracker();
                            this.f5563i = interfaceC1225u0;
                            this.f5562h = 2;
                            if (invalidationTracker.m6570x(this) != objM10689f) {
                                aVar = InterfaceC1225u0.a.IMMEDIATE;
                                c21425a = new C21425a(this.f5565k, this.f5566l, null);
                                this.f5563i = interfaceC1225u0;
                                this.f5562h = 3;
                                if (interfaceC1225u0.mo6613b(aVar, c21425a, this) != objM10689f) {
                                    this.f5563i = interfaceC1225u0;
                                    this.f5562h = 4;
                                    obj = interfaceC1225u0.mo6612a(this);
                                    if (obj != objM10689f) {
                                        if (!((Boolean) obj).booleanValue()) {
                                            this.f5563i = interfaceC1225u0;
                                            this.f5562h = 5;
                                            if (C1229w0.m6618b(interfaceC1225u0, "PRAGMA wal_checkpoint(FULL)", this) != objM10689f) {
                                                this.f5563i = null;
                                                this.f5562h = 6;
                                            }
                                            break;
                                        }
                                        return C20221e0.f100007a;
                                    }
                                }
                            }
                        } else {
                            aVar = InterfaceC1225u0.a.IMMEDIATE;
                            c21425a = new C21425a(this.f5565k, this.f5566l, null);
                            this.f5563i = interfaceC1225u0;
                            this.f5562h = 3;
                            if (interfaceC1225u0.mo6613b(aVar, c21425a, this) != objM10689f) {
                                this.f5563i = interfaceC1225u0;
                                this.f5562h = 4;
                                obj = interfaceC1225u0.mo6612a(this);
                                if (obj != objM10689f) {
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.f5563i = interfaceC1225u0;
                                        this.f5562h = 5;
                                        if (C1229w0.m6618b(interfaceC1225u0, "PRAGMA wal_checkpoint(FULL)", this) != objM10689f) {
                                            this.f5563i = null;
                                            this.f5562h = 6;
                                        }
                                        break;
                                    }
                                    return C20221e0.f100007a;
                                }
                            }
                        }
                        return objM10689f;
                    case 2:
                        interfaceC1225u0 = (InterfaceC1225u0) this.f5563i;
                        C20234p.m95621b(obj);
                        aVar = InterfaceC1225u0.a.IMMEDIATE;
                        c21425a = new C21425a(this.f5565k, this.f5566l, null);
                        this.f5563i = interfaceC1225u0;
                        this.f5562h = 3;
                        if (interfaceC1225u0.mo6613b(aVar, c21425a, this) != objM10689f) {
                            this.f5563i = interfaceC1225u0;
                            this.f5562h = 4;
                            obj = interfaceC1225u0.mo6612a(this);
                            if (obj != objM10689f) {
                                if (!((Boolean) obj).booleanValue()) {
                                    this.f5563i = interfaceC1225u0;
                                    this.f5562h = 5;
                                    if (C1229w0.m6618b(interfaceC1225u0, "PRAGMA wal_checkpoint(FULL)", this) != objM10689f) {
                                        this.f5563i = null;
                                        this.f5562h = 6;
                                    }
                                    break;
                                }
                                return C20221e0.f100007a;
                            }
                        }
                        return objM10689f;
                    case 3:
                        interfaceC1225u0 = (InterfaceC1225u0) this.f5563i;
                        C20234p.m95621b(obj);
                        this.f5563i = interfaceC1225u0;
                        this.f5562h = 4;
                        obj = interfaceC1225u0.mo6612a(this);
                        if (obj != objM10689f) {
                            if (!((Boolean) obj).booleanValue()) {
                                this.f5563i = interfaceC1225u0;
                                this.f5562h = 5;
                                if (C1229w0.m6618b(interfaceC1225u0, "PRAGMA wal_checkpoint(FULL)", this) != objM10689f) {
                                    this.f5563i = null;
                                    this.f5562h = 6;
                                }
                                break;
                            }
                            return C20221e0.f100007a;
                        }
                        return objM10689f;
                    case 4:
                        interfaceC1225u0 = (InterfaceC1225u0) this.f5563i;
                        C20234p.m95621b(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            this.f5563i = interfaceC1225u0;
                            this.f5562h = 5;
                            if (C1229w0.m6618b(interfaceC1225u0, "PRAGMA wal_checkpoint(FULL)", this) != objM10689f) {
                                this.f5563i = null;
                                this.f5562h = 6;
                                break;
                            }
                            return objM10689f;
                        }
                        return C20221e0.f100007a;
                    case 5:
                        interfaceC1225u0 = (InterfaceC1225u0) this.f5563i;
                        C20234p.m95621b(obj);
                        this.f5563i = null;
                        this.f5562h = 6;
                        break;
                    case 6:
                        C20234p.m95621b(obj);
                        this.f5564j.getInvalidationTracker().m6564r();
                        return C20221e0.f100007a;
                    default:
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC1225u0 interfaceC1225u0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC1225u0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z10, String[] strArr, InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f5560j = z10;
            this.f5561k = strArr;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AbstractC1189c0.this.new j(this.f5560j, this.f5561k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f5558h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C1230x c1230x = AbstractC1189c0.this.connectionManager;
                if (c1230x == null) {
                    C15526s.m79949m("connectionManager");
                    c1230x = null;
                }
                a aVar = new a(AbstractC1189c0.this, this.f5560j, this.f5561k, null);
                this.f5558h = 1;
                if (c1230x.m6626J(false, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: a */
    public static Object m6447a(InterfaceC16556a interfaceC16556a, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        return interfaceC16556a.invoke();
    }

    /* JADX INFO: renamed from: b */
    public static Object m6448b(Callable callable) {
        return callable.call();
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC15908d m6449c(AbstractC1189c0 abstractC1189c0, C1188c c1188c) {
        c1188c.getClass();
        return abstractC1189c0.createOpenHelper(c1188c);
    }

    /* JADX INFO: renamed from: d */
    public static C20221e0 m6450d(Runnable runnable) {
        runnable.run();
        return C20221e0.f100007a;
    }

    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    public static /* synthetic */ void getMDatabase$annotations() {
    }

    private final void internalBeginTransaction() {
        assertNotMainThread();
        InterfaceC15907c interfaceC15907cMo75780V0 = getOpenHelper().mo75780V0();
        if (!interfaceC15907cMo75780V0.mo75795t()) {
            getInvalidationTracker().m6571y();
        }
        if (interfaceC15907cMo75780V0.mo75794o1()) {
            interfaceC15907cMo75780V0.mo75789L();
        } else {
            interfaceC15907cMo75780V0.mo75796v();
        }
    }

    private final void internalEndTransaction() {
        getOpenHelper().mo75780V0().mo75791R();
        if (inTransaction()) {
            return;
        }
        getInvalidationTracker().m6565s();
    }

    private final boolean isThreadInSuspendingTransaction() {
        InterfaceC2018i interfaceC2018i = this.suspendingTransactionContext.get();
        return (interfaceC2018i != null ? (C1217q0) interfaceC2018i.mo6504j(C1217q0.f5668b) : null) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClosed() {
        InterfaceC20877n0 interfaceC20877n0 = this.coroutineScope;
        C1230x c1230x = null;
        if (interfaceC20877n0 == null) {
            C15526s.m79949m("coroutineScope");
            interfaceC20877n0 = null;
        }
        C20881o0.m98020d(interfaceC20877n0, null, 1, null);
        getInvalidationTracker().m6569w();
        C1230x c1230x2 = this.connectionManager;
        if (c1230x2 == null) {
            C15526s.m79949m("connectionManager");
        } else {
            c1230x = c1230x2;
        }
        c1230x.m6621E();
    }

    public static /* synthetic */ Cursor query$default(AbstractC1189c0 abstractC1189c0, InterfaceC15910f interfaceC15910f, CancellationSignal cancellationSignal, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: query");
            return null;
        }
        if ((i10 & 2) != 0) {
            cancellationSignal = null;
        }
        return abstractC1189c0.query(interfaceC15910f, cancellationSignal);
    }

    private final <T> T runInTransaction(final InterfaceC16556a<? extends T> interfaceC16556a) {
        if (!inCompatibilityMode()) {
            return (T) C14758b.m76508d(this, false, true, new InterfaceC16567l() { // from class: androidx.room.b0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return AbstractC1189c0.m6447a(interfaceC16556a, (InterfaceC15633b) obj);
                }
            });
        }
        beginTransaction();
        try {
            T tInvoke = interfaceC16556a.invoke();
            setTransactionSuccessful();
            return tInvoke;
        } finally {
            endTransaction();
        }
    }

    private final /* synthetic */ <T extends InterfaceC15908d> T unwrapOpenHelper(InterfaceC15908d interfaceC15908d) {
        if (interfaceC15908d == null) {
            return null;
        }
        while (true) {
            C15526s.m79941e(3, "T");
            if (interfaceC15908d != null) {
                return (T) interfaceC15908d;
            }
            if (!(interfaceC15908d instanceof InterfaceC1190d)) {
                return null;
            }
            interfaceC15908d = (T) ((InterfaceC1190d) interfaceC15908d).mo6478g();
        }
    }

    public final void addTypeConverter$room_runtime(InterfaceC15538d<?> interfaceC15538d, Object obj) {
        interfaceC15538d.getClass();
        obj.getClass();
        this.typeConverters.put(interfaceC15538d, obj);
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && isMainThread$room_runtime()) {
            C18248r0.m88772a("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (inCompatibilityMode() && !inTransaction() && isThreadInSuspendingTransaction()) {
            C18248r0.m88772a("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void beginTransaction() {
        assertNotMainThread();
        internalBeginTransaction();
    }

    public abstract void clearAllTables();

    public void close() {
        this.closeBarrier.m72659b();
    }

    public InterfaceC15911g compileStatement(String str) {
        str.getClass();
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().mo75780V0().mo75785G0(str);
    }

    public List<AbstractC14154a> createAutoMigrations(Map<InterfaceC15538d<Object>, Object> map) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C20793l0.m97638d(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(C16245a.m82145a((InterfaceC15538d) entry.getKey()), entry.getValue());
        }
        return getAutoMigrations(linkedHashMap);
    }

    public final C1230x createConnectionManager$room_runtime(C1188c c1188c) {
        AbstractC1201i0 abstractC1201i0;
        c1188c.getClass();
        try {
            InterfaceC1203j0 interfaceC1203j0CreateOpenDelegate = createOpenDelegate();
            interfaceC1203j0CreateOpenDelegate.getClass();
            abstractC1201i0 = (AbstractC1201i0) interfaceC1203j0CreateOpenDelegate;
        } catch (C20231m unused) {
            abstractC1201i0 = null;
        }
        return abstractC1201i0 == null ? new C1230x(c1188c, (InterfaceC16567l<? super C1188c, ? extends InterfaceC15908d>) new InterfaceC16567l() { // from class: androidx.room.z
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AbstractC1189c0.m6449c(this.f5711a, (C1188c) obj);
            }
        }, new h(this)) : new C1230x(c1188c, abstractC1201i0, new i(this));
    }

    public abstract C1214p createInvalidationTracker();

    public InterfaceC1203j0 createOpenDelegate() {
        throw new C20231m(null, 1, null);
    }

    public InterfaceC15908d createOpenHelper(C1188c c1188c) {
        c1188c.getClass();
        throw new C20231m(null, 1, null);
    }

    public void endTransaction() {
        internalEndTransaction();
    }

    public List<AbstractC14154a> getAutoMigrations(Map<Class<Object>, Object> map) {
        map.getClass();
        return C20803r.m97725l();
    }

    public final C13572a getCloseBarrier$room_runtime() {
        return this.closeBarrier;
    }

    public final InterfaceC20877n0 getCoroutineScope() {
        InterfaceC20877n0 interfaceC20877n0 = this.coroutineScope;
        if (interfaceC20877n0 != null) {
            return interfaceC20877n0;
        }
        C15526s.m79949m("coroutineScope");
        return null;
    }

    public final InterfaceC15634c getDriver() {
        C1188c c1188c = this.configuration;
        if (c1188c == null) {
            C15526s.m79949m("configuration");
            c1188c = null;
        }
        InterfaceC15634c interfaceC15634c = c1188c.f5520t;
        if (interfaceC15634c != null) {
            return interfaceC15634c;
        }
        C18248r0.m88772a("No SQLiteDriver was configured with Room.");
        return null;
    }

    public C1214p getInvalidationTracker() {
        C1214p c1214p = this.internalTracker;
        if (c1214p != null) {
            return c1214p;
        }
        C15526s.m79949m("internalTracker");
        return null;
    }

    public InterfaceC15908d getOpenHelper() {
        C1230x c1230x = this.connectionManager;
        if (c1230x == null) {
            C15526s.m79949m("connectionManager");
            c1230x = null;
        }
        InterfaceC15908d interfaceC15908dM6622F = c1230x.m6622F();
        if (interfaceC15908dM6622F != null) {
            return interfaceC15908dM6622F;
        }
        C18248r0.m88772a("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    public final String getPath() {
        C1188c c1188c = this.configuration;
        C1188c c1188c2 = null;
        if (c1188c == null) {
            C15526s.m79949m("configuration");
            c1188c = null;
        }
        String str = c1188c.f5502b;
        if (str == null) {
            return null;
        }
        C1188c c1188c3 = this.configuration;
        if (c1188c3 == null) {
            C15526s.m79949m("configuration");
        } else {
            c1188c2 = c1188c3;
        }
        return c1188c2.f5501a.getDatabasePath(str).getPath();
    }

    public final InterfaceC2018i getQueryContext() {
        InterfaceC20877n0 interfaceC20877n0 = this.coroutineScope;
        if (interfaceC20877n0 == null) {
            C15526s.m79949m("coroutineScope");
            interfaceC20877n0 = null;
        }
        return interfaceC20877n0.mo5312Z();
    }

    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        C15526s.m79949m("internalQueryExecutor");
        return null;
    }

    public Set<InterfaceC15538d<Object>> getRequiredAutoMigrationSpecClasses() {
        Set<Class<Object>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        ArrayList arrayList = new ArrayList(C20804s.m97735v(requiredAutoMigrationSpecs, 10));
        Iterator<T> it = requiredAutoMigrationSpecs.iterator();
        while (it.hasNext()) {
            arrayList.add(C16245a.m82147c((Class) it.next()));
        }
        return C20771a0.m97519H0(arrayList);
    }

    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return C20799o0.m97709d();
    }

    public Map<InterfaceC15538d<?>, List<InterfaceC15538d<?>>> getRequiredTypeConverterClasses() {
        Set<Map.Entry<Class<?>, List<Class<?>>>> setEntrySet = getRequiredTypeConverters().entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C18912h.m91892d(C20793l0.m97638d(C20804s.m97735v(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            InterfaceC15538d interfaceC15538dM82147c = C16245a.m82147c(cls);
            List list2 = list;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(C16245a.m82147c((Class) it2.next()));
            }
            C20232n c20232nM95628a = C20238t.m95628a(interfaceC15538dM82147c, arrayList);
            linkedHashMap.put(c20232nM95628a.m95608c(), c20232nM95628a.m95609d());
        }
        return linkedHashMap;
    }

    public final Map<InterfaceC15538d<?>, List<InterfaceC15538d<?>>> getRequiredTypeConverterClassesMap$room_runtime() {
        return getRequiredTypeConverterClasses();
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return C20795m0.m97642h();
    }

    public final ThreadLocal<InterfaceC2018i> getSuspendingTransactionContext() {
        return this.suspendingTransactionContext;
    }

    public final InterfaceC2018i getTransactionContext$room_runtime() {
        InterfaceC2018i interfaceC2018i = this.transactionContext;
        if (interfaceC2018i != null) {
            return interfaceC2018i;
        }
        C15526s.m79949m("transactionContext");
        return null;
    }

    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        C15526s.m79949m("internalTransactionExecutor");
        return null;
    }

    public <T> T getTypeConverter(Class<T> cls) {
        cls.getClass();
        return (T) this.typeConverters.get(C16245a.m82147c(cls));
    }

    public final boolean getUseTempTrackingTable$room_runtime() {
        return this.useTempTrackingTable;
    }

    public final boolean inCompatibilityMode() {
        C1230x c1230x = this.connectionManager;
        if (c1230x == null) {
            C15526s.m79949m("connectionManager");
            c1230x = null;
        }
        return c1230x.m6622F() != null;
    }

    public boolean inTransaction() {
        return isOpenInternal$room_runtime() && getOpenHelper().mo75780V0().mo75795t();
    }

    public void init(C1188c c1188c) {
        InterfaceC2018i interfaceC2018iMo5312Z;
        c1188c.getClass();
        this.configuration = c1188c;
        this.useTempTrackingTable = c1188c.m6444e();
        this.connectionManager = createConnectionManager$room_runtime(c1188c);
        this.internalTracker = createInvalidationTracker();
        C1191d0.m6480b(this, c1188c);
        C1191d0.m6482d(this, c1188c);
        InterfaceC2018i interfaceC2018i = c1188c.f5521u;
        InterfaceC20877n0 interfaceC20877n0 = null;
        if (interfaceC2018i != null) {
            InterfaceC2018i.b bVarMo6504j = interfaceC2018i.mo6504j(InterfaceC2015f.f9275h1);
            bVarMo6504j.getClass();
            AbstractC20858j0 abstractC20858j0 = (AbstractC20858j0) bVarMo6504j;
            Executor executorM98052a = C20902t1.m98052a(abstractC20858j0);
            this.internalQueryExecutor = executorM98052a;
            if (executorM98052a == null) {
                C15526s.m79949m("internalQueryExecutor");
                executorM98052a = null;
            }
            this.internalTransactionExecutor = new ExecutorC1221s0(executorM98052a);
            this.coroutineScope = C20881o0.m98017a(c1188c.f5521u.mo6503f1(C20923y2.m98071a((InterfaceC20820b2) c1188c.f5521u.mo6504j(InterfaceC20820b2.f102024q1))));
            boolean zInCompatibilityMode = inCompatibilityMode();
            InterfaceC20877n0 interfaceC20877n1 = this.coroutineScope;
            if (zInCompatibilityMode) {
                if (interfaceC20877n1 == null) {
                    C15526s.m79949m("coroutineScope");
                    interfaceC20877n1 = null;
                }
                interfaceC2018iMo5312Z = interfaceC20877n1.mo5312Z().mo6503f1(abstractC20858j0.m97935z1(1));
            } else {
                if (interfaceC20877n1 == null) {
                    C15526s.m79949m("coroutineScope");
                    interfaceC20877n1 = null;
                }
                interfaceC2018iMo5312Z = interfaceC20877n1.mo5312Z();
            }
            this.transactionContext = interfaceC2018iMo5312Z;
        } else {
            this.internalQueryExecutor = c1188c.f5508h;
            this.internalTransactionExecutor = new ExecutorC1221s0(c1188c.f5509i);
            Executor executor = this.internalQueryExecutor;
            if (executor == null) {
                C15526s.m79949m("internalQueryExecutor");
                executor = null;
            }
            InterfaceC20877n0 interfaceC20877n0M98017a = C20881o0.m98017a(C20902t1.m98053b(executor).mo6503f1(C20923y2.m98072b(null, 1, null)));
            this.coroutineScope = interfaceC20877n0M98017a;
            if (interfaceC20877n0M98017a == null) {
                C15526s.m79949m("coroutineScope");
                interfaceC20877n0M98017a = null;
            }
            InterfaceC2018i interfaceC2018iMo5312Z2 = interfaceC20877n0M98017a.mo5312Z();
            Executor executor2 = this.internalTransactionExecutor;
            if (executor2 == null) {
                C15526s.m79949m("internalTransactionExecutor");
                executor2 = null;
            }
            this.transactionContext = interfaceC2018iMo5312Z2.mo6503f1(C20902t1.m98053b(executor2));
        }
        this.allowMainThreadQueries = c1188c.f5506f;
        C1230x c1230x = this.connectionManager;
        if (c1230x == null) {
            C15526s.m79949m("connectionManager");
            c1230x = null;
        }
        InterfaceC15908d interfaceC15908dM6622F = c1230x.m6622F();
        if (interfaceC15908dM6622F != null) {
            while (!(interfaceC15908dM6622F instanceof C14490l)) {
                if (!(interfaceC15908dM6622F instanceof InterfaceC1190d)) {
                    interfaceC15908dM6622F = null;
                    break;
                }
                interfaceC15908dM6622F = ((InterfaceC1190d) interfaceC15908dM6622F).mo6478g();
            }
        } else {
            interfaceC15908dM6622F = null;
            break;
        }
        C14490l c14490l = (C14490l) interfaceC15908dM6622F;
        if (c14490l != null) {
            c14490l.m75815e(c1188c);
        }
        C1230x c1230x2 = this.connectionManager;
        if (c1230x2 == null) {
            C15526s.m79949m("connectionManager");
            c1230x2 = null;
        }
        InterfaceC15908d interfaceC15908dM6622F2 = c1230x2.m6622F();
        if (interfaceC15908dM6622F2 != null) {
            while (!(interfaceC15908dM6622F2 instanceof C14484f)) {
                if (!(interfaceC15908dM6622F2 instanceof InterfaceC1190d)) {
                    interfaceC15908dM6622F2 = null;
                    break;
                }
                interfaceC15908dM6622F2 = ((InterfaceC1190d) interfaceC15908dM6622F2).mo6478g();
            }
        } else {
            interfaceC15908dM6622F2 = null;
            break;
        }
        C14484f c14484f = (C14484f) interfaceC15908dM6622F2;
        if (c14484f != null) {
            this.autoCloser = c14484f.m75781j();
            C14480b c14480bM75781j = c14484f.m75781j();
            InterfaceC20877n0 interfaceC20877n2 = this.coroutineScope;
            if (interfaceC20877n2 == null) {
                C15526s.m79949m("coroutineScope");
            } else {
                interfaceC20877n0 = interfaceC20877n2;
            }
            c14480bM75781j.m75776j(interfaceC20877n0);
            getInvalidationTracker().m6568v(c14484f.m75781j());
        }
        if (c1188c.f5510j != null) {
            if (c1188c.f5502b != null) {
                getInvalidationTracker().m6559m(c1188c.f5501a, c1188c.f5502b, c1188c.f5510j);
            } else {
                C16412h0.m82600a("Required value was null.");
            }
        }
    }

    public void internalInitInvalidationTracker(InterfaceC15907c interfaceC15907c) {
        interfaceC15907c.getClass();
        internalInitInvalidationTracker(new C16649a(interfaceC15907c));
    }

    public final boolean isMainThread$room_runtime() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        C14480b c14480b = this.autoCloser;
        if (c14480b != null) {
            return c14480b.m75778l();
        }
        C1230x c1230x = this.connectionManager;
        if (c1230x == null) {
            C15526s.m79949m("connectionManager");
            c1230x = null;
        }
        return c1230x.m6625I();
    }

    public final boolean isOpenInternal$room_runtime() {
        C14480b c14480b = this.autoCloser;
        if (c14480b != null) {
            InterfaceC15907c interfaceC15907cM75774h = c14480b.m75774h();
            if (interfaceC15907cM75774h != null) {
                return interfaceC15907cM75774h.isOpen();
            }
            return false;
        }
        C1230x c1230x = this.connectionManager;
        if (c1230x == null) {
            C15526s.m79949m("connectionManager");
            c1230x = null;
        }
        return c1230x.m6625I();
    }

    public final void performClear(boolean z10, String... strArr) {
        strArr.getClass();
        assertNotMainThread();
        assertNotSuspendingTransaction();
        C13868r.m73603a(new j(z10, strArr, null));
    }

    public Cursor query(InterfaceC15910f interfaceC15910f, CancellationSignal cancellationSignal) {
        interfaceC15910f.getClass();
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return cancellationSignal != null ? getOpenHelper().mo75780V0().mo75790M(interfaceC15910f, cancellationSignal) : getOpenHelper().mo75780V0().mo75798w0(interfaceC15910f);
    }

    public void setTransactionSuccessful() {
        getOpenHelper().mo75780V0().mo75787J();
    }

    public final void setUseTempTrackingTable$room_runtime(boolean z10) {
        this.useTempTrackingTable = z10;
    }

    public final <R> Object useConnection(boolean z10, InterfaceC16571p<? super InterfaceC1225u0, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super R> interfaceC2014e) {
        C1230x c1230x = this.connectionManager;
        if (c1230x == null) {
            C15526s.m79949m("connectionManager");
            c1230x = null;
        }
        return c1230x.m6626J(z10, interfaceC16571p, interfaceC2014e);
    }

    /* JADX INFO: renamed from: androidx.room.c0$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        public c() {
        }
    }

    public final void internalInitInvalidationTracker(InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        getInvalidationTracker().m6560n(interfaceC15633b);
    }

    public final <T> T getTypeConverter(InterfaceC15538d<T> interfaceC15538d) {
        interfaceC15538d.getClass();
        T t10 = (T) this.typeConverters.get(interfaceC15538d);
        t10.getClass();
        return t10;
    }

    public Cursor query(String str, Object[] objArr) {
        str.getClass();
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().mo75780V0().mo75798w0(new C15905a(str, objArr));
    }

    public <V> V runInTransaction(final Callable<V> callable) {
        callable.getClass();
        return (V) runInTransaction(new InterfaceC16556a() { // from class: androidx.room.a0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return AbstractC1189c0.m6448b(callable);
            }
        });
    }

    public void runInTransaction(final Runnable runnable) {
        runnable.getClass();
        runInTransaction(new InterfaceC16556a() { // from class: androidx.room.y
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return AbstractC1189c0.m6450d(runnable);
            }
        });
    }

    public final Cursor query(InterfaceC15910f interfaceC15910f) {
        interfaceC15910f.getClass();
        return query$default(this, interfaceC15910f, null, 2, null);
    }
}
