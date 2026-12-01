package com.baidu.navisdk.module.carlogo.control;

import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.model.C4864a;
import com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5016a;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5019b;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5023f;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7302z;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.navisdk.util.http.custom.C7343a;
import com.baidu.navisdk.util.http.custom.InterfaceC7344b;
import com.baidu.navisdk.util.http.custom.listeners.InterfaceC7345a;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5009b implements InterfaceC5016a {

    /* JADX INFO: renamed from: a */
    private InterfaceC7344b f23919a;

    /* JADX INFO: renamed from: a */
    private void m22957a(List<InterfaceC7339m> list, StringBuilder sb2) throws UnsupportedEncodingException {
        int i10 = C4864a.m22006g().m22014d() != null ? C4864a.m22006g().m22014d().f23348b : 0;
        list.add(new C7336j("cityCode", "" + i10));
        sb2.append("&cityCode=");
        sb2.append(URLEncoder.encode("" + i10, DataUtil.UTF8));
        list.add(new C7336j("cuid", C7261e0.m38054e()));
        sb2.append("&cuid=");
        sb2.append(URLEncoder.encode(C7261e0.m38054e(), DataUtil.UTF8));
        list.add(new C7336j("mb", VDeviceAPI.getPhoneType()));
        sb2.append("&mb=");
        sb2.append(URLEncoder.encode(VDeviceAPI.getPhoneType(), DataUtil.UTF8));
        list.add(new C7336j(C11807bt.f67116x, HttpConstants.OS_TYPE_VALUE));
        sb2.append("&os=");
        sb2.append(URLEncoder.encode(HttpConstants.OS_TYPE_VALUE, DataUtil.UTF8));
        list.add(new C7336j("osv", VDeviceAPI.getOsVersion()));
        sb2.append("&osv=");
        sb2.append(URLEncoder.encode(VDeviceAPI.getOsVersion(), DataUtil.UTF8));
        boolean zM21710e = C4820j.m21710e();
        String str = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        list.add(new C7336j(MapItem.KEY_ITEM_SID, zM21710e ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON));
        sb2.append("&sid=");
        if (C4820j.m21710e()) {
            str = "1";
        }
        sb2.append(URLEncoder.encode(str, DataUtil.UTF8));
        list.add(new C7336j("sv", C7261e0.m38065k()));
        sb2.append("&sv=");
        sb2.append(URLEncoder.encode(C7261e0.m38065k(), DataUtil.UTF8));
        C7325a.m38526a(list);
    }

    /* JADX INFO: renamed from: b */
    private void m22958b(List<InterfaceC7339m> list, StringBuilder sb2) {
        list.add(new C7336j(HttpConstants.SIGN, C7302z.m38345b("mop" + C5042d.m23170a(list) + "6456bc093ca827bf3db43fb106fb2624").toLowerCase()));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.b$a */
    public class a extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC5022e f23920a;

        public a(C5009b c5009b, InterfaceC5022e interfaceC5022e) {
            this.f23920a = interfaceC5022e;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DDataHttpImplV2", "request3DList.onFailure, statusCode = " + i10 + " responseString = " + str);
            }
            InterfaceC5022e interfaceC5022e = this.f23920a;
            if (interfaceC5022e != null) {
                interfaceC5022e.onFailed();
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DDataHttpImplV2", "request3DList.onSuccess, statusCode = " + i10 + " responseString = " + str);
            }
            InterfaceC5022e interfaceC5022e = this.f23920a;
            if (interfaceC5022e != null) {
                interfaceC5022e.mo22952a(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.b$c */
    public class c extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC5023f f23926a;

        public c(C5009b c5009b, InterfaceC5023f interfaceC5023f) {
            this.f23926a = interfaceC5023f;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DDataHttpImplV2", "set3DCarLogo.onFail statusCode: " + i10 + ", responseString:" + str);
            }
            InterfaceC5023f interfaceC5023f = this.f23926a;
            if (interfaceC5023f != null) {
                interfaceC5023f.mo23051a(i10, str);
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DDataHttpImplV2", "set3DCarLogo.onSuccess statusCode: " + i10 + ", responseString:" + str);
            }
            InterfaceC5023f interfaceC5023f = this.f23926a;
            if (interfaceC5023f != null) {
                interfaceC5023f.mo23052b(i10, str);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.b$b */
    public class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f23921a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC5021d f23922b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f23923c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, String str3, InterfaceC5021d interfaceC5021d, String str4) {
            super(str, str2);
            this.f23921a = str3;
            this.f23922b = interfaceC5021d;
            this.f23923c = str4;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (C5009b.this.f23919a == null) {
                return null;
            }
            C5009b.this.f23919a.mo38590a(this.f23921a, new a(), new File(this.f23923c));
            return null;
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.b$b$a */
        public class a implements InterfaceC7345a {
            public a() {
            }

            @Override // com.baidu.navisdk.util.http.custom.listeners.InterfaceC7345a
            /* JADX INFO: renamed from: a */
            public void mo22915a(String str, File file, String str2) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "onDownloadFailed: " + str + ", error:" + str2);
                }
                if (file != null) {
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        LogUtil.printCallStack();
                    }
                }
                InterfaceC5021d interfaceC5021d = b.this.f23922b;
                if (interfaceC5021d != null) {
                    interfaceC5021d.mo22940a(str);
                }
            }

            @Override // com.baidu.navisdk.util.http.custom.listeners.InterfaceC7345a
            /* JADX INFO: renamed from: a */
            public void mo22914a(String str, File file) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "onDownloadSuccess: " + str);
                }
                InterfaceC5021d interfaceC5021d = b.this.f23922b;
                if (interfaceC5021d != null) {
                    interfaceC5021d.mo22941a(str, file.getPath());
                }
            }

            @Override // com.baidu.navisdk.util.http.custom.listeners.InterfaceC7345a
            /* JADX INFO: renamed from: a */
            public void mo22913a(String str, long j10, long j11) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(AbstractCallableC7422g.TAG, "onDownloadProgress: " + j10 + WatchConstant.FAT_FS_ROOT + j11);
                }
                InterfaceC5021d interfaceC5021d = b.this.f23922b;
                if (interfaceC5021d != null) {
                    interfaceC5021d.mo22938a(j11 <= 0 ? 0 : (int) (((j10 * 1.0f) / j11) * 100.0f), str);
                }
            }
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5016a
    /* JADX INFO: renamed from: a */
    public void mo22962a(String str, InterfaceC5022e interfaceC5022e, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DDataHttpImplV2", "request3DListData(), url = " + str + ", vehicle:" + i10);
        }
        if (interfaceC5022e != null) {
            interfaceC5022e.onStart();
        }
        C7328b.m38537a().mo18692a(str, m22955a(i10 + ""), new a(this, interfaceC5022e), null);
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5016a
    /* JADX INFO: renamed from: a */
    public void mo22961a(String str, InterfaceC5021d interfaceC5021d, String str2) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DDataHttpImplV2", "asyncDownload3DZipFile(), url = " + str + " targetFilePath = " + str2);
        }
        m22956a();
        C7418c.m39119a().mo39126c(new b("asyncDownload3DZipFile", null, str, interfaceC5021d, str2), new C7420e(99, 0));
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5016a
    /* JADX INFO: renamed from: a */
    public void mo22959a(String str, int i10, String str2) {
        m22960a(str, i10, str2, null);
    }

    /* JADX INFO: renamed from: a */
    public void m22960a(String str, int i10, String str2, InterfaceC5023f interfaceC5023f) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DDataHttpImplV2", "set3DCarLogo: carId:" + i10 + ", color:" + str2 + ", url:" + str);
        }
        C7328b.m38537a().mo18694b(str, m22954a(i10, str2), new c(this, interfaceC5023f), null);
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5016a
    /* JADX INFO: renamed from: a */
    public boolean mo22963a(String str, InterfaceC5019b interfaceC5019b) {
        InterfaceC7344b interfaceC7344b = this.f23919a;
        if (interfaceC7344b != null) {
            return interfaceC7344b.mo38591a(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m22956a() {
        if (this.f23919a == null) {
            synchronized (this) {
                try {
                    if (this.f23919a == null) {
                        this.f23919a = new C7343a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private HashMap<String, String> m22954a(int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        try {
            m22957a(arrayList, sb2);
            arrayList.add(new C7336j("car_id", i10 + ""));
            sb2.append("&car_id=");
            sb2.append(URLEncoder.encode(i10 + "", DataUtil.UTF8));
            arrayList.add(new C7336j("used_color_id", str));
            sb2.append("&used_color_id=");
            sb2.append(URLEncoder.encode(str, DataUtil.UTF8));
        } catch (Exception e10) {
            LogUtil.printCallStack();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DDataHttpImplV2", "getSetCarLogoParams: " + e10.getMessage());
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DDataHttpImplV2", "getSetCarLogoParams: ".concat(sb2.toString()));
        }
        m22958b(arrayList, sb2);
        return C7329c.m38542a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    private HashMap<String, String> m22955a(String str) {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        try {
            m22957a(arrayList, sb2);
            arrayList.add(new C7336j("only3d", "1"));
            sb2.append("&only3d=");
            sb2.append(URLEncoder.encode("1", DataUtil.UTF8));
            arrayList.add(new C7336j("vehicle", str));
            sb2.append("&vehicle=");
            sb2.append(URLEncoder.encode(str, DataUtil.UTF8));
        } catch (Exception e10) {
            LogUtil.printCallStack();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DDataHttpImplV2", "getRequestListParams: " + e10.getMessage());
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DDataHttpImplV2", "getRequestListParams: ".concat(sb2.toString()));
        }
        m22958b(arrayList, sb2);
        return C7329c.m38542a(arrayList);
    }
}
