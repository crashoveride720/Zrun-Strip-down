package com.zijun.zrun.p266ui.device.connect;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import androidx.lifecycle.C1064x0;
import ao.C1301a;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.location.BDLocation;
import com.blankj.utilcode.util.C8191c;
import com.clj.fastble.data.BleDevice;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.jl_rcsp.constant.Command;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.qrcode.QRCodeScanViewModel;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16036c2;
import nl.C16513l;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p020ap.EnumC1304a;
import p034bl.C1637f;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p409j8.C14800v;
import p410j9.C14804a;
import p455l9.AbstractC15667i;
import p467lq.C15836a;
import p511o9.C16729b;
import p556p9.C17431c;
import p584qk.C17714b;
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;
import pk.C17468a;
import pk.C17469b;
import pk.EnumC17470c;
import pk.EnumC17471d;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12435a extends C1637f {

    /* JADX INFO: renamed from: K */
    public static final a f70069K = new a(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2041k0<Integer> f70070A;

    /* JADX INFO: renamed from: B */
    public EnumC17471d f70071B;

    /* JADX INFO: renamed from: C */
    public EnumC17471d f70072C;

    /* JADX INFO: renamed from: D */
    public int f70073D;

    /* JADX INFO: renamed from: E */
    public String f70074E;

    /* JADX INFO: renamed from: F */
    public QRCodeScanViewModel.DeviceScanInfo f70075F;

    /* JADX INFO: renamed from: G */
    public boolean f70076G;

    /* JADX INFO: renamed from: H */
    public final LinkedHashMap<String, BleDevice> f70077H;

    /* JADX INFO: renamed from: I */
    public InterfaceC20820b2 f70078I;

    /* JADX INFO: renamed from: J */
    public InterfaceC20820b2 f70079J;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<c> f70080s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<c> f70081t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<List<BleDevice>> f70082u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<List<BleDevice>> f70083v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<Boolean> f70084w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Boolean> f70085x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2057v<d> f70086y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2021a0<d> f70087z;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f70088a;

        /* JADX INFO: renamed from: b */
        public final boolean f70089b;

        /* JADX INFO: renamed from: c */
        public final int f70090c;

        /* JADX INFO: renamed from: d */
        public final String f70091d;

        /* JADX INFO: renamed from: e */
        public final EnumC17471d f70092e;

        /* JADX INFO: renamed from: f */
        public final EnumC17470c f70093f;

        public b(int i10, boolean z10, int i11, String str, EnumC17471d enumC17471d, EnumC17470c enumC17470c) {
            enumC17471d.getClass();
            enumC17470c.getClass();
            this.f70088a = i10;
            this.f70089b = z10;
            this.f70090c = i11;
            this.f70091d = str;
            this.f70092e = enumC17471d;
            this.f70093f = enumC17470c;
        }

        /* JADX INFO: renamed from: a */
        public final EnumC17470c m67497a() {
            return this.f70093f;
        }

        /* JADX INFO: renamed from: b */
        public final int m67498b() {
            return this.f70088a;
        }

        /* JADX INFO: renamed from: c */
        public final String m67499c() {
            return this.f70091d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f70088a == bVar.f70088a && this.f70089b == bVar.f70089b && this.f70090c == bVar.f70090c && C15526s.m79938b(this.f70091d, bVar.f70091d) && this.f70092e == bVar.f70092e && this.f70093f == bVar.f70093f;
        }

        public int hashCode() {
            int iHashCode = ((((Integer.hashCode(this.f70088a) * 31) + Boolean.hashCode(this.f70089b)) * 31) + Integer.hashCode(this.f70090c)) * 31;
            String str = this.f70091d;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f70092e.hashCode()) * 31) + this.f70093f.hashCode();
        }

        public String toString() {
            return "DeviceIconInfo(iconRes=" + this.f70088a + ", isValid=" + this.f70089b + ", projectNumber=" + this.f70090c + ", iconUrl=" + this.f70091d + ", deviceType=" + this.f70092e + ", deviceShape=" + this.f70093f + ")";
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$c */
    public enum c {
        IDLE,
        SCANNING,
        STOPPED;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f70098e = C13782b.m73170a(m67500a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$e */
    public static final /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f70106a;

        static {
            int[] iArr = new int[EnumC17471d.values().length];
            try {
                iArr[EnumC17471d.BAJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC17471d.ALARM_CLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f70106a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectViewModel$connectDevice$1", m71961f = "ConnectViewModel.kt", m71962l = {334, 357, 375, 380, 388}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70107h;

        /* JADX INFO: renamed from: i */
        public Object f70108i;

        /* JADX INFO: renamed from: j */
        public Object f70109j;

        /* JADX INFO: renamed from: k */
        public Object f70110k;

        /* JADX INFO: renamed from: l */
        public Object f70111l;

        /* JADX INFO: renamed from: m */
        public boolean f70112m;

        /* JADX INFO: renamed from: n */
        public int f70113n;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ BleDevice f70115p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(BleDevice bleDevice, InterfaceC2014e<? super f> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f70115p = bleDevice;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12435a.this.new f(this.f70115p, interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x0199 A[Catch: Exception -> 0x0051, TryCatch #0 {Exception -> 0x0051, blocks: (B:14:0x004c, B:19:0x0062, B:40:0x0172, B:42:0x0199, B:44:0x01a3, B:45:0x01ae, B:20:0x0067, B:26:0x00cb, B:28:0x0115, B:29:0x0126, B:31:0x012e, B:33:0x013a, B:35:0x0144, B:23:0x006e), top: B:59:0x0013 }] */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0209, code lost:
        
            if (r9.mo81757c(r16, r23) == r3) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0270, code lost:
        
            if (r2.emit(r4, r23) == r3) goto L56;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            byte[] scanRecord;
            String strM85245b;
            List<UUID> listM99421q;
            boolean zContains;
            byte[] bArr;
            List<UUID> list;
            boolean z10;
            C17468a c17468aM86375e;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70113n;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("点击连接设备：" + this.f70115p.getName() + "  " + this.f70115p.getMac(), new Object[0]);
                    C12435a.this.f70074E = this.f70115p.getMac();
                    C12435a.this.f70075F = null;
                    C12435a.this.f70076G = false;
                    C12435a.this.f70073D = 0;
                    InterfaceC2057v interfaceC2057v = C12435a.this.f70086y;
                    d.e eVar = d.e.f70103a;
                    this.f70113n = 1;
                    if (interfaceC2057v.emit(eVar, this) == objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else if (i10 == 2) {
                    z10 = this.f70112m;
                    list = (List) this.f70109j;
                    strM85245b = (String) this.f70108i;
                    bArr = (byte[]) this.f70107h;
                    C20234p.m95621b(obj);
                    zContains = z10;
                    listM99421q = list;
                    scanRecord = bArr;
                    C17762r c17762rM86958a = C17762r.f90892k1.m86958a();
                    String mac = this.f70115p.getMac();
                    mac.getClass();
                    c17762rM86958a.m86891j1(mac);
                    C17714b c17714b = C17714b.f90455a;
                    byte[] scanRecord2 = this.f70115p.getScanRecord();
                    scanRecord2.getClass();
                    c17468aM86375e = c17714b.m86375e(scanRecord2);
                    if (c17468aM86375e.m85415f() && c17468aM86375e.m85412c().length() > 0) {
                        C21275b0.f103086a.m99175p("device_adv_mac", c17468aM86375e.m85412c());
                    }
                    int iM85422c = c17468aM86375e.m85411b().m85422c();
                    String mac2 = this.f70115p.getMac();
                    mac2.getClass();
                    C16513l c16513l = new C16513l(iM85422c, mac2, c17468aM86375e.m85414e(), "", System.currentTimeMillis());
                    C12435a.this.f70071B = c17468aM86375e.m85411b();
                    InterfaceC16036c2 interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                    this.f70107h = C13441l.m71974a(scanRecord);
                    this.f70108i = C13441l.m71974a(strM85245b);
                    this.f70109j = C13441l.m71974a(listM99421q);
                    this.f70110k = C13441l.m71974a(c17468aM86375e);
                    this.f70111l = C13441l.m71974a(c16513l);
                    this.f70112m = zContains;
                    this.f70113n = 3;
                } else if (i10 == 3) {
                    C20234p.m95621b(obj);
                } else if (i10 == 4) {
                    e = (Exception) this.f70107h;
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v2 = C12435a.this.f70086y;
                    d.a aVar = d.a.f70099a;
                    this.f70107h = C13441l.m71974a(e);
                    this.f70113n = 5;
                } else {
                    if (i10 != 5) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
                C12435a.this.m67483G0();
                C12435a.this.m67485I0();
                scanRecord = this.f70115p.getScanRecord();
                strM85245b = C17431c.m85245b(scanRecord);
                C15836a.a aVar2 = C15836a.f84054a;
                aVar2.m80962q(C12435a.this.m8338O()).mo80953a("广播字节：" + strM85245b, new Object[0]);
                listM99421q = C21328y0.f103277a.m99421q(scanRecord);
                zContains = listM99421q.contains(C17469b.f89066a);
                C21275b0 c21275b0 = C21275b0.f103086a;
                c21275b0.m99175p("device_is_hid", C13431b.m71954a(zContains));
                if (zContains) {
                    aVar2.m80962q(C12435a.this.m8338O()).mo80953a("需要绑定经典蓝牙", new Object[0]);
                }
                if (!c21275b0.m99167a("device_bind_state", false)) {
                    C17762r.a aVar3 = C17762r.f90892k1;
                    if (!aVar3.m86958a().m86784F2() && !aVar3.m86958a().m86788G2()) {
                        C17762r c17762rM86958a2 = C17762r.f90892k1.m86958a();
                        String mac3 = this.f70115p.getMac();
                        mac3.getClass();
                        c17762rM86958a2.m86891j1(mac3);
                        C17714b c17714b2 = C17714b.f90455a;
                        byte[] scanRecord3 = this.f70115p.getScanRecord();
                        scanRecord3.getClass();
                        c17468aM86375e = c17714b2.m86375e(scanRecord3);
                        if (c17468aM86375e.m85415f()) {
                            C21275b0.f103086a.m99175p("device_adv_mac", c17468aM86375e.m85412c());
                        }
                        int iM85422c2 = c17468aM86375e.m85411b().m85422c();
                        String mac4 = this.f70115p.getMac();
                        mac4.getClass();
                        C16513l c16513l2 = new C16513l(iM85422c2, mac4, c17468aM86375e.m85414e(), "", System.currentTimeMillis());
                        C12435a.this.f70071B = c17468aM86375e.m85411b();
                        InterfaceC16036c2 interfaceC16036c2Mo66942p2 = C17726d0.f90531a.m86442b().mo66942p();
                        this.f70107h = C13441l.m71974a(scanRecord);
                        this.f70108i = C13441l.m71974a(strM85245b);
                        this.f70109j = C13441l.m71974a(listM99421q);
                        this.f70110k = C13441l.m71974a(c17468aM86375e);
                        this.f70111l = C13441l.m71974a(c16513l2);
                        this.f70112m = zContains;
                        this.f70113n = 3;
                    }
                    return objM10689f;
                }
                InterfaceC20820b2 interfaceC20820b2M86744q1 = C17762r.m86744q1(C17762r.f90892k1.m86958a(), false, 1, null);
                this.f70107h = C13441l.m71974a(scanRecord);
                this.f70108i = C13441l.m71974a(strM85245b);
                this.f70109j = C13441l.m71974a(listM99421q);
                this.f70112m = zContains;
                this.f70113n = 2;
                if (interfaceC20820b2M86744q1.mo76746D(this) != objM10689f) {
                    bArr = scanRecord;
                    list = listM99421q;
                    z10 = zContains;
                    zContains = z10;
                    listM99421q = list;
                    scanRecord = bArr;
                    C17762r c17762rM86958a3 = C17762r.f90892k1.m86958a();
                    String mac5 = this.f70115p.getMac();
                    mac5.getClass();
                    c17762rM86958a3.m86891j1(mac5);
                    C17714b c17714b3 = C17714b.f90455a;
                    byte[] scanRecord4 = this.f70115p.getScanRecord();
                    scanRecord4.getClass();
                    c17468aM86375e = c17714b3.m86375e(scanRecord4);
                    if (c17468aM86375e.m85415f()) {
                        C21275b0.f103086a.m99175p("device_adv_mac", c17468aM86375e.m85412c());
                    }
                    int iM85422c3 = c17468aM86375e.m85411b().m85422c();
                    String mac6 = this.f70115p.getMac();
                    mac6.getClass();
                    C16513l c16513l3 = new C16513l(iM85422c3, mac6, c17468aM86375e.m85414e(), "", System.currentTimeMillis());
                    C12435a.this.f70071B = c17468aM86375e.m85411b();
                    InterfaceC16036c2 interfaceC16036c2Mo66942p3 = C17726d0.f90531a.m86442b().mo66942p();
                    this.f70107h = C13441l.m71974a(scanRecord);
                    this.f70108i = C13441l.m71974a(strM85245b);
                    this.f70109j = C13441l.m71974a(listM99421q);
                    this.f70110k = C13441l.m71974a(c17468aM86375e);
                    this.f70111l = C13441l.m71974a(c16513l3);
                    this.f70112m = zContains;
                    this.f70113n = 3;
                }
            } catch (Exception e10) {
                e = e10;
                C12435a.this.m67486p0();
                C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80955c(e, "连接设备失败", new Object[0]);
                InterfaceC2057v interfaceC2057v3 = C12435a.this.f70086y;
                int i11 = R.string.device_connect_failed_with_reason;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                String strM76700c = C14800v.m76700c(i11, message);
                strM76700c.getClass();
                d.f fVar = new d.f(strM76700c);
                this.f70107h = C13441l.m71974a(e);
                this.f70108i = null;
                this.f70109j = null;
                this.f70110k = null;
                this.f70111l = null;
                this.f70113n = 4;
                if (interfaceC2057v3.emit(fVar, this) != objM10689f) {
                }
                return objM10689f;
            }
            return objM10689f;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectViewModel$connectDeviceByQrCode$1", m71961f = "ConnectViewModel.kt", m71962l = {561, 565, 569, 588, 594, 602}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70116h;

        /* JADX INFO: renamed from: i */
        public int f70117i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ QRCodeScanViewModel.DeviceScanInfo f70119k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(QRCodeScanViewModel.DeviceScanInfo deviceScanInfo, InterfaceC2014e<? super g> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f70119k = deviceScanInfo;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12435a.this.new g(this.f70119k, interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00b0 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:9:0x002b, B:35:0x0142, B:12:0x0034, B:32:0x00d8, B:13:0x0039, B:29:0x00c5, B:16:0x0041, B:18:0x008c, B:20:0x0098, B:23:0x00a3, B:26:0x00b0), top: B:48:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:28:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:29:0x00c5 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:9:0x002b, B:35:0x0142, B:12:0x0034, B:32:0x00d8, B:13:0x0039, B:29:0x00c5, B:16:0x0041, B:18:0x008c, B:20:0x0098, B:23:0x00a3, B:26:0x00b0), top: B:48:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:32:0x00d8 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:9:0x002b, B:35:0x0142, B:12:0x0034, B:32:0x00d8, B:13:0x0039, B:29:0x00c5, B:16:0x0041, B:18:0x008c, B:20:0x0098, B:23:0x00a3, B:26:0x00b0), top: B:48:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:34:0x0140  */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x01d1, code lost:
        
            if (r13.emit(r1, r12) == r2) goto L45;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20820b2 interfaceC20820b2M86744q1;
            InterfaceC2057v interfaceC2057v;
            d.e eVar;
            C16513l c16513l;
            InterfaceC16036c2 interfaceC16036c2Mo66942p;
            Object objM10689f = C2524c.m10689f();
            try {
                switch (this.f70117i) {
                    case 0:
                        C20234p.m95621b(obj);
                        C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("扫码连接设备：" + this.f70119k, new Object[0]);
                        C12435a.this.f70074E = this.f70119k.getMac();
                        C12435a.this.f70075F = this.f70119k;
                        C12435a.this.f70076G = true;
                        C12435a.this.f70073D = 0;
                        C12435a.this.m67485I0();
                        if (C21275b0.f103086a.m99167a("device_bind_state", false)) {
                            interfaceC20820b2M86744q1 = C17762r.m86744q1(C17762r.f90892k1.m86958a(), false, 1, null);
                            this.f70117i = 1;
                            if (interfaceC20820b2M86744q1.mo76746D(this) == objM10689f) {
                                interfaceC2057v = C12435a.this.f70086y;
                                eVar = d.e.f70103a;
                                this.f70117i = 3;
                                if (interfaceC2057v.emit(eVar, this) == objM10689f) {
                                    C12435a.this.m67483G0();
                                    C21275b0.f103086a.m99175p("device_adv_mac", this.f70119k.getMac());
                                    C17762r.f90892k1.m86958a().m86891j1(this.f70119k.getMac());
                                    c16513l = new C16513l(this.f70119k.getDeviceType(), this.f70119k.getMac(), this.f70119k.getShapeType(), "", System.currentTimeMillis());
                                    C12435a.this.f70071B = EnumC17471d.f89081c.m85423a(this.f70119k.getDeviceType());
                                    interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                                    this.f70116h = C13441l.m71974a(c16513l);
                                    this.f70117i = 4;
                                    if (interfaceC16036c2Mo66942p.mo81757c(c16513l, this) == objM10689f) {
                                    }
                                    C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("扫码设备信息已保存: deviceType=" + this.f70119k.getDeviceType() + ", shapeType=" + this.f70119k.getShapeType(), new Object[0]);
                                    return C20221e0.f100007a;
                                }
                            }
                        } else {
                            C17762r.a aVar = C17762r.f90892k1;
                            if (aVar.m86958a().m86784F2() || aVar.m86958a().m86788G2()) {
                                interfaceC20820b2M86744q1 = C17762r.m86744q1(C17762r.f90892k1.m86958a(), false, 1, null);
                                this.f70117i = 1;
                                if (interfaceC20820b2M86744q1.mo76746D(this) == objM10689f) {
                                    interfaceC2057v = C12435a.this.f70086y;
                                    eVar = d.e.f70103a;
                                    this.f70117i = 3;
                                    if (interfaceC2057v.emit(eVar, this) == objM10689f) {
                                        C12435a.this.m67483G0();
                                        C21275b0.f103086a.m99175p("device_adv_mac", this.f70119k.getMac());
                                        C17762r.f90892k1.m86958a().m86891j1(this.f70119k.getMac());
                                        c16513l = new C16513l(this.f70119k.getDeviceType(), this.f70119k.getMac(), this.f70119k.getShapeType(), "", System.currentTimeMillis());
                                        C12435a.this.f70071B = EnumC17471d.f89081c.m85423a(this.f70119k.getDeviceType());
                                        interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                                        this.f70116h = C13441l.m71974a(c16513l);
                                        this.f70117i = 4;
                                        if (interfaceC16036c2Mo66942p.mo81757c(c16513l, this) == objM10689f) {
                                        }
                                        C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("扫码设备信息已保存: deviceType=" + this.f70119k.getDeviceType() + ", shapeType=" + this.f70119k.getShapeType(), new Object[0]);
                                        return C20221e0.f100007a;
                                    }
                                }
                            } else {
                                this.f70117i = 2;
                                if (C20917x0.m98062a(500L, this) != objM10689f) {
                                    interfaceC2057v = C12435a.this.f70086y;
                                    eVar = d.e.f70103a;
                                    this.f70117i = 3;
                                    if (interfaceC2057v.emit(eVar, this) == objM10689f) {
                                        C12435a.this.m67483G0();
                                        C21275b0.f103086a.m99175p("device_adv_mac", this.f70119k.getMac());
                                        C17762r.f90892k1.m86958a().m86891j1(this.f70119k.getMac());
                                        c16513l = new C16513l(this.f70119k.getDeviceType(), this.f70119k.getMac(), this.f70119k.getShapeType(), "", System.currentTimeMillis());
                                        C12435a.this.f70071B = EnumC17471d.f89081c.m85423a(this.f70119k.getDeviceType());
                                        interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                                        this.f70116h = C13441l.m71974a(c16513l);
                                        this.f70117i = 4;
                                        if (interfaceC16036c2Mo66942p.mo81757c(c16513l, this) == objM10689f) {
                                        }
                                        C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("扫码设备信息已保存: deviceType=" + this.f70119k.getDeviceType() + ", shapeType=" + this.f70119k.getShapeType(), new Object[0]);
                                        return C20221e0.f100007a;
                                    }
                                }
                            }
                        }
                        return objM10689f;
                    case 1:
                    case 2:
                        C20234p.m95621b(obj);
                        interfaceC2057v = C12435a.this.f70086y;
                        eVar = d.e.f70103a;
                        this.f70117i = 3;
                        if (interfaceC2057v.emit(eVar, this) == objM10689f) {
                            C12435a.this.m67483G0();
                            C21275b0.f103086a.m99175p("device_adv_mac", this.f70119k.getMac());
                            C17762r.f90892k1.m86958a().m86891j1(this.f70119k.getMac());
                            c16513l = new C16513l(this.f70119k.getDeviceType(), this.f70119k.getMac(), this.f70119k.getShapeType(), "", System.currentTimeMillis());
                            C12435a.this.f70071B = EnumC17471d.f89081c.m85423a(this.f70119k.getDeviceType());
                            interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                            this.f70116h = C13441l.m71974a(c16513l);
                            this.f70117i = 4;
                            if (interfaceC16036c2Mo66942p.mo81757c(c16513l, this) == objM10689f) {
                            }
                            C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("扫码设备信息已保存: deviceType=" + this.f70119k.getDeviceType() + ", shapeType=" + this.f70119k.getShapeType(), new Object[0]);
                            return C20221e0.f100007a;
                        }
                        return objM10689f;
                    case 3:
                        C20234p.m95621b(obj);
                        C12435a.this.m67483G0();
                        C21275b0.f103086a.m99175p("device_adv_mac", this.f70119k.getMac());
                        C17762r.f90892k1.m86958a().m86891j1(this.f70119k.getMac());
                        c16513l = new C16513l(this.f70119k.getDeviceType(), this.f70119k.getMac(), this.f70119k.getShapeType(), "", System.currentTimeMillis());
                        C12435a.this.f70071B = EnumC17471d.f89081c.m85423a(this.f70119k.getDeviceType());
                        interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                        this.f70116h = C13441l.m71974a(c16513l);
                        this.f70117i = 4;
                        if (interfaceC16036c2Mo66942p.mo81757c(c16513l, this) == objM10689f) {
                            return objM10689f;
                        }
                        C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("扫码设备信息已保存: deviceType=" + this.f70119k.getDeviceType() + ", shapeType=" + this.f70119k.getShapeType(), new Object[0]);
                        return C20221e0.f100007a;
                    case 4:
                        C20234p.m95621b(obj);
                        C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("扫码设备信息已保存: deviceType=" + this.f70119k.getDeviceType() + ", shapeType=" + this.f70119k.getShapeType(), new Object[0]);
                        return C20221e0.f100007a;
                    case 5:
                        e = (Exception) this.f70116h;
                        C20234p.m95621b(obj);
                        InterfaceC2057v interfaceC2057v2 = C12435a.this.f70086y;
                        d.a aVar2 = d.a.f70099a;
                        this.f70116h = C13441l.m71974a(e);
                        this.f70117i = 6;
                        break;
                    case 6:
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    default:
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Exception e10) {
                e = e10;
                C12435a.this.m67486p0();
                C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80955c(e, "扫码连接设备失败", new Object[0]);
                InterfaceC2057v interfaceC2057v3 = C12435a.this.f70086y;
                int i10 = R.string.device_connect_failed_with_reason;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                String strM76700c = C14800v.m76700c(i10, message);
                strM76700c.getClass();
                d.f fVar = new d.f(strM76700c);
                this.f70116h = C13441l.m71974a(e);
                this.f70117i = 5;
                if (interfaceC2057v3.emit(fVar, this) != objM10689f) {
                }
                return objM10689f;
            }
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$h */
    public static final class h<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return C1301a.m6936a(Integer.valueOf(((BleDevice) t11).getRssi()), Integer.valueOf(((BleDevice) t10).getRssi()));
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectViewModel$observeConnectionState$1", m71961f = "ConnectViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<Integer, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70120h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ int f70121i;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$i$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectViewModel$observeConnectionState$1$1", m71961f = "ConnectViewModel.kt", m71962l = {Command.CMD_HEALTH_SETTING, Command.CMD_SPORTS_INFO_STATUS_SYNC, BDLocation.TypeServerError}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70123h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C12435a f70124i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C12435a c12435a, InterfaceC2014e<? super a> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70124i = c12435a;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70124i, interfaceC2014e);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
            
                if (r7.emit(r1, r6) == r0) goto L20;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70123h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f70124i.f70086y;
                    String strM76699b = C14800v.m76699b(R.string.device_connect_success);
                    strM76699b.getClass();
                    d.C21599d c21599d = new d.C21599d(strM76699b);
                    this.f70123h = 1;
                    if (interfaceC2057v.emit(c21599d, this) != objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else if (i10 == 2) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v2 = this.f70124i.f70086y;
                    d.b bVar = new d.b(this.f70124i.f70071B);
                    this.f70123h = 3;
                } else {
                    if (i10 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
                this.f70123h = 2;
                if (C20917x0.m98062a(1500L, this) != objM10689f) {
                    InterfaceC2057v interfaceC2057v3 = this.f70124i.f70086y;
                    d.b bVar2 = new d.b(this.f70124i.f70071B);
                    this.f70123h = 3;
                }
                return objM10689f;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$i$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectViewModel$observeConnectionState$1$2", m71961f = "ConnectViewModel.kt", m71962l = {182, 183}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70125h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C12435a f70126i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C12435a c12435a, InterfaceC2014e<? super b> interfaceC2014e) {
                super(1, interfaceC2014e);
                this.f70126i = c12435a;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f70126i, interfaceC2014e);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
            
                if (r6.m67479C0(r5) == r0) goto L15;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70125h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f70125h = 1;
                    if (C20917x0.m98062a(1500L, this) != objM10689f) {
                    }
                    return objM10689f;
                }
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
                C12435a c12435a = this.f70126i;
                this.f70125h = 2;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            i iVar = C12435a.this.new i(interfaceC2014e);
            iVar.f70121i = ((Number) obj).intValue();
            return iVar;
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Object invoke(Integer num, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return m67507j(num.intValue(), interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i10 = this.f70121i;
            Object objM10689f = C2524c.m10689f();
            int i11 = this.f70120h;
            if (i11 == 0) {
                C20234p.m95621b(obj);
                C17762r.a aVar = C17762r.f90892k1;
                if (i10 == aVar.m86962e()) {
                    C21275b0.f103086a.m99175p("connected_flag", C13431b.m71954a(true));
                } else if (i10 == aVar.m86960c()) {
                    C12435a.this.m67486p0();
                    C12435a.this.f70073D = 0;
                    C12435a.this.f70074E = null;
                    C12435a.this.f70075F = null;
                    C12435a c12435a = C12435a.this;
                    c12435a.m8339P(new a(c12435a, null));
                } else if (i10 == aVar.m86959b() || i10 == aVar.m86963f()) {
                    if (C12435a.this.f70079J == null && C12435a.this.f70074E == null) {
                        return C20221e0.f100007a;
                    }
                    if (C12435a.this.f70073D >= 1 || C12435a.this.f70074E == null) {
                        C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("连接失败，不进行重试 (retryCount=" + C12435a.this.f70073D + ", pendingMac=" + C12435a.this.f70074E + ")", new Object[0]);
                        C12435a.this.f70073D = 0;
                        InterfaceC2057v interfaceC2057v = C12435a.this.f70086y;
                        d.a aVar2 = d.a.f70099a;
                        this.f70121i = i10;
                        this.f70120h = 1;
                        if (interfaceC2057v.emit(aVar2, this) == objM10689f) {
                            return objM10689f;
                        }
                    } else {
                        C12435a.this.f70073D++;
                        C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("连接失败，准备第" + C12435a.this.f70073D + "次自动重试...", new Object[0]);
                        C12435a c12435a2 = C12435a.this;
                        c12435a2.m8339P(new b(c12435a2, null));
                    }
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: j */
        public final Object m67507j(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(Integer.valueOf(i10), interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectViewModel", m71961f = "ConnectViewModel.kt", m71962l = {502, 503}, m71963m = "onConnectionTimeout")
    public static final class j extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public /* synthetic */ Object f70127h;

        /* JADX INFO: renamed from: j */
        public int f70129j;

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f70127h = obj;
            this.f70129j |= Integer.MIN_VALUE;
            return C12435a.this.m67477A0(this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectViewModel$onPermissionResult$1", m71961f = "ConnectViewModel.kt", m71962l = {234, 237}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70130h;

        /* JADX INFO: renamed from: i */
        public Object f70131i;

        /* JADX INFO: renamed from: j */
        public int f70132j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f70133k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C12435a f70134l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Context f70135m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z10, C12435a c12435a, Context context, InterfaceC2014e<? super k> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f70133k = z10;
            this.f70134l = c12435a;
            this.f70135m = context;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new k(this.f70133k, this.f70134l, this.f70135m, interfaceC2014e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
        
            if (r2.emit(r4, r6) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x00ac, code lost:
        
            if (r3.emit(r4, r6) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x00ae, code lost:
        
            return r0;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70132j;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                boolean z10 = this.f70133k;
                C12435a c12435a = this.f70134l;
                if (z10) {
                    c12435a.f70084w.setValue(C13431b.m71954a(true));
                    MyApp.f69527f.m66896a().m66891v();
                    Object systemService = this.f70135m.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
                    systemService.getClass();
                    BluetoothManager bluetoothManager = (BluetoothManager) systemService;
                    BluetoothAdapter adapter = bluetoothManager.getAdapter();
                    if (adapter != null) {
                        boolean zIsEnabled = adapter.isEnabled();
                        C12435a c12435a2 = this.f70134l;
                        if (zIsEnabled) {
                            c12435a2.m67484H0();
                        } else {
                            InterfaceC2057v interfaceC2057v = c12435a2.f70086y;
                            String strM76699b = C14800v.m76699b(R.string.device_bluetooth_off);
                            strM76699b.getClass();
                            d.f fVar = new d.f(strM76699b);
                            this.f70130h = C13441l.m71974a(bluetoothManager);
                            this.f70131i = C13441l.m71974a(adapter);
                            this.f70132j = 1;
                        }
                    } else {
                        InterfaceC2057v interfaceC2057v2 = this.f70134l.f70086y;
                        String strM76699b2 = C14800v.m76699b(R.string.device_bluetooth_not_supported);
                        strM76699b2.getClass();
                        d.f fVar2 = new d.f(strM76699b2);
                        this.f70130h = C13441l.m71974a(bluetoothManager);
                        this.f70131i = C13441l.m71974a(adapter);
                        this.f70132j = 2;
                    }
                } else {
                    c12435a.f70084w.setValue(C13431b.m71954a(false));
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

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectViewModel", m71961f = "ConnectViewModel.kt", m71962l = {450, 464}, m71963m = "performRetry")
    public static final class l extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f70136h;

        /* JADX INFO: renamed from: i */
        public Object f70137i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f70138j;

        /* JADX INFO: renamed from: l */
        public int f70140l;

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f70138j = obj;
            this.f70140l |= Integer.MIN_VALUE;
            return C12435a.this.m67479C0(this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectViewModel$refreshDeviceList$1", m71961f = "ConnectViewModel.kt", m71962l = {317}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70141h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f70143j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Context context, InterfaceC2014e<? super m> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f70143j = context;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12435a.this.new m(this.f70143j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70141h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C12435a.this.f70077H.clear();
                InterfaceC20820b2 interfaceC20820b2 = C12435a.this.f70078I;
                if (interfaceC20820b2 != null) {
                    InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                }
                C12435a.this.f70078I = null;
                C12435a.this.f70082u.setValue(C20803r.m97725l());
                if (C12435a.this.f70080s.getValue() == c.SCANNING) {
                    C12435a.this.m67485I0();
                }
                boolean zBooleanValue = ((Boolean) C12435a.this.f70084w.getValue()).booleanValue();
                C12435a c12435a = C12435a.this;
                if (zBooleanValue) {
                    c12435a.m67478B0(this.f70143j, true);
                } else {
                    InterfaceC2057v interfaceC2057v = c12435a.f70086y;
                    d.c cVar = d.c.f70101a;
                    this.f70141h = 1;
                    if (interfaceC2057v.emit(cVar, this) == objM10689f) {
                        return objM10689f;
                    }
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

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectViewModel$scheduleThrottledRefresh$1", m71961f = "ConnectViewModel.kt", m71962l = {522}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70144h;

        public n(InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12435a.this.new n(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70144h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f70144h = 1;
                if (C20917x0.m98062a(500L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C12435a.this.m67491u0();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectViewModel$startConnectionTimeout$1", m71961f = "ConnectViewModel.kt", m71962l = {475, 476}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70146h;

        public o(InterfaceC2014e<? super o> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12435a.this.new o(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
        
            if (r6.m67477A0(r5) == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70146h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f70146h = 1;
                if (C20917x0.m98062a(30000L, this) != objM10689f) {
                }
                return objM10689f;
            }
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
            C12435a c12435a = C12435a.this;
            this.f70146h = 2;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$p */
    public static final class p extends AbstractC15667i {
        public p() {
        }

        @Override // p455l9.InterfaceC15668j
        /* JADX INFO: renamed from: a */
        public void mo67512a(boolean z10) {
            C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("开始扫描设备", new Object[0]);
            C12435a.this.f70080s.setValue(c.SCANNING);
        }

        @Override // p455l9.InterfaceC15668j
        /* JADX INFO: renamed from: b */
        public void mo67513b(BleDevice bleDevice) {
            String mac;
            bleDevice.getClass();
            String name = bleDevice.getName();
            if (name == null || name.length() == 0 || (mac = bleDevice.getMac()) == null) {
                return;
            }
            C17714b c17714b = C17714b.f90455a;
            byte[] scanRecord = bleDevice.getScanRecord();
            scanRecord.getClass();
            C17468a c17468aM86375e = c17714b.m86375e(scanRecord);
            if (C12435a.this.f70072C != null && c17468aM86375e.m85411b() != C12435a.this.f70072C) {
                C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("过滤设备: " + bleDevice.getName() + ", 类型=" + c17468aM86375e.m85411b() + ", 期望=" + C12435a.this.f70072C, new Object[0]);
                return;
            }
            BleDevice bleDevice2 = (BleDevice) C12435a.this.f70077H.get(mac);
            if (bleDevice2 != null) {
                bleDevice2.setRssi(bleDevice.getRssi());
                C12435a.this.m67481E0();
                return;
            }
            C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("发现新设备：" + bleDevice.getName() + "  " + mac + "  rssi=" + bleDevice.getRssi(), new Object[0]);
            C12435a.this.f70077H.put(mac, bleDevice);
            C12435a.this.m67491u0();
        }

        @Override // p455l9.AbstractC15667i
        /* JADX INFO: renamed from: d */
        public void mo67514d(List<BleDevice> list) {
            list.getClass();
            C15836a.f84054a.m80962q(C12435a.this.m8338O()).mo80953a("扫描完成", new Object[0]);
            C12435a.this.f70080s.setValue(c.STOPPED);
        }
    }

    public C12435a() {
        InterfaceC2058w<c> interfaceC2058wM8759a = C2045m0.m8759a(c.IDLE);
        this.f70080s = interfaceC2058wM8759a;
        this.f70081t = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<List<BleDevice>> interfaceC2058wM8759a2 = C2045m0.m8759a(C20803r.m97725l());
        this.f70082u = interfaceC2058wM8759a2;
        this.f70083v = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a3 = C2045m0.m8759a(Boolean.FALSE);
        this.f70084w = interfaceC2058wM8759a3;
        this.f70085x = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2057v<d> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f70086y = interfaceC2057vM8675a;
        this.f70087z = C2030f.m8695a(interfaceC2057vM8675a);
        this.f70070A = C17762r.f90892k1.m86958a().m86799K1();
        this.f70071B = EnumC17471d.WATCH;
        this.f70077H = new LinkedHashMap<>();
        m67495y0();
        m67496z0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0081, code lost:
    
        if (r8.emit(r2, r0) == r1) goto L21;
     */
    /* JADX INFO: renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m67477A0(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        j jVar;
        if (interfaceC2014e instanceof j) {
            jVar = (j) interfaceC2014e;
            int i10 = jVar.f70129j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f70129j = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(interfaceC2014e);
            }
        } else {
            jVar = new j(interfaceC2014e);
        }
        Object obj = jVar.f70127h;
        Object objM10689f = C2524c.m10689f();
        int i11 = jVar.f70129j;
        if (i11 != 0) {
            if (i11 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
        C20234p.m95621b(obj);
        C15836a.f84054a.m80962q(m8338O()).mo80959n("连接超时！30秒内未连接成功", new Object[0]);
        this.f70074E = null;
        this.f70075F = null;
        this.f70073D = 0;
        this.f70079J = null;
        C17762r.m86744q1(C17762r.f90892k1.m86958a(), false, 1, null);
        InterfaceC2057v<d> interfaceC2057v = this.f70086y;
        d.a aVar = d.a.f70099a;
        jVar.f70129j = 1;
        if (interfaceC2057v.emit(aVar, jVar) != objM10689f) {
        }
        return objM10689f;
        InterfaceC2057v<d> interfaceC2057v2 = this.f70086y;
        String strM76699b = C14800v.m76699b(R.string.device_connect_timeout);
        strM76699b.getClass();
        d.f fVar = new d.f(strM76699b);
        jVar.f70129j = 2;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m67478B0(Context context, boolean z10) {
        context.getClass();
        m8339P(new k(z10, this, context, null));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a3 A[Catch: Exception -> 0x009f, TRY_LEAVE, TryCatch #0 {Exception -> 0x009f, blocks: (B:24:0x0057, B:26:0x0086, B:28:0x0092, B:34:0x00a3), top: B:49:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b6, code lost:
    
        if (r1.mo76746D(r2) == r3) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x011c, code lost:
    
        if (r0.emit(r4, r2) == r3) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x011e, code lost:
    
        return r3;
     */
    /* JADX INFO: renamed from: C0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m67479C0(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        l lVar;
        String str;
        Exception e10;
        QRCodeScanViewModel.DeviceScanInfo deviceScanInfo;
        if (interfaceC2014e instanceof l) {
            lVar = (l) interfaceC2014e;
            int i10 = lVar.f70140l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f70140l = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(interfaceC2014e);
            }
        } else {
            lVar = new l(interfaceC2014e);
        }
        Object obj = lVar.f70138j;
        Object objM10689f = C2524c.m10689f();
        int i11 = lVar.f70140l;
        if (i11 != 0) {
            if (i11 == 1) {
                str = (String) lVar.f70136h;
                try {
                    C20234p.m95621b(obj);
                } catch (Exception e11) {
                    e10 = e11;
                    C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "自动重试连接异常", new Object[0]);
                    InterfaceC2057v<d> interfaceC2057v = this.f70086y;
                    d.a aVar = d.a.f70099a;
                    lVar.f70136h = C13441l.m71974a(str);
                    lVar.f70137i = C13441l.m71974a(e10);
                    lVar.f70140l = 2;
                }
            } else {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
        C20234p.m95621b(obj);
        String str2 = this.f70074E;
        if (str2 == null) {
            return C20221e0.f100007a;
        }
        try {
            C15836a.f84054a.m80962q(m8338O()).mo80953a("开始自动重试连接: " + str2 + ", 重试次数: " + this.f70073D, new Object[0]);
            if (C21275b0.f103086a.m99167a("device_bind_state", false)) {
                InterfaceC20820b2 interfaceC20820b2M86744q1 = C17762r.m86744q1(C17762r.f90892k1.m86958a(), false, 1, null);
                lVar.f70136h = str2;
                lVar.f70140l = 1;
            } else {
                C17762r.a aVar2 = C17762r.f90892k1;
                if (aVar2.m86958a().m86784F2() || aVar2.m86958a().m86788G2()) {
                    InterfaceC20820b2 interfaceC20820b2M86744q2 = C17762r.m86744q1(C17762r.f90892k1.m86958a(), false, 1, null);
                    lVar.f70136h = str2;
                    lVar.f70140l = 1;
                }
            }
            str = str2;
        } catch (Exception e12) {
            str = str2;
            e10 = e12;
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "自动重试连接异常", new Object[0]);
            InterfaceC2057v<d> interfaceC2057v2 = this.f70086y;
            d.a aVar3 = d.a.f70099a;
            lVar.f70136h = C13441l.m71974a(str);
            lVar.f70137i = C13441l.m71974a(e10);
            lVar.f70140l = 2;
        }
        C17762r.f90892k1.m86958a().m86891j1(str);
        if (this.f70076G && (deviceScanInfo = this.f70075F) != null) {
            EnumC17471d.a aVar4 = EnumC17471d.f89081c;
            deviceScanInfo.getClass();
            this.f70071B = aVar4.m85423a(deviceScanInfo.getDeviceType());
        }
        C15836a.f84054a.m80962q(m8338O()).mo80953a("自动重试连接已发起: " + str, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m67480D0(Context context) {
        context.getClass();
        m8339P(new m(context, null));
    }

    /* JADX INFO: renamed from: E0 */
    public final void m67481E0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f70078I;
        if (interfaceC20820b2 == null || !interfaceC20820b2.isActive()) {
            this.f70078I = C20852i.m97865d(C1064x0.m5375a(this), null, null, new n(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m67482F0(Integer num) {
        EnumC17471d enumC17471dM85423a;
        if (num != null) {
            enumC17471dM85423a = EnumC17471d.f89081c.m85423a(num.intValue());
        } else {
            enumC17471dM85423a = null;
        }
        this.f70072C = enumC17471dM85423a;
        C15836a.f84054a.m80962q(m8338O()).mo80953a("设置设备过滤类型: " + this.f70072C, new Object[0]);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m67483G0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f70079J;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f70079J = C20852i.m97865d(C1064x0.m5375a(this), null, null, new o(null), 3, null);
    }

    /* JADX INFO: renamed from: H0 */
    public final void m67484H0() {
        if (this.f70080s.getValue() == c.SCANNING) {
            return;
        }
        this.f70077H.clear();
        InterfaceC20820b2 interfaceC20820b2 = this.f70078I;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f70078I = null;
        this.f70082u.setValue(C20803r.m97725l());
        C14804a.m76725g().m76740p(new p());
    }

    /* JADX INFO: renamed from: I0 */
    public final void m67485I0() {
        C14804a.m76725g().m76726a();
        this.f70080s.setValue(c.STOPPED);
    }

    public final void cleanup() {
        m67486p0();
        InterfaceC20820b2 interfaceC20820b2 = this.f70078I;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f70078I = null;
        if (this.f70080s.getValue() == c.SCANNING) {
            m67485I0();
        }
    }

    public final InterfaceC2021a0<d> getUiEvents() {
        return this.f70087z;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m67486p0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f70079J;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f70079J = null;
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m67487q0(Context context) {
        context.getClass();
        boolean zM67488r0 = m67488r0(context);
        this.f70084w.setValue(Boolean.valueOf(zM67488r0));
        return zM67488r0;
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m67488r0(Context context) {
        context.getClass();
        return XXPermissions.isGrantedPermissions(context, Permission.ACCESS_FINE_LOCATION, Permission.BLUETOOTH_CONNECT, Permission.BLUETOOTH_SCAN);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m67489s0(BleDevice bleDevice) {
        bleDevice.getClass();
        m8339P(new f(bleDevice, null));
    }

    /* JADX INFO: renamed from: t0 */
    public final void m67490t0(QRCodeScanViewModel.DeviceScanInfo deviceScanInfo) {
        deviceScanInfo.getClass();
        m8339P(new g(deviceScanInfo, null));
    }

    /* JADX INFO: renamed from: u0 */
    public final void m67491u0() {
        InterfaceC2058w<List<BleDevice>> interfaceC2058w = this.f70082u;
        Collection<BleDevice> collectionValues = this.f70077H.values();
        collectionValues.getClass();
        interfaceC2058w.setValue(C20771a0.m97555u0(collectionValues, new h()));
    }

    /* JADX INFO: renamed from: v0 */
    public final b m67492v0(BleDevice bleDevice) {
        int i10;
        bleDevice.getClass();
        C17714b c17714b = C17714b.f90455a;
        byte[] scanRecord = bleDevice.getScanRecord();
        scanRecord.getClass();
        C17468a c17468aM86375e = c17714b.m86375e(scanRecord);
        C15836a.f84054a.m80962q(m8338O()).mo80953a("蓝牙广播解析：" + c17468aM86375e, new Object[0]);
        int iM85413d = c17468aM86375e.m85413d();
        C15526s.m79938b(C8191c.m43374c().getLanguage(), "zh");
        int i11 = R.mipmap.device_badge_img;
        int i12 = e.f70106a[c17468aM86375e.m85411b().ordinal()];
        if (i12 != 1) {
            i10 = i12 == 2 ? R.mipmap.device_alarm_clock_img : 0;
        } else {
            i10 = i11;
        }
        c17468aM86375e.m85414e();
        return new b(i10, true, iM85413d, "https://admin.zgntec.com/api/v1/common/file/preview?adaptNum=" + iM85413d, c17468aM86375e.m85411b(), c17468aM86375e.m85410a());
    }

    /* JADX INFO: renamed from: w0 */
    public final InterfaceC2041k0<List<BleDevice>> m67493w0() {
        return this.f70083v;
    }

    /* JADX INFO: renamed from: x0 */
    public final InterfaceC2041k0<c> m67494x0() {
        return this.f70081t;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m67495y0() {
        C14804a.m76725g().m76737m(new C16729b.a().m83771d(new UUID[]{C17469b.f89067b}).m83770c(30000L).m83769b());
    }

    /* JADX INFO: renamed from: z0 */
    public final void m67496z0() {
        C2030f.m8720z(C2030f.m8690D(this.f70070A, new i(null)), C1064x0.m5375a(this));
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$d */
    public static abstract class d {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$d$a */
        public static final class a extends d {

            /* JADX INFO: renamed from: a */
            public static final a f70099a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$d$b */
        public static final class b extends d {

            /* JADX INFO: renamed from: a */
            public final EnumC17471d f70100a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(EnumC17471d enumC17471d) {
                super(null);
                enumC17471d.getClass();
                this.f70100a = enumC17471d;
            }

            /* JADX INFO: renamed from: a */
            public final EnumC17471d m67501a() {
                return this.f70100a;
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$d$c */
        public static final class c extends d {

            /* JADX INFO: renamed from: a */
            public static final c f70101a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$d$d, reason: collision with other inner class name */
        public static final class C21599d extends d {

            /* JADX INFO: renamed from: a */
            public final String f70102a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21599d(String str) {
                super(null);
                str.getClass();
                this.f70102a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m67502a() {
                return this.f70102a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C21599d) && C15526s.m79938b(this.f70102a, ((C21599d) obj).f70102a);
            }

            public int hashCode() {
                return this.f70102a.hashCode();
            }

            public String toString() {
                return "ShowConnectSuccess(message=" + this.f70102a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$d$e */
        public static final class e extends d {

            /* JADX INFO: renamed from: a */
            public static final e f70103a = new e();

            public e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$d$f */
        public static final class f extends d {

            /* JADX INFO: renamed from: a */
            public final String f70104a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(String str) {
                super(null);
                str.getClass();
                this.f70104a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m67503a() {
                return this.f70104a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && C15526s.m79938b(this.f70104a, ((f) obj).f70104a);
            }

            public int hashCode() {
                return this.f70104a.hashCode();
            }

            public String toString() {
                return "ShowError(message=" + this.f70104a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$d$g */
        public static final class g extends d {

            /* JADX INFO: renamed from: a */
            public static final g f70105a = new g();

            public g() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.a$d$h */
        public static final class h extends d {
            /* JADX INFO: renamed from: a */
            public final String m67504a() {
                throw null;
            }
        }

        public /* synthetic */ d(C15509j c15509j) {
            this();
        }

        public d() {
        }
    }
}
