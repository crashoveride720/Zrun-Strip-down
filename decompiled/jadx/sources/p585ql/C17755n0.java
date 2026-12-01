package p585ql;

import bo.InterfaceC2014e;
import ca.C2159b;
import cm.C2271k1;
import co.C2524c;
import com.drake.net.exception.NetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.C15552r;
import kp.InterfaceC15559f;
import ma.C15935b;
import ma.C15938e;
import ma.C15939f;
import ma.EnumC15937d;
import mp.C16254b1;
import mp.C16265d2;
import mp.C16284h1;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import np.AbstractC16581b;
import np.C16589f;
import np.C16613x;
import okhttp3.Response;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p278d8.C13028e;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p411ja.C14805a;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p687vo.C19626o;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20803r;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;

/* JADX INFO: renamed from: ql.n0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17755n0 {

    /* JADX INFO: renamed from: a */
    public static final C17755n0 f90816a = new C17755n0();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20877n0 f90817b = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: c */
    public static final AbstractC16581b f90818c = C16613x.m83265b(null, new InterfaceC16567l() { // from class: ql.m0
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C17755n0.m86616a((C16589f) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: d */
    public static final InterfaceC2058w<AbstractC17759p0> f90819d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC2041k0<AbstractC17759p0> f90820e;

    /* JADX INFO: renamed from: ql.n0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.OTACheckManager$checkOTAVersion$1", m71961f = "OTACheckManager.kt", m71962l = {116, 130}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f90830h;

        /* JADX INFO: renamed from: i */
        public Object f90831i;

        /* JADX INFO: renamed from: j */
        public int f90832j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f90833k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int f90834l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f90835m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ String f90836n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ String f90837o;

        /* JADX INFO: renamed from: ql.n0$b$a */
        @InterfaceC13435f(m71960c = "com.drake.net.NetCoroutineKt$Post$1", m71961f = "NetCoroutine.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C2271k1>, Object> {

            /* JADX INFO: renamed from: h */
            public int f90838h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f90839i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f90840j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f90841k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f90842l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f90840j = str;
                this.f90841k = obj;
                this.f90842l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f90840j, this.f90841k, this.f90842l, interfaceC2014e);
                aVar.f90839i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C2271k1> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f90838h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f90839i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15935b c15935b = new C15935b();
                String str = this.f90840j;
                Object obj2 = this.f90841k;
                InterfaceC16567l interfaceC16567l = this.f90842l;
                c15935b.m81405u(str);
                c15935b.mo81404t(EnumC15937d.POST);
                c15935b.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15935b.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15935b);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935b.m81395k(), C15512k0.m79901j(C2271k1.class));
                Response responseExecute = c15935b.m81394j().newCall(c15935b.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(C2271k1.class)), responseExecute);
                    if (objMo73705a != null) {
                        return (C2271k1) objMo73705a;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.zijun.zrun.model.UpgradeInfoModel");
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
        public b(int i10, String str, String str2, String str3, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90834l = i10;
            this.f90835m = str;
            this.f90836n = str2;
            this.f90837o = str3;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m86650j(List list, C15935b c15935b) {
            c15935b.m81402r("Content-type", "application/json");
            C20232n[] c20232nArr = (C20232n[]) list.toArray(new C20232n[0]);
            c15935b.m81409C((C20232n[]) Arrays.copyOf(c20232nArr, c20232nArr.length));
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            b bVar = new b(this.f90834l, this.f90835m, this.f90836n, this.f90837o, interfaceC2014e);
            bVar.f90833k = obj;
            return bVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:68:0x0296  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0107, code lost:
        
            if (r3 == r8) goto L27;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            String str2;
            int i10;
            String message;
            Object objM86982h;
            String str3;
            final List listM97730q;
            String str4;
            String str5;
            Object obj2;
            Object objMo76751o0;
            String str6 = "";
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f90833k;
            Object objM10689f = C2524c.m10689f();
            int i11 = this.f90832j;
            try {
                try {
                    if (i11 == 0) {
                        C20234p.m95621b(obj);
                        C17765s0 c17765s0 = C17765s0.f91478a;
                        int i12 = this.f90834l;
                        String str7 = this.f90835m;
                        this.f90833k = interfaceC20877n0;
                        this.f90832j = 1;
                        objM86982h = c17765s0.m86982h(i12, str7, this);
                        if (objM86982h == objM10689f) {
                        }
                        return objM10689f;
                    }
                    if (i11 == 1) {
                        C20234p.m95621b(obj);
                        objM86982h = obj;
                    } else {
                        if (i11 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                        str4 = "OTACheckManager";
                        str5 = "）";
                        objMo76751o0 = obj;
                        obj2 = "OTA";
                    }
                    C2271k1 c2271k1 = (C2271k1) objMo76751o0;
                    C15836a.a aVar = C15836a.f84054a;
                    str = str4;
                    try {
                        i10 = 0;
                        try {
                            aVar.m80962q(str).mo80953a("获取升级信息成功（type=" + this.f90836n + "）：" + c2271k1, new Object[0]);
                            C21275b0 c21275b0 = C21275b0.f103086a;
                            String strM99174n = c21275b0.m99174n("device_mac", "");
                            if (strM99174n == null) {
                                strM99174n = "";
                            }
                            if (strM99174n.length() > 0) {
                                C17755n0.f90816a.m86637v(strM99174n, System.currentTimeMillis());
                            }
                            String strM9493a = c2271k1.m9489a().m9493a();
                            String strM9497e = c2271k1.m9489a().m9497e();
                            if (strM9493a.length() > 0) {
                                aVar.m80962q(str).mo80956h("发现新版本（type=" + this.f90836n + "）：" + strM9497e + ", homePopStyle=" + c2271k1.m9489a().m9494b(), new Object[0]);
                                String str8 = strM99174n;
                                C17755n0.f90819d.setValue(new AbstractC17759p0.c(strM9493a, strM9497e, c2271k1.m9489a().m9494b(), this.f90836n, str8, c2271k1.m9489a().m9495c(), c2271k1.m9489a().m9496d(), 0L, 128, null));
                                if (c2271k1.m9489a().m9494b() != 0) {
                                    C17755n0.f90816a.m86638w(str8, strM9493a, strM9497e, c2271k1.m9489a().m9494b(), this.f90836n, c2271k1.m9489a().m9495c(), c2271k1.m9489a().m9496d());
                                } else {
                                    C17755n0.f90816a.m86625j(str8);
                                }
                            } else {
                                if (C15526s.m79938b(this.f90836n, obj2)) {
                                    String strM99174n2 = c21275b0.m99174n("device_ui_version", "");
                                    if (strM99174n2 != null) {
                                        str6 = strM99174n2;
                                    }
                                    if (str6.length() > 0) {
                                        aVar.m80962q(str).mo80953a("固件已最新，链式检查 UI 资源版本 ".concat(str6), new Object[0]);
                                        C17755n0.f90816a.m86622f(true, "UI");
                                        return C20221e0.f100007a;
                                    }
                                }
                                C15836a.b bVarM80962q = aVar.m80962q(str);
                                String str9 = this.f90836n;
                                StringBuilder sb2 = new StringBuilder("当前已是最新版本（type=");
                                sb2.append(str9);
                                str2 = str5;
                                try {
                                    sb2.append(str2);
                                    bVarM80962q.mo80956h(sb2.toString(), new Object[0]);
                                    C17755n0.f90816a.m86625j(strM99174n);
                                    C17755n0.f90819d.setValue(AbstractC17759p0.e.f90856a);
                                } catch (Exception e10) {
                                    e = e10;
                                    C15836a.f84054a.m80962q(str).mo80955c(e, "检查更新失败（type=" + this.f90836n + str2, new Object[i10]);
                                    InterfaceC2058w interfaceC2058w = C17755n0.f90819d;
                                    message = e.getMessage();
                                    if (message == null) {
                                        message = "网络请求失败";
                                    }
                                    interfaceC2058w.setValue(new AbstractC17759p0.a(message));
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            str2 = str5;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        str2 = str5;
                        i10 = 0;
                        C15836a.f84054a.m80962q(str).mo80955c(e, "检查更新失败（type=" + this.f90836n + str2, new Object[i10]);
                        InterfaceC2058w interfaceC2058w2 = C17755n0.f90819d;
                        message = e.getMessage();
                        if (message == null) {
                            message = "网络请求失败";
                        }
                        interfaceC2058w2.setValue(new AbstractC17759p0.a(message));
                        return C20221e0.f100007a;
                    }
                    return C20221e0.f100007a;
                    C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new a("https://www.zgntec.com/hy-cloud/app/" + this.f90837o + "/upgrade", null, new InterfaceC16567l() { // from class: ql.o0
                        @Override // no.InterfaceC16567l
                        public final Object invoke(Object obj3) {
                            return C17755n0.b.m86650j(listM97730q, (C15935b) obj3);
                        }
                    }, null), 2, null));
                    this.f90833k = C13441l.m71974a(interfaceC20877n0);
                    this.f90830h = C13441l.m71974a(str3);
                    this.f90831i = C13441l.m71974a(listM97730q);
                    this.f90832j = 2;
                    objMo76751o0 = c14805a.mo76751o0(this);
                } catch (Exception e13) {
                    e = e13;
                    str2 = str5;
                    str = str4;
                    i10 = 0;
                    C15836a.f84054a.m80962q(str).mo80955c(e, "检查更新失败（type=" + this.f90836n + str2, new Object[i10]);
                    InterfaceC2058w interfaceC2058w3 = C17755n0.f90819d;
                    message = e.getMessage();
                    if (message == null) {
                        message = "网络请求失败";
                    }
                    interfaceC2058w3.setValue(new AbstractC17759p0.a(message));
                    return C20221e0.f100007a;
                }
                str3 = (String) objM86982h;
                listM97730q = C20803r.m97730q(C20238t.m95628a("model", str3), C20238t.m95628a("type", this.f90836n), C20238t.m95628a("version", this.f90835m));
                if (C15526s.m79938b(this.f90836n, "OTA")) {
                    listM97730q.add(C20238t.m95628a("appversion", "2.9.9"));
                }
                str4 = "OTACheckManager";
                str5 = "）";
                obj2 = "OTA";
            } catch (Exception e14) {
                e = e14;
                str = "OTACheckManager";
                str2 = "）";
            }
        }
    }

    static {
        InterfaceC2058w<AbstractC17759p0> interfaceC2058wM8759a = C2045m0.m8759a(AbstractC17759p0.d.f90855a);
        f90819d = interfaceC2058wM8759a;
        f90820e = C2030f.m8696b(interfaceC2058wM8759a);
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m86616a(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m86621g(C17755n0 c17755n0, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            str = "OTA";
        }
        c17755n0.m86622f(z10, str);
    }

    /* JADX INFO: renamed from: f */
    public final void m86622f(boolean z10, String str) {
        String str2;
        List listM97725l;
        str.getClass();
        if (z10 || !m86630o()) {
            InterfaceC2058w<AbstractC17759p0> interfaceC2058w = f90819d;
            interfaceC2058w.setValue(AbstractC17759p0.b.f90846a);
            C21275b0 c21275b0 = C21275b0.f103086a;
            int iM99171i = c21275b0.m99171i("device_serial_num", -1);
            String strM86628m = m86628m();
            if (iM99171i == -1) {
                C15836a.f84054a.m80962q("OTACheckManager").mo80954b("设备信息不完整，无法检查版本", new Object[0]);
                interfaceC2058w.setValue(new AbstractC17759p0.a("设备信息不完整"));
                return;
            }
            if (C15526s.m79938b(str, "UI")) {
                String strM99174n = c21275b0.m99174n("device_ui_version", "");
                str2 = strM99174n != null ? strM99174n : "";
                if (str2.length() == 0) {
                    C15836a.f84054a.m80962q("OTACheckManager").mo80954b("UI 版本为空，无法检查 UI 升级", new Object[0]);
                    interfaceC2058w.setValue(new AbstractC17759p0.a("UI 版本为空"));
                    return;
                }
            } else {
                String strM99174n2 = c21275b0.m99174n("device_firmware_version", "");
                str2 = strM99174n2 != null ? strM99174n2 : "";
                if (str2.length() == 0) {
                    C15836a.f84054a.m80962q("OTACheckManager").mo80954b("设备信息不完整，无法检查版本", new Object[0]);
                    interfaceC2058w.setValue(new AbstractC17759p0.a("设备信息不完整"));
                    return;
                }
                List<String> listM93977i = new C19626o("\\.").m93977i(str2, 0);
                if (!listM93977i.isEmpty()) {
                    ListIterator<String> listIterator = listM93977i.listIterator(listM93977i.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            listM97725l = C20803r.m97725l();
                            break;
                        } else if (listIterator.previous().length() != 0) {
                            listM97725l = C20771a0.m97557w0(listM93977i, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                } else {
                    listM97725l = C20803r.m97725l();
                    break;
                }
                String[] strArr = (String[]) listM97725l.toArray(new String[0]);
                if (strArr.length <= 3) {
                    C15836a.f84054a.m80962q("OTACheckManager").mo80954b("固件版本格式不正确: ".concat(str2), new Object[0]);
                    f90819d.setValue(new AbstractC17759p0.a("固件版本格式不正确"));
                    return;
                }
                str2 = strArr[1] + "." + strArr[2] + "." + strArr[3];
            }
            C20852i.m97865d(f90817b, null, null, new b(iM99171i, str2, str, strM86628m, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m86623h(Map<String, Long> map) {
        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        Iterator<Map.Entry<String, Long>> it = map.entrySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().getValue().longValue() < jCurrentTimeMillis) {
                it.remove();
                i10++;
            }
        }
        if (i10 > 0) {
            C15836a.f84054a.m80962q("OTACheckManager").mo80953a("已清理 " + i10 + " 条过期OTA检测记录", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m86624i() {
        a aVarM86629n = m86629n();
        if (aVarM86629n == null) {
            return;
        }
        C21275b0.f103086a.m99178s("kv_ota_pending_force_upgrade");
        C15836a.f84054a.m80962q("OTACheckManager").mo80956h("已无条件清除待弹窗记录: " + aVarM86629n.m86641a() + " -> " + aVarM86629n.m86647g(), new Object[0]);
    }

    /* JADX INFO: renamed from: j */
    public final void m86625j(String str) {
        a aVarM86629n = m86629n();
        if (aVarM86629n != null && C15526s.m79938b(aVarM86629n.m86641a(), str)) {
            C21275b0.f103086a.m99178s("kv_ota_pending_force_upgrade");
            C15836a.f84054a.m80962q("OTACheckManager").mo80953a("已清除待弹窗记录: " + str, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: k */
    public final Map<String, Long> m86626k() {
        String strM99174n = C21275b0.f103086a.m99174n("kv_ota_check_records", "");
        String str = strM99174n != null ? strM99174n : "";
        if (str.length() == 0) {
            return new LinkedHashMap();
        }
        try {
            AbstractC16581b abstractC16581b = f90818c;
            abstractC16581b.m83166d();
            return C20795m0.m97658x((Map) abstractC16581b.m83163a(new C16254b1(C16360x2.f85588a, C16284h1.f85469a), str));
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("OTACheckManager").mo80955c(e10, "解析OTA检测记录失败", new Object[0]);
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC2041k0<AbstractC17759p0> m86627l() {
        return f90820e;
    }

    /* JADX INFO: renamed from: m */
    public final String m86628m() {
        return C21275b0.f103086a.m99167a("test_mode", false) ? "dev" : "prod";
    }

    /* JADX INFO: renamed from: n */
    public final a m86629n() {
        String strM99174n = C21275b0.f103086a.m99174n("kv_ota_pending_force_upgrade", "");
        String str = strM99174n != null ? strM99174n : "";
        if (str.length() == 0) {
            return null;
        }
        try {
            AbstractC16581b abstractC16581b = f90818c;
            abstractC16581b.m83166d();
            return (a) abstractC16581b.m83163a(a.Companion.serializer(), str);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("OTACheckManager").mo80955c(e10, "解析待弹窗记录失败", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m86630o() {
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        String str = strM99174n != null ? strM99174n : "";
        if (str.length() == 0) {
            C15836a.f84054a.m80962q("OTACheckManager").mo80953a("设备MAC为空，允许检测", new Object[0]);
            return false;
        }
        Long l10 = m86626k().get(str);
        if (l10 == null) {
            C15836a.f84054a.m80962q("OTACheckManager").mo80953a("设备 " + str + " 无检测记录，允许检测", new Object[0]);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l10.longValue();
        boolean z10 = jCurrentTimeMillis < 43200000;
        C15836a.f84054a.m80962q("OTACheckManager").mo80953a("设备 " + str + " 距上次检测 " + ((jCurrentTimeMillis / ((long) 1000)) / ((long) 60)) + " 分钟，" + (z10 ? "跳过" : "允许") + "检测", new Object[0]);
        return z10;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m86631p() {
        a aVarM86629n = m86629n();
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        String str = strM99174n != null ? strM99174n : "";
        boolean z10 = aVarM86629n != null && str.length() > 0 && C15526s.m79938b(aVarM86629n.m86641a(), str);
        C15836a.f84054a.m80962q("OTACheckManager").mo80953a("待弹窗记录检查: pending=" + (aVarM86629n != null ? aVarM86629n.m86641a() : null) + "->" + (aVarM86629n != null ? aVarM86629n.m86647g() : null) + ", 当前MAC=" + str + ", 命中=" + z10, new Object[0]);
        return z10;
    }

    /* JADX INFO: renamed from: q */
    public final void m86632q() {
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        String str = strM99174n != null ? strM99174n : "";
        if (str.length() > 0) {
            m86637v(str, System.currentTimeMillis());
        }
        m86624i();
        f90819d.setValue(AbstractC17759p0.d.f90855a);
        C15836a.f84054a.m80962q("OTACheckManager").mo80953a("已标记当前设备检查过OTA", new Object[0]);
    }

    /* JADX INFO: renamed from: r */
    public final void m86633r() {
        m86632q();
    }

    /* JADX INFO: renamed from: s */
    public final void m86634s() {
        m86624i();
        f90819d.setValue(AbstractC17759p0.d.f90855a);
        C15836a.f84054a.m80962q("OTACheckManager").mo80953a("设备解绑，已清除待弹窗记录并复位OTA状态", new Object[0]);
    }

    /* JADX INFO: renamed from: t */
    public final void m86635t() {
        InterfaceC2058w<AbstractC17759p0> interfaceC2058w = f90819d;
        if ((interfaceC2058w.getValue() instanceof AbstractC17759p0.c) || (interfaceC2058w.getValue() instanceof AbstractC17759p0.b)) {
            return;
        }
        C17762r.a aVar = C17762r.f90892k1;
        if (aVar.m86958a().m86799K1().getValue().intValue() != aVar.m86960c()) {
            C15836a.f84054a.m80962q("OTACheckManager").mo80953a("重放待弹窗：设备未连接，跳过（等待连接后复检）", new Object[0]);
            return;
        }
        a aVarM86629n = m86629n();
        if (aVarM86629n == null) {
            C15836a.f84054a.m80962q("OTACheckManager").mo80953a("重放待弹窗：无记录，跳过", new Object[0]);
            return;
        }
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        String str = strM99174n != null ? strM99174n : "";
        if (str.length() == 0 || !C15526s.m79938b(aVarM86629n.m86641a(), str)) {
            C15836a.f84054a.m80962q("OTACheckManager").mo80953a("重放待弹窗：MAC不匹配（记录=" + aVarM86629n.m86641a() + ", 当前=" + str + "），跳过", new Object[0]);
            return;
        }
        interfaceC2058w.setValue(new AbstractC17759p0.c(aVarM86629n.m86642b(), aVarM86629n.m86647g(), aVarM86629n.m86643c(), aVarM86629n.m86644d(), aVarM86629n.m86641a(), aVarM86629n.m86645e(), aVarM86629n.m86646f(), 0L, 128, null));
        C15836a.f84054a.m80962q("OTACheckManager").mo80956h("重放待弹窗状态触发弹窗: " + str + " -> " + aVarM86629n.m86647g() + ", homePopStyle=" + aVarM86629n.m86643c(), new Object[0]);
    }

    /* JADX INFO: renamed from: u */
    public final void m86636u() {
        f90819d.setValue(AbstractC17759p0.d.f90855a);
    }

    /* JADX INFO: renamed from: v */
    public final void m86637v(String str, long j10) {
        Map<String, Long> mapM86626k = m86626k();
        mapM86626k.put(str, Long.valueOf(j10));
        m86623h(mapM86626k);
        C21275b0 c21275b0 = C21275b0.f103086a;
        AbstractC16581b abstractC16581b = f90818c;
        abstractC16581b.m83166d();
        c21275b0.m99175p("kv_ota_check_records", abstractC16581b.m83164b(new C16254b1(C16360x2.f85588a, C16284h1.f85469a), mapM86626k));
        C15836a.f84054a.m80962q("OTACheckManager").mo80953a("已保存设备 " + str + " 的检测时间: " + j10, new Object[0]);
    }

    /* JADX INFO: renamed from: w */
    public final void m86638w(String str, String str2, String str3, int i10, String str4, String str5, String str6) {
        if (str.length() == 0) {
            return;
        }
        a aVar = new a(str, str2, str3, i10, str4, System.currentTimeMillis(), str5, str6);
        C21275b0 c21275b0 = C21275b0.f103086a;
        AbstractC16581b abstractC16581b = f90818c;
        abstractC16581b.m83166d();
        c21275b0.m99175p("kv_ota_pending_force_upgrade", abstractC16581b.m83164b(a.Companion.serializer(), aVar));
        C15836a.f84054a.m80962q("OTACheckManager").mo80956h("已保存待弹窗记录: " + str + " -> " + str3 + " (type=" + str4 + ", homePopStyle=" + i10 + ")", new Object[0]);
    }

    /* JADX INFO: renamed from: x */
    public final void m86639x(String str, String str2, String str3, int i10, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        String str6 = strM99174n == null ? "" : strM99174n;
        if (str.length() <= 0 || i10 == 0) {
            m86625j(str6);
        } else {
            m86638w(str6, str, str2, i10, str3, str4, str5);
        }
    }

    /* JADX INFO: renamed from: ql.n0$a */
    @InterfaceC14683j
    public static final class a {
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: a */
        public final String f90821a;

        /* JADX INFO: renamed from: b */
        public final String f90822b;

        /* JADX INFO: renamed from: c */
        public final String f90823c;

        /* JADX INFO: renamed from: d */
        public final int f90824d;

        /* JADX INFO: renamed from: e */
        public final String f90825e;

        /* JADX INFO: renamed from: f */
        public final long f90826f;

        /* JADX INFO: renamed from: g */
        public final String f90827g;

        /* JADX INFO: renamed from: h */
        public final String f90828h;

        /* JADX INFO: renamed from: ql.n0$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C21761a implements InterfaceC16308m0<a> {

            /* JADX INFO: renamed from: a */
            public static final C21761a f90829a;
            private static final InterfaceC15559f descriptor;

            static {
                C21761a c21761a = new C21761a();
                f90829a = c21761a;
                C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.core.manager.OTACheckManager.PendingOtaPopup", c21761a, 8);
                c16285h2.m82291n("deviceMac", false);
                c16285h2.m82291n("downloadUrl", false);
                c16285h2.m82291n("versionInfo", false);
                c16285h2.m82291n("homePopStyle", true);
                c16285h2.m82291n("otaType", false);
                c16285h2.m82291n("timestamp", false);
                c16285h2.m82291n("upgradeContent", true);
                c16285h2.m82291n("upgradeTitle", true);
                descriptor = c16285h2;
            }

            @Override // p399ip.InterfaceC14674a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final a deserialize(InterfaceC15834e interfaceC15834e) {
                String strMo80888H;
                String strMo80888H2;
                String str;
                int i10;
                int i11;
                String str2;
                String str3;
                String str4;
                long j10;
                interfaceC15834e.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
                if (interfaceC15832cMo80893c.mo80902o()) {
                    strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                    String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                    String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                    int iMo80894e = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 3);
                    String strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                    long jMo80896h = interfaceC15832cMo80893c.mo80896h(interfaceC15559f, 5);
                    String strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 6);
                    strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 7);
                    str = strMo80888H6;
                    i10 = 255;
                    i11 = iMo80894e;
                    str2 = strMo80888H5;
                    str3 = strMo80888H4;
                    str4 = strMo80888H3;
                    j10 = jMo80896h;
                } else {
                    strMo80888H = null;
                    String strMo80888H7 = null;
                    String strMo80888H8 = null;
                    String strMo80888H9 = null;
                    boolean z10 = true;
                    int i12 = 0;
                    int iMo80894e2 = 0;
                    long jMo80896h2 = 0;
                    String strMo80888H10 = null;
                    String strMo80888H11 = null;
                    while (z10) {
                        int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                        switch (iMo80945g) {
                            case -1:
                                z10 = false;
                                break;
                            case 0:
                                strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                                i12 |= 1;
                                break;
                            case 1:
                                strMo80888H9 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                                i12 |= 2;
                                break;
                            case 2:
                                strMo80888H8 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                                i12 |= 4;
                                break;
                            case 3:
                                iMo80894e2 = interfaceC15832cMo80893c.mo80894e(interfaceC15559f, 3);
                                i12 |= 8;
                                break;
                            case 4:
                                strMo80888H7 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                                i12 |= 16;
                                break;
                            case 5:
                                jMo80896h2 = interfaceC15832cMo80893c.mo80896h(interfaceC15559f, 5);
                                i12 |= 32;
                                break;
                            case 6:
                                strMo80888H11 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 6);
                                i12 |= 64;
                                break;
                            case 7:
                                strMo80888H10 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 7);
                                i12 |= 128;
                                break;
                            default:
                                C14528d0.m75867a(iMo80945g);
                                return null;
                        }
                    }
                    strMo80888H2 = strMo80888H10;
                    str = strMo80888H11;
                    i10 = i12;
                    i11 = iMo80894e2;
                    str2 = strMo80888H7;
                    str3 = strMo80888H8;
                    str4 = strMo80888H9;
                    j10 = jMo80896h2;
                }
                String str5 = strMo80888H;
                interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
                return new a(i10, str5, str4, str3, i11, str2, j10, str, strMo80888H2, null);
            }

            @Override // p399ip.InterfaceC14685l
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC15835f interfaceC15835f, a aVar) {
                interfaceC15835f.getClass();
                aVar.getClass();
                InterfaceC15559f interfaceC15559f = descriptor;
                InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
                a.m86640h(aVar, interfaceC15833dMo80921c, interfaceC15559f);
                interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
            }

            @Override // mp.InterfaceC16308m0
            public final InterfaceC14675b<?>[] childSerializers() {
                C16360x2 c16360x2 = C16360x2.f85588a;
                return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2, C16354w0.f85579a, c16360x2, C16284h1.f85469a, c16360x2, c16360x2};
            }

            @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
            public final InterfaceC15559f getDescriptor() {
                return descriptor;
            }

            @Override // mp.InterfaceC16308m0
            public InterfaceC14675b<?>[] typeParametersSerializers() {
                return super.typeParametersSerializers();
            }
        }

        public /* synthetic */ a(int i10, String str, String str2, String str3, int i11, String str4, long j10, String str5, String str6, C16340s2 c16340s2) {
            if (55 != (i10 & 55)) {
                C16265d2.m82246a(i10, 55, C21761a.f90829a.getDescriptor());
            }
            this.f90821a = str;
            this.f90822b = str2;
            this.f90823c = str3;
            if ((i10 & 8) == 0) {
                this.f90824d = 1;
            } else {
                this.f90824d = i11;
            }
            this.f90825e = str4;
            this.f90826f = j10;
            if ((i10 & 64) == 0) {
                this.f90827g = "";
            } else {
                this.f90827g = str5;
            }
            if ((i10 & 128) == 0) {
                this.f90828h = "1";
            } else {
                this.f90828h = str6;
            }
        }

        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ void m86640h(a aVar, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, aVar.f90821a);
            interfaceC15833d.mo80917F(interfaceC15559f, 1, aVar.f90822b);
            interfaceC15833d.mo80917F(interfaceC15559f, 2, aVar.f90823c);
            if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || aVar.f90824d != 1) {
                interfaceC15833d.mo80932o(interfaceC15559f, 3, aVar.f90824d);
            }
            interfaceC15833d.mo80917F(interfaceC15559f, 4, aVar.f90825e);
            interfaceC15833d.mo80929l(interfaceC15559f, 5, aVar.f90826f);
            if (interfaceC15833d.mo80926i(interfaceC15559f, 6) || !C15526s.m79938b(aVar.f90827g, "")) {
                interfaceC15833d.mo80917F(interfaceC15559f, 6, aVar.f90827g);
            }
            if (!interfaceC15833d.mo80926i(interfaceC15559f, 7) && C15526s.m79938b(aVar.f90828h, "1")) {
                return;
            }
            interfaceC15833d.mo80917F(interfaceC15559f, 7, aVar.f90828h);
        }

        /* JADX INFO: renamed from: a */
        public final String m86641a() {
            return this.f90821a;
        }

        /* JADX INFO: renamed from: b */
        public final String m86642b() {
            return this.f90822b;
        }

        /* JADX INFO: renamed from: c */
        public final int m86643c() {
            return this.f90824d;
        }

        /* JADX INFO: renamed from: d */
        public final String m86644d() {
            return this.f90825e;
        }

        /* JADX INFO: renamed from: e */
        public final String m86645e() {
            return this.f90827g;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f90821a, aVar.f90821a) && C15526s.m79938b(this.f90822b, aVar.f90822b) && C15526s.m79938b(this.f90823c, aVar.f90823c) && this.f90824d == aVar.f90824d && C15526s.m79938b(this.f90825e, aVar.f90825e) && this.f90826f == aVar.f90826f && C15526s.m79938b(this.f90827g, aVar.f90827g) && C15526s.m79938b(this.f90828h, aVar.f90828h);
        }

        /* JADX INFO: renamed from: f */
        public final String m86646f() {
            return this.f90828h;
        }

        /* JADX INFO: renamed from: g */
        public final String m86647g() {
            return this.f90823c;
        }

        public int hashCode() {
            return (((((((((((((this.f90821a.hashCode() * 31) + this.f90822b.hashCode()) * 31) + this.f90823c.hashCode()) * 31) + Integer.hashCode(this.f90824d)) * 31) + this.f90825e.hashCode()) * 31) + Long.hashCode(this.f90826f)) * 31) + this.f90827g.hashCode()) * 31) + this.f90828h.hashCode();
        }

        public String toString() {
            return "PendingOtaPopup(deviceMac=" + this.f90821a + ", downloadUrl=" + this.f90822b + ", versionInfo=" + this.f90823c + ", homePopStyle=" + this.f90824d + ", otaType=" + this.f90825e + ", timestamp=" + this.f90826f + ", upgradeContent=" + this.f90827g + ", upgradeTitle=" + this.f90828h + ")";
        }

        /* JADX INFO: renamed from: ql.n0$a$b */
        public static final class b {
            public b() {
            }

            public final InterfaceC14675b<a> serializer() {
                return C21761a.f90829a;
            }

            public /* synthetic */ b(C15509j c15509j) {
                this();
            }
        }

        public a(String str, String str2, String str3, int i10, String str4, long j10, String str5, String str6) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            str5.getClass();
            str6.getClass();
            this.f90821a = str;
            this.f90822b = str2;
            this.f90823c = str3;
            this.f90824d = i10;
            this.f90825e = str4;
            this.f90826f = j10;
            this.f90827g = str5;
            this.f90828h = str6;
        }
    }
}
