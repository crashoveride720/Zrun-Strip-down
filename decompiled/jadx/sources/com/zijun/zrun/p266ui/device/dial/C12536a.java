package com.zijun.zrun.p266ui.device.dial;

import androidx.lifecycle.C1054s0;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import ca.C2159b;
import cm.EnumC2301x;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.drake.net.exception.NetException;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.bean.CustomTheme;
import com.qix.library.bean.MassiveDialInfo;
import com.qix.library.bean.Theme;
import com.qix.library.sdk.BTCommandManager;
import com.qix.library.sdk.UpdateListener;
import com.qix.library.sdk.UpdateManager;
import com.zijun.zrun.p266ui.device.dial.C12536a;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.reflect.C15552r;
import ma.C15938e;
import ma.C15939f;
import ma.C15940g;
import ma.EnumC15937d;
import ml.InterfaceC16036c2;
import ml.InterfaceC16204w1;
import nl.C16512k;
import nl.C16513l;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.Response;
import p034bl.C1637f;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p278d8.C13028e;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p328fa.C13634a;
import p391ia.AbstractC14578c;
import p409j8.C14786h;
import p411ja.C14805a;
import p467lq.C15836a;
import p512oa.C16731a;
import p585ql.C17726d0;
import p585ql.C17762r;
import p585ql.C17778z;
import p614rp.C18248r0;
import p687vo.C19604b0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20841f3;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;
import p766yo.InterfaceC20905u0;
import p789zl.C21275b0;
import pk.EnumC17471d;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12536a extends C1637f {

    /* JADX INFO: renamed from: V */
    public static final a f70518V = new a(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<Boolean> f70519A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<Boolean> f70520B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<EnumC2301x> f70521C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<EnumC2301x> f70522D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2057v<d> f70523E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2021a0<d> f70524F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2057v<c> f70525G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2021a0<c> f70526H;

    /* JADX INFO: renamed from: I */
    public int f70527I;

    /* JADX INFO: renamed from: J */
    public final InterfaceC2057v<b> f70528J;

    /* JADX INFO: renamed from: K */
    public final InterfaceC2021a0<b> f70529K;

    /* JADX INFO: renamed from: L */
    public final InterfaceC2057v<e> f70530L;

    /* JADX INFO: renamed from: M */
    public final InterfaceC2021a0<e> f70531M;

    /* JADX INFO: renamed from: N */
    public String f70532N;

    /* JADX INFO: renamed from: O */
    public int f70533O;

    /* JADX INFO: renamed from: P */
    public String f70534P;

    /* JADX INFO: renamed from: Q */
    public String f70535Q;

    /* JADX INFO: renamed from: R */
    public int f70536R;

    /* JADX INFO: renamed from: S */
    public String f70537S;

    /* JADX INFO: renamed from: T */
    public int f70538T;

    /* JADX INFO: renamed from: U */
    public final p f70539U;

    /* JADX INFO: renamed from: s */
    public InterfaceC20820b2 f70540s;

    /* JADX INFO: renamed from: t */
    public long f70541t;

    /* JADX INFO: renamed from: u */
    public boolean f70542u;

    /* JADX INFO: renamed from: v */
    public InterfaceC20820b2 f70543v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<Integer> f70544w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Integer> f70545x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<Integer> f70546y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Integer> f70547z;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$b */
    public enum b {
        SUCCESS,
        FAILURE,
        TIMEOUT;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f70552e = C13782b.m73170a(m67903a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$c */
    public enum c {
        SUCCESS,
        FAILURE,
        TIMEOUT;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f70557e = C13782b.m73170a(m67904a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$d */
    public enum d {
        PASS,
        SPACE_INSUFFICIENT,
        COUNT_LIMIT,
        TIMEOUT;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f70563f = C13782b.m73170a(m67905a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$e */
    public enum e {
        SUCCESS,
        FAILURE,
        TIMEOUT;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f70568e = C13782b.m73170a(m67906a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$confirmInstall$1", m71961f = "DialDetailViewModel.kt", m71962l = {243, 245, 249, 256, BNMapObserver.EventMapView.EVENT_CLICKED_COMPASS_LAYER, 268, 284}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70569h;

        /* JADX INFO: renamed from: i */
        public Object f70570i;

        /* JADX INFO: renamed from: j */
        public Object f70571j;

        /* JADX INFO: renamed from: k */
        public int f70572k;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$confirmInstall$1$info$1", m71961f = "DialDetailViewModel.kt", m71962l = {252}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super MassiveDialInfo>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70574h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ MassiveDialInfo f70575i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$f$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$confirmInstall$1$info$1$1", m71961f = "DialDetailViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21616a extends AbstractC13442m implements InterfaceC16571p<MassiveDialInfo, InterfaceC2014e<? super Boolean>, Object> {

                /* JADX INFO: renamed from: h */
                public int f70576h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f70577i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ MassiveDialInfo f70578j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21616a(MassiveDialInfo massiveDialInfo, InterfaceC2014e<? super C21616a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f70578j = massiveDialInfo;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    C21616a c21616a = new C21616a(this.f70578j, interfaceC2014e);
                    c21616a.f70577i = obj;
                    return c21616a;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    MassiveDialInfo massiveDialInfo = (MassiveDialInfo) this.f70577i;
                    C2524c.m10689f();
                    if (this.f70576h == 0) {
                        C20234p.m95621b(obj);
                        return C13431b.m71954a(massiveDialInfo != this.f70578j);
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }

                @Override // no.InterfaceC16571p
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(MassiveDialInfo massiveDialInfo, InterfaceC2014e<? super Boolean> interfaceC2014e) {
                    return ((C21616a) create(massiveDialInfo, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MassiveDialInfo massiveDialInfo, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70575i = massiveDialInfo;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70575i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super MassiveDialInfo> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70574h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC2026d interfaceC2026dM8712r = C2030f.m8712r(C17762r.f90892k1.m86958a().m86852Z1());
                C21616a c21616a = new C21616a(this.f70575i, null);
                this.f70574h = 1;
                Object objM8714t = C2030f.m8714t(interfaceC2026dM8712r, c21616a, this);
                return objM8714t == objM10689f ? objM10689f : objM8714t;
            }
        }

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12536a.this.new f(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:31:0x011e A[PHI: r2 r5
          0x011e: PHI (r2v15 java.lang.Object) = (r2v14 java.lang.Object), (r2v26 java.lang.Object) binds: [B:29:0x011a, B:10:0x0050] A[DONT_GENERATE, DONT_INLINE]
          0x011e: PHI (r5v23 com.qix.library.bean.MassiveDialInfo) = (r5v22 com.qix.library.bean.MassiveDialInfo), (r5v26 com.qix.library.bean.MassiveDialInfo) binds: [B:29:0x011a, B:10:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:33:0x0122  */
        /* JADX WARN: Code duplicated, block: B:38:0x0169  */
        /* JADX WARN: Code duplicated, block: B:40:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:45:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:48:0x027f  */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0162, code lost:
        
            if (r3.emit(r4, r18) == r1) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x01ec, code lost:
        
            if (r3.emit(r4, r18) == r1) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x02c6, code lost:
        
            if (r3.emit(r6, r18) == r1) goto L51;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:33:0x0122, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:38:0x0169, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:40:0x01b0, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:45:0x01f3, please report this as an issue */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<Integer> serials;
            MassiveDialInfo value;
            Object objM97835e;
            MassiveDialInfo massiveDialInfo;
            C15836a.a aVar;
            int size;
            int i10;
            C12536a c12536a;
            String strValueOf;
            InterfaceC16204w1 interfaceC16204w1Mo66941o;
            C16512k c16512k;
            MassiveDialInfo massiveDialInfo2;
            String str;
            Object objM10689f = C2524c.m10689f();
            switch (this.f70572k) {
                case 0:
                    C20234p.m95621b(obj);
                    if (C12536a.this.f70527I < 0) {
                        C12536a c12536a2 = C12536a.this;
                        MassiveDialInfo value2 = C17762r.f90892k1.m86958a().m86852Z1().getValue();
                        c12536a2.f70527I = (value2 == null || (serials = value2.getSerials()) == null) ? 0 : serials.size();
                    }
                    C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80953a("推送完成,1s 后发送 0x4C(0x00)登记安装: serial=" + C12536a.this.m67896t0() + ", 安装前数量=" + C12536a.this.f70527I, new Object[0]);
                    this.f70572k = 1;
                    if (C20917x0.m98062a(1000L, this) != objM10689f) {
                        C17762r.f90892k1.m86958a().m86877f3(0, C12536a.this.m67896t0());
                        this.f70572k = 2;
                        if (C20917x0.m98062a(2000L, this) != objM10689f) {
                            C17762r.a aVar2 = C17762r.f90892k1;
                            value = aVar2.m86958a().m86852Z1().getValue();
                            aVar2.m86958a().m86864c2();
                            a aVar3 = new a(value, null);
                            this.f70569h = C13441l.m71974a(value);
                            this.f70572k = 3;
                            objM97835e = C20841f3.m97835e(5000L, aVar3, this);
                            if (objM97835e != objM10689f) {
                                massiveDialInfo = (MassiveDialInfo) objM97835e;
                                if (massiveDialInfo != null) {
                                    aVar = C15836a.f84054a;
                                    aVar.m80962q(C12536a.this.m8338O()).mo80953a("安装确认: 安装前数量=" + C12536a.this.f70527I + ", 当前数量=" + massiveDialInfo.getSerials().size(), new Object[0]);
                                    size = massiveDialInfo.getSerials().size();
                                    i10 = C12536a.this.f70527I;
                                    c12536a = C12536a.this;
                                    if (size == i10) {
                                        aVar.m80962q(c12536a.m8338O()).mo80953a("安装成功: serial=" + C12536a.this.m67896t0(), new Object[0]);
                                        strValueOf = String.valueOf(C21275b0.f103086a.m99171i("device_serial_num", -1));
                                        interfaceC16204w1Mo66941o = C17726d0.f90531a.m86442b().mo66941o();
                                        c16512k = new C16512k(0, strValueOf, String.valueOf(C12536a.this.m67896t0()), C12536a.this.m67900x0(), C12536a.this.m67872B0(), C12536a.this.m67901y0(), C12536a.this.m67895s0(), C12536a.this.m67894r0(), C12536a.this.m67897u0(), 1, null);
                                        this.f70569h = C13441l.m71974a(value);
                                        this.f70570i = C13441l.m71974a(massiveDialInfo);
                                        this.f70571j = C13441l.m71974a(strValueOf);
                                        this.f70572k = 6;
                                        if (interfaceC16204w1Mo66941o.mo81727d(c16512k, this) != objM10689f) {
                                            massiveDialInfo2 = massiveDialInfo;
                                            str = strValueOf;
                                            C12536a.this.f70519A.setValue(C13431b.m71954a(true));
                                            C17762r.f90892k1.m86958a().m86876f2();
                                            BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                                            BTCommandManager.getInstance().command_a2d_getThemeData();
                                            InterfaceC2057v interfaceC2057v = C12536a.this.f70525G;
                                            c cVar = c.SUCCESS;
                                            this.f70569h = C13441l.m71974a(value);
                                            this.f70570i = C13441l.m71974a(massiveDialInfo2);
                                            this.f70571j = C13441l.m71974a(str);
                                            this.f70572k = 7;
                                        }
                                    } else {
                                        aVar.m80962q(c12536a.m8338O()).mo80954b("安装失败:设备端海量表盘数量未增加: serial=" + C12536a.this.m67896t0(), new Object[0]);
                                        InterfaceC2057v interfaceC2057v2 = C12536a.this.f70525G;
                                        c cVar2 = c.FAILURE;
                                        this.f70569h = C13441l.m71974a(value);
                                        this.f70570i = C13441l.m71974a(massiveDialInfo);
                                        this.f70572k = 5;
                                    }
                                } else {
                                    C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("安装确认超时,未收到 0x4B 应答: serial=" + C12536a.this.m67896t0(), new Object[0]);
                                    InterfaceC2057v interfaceC2057v3 = C12536a.this.f70525G;
                                    c cVar3 = c.TIMEOUT;
                                    this.f70569h = C13441l.m71974a(value);
                                    this.f70570i = C13441l.m71974a(massiveDialInfo);
                                    this.f70572k = 4;
                                }
                            }
                        }
                        break;
                    }
                    return objM10689f;
                case 1:
                    C20234p.m95621b(obj);
                    C17762r.f90892k1.m86958a().m86877f3(0, C12536a.this.m67896t0());
                    this.f70572k = 2;
                    if (C20917x0.m98062a(2000L, this) != objM10689f) {
                        C17762r.a aVar4 = C17762r.f90892k1;
                        value = aVar4.m86958a().m86852Z1().getValue();
                        aVar4.m86958a().m86864c2();
                        a aVar5 = new a(value, null);
                        this.f70569h = C13441l.m71974a(value);
                        this.f70572k = 3;
                        objM97835e = C20841f3.m97835e(5000L, aVar5, this);
                        if (objM97835e != objM10689f) {
                            massiveDialInfo = (MassiveDialInfo) objM97835e;
                            if (massiveDialInfo != null) {
                                aVar = C15836a.f84054a;
                                aVar.m80962q(C12536a.this.m8338O()).mo80953a("安装确认: 安装前数量=" + C12536a.this.f70527I + ", 当前数量=" + massiveDialInfo.getSerials().size(), new Object[0]);
                                size = massiveDialInfo.getSerials().size();
                                i10 = C12536a.this.f70527I;
                                c12536a = C12536a.this;
                                if (size == i10) {
                                    aVar.m80962q(c12536a.m8338O()).mo80953a("安装成功: serial=" + C12536a.this.m67896t0(), new Object[0]);
                                    strValueOf = String.valueOf(C21275b0.f103086a.m99171i("device_serial_num", -1));
                                    interfaceC16204w1Mo66941o = C17726d0.f90531a.m86442b().mo66941o();
                                    c16512k = new C16512k(0, strValueOf, String.valueOf(C12536a.this.m67896t0()), C12536a.this.m67900x0(), C12536a.this.m67872B0(), C12536a.this.m67901y0(), C12536a.this.m67895s0(), C12536a.this.m67894r0(), C12536a.this.m67897u0(), 1, null);
                                    this.f70569h = C13441l.m71974a(value);
                                    this.f70570i = C13441l.m71974a(massiveDialInfo);
                                    this.f70571j = C13441l.m71974a(strValueOf);
                                    this.f70572k = 6;
                                    if (interfaceC16204w1Mo66941o.mo81727d(c16512k, this) != objM10689f) {
                                        massiveDialInfo2 = massiveDialInfo;
                                        str = strValueOf;
                                        C12536a.this.f70519A.setValue(C13431b.m71954a(true));
                                        C17762r.f90892k1.m86958a().m86876f2();
                                        BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                                        BTCommandManager.getInstance().command_a2d_getThemeData();
                                        InterfaceC2057v interfaceC2057v4 = C12536a.this.f70525G;
                                        c cVar4 = c.SUCCESS;
                                        this.f70569h = C13441l.m71974a(value);
                                        this.f70570i = C13441l.m71974a(massiveDialInfo2);
                                        this.f70571j = C13441l.m71974a(str);
                                        this.f70572k = 7;
                                    }
                                } else {
                                    aVar.m80962q(c12536a.m8338O()).mo80954b("安装失败:设备端海量表盘数量未增加: serial=" + C12536a.this.m67896t0(), new Object[0]);
                                    InterfaceC2057v interfaceC2057v5 = C12536a.this.f70525G;
                                    c cVar5 = c.FAILURE;
                                    this.f70569h = C13441l.m71974a(value);
                                    this.f70570i = C13441l.m71974a(massiveDialInfo);
                                    this.f70572k = 5;
                                }
                            } else {
                                C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("安装确认超时,未收到 0x4B 应答: serial=" + C12536a.this.m67896t0(), new Object[0]);
                                InterfaceC2057v interfaceC2057v6 = C12536a.this.f70525G;
                                c cVar6 = c.TIMEOUT;
                                this.f70569h = C13441l.m71974a(value);
                                this.f70570i = C13441l.m71974a(massiveDialInfo);
                                this.f70572k = 4;
                            }
                        }
                        break;
                    }
                    return objM10689f;
                case 2:
                    C20234p.m95621b(obj);
                    C17762r.a aVar6 = C17762r.f90892k1;
                    value = aVar6.m86958a().m86852Z1().getValue();
                    aVar6.m86958a().m86864c2();
                    a aVar7 = new a(value, null);
                    this.f70569h = C13441l.m71974a(value);
                    this.f70572k = 3;
                    objM97835e = C20841f3.m97835e(5000L, aVar7, this);
                    if (objM97835e != objM10689f) {
                        massiveDialInfo = (MassiveDialInfo) objM97835e;
                        if (massiveDialInfo != null) {
                            aVar = C15836a.f84054a;
                            aVar.m80962q(C12536a.this.m8338O()).mo80953a("安装确认: 安装前数量=" + C12536a.this.f70527I + ", 当前数量=" + massiveDialInfo.getSerials().size(), new Object[0]);
                            size = massiveDialInfo.getSerials().size();
                            i10 = C12536a.this.f70527I;
                            c12536a = C12536a.this;
                            if (size == i10) {
                                aVar.m80962q(c12536a.m8338O()).mo80953a("安装成功: serial=" + C12536a.this.m67896t0(), new Object[0]);
                                strValueOf = String.valueOf(C21275b0.f103086a.m99171i("device_serial_num", -1));
                                interfaceC16204w1Mo66941o = C17726d0.f90531a.m86442b().mo66941o();
                                c16512k = new C16512k(0, strValueOf, String.valueOf(C12536a.this.m67896t0()), C12536a.this.m67900x0(), C12536a.this.m67872B0(), C12536a.this.m67901y0(), C12536a.this.m67895s0(), C12536a.this.m67894r0(), C12536a.this.m67897u0(), 1, null);
                                this.f70569h = C13441l.m71974a(value);
                                this.f70570i = C13441l.m71974a(massiveDialInfo);
                                this.f70571j = C13441l.m71974a(strValueOf);
                                this.f70572k = 6;
                                if (interfaceC16204w1Mo66941o.mo81727d(c16512k, this) != objM10689f) {
                                    massiveDialInfo2 = massiveDialInfo;
                                    str = strValueOf;
                                    C12536a.this.f70519A.setValue(C13431b.m71954a(true));
                                    C17762r.f90892k1.m86958a().m86876f2();
                                    BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                                    BTCommandManager.getInstance().command_a2d_getThemeData();
                                    InterfaceC2057v interfaceC2057v7 = C12536a.this.f70525G;
                                    c cVar7 = c.SUCCESS;
                                    this.f70569h = C13441l.m71974a(value);
                                    this.f70570i = C13441l.m71974a(massiveDialInfo2);
                                    this.f70571j = C13441l.m71974a(str);
                                    this.f70572k = 7;
                                }
                            } else {
                                aVar.m80962q(c12536a.m8338O()).mo80954b("安装失败:设备端海量表盘数量未增加: serial=" + C12536a.this.m67896t0(), new Object[0]);
                                InterfaceC2057v interfaceC2057v8 = C12536a.this.f70525G;
                                c cVar8 = c.FAILURE;
                                this.f70569h = C13441l.m71974a(value);
                                this.f70570i = C13441l.m71974a(massiveDialInfo);
                                this.f70572k = 5;
                            }
                        } else {
                            C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("安装确认超时,未收到 0x4B 应答: serial=" + C12536a.this.m67896t0(), new Object[0]);
                            InterfaceC2057v interfaceC2057v9 = C12536a.this.f70525G;
                            c cVar9 = c.TIMEOUT;
                            this.f70569h = C13441l.m71974a(value);
                            this.f70570i = C13441l.m71974a(massiveDialInfo);
                            this.f70572k = 4;
                        }
                        break;
                    }
                    return objM10689f;
                case 3:
                    MassiveDialInfo massiveDialInfo3 = (MassiveDialInfo) this.f70569h;
                    C20234p.m95621b(obj);
                    value = massiveDialInfo3;
                    objM97835e = obj;
                    massiveDialInfo = (MassiveDialInfo) objM97835e;
                    if (massiveDialInfo != null) {
                        C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("安装确认超时,未收到 0x4B 应答: serial=" + C12536a.this.m67896t0(), new Object[0]);
                        InterfaceC2057v interfaceC2057v10 = C12536a.this.f70525G;
                        c cVar10 = c.TIMEOUT;
                        this.f70569h = C13441l.m71974a(value);
                        this.f70570i = C13441l.m71974a(massiveDialInfo);
                        this.f70572k = 4;
                        break;
                    } else {
                        aVar = C15836a.f84054a;
                        aVar.m80962q(C12536a.this.m8338O()).mo80953a("安装确认: 安装前数量=" + C12536a.this.f70527I + ", 当前数量=" + massiveDialInfo.getSerials().size(), new Object[0]);
                        size = massiveDialInfo.getSerials().size();
                        i10 = C12536a.this.f70527I;
                        c12536a = C12536a.this;
                        if (size == i10) {
                            aVar.m80962q(c12536a.m8338O()).mo80953a("安装成功: serial=" + C12536a.this.m67896t0(), new Object[0]);
                            strValueOf = String.valueOf(C21275b0.f103086a.m99171i("device_serial_num", -1));
                            interfaceC16204w1Mo66941o = C17726d0.f90531a.m86442b().mo66941o();
                            c16512k = new C16512k(0, strValueOf, String.valueOf(C12536a.this.m67896t0()), C12536a.this.m67900x0(), C12536a.this.m67872B0(), C12536a.this.m67901y0(), C12536a.this.m67895s0(), C12536a.this.m67894r0(), C12536a.this.m67897u0(), 1, null);
                            this.f70569h = C13441l.m71974a(value);
                            this.f70570i = C13441l.m71974a(massiveDialInfo);
                            this.f70571j = C13441l.m71974a(strValueOf);
                            this.f70572k = 6;
                            if (interfaceC16204w1Mo66941o.mo81727d(c16512k, this) != objM10689f) {
                                massiveDialInfo2 = massiveDialInfo;
                                str = strValueOf;
                                C12536a.this.f70519A.setValue(C13431b.m71954a(true));
                                C17762r.f90892k1.m86958a().m86876f2();
                                BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                                BTCommandManager.getInstance().command_a2d_getThemeData();
                                InterfaceC2057v interfaceC2057v11 = C12536a.this.f70525G;
                                c cVar11 = c.SUCCESS;
                                this.f70569h = C13441l.m71974a(value);
                                this.f70570i = C13441l.m71974a(massiveDialInfo2);
                                this.f70571j = C13441l.m71974a(str);
                                this.f70572k = 7;
                            }
                        } else {
                            aVar.m80962q(c12536a.m8338O()).mo80954b("安装失败:设备端海量表盘数量未增加: serial=" + C12536a.this.m67896t0(), new Object[0]);
                            InterfaceC2057v interfaceC2057v12 = C12536a.this.f70525G;
                            c cVar12 = c.FAILURE;
                            this.f70569h = C13441l.m71974a(value);
                            this.f70570i = C13441l.m71974a(massiveDialInfo);
                            this.f70572k = 5;
                        }
                        break;
                    }
                    return objM10689f;
                case 4:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 5:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 6:
                    str = (String) this.f70571j;
                    massiveDialInfo2 = (MassiveDialInfo) this.f70570i;
                    value = (MassiveDialInfo) this.f70569h;
                    C20234p.m95621b(obj);
                    C12536a.this.f70519A.setValue(C13431b.m71954a(true));
                    C17762r.f90892k1.m86958a().m86876f2();
                    BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                    BTCommandManager.getInstance().command_a2d_getThemeData();
                    InterfaceC2057v interfaceC2057v13 = C12536a.this.f70525G;
                    c cVar13 = c.SUCCESS;
                    this.f70569h = C13441l.m71974a(value);
                    this.f70570i = C13441l.m71974a(massiveDialInfo2);
                    this.f70571j = C13441l.m71974a(str);
                    this.f70572k = 7;
                    break;
                case 7:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                default:
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel", m71961f = "DialDetailViewModel.kt", m71962l = {395}, m71963m = "deviceHomeRoute")
    public static final class h extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f70589h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f70590i;

        /* JADX INFO: renamed from: k */
        public int f70592k;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f70590i = obj;
            this.f70592k |= Integer.MIN_VALUE;
            return C12536a.this.m67891o0(this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$downloadBin$1", m71961f = "DialDetailViewModel.kt", m71962l = {200, 202}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70593h;

        /* JADX INFO: renamed from: i */
        public int f70594i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f70595j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f70596k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C12536a f70597l;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$i$a */
        public static final class a extends AbstractC14578c {

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C12536a f70598d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C12536a c12536a) {
                super(0L, 1, null);
                this.f70598d = c12536a;
            }

            @Override // p391ia.AbstractC14578c
            /* JADX INFO: renamed from: d */
            public void mo67912d(C13634a c13634a) {
                c13634a.getClass();
                C15836a.f84054a.m80962q(this.f70598d.m8338O()).mo80953a("表盘文件下载进度：" + c13634a.m72708b(), new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$i$b */
        @InterfaceC13435f(m71960c = "com.drake.net.NetCoroutineKt$Get$1", m71961f = "NetCoroutine.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super File>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70599h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f70600i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f70601j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f70602k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f70603l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70601j = str;
                this.f70602k = obj;
                this.f70603l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                b bVar = new b(this.f70601j, this.f70602k, this.f70603l, interfaceC2014e);
                bVar.f70600i = obj;
                return bVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super File> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f70599h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f70600i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15940g c15940g = new C15940g();
                String str = this.f70601j;
                Object obj2 = this.f70602k;
                InterfaceC16567l interfaceC16567l = this.f70603l;
                c15940g.m81405u(str);
                c15940g.mo81404t(EnumC15937d.GET);
                c15940g.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15940g.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15940g);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15940g.m81395k(), C15512k0.m79901j(File.class));
                Response responseExecute = c15940g.m81394j().newCall(c15940g.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(File.class)), responseExecute);
                    if (objMo73705a != null) {
                        return (File) objMo73705a;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.io.File");
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                    return null;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, C12536a c12536a, InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f70596k = str;
            this.f70597l = c12536a;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m67911j(C12536a c12536a, C15940g c15940g) {
            c15940g.m81386a(new a(c12536a));
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            i iVar = new i(this.f70596k, this.f70597l, interfaceC2014e);
            iVar.f70595j = obj;
            return iVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x009b, code lost:
        
            if (r2.m67888U0(r11, r10) == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f70595j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70594i;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else {
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            String str = this.f70596k;
            final C12536a c12536a = this.f70597l;
            C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new b(str, null, new InterfaceC16567l() { // from class: om.j0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return C12536a.i.m67911j(c12536a, (C15940g) obj2);
                }
            }, null), 2, null));
            this.f70595j = C13441l.m71974a(interfaceC20877n0);
            this.f70594i = 1;
            obj = c14805a.mo76751o0(this);
            if (obj != objM10689f) {
            }
            return objM10689f;
            File file = (File) obj;
            C15836a.f84054a.m80962q(this.f70597l.m8338O()).mo80953a("表盘文件下载成功：" + file.getPath(), new Object[0]);
            C12536a c12536a2 = this.f70597l;
            this.f70595j = C13441l.m71974a(interfaceC20877n0);
            this.f70593h = C13441l.m71974a(file);
            this.f70594i = 2;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$precheckInstall$1", m71961f = "DialDetailViewModel.kt", m71962l = {161, 168, 178, 183, 186}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70604h;

        /* JADX INFO: renamed from: i */
        public Object f70605i;

        /* JADX INFO: renamed from: j */
        public long f70606j;

        /* JADX INFO: renamed from: k */
        public int f70607k;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$j$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$precheckInstall$1$info$1", m71961f = "DialDetailViewModel.kt", m71962l = {Command.CMD_NFC_OPERATION}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super MassiveDialInfo>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70609h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ MassiveDialInfo f70610i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$j$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$precheckInstall$1$info$1$1", m71961f = "DialDetailViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21618a extends AbstractC13442m implements InterfaceC16571p<MassiveDialInfo, InterfaceC2014e<? super Boolean>, Object> {

                /* JADX INFO: renamed from: h */
                public int f70611h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f70612i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ MassiveDialInfo f70613j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21618a(MassiveDialInfo massiveDialInfo, InterfaceC2014e<? super C21618a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f70613j = massiveDialInfo;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    C21618a c21618a = new C21618a(this.f70613j, interfaceC2014e);
                    c21618a.f70612i = obj;
                    return c21618a;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    MassiveDialInfo massiveDialInfo = (MassiveDialInfo) this.f70612i;
                    C2524c.m10689f();
                    if (this.f70611h == 0) {
                        C20234p.m95621b(obj);
                        return C13431b.m71954a(massiveDialInfo != this.f70613j);
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }

                @Override // no.InterfaceC16571p
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(MassiveDialInfo massiveDialInfo, InterfaceC2014e<? super Boolean> interfaceC2014e) {
                    return ((C21618a) create(massiveDialInfo, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MassiveDialInfo massiveDialInfo, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70610i = massiveDialInfo;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70610i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super MassiveDialInfo> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70609h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC2026d interfaceC2026dM8712r = C2030f.m8712r(C17762r.f90892k1.m86958a().m86852Z1());
                C21618a c21618a = new C21618a(this.f70610i, null);
                this.f70609h = 1;
                Object objM8714t = C2030f.m8714t(interfaceC2026dM8712r, c21618a, this);
                return objM8714t == objM10689f ? objM10689f : objM8714t;
            }
        }

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12536a.this.new j(interfaceC2014e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00c3, code lost:
        
            if (r3.emit(r4, r16) == r1) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0174, code lost:
        
            if (r3.emit(r4, r16) == r1) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x01cf, code lost:
        
            if (r3.emit(r4, r16) == r1) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x01f0, code lost:
        
            if (r3.emit(r4, r16) == r1) goto L44;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            MassiveDialInfo value;
            Object objM97835e;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70607k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C17762r.a aVar = C17762r.f90892k1;
                value = aVar.m86958a().m86852Z1().getValue();
                aVar.m86958a().m86864c2();
                a aVar2 = new a(value, null);
                this.f70604h = C13441l.m71974a(value);
                this.f70607k = 1;
                objM97835e = C20841f3.m97835e(5000L, aVar2, this);
                if (objM97835e != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                if (i10 == 3) {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                if (i10 == 4) {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                if (i10 != 5) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                return C20221e0.f100007a;
            }
            MassiveDialInfo massiveDialInfo = (MassiveDialInfo) this.f70604h;
            C20234p.m95621b(obj);
            value = massiveDialInfo;
            objM97835e = obj;
            MassiveDialInfo massiveDialInfo2 = (MassiveDialInfo) objM97835e;
            if (massiveDialInfo2 == null) {
                C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("0x4B 预检超时,未收到设备应答", new Object[0]);
                InterfaceC2057v interfaceC2057v = C12536a.this.f70523E;
                d dVar = d.TIMEOUT;
                this.f70604h = C13441l.m71974a(value);
                this.f70605i = C13441l.m71974a(massiveDialInfo2);
                this.f70607k = 2;
            } else {
                C12536a.this.f70527I = massiveDialInfo2.getSerials().size();
                long jM67894r0 = C12536a.this.m67894r0();
                C15836a.a aVar3 = C15836a.f84054a;
                aVar3.m80962q(C12536a.this.m8338O()).mo80953a("0x4B 预检: freeSpace=" + massiveDialInfo2.getFreeSpace() + ", need=" + jM67894r0 + ", showDial=" + massiveDialInfo2.getShowDial() + ", totalDial=" + massiveDialInfo2.getTotalDial(), new Object[0]);
                if (jM67894r0 <= 0 || massiveDialInfo2.getFreeSpace() >= jM67894r0) {
                    int showDial = massiveDialInfo2.getShowDial();
                    int totalDial = massiveDialInfo2.getTotalDial();
                    C12536a c12536a = C12536a.this;
                    if (showDial >= totalDial) {
                        aVar3.m80962q(c12536a.m8338O()).mo80959n("预检失败:显示表盘数量已满 showDial=" + massiveDialInfo2.getShowDial() + " >= totalDial=" + massiveDialInfo2.getTotalDial(), new Object[0]);
                        InterfaceC2057v interfaceC2057v2 = C12536a.this.f70523E;
                        d dVar2 = d.COUNT_LIMIT;
                        this.f70604h = C13441l.m71974a(value);
                        this.f70605i = C13441l.m71974a(massiveDialInfo2);
                        this.f70606j = jM67894r0;
                        this.f70607k = 4;
                    } else {
                        InterfaceC2057v interfaceC2057v3 = c12536a.f70523E;
                        d dVar3 = d.PASS;
                        this.f70604h = C13441l.m71974a(value);
                        this.f70605i = C13441l.m71974a(massiveDialInfo2);
                        this.f70606j = jM67894r0;
                        this.f70607k = 5;
                    }
                } else {
                    aVar3.m80962q(C12536a.this.m8338O()).mo80959n("预检失败:剩余空间不足 freeSpace=" + massiveDialInfo2.getFreeSpace() + " < need=" + jM67894r0, new Object[0]);
                    InterfaceC2057v interfaceC2057v4 = C12536a.this.f70523E;
                    d dVar4 = d.SPACE_INSUFFICIENT;
                    this.f70604h = C13441l.m71974a(value);
                    this.f70605i = C13441l.m71974a(massiveDialInfo2);
                    this.f70606j = jM67894r0;
                    this.f70607k = 3;
                }
            }
            return objM10689f;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$queryDeviceShape$1", m71961f = "DialDetailViewModel.kt", m71962l = {103}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70614h;

        /* JADX INFO: renamed from: i */
        public int f70615i;

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12536a.this.new k(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0059 A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:6:0x000f, B:21:0x004c, B:22:0x004f, B:24:0x0059, B:26:0x005f, B:28:0x0065, B:29:0x0067, B:13:0x001f, B:16:0x002d, B:18:0x0033), top: B:34:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x005e  */
        /* JADX WARN: Code duplicated, block: B:28:0x0065 A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:6:0x000f, B:21:0x004c, B:22:0x004f, B:24:0x0059, B:26:0x005f, B:28:0x0065, B:29:0x0067, B:13:0x001f, B:16:0x002d, B:18:0x0033), top: B:34:0x0007 }] */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C16513l c16513l;
            int iM83017d;
            EnumC2301x enumC2301xM9630a;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70615i;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    c16513l = null;
                    String strM99166o = C21275b0.m99166o(C21275b0.f103086a, "device_mac", null, 2, null);
                    if (strM99166o == null) {
                        strM99166o = "";
                    }
                    if (strM99166o.length() > 0) {
                        InterfaceC16036c2 interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                        this.f70614h = C13441l.m71974a(strM99166o);
                        this.f70615i = 1;
                        obj = interfaceC16036c2Mo66942p.mo81755a(strM99166o, this);
                        if (obj == objM10689f) {
                            return objM10689f;
                        }
                    }
                    InterfaceC2058w interfaceC2058w = C12536a.this.f70521C;
                    EnumC2301x.a aVar = EnumC2301x.f10362b;
                    if (c16513l != null) {
                        iM83017d = c16513l.m83017d();
                    } else {
                        iM83017d = -1;
                    }
                    enumC2301xM9630a = aVar.m9630a(iM83017d);
                    if (enumC2301xM9630a == null) {
                        enumC2301xM9630a = EnumC2301x.RECTANGLE;
                    }
                    interfaceC2058w.setValue(enumC2301xM9630a);
                    return C20221e0.f100007a;
                }
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                c16513l = (C16513l) obj;
                InterfaceC2058w interfaceC2058w2 = C12536a.this.f70521C;
                EnumC2301x.a aVar2 = EnumC2301x.f10362b;
                if (c16513l != null) {
                    iM83017d = c16513l.m83017d();
                } else {
                    iM83017d = -1;
                }
                enumC2301xM9630a = aVar2.m9630a(iM83017d);
                if (enumC2301xM9630a == null) {
                    enumC2301xM9630a = EnumC2301x.RECTANGLE;
                }
                interfaceC2058w2.setValue(enumC2301xM9630a);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80955c(e10, "查询设备形状失败", new Object[0]);
                C12536a.this.f70521C.setValue(EnumC2301x.RECTANGLE);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel", m71961f = "DialDetailViewModel.kt", m71962l = {Command.CMD_SET_DEVICE_STORAGE}, m71963m = "starPush")
    public static final class m extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f70632h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f70633i;

        /* JADX INFO: renamed from: k */
        public int f70635k;

        public m(InterfaceC2014e<? super m> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f70633i = obj;
            this.f70635k |= Integer.MIN_VALUE;
            return C12536a.this.m67888U0(null, this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$startConnectionMonitor$1", m71961f = "DialDetailViewModel.kt", m71962l = {439}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70636h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$n$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12536a f70638a;

            public a(C12536a c12536a) {
                this.f70638a = c12536a;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67918a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (this.f70638a.f70542u && i10 != C17762r.f90892k1.m86960c()) {
                    C15836a.f84054a.m80962q(this.f70638a.m8338O()).mo80959n("推送过程中蓝牙断开，状态: " + i10, new Object[0]);
                    this.f70638a.m67844H0();
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67918a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public n(InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12536a.this.new n(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70636h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = C17762r.f90892k1.m86958a().m86799K1();
                a aVar = new a(C12536a.this);
                this.f70636h = 1;
                if (interfaceC2041k0M86799K1.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$startProgressTimeout$1", m71961f = "DialDetailViewModel.kt", m71962l = {411}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70639h;

        public o(InterfaceC2014e<? super o> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12536a.this.new o(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        /* JADX WARN: Code duplicated, block: B:13:0x002b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x0034  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0029 -> B:14:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r7.f70639h
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Lf
                p739xn.C20234p.m95621b(r8)
                goto L2c
            Lf:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r8)
                r8 = 0
                return r8
            L16:
                p739xn.C20234p.m95621b(r8)
            L19:
                com.zijun.zrun.ui.device.dial.a r8 = com.zijun.zrun.p266ui.device.dial.C12536a.this
                boolean r8 = com.zijun.zrun.p266ui.device.dial.C12536a.m67862d0(r8)
                if (r8 == 0) goto L4b
                r7.f70639h = r2
                r3 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r8 = p766yo.C20917x0.m98062a(r3, r7)
                if (r8 != r0) goto L2c
                return r0
            L2c:
                com.zijun.zrun.ui.device.dial.a r8 = com.zijun.zrun.p266ui.device.dial.C12536a.this
                boolean r8 = com.zijun.zrun.p266ui.device.dial.C12536a.m67862d0(r8)
                if (r8 == 0) goto L19
                long r3 = java.lang.System.currentTimeMillis()
                com.zijun.zrun.ui.device.dial.a r8 = com.zijun.zrun.p266ui.device.dial.C12536a.this
                long r5 = com.zijun.zrun.p266ui.device.dial.C12536a.m67849T(r8)
                long r3 = r3 - r5
                r5 = 60000(0xea60, double:2.9644E-319)
                int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r8 <= 0) goto L19
                com.zijun.zrun.ui.device.dial.a r8 = com.zijun.zrun.p266ui.device.dial.C12536a.this
                com.zijun.zrun.p266ui.device.dial.C12536a.m67864f0(r8)
            L4b:
                xn.e0 r8 = p739xn.C20221e0.f100007a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zijun.zrun.p266ui.device.dial.C12536a.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$p */
    public static final class p implements UpdateListener {
        public p() {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateProgress(float f10) {
            C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80956h("推送表盘进度：" + f10, new Object[0]);
            C12536a.this.f70546y.setValue(1);
            C12536a.this.f70544w.setValue(Integer.valueOf((int) f10));
            C12536a.this.m67846L0();
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateRequest(int i10) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onReturnNewVersionInfo(int i10, String str, int i11) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateCompleted() {
            C12536a.this.f70546y.setValue(2);
            C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80956h("推送表盘成功", new Object[0]);
            C12536a.this.f70542u = false;
            C12536a.this.m67870l0();
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateError() {
            C12536a.this.f70546y.setValue(3);
            C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80954b("推送表盘失败", new Object[0]);
            C12536a.this.f70542u = false;
            C12536a.this.m67870l0();
        }
    }

    public C12536a() {
        InterfaceC2058w<Integer> interfaceC2058wM8759a = C2045m0.m8759a(0);
        this.f70544w = interfaceC2058wM8759a;
        this.f70545x = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Integer> interfaceC2058wM8759a2 = C2045m0.m8759a(-1);
        this.f70546y = interfaceC2058wM8759a2;
        this.f70547z = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a3 = C2045m0.m8759a(Boolean.FALSE);
        this.f70519A = interfaceC2058wM8759a3;
        this.f70520B = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<EnumC2301x> interfaceC2058wM8759a4 = C2045m0.m8759a(EnumC2301x.RECTANGLE);
        this.f70521C = interfaceC2058wM8759a4;
        this.f70522D = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2057v<d> interfaceC2057vM8676b = C2025c0.m8676b(0, 0, null, 7, null);
        this.f70523E = interfaceC2057vM8676b;
        this.f70524F = C2030f.m8695a(interfaceC2057vM8676b);
        InterfaceC2057v<c> interfaceC2057vM8676b2 = C2025c0.m8676b(0, 0, null, 7, null);
        this.f70525G = interfaceC2057vM8676b2;
        this.f70526H = C2030f.m8695a(interfaceC2057vM8676b2);
        this.f70527I = -1;
        InterfaceC2057v<b> interfaceC2057vM8676b3 = C2025c0.m8676b(0, 0, null, 7, null);
        this.f70528J = interfaceC2057vM8676b3;
        this.f70529K = C2030f.m8695a(interfaceC2057vM8676b3);
        InterfaceC2057v<e> interfaceC2057vM8676b4 = C2025c0.m8676b(0, 0, null, 7, null);
        this.f70530L = interfaceC2057vM8676b4;
        this.f70531M = C2030f.m8695a(interfaceC2057vM8676b4);
        this.f70532N = "";
        this.f70533O = 1;
        this.f70534P = "";
        this.f70535Q = "";
        this.f70537S = "";
        this.f70538T = -1;
        this.f70539U = new p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public final void m67844H0() {
        this.f70542u = false;
        this.f70546y.setValue(5);
        m67870l0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public final void m67845I0() {
        C15836a.f84054a.m80962q(m8338O()).mo80959n("推送超时 - 60秒无进度响应", new Object[0]);
        this.f70542u = false;
        this.f70546y.setValue(4);
        m67870l0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public final void m67846L0() {
        this.f70541t = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m67847R(C12536a c12536a, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        C15836a.f84054a.m80962q(c12536a.m8338O()).mo80954b("下载表盘失败：" + th2, new Object[0]);
        c12536a.f70546y.setValue(3);
        c12536a.m67870l0();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: V0 */
    private final void m67852V0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f70543v;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f70543v = C20852i.m97865d(C1064x0.m5375a(this), null, null, new n(null), 3, null);
    }

    /* JADX INFO: renamed from: W0 */
    private final void m67854W0() {
        m67869k0();
        this.f70541t = System.currentTimeMillis();
        this.f70542u = true;
        this.f70540s = C20852i.m97865d(C1064x0.m5375a(this), null, null, new o(null), 3, null);
    }

    /* JADX INFO: renamed from: X0 */
    private final void m67856X0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f70543v;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f70543v = null;
    }

    /* JADX INFO: renamed from: k0 */
    private final void m67869k0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f70540s;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f70540s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public final void m67870l0() {
        m67869k0();
        m67856X0();
        try {
            UpdateManager.getInstance().close();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "关闭UpdateManager出错", new Object[0]);
        }
        C17778z.f91519a.m86991c("dial_detail");
    }

    /* JADX INFO: renamed from: A0 */
    public final InterfaceC2041k0<Boolean> m67871A0() {
        return this.f70520B;
    }

    /* JADX INFO: renamed from: B0 */
    public final int m67872B0() {
        return this.f70533O;
    }

    /* JADX INFO: renamed from: C0 */
    public final InterfaceC2021a0<d> m67873C0() {
        return this.f70524F;
    }

    /* JADX INFO: renamed from: D0 */
    public final InterfaceC2041k0<Integer> m67874D0() {
        return this.f70545x;
    }

    /* JADX INFO: renamed from: E0 */
    public final InterfaceC2021a0<e> m67875E0() {
        return this.f70531M;
    }

    /* JADX INFO: renamed from: F0 */
    public final InterfaceC2041k0<Integer> m67876F0() {
        return this.f70547z;
    }

    /* JADX INFO: renamed from: G0 */
    public final void m67877G0(boolean z10) {
        this.f70519A.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: J0 */
    public final void m67878J0() {
        m8339P(new j(null));
    }

    /* JADX INFO: renamed from: K0 */
    public final void m67879K0() {
        m8339P(new k(null));
    }

    /* JADX INFO: renamed from: M0 */
    public final void m67880M0(int i10) {
        this.f70536R = i10;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m67881N0(String str) {
        str.getClass();
        this.f70535Q = str;
    }

    /* JADX INFO: renamed from: O0 */
    public final void m67882O0(String str) {
        str.getClass();
        this.f70537S = str;
    }

    /* JADX INFO: renamed from: P0 */
    public final void m67883P0() {
        m8339P(new l(null));
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m67884Q0(String str) {
        str.getClass();
        this.f70532N = str;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m67885R0(int i10) {
        this.f70538T = i10;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m67886S0(String str) {
        str.getClass();
        this.f70534P = str;
    }

    /* JADX INFO: renamed from: T0 */
    public final void m67887T0(int i10) {
        this.f70533O = i10;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: U0 */
    public final Object m67888U0(File file, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        m mVar;
        if (interfaceC2014e instanceof m) {
            mVar = (m) interfaceC2014e;
            int i10 = mVar.f70635k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f70635k = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(interfaceC2014e);
            }
        } else {
            mVar = new m(interfaceC2014e);
        }
        m mVar2 = mVar;
        Object objM86989b = mVar2.f70633i;
        Object objM10689f = C2524c.m10689f();
        int i11 = mVar2.f70635k;
        if (i11 == 0) {
            C20234p.m95621b(objM86989b);
            C15836a.f84054a.m80962q(m8338O()).mo80956h("开始推送表盘！", new Object[0]);
            this.f70546y.setValue(C13431b.m71958e(0));
            C17778z c17778z = C17778z.f91519a;
            mVar2.f70632h = file;
            mVar2.f70635k = 1;
            objM86989b = C17778z.m86989b(c17778z, "dial_detail", 0, 0L, mVar2, 6, null);
            if (objM86989b == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            file = (File) mVar2.f70632h;
            C20234p.m95621b(objM86989b);
        }
        if (!((Boolean) objM86989b).booleanValue()) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("升级通道被占用超时，表盘推送失败", new Object[0]);
            this.f70546y.setValue(C13431b.m71958e(3));
            m67870l0();
            return C20221e0.f100007a;
        }
        m67854W0();
        m67852V0();
        byte[] bArrM76632a = C14786h.m76632a(file);
        UpdateManager.getInstance().init(this.f70539U, false);
        UpdateManager.getInstance().startUpdate(bArrM76632a);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m67889m0() {
        m8339P(new f(null));
    }

    /* JADX INFO: renamed from: n0 */
    public final void m67890n0() {
        m8339P(new g(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o0 */
    public final Object m67891o0(InterfaceC2014e<? super String> interfaceC2014e) throws Throwable {
        h hVar;
        if (interfaceC2014e instanceof h) {
            hVar = (h) interfaceC2014e;
            int i10 = hVar.f70592k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f70592k = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC2014e);
            }
        } else {
            hVar = new h(interfaceC2014e);
        }
        Object objMo81755a = hVar.f70590i;
        Object objM10689f = C2524c.m10689f();
        int i11 = hVar.f70592k;
        if (i11 == 0) {
            C20234p.m95621b(objMo81755a);
            String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
            String str = strM99174n != null ? strM99174n : "";
            if (str.length() <= 0) {
                return "/app/MainActivity";
            }
            InterfaceC16036c2 interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
            hVar.f70589h = C13441l.m71974a(str);
            hVar.f70592k = 1;
            objMo81755a = interfaceC16036c2Mo66942p.mo81755a(str, hVar);
            if (objMo81755a == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo81755a);
        }
        C16513l c16513l = (C16513l) objMo81755a;
        return (c16513l == null || EnumC17471d.f89081c.m85423a(c16513l.m83014a()) != EnumC17471d.ALARM_CLOCK) ? "/app/MainActivity" : "/app/AudioActivity";
    }

    /* JADX INFO: renamed from: p0 */
    public final int m67892p0() {
        int i10 = this.f70538T;
        if (i10 >= 0) {
            return i10;
        }
        C17762r.a aVar = C17762r.f90892k1;
        MassiveDialInfo value = aVar.m86958a().m86852Z1().getValue();
        if (value == null) {
            return -1;
        }
        Theme value2 = aVar.m86958a().m86814P1().getValue();
        int iIndexOf = value.getSerials().indexOf(Integer.valueOf(m67896t0()));
        if (iIndexOf < 0 || value.getSerials().size() > value2.getCount()) {
            return -1;
        }
        return (value2.getCount() - value.getSerials().size()) + iIndexOf;
    }

    /* JADX INFO: renamed from: q0 */
    public final void m67893q0(String str) {
        str.getClass();
        this.f70544w.setValue(0);
        this.f70546y.setValue(0);
        C1054s0.m5352b(this, null, new i(str, this, null), 1, null).m83781e(new InterfaceC16571p() { // from class: om.i0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C12536a.m67847R(this.f87366a, (C16731a) obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    public final int m67894r0() {
        return this.f70536R;
    }

    /* JADX INFO: renamed from: s0 */
    public final String m67895s0() {
        return this.f70535Q;
    }

    /* JADX INFO: renamed from: t0 */
    public final int m67896t0() {
        Integer numM93802v = C19604b0.m93802v(this.f70532N);
        int iIntValue = numM93802v != null ? numM93802v.intValue() : 0;
        return this.f70533O == 2 ? iIntValue + 10000 : iIntValue;
    }

    /* JADX INFO: renamed from: u0 */
    public final String m67897u0() {
        return this.f70537S;
    }

    /* JADX INFO: renamed from: v0 */
    public final InterfaceC2021a0<b> m67898v0() {
        return this.f70529K;
    }

    /* JADX INFO: renamed from: w0 */
    public final InterfaceC2041k0<EnumC2301x> m67899w0() {
        return this.f70522D;
    }

    /* JADX INFO: renamed from: x0 */
    public final String m67900x0() {
        return this.f70532N;
    }

    /* JADX INFO: renamed from: y0 */
    public final String m67901y0() {
        return this.f70534P;
    }

    /* JADX INFO: renamed from: z0 */
    public final InterfaceC2021a0<c> m67902z0() {
        return this.f70526H;
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$deleteDial$1", m71961f = "DialDetailViewModel.kt", m71962l = {300, 304, 309, 315, 321}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70579h;

        /* JADX INFO: renamed from: i */
        public Object f70580i;

        /* JADX INFO: renamed from: j */
        public Object f70581j;

        /* JADX INFO: renamed from: k */
        public int f70582k;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12536a.this.new g(interfaceC2014e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0111, code lost:
        
            if (r3.emit(r4, r16) == r1) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0163, code lost:
        
            if (r3.emit(r4, r16) == r1) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x021c, code lost:
        
            if (r6.emit(r7, r16) == r1) goto L39;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20905u0 interfaceC20905u0M97863b;
            Object objM97835e;
            InterfaceC20905u0 interfaceC20905u0;
            String str;
            C20232n c20232n;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70582k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80953a("删除表盘: serial=" + C12536a.this.m67896t0() + ",发送 0x4C(0x01)并等待 FF 4C 应答", new Object[0]);
                interfaceC20905u0M97863b = C20852i.m97863b(C1064x0.m5375a(C12536a.this), null, null, new a(null), 3, null);
                C17762r.f90892k1.m86958a().m86877f3(1, C12536a.this.m67896t0());
                b bVar = new b(interfaceC20905u0M97863b, null);
                this.f70579h = interfaceC20905u0M97863b;
                this.f70582k = 1;
                objM97835e = C20841f3.m97835e(60000L, bVar, this);
                if (objM97835e != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                if (i10 == 3) {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                if (i10 == 4) {
                    str = (String) this.f70581j;
                    c20232n = (C20232n) this.f70580i;
                    interfaceC20905u0 = (InterfaceC20905u0) this.f70579h;
                    C20234p.m95621b(obj);
                    C12536a.this.f70519A.setValue(C13431b.m71954a(false));
                    C17762r.a aVar = C17762r.f90892k1;
                    aVar.m86958a().m86864c2();
                    aVar.m86958a().m86876f2();
                    BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                    BTCommandManager.getInstance().command_a2d_getThemeData();
                    InterfaceC2057v interfaceC2057v = C12536a.this.f70528J;
                    b bVar2 = b.SUCCESS;
                    this.f70579h = C13441l.m71974a(interfaceC20905u0);
                    this.f70580i = C13441l.m71974a(c20232n);
                    this.f70581j = C13441l.m71974a(str);
                    this.f70582k = 5;
                } else {
                    if (i10 != 5) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
            interfaceC20905u0M97863b = (InterfaceC20905u0) this.f70579h;
            C20234p.m95621b(obj);
            objM97835e = obj;
            C20232n c20232n2 = (C20232n) objM97835e;
            InterfaceC20820b2.a.m97774a(interfaceC20905u0M97863b, null, 1, null);
            if (c20232n2 == null) {
                C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("删除表盘超时,未收到 FF 4C 应答: serial=" + C12536a.this.m67896t0(), new Object[0]);
                InterfaceC2057v interfaceC2057v2 = C12536a.this.f70528J;
                b bVar3 = b.TIMEOUT;
                this.f70579h = C13441l.m71974a(interfaceC20905u0M97863b);
                this.f70580i = C13441l.m71974a(c20232n2);
                this.f70582k = 2;
            } else if (((Boolean) c20232n2.m95609d()).booleanValue()) {
                C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80953a("删除表盘成功(FF 4C isState=true): serial=" + C12536a.this.m67896t0(), new Object[0]);
                String strValueOf = String.valueOf(C21275b0.f103086a.m99171i("device_serial_num", -1));
                InterfaceC16204w1 interfaceC16204w1Mo66941o = C17726d0.f90531a.m86442b().mo66941o();
                String strM67900x0 = C12536a.this.m67900x0();
                int iM67872B0 = C12536a.this.m67872B0();
                this.f70579h = C13441l.m71974a(interfaceC20905u0M97863b);
                this.f70580i = C13441l.m71974a(c20232n2);
                this.f70581j = C13441l.m71974a(strValueOf);
                this.f70582k = 4;
                if (interfaceC16204w1Mo66941o.mo81725b(strValueOf, strM67900x0, iM67872B0, this) != objM10689f) {
                    interfaceC20905u0 = interfaceC20905u0M97863b;
                    str = strValueOf;
                    c20232n = c20232n2;
                    C12536a.this.f70519A.setValue(C13431b.m71954a(false));
                    C17762r.a aVar2 = C17762r.f90892k1;
                    aVar2.m86958a().m86864c2();
                    aVar2.m86958a().m86876f2();
                    BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                    BTCommandManager.getInstance().command_a2d_getThemeData();
                    InterfaceC2057v interfaceC2057v3 = C12536a.this.f70528J;
                    b bVar4 = b.SUCCESS;
                    this.f70579h = C13441l.m71974a(interfaceC20905u0);
                    this.f70580i = C13441l.m71974a(c20232n);
                    this.f70581j = C13441l.m71974a(str);
                    this.f70582k = 5;
                }
            } else {
                C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80954b("删除表盘失败(FF 4C isState=false): serial=" + C12536a.this.m67896t0(), new Object[0]);
                InterfaceC2057v interfaceC2057v4 = C12536a.this.f70528J;
                b bVar5 = b.FAILURE;
                this.f70579h = C13441l.m71974a(interfaceC20905u0M97863b);
                this.f70580i = C13441l.m71974a(c20232n2);
                this.f70582k = 3;
            }
            return objM10689f;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$g$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$deleteDial$1$responseDeferred$1", m71961f = "DialDetailViewModel.kt", m71962l = {297}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20232n<? extends Integer, ? extends Boolean>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70584h;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$g$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$deleteDial$1$responseDeferred$1$1", m71961f = "DialDetailViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21617a extends AbstractC13442m implements InterfaceC16571p<C20232n<? extends Integer, ? extends Boolean>, InterfaceC2014e<? super Boolean>, Object> {

                /* JADX INFO: renamed from: h */
                public int f70585h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f70586i;

                public C21617a(InterfaceC2014e<? super C21617a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    C21617a c21617a = new C21617a(interfaceC2014e);
                    c21617a.f70586i = obj;
                    return c21617a;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C20232n c20232n = (C20232n) this.f70586i;
                    C2524c.m10689f();
                    if (this.f70585h == 0) {
                        C20234p.m95621b(obj);
                        return C13431b.m71954a(((Number) c20232n.m95608c()).intValue() == 1);
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }

                @Override // no.InterfaceC16571p
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(C20232n<Integer, Boolean> c20232n, InterfaceC2014e<? super Boolean> interfaceC2014e) {
                    return ((C21617a) create(c20232n, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            public a(InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(interfaceC2014e);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20232n<Integer, Boolean>> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70584h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC2021a0<C20232n<Integer, Boolean>> interfaceC2021a0M86856a2 = C17762r.f90892k1.m86958a().m86856a2();
                C21617a c21617a = new C21617a(null);
                this.f70584h = 1;
                Object objM8714t = C2030f.m8714t(interfaceC2021a0M86856a2, c21617a, this);
                return objM8714t == objM10689f ? objM10689f : objM8714t;
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20232n<? extends Integer, ? extends Boolean>> interfaceC2014e) {
                return invoke2(interfaceC20877n0, (InterfaceC2014e<? super C20232n<Integer, Boolean>>) interfaceC2014e);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$g$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$deleteDial$1$result$1", m71961f = "DialDetailViewModel.kt", m71962l = {300}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20232n<? extends Integer, ? extends Boolean>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70587h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC20905u0<C20232n<Integer, Boolean>> f70588i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC20905u0<C20232n<Integer, Boolean>> interfaceC20905u0, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70588i = interfaceC20905u0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f70588i, interfaceC2014e);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20232n<Integer, Boolean>> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70587h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20905u0<C20232n<Integer, Boolean>> interfaceC20905u0 = this.f70588i;
                this.f70587h = 1;
                Object objMo76751o0 = interfaceC20905u0.mo76751o0(this);
                return objMo76751o0 == objM10689f ? objM10689f : objMo76751o0;
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20232n<? extends Integer, ? extends Boolean>> interfaceC2014e) {
                return invoke2(interfaceC20877n0, (InterfaceC2014e<? super C20232n<Integer, Boolean>>) interfaceC2014e);
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$setCustomMassiveDial$1", m71961f = "DialDetailViewModel.kt", m71962l = {348, 358, 362, 367, 372, 377, 381, 388}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70617h;

        /* JADX INFO: renamed from: i */
        public Object f70618i;

        /* JADX INFO: renamed from: j */
        public Object f70619j;

        /* JADX INFO: renamed from: k */
        public Object f70620k;

        /* JADX INFO: renamed from: l */
        public Object f70621l;

        /* JADX INFO: renamed from: m */
        public int f70622m;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$l$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$setCustomMassiveDial$1$theme$1", m71961f = "DialDetailViewModel.kt", m71962l = {377}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super CustomTheme>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70629h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC20905u0<CustomTheme> f70630i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(InterfaceC20905u0<? extends CustomTheme> interfaceC20905u0, InterfaceC2014e<? super c> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70630i = interfaceC20905u0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f70630i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super CustomTheme> interfaceC2014e) {
                return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70629h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20905u0<CustomTheme> interfaceC20905u0 = this.f70630i;
                this.f70629h = 1;
                Object objMo76751o0 = interfaceC20905u0.mo76751o0(this);
                return objMo76751o0 == objM10689f ? objM10689f : objMo76751o0;
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$l$d */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$setCustomMassiveDial$1$themeDeferred$1", m71961f = "DialDetailViewModel.kt", m71962l = {374}, m71963m = "invokeSuspend")
        public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super CustomTheme>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70631h;

            public d(InterfaceC2014e<? super d> interfaceC2014e) {
                super(2, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new d(interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super CustomTheme> interfaceC2014e) {
                return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70631h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC2021a0<CustomTheme> interfaceC2021a0M86811O1 = C17762r.f90892k1.m86958a().m86811O1();
                this.f70631h = 1;
                Object objM8713s = C2030f.m8713s(interfaceC2021a0M86811O1, this);
                return objM8713s == objM10689f ? objM10689f : objM8713s;
            }
        }

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12536a.this.new l(interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x012a  */
        /* JADX WARN: Code duplicated, block: B:31:0x0173  */
        /* JADX WARN: Code duplicated, block: B:33:0x017f  */
        /* JADX WARN: Code duplicated, block: B:38:0x01c8  */
        /* JADX WARN: Code duplicated, block: B:41:0x0208  */
        /* JADX WARN: Code duplicated, block: B:45:0x0246 A[PHI: r1 r5 r6 r7 r15
          0x0246: PHI (r1v6 int) = (r1v4 int), (r1v7 int) binds: [B:43:0x0242, B:8:0x003d] A[DONT_GENERATE, DONT_INLINE]
          0x0246: PHI (r5v15 yo.u0) = (r5v12 yo.u0), (r5v17 yo.u0) binds: [B:43:0x0242, B:8:0x003d] A[DONT_GENERATE, DONT_INLINE]
          0x0246: PHI (r6v22 xn.n) = (r6v18 xn.n), (r6v24 xn.n) binds: [B:43:0x0242, B:8:0x003d] A[DONT_GENERATE, DONT_INLINE]
          0x0246: PHI (r7v12 yo.u0) = (r7v10 yo.u0), (r7v14 yo.u0) binds: [B:43:0x0242, B:8:0x003d] A[DONT_GENERATE, DONT_INLINE]
          0x0246: PHI (r15v29 java.lang.Object) = (r15v28 java.lang.Object), (r15v0 java.lang.Object) binds: [B:43:0x0242, B:8:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:47:0x024d  */
        /* JADX WARN: Code duplicated, block: B:52:0x02a1  */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x00b8, code lost:
        
            if (r15.emit(r3, r14) == r0) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x016c, code lost:
        
            if (r2.emit(r3, r14) == r0) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x01c1, code lost:
        
            if (r2.emit(r3, r14) == r0) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x029b, code lost:
        
            if (r2.emit(r3, r14) == r0) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0300, code lost:
        
            if (r2.emit(r3, r14) == r0) goto L54;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:26:0x012a, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:33:0x017f, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:38:0x01c8, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:47:0x024d, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:52:0x02a1, please report this as an issue */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            int iM67892p0;
            InterfaceC20905u0 interfaceC20905u0M97863b;
            C20232n c20232n;
            C20232n c20232n2;
            InterfaceC20905u0 interfaceC20905u0;
            InterfaceC20905u0 interfaceC20905u0M97863b2;
            CustomTheme customTheme;
            Object objM10689f = C2524c.m10689f();
            switch (this.f70622m) {
                case 0:
                    C20234p.m95621b(obj);
                    iM67892p0 = C12536a.this.m67892p0();
                    if (iM67892p0 < 0) {
                        C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("未找到表盘槽位索引,无法发送设置自定义命令", new Object[0]);
                        InterfaceC2057v interfaceC2057v = C12536a.this.f70530L;
                        e eVar = e.FAILURE;
                        this.f70617h = iM67892p0;
                        this.f70622m = 1;
                        break;
                    } else {
                        C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80953a("设置自定义表盘: serial=" + C12536a.this.m67896t0() + ", slotIndex=" + iM67892p0 + ",发送 0x4C(0x02)并等待 FF 4C 应答", new Object[0]);
                        interfaceC20905u0M97863b = C20852i.m97863b(C1064x0.m5375a(C12536a.this), null, null, new a(null), 3, null);
                        C17762r.f90892k1.m86958a().m86816P3(iM67892p0);
                        b bVar = new b(interfaceC20905u0M97863b, null);
                        this.f70618i = interfaceC20905u0M97863b;
                        this.f70617h = iM67892p0;
                        this.f70622m = 2;
                        obj = C20841f3.m97835e(30000L, bVar, this);
                        if (obj != objM10689f) {
                            c20232n = (C20232n) obj;
                            InterfaceC20820b2.a.m97774a(interfaceC20905u0M97863b, null, 1, null);
                            if (c20232n == null) {
                                C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("设置自定义表盘超时,未收到 FF 4C 应答: serial=" + C12536a.this.m67896t0(), new Object[0]);
                                InterfaceC2057v interfaceC2057v2 = C12536a.this.f70530L;
                                e eVar2 = e.TIMEOUT;
                                this.f70618i = C13441l.m71974a(interfaceC20905u0M97863b);
                                this.f70619j = C13441l.m71974a(c20232n);
                                this.f70617h = iM67892p0;
                                this.f70622m = 3;
                            } else if (((Boolean) c20232n.m95609d()).booleanValue()) {
                                C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80954b("设置自定义表盘失败(FF 4C isState=false): serial=" + C12536a.this.m67896t0(), new Object[0]);
                                InterfaceC2057v interfaceC2057v3 = C12536a.this.f70530L;
                                e eVar3 = e.FAILURE;
                                this.f70618i = C13441l.m71974a(interfaceC20905u0M97863b);
                                this.f70619j = C13441l.m71974a(c20232n);
                                this.f70617h = iM67892p0;
                                this.f70622m = 4;
                            } else {
                                C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80953a("设置自定义表盘应答成功,1s 后发送 0x1A: serial=" + C12536a.this.m67896t0(), new Object[0]);
                                this.f70618i = C13441l.m71974a(interfaceC20905u0M97863b);
                                this.f70619j = C13441l.m71974a(c20232n);
                                this.f70617h = iM67892p0;
                                this.f70622m = 5;
                                if (C20917x0.m98062a(1000L, this) != objM10689f) {
                                    c20232n2 = c20232n;
                                    interfaceC20905u0 = interfaceC20905u0M97863b;
                                    interfaceC20905u0M97863b2 = C20852i.m97863b(C1064x0.m5375a(C12536a.this), null, null, new d(null), 3, null);
                                    BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                                    c cVar = new c(interfaceC20905u0M97863b2, null);
                                    this.f70618i = C13441l.m71974a(interfaceC20905u0);
                                    this.f70619j = C13441l.m71974a(c20232n2);
                                    this.f70620k = interfaceC20905u0M97863b2;
                                    this.f70617h = iM67892p0;
                                    this.f70622m = 6;
                                    obj = C20841f3.m97835e(10000L, cVar, this);
                                    if (obj != objM10689f) {
                                        customTheme = (CustomTheme) obj;
                                        InterfaceC20820b2.a.m97774a(interfaceC20905u0M97863b2, null, 1, null);
                                        if (customTheme != null) {
                                            C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80953a("设置自定义表盘成功(0x1A 已返回): serial=" + C12536a.this.m67896t0(), new Object[0]);
                                            C17762r.f90892k1.m86958a().m86876f2();
                                            BTCommandManager.getInstance().command_a2d_getThemeData();
                                            InterfaceC2057v interfaceC2057v4 = C12536a.this.f70530L;
                                            e eVar4 = e.SUCCESS;
                                            this.f70618i = C13441l.m71974a(interfaceC20905u0);
                                            this.f70619j = C13441l.m71974a(c20232n2);
                                            this.f70620k = C13441l.m71974a(interfaceC20905u0M97863b2);
                                            this.f70621l = C13441l.m71974a(customTheme);
                                            this.f70617h = iM67892p0;
                                            this.f70622m = 8;
                                        } else {
                                            C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("设置自定义表盘超时,未收到 0x1A 数据: serial=" + C12536a.this.m67896t0(), new Object[0]);
                                            InterfaceC2057v interfaceC2057v5 = C12536a.this.f70530L;
                                            e eVar5 = e.TIMEOUT;
                                            this.f70618i = C13441l.m71974a(interfaceC20905u0);
                                            this.f70619j = C13441l.m71974a(c20232n2);
                                            this.f70620k = C13441l.m71974a(interfaceC20905u0M97863b2);
                                            this.f70621l = C13441l.m71974a(customTheme);
                                            this.f70617h = iM67892p0;
                                            this.f70622m = 7;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    }
                    return objM10689f;
                case 1:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 2:
                    iM67892p0 = this.f70617h;
                    interfaceC20905u0M97863b = (InterfaceC20905u0) this.f70618i;
                    C20234p.m95621b(obj);
                    c20232n = (C20232n) obj;
                    InterfaceC20820b2.a.m97774a(interfaceC20905u0M97863b, null, 1, null);
                    if (c20232n == null) {
                        C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("设置自定义表盘超时,未收到 FF 4C 应答: serial=" + C12536a.this.m67896t0(), new Object[0]);
                        InterfaceC2057v interfaceC2057v6 = C12536a.this.f70530L;
                        e eVar6 = e.TIMEOUT;
                        this.f70618i = C13441l.m71974a(interfaceC20905u0M97863b);
                        this.f70619j = C13441l.m71974a(c20232n);
                        this.f70617h = iM67892p0;
                        this.f70622m = 3;
                        break;
                    } else {
                        if (((Boolean) c20232n.m95609d()).booleanValue()) {
                            C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80953a("设置自定义表盘应答成功,1s 后发送 0x1A: serial=" + C12536a.this.m67896t0(), new Object[0]);
                            this.f70618i = C13441l.m71974a(interfaceC20905u0M97863b);
                            this.f70619j = C13441l.m71974a(c20232n);
                            this.f70617h = iM67892p0;
                            this.f70622m = 5;
                            if (C20917x0.m98062a(1000L, this) != objM10689f) {
                                c20232n2 = c20232n;
                                interfaceC20905u0 = interfaceC20905u0M97863b;
                                interfaceC20905u0M97863b2 = C20852i.m97863b(C1064x0.m5375a(C12536a.this), null, null, new d(null), 3, null);
                                BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                                c cVar2 = new c(interfaceC20905u0M97863b2, null);
                                this.f70618i = C13441l.m71974a(interfaceC20905u0);
                                this.f70619j = C13441l.m71974a(c20232n2);
                                this.f70620k = interfaceC20905u0M97863b2;
                                this.f70617h = iM67892p0;
                                this.f70622m = 6;
                                obj = C20841f3.m97835e(10000L, cVar2, this);
                                if (obj != objM10689f) {
                                    customTheme = (CustomTheme) obj;
                                    InterfaceC20820b2.a.m97774a(interfaceC20905u0M97863b2, null, 1, null);
                                    if (customTheme != null) {
                                        C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80953a("设置自定义表盘成功(0x1A 已返回): serial=" + C12536a.this.m67896t0(), new Object[0]);
                                        C17762r.f90892k1.m86958a().m86876f2();
                                        BTCommandManager.getInstance().command_a2d_getThemeData();
                                        InterfaceC2057v interfaceC2057v7 = C12536a.this.f70530L;
                                        e eVar7 = e.SUCCESS;
                                        this.f70618i = C13441l.m71974a(interfaceC20905u0);
                                        this.f70619j = C13441l.m71974a(c20232n2);
                                        this.f70620k = C13441l.m71974a(interfaceC20905u0M97863b2);
                                        this.f70621l = C13441l.m71974a(customTheme);
                                        this.f70617h = iM67892p0;
                                        this.f70622m = 8;
                                    } else {
                                        C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("设置自定义表盘超时,未收到 0x1A 数据: serial=" + C12536a.this.m67896t0(), new Object[0]);
                                        InterfaceC2057v interfaceC2057v8 = C12536a.this.f70530L;
                                        e eVar8 = e.TIMEOUT;
                                        this.f70618i = C13441l.m71974a(interfaceC20905u0);
                                        this.f70619j = C13441l.m71974a(c20232n2);
                                        this.f70620k = C13441l.m71974a(interfaceC20905u0M97863b2);
                                        this.f70621l = C13441l.m71974a(customTheme);
                                        this.f70617h = iM67892p0;
                                        this.f70622m = 7;
                                    }
                                }
                            }
                        } else {
                            C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80954b("设置自定义表盘失败(FF 4C isState=false): serial=" + C12536a.this.m67896t0(), new Object[0]);
                            InterfaceC2057v interfaceC2057v9 = C12536a.this.f70530L;
                            e eVar9 = e.FAILURE;
                            this.f70618i = C13441l.m71974a(interfaceC20905u0M97863b);
                            this.f70619j = C13441l.m71974a(c20232n);
                            this.f70617h = iM67892p0;
                            this.f70622m = 4;
                        }
                        break;
                    }
                    return objM10689f;
                case 3:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 4:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 5:
                    iM67892p0 = this.f70617h;
                    C20232n c20232n3 = (C20232n) this.f70619j;
                    InterfaceC20905u0 interfaceC20905u1 = (InterfaceC20905u0) this.f70618i;
                    C20234p.m95621b(obj);
                    interfaceC20905u0 = interfaceC20905u1;
                    c20232n2 = c20232n3;
                    interfaceC20905u0M97863b2 = C20852i.m97863b(C1064x0.m5375a(C12536a.this), null, null, new d(null), 3, null);
                    BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                    c cVar3 = new c(interfaceC20905u0M97863b2, null);
                    this.f70618i = C13441l.m71974a(interfaceC20905u0);
                    this.f70619j = C13441l.m71974a(c20232n2);
                    this.f70620k = interfaceC20905u0M97863b2;
                    this.f70617h = iM67892p0;
                    this.f70622m = 6;
                    obj = C20841f3.m97835e(10000L, cVar3, this);
                    if (obj != objM10689f) {
                        customTheme = (CustomTheme) obj;
                        InterfaceC20820b2.a.m97774a(interfaceC20905u0M97863b2, null, 1, null);
                        if (customTheme != null) {
                            C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80953a("设置自定义表盘成功(0x1A 已返回): serial=" + C12536a.this.m67896t0(), new Object[0]);
                            C17762r.f90892k1.m86958a().m86876f2();
                            BTCommandManager.getInstance().command_a2d_getThemeData();
                            InterfaceC2057v interfaceC2057v10 = C12536a.this.f70530L;
                            e eVar10 = e.SUCCESS;
                            this.f70618i = C13441l.m71974a(interfaceC20905u0);
                            this.f70619j = C13441l.m71974a(c20232n2);
                            this.f70620k = C13441l.m71974a(interfaceC20905u0M97863b2);
                            this.f70621l = C13441l.m71974a(customTheme);
                            this.f70617h = iM67892p0;
                            this.f70622m = 8;
                        } else {
                            C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("设置自定义表盘超时,未收到 0x1A 数据: serial=" + C12536a.this.m67896t0(), new Object[0]);
                            InterfaceC2057v interfaceC2057v11 = C12536a.this.f70530L;
                            e eVar11 = e.TIMEOUT;
                            this.f70618i = C13441l.m71974a(interfaceC20905u0);
                            this.f70619j = C13441l.m71974a(c20232n2);
                            this.f70620k = C13441l.m71974a(interfaceC20905u0M97863b2);
                            this.f70621l = C13441l.m71974a(customTheme);
                            this.f70617h = iM67892p0;
                            this.f70622m = 7;
                        }
                        break;
                    }
                    return objM10689f;
                case 6:
                    iM67892p0 = this.f70617h;
                    interfaceC20905u0M97863b2 = (InterfaceC20905u0) this.f70620k;
                    c20232n2 = (C20232n) this.f70619j;
                    interfaceC20905u0 = (InterfaceC20905u0) this.f70618i;
                    C20234p.m95621b(obj);
                    customTheme = (CustomTheme) obj;
                    InterfaceC20820b2.a.m97774a(interfaceC20905u0M97863b2, null, 1, null);
                    if (customTheme != null) {
                        C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80959n("设置自定义表盘超时,未收到 0x1A 数据: serial=" + C12536a.this.m67896t0(), new Object[0]);
                        InterfaceC2057v interfaceC2057v12 = C12536a.this.f70530L;
                        e eVar12 = e.TIMEOUT;
                        this.f70618i = C13441l.m71974a(interfaceC20905u0);
                        this.f70619j = C13441l.m71974a(c20232n2);
                        this.f70620k = C13441l.m71974a(interfaceC20905u0M97863b2);
                        this.f70621l = C13441l.m71974a(customTheme);
                        this.f70617h = iM67892p0;
                        this.f70622m = 7;
                        break;
                    } else {
                        C15836a.f84054a.m80962q(C12536a.this.m8338O()).mo80953a("设置自定义表盘成功(0x1A 已返回): serial=" + C12536a.this.m67896t0(), new Object[0]);
                        C17762r.f90892k1.m86958a().m86876f2();
                        BTCommandManager.getInstance().command_a2d_getThemeData();
                        InterfaceC2057v interfaceC2057v13 = C12536a.this.f70530L;
                        e eVar13 = e.SUCCESS;
                        this.f70618i = C13441l.m71974a(interfaceC20905u0);
                        this.f70619j = C13441l.m71974a(c20232n2);
                        this.f70620k = C13441l.m71974a(interfaceC20905u0M97863b2);
                        this.f70621l = C13441l.m71974a(customTheme);
                        this.f70617h = iM67892p0;
                        this.f70622m = 8;
                        break;
                    }
                    return objM10689f;
                case 7:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                case 8:
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                default:
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$l$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$setCustomMassiveDial$1$responseDeferred$1", m71961f = "DialDetailViewModel.kt", m71962l = {355}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20232n<? extends Integer, ? extends Boolean>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70624h;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$l$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$setCustomMassiveDial$1$responseDeferred$1$1", m71961f = "DialDetailViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21619a extends AbstractC13442m implements InterfaceC16571p<C20232n<? extends Integer, ? extends Boolean>, InterfaceC2014e<? super Boolean>, Object> {

                /* JADX INFO: renamed from: h */
                public int f70625h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f70626i;

                public C21619a(InterfaceC2014e<? super C21619a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    C21619a c21619a = new C21619a(interfaceC2014e);
                    c21619a.f70626i = obj;
                    return c21619a;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C20232n c20232n = (C20232n) this.f70626i;
                    C2524c.m10689f();
                    if (this.f70625h == 0) {
                        C20234p.m95621b(obj);
                        return C13431b.m71954a(((Number) c20232n.m95608c()).intValue() == 2);
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }

                @Override // no.InterfaceC16571p
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(C20232n<Integer, Boolean> c20232n, InterfaceC2014e<? super Boolean> interfaceC2014e) {
                    return ((C21619a) create(c20232n, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            public a(InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(interfaceC2014e);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20232n<Integer, Boolean>> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70624h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC2021a0<C20232n<Integer, Boolean>> interfaceC2021a0M86856a2 = C17762r.f90892k1.m86958a().m86856a2();
                C21619a c21619a = new C21619a(null);
                this.f70624h = 1;
                Object objM8714t = C2030f.m8714t(interfaceC2021a0M86856a2, c21619a, this);
                return objM8714t == objM10689f ? objM10689f : objM8714t;
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20232n<? extends Integer, ? extends Boolean>> interfaceC2014e) {
                return invoke2(interfaceC20877n0, (InterfaceC2014e<? super C20232n<Integer, Boolean>>) interfaceC2014e);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.a$l$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailViewModel$setCustomMassiveDial$1$result$1", m71961f = "DialDetailViewModel.kt", m71962l = {358}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20232n<? extends Integer, ? extends Boolean>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70627h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC20905u0<C20232n<Integer, Boolean>> f70628i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC20905u0<C20232n<Integer, Boolean>> interfaceC20905u0, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70628i = interfaceC20905u0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f70628i, interfaceC2014e);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20232n<Integer, Boolean>> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70627h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20905u0<C20232n<Integer, Boolean>> interfaceC20905u0 = this.f70628i;
                this.f70627h = 1;
                Object objMo76751o0 = interfaceC20905u0.mo76751o0(this);
                return objMo76751o0 == objM10689f ? objM10689f : objMo76751o0;
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20232n<? extends Integer, ? extends Boolean>> interfaceC2014e) {
                return invoke2(interfaceC20877n0, (InterfaceC2014e<? super C20232n<Integer, Boolean>>) interfaceC2014e);
            }
        }
    }
}
