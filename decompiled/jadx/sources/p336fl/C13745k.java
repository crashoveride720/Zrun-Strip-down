package p336fl;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.voicelib.iflytek.tti.SparkChainTtiEngine;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.voicelib.tti.TtiConfig;
import com.zijun.voicelib.tti.TtiResult;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import jo.C15108l;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p311el.AbstractC13409n;
import p311el.InterfaceC13406k;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.C20802q;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.InterfaceC20877n0;
import p789zl.C21328y0;

/* JADX INFO: renamed from: fl.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13745k implements InterfaceC13406k {

    /* JADX INFO: renamed from: b */
    public static final a f76616b = new a(null);

    /* JADX INFO: renamed from: a */
    public final SparkChainTtiEngine f76617a = new SparkChainTtiEngine();

    /* JADX INFO: renamed from: fl.k$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.service.impl.SparkChainImageService", m71961f = "SparkChainImageService.kt", m71962l = {95, RGLaneInfoModel.DEFAULT_ERROR_ID}, m71963m = "generateImage")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f76618h;

        /* JADX INFO: renamed from: i */
        public Object f76619i;

        /* JADX INFO: renamed from: j */
        public Object f76620j;

        /* JADX INFO: renamed from: k */
        public Object f76621k;

        /* JADX INFO: renamed from: l */
        public Object f76622l;

        /* JADX INFO: renamed from: m */
        public Object f76623m;

        /* JADX INFO: renamed from: n */
        public int f76624n;

        /* JADX INFO: renamed from: o */
        public int f76625o;

        /* JADX INFO: renamed from: p */
        public /* synthetic */ Object f76626p;

        /* JADX INFO: renamed from: r */
        public int f76628r;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f76626p = obj;
            this.f76628r |= Integer.MIN_VALUE;
            return C13745k.this.mo71944a(null, 0, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: fl.k$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.service.impl.SparkChainImageService$saveImageToFile$2", m71961f = "SparkChainImageService.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super String>, Object> {

        /* JADX INFO: renamed from: h */
        public int f76629h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f76630i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ byte[] f76631j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, byte[] bArr, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f76630i = str;
            this.f76631j = bArr;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new c(this.f76630i, this.f76631j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super String> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f76629h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                File file = new File(C21328y0.f103277a.m99414j().getFilesDir(), "spark_images/" + this.f76630i);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, "spark_" + new SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.getDefault()).format(new Date()) + ".png");
                C15108l.m78123o(file2, this.f76631j);
                C15836a.f84054a.m80962q("SparkChainImageService").mo80953a("Image saved: " + file2.getAbsolutePath() + ", size=" + this.f76631j.length + " bytes", new Object[0]);
                return file2.getAbsolutePath();
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("SparkChainImageService").mo80955c(e10, "Failed to save image", new Object[0]);
                return null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01be A[Catch: Exception -> 0x0056, TryCatch #0 {Exception -> 0x0056, blocks: (B:13:0x0051, B:60:0x01ba, B:62:0x01be, B:64:0x01df, B:20:0x0078, B:49:0x0178, B:51:0x017c, B:56:0x0187, B:66:0x01e8, B:33:0x00ff, B:37:0x010e, B:41:0x0119, B:43:0x012e, B:45:0x0148), top: B:73:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01df A[Catch: Exception -> 0x0056, TryCatch #0 {Exception -> 0x0056, blocks: (B:13:0x0051, B:60:0x01ba, B:62:0x01be, B:64:0x01df, B:20:0x0078, B:49:0x0178, B:51:0x017c, B:56:0x0187, B:66:0x01e8, B:33:0x00ff, B:37:0x010e, B:41:0x0119, B:43:0x012e, B:45:0x0148), top: B:73:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    @Override // p311el.InterfaceC13406k
    /* JADX INFO: renamed from: a */
    public Object mo71944a(String str, int i10, int i11, String str2, String str3, InterfaceC2014e<? super AbstractC13409n> interfaceC2014e) throws Throwable {
        b bVar;
        String str4;
        String string;
        Object objGenerate;
        String str5;
        int i12;
        String str6;
        TtiConfig ttiConfig;
        TtiResult ttiResult;
        String str7;
        int i13 = i10;
        String str8 = str3;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i14 = bVar.f76628r;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                bVar.f76628r = i14 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2014e);
            }
        } else {
            bVar = new b(interfaceC2014e);
        }
        Object objM73162b = bVar.f76626p;
        Object objM10689f = C2524c.m10689f();
        int i15 = bVar.f76628r;
        boolean z10 = true;
        try {
            if (i15 != 0) {
                if (i15 == 1) {
                    i12 = bVar.f76625o;
                    i13 = bVar.f76624n;
                    str6 = (String) bVar.f76622l;
                    TtiConfig ttiConfig2 = (TtiConfig) bVar.f76621k;
                    String str9 = (String) bVar.f76620j;
                    String str10 = (String) bVar.f76619i;
                    str5 = (String) bVar.f76618h;
                    C20234p.m95621b(objM73162b);
                    objGenerate = objM73162b;
                    ttiConfig = ttiConfig2;
                    str8 = str9;
                    str4 = str10;
                } else {
                    if (i15 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ttiResult = (TtiResult) bVar.f76623m;
                    C20234p.m95621b(objM73162b);
                }
                str7 = (String) objM73162b;
                if (str7 != null) {
                    return new AbstractC13409n.a(-3, "Failed to save image to file");
                }
                C15836a.f84054a.m80962q("SparkChainImageService").mo80953a("Image saved to: ".concat(str7), new Object[0]);
                return new AbstractC13409n.b(C20802q.m97718e(C20238t.m95628a(str7, ttiResult.getSid())));
            }
            C20234p.m95621b(objM73162b);
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q("SparkChainImageService").mo80953a("generateImage: prompt=" + str + ", size=" + i13 + "x" + i11 + ", userId=" + str8, new Object[0]);
            if (C19614g0.m93923o0(str)) {
                return new AbstractC13409n.a(-1, "Prompt cannot be empty");
            }
            if (str.length() > 1000) {
                return new AbstractC13409n.a(-2, "Prompt exceeds 1000 characters limit");
            }
            TtiConfig.Companion companion = TtiConfig.Companion;
            if (!companion.isResolutionSupported(i13, i11)) {
                aVar.m80962q("SparkChainImageService").mo80959n("Unsupported resolution: " + i13 + "x" + i11 + ", using default 512x512", new Object[0]);
            }
            TtiConfig ttiConfig3 = new TtiConfig(companion.isResolutionSupported(i13, i11) ? i13 : 512, companion.isResolutionSupported(i13, i11) ? i11 : 512, 0, LlmConfig.TEMPERATURE_MIN, 0, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, 28, null);
            if (C19614g0.m93923o0(str2)) {
                str4 = str2;
                string = str;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("，");
                str4 = str2;
                sb2.append(str4);
                string = sb2.toString();
            }
            SparkChainTtiEngine sparkChainTtiEngine = this.f76617a;
            bVar.f76618h = C13441l.m71974a(str);
            bVar.f76619i = C13441l.m71974a(str4);
            bVar.f76620j = str8;
            bVar.f76621k = C13441l.m71974a(ttiConfig3);
            bVar.f76622l = C13441l.m71974a(string);
            bVar.f76624n = i13;
            bVar.f76625o = i11;
            bVar.f76628r = 1;
            objGenerate = sparkChainTtiEngine.generate(string, ttiConfig3, bVar);
            if (objGenerate != objM10689f) {
                str5 = str;
                i12 = i11;
                str6 = string;
                ttiConfig = ttiConfig3;
            }
            return objM10689f;
            TtiResult ttiResult2 = (TtiResult) objGenerate;
            if (ttiResult2 != null) {
                if (ttiResult2.getImageData().length != 0) {
                    z10 = false;
                }
                if (!z10) {
                    byte[] imageData = ttiResult2.getImageData();
                    bVar.f76618h = C13441l.m71974a(str5);
                    bVar.f76619i = C13441l.m71974a(str4);
                    bVar.f76620j = C13441l.m71974a(str8);
                    bVar.f76621k = C13441l.m71974a(ttiConfig);
                    bVar.f76622l = C13441l.m71974a(str6);
                    bVar.f76623m = ttiResult2;
                    bVar.f76624n = i13;
                    bVar.f76625o = i12;
                    bVar.f76628r = 2;
                    objM73162b = m73162b(imageData, str8, bVar);
                    if (objM73162b != objM10689f) {
                        ttiResult = ttiResult2;
                        str7 = (String) objM73162b;
                        if (str7 != null) {
                            return new AbstractC13409n.a(-3, "Failed to save image to file");
                        }
                        C15836a.f84054a.m80962q("SparkChainImageService").mo80953a("Image saved to: ".concat(str7), new Object[0]);
                        return new AbstractC13409n.b(C20802q.m97718e(C20238t.m95628a(str7, ttiResult.getSid())));
                    }
                    return objM10689f;
                }
            }
            return new AbstractC13409n.a(-4, "Image generation failed: empty result");
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("SparkChainImageService").mo80955c(e10, "Image generation exception", new Object[0]);
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            return new AbstractC13409n.a(-99, message);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m73162b(byte[] bArr, String str, InterfaceC2014e<? super String> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new c(str, bArr, null), interfaceC2014e);
    }

    /* JADX INFO: renamed from: fl.k$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
