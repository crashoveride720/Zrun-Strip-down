package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzv;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class jf2 {

    /* JADX INFO: renamed from: c */
    public final String f50785c;

    /* JADX INFO: renamed from: d */
    public c53 f50786d = null;

    /* JADX INFO: renamed from: e */
    public z43 f50787e = null;

    /* JADX INFO: renamed from: f */
    public zzv f50788f = null;

    /* JADX INFO: renamed from: b */
    public final Map f50784b = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: a */
    public final List f50783a = Collections.synchronizedList(new ArrayList());

    public jf2(String str) {
        this.f50785c = str;
    }

    /* JADX INFO: renamed from: l */
    public static String m51306l(z43 z43Var) {
        return ((Boolean) C19327a0.m93451c().m58502d(b40.f43525K4)).booleanValue() ? z43Var.f60772p0 : z43Var.f60785w;
    }

    /* JADX INFO: renamed from: a */
    public final void m51307a(c53 c53Var) {
        this.f50786d = c53Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m51308b(z43 z43Var) {
        m51316j(z43Var, this.f50783a.size());
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m51309c(String str, List list) {
        try {
            Map map = this.f50784b;
            if (map.containsKey(str)) {
                zzv zzvVar = (zzv) map.get(str);
                List list2 = this.f50783a;
                int iIndexOf = list2.indexOf(zzvVar);
                try {
                    list2.remove(iIndexOf);
                } catch (IndexOutOfBoundsException e10) {
                    C19070s.m92446l().m57511l(e10, "AdapterResponseInfoCollector.replaceAdapterResponseInfoEntry");
                }
                this.f50784b.remove(str);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    m51316j((z43) it.next(), iIndexOf);
                    iIndexOf++;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m51310d(z43 z43Var, long j10, zze zzeVar) {
        m51317k(z43Var, j10, null, true);
    }

    /* JADX INFO: renamed from: e */
    public final void m51311e(z43 z43Var, long j10, zze zzeVar) {
        m51317k(z43Var, j10, zzeVar, false);
    }

    /* JADX INFO: renamed from: f */
    public final je1 m51312f() {
        return new je1(this.f50787e, "", this, this.f50786d, this.f50785c);
    }

    /* JADX INFO: renamed from: g */
    public final zzv m51313g() {
        return this.f50788f;
    }

    /* JADX INFO: renamed from: h */
    public final List m51314h() {
        return this.f50783a;
    }

    /* JADX INFO: renamed from: i */
    public final void m51315i(z43 z43Var) {
        Map map = this.f50784b;
        Object obj = map.get(m51306l(z43Var));
        List list = this.f50783a;
        int iIndexOf = list.indexOf(obj);
        if (iIndexOf < 0 || iIndexOf >= map.size()) {
            iIndexOf = list.indexOf(this.f50788f);
        }
        if (iIndexOf < 0 || iIndexOf >= map.size()) {
            return;
        }
        this.f50788f = (zzv) list.get(iIndexOf);
        while (true) {
            iIndexOf++;
            if (iIndexOf >= list.size()) {
                return;
            }
            zzv zzvVar = (zzv) list.get(iIndexOf);
            zzvVar.zzb = 0L;
            zzvVar.zzc = null;
        }
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m51316j(z43 z43Var, int i10) {
        Map map = this.f50784b;
        String strM51306l = m51306l(z43Var);
        if (map.containsKey(strM51306l)) {
            return;
        }
        Bundle bundle = new Bundle();
        JSONObject jSONObject = z43Var.f60783v;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                bundle.putString(next, jSONObject.getString(next));
            } catch (JSONException unused) {
            }
        }
        zzv zzvVar = new zzv(z43Var.f60711E, 0L, null, bundle, z43Var.f60713F, z43Var.f60715G, z43Var.f60717H, z43Var.f60719I);
        try {
            this.f50783a.add(i10, zzvVar);
        } catch (IndexOutOfBoundsException e10) {
            C19070s.m92446l().m57511l(e10, "AdapterResponseInfoCollector.addAdapterResponseInfoEntryAtLocation");
        }
        this.f50784b.put(strM51306l, zzvVar);
    }

    /* JADX INFO: renamed from: k */
    public final void m51317k(z43 z43Var, long j10, zze zzeVar, boolean z10) {
        Map map = this.f50784b;
        String strM51306l = m51306l(z43Var);
        if (map.containsKey(strM51306l)) {
            if (this.f50787e == null) {
                this.f50787e = z43Var;
            }
            zzv zzvVar = (zzv) map.get(strM51306l);
            zzvVar.zzb = j10;
            zzvVar.zzc = zzeVar;
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43732W7)).booleanValue() && z10) {
                this.f50788f = zzvVar;
            }
        }
    }
}
