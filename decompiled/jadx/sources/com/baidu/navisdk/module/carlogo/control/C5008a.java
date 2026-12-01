package com.baidu.navisdk.module.carlogo.control;

import android.app.Activity;
import android.content.Context;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4690f;
import com.baidu.navisdk.module.carlogo.datas.C5012a;
import com.baidu.navisdk.module.carlogo.datas.C5014c;
import com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5018a;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNBaseDialog;
import com.baidu.navisdk.p159ui.widget.BNMessageDialog;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5008a implements InterfaceC5018a, InterfaceC5021d {

    /* JADX INFO: renamed from: a */
    private InterfaceC5017b f23910a;

    /* JADX INFO: renamed from: b */
    private C5010c f23911b;

    /* JADX INFO: renamed from: c */
    private InterfaceC4690f f23912c;

    /* JADX INFO: renamed from: d */
    private WeakReference<Activity> f23913d;

    /* JADX INFO: renamed from: e */
    private Context f23914e;

    /* JADX INFO: renamed from: f */
    private int f23915f;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.a$a */
    public class a implements InterfaceC5022e {
        public a() {
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e
        /* JADX INFO: renamed from: a */
        public void mo22952a(String str) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoPanelControl", "download3DCarLogoList.onSuccess: ");
            }
            C5008a.this.m22934f();
            if (C5008a.this.f23910a != null) {
                C5008a.this.f23910a.mo23042a(C5008a.this.f23911b.m22991a(), C5008a.this.f23911b.m23001b());
            }
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e
        public void onFailed() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoPanelControl", "download3DCarLogoList.onFailed: ");
            }
            if (C5008a.this.f23910a != null) {
                C5008a.this.f23910a.mo23044b();
            }
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5022e
        public void onStart() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoPanelControl", "download3DCarLogoList.onStart: ");
            }
            if (C5008a.this.f23910a != null) {
                C5008a.this.f23910a.mo23047c();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.a$b */
    public class b implements BNBaseDialog.OnNaviClickListener {
        public b(C5008a c5008a) {
        }

        @Override // com.baidu.navisdk.ui.widget.BNBaseDialog.OnNaviClickListener
        public void onClick() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.control.a$c */
    public class c implements BNBaseDialog.OnNaviClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5014c f23917a;

        public c(C5014c c5014c) {
            this.f23917a = c5014c;
        }

        @Override // com.baidu.navisdk.ui.widget.BNBaseDialog.OnNaviClickListener
        public void onClick() {
            C5008a.this.m22931c(this.f23917a);
        }
    }

    public C5008a(Activity activity, InterfaceC5017b interfaceC5017b, C5010c c5010c) {
        this.f23910a = interfaceC5017b;
        this.f23911b = c5010c;
        this.f23914e = activity.getApplicationContext();
        this.f23913d = new WeakReference<>(activity);
        m22935g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m22931c(C5014c c5014c) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "onClickDownload: " + c5014c);
        }
        C5010c c5010c = this.f23911b;
        if (c5010c != null) {
            c5010c.m22992a(c5014c.f23982a, c5014c.f23990i, (InterfaceC5021d) this, true, 100);
            InterfaceC5017b interfaceC5017b = this.f23910a;
            if (interfaceC5017b != null) {
                interfaceC5017b.mo23039a(c5014c.f23982a, c5014c);
            }
        }
        C7411b.m39083r().m39087a("b.f.3", null, c5014c.f23982a + "", null);
    }

    /* JADX INFO: renamed from: d */
    private boolean m22933d(C5014c c5014c) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "showDatamanDialog: ");
        }
        WeakReference<Activity> weakReference = this.f23913d;
        if (weakReference == null || weakReference.get() == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoPanelControl", "showDatamanDialog mActivity == null || mActivity.get() == null");
            }
            m22931c(c5014c);
            return false;
        }
        BNMessageDialog bNMessageDialog = new BNMessageDialog(this.f23913d.get());
        bNMessageDialog.setTitleText(JarUtils.getResources().getString(C4662R.string.nsdk_string_down_maidou_alert_title)).setMessage(JarUtils.getResources().getString(C4662R.string.nsdk_string_not_wifi_notification)).setFirstBtnText(JarUtils.getResources().getString(C4662R.string.nsdk_string_common_alert_cancel)).setSecondBtnText(JarUtils.getResources().getString(C4662R.string.nsdk_string_common_alert_confirm)).setOnSecondBtnClickListener((BNBaseDialog.OnNaviClickListener) new c(c5014c)).setOnFirstBtnClickListener((BNBaseDialog.OnNaviClickListener) new b(this));
        bNMessageDialog.show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m22934f() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "addDownloadZipListenerIfNeed: ");
        }
        C5010c c5010c = this.f23911b;
        if (c5010c != null) {
            c5010c.m22995a((InterfaceC5021d) this, true);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m22935g() {
        this.f23910a.setPanelListener(this);
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5018a
    /* JADX INFO: renamed from: a */
    public void mo22937a(int i10, int i11) {
        C5014c c5014cM22989a;
        InterfaceC5017b interfaceC5017b;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "onPageSelected(), position = " + i10 + " carLogoId = " + i11);
        }
        C5010c c5010c = this.f23911b;
        if (c5010c != null) {
            c5010c.m23002b(i11);
            c5014cM22989a = this.f23911b.m22989a(i11);
        } else {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoPanelControl", "onPageSelected: m3DDataManager == null");
            }
            c5014cM22989a = null;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "onPageSelected: " + c5014cM22989a);
        }
        if (c5014cM22989a == null || (interfaceC5017b = this.f23910a) == null) {
            return;
        }
        interfaceC5017b.mo23045b(c5014cM22989a);
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5018a
    /* JADX INFO: renamed from: b */
    public void mo22946b(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "onClickConfirm: " + i10);
        }
        if (this.f23911b != null) {
            InterfaceC5017b interfaceC5017b = this.f23910a;
            if (interfaceC5017b != null) {
                interfaceC5017b.mo23037a();
            }
            C5014c c5014cM22989a = this.f23911b.m22989a(i10);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoPanelControl", "onClickConfirm: " + c5014cM22989a);
            }
            if (c5014cM22989a != null) {
                int i11 = c5014cM22989a.f23980p;
                if (i11 == 1) {
                    m22929b(c5014cM22989a);
                    return;
                }
                if (i11 != 2) {
                    if (i11 == 3) {
                        m22927a(c5014cM22989a);
                    }
                } else if (!C7259d0.m38034b(this.f23914e)) {
                    TipTool.onCreateToastDialog(this.f23914e, C4662R.string.nsdk_string_network_connect_failture);
                } else {
                    if (!this.f23911b.m22998a(this.f23914e)) {
                        m22931c(c5014cM22989a);
                        return;
                    }
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("BN3DCarLogoPanelControl", "onClickConfirm: isNeedShowDatamanDialog");
                    }
                    m22933d(c5014cM22989a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m22951e() {
        InterfaceC5017b interfaceC5017b = this.f23910a;
        if (interfaceC5017b != null) {
            interfaceC5017b.mo23037a();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m22949c(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "startDownload3DCarLogoList lastVehicle:" + this.f23915f + ", curVehicle:" + i10);
        }
        this.f23915f = i10;
        m22932d(i10);
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5018a
    /* JADX INFO: renamed from: c */
    public void mo22948c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "onClickRetry: ");
        }
        m22932d(this.f23915f);
    }

    /* JADX INFO: renamed from: a */
    public void m22939a(InterfaceC4690f interfaceC4690f) {
        this.f23912c = interfaceC4690f;
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5018a
    /* JADX INFO: renamed from: a */
    public void mo22942a(boolean z10) {
        InterfaceC4690f interfaceC4690f = this.f23912c;
        if (interfaceC4690f != null) {
            interfaceC4690f.mo21177a(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m22927a(C5014c c5014c) {
        boolean zM23000a;
        InterfaceC5017b interfaceC5017b;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "onClickCancelDownload: " + c5014c);
        }
        C5010c c5010c = this.f23911b;
        if (c5010c != null) {
            zM23000a = c5010c.m23000a(c5014c);
            if (zM23000a && (interfaceC5017b = this.f23910a) != null) {
                interfaceC5017b.mo23040a(c5014c);
            }
        } else {
            zM23000a = false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "onClickCancelDownload result: " + zM23000a);
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5018a
    /* JADX INFO: renamed from: a */
    public boolean mo22944a(C5012a c5012a, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "onColorChange(), gifModel = " + c5012a + " carLogoId = " + i10);
        }
        C5010c c5010c = this.f23911b;
        if (c5010c != null) {
            return c5010c.m22999a(c5012a, i10);
        }
        if (!LogUtil.LOGGABLE) {
            return false;
        }
        LogUtil.m37974e("BN3DCarLogoPanelControl", "onColorChange m3DDataManager == null");
        return false;
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5018a
    /* JADX INFO: renamed from: a */
    public C5014c mo22936a(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "get3DModel: " + i10);
        }
        C5010c c5010c = this.f23911b;
        if (c5010c != null) {
            return c5010c.m22989a(i10);
        }
        return null;
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5018a
    /* JADX INFO: renamed from: a */
    public boolean mo22943a() {
        InterfaceC4690f interfaceC4690f = this.f23912c;
        if (interfaceC4690f != null) {
            return interfaceC4690f.mo21178a();
        }
        return true;
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
    /* JADX INFO: renamed from: a */
    public void mo22940a(String str) {
        C5010c c5010c;
        if (this.f23910a == null || (c5010c = this.f23911b) == null) {
            return;
        }
        C5014c c5014cM22990a = c5010c.m22990a(str);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "downloadZip.onFailed url: " + str + ", " + c5014cM22990a);
        }
        if (c5014cM22990a != null) {
            this.f23910a.mo23041a(c5014cM22990a, c5014cM22990a.f23982a);
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
    /* JADX INFO: renamed from: a */
    public void mo22941a(String str, String str2) {
        C5010c c5010c;
        if (this.f23910a == null || (c5010c = this.f23911b) == null) {
            return;
        }
        C5014c c5014cM22990a = c5010c.m22990a(str);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "downloadZip.onSuccess url: " + str + ", " + c5014cM22990a);
        }
        if (c5014cM22990a != null) {
            this.f23910a.mo23046b(c5014cM22990a, c5014cM22990a.f23982a);
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
    /* JADX INFO: renamed from: a */
    public void mo22938a(int i10, String str) {
        C5010c c5010c;
        if (this.f23910a == null || (c5010c = this.f23911b) == null) {
            return;
        }
        C5014c c5014cM22990a = c5010c.m22990a(str);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "downloadZip.onProgress url: " + str + ", progress: " + i10 + ", dModel:" + c5014cM22990a);
        }
        if (c5014cM22990a != null) {
            c5014cM22990a.f23981q = i10;
            this.f23910a.mo23038a(i10, c5014cM22990a.f23982a);
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5018a
    /* JADX INFO: renamed from: b */
    public void mo22945b() {
        InterfaceC4690f interfaceC4690f = this.f23912c;
        if (interfaceC4690f != null) {
            interfaceC4690f.mo21180b();
        }
        C7411b.m39083r().m39087a("b.f.1", "4", null, null);
    }

    /* JADX INFO: renamed from: b */
    private void m22929b(C5014c c5014c) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "onClickChangeCarLogo: " + c5014c);
        }
        InterfaceC4690f interfaceC4690f = this.f23912c;
        if (interfaceC4690f == null || c5014c == null) {
            return;
        }
        boolean zMo21179a = interfaceC4690f.mo21179a(c5014c.f23979o, c5014c.m23025e(), c5014c.f23983b);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "onClickChangeCarLogo: " + zMo21179a);
        }
        C5010c c5010c = this.f23911b;
        if (c5010c != null) {
            c5010c.m22994a(c5014c, this.f23914e);
        }
        C7411b.m39083r().m39087a("b.f.4", c5014c.f23982a + "", c5014c.m23026f(), null);
        this.f23912c.mo21177a(true);
    }

    /* JADX INFO: renamed from: d */
    public void m22950d() {
        this.f23914e = null;
        this.f23913d = null;
        this.f23912c = null;
        InterfaceC5017b interfaceC5017b = this.f23910a;
        if (interfaceC5017b != null) {
            interfaceC5017b.onDestroy();
            this.f23910a = null;
        }
        C5010c c5010c = this.f23911b;
        if (c5010c != null) {
            c5010c.m22997a(false);
            this.f23911b = null;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m22932d(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "download3DCarLogoList: " + i10);
        }
        C5010c c5010c = this.f23911b;
        if (c5010c != null) {
            c5010c.m22996a(new a(), i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m22947b(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPanelControl", "updateStyle: " + z10);
        }
        InterfaceC5017b interfaceC5017b = this.f23910a;
        if (interfaceC5017b != null) {
            interfaceC5017b.mo23043a(z10);
        }
    }
}
