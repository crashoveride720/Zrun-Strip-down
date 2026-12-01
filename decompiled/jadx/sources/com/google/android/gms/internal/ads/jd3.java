package com.google.android.gms.internal.ads;

import ae.C0192l;
import ae.C0195o;
import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class jd3 {

    /* JADX INFO: renamed from: a */
    public final si2 f50727a;

    /* JADX INFO: renamed from: b */
    public final String f50728b;

    /* JADX INFO: renamed from: c */
    public final String f50729c;

    /* JADX INFO: renamed from: d */
    public final String f50730d;

    /* JADX INFO: renamed from: e */
    public final Context f50731e;

    /* JADX INFO: renamed from: f */
    public final m53 f50732f;

    /* JADX INFO: renamed from: g */
    public final n53 f50733g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC18466e f50734h;

    /* JADX INFO: renamed from: i */
    public final C9017gs f50735i;

    public jd3(si2 si2Var, VersionInfoParcel versionInfoParcel, String str, String str2, Context context, m53 m53Var, n53 n53Var, InterfaceC18466e interfaceC18466e, C9017gs c9017gs) {
        this.f50727a = si2Var;
        this.f50728b = versionInfoParcel.afmaVersion;
        this.f50729c = str;
        this.f50730d = str2;
        this.f50731e = context;
        this.f50732f = m53Var;
        this.f50733g = n53Var;
        this.f50734h = interfaceC18466e;
        this.f50735i = c9017gs;
    }

    /* JADX INFO: renamed from: c */
    public static String m51264c(String str, String str2, String str3) {
        if (true == TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    /* JADX INFO: renamed from: f */
    public static String m51267f(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return C0192l.m880j() ? "fakeForAdDebugLog" : str;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0157  */
    /* JADX INFO: renamed from: a */
    public final List m51268a(l53 l53Var, z43 z43Var, boolean z10, String str, String str2, List list, kd1 kd1Var, xp0 xp0Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            boolean z11 = true;
            String strM51264c = m51264c(m51264c(m51264c((String) it.next(), "@gw_adlocid@", l53Var.f51865a.f49108a.f56830g), "@gw_adnetrefresh@", true != z10 ? "0" : "1"), "@gw_sdkver@", this.f50728b);
            if (z43Var != null) {
                String strM51264c2 = m51264c(m51264c(m51264c(strM51264c, "@gw_qdata@", z43Var.f60789y), "@gw_adnetid@", z43Var.f60787x), "@gw_allocid@", z43Var.f60785w);
                Context context = this.f50731e;
                strM51264c = vo0.m57048a(strM51264c2, context, z43Var.f60737W, z43Var.f60786w0);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43434Ef)).booleanValue() && z43Var.f60749e == 4) {
                    C19070s.m92441g();
                    strM51264c = m51264c(strM51264c, "@gw_aps@", true != C21148d2.m98830j(context) ? "0" : "1");
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43621Pf)).booleanValue() && xp0Var != null) {
                    int i10 = xp0Var.f59831a;
                    String strM51264c3 = m51264c(strM51264c, "@gw_is@", i10 >= 0 ? Integer.toString(i10) : "");
                    int i11 = xp0Var.f59832b;
                    String strM51264c4 = m51264c(strM51264c3, "@gw_fis@", i11 >= 0 ? Integer.toString(i11) : "");
                    int i12 = xp0Var.f59833c;
                    strM51264c = m51264c(strM51264c4, "@gw_sfis@", i12 >= 0 ? Integer.toString(i12) : "");
                }
            }
            si2 si2Var = this.f50727a;
            String strM51264c5 = m51264c(m51264c(m51264c(m51264c(strM51264c, "@gw_adnetstatus@", si2Var.m55707g()), "@gw_ttr@", Long.toString(si2Var.m55708h(), 10)), "@gw_seqnum@", this.f50729c), "@gw_sessid@", this.f50730d);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43587Nf)).booleanValue()) {
                strM51264c5 = (kd1Var == null || kd1Var.m51777a() <= 0) ? m51264c(strM51264c5, "@gw_placement_id@", "") : m51264c(strM51264c5, "@gw_placement_id@", Long.toString(kd1Var.m51777a(), 10));
            }
            boolean z12 = false;
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43474H4)).booleanValue() && !TextUtils.isEmpty(str)) {
                z12 = true;
            }
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            boolean z13 = !zIsEmpty;
            if (z12) {
                z11 = z13;
            } else {
                if (!zIsEmpty) {
                }
                arrayList.add(strM51264c5);
            }
            if (this.f50735i.m49851a(Uri.parse(strM51264c5))) {
                Uri.Builder builderBuildUpon = Uri.parse(strM51264c5).buildUpon();
                if (z12) {
                    builderBuildUpon = builderBuildUpon.appendQueryParameter("ms", str);
                }
                if (z11) {
                    builderBuildUpon = builderBuildUpon.appendQueryParameter("attok", str2);
                }
                strM51264c5 = builderBuildUpon.build().toString();
            }
            arrayList.add(strM51264c5);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060 A[LOOP:0: B:13:0x005a->B:15:0x0060, LOOP_END] */
    /* JADX INFO: renamed from: b */
    public final List m51269b(z43 z43Var, List list, mm0 mm0Var) {
        m53 m53Var;
        e64 e64VarM48572d;
        String str;
        String str2;
        Iterator it;
        ArrayList arrayList = new ArrayList();
        long jMo89628b = this.f50734h.mo89628b();
        try {
            String strMo51404k = mm0Var.mo51404k();
            String string = Integer.toString(mm0Var.mo51405p());
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43491I4)).booleanValue()) {
                n53 n53Var = this.f50733g;
                if (n53Var == null) {
                    e64VarM48572d = e64.m48571c();
                } else {
                    m53Var = n53Var.f53136a;
                }
                str = (String) e64VarM48572d.mo48574b(new x54() { // from class: com.google.android.gms.internal.ads.id3
                    @Override // com.google.android.gms.internal.ads.x54
                    public final /* synthetic */ Object apply(Object obj) {
                        return jd3.m51267f(((m53) obj).f52453a);
                    }
                }).mo48573a("");
                str2 = (String) e64VarM48572d.mo48574b(new x54() { // from class: com.google.android.gms.internal.ads.hd3
                    @Override // com.google.android.gms.internal.ads.x54
                    public final /* synthetic */ Object apply(Object obj) {
                        return jd3.m51267f(((m53) obj).f52454b);
                    }
                }).mo48573a("");
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(vo0.m57048a(m51264c(m51264c(m51264c(m51264c(m51264c(m51264c((String) it.next(), "@gw_rwd_userid@", Uri.encode(str)), "@gw_rwd_custom_data@", Uri.encode(str2)), "@gw_tmstmp@", Long.toString(jMo89628b)), "@gw_rwd_itm@", Uri.encode(strMo51404k)), "@gw_rwd_amt@", string), "@gw_sdkver@", this.f50728b), this.f50731e, z43Var.f60737W, z43Var.f60786w0));
                }
                return arrayList;
            }
            m53Var = this.f50732f;
            e64VarM48572d = e64.m48572d(m53Var);
            str = (String) e64VarM48572d.mo48574b(new x54() { // from class: com.google.android.gms.internal.ads.id3
                @Override // com.google.android.gms.internal.ads.x54
                public final /* synthetic */ Object apply(Object obj) {
                    return jd3.m51267f(((m53) obj).f52453a);
                }
            }).mo48573a("");
            str2 = (String) e64VarM48572d.mo48574b(new x54() { // from class: com.google.android.gms.internal.ads.hd3
                @Override // com.google.android.gms.internal.ads.x54
                public final /* synthetic */ Object apply(Object obj) {
                    return jd3.m51267f(((m53) obj).f52454b);
                }
            }).mo48573a("");
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(vo0.m57048a(m51264c(m51264c(m51264c(m51264c(m51264c(m51264c((String) it.next(), "@gw_rwd_userid@", Uri.encode(str)), "@gw_rwd_custom_data@", Uri.encode(str2)), "@gw_tmstmp@", Long.toString(jMo89628b)), "@gw_rwd_itm@", Uri.encode(strMo51404k)), "@gw_rwd_amt@", string), "@gw_sdkver@", this.f50728b), this.f50731e, z43Var.f60737W, z43Var.f60786w0));
            }
            return arrayList;
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Unable to determine award type and amount.", e10);
            return arrayList;
        }
    }
}
