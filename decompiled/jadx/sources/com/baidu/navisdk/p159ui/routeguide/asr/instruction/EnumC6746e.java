package com.baidu.navisdk.p159ui.routeguide.asr.instruction;

import android.os.Bundle;
import android.util.Pair;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.p159ui.routeguide.utils.C7049a;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.e */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6746e {
    INSTANCE;


    /* JADX INFO: renamed from: a */
    private int f31937a;

    /* JADX INFO: renamed from: b */
    private boolean f31938b;

    /* JADX INFO: renamed from: a */
    private void m33955a(int i10, int i11, String str, int i12) {
        Bundle bundle;
        try {
            bundle = new Bundle();
            try {
                bundle.putDouble("bound_top", BNMapController.getInstance().getMapStatus().f36063h.f36074c);
                bundle.putDouble("bound_left", BNMapController.getInstance().getMapStatus().f36063h.f36072a);
                bundle.putDouble("bound_right", BNMapController.getInstance().getMapStatus().f36063h.f36073b);
                bundle.putDouble("bound_bottom", BNMapController.getInstance().getMapStatus().f36063h.f36075d);
                Pair<Integer, Integer> pairM33956c = m33956c();
                bundle.putFloat("fWidth", ((Integer) pairM33956c.first).intValue());
                bundle.putFloat("fHeight", ((Integer) pairM33956c.second).intValue());
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            bundle = null;
        }
        BNRouteGuider.getInstance().calcOtherRoute("", 1, i12, i10, i11, str, bundle);
    }

    /* JADX INFO: renamed from: c */
    public static Pair<Integer, Integer> m33956c() {
        int iM31099d;
        int iM37570c;
        if (2 == C5255k.f25691a) {
            C7049a c7049a = C7049a.f34325a;
            iM37570c = c7049a.m37570c() - ((c7049a.m37570c() / 4) - 10);
            iM31099d = c7049a.m37568a();
        } else {
            int iM23694d = !C7255b0.m38003q() ? 0 : C5121a.m23683e().m23694d() - 10;
            C6378a c6378a = C6378a.f29433a;
            int iM31101e = c6378a.m31101e();
            iM31099d = c6378a.m31099d() - iM23694d;
            iM37570c = iM31101e;
        }
        return new Pair<>(Integer.valueOf(iM37570c), Integer.valueOf(iM31099d));
    }

    /* JADX INFO: renamed from: b */
    public boolean m33961b() {
        return this.f31938b;
    }

    /* JADX INFO: renamed from: a */
    public void m33960a(boolean z10) {
        this.f31938b = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m33959a(String str, int i10) {
        this.f31937a = 1;
        m33955a(1, 1, str, i10);
    }

    /* JADX INFO: renamed from: a */
    public void m33958a(String str) {
        this.f31937a = 2;
        m33955a(2, 1, str, 31);
    }

    /* JADX INFO: renamed from: a */
    public String m33957a() {
        int i10 = this.f31937a;
        if (i10 == 1) {
            return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        }
        return i10 == 2 ? "1" : "0";
    }
}
