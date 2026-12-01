package com.baidu.navisdk.ugc.report.p158ui.innavi;

import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.ugc.external.C6507a;
import com.baidu.navisdk.ugc.external.C6511e;
import com.baidu.navisdk.ugc.https.InterfaceC6515c;
import com.baidu.navisdk.ugc.report.data.datarepository.C6559a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import org.bouncycastle.i18n.MessageBundle;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6576a implements InterfaceC6515c {

    /* JADX INFO: renamed from: a */
    private int f31001a;

    /* JADX INFO: renamed from: b */
    private boolean f31002b;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.a$a */
    public class a extends AbstractC7421f<JSONObject, Void> {
        public a(String str, JSONObject jSONObject) {
            super(str, jSONObject);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public Void execute() {
            AbstractC6576a.this.m32913b((JSONObject) this.inData);
            return null;
        }
    }

    public AbstractC6576a(int i10, boolean z10, String str) {
        this.f31001a = i10;
        this.f31002b = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m32913b(JSONObject jSONObject) {
        C6559a c6559a = new C6559a();
        c6559a.f30829c = new C6559a.a(c6559a);
        if (jSONObject != null) {
            try {
                c6559a.f30827a = jSONObject.optString("tips");
                c6559a.f30828b = jSONObject.optString(MessageBundle.TITLE_ENTRY);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("help_info");
                c6559a.f30829c.f30830a = jSONObjectOptJSONObject.optString("show_copy");
                c6559a.f30829c.f30831b = jSONObjectOptJSONObject.optString("broadcast_copy");
                c6559a.f30829c.f30832c = jSONObjectOptJSONObject.optString("help_num");
                if (this.f31002b && this.f31001a == 4) {
                    c6559a.f30827a = c6559a.f30828b;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        if (TextUtils.isEmpty(c6559a.f30827a)) {
            c6559a.f30827a = JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_success);
        }
        if (TextUtils.isEmpty(c6559a.f30828b)) {
            c6559a.f30828b = C7080b.m37807g(C4662R.string.ugc_string_rg_common_notification_report_success_maintitle);
        }
        if (TextUtils.isEmpty(c6559a.f30829c.f30830a)) {
            c6559a.f30829c.f30830a = C7080b.m37807g(C4662R.string.ugc_string_rg_common_notification_report_success_content);
        }
        if (TextUtils.isEmpty(c6559a.f30829c.f30831b)) {
            c6559a.f30829c.f30831b = C7080b.m37807g(C4662R.string.ugc_string_rg_common_notification_report_success_content);
        }
        C6511e c6511eM32279b = C6507a.m32276c().m32279b();
        int i10 = this.f31001a;
        if (c6511eM32279b != null) {
            if (i10 == 2) {
                c6511eM32279b.mo32349a(c6559a);
                return;
            } else {
                c6511eM32279b.mo32351a(c6559a.f30828b, c6559a.f30827a);
                return;
            }
        }
        if (i10 == 3) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), c6559a.f30828b);
        } else {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), c6559a.f30827a);
        }
    }

    @Override // com.baidu.navisdk.ugc.https.InterfaceC6515c
    /* JADX INFO: renamed from: a */
    public void mo31796a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcNavingReportResultCallback", "onUgcInfoReportUpLoadFail reason = " + str);
        }
        if (TextUtils.isEmpty(str)) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail));
        } else {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), str);
        }
        C6511e c6511eM32279b = C6507a.m32276c().m32279b();
        if (c6511eM32279b != null) {
            c6511eM32279b.mo32350a(str);
        }
    }

    public AbstractC6576a(int i10, String str) {
        this(i10, false, str);
    }

    public AbstractC6576a(int i10) {
        this(i10, false, null);
    }

    @Override // com.baidu.navisdk.ugc.https.InterfaceC6515c
    /* JADX INFO: renamed from: a */
    public void mo31797a(JSONObject jSONObject) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcNavingReportResultCallback", "onUgcInfoReportUpLoadSuccess data = " + jSONObject);
        }
        C7418c.m39119a().mo39124a(new a("UgcNavingReportResultCallback", jSONObject), new C7420e(10, 0), 300L);
    }
}
