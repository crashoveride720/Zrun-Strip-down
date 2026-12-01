package p406j5;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.AbstractC1189c0;
import androidx.room.C1191d0;
import androidx.room.C1214p;
import androidx.room.C1217q0;
import androidx.room.InterfaceC1223t0;
import androidx.room.InterfaceC1225u0;
import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.p259uc.crashsdk.export.ExitType;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import jo.C15099c;
import kotlin.jvm.internal.C15523q;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p346g5.C13868r;
import p346g5.InterfaceC13867q;
import p451l5.InterfaceC15633b;
import p474m5.InterfaceC15907c;
import p474m5.InterfaceC15910f;
import p507o5.C16649a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20842g;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: j5.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C14760d {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: j5.d$a */
    @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1", m71961f = "DBUtil.android.kt", m71962l = {PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class a<R> extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super R>, Object> {

        /* JADX INFO: renamed from: h */
        public int f80401h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC2018i f80402i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AbstractC1189c0 f80403j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f80404k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f80405l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ InterfaceC16567l<InterfaceC15633b, R> f80406m;

        /* JADX INFO: renamed from: j5.d$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1", m71961f = "DBUtil.android.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER}, m71963m = "invokeSuspend")
        public static final class C21719a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super R>, Object> {

            /* JADX INFO: renamed from: h */
            public int f80407h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AbstractC1189c0 f80408i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f80409j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f80410k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l<InterfaceC15633b, R> f80411l;

            /* JADX INFO: renamed from: j5.d$a$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1", m71961f = "DBUtil.android.kt", m71962l = {56, 57, 59, 60}, m71963m = "invokeSuspend")
            public static final class C21720a extends AbstractC13442m implements InterfaceC16571p<InterfaceC1225u0, InterfaceC2014e<? super R>, Object> {

                /* JADX INFO: renamed from: h */
                public Object f80412h;

                /* JADX INFO: renamed from: i */
                public int f80413i;

                /* JADX INFO: renamed from: j */
                public /* synthetic */ Object f80414j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f80415k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ boolean f80416l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ AbstractC1189c0 f80417m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ InterfaceC16567l f80418n;

                /* JADX INFO: renamed from: j5.d$a$a$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1$1", m71961f = "DBUtil.android.kt", m71962l = {}, m71963m = "invokeSuspend")
                public static final class C21721a extends AbstractC13442m implements InterfaceC16571p<InterfaceC1223t0<R>, InterfaceC2014e<? super R>, Object> {

                    /* JADX INFO: renamed from: h */
                    public int f80419h;

                    /* JADX INFO: renamed from: i */
                    public /* synthetic */ Object f80420i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ InterfaceC16567l f80421j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C21721a(InterfaceC2014e interfaceC2014e, InterfaceC16567l interfaceC16567l) {
                        super(2, interfaceC2014e);
                        this.f80421j = interfaceC16567l;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                        C21721a c21721a = new C21721a(interfaceC2014e, this.f80421j);
                        c21721a.f80420i = obj;
                        return c21721a;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        C2524c.m10689f();
                        if (this.f80419h != 0) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                        InterfaceC1223t0 interfaceC1223t0 = (InterfaceC1223t0) this.f80420i;
                        interfaceC1223t0.getClass();
                        return this.f80421j.invoke(((InterfaceC13867q) interfaceC1223t0).mo73577c());
                    }

                    @Override // no.InterfaceC16571p
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(InterfaceC1223t0<R> interfaceC1223t0, InterfaceC2014e<? super R> interfaceC2014e) {
                        return ((C21721a) create(interfaceC1223t0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21720a(boolean z10, boolean z11, AbstractC1189c0 abstractC1189c0, InterfaceC2014e interfaceC2014e, InterfaceC16567l interfaceC16567l) {
                    super(2, interfaceC2014e);
                    this.f80415k = z10;
                    this.f80416l = z11;
                    this.f80417m = abstractC1189c0;
                    this.f80418n = interfaceC16567l;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    C21720a c21720a = new C21720a(this.f80415k, this.f80416l, this.f80417m, interfaceC2014e, this.f80418n);
                    c21720a.f80414j = obj;
                    return c21720a;
                }

                /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[PHI: r1 r8
                  0x00a1: PHI (r1v11 androidx.room.u0) = (r1v8 androidx.room.u0), (r1v18 androidx.room.u0) binds: [B:35:0x009e, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]
                  0x00a1: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009e, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
                /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
                /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
                /* JADX WARN: Code duplicated, block: B:47:0x00c4 A[RETURN] */
                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    InterfaceC1225u0.a aVar;
                    InterfaceC1225u0 interfaceC1225u0;
                    InterfaceC1225u0 interfaceC1225u1;
                    InterfaceC1225u0.a aVar2;
                    InterfaceC1225u0 interfaceC1225u2;
                    Object objMo6612a;
                    Object obj2;
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f80413i;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC1225u0 interfaceC1225u3 = (InterfaceC1225u0) this.f80414j;
                        if (!this.f80415k) {
                            interfaceC1225u3.getClass();
                            return this.f80418n.invoke(((InterfaceC13867q) interfaceC1225u3).mo73577c());
                        }
                        boolean z10 = this.f80416l;
                        aVar = z10 ? InterfaceC1225u0.a.DEFERRED : InterfaceC1225u0.a.IMMEDIATE;
                        if (z10) {
                            interfaceC1225u0 = interfaceC1225u3;
                            C21721a c21721a = new C21721a(null, this.f80418n);
                            this.f80414j = interfaceC1225u0;
                            this.f80412h = null;
                            this.f80413i = 3;
                            obj = interfaceC1225u0.mo6613b(aVar, c21721a, this);
                            if (obj != objM10689f) {
                                if (this.f80416l) {
                                    return obj;
                                }
                                this.f80414j = obj;
                                this.f80413i = 4;
                                objMo6612a = interfaceC1225u0.mo6612a(this);
                                if (objMo6612a != objM10689f) {
                                    obj2 = obj;
                                    obj = objMo6612a;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.f80417m.getInvalidationTracker().m6564r();
                                    }
                                    return obj2;
                                }
                            }
                        } else {
                            this.f80414j = interfaceC1225u3;
                            this.f80412h = aVar;
                            this.f80413i = 1;
                            Object objMo6612a2 = interfaceC1225u3.mo6612a(this);
                            if (objMo6612a2 != objM10689f) {
                                interfaceC1225u1 = interfaceC1225u3;
                                obj = objMo6612a2;
                                aVar2 = aVar;
                            }
                        }
                        return objM10689f;
                    }
                    if (i10 == 1) {
                        aVar2 = (InterfaceC1225u0.a) this.f80412h;
                        interfaceC1225u1 = (InterfaceC1225u0) this.f80414j;
                        C20234p.m95621b(obj);
                    } else {
                        if (i10 == 2) {
                            aVar2 = (InterfaceC1225u0.a) this.f80412h;
                            interfaceC1225u2 = (InterfaceC1225u0) this.f80414j;
                            C20234p.m95621b(obj);
                            aVar = aVar2;
                            interfaceC1225u0 = interfaceC1225u2;
                            C21721a c21721a2 = new C21721a(null, this.f80418n);
                            this.f80414j = interfaceC1225u0;
                            this.f80412h = null;
                            this.f80413i = 3;
                            obj = interfaceC1225u0.mo6613b(aVar, c21721a2, this);
                            if (obj != objM10689f) {
                                if (this.f80416l) {
                                    return obj;
                                }
                                this.f80414j = obj;
                                this.f80413i = 4;
                                objMo6612a = interfaceC1225u0.mo6612a(this);
                                if (objMo6612a != objM10689f) {
                                    obj2 = obj;
                                    obj = objMo6612a;
                                }
                            }
                            return objM10689f;
                        }
                        if (i10 == 3) {
                            interfaceC1225u0 = (InterfaceC1225u0) this.f80414j;
                            C20234p.m95621b(obj);
                            if (this.f80416l) {
                                return obj;
                            }
                            this.f80414j = obj;
                            this.f80413i = 4;
                            objMo6612a = interfaceC1225u0.mo6612a(this);
                            if (objMo6612a != objM10689f) {
                                obj2 = obj;
                                obj = objMo6612a;
                            }
                            return objM10689f;
                        }
                        if (i10 != 4) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.f80414j;
                        C20234p.m95621b(obj);
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        this.f80417m.getInvalidationTracker().m6564r();
                    }
                    return obj2;
                    if (((Boolean) obj).booleanValue()) {
                        aVar = aVar2;
                        interfaceC1225u0 = interfaceC1225u1;
                        C21721a c21721a3 = new C21721a(null, this.f80418n);
                        this.f80414j = interfaceC1225u0;
                        this.f80412h = null;
                        this.f80413i = 3;
                        obj = interfaceC1225u0.mo6613b(aVar, c21721a3, this);
                        if (obj != objM10689f) {
                            if (this.f80416l) {
                                return obj;
                            }
                            this.f80414j = obj;
                            this.f80413i = 4;
                            objMo6612a = interfaceC1225u0.mo6612a(this);
                            if (objMo6612a != objM10689f) {
                                obj2 = obj;
                                obj = objMo6612a;
                                if (!((Boolean) obj).booleanValue()) {
                                    this.f80417m.getInvalidationTracker().m6564r();
                                }
                                return obj2;
                            }
                        }
                    } else {
                        C1214p invalidationTracker = this.f80417m.getInvalidationTracker();
                        this.f80414j = interfaceC1225u1;
                        this.f80412h = aVar2;
                        this.f80413i = 2;
                        if (invalidationTracker.m6570x(this) != objM10689f) {
                            interfaceC1225u2 = interfaceC1225u1;
                            aVar = aVar2;
                            interfaceC1225u0 = interfaceC1225u2;
                            C21721a c21721a4 = new C21721a(null, this.f80418n);
                            this.f80414j = interfaceC1225u0;
                            this.f80412h = null;
                            this.f80413i = 3;
                            obj = interfaceC1225u0.mo6613b(aVar, c21721a4, this);
                            if (obj != objM10689f) {
                                if (this.f80416l) {
                                    return obj;
                                }
                                this.f80414j = obj;
                                this.f80413i = 4;
                                objMo6612a = interfaceC1225u0.mo6612a(this);
                                if (objMo6612a != objM10689f) {
                                    obj2 = obj;
                                    obj = objMo6612a;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.f80417m.getInvalidationTracker().m6564r();
                                    }
                                    return obj2;
                                }
                            }
                        }
                    }
                    return objM10689f;
                }

                @Override // no.InterfaceC16571p
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC1225u0 interfaceC1225u0, InterfaceC2014e<? super R> interfaceC2014e) {
                    return ((C21720a) create(interfaceC1225u0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C21719a(AbstractC1189c0 abstractC1189c0, boolean z10, boolean z11, InterfaceC16567l<? super InterfaceC15633b, ? extends R> interfaceC16567l, InterfaceC2014e<? super C21719a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f80408i = abstractC1189c0;
                this.f80409j = z10;
                this.f80410k = z11;
                this.f80411l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new C21719a(this.f80408i, this.f80409j, this.f80410k, this.f80411l, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super R> interfaceC2014e) {
                return ((C21719a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f80407h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                boolean z10 = !(this.f80408i.inCompatibilityMode() && this.f80408i.inTransaction()) && this.f80409j;
                AbstractC1189c0 abstractC1189c0 = this.f80408i;
                boolean z11 = this.f80410k;
                C21720a c21720a = new C21720a(z10, z11, abstractC1189c0, null, this.f80411l);
                this.f80407h = 1;
                Object objUseConnection = abstractC1189c0.useConnection(z11, c21720a, this);
                return objUseConnection == objM10689f ? objM10689f : objUseConnection;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2018i interfaceC2018i, AbstractC1189c0 abstractC1189c0, boolean z10, boolean z11, InterfaceC16567l<? super InterfaceC15633b, ? extends R> interfaceC16567l, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f80402i = interfaceC2018i;
            this.f80403j = abstractC1189c0;
            this.f80404k = z10;
            this.f80405l = z11;
            this.f80406m = interfaceC16567l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new a(this.f80402i, this.f80403j, this.f80404k, this.f80405l, this.f80406m, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super R> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f80401h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            InterfaceC2018i interfaceC2018i = this.f80402i;
            C21719a c21719a = new C21719a(this.f80403j, this.f80404k, this.f80405l, this.f80406m, null);
            this.f80401h = 1;
            Object objM97842g = C20842g.m97842g(interfaceC2018i, c21719a, this);
            return objM97842g == objM10689f ? objM10689f : objM97842g;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: j5.d$b */
    @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", m71961f = "DBUtil.android.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_BASE_LAYER}, m71963m = "invokeSuspend")
    public static final class b<R> extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super R>, Object> {

        /* JADX INFO: renamed from: h */
        public int f80422h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AbstractC1189c0 f80423i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l f80424j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2014e interfaceC2014e, AbstractC1189c0 abstractC1189c0, InterfaceC16567l interfaceC16567l) {
            super(2, interfaceC2014e);
            this.f80423i = abstractC1189c0;
            this.f80424j = interfaceC16567l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b(interfaceC2014e, this.f80423i, this.f80424j);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super R> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f80422h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            AbstractC1189c0 abstractC1189c0 = this.f80423i;
            e eVar = new e(true, false, abstractC1189c0, null, this.f80424j);
            this.f80422h = 1;
            Object objUseConnection = abstractC1189c0.useConnection(false, eVar, this);
            return objUseConnection == objM10689f ? objM10689f : objUseConnection;
        }
    }

    /* JADX INFO: renamed from: j5.d$c */
    @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt", m71961f = "DBUtil.android.kt", m71962l = {ExitType.UNEXP_FOREGROUND_CRASH, BNMapObserver.EventMapView.EVENT_CLICKED_COMPASS_LAYER, BNMapObserver.EventMapView.EVENT_CLICKED_BASE_POI_LAYER, BNMapObserver.EventMapView.EVENT_CLICKED_BASE_POI_LAYER}, m71963m = "performInTransactionSuspending")
    public static final class c<R> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f80425h;

        /* JADX INFO: renamed from: i */
        public Object f80426i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f80427j;

        /* JADX INFO: renamed from: k */
        public int f80428k;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f80427j = obj;
            this.f80428k |= Integer.MIN_VALUE;
            return C14758b.m76509e(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: j5.d$d */
    @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2", m71961f = "DBUtil.android.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER}, m71963m = "invokeSuspend")
    public static final class d<R> extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super R>, Object> {

        /* JADX INFO: renamed from: h */
        public int f80429h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AbstractC1189c0 f80430i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l<InterfaceC2014e<? super R>, Object> f80431j;

        /* JADX INFO: renamed from: j5.d$d$a */
        @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1", m71961f = "DBUtil.android.kt", m71962l = {56, 57, 59, 60, 172}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC1225u0, InterfaceC2014e<? super R>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f80432h;

            /* JADX INFO: renamed from: i */
            public int f80433i;

            /* JADX INFO: renamed from: j */
            public /* synthetic */ Object f80434j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f80435k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ boolean f80436l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ AbstractC1189c0 f80437m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ InterfaceC16567l f80438n;

            /* JADX INFO: renamed from: j5.d$d$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1$1", m71961f = "DBUtil.android.kt", m71962l = {60}, m71963m = "invokeSuspend")
            public static final class C21722a extends AbstractC13442m implements InterfaceC16571p<InterfaceC1223t0<R>, InterfaceC2014e<? super R>, Object> {

                /* JADX INFO: renamed from: h */
                public int f80439h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f80440i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC16567l f80441j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21722a(InterfaceC2014e interfaceC2014e, InterfaceC16567l interfaceC16567l) {
                    super(2, interfaceC2014e);
                    this.f80441j = interfaceC16567l;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    C21722a c21722a = new C21722a(interfaceC2014e, this.f80441j);
                    c21722a.f80440i = obj;
                    return c21722a;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f80439h;
                    if (i10 != 0) {
                        if (i10 == 1) {
                            C20234p.m95621b(obj);
                            return obj;
                        }
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    InterfaceC16567l interfaceC16567l = this.f80441j;
                    this.f80439h = 1;
                    C15523q.m79930c(6);
                    Object objInvoke = interfaceC16567l.invoke(this);
                    C15523q.m79930c(7);
                    return objInvoke == objM10689f ? objM10689f : objInvoke;
                }

                @Override // no.InterfaceC16571p
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC1223t0<R> interfaceC1223t0, InterfaceC2014e<? super R> interfaceC2014e) {
                    return ((C21722a) create(interfaceC1223t0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z10, boolean z11, AbstractC1189c0 abstractC1189c0, InterfaceC2014e interfaceC2014e, InterfaceC16567l interfaceC16567l) {
                super(2, interfaceC2014e);
                this.f80435k = z10;
                this.f80436l = z11;
                this.f80437m = abstractC1189c0;
                this.f80438n = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f80435k, this.f80436l, this.f80437m, interfaceC2014e, this.f80438n);
                aVar.f80434j = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:38:0x00a7 A[PHI: r1 r9
              0x00a7: PHI (r1v12 androidx.room.u0) = (r1v9 androidx.room.u0), (r1v19 androidx.room.u0) binds: [B:36:0x00a4, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]
              0x00a7: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a4, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
            /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
            /* JADX WARN: Code duplicated, block: B:46:0x00c0  */
            /* JADX WARN: Code duplicated, block: B:48:0x00ca A[RETURN] */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
            
                if (r9.m6570x(r8) == r0) goto L51;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC1225u0.a aVar;
                InterfaceC1225u0 interfaceC1225u0;
                InterfaceC1225u0 interfaceC1225u1;
                InterfaceC1225u0.a aVar2;
                Object objMo6612a;
                Object obj2;
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f80433i;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC1225u0 interfaceC1225u2 = (InterfaceC1225u0) this.f80434j;
                    if (this.f80435k) {
                        boolean z10 = this.f80436l;
                        aVar = z10 ? InterfaceC1225u0.a.DEFERRED : InterfaceC1225u0.a.IMMEDIATE;
                        if (z10) {
                            interfaceC1225u0 = interfaceC1225u2;
                            C21722a c21722a = new C21722a(null, this.f80438n);
                            this.f80434j = interfaceC1225u0;
                            this.f80432h = null;
                            this.f80433i = 3;
                            obj = interfaceC1225u0.mo6613b(aVar, c21722a, this);
                            if (obj != objM10689f) {
                                if (!this.f80436l) {
                                    return obj;
                                }
                                this.f80434j = obj;
                                this.f80433i = 4;
                                objMo6612a = interfaceC1225u0.mo6612a(this);
                                if (objMo6612a != objM10689f) {
                                    obj2 = obj;
                                    obj = objMo6612a;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.f80437m.getInvalidationTracker().m6564r();
                                    }
                                    return obj2;
                                }
                            }
                        } else {
                            this.f80434j = interfaceC1225u2;
                            this.f80432h = aVar;
                            this.f80433i = 1;
                            Object objMo6612a2 = interfaceC1225u2.mo6612a(this);
                            if (objMo6612a2 != objM10689f) {
                                InterfaceC1225u0.a aVar3 = aVar;
                                interfaceC1225u1 = interfaceC1225u2;
                                obj = objMo6612a2;
                                aVar2 = aVar3;
                            }
                        }
                    } else {
                        InterfaceC16567l interfaceC16567l = this.f80438n;
                        this.f80433i = 5;
                        C15523q.m79930c(6);
                        Object objInvoke = interfaceC16567l.invoke(this);
                        C15523q.m79930c(7);
                        if (objInvoke != objM10689f) {
                            return objInvoke;
                        }
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    aVar2 = (InterfaceC1225u0.a) this.f80432h;
                    interfaceC1225u1 = (InterfaceC1225u0) this.f80434j;
                    C20234p.m95621b(obj);
                } else {
                    if (i10 == 2) {
                        aVar2 = (InterfaceC1225u0.a) this.f80432h;
                        interfaceC1225u1 = (InterfaceC1225u0) this.f80434j;
                        C20234p.m95621b(obj);
                        InterfaceC1225u0 interfaceC1225u3 = interfaceC1225u1;
                        aVar = aVar2;
                        interfaceC1225u0 = interfaceC1225u3;
                        C21722a c21722a2 = new C21722a(null, this.f80438n);
                        this.f80434j = interfaceC1225u0;
                        this.f80432h = null;
                        this.f80433i = 3;
                        obj = interfaceC1225u0.mo6613b(aVar, c21722a2, this);
                        if (obj != objM10689f) {
                            if (!this.f80436l) {
                                return obj;
                            }
                            this.f80434j = obj;
                            this.f80433i = 4;
                            objMo6612a = interfaceC1225u0.mo6612a(this);
                            if (objMo6612a != objM10689f) {
                                obj2 = obj;
                                obj = objMo6612a;
                            }
                        }
                        return objM10689f;
                    }
                    if (i10 == 3) {
                        interfaceC1225u0 = (InterfaceC1225u0) this.f80434j;
                        C20234p.m95621b(obj);
                        if (!this.f80436l) {
                            return obj;
                        }
                        this.f80434j = obj;
                        this.f80433i = 4;
                        objMo6612a = interfaceC1225u0.mo6612a(this);
                        if (objMo6612a != objM10689f) {
                            obj2 = obj;
                            obj = objMo6612a;
                        }
                        return objM10689f;
                    }
                    if (i10 != 4) {
                        if (i10 == 5) {
                            C20234p.m95621b(obj);
                            return obj;
                        }
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = this.f80434j;
                    C20234p.m95621b(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    this.f80437m.getInvalidationTracker().m6564r();
                }
                return obj2;
                if (!((Boolean) obj).booleanValue()) {
                    C1214p invalidationTracker = this.f80437m.getInvalidationTracker();
                    this.f80434j = interfaceC1225u1;
                    this.f80432h = aVar2;
                    this.f80433i = 2;
                }
                InterfaceC1225u0 interfaceC1225u4 = interfaceC1225u1;
                aVar = aVar2;
                interfaceC1225u0 = interfaceC1225u4;
                C21722a c21722a3 = new C21722a(null, this.f80438n);
                this.f80434j = interfaceC1225u0;
                this.f80432h = null;
                this.f80433i = 3;
                obj = interfaceC1225u0.mo6613b(aVar, c21722a3, this);
                if (obj != objM10689f) {
                    if (!this.f80436l) {
                        return obj;
                    }
                    this.f80434j = obj;
                    this.f80433i = 4;
                    objMo6612a = interfaceC1225u0.mo6612a(this);
                    if (objMo6612a != objM10689f) {
                        obj2 = obj;
                        obj = objMo6612a;
                        if (!((Boolean) obj).booleanValue()) {
                            this.f80437m.getInvalidationTracker().m6564r();
                        }
                        return obj2;
                    }
                }
                return objM10689f;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC1225u0 interfaceC1225u0, InterfaceC2014e<? super R> interfaceC2014e) {
                return ((a) create(interfaceC1225u0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(AbstractC1189c0 abstractC1189c0, InterfaceC16567l<? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16567l, InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f80430i = abstractC1189c0;
            this.f80431j = interfaceC16567l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new d(this.f80430i, this.f80431j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f80429h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            AbstractC1189c0 abstractC1189c0 = this.f80430i;
            a aVar = new a(true, false, abstractC1189c0, null, this.f80431j);
            this.f80429h = 1;
            Object objUseConnection = abstractC1189c0.useConnection(false, aVar, this);
            return objUseConnection == objM10689f ? objM10689f : objUseConnection;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super R> interfaceC2014e) {
            return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: j5.d$e */
    @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1", m71961f = "DBUtil.android.kt", m71962l = {56, 57, 59, 60, 172}, m71963m = "invokeSuspend")
    public static final class e<R> extends AbstractC13442m implements InterfaceC16571p<InterfaceC1225u0, InterfaceC2014e<? super R>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f80442h;

        /* JADX INFO: renamed from: i */
        public int f80443i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f80444j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f80445k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f80446l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ AbstractC1189c0 f80447m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ InterfaceC16567l f80448n;

        /* JADX INFO: renamed from: j5.d$e$a */
        @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1$1", m71961f = "DBUtil.android.kt", m71962l = {60}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC1223t0<R>, InterfaceC2014e<? super R>, Object> {

            /* JADX INFO: renamed from: h */
            public int f80449h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f80450i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC16567l f80451j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC2014e interfaceC2014e, InterfaceC16567l interfaceC16567l) {
                super(2, interfaceC2014e);
                this.f80451j = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(interfaceC2014e, this.f80451j);
                aVar.f80450i = obj;
                return aVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f80449h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC16567l interfaceC16567l = this.f80451j;
                this.f80449h = 1;
                C15523q.m79930c(6);
                Object objInvoke = interfaceC16567l.invoke(this);
                C15523q.m79930c(7);
                return objInvoke == objM10689f ? objM10689f : objInvoke;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC1223t0<R> interfaceC1223t0, InterfaceC2014e<? super R> interfaceC2014e) {
                return ((a) create(interfaceC1223t0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z10, boolean z11, AbstractC1189c0 abstractC1189c0, InterfaceC2014e interfaceC2014e, InterfaceC16567l interfaceC16567l) {
            super(2, interfaceC2014e);
            this.f80445k = z10;
            this.f80446l = z11;
            this.f80447m = abstractC1189c0;
            this.f80448n = interfaceC16567l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            e eVar = new e(this.f80445k, this.f80446l, this.f80447m, interfaceC2014e, this.f80448n);
            eVar.f80444j = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00a7 A[PHI: r1 r9
          0x00a7: PHI (r1v12 androidx.room.u0) = (r1v9 androidx.room.u0), (r1v19 androidx.room.u0) binds: [B:36:0x00a4, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]
          0x00a7: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a4, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:46:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:48:0x00ca A[RETURN] */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
        
            if (r9.m6570x(r8) == r0) goto L51;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC1225u0.a aVar;
            InterfaceC1225u0 interfaceC1225u0;
            InterfaceC1225u0 interfaceC1225u1;
            InterfaceC1225u0.a aVar2;
            Object objMo6612a;
            Object obj2;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f80443i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC1225u0 interfaceC1225u2 = (InterfaceC1225u0) this.f80444j;
                if (this.f80445k) {
                    boolean z10 = this.f80446l;
                    aVar = z10 ? InterfaceC1225u0.a.DEFERRED : InterfaceC1225u0.a.IMMEDIATE;
                    if (z10) {
                        interfaceC1225u0 = interfaceC1225u2;
                        a aVar3 = new a(null, this.f80448n);
                        this.f80444j = interfaceC1225u0;
                        this.f80442h = null;
                        this.f80443i = 3;
                        obj = interfaceC1225u0.mo6613b(aVar, aVar3, this);
                        if (obj != objM10689f) {
                            if (!this.f80446l) {
                                return obj;
                            }
                            this.f80444j = obj;
                            this.f80443i = 4;
                            objMo6612a = interfaceC1225u0.mo6612a(this);
                            if (objMo6612a != objM10689f) {
                                obj2 = obj;
                                obj = objMo6612a;
                                if (!((Boolean) obj).booleanValue()) {
                                    this.f80447m.getInvalidationTracker().m6564r();
                                }
                                return obj2;
                            }
                        }
                    } else {
                        this.f80444j = interfaceC1225u2;
                        this.f80442h = aVar;
                        this.f80443i = 1;
                        Object objMo6612a2 = interfaceC1225u2.mo6612a(this);
                        if (objMo6612a2 != objM10689f) {
                            InterfaceC1225u0.a aVar4 = aVar;
                            interfaceC1225u1 = interfaceC1225u2;
                            obj = objMo6612a2;
                            aVar2 = aVar4;
                        }
                    }
                } else {
                    InterfaceC16567l interfaceC16567l = this.f80448n;
                    this.f80443i = 5;
                    C15523q.m79930c(6);
                    Object objInvoke = interfaceC16567l.invoke(this);
                    C15523q.m79930c(7);
                    if (objInvoke != objM10689f) {
                        return objInvoke;
                    }
                }
                return objM10689f;
            }
            if (i10 == 1) {
                aVar2 = (InterfaceC1225u0.a) this.f80442h;
                interfaceC1225u1 = (InterfaceC1225u0) this.f80444j;
                C20234p.m95621b(obj);
            } else {
                if (i10 == 2) {
                    aVar2 = (InterfaceC1225u0.a) this.f80442h;
                    interfaceC1225u1 = (InterfaceC1225u0) this.f80444j;
                    C20234p.m95621b(obj);
                    InterfaceC1225u0 interfaceC1225u3 = interfaceC1225u1;
                    aVar = aVar2;
                    interfaceC1225u0 = interfaceC1225u3;
                    a aVar5 = new a(null, this.f80448n);
                    this.f80444j = interfaceC1225u0;
                    this.f80442h = null;
                    this.f80443i = 3;
                    obj = interfaceC1225u0.mo6613b(aVar, aVar5, this);
                    if (obj != objM10689f) {
                        if (!this.f80446l) {
                            return obj;
                        }
                        this.f80444j = obj;
                        this.f80443i = 4;
                        objMo6612a = interfaceC1225u0.mo6612a(this);
                        if (objMo6612a != objM10689f) {
                            obj2 = obj;
                            obj = objMo6612a;
                        }
                    }
                    return objM10689f;
                }
                if (i10 == 3) {
                    interfaceC1225u0 = (InterfaceC1225u0) this.f80444j;
                    C20234p.m95621b(obj);
                    if (!this.f80446l) {
                        return obj;
                    }
                    this.f80444j = obj;
                    this.f80443i = 4;
                    objMo6612a = interfaceC1225u0.mo6612a(this);
                    if (objMo6612a != objM10689f) {
                        obj2 = obj;
                        obj = objMo6612a;
                    }
                    return objM10689f;
                }
                if (i10 != 4) {
                    if (i10 == 5) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj2 = this.f80444j;
                C20234p.m95621b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.f80447m.getInvalidationTracker().m6564r();
            }
            return obj2;
            if (!((Boolean) obj).booleanValue()) {
                C1214p invalidationTracker = this.f80447m.getInvalidationTracker();
                this.f80444j = interfaceC1225u1;
                this.f80442h = aVar2;
                this.f80443i = 2;
            }
            InterfaceC1225u0 interfaceC1225u4 = interfaceC1225u1;
            aVar = aVar2;
            interfaceC1225u0 = interfaceC1225u4;
            a aVar6 = new a(null, this.f80448n);
            this.f80444j = interfaceC1225u0;
            this.f80442h = null;
            this.f80443i = 3;
            obj = interfaceC1225u0.mo6613b(aVar, aVar6, this);
            if (obj != objM10689f) {
                if (!this.f80446l) {
                    return obj;
                }
                this.f80444j = obj;
                this.f80443i = 4;
                objMo6612a = interfaceC1225u0.mo6612a(this);
                if (objMo6612a != objM10689f) {
                    obj2 = obj;
                    obj = objMo6612a;
                    if (!((Boolean) obj).booleanValue()) {
                        this.f80447m.getInvalidationTracker().m6564r();
                    }
                    return obj2;
                }
            }
            return objM10689f;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1225u0 interfaceC1225u0, InterfaceC2014e<? super R> interfaceC2014e) {
            return ((e) create(interfaceC1225u0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: j5.d$f */
    @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", m71961f = "DBUtil.android.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_BASE_LAYER}, m71963m = "invokeSuspend")
    public static final class f<R> extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super R>, Object> {

        /* JADX INFO: renamed from: h */
        public int f80452h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AbstractC1189c0 f80453i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f80454j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f80455k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC16567l f80456l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC2014e interfaceC2014e, AbstractC1189c0 abstractC1189c0, boolean z10, boolean z11, InterfaceC16567l interfaceC16567l) {
            super(2, interfaceC2014e);
            this.f80453i = abstractC1189c0;
            this.f80454j = z10;
            this.f80455k = z11;
            this.f80456l = interfaceC16567l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new f(interfaceC2014e, this.f80453i, this.f80454j, this.f80455k, this.f80456l);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super R> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f80452h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            AbstractC1189c0 abstractC1189c0 = this.f80453i;
            boolean z10 = this.f80454j;
            h hVar = new h(this.f80455k, z10, abstractC1189c0, null, this.f80456l);
            this.f80452h = 1;
            Object objUseConnection = abstractC1189c0.useConnection(z10, hVar, this);
            return objUseConnection == objM10689f ? objM10689f : objUseConnection;
        }
    }

    /* JADX INFO: renamed from: j5.d$g */
    @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt", m71961f = "DBUtil.android.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_COMPASS_LAYER, BNMapObserver.EventMapView.EVENT_CLICKED_BASE_POI_LAYER, BNMapObserver.EventMapView.EVENT_CLICKED_BASE_POI_LAYER}, m71963m = "performSuspending")
    public static final class g<R> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f80457h;

        /* JADX INFO: renamed from: i */
        public Object f80458i;

        /* JADX INFO: renamed from: j */
        public boolean f80459j;

        /* JADX INFO: renamed from: k */
        public boolean f80460k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f80461l;

        /* JADX INFO: renamed from: m */
        public int f80462m;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f80461l = obj;
            this.f80462m |= Integer.MIN_VALUE;
            return C14758b.m76510f(null, false, false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: j5.d$h */
    @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1", m71961f = "DBUtil.android.kt", m71962l = {56, 57, 59, 60}, m71963m = "invokeSuspend")
    public static final class h<R> extends AbstractC13442m implements InterfaceC16571p<InterfaceC1225u0, InterfaceC2014e<? super R>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f80463h;

        /* JADX INFO: renamed from: i */
        public int f80464i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f80465j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f80466k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f80467l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ AbstractC1189c0 f80468m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ InterfaceC16567l f80469n;

        /* JADX INFO: renamed from: j5.d$h$a */
        @InterfaceC13435f(m71960c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$1", m71961f = "DBUtil.android.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC1223t0<R>, InterfaceC2014e<? super R>, Object> {

            /* JADX INFO: renamed from: h */
            public int f80470h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f80471i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC16567l f80472j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC2014e interfaceC2014e, InterfaceC16567l interfaceC16567l) {
                super(2, interfaceC2014e);
                this.f80472j = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(interfaceC2014e, this.f80472j);
                aVar.f80471i = obj;
                return aVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f80470h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC1223t0 interfaceC1223t0 = (InterfaceC1223t0) this.f80471i;
                interfaceC1223t0.getClass();
                return this.f80472j.invoke(((InterfaceC13867q) interfaceC1223t0).mo73577c());
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC1223t0<R> interfaceC1223t0, InterfaceC2014e<? super R> interfaceC2014e) {
                return ((a) create(interfaceC1223t0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z10, boolean z11, AbstractC1189c0 abstractC1189c0, InterfaceC2014e interfaceC2014e, InterfaceC16567l interfaceC16567l) {
            super(2, interfaceC2014e);
            this.f80466k = z10;
            this.f80467l = z11;
            this.f80468m = abstractC1189c0;
            this.f80469n = interfaceC16567l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            h hVar = new h(this.f80466k, this.f80467l, this.f80468m, interfaceC2014e, this.f80469n);
            hVar.f80465j = obj;
            return hVar;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[PHI: r1 r8
          0x00a1: PHI (r1v11 androidx.room.u0) = (r1v8 androidx.room.u0), (r1v18 androidx.room.u0) binds: [B:35:0x009e, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]
          0x00a1: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009e, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:47:0x00c4 A[RETURN] */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC1225u0.a aVar;
            InterfaceC1225u0 interfaceC1225u0;
            InterfaceC1225u0 interfaceC1225u1;
            InterfaceC1225u0.a aVar2;
            InterfaceC1225u0 interfaceC1225u2;
            Object objMo6612a;
            Object obj2;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f80464i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC1225u0 interfaceC1225u3 = (InterfaceC1225u0) this.f80465j;
                if (!this.f80466k) {
                    interfaceC1225u3.getClass();
                    return this.f80469n.invoke(((InterfaceC13867q) interfaceC1225u3).mo73577c());
                }
                boolean z10 = this.f80467l;
                aVar = z10 ? InterfaceC1225u0.a.DEFERRED : InterfaceC1225u0.a.IMMEDIATE;
                if (z10) {
                    interfaceC1225u0 = interfaceC1225u3;
                    a aVar3 = new a(null, this.f80469n);
                    this.f80465j = interfaceC1225u0;
                    this.f80463h = null;
                    this.f80464i = 3;
                    obj = interfaceC1225u0.mo6613b(aVar, aVar3, this);
                    if (obj != objM10689f) {
                        if (this.f80467l) {
                            return obj;
                        }
                        this.f80465j = obj;
                        this.f80464i = 4;
                        objMo6612a = interfaceC1225u0.mo6612a(this);
                        if (objMo6612a != objM10689f) {
                            obj2 = obj;
                            obj = objMo6612a;
                            if (!((Boolean) obj).booleanValue()) {
                                this.f80468m.getInvalidationTracker().m6564r();
                            }
                            return obj2;
                        }
                    }
                } else {
                    this.f80465j = interfaceC1225u3;
                    this.f80463h = aVar;
                    this.f80464i = 1;
                    Object objMo6612a2 = interfaceC1225u3.mo6612a(this);
                    if (objMo6612a2 != objM10689f) {
                        interfaceC1225u1 = interfaceC1225u3;
                        obj = objMo6612a2;
                        aVar2 = aVar;
                    }
                }
                return objM10689f;
            }
            if (i10 == 1) {
                aVar2 = (InterfaceC1225u0.a) this.f80463h;
                interfaceC1225u1 = (InterfaceC1225u0) this.f80465j;
                C20234p.m95621b(obj);
            } else {
                if (i10 == 2) {
                    aVar2 = (InterfaceC1225u0.a) this.f80463h;
                    interfaceC1225u2 = (InterfaceC1225u0) this.f80465j;
                    C20234p.m95621b(obj);
                    aVar = aVar2;
                    interfaceC1225u0 = interfaceC1225u2;
                    a aVar4 = new a(null, this.f80469n);
                    this.f80465j = interfaceC1225u0;
                    this.f80463h = null;
                    this.f80464i = 3;
                    obj = interfaceC1225u0.mo6613b(aVar, aVar4, this);
                    if (obj != objM10689f) {
                        if (this.f80467l) {
                            return obj;
                        }
                        this.f80465j = obj;
                        this.f80464i = 4;
                        objMo6612a = interfaceC1225u0.mo6612a(this);
                        if (objMo6612a != objM10689f) {
                            obj2 = obj;
                            obj = objMo6612a;
                        }
                    }
                    return objM10689f;
                }
                if (i10 == 3) {
                    interfaceC1225u0 = (InterfaceC1225u0) this.f80465j;
                    C20234p.m95621b(obj);
                    if (this.f80467l) {
                        return obj;
                    }
                    this.f80465j = obj;
                    this.f80464i = 4;
                    objMo6612a = interfaceC1225u0.mo6612a(this);
                    if (objMo6612a != objM10689f) {
                        obj2 = obj;
                        obj = objMo6612a;
                    }
                    return objM10689f;
                }
                if (i10 != 4) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj2 = this.f80465j;
                C20234p.m95621b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.f80468m.getInvalidationTracker().m6564r();
            }
            return obj2;
            if (((Boolean) obj).booleanValue()) {
                aVar = aVar2;
                interfaceC1225u0 = interfaceC1225u1;
                a aVar5 = new a(null, this.f80469n);
                this.f80465j = interfaceC1225u0;
                this.f80463h = null;
                this.f80464i = 3;
                obj = interfaceC1225u0.mo6613b(aVar, aVar5, this);
                if (obj != objM10689f) {
                    if (this.f80467l) {
                        return obj;
                    }
                    this.f80465j = obj;
                    this.f80464i = 4;
                    objMo6612a = interfaceC1225u0.mo6612a(this);
                    if (objMo6612a != objM10689f) {
                        obj2 = obj;
                        obj = objMo6612a;
                        if (!((Boolean) obj).booleanValue()) {
                            this.f80468m.getInvalidationTracker().m6564r();
                        }
                        return obj2;
                    }
                }
            } else {
                C1214p invalidationTracker = this.f80468m.getInvalidationTracker();
                this.f80465j = interfaceC1225u1;
                this.f80463h = aVar2;
                this.f80464i = 2;
                if (invalidationTracker.m6570x(this) != objM10689f) {
                    interfaceC1225u2 = interfaceC1225u1;
                    aVar = aVar2;
                    interfaceC1225u0 = interfaceC1225u2;
                    a aVar6 = new a(null, this.f80469n);
                    this.f80465j = interfaceC1225u0;
                    this.f80463h = null;
                    this.f80464i = 3;
                    obj = interfaceC1225u0.mo6613b(aVar, aVar6, this);
                    if (obj != objM10689f) {
                        if (this.f80467l) {
                            return obj;
                        }
                        this.f80465j = obj;
                        this.f80464i = 4;
                        objMo6612a = interfaceC1225u0.mo6612a(this);
                        if (objMo6612a != objM10689f) {
                            obj2 = obj;
                            obj = objMo6612a;
                            if (!((Boolean) obj).booleanValue()) {
                                this.f80468m.getInvalidationTracker().m6564r();
                            }
                            return obj2;
                        }
                    }
                }
            }
            return objM10689f;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1225u0 interfaceC1225u0, InterfaceC2014e<? super R> interfaceC2014e) {
            return ((h) create(interfaceC1225u0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m76514a(InterfaceC15907c interfaceC15907c) {
        interfaceC15907c.getClass();
        C14758b.m76505a(new C16649a(interfaceC15907c));
    }

    /* JADX INFO: renamed from: b */
    public static final Object m76515b(AbstractC1189c0 abstractC1189c0, boolean z10, InterfaceC2014e<? super InterfaceC2018i> interfaceC2014e) {
        C1217q0 c1217q0 = (C1217q0) interfaceC2014e.getContext().mo6504j(C1217q0.f5668b);
        InterfaceC2018i interfaceC2018iM6590a = c1217q0 != null ? c1217q0.m6590a() : null;
        if (abstractC1189c0.inCompatibilityMode()) {
            if (interfaceC2018iM6590a != null) {
                return abstractC1189c0.getQueryContext().mo6503f1(interfaceC2018iM6590a);
            }
            return z10 ? abstractC1189c0.getTransactionContext$room_runtime() : abstractC1189c0.getQueryContext();
        }
        InterfaceC2018i queryContext = abstractC1189c0.getQueryContext();
        if (interfaceC2018iM6590a == null) {
            interfaceC2018iM6590a = C2019j.f9277a;
        }
        return queryContext.mo6503f1(interfaceC2018iM6590a);
    }

    /* JADX INFO: renamed from: c */
    public static final <R> R m76516c(AbstractC1189c0 abstractC1189c0, boolean z10, boolean z11, InterfaceC16567l<? super InterfaceC15633b, ? extends R> interfaceC16567l) {
        abstractC1189c0.getClass();
        interfaceC16567l.getClass();
        abstractC1189c0.assertNotMainThread();
        abstractC1189c0.assertNotSuspendingTransaction();
        InterfaceC2018i interfaceC2018i = abstractC1189c0.getSuspendingTransactionContext().get();
        if (interfaceC2018i == null) {
            interfaceC2018i = C2019j.f9277a;
        }
        return (R) C13868r.m73603a(new a(interfaceC2018i, abstractC1189c0, z11, z10, interfaceC16567l, null));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: d */
    public static final <R> Object m76517d(AbstractC1189c0 abstractC1189c0, InterfaceC16567l<? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16567l, InterfaceC2014e<? super R> interfaceC2014e) throws Throwable {
        c cVar;
        AbstractC1189c0 abstractC1189c1;
        InterfaceC16567l<? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16567l2;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i10 = cVar.f80428k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f80428k = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2014e);
            }
        } else {
            cVar = new c(interfaceC2014e);
        }
        c cVar2 = cVar;
        Object objM76507c = cVar2.f80427j;
        Object objM10689f = C2524c.m10689f();
        int i11 = cVar2.f80428k;
        if (i11 == 0) {
            C20234p.m95621b(objM76507c);
            if (abstractC1189c0.inCompatibilityMode()) {
                d dVar = new d(abstractC1189c0, interfaceC16567l, null);
                cVar2.f80428k = 1;
                Object objM6483e = C1191d0.m6483e(abstractC1189c0, dVar, cVar2);
                if (objM6483e != objM10689f) {
                    return objM6483e;
                }
            } else if (abstractC1189c0.inCompatibilityMode() && abstractC1189c0.isOpenInternal$room_runtime() && abstractC1189c0.inTransaction()) {
                e eVar = new e(true, false, abstractC1189c0, null, interfaceC16567l);
                cVar2.f80428k = 2;
                Object objUseConnection = abstractC1189c0.useConnection(false, eVar, cVar2);
                if (objUseConnection != objM10689f) {
                    return objUseConnection;
                }
            } else {
                cVar2.f80425h = abstractC1189c0;
                cVar2.f80426i = interfaceC16567l;
                cVar2.f80428k = 3;
                objM76507c = C14758b.m76507c(abstractC1189c0, true, cVar2);
                if (objM76507c != objM10689f) {
                    abstractC1189c1 = abstractC1189c0;
                    interfaceC16567l2 = interfaceC16567l;
                }
            }
        }
        if (i11 == 1) {
            C20234p.m95621b(objM76507c);
            return objM76507c;
        }
        if (i11 == 2) {
            C20234p.m95621b(objM76507c);
            return objM76507c;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                C20234p.m95621b(objM76507c);
                return objM76507c;
            }
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        interfaceC16567l2 = (InterfaceC16567l) cVar2.f80426i;
        abstractC1189c1 = (AbstractC1189c0) cVar2.f80425h;
        C20234p.m95621b(objM76507c);
        b bVar = new b(null, abstractC1189c1, interfaceC16567l2);
        cVar2.f80425h = null;
        cVar2.f80426i = null;
        cVar2.f80428k = 4;
        Object objM97842g = C20842g.m97842g((InterfaceC2018i) objM76507c, bVar, cVar2);
        return objM97842g == objM10689f ? objM10689f : objM97842g;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: e */
    public static final <R> Object m76518e(AbstractC1189c0 abstractC1189c0, boolean z10, boolean z11, InterfaceC16567l<? super InterfaceC15633b, ? extends R> interfaceC16567l, InterfaceC2014e<? super R> interfaceC2014e) throws Throwable {
        g gVar;
        AbstractC1189c0 abstractC1189c1;
        boolean z12;
        InterfaceC16567l<? super InterfaceC15633b, ? extends R> interfaceC16567l2;
        if (interfaceC2014e instanceof g) {
            gVar = (g) interfaceC2014e;
            int i10 = gVar.f80462m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f80462m = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC2014e);
            }
        } else {
            gVar = new g(interfaceC2014e);
        }
        g gVar2 = gVar;
        Object obj = gVar2.f80461l;
        Object objM10689f = C2524c.m10689f();
        int i11 = gVar2.f80462m;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            if (abstractC1189c0.inCompatibilityMode() && abstractC1189c0.isOpenInternal$room_runtime() && abstractC1189c0.inTransaction()) {
                h hVar = new h(z11, z10, abstractC1189c0, null, interfaceC16567l);
                gVar2.f80462m = 1;
                Object objUseConnection = abstractC1189c0.useConnection(z10, hVar, gVar2);
                if (objUseConnection != objM10689f) {
                    return objUseConnection;
                }
            } else {
                gVar2.f80457h = abstractC1189c0;
                gVar2.f80458i = interfaceC16567l;
                gVar2.f80459j = z10;
                gVar2.f80460k = z11;
                gVar2.f80462m = 2;
                Object objM76507c = C14758b.m76507c(abstractC1189c0, z11, gVar2);
                if (objM76507c != objM10689f) {
                    abstractC1189c1 = abstractC1189c0;
                    obj = objM76507c;
                    z12 = z11;
                    interfaceC16567l2 = interfaceC16567l;
                }
            }
        }
        if (i11 == 1) {
            C20234p.m95621b(obj);
            return obj;
        }
        if (i11 != 2) {
            if (i11 == 3) {
                C20234p.m95621b(obj);
                return obj;
            }
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z13 = gVar2.f80460k;
        z10 = gVar2.f80459j;
        InterfaceC16567l<? super InterfaceC15633b, ? extends R> interfaceC16567l3 = (InterfaceC16567l) gVar2.f80458i;
        AbstractC1189c0 abstractC1189c2 = (AbstractC1189c0) gVar2.f80457h;
        C20234p.m95621b(obj);
        z12 = z13;
        interfaceC16567l2 = interfaceC16567l3;
        abstractC1189c1 = abstractC1189c2;
        f fVar = new f(null, abstractC1189c1, z10, z12, interfaceC16567l2);
        gVar2.f80457h = null;
        gVar2.f80458i = null;
        gVar2.f80462m = 3;
        Object objM97842g = C20842g.m97842g((InterfaceC2018i) obj, fVar, gVar2);
        return objM97842g == objM10689f ? objM10689f : objM97842g;
    }

    /* JADX INFO: renamed from: f */
    public static final Cursor m76519f(AbstractC1189c0 abstractC1189c0, InterfaceC15910f interfaceC15910f, boolean z10, CancellationSignal cancellationSignal) {
        abstractC1189c0.getClass();
        interfaceC15910f.getClass();
        Cursor cursorQuery = abstractC1189c0.query(interfaceC15910f, cancellationSignal);
        if (!z10 || !(cursorQuery instanceof AbstractWindowedCursor)) {
            return cursorQuery;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorQuery;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? C14757a.m76501a(cursorQuery) : cursorQuery;
    }

    /* JADX INFO: renamed from: g */
    public static final int m76520g(File file) throws IllegalAccessException, IOException, InvocationTargetException {
        file.getClass();
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i10 = byteBufferAllocate.getInt();
            C15099c.m78093a(channel, null);
            return i10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(channel, th2);
                throw th3;
            }
        }
    }
}
