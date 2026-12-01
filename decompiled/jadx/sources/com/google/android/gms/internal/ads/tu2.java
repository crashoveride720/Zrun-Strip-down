package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.google.android.gms.ads.internal.client.zzfw;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import p680vd.C19327a0;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class tu2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final t53 f57392a;

    /* JADX INFO: renamed from: b */
    public final PackageInfo f57393b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21190o1 f57394c;

    public tu2(t53 t53Var, PackageInfo packageInfo, InterfaceC21190o1 interfaceC21190o1) {
        this.f57392a = t53Var;
        this.f57393b = packageInfo;
        this.f57394c = interfaceC21190o1;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00ea  */
    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        JSONArray jSONArrayOptJSONArray;
        String str;
        t53 t53Var = this.f57392a;
        ArrayList<String> arrayList = t53Var.f56831h;
        Bundle bundle = (Bundle) obj;
        if (arrayList == null) {
            return;
        }
        if (arrayList.isEmpty()) {
            bundle.putInt("native_version", 0);
            return;
        }
        bundle.putInt("native_version", 3);
        bundle.putStringArrayList("native_templates", arrayList);
        bundle.putStringArrayList("native_custom_templates", t53Var.f56832i);
        zzbmv zzbmvVar = t53Var.f56833j;
        if (zzbmvVar != null) {
            String str2 = "any";
            if (zzbmvVar.zza > 3) {
                bundle.putBoolean("enable_native_media_orientation", true);
                int i10 = zzbmvVar.zzh;
                if (i10 == 1) {
                    str = "any";
                } else if (i10 == 2) {
                    str = "landscape";
                } else if (i10 != 3) {
                    str = i10 != 4 ? NetworkUtil.NETWORK_CLASS_UNKNOWN : "square";
                } else {
                    str = "portrait";
                }
                if (!NetworkUtil.NETWORK_CLASS_UNKNOWN.equals(str)) {
                    bundle.putString("native_media_orientation", str);
                }
            }
            int i11 = zzbmvVar.zzc;
            if (i11 != 0) {
                if (i11 != 1) {
                    str2 = i11 != 2 ? NetworkUtil.NETWORK_CLASS_UNKNOWN : "landscape";
                } else {
                    str2 = "portrait";
                }
            }
            if (!NetworkUtil.NETWORK_CLASS_UNKNOWN.equals(str2)) {
                bundle.putString("native_image_orientation", str2);
            }
            bundle.putBoolean("native_multiple_images", zzbmvVar.zzd);
            bundle.putBoolean("use_custom_mute", zzbmvVar.zzg);
            int i12 = zzbmvVar.zzi;
            if (i12 != 0) {
                bundle.putBoolean("sccg_tap", zzbmvVar.zzj);
                bundle.putInt("sccg_dir", i12);
            }
        }
        PackageInfo packageInfo = this.f57393b;
        int i13 = packageInfo != null ? packageInfo.versionCode : 0;
        InterfaceC21190o1 interfaceC21190o1 = this.f57394c;
        if (i13 > interfaceC21190o1.mo98926e()) {
            interfaceC21190o1.mo98917Q0();
            interfaceC21190o1.mo98924c(i13);
        }
        JSONObject jSONObjectMo98927f = interfaceC21190o1.mo98927f();
        String string = null;
        if (jSONObjectMo98927f != null && (jSONArrayOptJSONArray = jSONObjectMo98927f.optJSONArray(t53Var.f56830g)) != null) {
            string = jSONArrayOptJSONArray.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            bundle.putString("native_advanced_settings", string);
        }
        int i14 = t53Var.f56835l;
        if (i14 > 1) {
            bundle.putInt("max_num_ads", i14);
        }
        zzbtf zzbtfVar = t53Var.f56825b;
        if (zzbtfVar != null) {
            String str3 = zzbtfVar.zzc;
            if (TextUtils.isEmpty(str3)) {
                String str4 = "p";
                if (zzbtfVar.zza >= 2) {
                    int i15 = zzbtfVar.zzd;
                    if (i15 == 2 || i15 != 3) {
                        str4 = "l";
                    }
                } else {
                    int i16 = zzbtfVar.zzb;
                    if (i16 == 1) {
                        str4 = "l";
                    } else if (i16 != 2) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i16).length() + 41);
                        sb2.append("Instream ad video aspect ratio ");
                        sb2.append(i16);
                        sb2.append(" is wrong.");
                        C0195o.m904c(sb2.toString());
                        str4 = "l";
                    }
                }
                bundle.putString("ia_var", str4);
            } else {
                bundle.putString("ad_tag", str3);
            }
            bundle.putBoolean("instr", true);
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43551Ld)).booleanValue() || zzbmvVar == null) {
            return;
        }
        zzfw zzfwVar = zzbmvVar.zzf;
        if (zzfwVar != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("startMuted", zzfwVar.zza);
            bundle2.putBoolean("clickToExpandRequested", zzfwVar.zzc);
            bundle2.putBoolean("customControlsRequested", zzfwVar.zzb);
            bundle.putBundle("video", bundle2);
        }
        bundle.putBoolean("disable_image_loading", zzbmvVar.zzb);
        bundle.putInt("preferred_ad_choices_position", zzbmvVar.zze);
    }
}
