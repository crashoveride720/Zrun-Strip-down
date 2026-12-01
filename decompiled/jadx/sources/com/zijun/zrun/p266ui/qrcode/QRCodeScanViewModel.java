package com.zijun.zrun.p266ui.qrcode;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import bo.InterfaceC2014e;
import co.C2524c;
import com.jieli.jl_rcsp.constant.Command;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import fo.C13782b;
import fo.InterfaceC13781a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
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
import p467lq.C15836a;
import p614rp.C18248r0;
import p687vo.C19604b0;
import p687vo.C19626o;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: loaded from: classes5.dex */
public final class QRCodeScanViewModel extends C1637f {

    /* JADX INFO: renamed from: A */
    public static final C12795a f72168A = new C12795a(null);

    /* JADX INFO: renamed from: B */
    public static final C19626o f72169B = new C19626o("^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$");

    /* JADX INFO: renamed from: s */
    public String f72170s;

    /* JADX INFO: renamed from: t */
    public long f72171t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<EnumC12796b> f72172u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<EnumC12796b> f72173v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<Boolean> f72174w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Boolean> f72175x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2057v<AbstractC12797c> f72176y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2021a0<AbstractC12797c> f72177z;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$b */
    public enum EnumC12796b {
        IDLE,
        SCANNING,
        VALIDATING,
        SUCCESS,
        FAILED;


        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ InterfaceC13781a f72184g = C13782b.m73170a(m69158a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$onScanResult$1", m71961f = "QRCodeScanViewModel.kt", m71962l = {137, 140, 148, 155}, m71963m = "invokeSuspend")
    public static final class C12798d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public long f72192h;

        /* JADX INFO: renamed from: i */
        public Object f72193i;

        /* JADX INFO: renamed from: j */
        public int f72194j;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f72196l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12798d(String str, InterfaceC2014e<? super C12798d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f72196l = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return QRCodeScanViewModel.this.new C12798d(this.f72196l, interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:37:0x0105  */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0102, code lost:
        
            if (r1.emit(r2, r12) == r0) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0151, code lost:
        
            if (r1.emit(r3, r12) == r0) goto L39;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:34:0x00b4, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:37:0x0105, please report this as an issue */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            long jCurrentTimeMillis;
            long j10;
            DeviceScanInfo deviceScanInfo;
            QRCodeScanViewModel qRCodeScanViewModel;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72194j;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                Object value = QRCodeScanViewModel.this.f72172u.getValue();
                EnumC12796b enumC12796b = EnumC12796b.VALIDATING;
                if (value == enumC12796b || QRCodeScanViewModel.this.f72172u.getValue() == EnumC12796b.SUCCESS) {
                    return C20221e0.f100007a;
                }
                jCurrentTimeMillis = System.currentTimeMillis();
                if (C15526s.m79938b(this.f72196l, QRCodeScanViewModel.this.f72170s) && jCurrentTimeMillis - QRCodeScanViewModel.this.f72171t < 3000) {
                    return C20221e0.f100007a;
                }
                QRCodeScanViewModel.this.f72172u.setValue(enumC12796b);
                InterfaceC2057v interfaceC2057v = QRCodeScanViewModel.this.f72176y;
                AbstractC12797c.h hVar = AbstractC12797c.h.f72191a;
                this.f72192h = jCurrentTimeMillis;
                this.f72194j = 1;
                if (interfaceC2057v.emit(hVar, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                jCurrentTimeMillis = this.f72192h;
                C20234p.m95621b(obj);
            } else if (i10 == 2) {
                j10 = this.f72192h;
                C20234p.m95621b(obj);
                deviceScanInfo = (DeviceScanInfo) obj;
                qRCodeScanViewModel = QRCodeScanViewModel.this;
                if (deviceScanInfo != null) {
                    qRCodeScanViewModel.f72170s = null;
                    QRCodeScanViewModel.this.f72171t = 0L;
                    QRCodeScanViewModel.this.f72172u.setValue(EnumC12796b.SUCCESS);
                    C15836a.f84054a.m80962q(QRCodeScanViewModel.this.m8338O()).mo80953a("扫描成功: " + deviceScanInfo, new Object[0]);
                    InterfaceC2057v interfaceC2057v2 = QRCodeScanViewModel.this.f72176y;
                    AbstractC12797c.b bVar = new AbstractC12797c.b(deviceScanInfo);
                    this.f72193i = C13441l.m71974a(deviceScanInfo);
                    this.f72192h = j10;
                    this.f72194j = 3;
                } else {
                    qRCodeScanViewModel.f72170s = this.f72196l;
                    QRCodeScanViewModel.this.f72171t = j10;
                    QRCodeScanViewModel.this.f72172u.setValue(EnumC12796b.SCANNING);
                    C15836a.f84054a.m80962q(QRCodeScanViewModel.this.m8338O()).mo80959n("二维码无效: " + this.f72196l, new Object[0]);
                    InterfaceC2057v interfaceC2057v3 = QRCodeScanViewModel.this.f72176y;
                    AbstractC12797c.f fVar = AbstractC12797c.f.f72189a;
                    this.f72193i = C13441l.m71974a(deviceScanInfo);
                    this.f72192h = j10;
                    this.f72194j = 4;
                }
            } else {
                if (i10 != 3 && i10 != 4) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
            QRCodeScanViewModel qRCodeScanViewModel2 = QRCodeScanViewModel.this;
            String str = this.f72196l;
            boolean zM79938b = true ^ C15526s.m79938b(str, qRCodeScanViewModel2.f72170s);
            this.f72192h = jCurrentTimeMillis;
            this.f72194j = 2;
            obj = qRCodeScanViewModel2.m69155f0(str, zM79938b, this);
            if (obj != objM10689f) {
                j10 = jCurrentTimeMillis;
                deviceScanInfo = (DeviceScanInfo) obj;
                qRCodeScanViewModel = QRCodeScanViewModel.this;
                if (deviceScanInfo != null) {
                    qRCodeScanViewModel.f72170s = null;
                    QRCodeScanViewModel.this.f72171t = 0L;
                    QRCodeScanViewModel.this.f72172u.setValue(EnumC12796b.SUCCESS);
                    C15836a.f84054a.m80962q(QRCodeScanViewModel.this.m8338O()).mo80953a("扫描成功: " + deviceScanInfo, new Object[0]);
                    InterfaceC2057v interfaceC2057v4 = QRCodeScanViewModel.this.f72176y;
                    AbstractC12797c.b bVar2 = new AbstractC12797c.b(deviceScanInfo);
                    this.f72193i = C13441l.m71974a(deviceScanInfo);
                    this.f72192h = j10;
                    this.f72194j = 3;
                } else {
                    qRCodeScanViewModel.f72170s = this.f72196l;
                    QRCodeScanViewModel.this.f72171t = j10;
                    QRCodeScanViewModel.this.f72172u.setValue(EnumC12796b.SCANNING);
                    C15836a.f84054a.m80962q(QRCodeScanViewModel.this.m8338O()).mo80959n("二维码无效: " + this.f72196l, new Object[0]);
                    InterfaceC2057v interfaceC2057v5 = QRCodeScanViewModel.this.f72176y;
                    AbstractC12797c.f fVar2 = AbstractC12797c.f.f72189a;
                    this.f72193i = C13441l.m71974a(deviceScanInfo);
                    this.f72192h = j10;
                    this.f72194j = 4;
                }
            }
            return objM10689f;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12798d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$toggleFlashlight$1", m71961f = "QRCodeScanViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12799e extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72197h;

        public C12799e(InterfaceC2014e<? super C12799e> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return QRCodeScanViewModel.this.new C12799e(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f72197h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            QRCodeScanViewModel.this.f72174w.setValue(C13431b.m71954a(!((Boolean) QRCodeScanViewModel.this.f72174w.getValue()).booleanValue()));
            C15836a.f84054a.m80962q(QRCodeScanViewModel.this.m8338O()).mo80953a("手电筒状态: " + QRCodeScanViewModel.this.f72174w.getValue(), new Object[0]);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12799e) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.qrcode.QRCodeScanViewModel", m71961f = "QRCodeScanViewModel.kt", m71962l = {171, 179, 186, 194, 200, 208, Command.CMD_GET_EXTERNAL_FLASH_MSG, 226}, m71963m = "validateQRCode")
    public static final class C12800f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f72199h;

        /* JADX INFO: renamed from: i */
        public Object f72200i;

        /* JADX INFO: renamed from: j */
        public Object f72201j;

        /* JADX INFO: renamed from: k */
        public Object f72202k;

        /* JADX INFO: renamed from: l */
        public Object f72203l;

        /* JADX INFO: renamed from: m */
        public Object f72204m;

        /* JADX INFO: renamed from: n */
        public Object f72205n;

        /* JADX INFO: renamed from: o */
        public boolean f72206o;

        /* JADX INFO: renamed from: p */
        public /* synthetic */ Object f72207p;

        /* JADX INFO: renamed from: r */
        public int f72209r;

        public C12800f(InterfaceC2014e<? super C12800f> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f72207p = obj;
            this.f72209r |= Integer.MIN_VALUE;
            return QRCodeScanViewModel.this.m69155f0(null, false, this);
        }
    }

    public QRCodeScanViewModel() {
        InterfaceC2058w<EnumC12796b> interfaceC2058wM8759a = C2045m0.m8759a(EnumC12796b.IDLE);
        this.f72172u = interfaceC2058wM8759a;
        this.f72173v = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a2 = C2045m0.m8759a(Boolean.FALSE);
        this.f72174w = interfaceC2058wM8759a2;
        this.f72175x = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2057v<AbstractC12797c> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f72176y = interfaceC2057vM8675a;
        this.f72177z = C2030f.m8695a(interfaceC2057vM8675a);
    }

    /* JADX INFO: renamed from: Z */
    public final InterfaceC2041k0<Boolean> m69149Z() {
        return this.f72175x;
    }

    /* JADX INFO: renamed from: a0 */
    public final InterfaceC2041k0<EnumC12796b> m69150a0() {
        return this.f72173v;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m69151b0(String str) {
        str.getClass();
        m8339P(new C12798d(str, null));
    }

    /* JADX INFO: renamed from: c0 */
    public final void m69152c0() {
        this.f72172u.setValue(EnumC12796b.IDLE);
        this.f72170s = null;
        this.f72171t = 0L;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m69153d0() {
        this.f72172u.setValue(EnumC12796b.SCANNING);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m69154e0() {
        m8339P(new C12799e(null));
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0420  */
    /* JADX WARN: Code duplicated, block: B:125:0x045b  */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65 */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX INFO: renamed from: f0 */
    public final Object m69155f0(String str, boolean z10, InterfaceC2014e<? super DeviceScanInfo> interfaceC2014e) throws Throwable {
        C12800f c12800f;
        ?? r10;
        ?? r11;
        ?? r19;
        ?? r12;
        ?? r13;
        InterfaceC2057v<AbstractC12797c> interfaceC2057v;
        AbstractC12797c.c cVar;
        ?? r14;
        String host;
        String str2 = str;
        ?? r15 = z10;
        if (interfaceC2014e instanceof C12800f) {
            c12800f = (C12800f) interfaceC2014e;
            int i10 = c12800f.f72209r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12800f.f72209r = i10 - Integer.MIN_VALUE;
            } else {
                c12800f = new C12800f(interfaceC2014e);
            }
        } else {
            c12800f = new C12800f(interfaceC2014e);
        }
        Object obj = c12800f.f72207p;
        Object objM10689f = C2524c.m10689f();
        ?? r16 = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        int i11 = 0;
        try {
            switch (c12800f.f72209r) {
                case 0:
                    C20234p.m95621b(obj);
                    try {
                        Uri uri = Uri.parse(str2);
                        String scheme = uri.getScheme();
                        try {
                            if (scheme == null || scheme.length() == 0 || (host = uri.getHost()) == null || host.length() == 0) {
                                C15836a.f84054a.m80962q(m8338O()).mo80959n("无效的URL格式: " + str2, new Object[0]);
                                if (r15 == 0) {
                                    return null;
                                }
                                InterfaceC2057v<AbstractC12797c> interfaceC2057v2 = this.f72176y;
                                String string = MyApp.f69527f.m66896a().getString(R.string.qr_invalid_qr_url_format);
                                string.getClass();
                                AbstractC12797c.c cVar2 = new AbstractC12797c.c(string);
                                c12800f.f72199h = C13441l.m71974a(str2);
                                c12800f.f72200i = C13441l.m71974a(uri);
                                c12800f.f72206o = r15;
                                c12800f.f72209r = 1;
                                if (interfaceC2057v2.emit(cVar2, c12800f) != objM10689f) {
                                    return null;
                                }
                            } else {
                                String queryParameter = uri.getQueryParameter("mac");
                                if (queryParameter == null || queryParameter.length() == 0) {
                                    C15836a.f84054a.m80962q(m8338O()).mo80959n("缺少MAC地址参数: " + str2, new Object[0]);
                                    if (r15 == 0) {
                                        return null;
                                    }
                                    InterfaceC2057v<AbstractC12797c> interfaceC2057v3 = this.f72176y;
                                    String string2 = MyApp.f69527f.m66896a().getString(R.string.qr_invalid_qr_missing_mac);
                                    string2.getClass();
                                    AbstractC12797c.c cVar3 = new AbstractC12797c.c(string2);
                                    c12800f.f72199h = C13441l.m71974a(str2);
                                    c12800f.f72200i = C13441l.m71974a(uri);
                                    c12800f.f72201j = C13441l.m71974a(queryParameter);
                                    c12800f.f72206o = r15;
                                    c12800f.f72209r = 2;
                                    if (interfaceC2057v3.emit(cVar3, c12800f) != objM10689f) {
                                        return null;
                                    }
                                } else {
                                    if (!f72169B.m93975g(queryParameter)) {
                                        C15836a.f84054a.m80962q(m8338O()).mo80959n("无效的MAC地址格式: " + queryParameter, new Object[0]);
                                        if (r15 != 0) {
                                            InterfaceC2057v<AbstractC12797c> interfaceC2057v4 = this.f72176y;
                                            String string3 = MyApp.f69527f.m66896a().getString(R.string.qr_invalid_device_type_format);
                                            string3.getClass();
                                            AbstractC12797c.c cVar4 = new AbstractC12797c.c(string3);
                                            c12800f.f72199h = C13441l.m71974a(str2);
                                            c12800f.f72200i = C13441l.m71974a(uri);
                                            c12800f.f72201j = C13441l.m71974a(queryParameter);
                                            c12800f.f72206o = r15;
                                            c12800f.f72209r = 3;
                                            if (interfaceC2057v4.emit(cVar4, c12800f) == objM10689f) {
                                            }
                                        }
                                        return null;
                                    }
                                    String queryParameter2 = uri.getQueryParameter("deviceType");
                                    if (queryParameter2 == null || queryParameter2.length() == 0) {
                                        C15836a.f84054a.m80962q(m8338O()).mo80959n("缺少deviceType参数: " + str2, new Object[0]);
                                        if (r15 == 0) {
                                            return null;
                                        }
                                        InterfaceC2057v<AbstractC12797c> interfaceC2057v5 = this.f72176y;
                                        String string4 = MyApp.f69527f.m66896a().getString(R.string.qr_invalid_qr_missing_device_type);
                                        string4.getClass();
                                        AbstractC12797c.c cVar5 = new AbstractC12797c.c(string4);
                                        c12800f.f72199h = C13441l.m71974a(str2);
                                        c12800f.f72200i = C13441l.m71974a(uri);
                                        c12800f.f72201j = C13441l.m71974a(queryParameter);
                                        c12800f.f72202k = C13441l.m71974a(queryParameter2);
                                        c12800f.f72206o = r15;
                                        c12800f.f72209r = 4;
                                        if (interfaceC2057v5.emit(cVar5, c12800f) != objM10689f) {
                                            return null;
                                        }
                                    } else {
                                        Integer numM93802v = C19604b0.m93802v(queryParameter2);
                                        if (numM93802v == null) {
                                            C15836a.f84054a.m80962q(m8338O()).mo80959n("无效的deviceType格式: " + queryParameter2, new Object[0]);
                                            if (r15 != 0) {
                                                InterfaceC2057v<AbstractC12797c> interfaceC2057v6 = this.f72176y;
                                                String string5 = MyApp.f69527f.m66896a().getString(R.string.qr_invalid_device_type_format);
                                                string5.getClass();
                                                AbstractC12797c.c cVar6 = new AbstractC12797c.c(string5);
                                                c12800f.f72199h = C13441l.m71974a(str2);
                                                c12800f.f72200i = C13441l.m71974a(uri);
                                                c12800f.f72201j = C13441l.m71974a(queryParameter);
                                                c12800f.f72202k = C13441l.m71974a(queryParameter2);
                                                c12800f.f72203l = C13441l.m71974a(numM93802v);
                                                c12800f.f72206o = r15;
                                                c12800f.f72209r = 5;
                                                if (interfaceC2057v6.emit(cVar6, c12800f) == objM10689f) {
                                                }
                                            }
                                            return null;
                                        }
                                        String queryParameter3 = uri.getQueryParameter("shapeType");
                                        if (queryParameter3 != null && queryParameter3.length() != 0) {
                                            Integer numM93802v2 = C19604b0.m93802v(queryParameter3);
                                            if (numM93802v2 != null) {
                                                return new DeviceScanInfo(queryParameter, numM93802v.intValue(), numM93802v2.intValue());
                                            }
                                            C15836a.f84054a.m80962q(m8338O()).mo80959n("无效的shapeType格式: " + queryParameter3, new Object[0]);
                                            if (r15 != 0) {
                                                InterfaceC2057v<AbstractC12797c> interfaceC2057v7 = this.f72176y;
                                                MyApp myAppM66896a = MyApp.f69527f.m66896a();
                                                int i12 = R.string.qr_invalid_shape_type_format;
                                                String string6 = myAppM66896a.getString(i12);
                                                string6.getClass();
                                                AbstractC12797c.c cVar7 = new AbstractC12797c.c(string6);
                                                c12800f.f72199h = C13441l.m71974a(str2);
                                                c12800f.f72200i = C13441l.m71974a(uri);
                                                c12800f.f72201j = C13441l.m71974a(queryParameter);
                                                c12800f.f72202k = C13441l.m71974a(queryParameter2);
                                                c12800f.f72203l = C13441l.m71974a(numM93802v);
                                                c12800f.f72204m = C13441l.m71974a(queryParameter3);
                                                c12800f.f72205n = C13441l.m71974a(numM93802v2);
                                                c12800f.f72206o = r15;
                                                c12800f.f72209r = 7;
                                                if (interfaceC2057v7.emit(cVar7, c12800f) != objM10689f) {
                                                    return null;
                                                }
                                                i11 = i12;
                                            }
                                            return null;
                                        }
                                        C15836a.f84054a.m80962q(m8338O()).mo80959n("缺少shapeType参数: " + str2, new Object[0]);
                                        if (r15 == 0) {
                                            return null;
                                        }
                                        InterfaceC2057v<AbstractC12797c> interfaceC2057v8 = this.f72176y;
                                        String string7 = MyApp.f69527f.m66896a().getString(R.string.qr_invalid_qr_missing_shape_type);
                                        string7.getClass();
                                        AbstractC12797c.c cVar8 = new AbstractC12797c.c(string7);
                                        c12800f.f72199h = C13441l.m71974a(str2);
                                        c12800f.f72200i = C13441l.m71974a(uri);
                                        c12800f.f72201j = C13441l.m71974a(queryParameter);
                                        c12800f.f72202k = C13441l.m71974a(queryParameter2);
                                        c12800f.f72203l = C13441l.m71974a(numM93802v);
                                        c12800f.f72204m = C13441l.m71974a(queryParameter3);
                                        c12800f.f72206o = r15;
                                        c12800f.f72209r = 6;
                                        if (interfaceC2057v8.emit(cVar8, c12800f) != objM10689f) {
                                            return null;
                                        }
                                    }
                                }
                            }
                        } catch (Exception e10) {
                            e = e10;
                            r13 = str2;
                            r12 = r15;
                            r19 = interfaceC2014e;
                            C15836a.f84054a.m80962q(m8338O()).mo80955c(e, "解析二维码失败", new Object[0]);
                            if (r12 != 0) {
                                return r19;
                            }
                            interfaceC2057v = this.f72176y;
                            String string8 = MyApp.f69527f.m66896a().getString(R.string.qr_parse_qr_failed);
                            string8.getClass();
                            cVar = new AbstractC12797c.c(string8);
                            c12800f.f72199h = C13441l.m71974a(r13);
                            c12800f.f72200i = C13441l.m71974a(e);
                            r14 = r19;
                            c12800f.f72201j = r14;
                            c12800f.f72202k = r14;
                            c12800f.f72203l = r14;
                            c12800f.f72204m = r14;
                            c12800f.f72205n = r14;
                            c12800f.f72206o = r12;
                            c12800f.f72209r = 8;
                            if (interfaceC2057v.emit(cVar, c12800f) != objM10689f) {
                                return r14;
                            }
                        }
                        break;
                    } catch (Exception e11) {
                        e = e11;
                        r11 = str2;
                        r10 = r15;
                        r16 = i11;
                        r19 = r16;
                        r13 = r11;
                        r12 = r10;
                        C15836a.f84054a.m80962q(m8338O()).mo80955c(e, "解析二维码失败", new Object[0]);
                        if (r12 != 0) {
                            return r19;
                        }
                        interfaceC2057v = this.f72176y;
                        String string9 = MyApp.f69527f.m66896a().getString(R.string.qr_parse_qr_failed);
                        string9.getClass();
                        cVar = new AbstractC12797c.c(string9);
                        c12800f.f72199h = C13441l.m71974a(r13);
                        c12800f.f72200i = C13441l.m71974a(e);
                        r14 = r19;
                        c12800f.f72201j = r14;
                        c12800f.f72202k = r14;
                        c12800f.f72203l = r14;
                        c12800f.f72204m = r14;
                        c12800f.f72205n = r14;
                        c12800f.f72206o = r12;
                        c12800f.f72209r = 8;
                        if (interfaceC2057v.emit(cVar, c12800f) != objM10689f) {
                            return objM10689f;
                        }
                        return r14;
                    }
                    return objM10689f;
                case 1:
                    boolean z11 = c12800f.f72206o;
                    C20234p.m95621b(obj);
                    return null;
                case 2:
                    boolean z12 = c12800f.f72206o;
                    C20234p.m95621b(obj);
                    return null;
                case 3:
                    boolean z13 = c12800f.f72206o;
                    C20234p.m95621b(obj);
                    return null;
                case 4:
                    boolean z14 = c12800f.f72206o;
                    C20234p.m95621b(obj);
                    return null;
                case 5:
                    boolean z15 = c12800f.f72206o;
                    C20234p.m95621b(obj);
                    return null;
                case 6:
                    boolean z16 = c12800f.f72206o;
                    C20234p.m95621b(obj);
                    return null;
                case 7:
                    boolean z17 = c12800f.f72206o;
                    C20234p.m95621b(obj);
                    return null;
                case 8:
                    C20234p.m95621b(obj);
                    return null;
                default:
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Exception e12) {
            e = e12;
            r10 = str2;
            r11 = r15;
        }
    }

    public final InterfaceC2021a0<AbstractC12797c> getUiEvents() {
        return this.f72177z;
    }

    public static final class DeviceScanInfo implements Parcelable {
        public static final C12794a CREATOR = new C12794a(null);
        private final int deviceType;
        private final String mac;
        private final int shapeType;

        /* JADX WARN: Illegal instructions before constructor call */
        public DeviceScanInfo(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            this(string == null ? "" : string, parcel.readInt(), parcel.readInt());
        }

        public static /* synthetic */ DeviceScanInfo copy$default(DeviceScanInfo deviceScanInfo, String str, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = deviceScanInfo.mac;
            }
            if ((i12 & 2) != 0) {
                i10 = deviceScanInfo.deviceType;
            }
            if ((i12 & 4) != 0) {
                i11 = deviceScanInfo.shapeType;
            }
            return deviceScanInfo.copy(str, i10, i11);
        }

        public final String component1() {
            return this.mac;
        }

        public final int component2() {
            return this.deviceType;
        }

        public final int component3() {
            return this.shapeType;
        }

        public final DeviceScanInfo copy(String str, int i10, int i11) {
            str.getClass();
            return new DeviceScanInfo(str, i10, i11);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeviceScanInfo)) {
                return false;
            }
            DeviceScanInfo deviceScanInfo = (DeviceScanInfo) obj;
            return C15526s.m79938b(this.mac, deviceScanInfo.mac) && this.deviceType == deviceScanInfo.deviceType && this.shapeType == deviceScanInfo.shapeType;
        }

        public final int getDeviceType() {
            return this.deviceType;
        }

        public final String getMac() {
            return this.mac;
        }

        public final int getShapeType() {
            return this.shapeType;
        }

        public int hashCode() {
            return (((this.mac.hashCode() * 31) + Integer.hashCode(this.deviceType)) * 31) + Integer.hashCode(this.shapeType);
        }

        public String toString() {
            return "DeviceScanInfo(mac=" + this.mac + ", deviceType=" + this.deviceType + ", shapeType=" + this.shapeType + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeString(this.mac);
            parcel.writeInt(this.deviceType);
            parcel.writeInt(this.shapeType);
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$DeviceScanInfo$a */
        public static final class C12794a implements Parcelable.Creator<DeviceScanInfo> {
            public /* synthetic */ C12794a(C15509j c15509j) {
                this();
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public DeviceScanInfo createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new DeviceScanInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public DeviceScanInfo[] newArray(int i10) {
                return new DeviceScanInfo[i10];
            }

            public C12794a() {
            }
        }

        public DeviceScanInfo(String str, int i10, int i11) {
            str.getClass();
            this.mac = str;
            this.deviceType = i10;
            this.shapeType = i11;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$a */
    public static final class C12795a {
        public /* synthetic */ C12795a(C15509j c15509j) {
            this();
        }

        public C12795a() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$c */
    public static abstract class AbstractC12797c {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$c$a */
        public static final class a extends AbstractC12797c {

            /* JADX INFO: renamed from: a */
            public static final a f72185a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$c$b */
        public static final class b extends AbstractC12797c {

            /* JADX INFO: renamed from: a */
            public final DeviceScanInfo f72186a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DeviceScanInfo deviceScanInfo) {
                super(null);
                deviceScanInfo.getClass();
                this.f72186a = deviceScanInfo;
            }

            /* JADX INFO: renamed from: a */
            public final DeviceScanInfo m69159a() {
                return this.f72186a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && C15526s.m79938b(this.f72186a, ((b) obj).f72186a);
            }

            public int hashCode() {
                return this.f72186a.hashCode();
            }

            public String toString() {
                return "ScanSuccess(deviceInfo=" + this.f72186a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$c$c */
        public static final class c extends AbstractC12797c {

            /* JADX INFO: renamed from: a */
            public final String f72187a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(null);
                str.getClass();
                this.f72187a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m69160a() {
                return this.f72187a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && C15526s.m79938b(this.f72187a, ((c) obj).f72187a);
            }

            public int hashCode() {
                return this.f72187a.hashCode();
            }

            public String toString() {
                return "ShowError(message=" + this.f72187a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$c$d */
        public static final class d extends AbstractC12797c {
            /* JADX INFO: renamed from: a */
            public final String m69161a() {
                throw null;
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$c$e */
        public static final class e extends AbstractC12797c {

            /* JADX INFO: renamed from: a */
            public static final e f72188a = new e();

            public e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$c$f */
        public static final class f extends AbstractC12797c {

            /* JADX INFO: renamed from: a */
            public static final f f72189a = new f();

            public f() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$c$g */
        public static final class g extends AbstractC12797c {

            /* JADX INFO: renamed from: a */
            public static final g f72190a = new g();

            public g() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanViewModel$c$h */
        public static final class h extends AbstractC12797c {

            /* JADX INFO: renamed from: a */
            public static final h f72191a = new h();

            public h() {
                super(null);
            }
        }

        public /* synthetic */ AbstractC12797c(C15509j c15509j) {
            this();
        }

        public AbstractC12797c() {
        }
    }
}
