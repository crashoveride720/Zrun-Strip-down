package com.baidu.navisdk.p159ui.routeguide.asr;

import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.module.asr.model.C4982a;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.util.common.EnumC7268i;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6738a implements InterfaceC4353k {

    /* JADX INFO: renamed from: a */
    private static volatile C6738a f31909a;

    private C6738a() {
    }

    /* JADX INFO: renamed from: a */
    private void m33896a(C4354a c4354a) {
        C4330h c4330hM19126a = C6784b.m34169g0().m34245v().m20786j().m19141e("RGParkingLotListComponent").m19123a(3).m19126a();
        if (c4330hM19126a != null ? ((Boolean) c4330hM19126a.m19161a("resultA", Boolean.FALSE)).booleanValue() : false) {
            c4354a.m19354i("park_select");
        }
    }

    /* JADX INFO: renamed from: c */
    public static C4354a m33897c() {
        C4354a c4354a = new C4354a();
        if (C5369b.m25766i().mo21367a() == 1) {
            c4354a.m19333a(6);
            return c4354a;
        }
        int iMo21370c = C5369b.m25766i().mo21370c();
        if (iMo21370c == 1) {
            c4354a.m19333a(1);
            return c4354a;
        }
        if (iMo21370c == 2) {
            c4354a.m19333a(5);
            return c4354a;
        }
        if (iMo21370c != 3) {
            return c4354a;
        }
        c4354a.m19333a(4);
        return c4354a;
    }

    /* JADX INFO: renamed from: d */
    public static C6738a m33898d() {
        if (f31909a == null) {
            synchronized (C6738a.class) {
                try {
                    if (f31909a == null) {
                        f31909a = new C6738a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f31909a;
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4353k
    /* JADX INFO: renamed from: b */
    public C4354a mo19331b() {
        C4354a c4354aM19342b = m33897c().m19350e(C4982a.m22807c()).m19355j(C4982a.m22810f()).m19349d(C4982a.m22808d()).m19342b(C4982a.m22803a());
        m33896a(c4354aM19342b);
        return c4354aM19342b;
    }

    /* JADX INFO: renamed from: b */
    public C4354a m33899b(String str, JSONArray jSONArray) {
        return mo19331b().m19344c((Object) str).m19347d(jSONArray);
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4353k
    /* JADX INFO: renamed from: a */
    public String mo19330a() {
        C4354a c4354aMo19331b = mo19331b();
        EnumC7268i.ASR.m38122e("BNAsrNavModel", c4354aMo19331b.m19339a());
        return c4354aMo19331b.m19339a();
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4353k
    /* JADX INFO: renamed from: a */
    public C4354a mo19328a(String str) {
        C4354a c4354aM19344c = mo19331b().m19344c((Object) str);
        C4982a.m22804a(c4354aM19344c);
        return c4354aM19344c;
    }

    @Override // com.baidu.navisdk.asr.p123i.InterfaceC4353k
    /* JADX INFO: renamed from: a */
    public C4354a mo19329a(String str, JSONArray jSONArray) {
        C4354a c4354aM33899b = m33899b(str, jSONArray);
        C4982a.m22804a(c4354aM33899b);
        return c4354aM33899b;
    }
}
