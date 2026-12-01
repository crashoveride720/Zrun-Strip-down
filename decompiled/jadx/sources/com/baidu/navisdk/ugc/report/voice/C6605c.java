package com.baidu.navisdk.ugc.report.voice;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.ugc.https.C6516d;
import com.baidu.navisdk.ugc.https.C6520e;
import com.baidu.navisdk.ugc.https.InterfaceC6515c;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.voice.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6605c implements InterfaceC6603a {

    /* JADX INFO: renamed from: b */
    private C6569a f31264b;

    /* JADX INFO: renamed from: c */
    private InterfaceC6604b f31265c;

    /* JADX INFO: renamed from: d */
    private GeoPoint f31266d;

    /* JADX INFO: renamed from: a */
    private Handler f31263a = null;

    /* JADX INFO: renamed from: e */
    private int f31267e = 2;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.voice.c$b */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C4918x c4918xM22471b;
            if (message.what != 1003) {
                return;
            }
            if (message.arg1 == 0 && (c4918xM22471b = ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22471b()) != null && c4918xM22471b.f23487g.length() > 0) {
                C6605c.this.f31264b.f30956s = c4918xM22471b.f23487g;
            }
            C6605c.this.m33206d();
        }
    }

    private C6605c() {
    }

    /* JADX INFO: renamed from: a */
    private int m33197a(String str) {
        if (TextUtils.equals(str, "追尾")) {
            return 44;
        }
        if (TextUtils.equals(str, "剐蹭") || TextUtils.equals(str, "刮蹭")) {
            return 45;
        }
        if (TextUtils.equals(str, "故障")) {
            return 46;
        }
        if (TextUtils.equals(str, "严重事故")) {
            return 47;
        }
        if (TextUtils.equals(str, "积水")) {
            return 53;
        }
        if (TextUtils.equals(str, "路上有坑")) {
            return 54;
        }
        if (TextUtils.equals(str, "障碍物")) {
            return 55;
        }
        if (TextUtils.equals(str, "可以通行")) {
            return 48;
        }
        return TextUtils.equals(str, "不能通行") ? 49 : -1;
    }

    /* JADX INFO: renamed from: b */
    private void m33202b() {
        if (this.f31263a == null) {
            this.f31263a = new b(Looper.getMainLooper());
        }
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC6603a m33205c() {
        return new C6605c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m33206d() {
        C6520e.m32402a(this.f31264b, (InterfaceC6515c) new a(this.f31267e), false, this.f31267e);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.voice.c$a */
    public class a extends AbstractC6576a {
        public a(int i10) {
            super(i10);
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a, com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31797a(JSONObject jSONObject) {
            super.mo31797a(jSONObject);
            if (C6605c.this.f31265c != null) {
                C6605c.this.f31265c.mo33194a();
            }
            C6605c.this.m33199a();
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.AbstractC6576a, com.baidu.navisdk.ugc.https.InterfaceC6515c
        /* JADX INFO: renamed from: a */
        public void mo31796a(String str) {
            super.mo31796a(str);
            if (C6605c.this.f31265c != null) {
                C6605c.this.f31265c.mo33195b();
            }
            C6605c.this.m33199a();
        }
    }

    @Override // com.baidu.navisdk.ugc.report.voice.InterfaceC6603a
    /* JADX INFO: renamed from: a */
    public boolean mo33193a(int i10, int i11, InterfaceC6604b interfaceC6604b, int i12, int i13) {
        return m33208a(i10, null, null, null, i11, interfaceC6604b, i12, i13);
    }

    /* JADX INFO: renamed from: a */
    public boolean m33208a(int i10, String str, String str2, String str3, int i11, InterfaceC6604b interfaceC6604b, int i12, int i13) {
        if (this.f31264b == null) {
            this.f31264b = new C6569a();
        }
        if (!m33200a(this.f31264b)) {
            if (interfaceC6604b == null) {
                return false;
            }
            interfaceC6604b.mo33195b();
            return false;
        }
        this.f31267e = i12;
        this.f31265c = interfaceC6604b;
        C6569a c6569a = this.f31264b;
        c6569a.f30939c = c6569a.f30937b;
        C6516d.m32358a(c6569a);
        C6569a c6569a2 = this.f31264b;
        if (str3 != null) {
            i10 = m33196a(i10);
        }
        c6569a2.f30942e = i10;
        C6569a c6569a3 = this.f31264b;
        c6569a3.f30941d = i11;
        c6569a3.f30945h = str2;
        c6569a3.f30928T = str3;
        c6569a3.f30915G = m33197a(str);
        C6569a c6569a4 = this.f31264b;
        c6569a4.f30940c0 = i13;
        if (m33201a(this.f31266d, c6569a4)) {
            return true;
        }
        m33206d();
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m33200a(C6569a c6569a) {
        if (!C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail_badwet));
            return false;
        }
        String strM32357a = C6516d.m32357a(true);
        c6569a.f30937b = strM32357a;
        if (!TextUtils.isEmpty(strM32357a)) {
            return true;
        }
        TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_open_gpc));
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m33201a(GeoPoint geoPoint, C6569a c6569a) {
        m33202b();
        if (geoPoint != null) {
            return C5412c.m26021a(this.f31266d, (C4665a.m20958c().m20959a() == null || C7259d0.m38033a(C4665a.m20958c().m20959a())) ? 1 : 0, 1500, this.f31263a);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m33199a() {
        Handler handler = this.f31263a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f31263a = null;
        }
        this.f31265c = null;
        this.f31266d = null;
        this.f31264b = null;
    }

    /* JADX INFO: renamed from: a */
    private int m33196a(int i10) {
        switch (i10) {
            case 0:
                return 5;
            case 1:
            case 6:
                return 4;
            case 2:
                return 9;
            case 3:
                return 10;
            case 4:
                return 6;
            case 5:
                return 7;
            case 7:
                return 2;
            case 8:
                return 47;
            case 9:
                return 15;
            case 10:
                return 45;
            default:
                return -1;
        }
    }
}
