package p024b2;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.C2923a0;
import com.jieli.jl_rcsp.constant.Command;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import jo.C15099c;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15504g0;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15526s;
import kotlinx.coroutines.sync.Mutex;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p378hp.C14410g;
import p508o6.C16666h;
import p614rp.C18248r0;
import p739xn.C20220e;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20230l;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p766yo.C20842g;
import p766yo.C20916x;
import p766yo.InterfaceC20877n0;
import p766yo.InterfaceC20908v;

/* JADX INFO: renamed from: b2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1469m<T> implements InterfaceC1462f<T> {

    /* JADX INFO: renamed from: k */
    public static final a f6751k = new a(null);

    /* JADX INFO: renamed from: l */
    public static final Set<String> f6752l = new LinkedHashSet();

    /* JADX INFO: renamed from: m */
    public static final Object f6753m = new Object();

    /* JADX INFO: renamed from: a */
    public final InterfaceC16556a<File> f6754a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1467k<T> f6755b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1458b<T> f6756c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20877n0 f6757d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2026d<T> f6758e;

    /* JADX INFO: renamed from: f */
    public final String f6759f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC20227i f6760g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC2058w<AbstractC1470n<T>> f6761h;

    /* JADX INFO: renamed from: i */
    public List<? extends InterfaceC16571p<? super InterfaceC1465i<T>, ? super InterfaceC2014e<? super C20221e0>, ? extends Object>> f6762i;

    /* JADX INFO: renamed from: j */
    public final C1468l<b<T>> f6763j;

    /* JADX INFO: renamed from: b2.m$d */
    public static final class d extends AbstractC15528u implements InterfaceC16567l<Throwable, C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C1469m<T> f6770f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C1469m<T> c1469m) {
            super(1);
            this.f6770f = c1469m;
        }

        /* JADX INFO: renamed from: b */
        public final void m7805b(Throwable th2) {
            if (th2 != null) {
                this.f6770f.f6761h.setValue(new C1464h(th2));
            }
            a aVar = C1469m.f6751k;
            Object objM7799b = aVar.m7799b();
            C1469m<T> c1469m = this.f6770f;
            synchronized (objM7799b) {
                aVar.m7798a().remove(c1469m.m7788q().getAbsolutePath());
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m7805b(th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: b2.m$e */
    public static final class e extends AbstractC15528u implements InterfaceC16571p<b<T>, Throwable, C20221e0> {

        /* JADX INFO: renamed from: f */
        public static final e f6771f = new e();

        public e() {
            super(2);
        }

        /* JADX INFO: renamed from: b */
        public final void m7806b(b<T> bVar, Throwable th2) {
            bVar.getClass();
            if (bVar instanceof b.C21434b) {
                InterfaceC20908v<T> interfaceC20908vM7801a = ((b.C21434b) bVar).m7801a();
                if (th2 == null) {
                    th2 = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                interfaceC20908vM7801a.mo98055e0(th2);
            }
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ C20221e0 invoke(Object obj, Throwable th2) {
            m7806b((b) obj, th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: b2.m$f */
    @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore$actor$3", m71961f = "SingleProcessDataStore.kt", m71962l = {239, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<b<T>, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f6772h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f6773i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C1469m<T> f6774j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C1469m<T> c1469m, InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f6774j = c1469m;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            f fVar = new f(this.f6774j, interfaceC2014e);
            fVar.f6773i = obj;
            return fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        
            if (r4.f6774j.m7789r((p024b2.C1469m.b.a) r5, r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
        
            if (r4.f6774j.m7790s((p024b2.C1469m.b.C21434b) r5, r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        
            return r0;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f6772h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                b bVar = (b) this.f6773i;
                if (bVar instanceof b.a) {
                    this.f6772h = 1;
                } else if (bVar instanceof b.C21434b) {
                    this.f6772h = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b<T> bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(bVar, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: b2.m$g */
    @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore$data$1", m71961f = "SingleProcessDataStore.kt", m71962l = {117}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC2028e<? super T>, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f6775h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f6776i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C1469m<T> f6777j;

        /* JADX INFO: renamed from: b2.m$g$a */
        @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore$data$1$1", m71961f = "SingleProcessDataStore.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<AbstractC1470n<T>, InterfaceC2014e<? super Boolean>, Object> {

            /* JADX INFO: renamed from: h */
            public int f6778h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f6779i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AbstractC1470n<T> f6780j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC1470n<T> abstractC1470n, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f6780j = abstractC1470n;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f6780j, interfaceC2014e);
                aVar.f6779i = obj;
                return aVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f6778h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                AbstractC1470n<T> abstractC1470n = (AbstractC1470n) this.f6779i;
                AbstractC1470n<T> abstractC1470n2 = this.f6780j;
                boolean z10 = false;
                if (!(abstractC1470n2 instanceof C1459c) && !(abstractC1470n2 instanceof C1464h) && abstractC1470n == abstractC1470n2) {
                    z10 = true;
                }
                return C13431b.m71954a(z10);
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AbstractC1470n<T> abstractC1470n, InterfaceC2014e<? super Boolean> interfaceC2014e) {
                return ((a) create(abstractC1470n, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: b2.m$g$b */
        public static final class b implements InterfaceC2026d<T> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f6781a;

            /* JADX INFO: renamed from: b2.m$g$b$a */
            public static final class a implements InterfaceC2028e<AbstractC1470n<T>> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f6782a;

                /* JADX INFO: renamed from: b2.m$g$b$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2", m71961f = "SingleProcessDataStore.kt", m71962l = {137}, m71963m = "emit")
                public static final class C21435a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f6783h;

                    /* JADX INFO: renamed from: i */
                    public int f6784i;

                    public C21435a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f6783h = obj;
                        this.f6784i |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC2028e interfaceC2028e) {
                    this.f6782a = interfaceC2028e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p035bp.InterfaceC2028e
                public Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21435a c21435a;
                    if (interfaceC2014e instanceof C21435a) {
                        c21435a = (C21435a) interfaceC2014e;
                        int i10 = c21435a.f6784i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21435a.f6784i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21435a = new C21435a(interfaceC2014e);
                        }
                    } else {
                        c21435a = new C21435a(interfaceC2014e);
                    }
                    Object obj2 = c21435a.f6783h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21435a.f6784i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f6782a;
                        AbstractC1470n abstractC1470n = (AbstractC1470n) obj;
                        if (abstractC1470n instanceof C1466j) {
                            throw ((C1466j) abstractC1470n).m7763a();
                        }
                        if (abstractC1470n instanceof C1464h) {
                            throw ((C1464h) abstractC1470n).m7761a();
                        }
                        if (!(abstractC1470n instanceof C1459c)) {
                            if (abstractC1470n instanceof C1471o) {
                                C18248r0.m88772a("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                                return null;
                            }
                            C16666h.m83504a();
                            return null;
                        }
                        Object objM7748b = ((C1459c) abstractC1470n).m7748b();
                        c21435a.f6784i = 1;
                        if (interfaceC2028e.emit(objM7748b, c21435a) == objM10689f) {
                            return objM10689f;
                        }
                    } else {
                        if (i11 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj2);
                    }
                    return C20221e0.f100007a;
                }
            }

            public b(InterfaceC2026d interfaceC2026d) {
                this.f6781a = interfaceC2026d;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f6781a.mo1397a(new a(interfaceC2028e), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C1469m<T> c1469m, InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f6777j = c1469m;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            g gVar = new g(this.f6777j, interfaceC2014e);
            gVar.f6776i = obj;
            return gVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f6775h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f6776i;
                AbstractC1470n abstractC1470n = (AbstractC1470n) this.f6777j.f6761h.getValue();
                if (!(abstractC1470n instanceof C1459c)) {
                    this.f6777j.f6763j.m7771e(new b.a(abstractC1470n));
                }
                b bVar = new b(C2030f.m8708n(this.f6777j.f6761h, new a(abstractC1470n, null)));
                this.f6775h = 1;
                if (C2030f.m8710p(interfaceC2028e, bVar, this) == objM10689f) {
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

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC2028e, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: b2.m$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<File> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C1469m<T> f6786f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C1469m<T> c1469m) {
            super(0);
            this.f6786f = c1469m;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            File file = (File) this.f6786f.f6754a.invoke();
            String absolutePath = file.getAbsolutePath();
            a aVar = C1469m.f6751k;
            synchronized (aVar.m7799b()) {
                if (aVar.m7798a().contains(absolutePath)) {
                    throw new IllegalStateException(("There are multiple DataStores active for the same file: " + file + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                }
                Set<String> setM7798a = aVar.m7798a();
                absolutePath.getClass();
                setM7798a.add(absolutePath);
            }
            return file;
        }
    }

    /* JADX INFO: renamed from: b2.m$i */
    @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore", m71961f = "SingleProcessDataStore.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_FAV_POI_LAYER, 281, 284}, m71963m = "handleUpdate")
    public static final class i extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f6787h;

        /* JADX INFO: renamed from: i */
        public Object f6788i;

        /* JADX INFO: renamed from: j */
        public Object f6789j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f6790k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C1469m<T> f6791l;

        /* JADX INFO: renamed from: m */
        public int f6792m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C1469m<T> c1469m, InterfaceC2014e<? super i> interfaceC2014e) {
            super(interfaceC2014e);
            this.f6791l = c1469m;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f6790k = obj;
            this.f6792m |= Integer.MIN_VALUE;
            return this.f6791l.m7790s(null, this);
        }
    }

    /* JADX INFO: renamed from: b2.m$j */
    @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore", m71961f = "SingleProcessDataStore.kt", m71962l = {322, 348, 505}, m71963m = "readAndInit")
    public static final class j extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f6793h;

        /* JADX INFO: renamed from: i */
        public Object f6794i;

        /* JADX INFO: renamed from: j */
        public Object f6795j;

        /* JADX INFO: renamed from: k */
        public Object f6796k;

        /* JADX INFO: renamed from: l */
        public Object f6797l;

        /* JADX INFO: renamed from: m */
        public Object f6798m;

        /* JADX INFO: renamed from: n */
        public /* synthetic */ Object f6799n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ C1469m<T> f6800o;

        /* JADX INFO: renamed from: p */
        public int f6801p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C1469m<T> c1469m, InterfaceC2014e<? super j> interfaceC2014e) {
            super(interfaceC2014e);
            this.f6800o = c1469m;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f6799n = obj;
            this.f6801p |= Integer.MIN_VALUE;
            return this.f6800o.m7791t(this);
        }
    }

    /* JADX INFO: renamed from: b2.m$k */
    public static final class k implements InterfaceC1465i<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Mutex f6802a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C15504g0 f6803b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C15510j0<T> f6804c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C1469m<T> f6805d;

        /* JADX INFO: renamed from: b2.m$k$a */
        @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1", m71961f = "SingleProcessDataStore.kt", m71962l = {503, 337, 339}, m71963m = "updateData")
        public static final class a extends AbstractC13433d {

            /* JADX INFO: renamed from: h */
            public Object f6806h;

            /* JADX INFO: renamed from: i */
            public Object f6807i;

            /* JADX INFO: renamed from: j */
            public Object f6808j;

            /* JADX INFO: renamed from: k */
            public Object f6809k;

            /* JADX INFO: renamed from: l */
            public Object f6810l;

            /* JADX INFO: renamed from: m */
            public /* synthetic */ Object f6811m;

            /* JADX INFO: renamed from: o */
            public int f6813o;

            public a(InterfaceC2014e<? super a> interfaceC2014e) {
                super(interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) {
                this.f6811m = obj;
                this.f6813o |= Integer.MIN_VALUE;
                return k.this.mo7762a(null, this);
            }
        }

        public k(Mutex mutex, C15504g0 c15504g0, C15510j0<T> c15510j0, C1469m<T> c1469m) {
            this.f6802a = mutex;
            this.f6803b = c15504g0;
            this.f6804c = c15510j0;
            this.f6805d = c1469m;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00b9 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #0 {all -> 0x0055, blocks: (B:21:0x0051, B:36:0x00b1, B:38:0x00b9), top: B:53:0x0051 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:43:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p024b2.InterfaceC1465i
        /* JADX INFO: renamed from: a */
        public Object mo7762a(InterfaceC16571p<? super T, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super T> interfaceC2014e) throws Throwable {
            a aVar;
            Mutex mutex;
            C1469m c1469m;
            C15504g0 c15504g0;
            C15510j0<T> c15510j0;
            Mutex mutex2;
            Mutex mutex3;
            C1469m c1469m2;
            T t10;
            C15510j0<T> c15510j1;
            if (interfaceC2014e instanceof a) {
                aVar = (a) interfaceC2014e;
                int i10 = aVar.f6813o;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f6813o = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC2014e);
                }
            } else {
                aVar = new a(interfaceC2014e);
            }
            Object obj = aVar.f6811m;
            Object objM10689f = C2524c.m10689f();
            int i11 = aVar.f6813o;
            try {
                if (i11 == 0) {
                    C20234p.m95621b(obj);
                    mutex = this.f6802a;
                    C15504g0 c15504g1 = this.f6803b;
                    C15510j0<T> c15510j2 = this.f6804c;
                    c1469m = this.f6805d;
                    aVar.f6806h = interfaceC16571p;
                    aVar.f6807i = mutex;
                    aVar.f6808j = c15504g1;
                    aVar.f6809k = c15510j2;
                    aVar.f6810l = c1469m;
                    aVar.f6813o = 1;
                    if (mutex.mo73556c(null, aVar) != objM10689f) {
                        c15504g0 = c15504g1;
                        c15510j0 = c15510j2;
                    }
                    return objM10689f;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        t10 = (T) aVar.f6808j;
                        c15510j1 = (C15510j0) aVar.f6807i;
                        mutex2 = (Mutex) aVar.f6806h;
                        try {
                            C20234p.m95621b(obj);
                            c15510j1.f83335a = t10;
                            c15510j0 = c15510j1;
                            T t11 = c15510j0.f83335a;
                            mutex2.mo73557d(null);
                            return t11;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2.mo73557d(null);
                            throw th;
                        }
                    }
                    C1469m c1469m3 = (C1469m) aVar.f6808j;
                    c15510j0 = (C15510j0) aVar.f6807i;
                    mutex3 = (Mutex) aVar.f6806h;
                    try {
                        C20234p.m95621b(obj);
                        c1469m2 = c1469m3;
                        if (!C15526s.m79938b(obj, c15510j0.f83335a)) {
                            aVar.f6806h = mutex3;
                            aVar.f6807i = c15510j0;
                            aVar.f6808j = obj;
                            aVar.f6813o = 3;
                            if (c1469m2.m7797z(obj, aVar) != objM10689f) {
                                t10 = (T) obj;
                                c15510j1 = c15510j0;
                                mutex2 = mutex3;
                                c15510j1.f83335a = t10;
                                c15510j0 = c15510j1;
                            }
                            return objM10689f;
                        }
                        mutex2 = mutex3;
                        T t12 = c15510j0.f83335a;
                        mutex2.mo73557d(null);
                        return t12;
                    } catch (Throwable th3) {
                        th = th3;
                        mutex2 = mutex3;
                        mutex2.mo73557d(null);
                        throw th;
                    }
                }
                C1469m c1469m4 = (C1469m) aVar.f6810l;
                c15510j0 = (C15510j0) aVar.f6809k;
                c15504g0 = (C15504g0) aVar.f6808j;
                Mutex mutex4 = (Mutex) aVar.f6807i;
                InterfaceC16571p<? super T, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p2 = (InterfaceC16571p) aVar.f6806h;
                C20234p.m95621b(obj);
                c1469m = c1469m4;
                interfaceC16571p = interfaceC16571p2;
                mutex = mutex4;
                if (c15504g0.f83328a) {
                    throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                }
                T t13 = c15510j0.f83335a;
                aVar.f6806h = mutex;
                aVar.f6807i = c15510j0;
                aVar.f6808j = c1469m;
                aVar.f6809k = null;
                aVar.f6810l = null;
                aVar.f6813o = 2;
                Object objInvoke = interfaceC16571p.invoke(t13, aVar);
                if (objInvoke != objM10689f) {
                    mutex3 = mutex;
                    obj = objInvoke;
                    c1469m2 = c1469m;
                    if (!C15526s.m79938b(obj, c15510j0.f83335a)) {
                        aVar.f6806h = mutex3;
                        aVar.f6807i = c15510j0;
                        aVar.f6808j = obj;
                        aVar.f6813o = 3;
                        if (c1469m2.m7797z(obj, aVar) != objM10689f) {
                            t10 = (T) obj;
                            c15510j1 = c15510j0;
                            mutex2 = mutex3;
                            c15510j1.f83335a = t10;
                            c15510j0 = c15510j1;
                        }
                    } else {
                        mutex2 = mutex3;
                    }
                    T t14 = c15510j0.f83335a;
                    mutex2.mo73557d(null);
                    return t14;
                }
                return objM10689f;
            } catch (Throwable th4) {
                th = th4;
                mutex2 = mutex;
                mutex2.mo73557d(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b2.m$l */
    @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore", m71961f = "SingleProcessDataStore.kt", m71962l = {302}, m71963m = "readAndInitOrPropagateAndThrowFailure")
    public static final class l extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f6814h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f6815i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C1469m<T> f6816j;

        /* JADX INFO: renamed from: k */
        public int f6817k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C1469m<T> c1469m, InterfaceC2014e<? super l> interfaceC2014e) {
            super(interfaceC2014e);
            this.f6816j = c1469m;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f6815i = obj;
            this.f6817k |= Integer.MIN_VALUE;
            return this.f6816j.m7792u(this);
        }
    }

    /* JADX INFO: renamed from: b2.m$m */
    @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore", m71961f = "SingleProcessDataStore.kt", m71962l = {311}, m71963m = "readAndInitOrPropagateFailure")
    public static final class m extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f6818h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f6819i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C1469m<T> f6820j;

        /* JADX INFO: renamed from: k */
        public int f6821k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C1469m<T> c1469m, InterfaceC2014e<? super m> interfaceC2014e) {
            super(interfaceC2014e);
            this.f6820j = c1469m;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f6819i = obj;
            this.f6821k |= Integer.MIN_VALUE;
            return this.f6820j.m7793v(this);
        }
    }

    /* JADX INFO: renamed from: b2.m$n */
    @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore", m71961f = "SingleProcessDataStore.kt", m71962l = {381}, m71963m = "readData")
    public static final class n extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f6822h;

        /* JADX INFO: renamed from: i */
        public Object f6823i;

        /* JADX INFO: renamed from: j */
        public Object f6824j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f6825k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C1469m<T> f6826l;

        /* JADX INFO: renamed from: m */
        public int f6827m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C1469m<T> c1469m, InterfaceC2014e<? super n> interfaceC2014e) {
            super(interfaceC2014e);
            this.f6826l = c1469m;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f6825k = obj;
            this.f6827m |= Integer.MIN_VALUE;
            return this.f6826l.m7794w(this);
        }
    }

    /* JADX INFO: renamed from: b2.m$o */
    @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore", m71961f = "SingleProcessDataStore.kt", m71962l = {359, 362, 365}, m71963m = "readDataOrHandleCorruption")
    public static final class o extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f6828h;

        /* JADX INFO: renamed from: i */
        public Object f6829i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f6830j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C1469m<T> f6831k;

        /* JADX INFO: renamed from: l */
        public int f6832l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(C1469m<T> c1469m, InterfaceC2014e<? super o> interfaceC2014e) {
            super(interfaceC2014e);
            this.f6831k = c1469m;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f6830j = obj;
            this.f6832l |= Integer.MIN_VALUE;
            return this.f6831k.m7795x(this);
        }
    }

    /* JADX INFO: renamed from: b2.m$p */
    @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore", m71961f = "SingleProcessDataStore.kt", m71962l = {402, 410}, m71963m = "transformAndWrite")
    public static final class p extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f6833h;

        /* JADX INFO: renamed from: i */
        public Object f6834i;

        /* JADX INFO: renamed from: j */
        public Object f6835j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f6836k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C1469m<T> f6837l;

        /* JADX INFO: renamed from: m */
        public int f6838m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C1469m<T> c1469m, InterfaceC2014e<? super p> interfaceC2014e) {
            super(interfaceC2014e);
            this.f6837l = c1469m;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f6836k = obj;
            this.f6838m |= Integer.MIN_VALUE;
            return this.f6837l.m7796y(null, null, this);
        }
    }

    /* JADX INFO: renamed from: b2.m$q */
    @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore$transformAndWrite$newData$1", m71961f = "SingleProcessDataStore.kt", m71962l = {402}, m71963m = "invokeSuspend")
    public static final class q extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super T>, Object> {

        /* JADX INFO: renamed from: h */
        public int f6839h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16571p<T, InterfaceC2014e<? super T>, Object> f6840i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ T f6841j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(InterfaceC16571p<? super T, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, T t10, InterfaceC2014e<? super q> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f6840i = interfaceC16571p;
            this.f6841j = t10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new q(this.f6840i, this.f6841j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super T> interfaceC2014e) {
            return ((q) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f6839h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            InterfaceC16571p<T, InterfaceC2014e<? super T>, Object> interfaceC16571p = this.f6840i;
            T t10 = this.f6841j;
            this.f6839h = 1;
            Object objInvoke = interfaceC16571p.invoke(t10, this);
            return objInvoke == objM10689f ? objM10689f : objInvoke;
        }
    }

    /* JADX INFO: renamed from: b2.m$r */
    @InterfaceC13435f(m71960c = "androidx.datastore.core.SingleProcessDataStore", m71961f = "SingleProcessDataStore.kt", m71962l = {426}, m71963m = "writeData$datastore_core")
    public static final class r extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f6842h;

        /* JADX INFO: renamed from: i */
        public Object f6843i;

        /* JADX INFO: renamed from: j */
        public Object f6844j;

        /* JADX INFO: renamed from: k */
        public Object f6845k;

        /* JADX INFO: renamed from: l */
        public Object f6846l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f6847m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C1469m<T> f6848n;

        /* JADX INFO: renamed from: o */
        public int f6849o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(C1469m<T> c1469m, InterfaceC2014e<? super r> interfaceC2014e) {
            super(interfaceC2014e);
            this.f6848n = c1469m;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f6847m = obj;
            this.f6849o |= Integer.MIN_VALUE;
            return this.f6848n.m7797z(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1469m(InterfaceC16556a<? extends File> interfaceC16556a, InterfaceC1467k<T> interfaceC1467k, List<? extends InterfaceC16571p<? super InterfaceC1465i<T>, ? super InterfaceC2014e<? super C20221e0>, ? extends Object>> list, InterfaceC1458b<T> interfaceC1458b, InterfaceC20877n0 interfaceC20877n0) {
        interfaceC16556a.getClass();
        interfaceC1467k.getClass();
        list.getClass();
        interfaceC1458b.getClass();
        interfaceC20877n0.getClass();
        this.f6754a = interfaceC16556a;
        this.f6755b = interfaceC1467k;
        this.f6756c = interfaceC1458b;
        this.f6757d = interfaceC20877n0;
        this.f6758e = C2030f.m8716v(new g(this, null));
        this.f6759f = ".tmp";
        this.f6760g = C20228j.m95603a(new h(this));
        this.f6761h = C2045m0.m8759a(C1471o.f6850a);
        this.f6762i = C20771a0.m97515D0(list);
        this.f6763j = new C1468l<>(interfaceC20877n0, new d(this), e.f6771f, new f(this, null));
    }

    @Override // p024b2.InterfaceC1462f
    /* JADX INFO: renamed from: a */
    public Object mo7758a(InterfaceC16571p<? super T, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super T> interfaceC2014e) {
        InterfaceC20908v interfaceC20908vM98060b = C20916x.m98060b(null, 1, null);
        this.f6763j.m7771e(new b.C21434b(interfaceC16571p, interfaceC20908vM98060b, this.f6761h.getValue(), interfaceC2014e.getContext()));
        return interfaceC20908vM98060b.mo76751o0(interfaceC2014e);
    }

    @Override // p024b2.InterfaceC1462f
    public InterfaceC2026d<T> getData() {
        return this.f6758e;
    }

    /* JADX INFO: renamed from: p */
    public final void m7787p(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        C2923a0.m12816a(C15526s.m79944h("Unable to create parent directories of ", file));
    }

    /* JADX INFO: renamed from: q */
    public final File m7788q() {
        return (File) this.f6760g.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final Object m7789r(b.a<T> aVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        AbstractC1470n<T> value = this.f6761h.getValue();
        if (!(value instanceof C1459c)) {
            if (value instanceof C1466j) {
                if (value == aVar.m7800a()) {
                    Object objM7793v = m7793v(interfaceC2014e);
                    return objM7793v == C2524c.m10689f() ? objM7793v : C20221e0.f100007a;
                }
            } else {
                if (C15526s.m79938b(value, C1471o.f6850a)) {
                    Object objM7793v2 = m7793v(interfaceC2014e);
                    return objM7793v2 == C2524c.m10689f() ? objM7793v2 : C20221e0.f100007a;
                }
                if (value instanceof C1464h) {
                    C18248r0.m88772a("Can't read in final state.");
                    return null;
                }
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b4, code lost:
    
        if (r10 == r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [yo.v] */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r2v10, types: [b2.m] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [b2.m, b2.m<T>, java.lang.Object] */
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m7790s(b.C21434b<T> c21434b, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        i iVar;
        Object objM95611b;
        ?? r10;
        InterfaceC20908v<T> interfaceC20908vM7801a;
        ?? r11;
        Object objM7796y;
        b.C21434b<T> c21434b2;
        if (interfaceC2014e instanceof i) {
            iVar = (i) interfaceC2014e;
            int i10 = iVar.f6792m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f6792m = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, interfaceC2014e);
            }
        } else {
            iVar = new i(this, interfaceC2014e);
        }
        Object obj = iVar.f6790k;
        Object objM10689f = C2524c.m10689f();
        int i11 = iVar.f6792m;
        boolean z10 = true;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        InterfaceC20908v<T> interfaceC20908v = (InterfaceC20908v) iVar.f6789j;
                        C1469m c1469m = (C1469m) iVar.f6788i;
                        b.C21434b<T> c21434b3 = (b.C21434b) iVar.f6787h;
                        C20234p.m95621b(obj);
                        interfaceC20908vM7801a = interfaceC20908v;
                        r11 = c1469m;
                        c21434b2 = c21434b3;
                    } else if (i11 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                b.C21434b<T> c21434b4 = (b.C21434b<T>) ((InterfaceC20908v) iVar.f6787h);
                C20234p.m95621b(obj);
                c21434b = c21434b4;
                objM95611b = C20233o.m95611b(obj);
                r10 = c21434b;
                C20916x.m98061c(r10, objM95611b);
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            interfaceC20908vM7801a = c21434b.m7801a();
            try {
                C20233o.a aVar = C20233o.f100018b;
                AbstractC1470n<T> value = this.f6761h.getValue();
                if (value instanceof C1459c) {
                    InterfaceC16571p<T, InterfaceC2014e<? super T>, Object> interfaceC16571pM7804d = c21434b.m7804d();
                    InterfaceC2018i interfaceC2018iM7802b = c21434b.m7802b();
                    iVar.f6787h = interfaceC20908vM7801a;
                    iVar.f6792m = 1;
                    objM7796y = m7796y(interfaceC16571pM7804d, interfaceC2018iM7802b, iVar);
                    if (objM7796y == objM10689f) {
                    }
                    InterfaceC20908v<T> interfaceC20908v2 = interfaceC20908vM7801a;
                    obj = objM7796y;
                    c21434b = (b.C21434b<T>) interfaceC20908v2;
                    objM95611b = C20233o.m95611b(obj);
                    r10 = c21434b;
                    C20916x.m98061c(r10, objM95611b);
                    return C20221e0.f100007a;
                }
                if (!(value instanceof C1466j)) {
                    z10 = value instanceof C1471o;
                }
                if (!z10) {
                    if (value instanceof C1464h) {
                        throw ((C1464h) value).m7761a();
                    }
                    throw new C20230l();
                }
                if (value != c21434b.m7803c()) {
                    throw ((C1466j) value).m7763a();
                }
                iVar.f6787h = c21434b;
                iVar.f6788i = this;
                iVar.f6789j = interfaceC20908vM7801a;
                iVar.f6792m = 2;
                if (m7792u(iVar) != objM10689f) {
                    r11 = this;
                    c21434b2 = c21434b;
                }
                return objM10689f;
            } catch (Throwable th2) {
                th = th2;
                c21434b = interfaceC20908vM7801a;
                C20233o.a aVar2 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th));
                r10 = c21434b;
            }
            InterfaceC16571p<T, InterfaceC2014e<? super T>, Object> interfaceC16571pM7804d2 = c21434b2.m7804d();
            InterfaceC2018i interfaceC2018iM7802b2 = c21434b2.m7802b();
            iVar.f6787h = interfaceC20908vM7801a;
            iVar.f6788i = null;
            iVar.f6789j = null;
            iVar.f6792m = 3;
            objM7796y = r11.m7796y(interfaceC16571pM7804d2, interfaceC2018iM7802b2, iVar);
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x0114  */
    /* JADX WARN: Code duplicated, block: B:47:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[LOOP:0: B:34:0x00d7->B:60:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [b2.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [b2.m] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [b2.m] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r13v0, types: [b2.m, b2.m<T>, java.lang.Object] */
    /* JADX INFO: renamed from: t */
    public final Object m7791t(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        j jVar;
        Mutex mutexM75290b;
        C15510j0 c15510j0;
        ?? r10;
        C15510j0 c15510j1;
        ?? r12;
        C15510j0 c15510j2;
        k kVar;
        Iterator<T> it;
        Mutex mutex;
        C15504g0 c15504g0;
        C15504g0 c15504g1;
        ?? r11;
        C15510j0 c15510j3;
        Mutex mutex2;
        InterfaceC16571p interfaceC16571p;
        ?? r13;
        if (interfaceC2014e instanceof j) {
            jVar = (j) interfaceC2014e;
            int i10 = jVar.f6801p;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f6801p = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, interfaceC2014e);
            }
        } else {
            jVar = new j(this, interfaceC2014e);
        }
        T t10 = (T) jVar.f6799n;
        Object objM10689f = C2524c.m10689f();
        int i11 = jVar.f6801p;
        if (i11 == 0) {
            C20234p.m95621b(t10);
            if (!(C15526s.m79938b(this.f6761h.getValue(), C1471o.f6850a) || (this.f6761h.getValue() instanceof C1466j))) {
                C18248r0.m88772a("Check failed.");
                return null;
            }
            mutexM75290b = C14410g.m75290b(false, 1, null);
            c15510j0 = new C15510j0();
            jVar.f6793h = this;
            jVar.f6794i = mutexM75290b;
            jVar.f6795j = c15510j0;
            jVar.f6796k = c15510j0;
            jVar.f6801p = 1;
            t10 = (T) m7795x(jVar);
            if (t10 != objM10689f) {
                r10 = this;
                c15510j1 = c15510j0;
            }
            return objM10689f;
        }
        if (i11 == 1) {
            c15510j0 = (C15510j0) jVar.f6796k;
            c15510j1 = (C15510j0) jVar.f6795j;
            mutexM75290b = (Mutex) jVar.f6794i;
            C1469m c1469m = (C1469m) jVar.f6793h;
            C20234p.m95621b(t10);
            r10 = c1469m;
        } else {
            if (i11 == 2) {
                it = (Iterator) jVar.f6798m;
                kVar = (k) jVar.f6797l;
                c15504g0 = (C15504g0) jVar.f6796k;
                c15510j2 = (C15510j0) jVar.f6795j;
                mutex = (Mutex) jVar.f6794i;
                C1469m c1469m2 = (C1469m) jVar.f6793h;
                C20234p.m95621b(t10);
                r12 = c1469m2;
                while (it.hasNext()) {
                    interfaceC16571p = (InterfaceC16571p) it.next();
                    jVar.f6793h = r12;
                    jVar.f6794i = mutex;
                    jVar.f6795j = c15510j2;
                    jVar.f6796k = c15504g0;
                    jVar.f6797l = kVar;
                    jVar.f6798m = it;
                    jVar.f6801p = 2;
                    if (interfaceC16571p.invoke(kVar, jVar) == objM10689f) {
                        return objM10689f;
                    }
                }
                c15504g1 = c15504g0;
                c15510j1 = c15510j2;
                mutexM75290b = mutex;
                r11 = r12;
                r11.f6762i = null;
                jVar.f6793h = r11;
                jVar.f6794i = c15510j1;
                jVar.f6795j = c15504g1;
                jVar.f6796k = mutexM75290b;
                jVar.f6797l = null;
                jVar.f6798m = null;
                jVar.f6801p = 3;
                if (mutexM75290b.mo73556c(null, jVar) != objM10689f) {
                    c15510j3 = c15510j1;
                    mutex2 = mutexM75290b;
                    r13 = r11;
                }
                return objM10689f;
            }
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex2 = (Mutex) jVar.f6796k;
            c15504g1 = (C15504g0) jVar.f6795j;
            c15510j3 = (C15510j0) jVar.f6794i;
            C1469m c1469m3 = (C1469m) jVar.f6793h;
            C20234p.m95621b(t10);
            r13 = c1469m3;
        }
        try {
            c15504g1.f83328a = true;
            C20221e0 c20221e0 = C20221e0.f100007a;
            mutex2.mo73557d(null);
            InterfaceC2058w<AbstractC1470n<T>> interfaceC2058w = r13.f6761h;
            T t11 = c15510j3.f83335a;
            interfaceC2058w.setValue(new C1459c(t11, t11 != null ? t11.hashCode() : 0));
            return C20221e0.f100007a;
        } catch (Throwable th2) {
            mutex2.mo73557d(null);
            throw th2;
        }
        c15510j0.f83335a = t10;
        C15504g0 c15504g2 = new C15504g0();
        k kVar2 = new k(mutexM75290b, c15504g2, c15510j1, r10);
        List<? extends InterfaceC16571p<? super InterfaceC1465i<T>, ? super InterfaceC2014e<? super C20221e0>, ? extends Object>> list = r10.f6762i;
        if (list == null) {
            c15504g1 = c15504g2;
            r11 = r10;
        } else {
            r12 = r10;
            c15510j2 = c15510j1;
            kVar = kVar2;
            it = list.iterator();
            mutex = mutexM75290b;
            c15504g0 = c15504g2;
            while (it.hasNext()) {
                interfaceC16571p = (InterfaceC16571p) it.next();
                jVar.f6793h = r12;
                jVar.f6794i = mutex;
                jVar.f6795j = c15510j2;
                jVar.f6796k = c15504g0;
                jVar.f6797l = kVar;
                jVar.f6798m = it;
                jVar.f6801p = 2;
                if (interfaceC16571p.invoke(kVar, jVar) == objM10689f) {
                    return objM10689f;
                }
            }
            c15504g1 = c15504g0;
            c15510j1 = c15510j2;
            mutexM75290b = mutex;
            r11 = r12;
        }
        r11.f6762i = null;
        jVar.f6793h = r11;
        jVar.f6794i = c15510j1;
        jVar.f6795j = c15504g1;
        jVar.f6796k = mutexM75290b;
        jVar.f6797l = null;
        jVar.f6798m = null;
        jVar.f6801p = 3;
        if (mutexM75290b.mo73556c(null, jVar) != objM10689f) {
            c15510j3 = c15510j1;
            mutex2 = mutexM75290b;
            r13 = r11;
            c15504g1.f83328a = true;
            C20221e0 c20221e1 = C20221e0.f100007a;
            mutex2.mo73557d(null);
            InterfaceC2058w<AbstractC1470n<T>> interfaceC2058w2 = r13.f6761h;
            T t12 = c15510j3.f83335a;
            interfaceC2058w2.setValue(new C1459c(t12, t12 != null ? t12.hashCode() : 0));
            return C20221e0.f100007a;
        }
        return objM10689f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: u */
    public final Object m7792u(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        l lVar;
        C1469m c1469m;
        if (interfaceC2014e instanceof l) {
            lVar = (l) interfaceC2014e;
            int i10 = lVar.f6817k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f6817k = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(this, interfaceC2014e);
            }
        } else {
            lVar = new l(this, interfaceC2014e);
        }
        Object obj = lVar.f6815i;
        Object objM10689f = C2524c.m10689f();
        int i11 = lVar.f6817k;
        if (i11 != 0) {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c1469m = (C1469m) lVar.f6814h;
            try {
                C20234p.m95621b(obj);
                return C20221e0.f100007a;
            } catch (Throwable th2) {
                th = th2;
                c1469m.f6761h.setValue(new C1466j(th));
                throw th;
            }
        }
        C20234p.m95621b(obj);
        try {
            lVar.f6814h = this;
            lVar.f6817k = 1;
            if (m7791t(lVar) == objM10689f) {
                return objM10689f;
            }
            return C20221e0.f100007a;
        } catch (Throwable th3) {
            th = th3;
            c1469m = this;
            c1469m.f6761h.setValue(new C1466j(th));
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public final Object m7793v(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        m mVar;
        C1469m c1469m;
        if (interfaceC2014e instanceof m) {
            mVar = (m) interfaceC2014e;
            int i10 = mVar.f6821k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f6821k = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, interfaceC2014e);
            }
        } else {
            mVar = new m(this, interfaceC2014e);
        }
        Object obj = mVar.f6819i;
        Object objM10689f = C2524c.m10689f();
        int i11 = mVar.f6821k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            try {
                mVar.f6818h = this;
                mVar.f6821k = 1;
                if (m7791t(mVar) == objM10689f) {
                    return objM10689f;
                }
            } catch (Throwable th2) {
                th = th2;
                c1469m = this;
                c1469m.f6761h.setValue(new C1466j(th));
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c1469m = (C1469m) mVar.f6818h;
            try {
                C20234p.m95621b(obj);
            } catch (Throwable th3) {
                th = th3;
                c1469m.f6761h.setValue(new C1466j(th));
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [b2.m] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2, types: [b2.m$n, bo.e] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [b2.m] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileInputStream, java.io.InputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [b2.k, b2.k<T>] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: w */
    public final Object m7794w(InterfaceC2014e<? super T> interfaceC2014e) throws Throwable {
        ?? nVar;
        ?? fileInputStream;
        Throwable th2;
        ?? r10;
        if (interfaceC2014e instanceof n) {
            n nVar2 = (n) interfaceC2014e;
            int i10 = nVar2.f6827m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar2.f6827m = i10 - Integer.MIN_VALUE;
                nVar = nVar2;
            } else {
                nVar = new n(this, interfaceC2014e);
            }
        } else {
            nVar = new n(this, interfaceC2014e);
        }
        Object objMo7766c = nVar.f6825k;
        Object objM10689f = C2524c.m10689f();
        int i11 = nVar.f6827m;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th2 = (Throwable) nVar.f6824j;
                fileInputStream = (Closeable) nVar.f6823i;
                nVar = (C1469m) nVar.f6822h;
                try {
                    C20234p.m95621b(objMo7766c);
                    r10 = fileInputStream;
                    C15099c.m78093a(r10, th2);
                    return objMo7766c;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        C15099c.m78093a(fileInputStream, th);
                        throw th4;
                    }
                }
            }
            C20234p.m95621b(objMo7766c);
            try {
                fileInputStream = new FileInputStream(m7788q());
                try {
                    InterfaceC1467k<T> interfaceC1467k = this.f6755b;
                    nVar.f6822h = this;
                    nVar.f6823i = fileInputStream;
                    nVar.f6824j = null;
                    nVar.f6827m = 1;
                    objMo7766c = interfaceC1467k.mo7766c(fileInputStream, nVar);
                    if (objMo7766c == objM10689f) {
                        return objM10689f;
                    }
                    th2 = null;
                    r10 = fileInputStream;
                    C15099c.m78093a(r10, th2);
                    return objMo7766c;
                } catch (Throwable th5) {
                    th = th5;
                    nVar = this;
                    throw th;
                }
            } catch (FileNotFoundException e10) {
                e = e10;
                nVar = this;
                if (nVar.m7788q().exists()) {
                    throw e;
                }
                return nVar.f6755b.mo7764a();
            }
        } catch (FileNotFoundException e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [b2.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [b2.m] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [b2.m] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r7v0, types: [b2.m, b2.m<T>, java.lang.Object] */
    /* JADX INFO: renamed from: x */
    public final Object m7795x(InterfaceC2014e<? super T> interfaceC2014e) throws Throwable {
        o oVar;
        ?? r10;
        Object objMo7746a;
        C1457a c1457a;
        ?? r11;
        C1457a c1457a2;
        if (interfaceC2014e instanceof o) {
            oVar = (o) interfaceC2014e;
            int i10 = oVar.f6832l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f6832l = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, interfaceC2014e);
            }
        } else {
            oVar = new o(this, interfaceC2014e);
        }
        Object obj = oVar.f6830j;
        Object objM10689f = C2524c.m10689f();
        int i11 = oVar.f6832l;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            try {
                oVar.f6828h = this;
                oVar.f6832l = 1;
                Object objM7794w = m7794w(oVar);
                if (objM7794w == objM10689f) {
                    return objM10689f;
                }
                return objM7794w;
            } catch (C1457a e10) {
                e = e10;
                r10 = this;
                InterfaceC1458b<T> interfaceC1458b = r10.f6756c;
                oVar.f6828h = r10;
                oVar.f6829i = e;
                oVar.f6832l = 2;
                objMo7746a = interfaceC1458b.mo7746a(e, oVar);
                if (objMo7746a != objM10689f) {
                    ?? r12 = r10;
                    c1457a = e;
                    obj = objMo7746a;
                    r11 = r12;
                    oVar.f6828h = c1457a;
                    oVar.f6829i = obj;
                    oVar.f6832l = 3;
                    if (r11.m7797z(obj, oVar) == objM10689f) {
                        return obj;
                    }
                }
            }
        } else {
            if (i11 != 1) {
                if (i11 == 2) {
                    c1457a = (C1457a) oVar.f6829i;
                    C1469m c1469m = (C1469m) oVar.f6828h;
                    C20234p.m95621b(obj);
                    r11 = c1469m;
                    try {
                        oVar.f6828h = c1457a;
                        oVar.f6829i = obj;
                        oVar.f6832l = 3;
                        if (r11.m7797z(obj, oVar) == objM10689f) {
                            return objM10689f;
                        }
                        return obj;
                    } catch (IOException e11) {
                        e = e11;
                        c1457a2 = c1457a;
                    }
                } else {
                    if (i11 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object obj2 = oVar.f6829i;
                    c1457a2 = (C1457a) oVar.f6828h;
                    try {
                        C20234p.m95621b(obj);
                        return obj2;
                    } catch (IOException e12) {
                        e = e12;
                    }
                }
                C20220e.m95598a(c1457a2, e);
                throw c1457a2;
            }
            r10 = (C1469m) oVar.f6828h;
            try {
                C20234p.m95621b(obj);
                return obj;
            } catch (C1457a e13) {
                e = e13;
            }
        }
        InterfaceC1458b<T> interfaceC1458b2 = r10.f6756c;
        oVar.f6828h = r10;
        oVar.f6829i = e;
        oVar.f6832l = 2;
        objMo7746a = interfaceC1458b2.mo7746a(e, oVar);
        if (objMo7746a != objM10689f) {
            ?? r13 = r10;
            c1457a = e;
            obj = objMo7746a;
            r11 = r13;
            oVar.f6828h = c1457a;
            oVar.f6829i = obj;
            oVar.f6832l = 3;
            if (r11.m7797z(obj, oVar) == objM10689f) {
                return obj;
            }
        }
        return objM10689f;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: y */
    public final Object m7796y(InterfaceC16571p<? super T, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2018i interfaceC2018i, InterfaceC2014e<? super T> interfaceC2014e) throws Throwable {
        p pVar;
        C1459c c1459c;
        Object obj;
        C1469m c1469m;
        Object obj2;
        C1469m c1469m2;
        int iHashCode;
        if (interfaceC2014e instanceof p) {
            pVar = (p) interfaceC2014e;
            int i10 = pVar.f6838m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f6838m = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(this, interfaceC2014e);
            }
        } else {
            pVar = new p(this, interfaceC2014e);
        }
        Object obj3 = pVar.f6836k;
        Object objM10689f = C2524c.m10689f();
        int i11 = pVar.f6838m;
        if (i11 == 0) {
            C20234p.m95621b(obj3);
            C1459c c1459c2 = (C1459c) this.f6761h.getValue();
            c1459c2.m7747a();
            Object objM7748b = c1459c2.m7748b();
            q qVar = new q(interfaceC16571p, objM7748b, null);
            pVar.f6833h = this;
            pVar.f6834i = c1459c2;
            pVar.f6835j = objM7748b;
            pVar.f6838m = 1;
            Object objM97842g = C20842g.m97842g(interfaceC2018i, qVar, pVar);
            if (objM97842g != objM10689f) {
                c1459c = c1459c2;
                obj3 = objM97842g;
                obj = objM7748b;
                c1469m = this;
            }
            return objM10689f;
        }
        if (i11 == 1) {
            obj = pVar.f6835j;
            c1459c = (C1459c) pVar.f6834i;
            C1469m c1469m3 = (C1469m) pVar.f6833h;
            C20234p.m95621b(obj3);
            c1469m = c1469m3;
        } else {
            if (i11 != 2) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = pVar.f6834i;
            C1469m c1469m4 = (C1469m) pVar.f6833h;
            C20234p.m95621b(obj3);
            c1469m2 = c1469m4;
        }
        InterfaceC2058w<AbstractC1470n<T>> interfaceC2058w = c1469m2.f6761h;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        interfaceC2058w.setValue(new C1459c(obj2, iHashCode));
        return obj2;
        c1459c.m7747a();
        if (C15526s.m79938b(obj, obj3)) {
            return obj;
        }
        pVar.f6833h = c1469m;
        pVar.f6834i = obj3;
        pVar.f6835j = null;
        pVar.f6838m = 2;
        if (c1469m.m7797z(obj3, pVar) != objM10689f) {
            obj2 = obj3;
            c1469m2 = c1469m;
            InterfaceC2058w<AbstractC1470n<T>> interfaceC2058w2 = c1469m2.f6761h;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            interfaceC2058w2.setValue(new C1459c(obj2, iHashCode));
            return obj2;
        }
        return objM10689f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: z */
    public final Object m7797z(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        r rVar;
        Closeable closeable;
        C1469m<T> c1469m;
        FileOutputStream fileOutputStream;
        if (interfaceC2014e instanceof r) {
            rVar = (r) interfaceC2014e;
            int i10 = rVar.f6849o;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rVar.f6849o = i10 - Integer.MIN_VALUE;
            } else {
                rVar = new r(this, interfaceC2014e);
            }
        } else {
            rVar = new r(this, interfaceC2014e);
        }
        Object obj = rVar.f6847m;
        Object objM10689f = C2524c.m10689f();
        File file = rVar.f6849o;
        Throwable th2 = null;
        try {
            if (file == 0) {
                C20234p.m95621b(obj);
                m7787p(m7788q());
                file = new File(C15526s.m79944h(m7788q().getAbsolutePath(), this.f6759f));
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    InterfaceC1467k<T> interfaceC1467k = this.f6755b;
                    c cVar = new c(fileOutputStream2);
                    rVar.f6842h = this;
                    rVar.f6843i = file;
                    rVar.f6844j = fileOutputStream2;
                    rVar.f6845k = null;
                    rVar.f6846l = fileOutputStream2;
                    rVar.f6849o = 1;
                    if (interfaceC1467k.mo7765b(t10, cVar, rVar) == objM10689f) {
                        return objM10689f;
                    }
                    c1469m = this;
                    fileOutputStream = fileOutputStream2;
                    closeable = fileOutputStream;
                    file = file;
                } catch (Throwable th3) {
                    th = th3;
                    closeable = fileOutputStream2;
                    throw th;
                }
            } else {
                if (file != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fileOutputStream = (FileOutputStream) rVar.f6846l;
                th2 = (Throwable) rVar.f6845k;
                closeable = (Closeable) rVar.f6844j;
                file = (File) rVar.f6843i;
                c1469m = (C1469m) rVar.f6842h;
                try {
                    C20234p.m95621b(obj);
                    file = file;
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        throw th;
                    } catch (Throwable th5) {
                        C15099c.m78093a(closeable, th);
                        throw th5;
                    }
                }
            }
            fileOutputStream.getFD().sync();
            C20221e0 c20221e0 = C20221e0.f100007a;
            C15099c.m78093a(closeable, th2);
            if (file.renameTo(c1469m.m7788q())) {
                return C20221e0.f100007a;
            }
            throw new IOException("Unable to rename " + ((Object) file) + ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
        } catch (IOException e10) {
            if (file.exists()) {
                file.delete();
            }
            throw e10;
        }
    }

    /* JADX INFO: renamed from: b2.m$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Set<String> m7798a() {
            return C1469m.f6752l;
        }

        /* JADX INFO: renamed from: b */
        public final Object m7799b() {
            return C1469m.f6753m;
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: b2.m$b */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: b2.m$b$a */
        public static final class a<T> extends b<T> {

            /* JADX INFO: renamed from: a */
            public final AbstractC1470n<T> f6764a;

            public a(AbstractC1470n<T> abstractC1470n) {
                super(null);
                this.f6764a = abstractC1470n;
            }

            /* JADX INFO: renamed from: a */
            public AbstractC1470n<T> m7800a() {
                return this.f6764a;
            }
        }

        /* JADX INFO: renamed from: b2.m$b$b, reason: collision with other inner class name */
        public static final class C21434b<T> extends b<T> {

            /* JADX INFO: renamed from: a */
            public final InterfaceC16571p<T, InterfaceC2014e<? super T>, Object> f6765a;

            /* JADX INFO: renamed from: b */
            public final InterfaceC20908v<T> f6766b;

            /* JADX INFO: renamed from: c */
            public final AbstractC1470n<T> f6767c;

            /* JADX INFO: renamed from: d */
            public final InterfaceC2018i f6768d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C21434b(InterfaceC16571p<? super T, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC20908v<T> interfaceC20908v, AbstractC1470n<T> abstractC1470n, InterfaceC2018i interfaceC2018i) {
                super(null);
                interfaceC16571p.getClass();
                interfaceC20908v.getClass();
                interfaceC2018i.getClass();
                this.f6765a = interfaceC16571p;
                this.f6766b = interfaceC20908v;
                this.f6767c = abstractC1470n;
                this.f6768d = interfaceC2018i;
            }

            /* JADX INFO: renamed from: a */
            public final InterfaceC20908v<T> m7801a() {
                return this.f6766b;
            }

            /* JADX INFO: renamed from: b */
            public final InterfaceC2018i m7802b() {
                return this.f6768d;
            }

            /* JADX INFO: renamed from: c */
            public AbstractC1470n<T> m7803c() {
                return this.f6767c;
            }

            /* JADX INFO: renamed from: d */
            public final InterfaceC16571p<T, InterfaceC2014e<? super T>, Object> m7804d() {
                return this.f6765a;
            }
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: b2.m$c */
    public static final class c extends OutputStream {

        /* JADX INFO: renamed from: a */
        public final FileOutputStream f6769a;

        public c(FileOutputStream fileOutputStream) {
            fileOutputStream.getClass();
            this.f6769a = fileOutputStream;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f6769a.flush();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            bArr.getClass();
            this.f6769a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            this.f6769a.write(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            bArr.getClass();
            this.f6769a.write(bArr, i10, i11);
        }
    }
}
