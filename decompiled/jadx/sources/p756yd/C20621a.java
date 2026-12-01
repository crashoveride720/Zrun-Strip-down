package p756yd;

import ae.C0195o;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.j22;
import com.jieli.jl_rcsp.constant.WatchConstant;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: renamed from: yd.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C20621a {
    /* JADX INFO: renamed from: a */
    public static final boolean m97204a(Context context, Intent intent, InterfaceC20629e interfaceC20629e, InterfaceC20623b interfaceC20623b, boolean z10, j22 j22Var, String str, Bundle bundle) {
        if (z10) {
            return m97206c(context, intent.getData(), interfaceC20629e, interfaceC20623b, bundle);
        }
        try {
            String uri = intent.toURI();
            StringBuilder sb2 = new StringBuilder(String.valueOf(uri).length() + 21);
            sb2.append("Launching an intent: ");
            sb2.append(uri);
            C21183m1.m98902k(sb2.toString());
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43969jf)).booleanValue()) {
                C19070s.m92441g();
                C21148d2.m98800D(context, intent, j22Var, str);
            } else {
                C19070s.m92441g();
                C21148d2.m98847y(context, intent);
            }
            if (interfaceC20629e != null) {
                interfaceC20629e.mo47974K0();
            }
            if (interfaceC20623b != null) {
                interfaceC20623b.mo54205X(true);
            }
            return true;
        } catch (ActivityNotFoundException e10) {
            String message = e10.getMessage();
            int i10 = C21183m1.f102850b;
            C0195o.m907f(message);
            if (interfaceC20623b != null) {
                interfaceC20623b.mo54205X(false);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m97205b(Context context, zzc zzcVar, InterfaceC20629e interfaceC20629e, InterfaceC20623b interfaceC20623b, j22 j22Var, String str) {
        int i10 = 0;
        if (zzcVar == null) {
            int i11 = C21183m1.f102850b;
            C0195o.m907f("No intent data for launcher overlay.");
            return false;
        }
        b40.m46816a(context);
        Intent intent = zzcVar.zzh;
        if (intent != null) {
            return m97204a(context, intent, interfaceC20629e, interfaceC20623b, zzcVar.zzj, j22Var, str, zzcVar.zzk);
        }
        Intent intent2 = new Intent();
        String str2 = zzcVar.zzb;
        if (TextUtils.isEmpty(str2)) {
            int i12 = C21183m1.f102850b;
            C0195o.m907f("Open GMSG did not contain a URL.");
            return false;
        }
        String str3 = zzcVar.zzc;
        if (TextUtils.isEmpty(str3)) {
            intent2.setData(Uri.parse(str2));
        } else {
            intent2.setDataAndType(Uri.parse(str2), str3);
        }
        intent2.setAction("android.intent.action.VIEW");
        String str4 = zzcVar.zzd;
        if (!TextUtils.isEmpty(str4)) {
            intent2.setPackage(str4);
        }
        String str5 = zzcVar.zze;
        if (!TextUtils.isEmpty(str5)) {
            String[] strArrSplit = str5.split(WatchConstant.FAT_FS_ROOT, 2);
            if (strArrSplit.length < 2) {
                int i13 = C21183m1.f102850b;
                C0195o.m907f("Could not parse component name from open GMSG: ".concat(str5));
                return false;
            }
            intent2.setClassName(strArrSplit[0], strArrSplit[1]);
        }
        String str6 = zzcVar.zzf;
        if (!TextUtils.isEmpty(str6)) {
            try {
                i10 = Integer.parseInt(str6);
            } catch (NumberFormatException unused) {
                int i14 = C21183m1.f102850b;
                C0195o.m907f("Could not parse intent flags.");
            }
            intent2.addFlags(i10);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43560M5)).booleanValue()) {
            intent2.addFlags(268435456);
            intent2.putExtra("android.support.customtabs.extra.user_opt_out", true);
        } else {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43543L5)).booleanValue()) {
                C19070s.m92441g();
                C21148d2.m98815b0(context, intent2);
            }
        }
        return m97204a(context, intent2, interfaceC20629e, interfaceC20623b, zzcVar.zzj, j22Var, str, zzcVar.zzk);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m97206c(Context context, Uri uri, InterfaceC20629e interfaceC20629e, InterfaceC20623b interfaceC20623b, Bundle bundle) {
        int iM98859Y;
        try {
            iM98859Y = C19070s.m92441g().m98859Y(context, uri, bundle);
            if (interfaceC20629e != null) {
                interfaceC20629e.mo47974K0();
            }
        } catch (ActivityNotFoundException e10) {
            String message = e10.getMessage();
            int i10 = C21183m1.f102850b;
            C0195o.m907f(message);
            iM98859Y = 6;
        }
        if (interfaceC20623b != null) {
            interfaceC20623b.mo54206b(iM98859Y);
        }
        return iM98859Y == 5;
    }
}
