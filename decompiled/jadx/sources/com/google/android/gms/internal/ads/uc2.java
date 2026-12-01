package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.util.ArrayList;
import p657ud.C19070s;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class uc2 extends vc2 {

    /* JADX INFO: renamed from: h */
    public static final SparseArray f57884h;

    /* JADX INFO: renamed from: c */
    public final Context f57885c;

    /* JADX INFO: renamed from: d */
    public final vd1 f57886d;

    /* JADX INFO: renamed from: e */
    public final TelephonyManager f57887e;

    /* JADX INFO: renamed from: f */
    public final mc2 f57888f;

    /* JADX INFO: renamed from: g */
    public w20 f57889g;

    static {
        SparseArray sparseArray = new SparseArray();
        f57884h = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), l00.CONNECTED);
        int iOrdinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        l00 l00Var = l00.CONNECTING;
        sparseArray.put(iOrdinal, l00Var);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), l00Var);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), l00Var);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), l00.DISCONNECTING);
        int iOrdinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        l00 l00Var2 = l00.DISCONNECTED;
        sparseArray.put(iOrdinal2, l00Var2);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), l00Var2);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), l00Var2);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), l00Var2);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), l00Var2);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), l00.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), l00Var);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), l00Var);
    }

    public uc2(Context context, vd1 vd1Var, mc2 mc2Var, ic2 ic2Var, InterfaceC21190o1 interfaceC21190o1) {
        super(ic2Var, interfaceC21190o1);
        this.f57885c = context;
        this.f57886d = vd1Var;
        this.f57888f = mc2Var;
        this.f57887e = (TelephonyManager) context.getSystemService("phone");
    }

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ l00 m56513f(Bundle bundle) {
        return (l00) f57884h.get(i63.m50615a(i63.m50615a(bundle, "device"), "network").getInt("active_network_state", -1), l00.UNSPECIFIED);
    }

    /* JADX INFO: renamed from: g */
    public static final w20 m56514g(boolean z10) {
        return z10 ? w20.ENUM_TRUE : w20.ENUM_FALSE;
    }

    /* JADX INFO: renamed from: b */
    public final void m56515b(boolean z10) {
        jf4.m51336s(this.f57886d.m56932a(new Bundle()), new tc2(this, z10), kq0.f51524h);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ f00 m56516c(Bundle bundle) {
        b00 b00Var;
        a00 a00VarM49000g0 = f00.m49000g0();
        int i10 = bundle.getInt("cnt", -2);
        int i11 = bundle.getInt("gnt", 0);
        if (i10 == -1) {
            this.f57889g = w20.ENUM_TRUE;
        } else {
            this.f57889g = w20.ENUM_FALSE;
            if (i10 == 0) {
                a00VarM49000g0.m45884A(d00.CELL);
            } else if (i10 != 1) {
                a00VarM49000g0.m45884A(d00.NETWORKTYPE_UNSPECIFIED);
            } else {
                a00VarM49000g0.m45884A(d00.WIFI);
            }
            switch (i11) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    b00Var = b00.TWO_G;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    b00Var = b00.THREE_G;
                    break;
                case 13:
                    b00Var = b00.LTE;
                    break;
                default:
                    b00Var = b00.CELLULAR_NETWORK_TYPE_UNSPECIFIED;
                    break;
            }
            a00VarM49000g0.m45885B(b00Var);
        }
        return a00VarM49000g0.m48133v();
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ byte[] m56517d(boolean z10, ArrayList arrayList, f00 f00Var, l00 l00Var) {
        j00 j00VarM50513K0 = i00.m50513K0();
        j00VarM50513K0.m51050L(arrayList);
        Context context = this.f57885c;
        j00VarM50513K0.m51040B(m56514g(Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0));
        j00VarM50513K0.m51041C(C19070s.m92444j().mo98873d(context, this.f57887e));
        mc2 mc2Var = this.f57888f;
        j00VarM50513K0.m51048J(mc2Var.m52772f());
        j00VarM50513K0.m51049K(mc2Var.m52776j());
        j00VarM50513K0.m51042D(mc2Var.m52770d());
        j00VarM50513K0.m51044F(l00Var);
        j00VarM50513K0.m51051M(f00Var);
        j00VarM50513K0.m51043E(this.f57889g);
        j00VarM50513K0.m51047I(m56514g(z10));
        j00VarM50513K0.m51045G(mc2Var.m52768b());
        j00VarM50513K0.m51046H(C19070s.m92449o().mo89628b());
        j00VarM50513K0.m51039A(m56514g(Settings.Global.getInt(context.getContentResolver(), "wifi_on", 0) != 0));
        return j00VarM50513K0.m48133v().m51687e();
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ mc2 m56518e() {
        return this.f57888f;
    }
}
