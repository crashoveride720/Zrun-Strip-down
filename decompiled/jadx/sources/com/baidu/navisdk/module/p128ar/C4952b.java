package com.baidu.navisdk.module.p128ar;

import android.app.Activity;
import com.baidu.navisdk.p159ui.widget.BNCommonProgressDialog;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.module.ar.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4952b {

    /* JADX INFO: renamed from: a */
    private b f23734a;

    /* JADX INFO: renamed from: b */
    private Activity f23735b;

    /* JADX INFO: renamed from: c */
    private BNCommonProgressDialog f23736c;

    /* JADX INFO: renamed from: d */
    private DialogC4951a f23737d;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.ar.b$b */
    public interface b {
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m22661a() {
        DialogC4951a dialogC4951a = this.f23737d;
        if (dialogC4951a == null || !dialogC4951a.isShowing()) {
            return;
        }
        DialogC4951a dialogC4951a2 = this.f23737d;
        if (dialogC4951a2 != null) {
            dialogC4951a2.dismiss();
        }
        this.f23737d = null;
    }

    /* JADX INFO: renamed from: b */
    private final void m22663b() {
        BNCommonProgressDialog bNCommonProgressDialog = this.f23736c;
        if (bNCommonProgressDialog == null || !bNCommonProgressDialog.isShowing()) {
            return;
        }
        Activity activity = this.f23735b;
        if (activity == null || !activity.isFinishing()) {
            BNCommonProgressDialog bNCommonProgressDialog2 = this.f23736c;
            bNCommonProgressDialog2.getClass();
            bNCommonProgressDialog2.dismiss();
            this.f23736c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m22664c() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNARNaviEntrance", "onDestroy ");
        }
        this.f23734a = null;
        m22663b();
        m22661a();
        this.f23735b = null;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.ar.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
