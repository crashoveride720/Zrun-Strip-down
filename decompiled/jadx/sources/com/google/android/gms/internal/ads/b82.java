package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzc;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes4.dex */
public final class b82 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f44355a;

    public b82(bi5 bi5Var) {
        this.f44355a = bi5Var;
    }

    /* JADX INFO: renamed from: a */
    public static b82 m46871a(bi5 bi5Var) {
        return new b82(bi5Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        String strValueOf;
        zzc zzcVar;
        t53 t53VarM50317a = ((he1) this.f44355a).m50317a();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44232y8)).booleanValue()) {
            String str = t53VarM50317a.f56827d.zzx;
            if (TextUtils.isEmpty(str)) {
                zzcVar = t53VarM50317a.f56827d.zzs;
                if (zzcVar != null) {
                    strValueOf = new JSONObject(zzcVar.zza).getString("request_id");
                    if (TextUtils.isEmpty(strValueOf)) {
                        strValueOf = String.valueOf(C19466x.m93629h().nextInt() & Integer.MAX_VALUE);
                    }
                } else {
                    strValueOf = String.valueOf(C19466x.m93629h().nextInt() & Integer.MAX_VALUE);
                }
            } else {
                try {
                    strValueOf = new JSONObject(str).getString("request_id");
                    if (TextUtils.isEmpty(strValueOf)) {
                        zzcVar = t53VarM50317a.f56827d.zzs;
                        if (zzcVar != null) {
                            try {
                                strValueOf = new JSONObject(zzcVar.zza).getString("request_id");
                                if (TextUtils.isEmpty(strValueOf)) {
                                    strValueOf = String.valueOf(C19466x.m93629h().nextInt() & Integer.MAX_VALUE);
                                }
                            } catch (JSONException unused) {
                            }
                        } else {
                            strValueOf = String.valueOf(C19466x.m93629h().nextInt() & Integer.MAX_VALUE);
                        }
                    }
                } catch (JSONException unused2) {
                }
            }
        } else {
            strValueOf = String.valueOf(C19466x.m93629h().nextInt() & Integer.MAX_VALUE);
        }
        ai5.m46273b(strValueOf);
        return strValueOf;
    }
}
