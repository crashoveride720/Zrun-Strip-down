package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class n52 {

    /* JADX INFO: renamed from: a */
    public final x42 f53131a;

    /* JADX INFO: renamed from: b */
    public final tz1 f53132b;

    /* JADX INFO: renamed from: c */
    public final Object f53133c = new Object();

    /* JADX INFO: renamed from: d */
    public final List f53134d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public boolean f53135e;

    public n52(x42 x42Var, tz1 tz1Var) {
        this.f53131a = x42Var;
        this.f53132b = tz1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m53281a() {
        this.f53131a.m57700b(new l52(this));
    }

    /* JADX INFO: renamed from: b */
    public final JSONArray m53282b() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.f53133c) {
            try {
                if (!this.f53135e) {
                    x42 x42Var = this.f53131a;
                    if (!x42Var.m57703e()) {
                        m53281a();
                        return jSONArray;
                    }
                    m53283c(x42Var.m57702d());
                }
                Iterator it = this.f53134d.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((m52) it.next()).m52653a());
                }
                return jSONArray;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void m53283c(List list) {
        sz1 sz1VarM56378c;
        sz1 sz1VarM56378c2;
        zzbyu zzbyuVar;
        synchronized (this.f53133c) {
            try {
                if (this.f53135e) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zzbst zzbstVar = (zzbst) it.next();
                    String string = (!((Boolean) C19327a0.m93451c().m58502d(b40.f43786Za)).booleanValue() || (sz1VarM56378c2 = this.f53132b.m56378c(zzbstVar.zza)) == null || (zzbyuVar = sz1VarM56378c2.f56711c) == null) ? "" : zzbyuVar.toString();
                    String str = string;
                    boolean z10 = ((Boolean) C19327a0.m93451c().m58502d(b40.f43804ab)).booleanValue() && (sz1VarM56378c = this.f53132b.m56378c(zzbstVar.zza)) != null && sz1VarM56378c.f56712d;
                    List list2 = this.f53134d;
                    String str2 = zzbstVar.zza;
                    list2.add(new m52(str2, str, this.f53132b.m56379d(str2), zzbstVar.zzb ? 1 : 0, zzbstVar.zzd, zzbstVar.zzc, z10));
                }
                this.f53135e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
