package com.baidu.navisdk.p159ui.routeguide.module.convoy;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.convoy.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6956a {

    /* JADX INFO: renamed from: b */
    private static volatile C6956a f33872b = null;

    /* JADX INFO: renamed from: c */
    public static boolean f33873c = false;

    /* JADX INFO: renamed from: a */
    private AbstractHandlerC7427b f33874a = new a("Convoy");

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.convoy.a$a */
    public class a extends AbstractHandlerC7427b {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4444);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            if (message.what == 4444) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RoutePlan", "handleMessage: Message_Type_AmbulanceEvent:" + message);
                }
                C6956a.this.m36899a(message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m36899a(Message message) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RoutePlan", "onAmbulanceEvent: userType" + message.arg1 + ", convoyStatus" + message.arg2);
        }
        if (message.arg1 == 0) {
            f33873c = message.arg2 == 0;
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v != null) {
                c5978bM34245v.m20786j().m19141e("RGSettingPageComponent").m19123a(10001).m19126a();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(22, bundle);
        int i10 = bundle.getInt("convoyCarType");
        String strM36898a = m36898a(bundle.getString("convoyCarValue"));
        LogUtil.m37974e("RoutePlan", "onAmbulanceEvent: carType" + i10 + ", title" + strM36898a);
        if (i10 > 3 || i10 < 0 || TextUtils.isEmpty(strM36898a)) {
            return;
        }
        int i11 = C4662R.drawable.nsdk_notification_others;
        if (i10 == 0) {
            i11 = C4662R.drawable.nsdk_notification_ambulance;
        } else if (i10 == 1) {
            i11 = C4662R.drawable.nsdk_notification_fire;
        } else if (i10 == 2) {
            i11 = C4662R.drawable.nsdk_notification_emergency;
        }
        C6823s.m34780f0().m34852a(strM36898a, i11);
    }

    /* JADX INFO: renamed from: c */
    private void m36901c() {
        C7439b.m39159b(this.f33874a);
    }

    /* JADX INFO: renamed from: d */
    public static C6956a m36902d() {
        if (f33872b == null) {
            synchronized (C6956a.class) {
                try {
                    if (f33872b == null) {
                        f33872b = new C6956a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f33872b;
    }

    /* JADX INFO: renamed from: b */
    public void m36904b() {
        C7439b.m39156a(this.f33874a);
    }

    /* JADX INFO: renamed from: a */
    public void m36903a() {
        if (f33872b != null) {
            synchronized (C6956a.class) {
                try {
                    if (f33872b != null) {
                        f33872b.m36901c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX INFO: renamed from: a */
    private String m36898a(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (str.charAt(i10) != '\\') {
                sb2.append(str.charAt(i10));
            } else if (i10 < length - 5) {
                int i11 = i10 + 1;
                if (str.charAt(i11) == 'u' || str.charAt(i11) == 'U') {
                    try {
                        sb2.append((char) Integer.parseInt(str.substring(i10 + 2, i10 + 6), 16));
                        i10 += 5;
                    } catch (NumberFormatException unused) {
                        sb2.append(str.charAt(i10));
                    }
                } else {
                    sb2.append(str.charAt(i10));
                }
            } else {
                sb2.append(str.charAt(i10));
            }
            i10++;
        }
        return sb2.toString();
    }
}
