package com.google.android.gms.internal.ads;

import android.content.Context;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.ads.internal.client.zze;
import com.umeng.analytics.pro.C11869f;
import com.umeng.ccg.C11902a;
import java.util.Locale;
import java.util.Map;
import p515od.EnumC16748c;

/* JADX INFO: loaded from: classes4.dex */
public final class pe3 {

    /* JADX INFO: renamed from: a */
    public final j22 f54441a;

    public pe3(j22 j22Var, Context context) {
        this.f54441a = j22Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m54225a(int i10, long j10, xe3 xe3Var, String str) {
        i22 i22VarM51083a = this.f54441a.m51083a();
        i22VarM51083a.m50570c(C11902a.f67838w, "start_preload");
        i22VarM51083a.m50570c("sp_ts", Long.toString(j10));
        i22VarM51083a.m50570c("ad_format", xe3Var.m57818b());
        i22VarM51083a.m50570c("ad_unit_id", xe3Var.m57817a());
        i22VarM51083a.m50570c(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, xe3Var.m57819c());
        i22VarM51083a.m50570c("max_ads", Integer.toString(i10));
        i22VarM51083a.m50570c(C11869f.f67393T, str);
        i22VarM51083a.m50571d();
    }

    /* JADX INFO: renamed from: b */
    public final void m54226b(Map map, long j10, String str) {
        i22 i22VarM51083a = this.f54441a.m51083a();
        i22VarM51083a.m50570c(C11902a.f67838w, "start_preload");
        i22VarM51083a.m50570c("sp_ts", Long.toString(j10));
        i22VarM51083a.m50570c(C11869f.f67393T, "1");
        for (EnumC16748c enumC16748c : map.keySet()) {
            String strValueOf = String.valueOf(enumC16748c.name().toLowerCase(Locale.ENGLISH));
            i22VarM51083a.m50570c(strValueOf.concat("_count"), Integer.toString(((Integer) map.get(enumC16748c)).intValue()));
        }
        i22VarM51083a.m50571d();
    }

    /* JADX INFO: renamed from: c */
    public final void m54227c(int i10, int i11, long j10, xe3 xe3Var) {
        i22 i22VarM51083a = this.f54441a.m51083a();
        i22VarM51083a.m50570c(C11902a.f67838w, "cache_resize");
        i22VarM51083a.m50570c("cs_ts", Long.toString(j10));
        i22VarM51083a.m50570c("orig_ma", Integer.toString(i10));
        i22VarM51083a.m50570c("max_ads", Integer.toString(i11));
        i22VarM51083a.m50570c("ad_format", xe3Var.m57818b());
        i22VarM51083a.m50570c("ad_unit_id", xe3Var.m57817a());
        i22VarM51083a.m50570c(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, xe3Var.m57819c());
        i22VarM51083a.m50570c(C11869f.f67393T, "1");
        i22VarM51083a.m50571d();
    }

    /* JADX INFO: renamed from: d */
    public final void m54228d(int i10, int i11, long j10, Long l10, String str, xe3 xe3Var, String str2) {
        i22 i22VarM51083a = this.f54441a.m51083a();
        i22VarM51083a.m50570c("plaac_ts", Long.toString(j10));
        i22VarM51083a.m50570c("max_ads", Integer.toString(i10));
        i22VarM51083a.m50570c("cache_size", Integer.toString(i11));
        i22VarM51083a.m50570c(C11902a.f67838w, "is_ad_available");
        if (xe3Var != null) {
            i22VarM51083a.m50570c("ad_unit_id", xe3Var.m57817a());
            i22VarM51083a.m50570c(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, xe3Var.m57819c());
            i22VarM51083a.m50570c("ad_format", xe3Var.m57818b());
        }
        if (l10 != null) {
            i22VarM51083a.m50570c("plaay_ts", Long.toString(l10.longValue()));
        }
        if (str != null) {
            i22VarM51083a.m50570c("gqi", str);
        }
        i22VarM51083a.m50570c(C11869f.f67393T, str2);
        i22VarM51083a.m50571d();
    }

    /* JADX INFO: renamed from: e */
    public final void m54229e(long j10, String str) {
        m54247w("poll_ad", "ppacwe_ts", j10, -1, -1, null, null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
    }

    /* JADX INFO: renamed from: f */
    public final void m54230f(long j10, xe3 xe3Var, int i10, int i11, String str) {
        m54247w("poll_ad", "ppac_ts", j10, i10, i11, null, xe3Var, str);
    }

    /* JADX INFO: renamed from: g */
    public final void m54231g(long j10, int i10, int i11, String str, xe3 xe3Var, String str2) {
        m54247w("poll_ad", "psvroc_ts", j10, i10, i11, str, xe3Var, str2);
    }

    /* JADX INFO: renamed from: h */
    public final void m54232h(long j10, int i10, int i11, String str, xe3 xe3Var, String str2) {
        i22 i22VarM51083a = this.f54441a.m51083a();
        i22VarM51083a.m50570c("ppla_ts", Long.toString(j10));
        i22VarM51083a.m50570c("ad_format", xe3Var.m57818b());
        i22VarM51083a.m50570c("ad_unit_id", xe3Var.m57817a());
        i22VarM51083a.m50570c(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, xe3Var.m57819c());
        i22VarM51083a.m50570c("max_ads", Integer.toString(i10));
        i22VarM51083a.m50570c("cache_size", Integer.toString(i11));
        i22VarM51083a.m50570c(C11902a.f67838w, "poll_ad");
        if (str != null) {
            i22VarM51083a.m50570c("gqi", str);
        }
        i22VarM51083a.m50570c(C11869f.f67393T, str2);
        i22VarM51083a.m50571d();
    }

    /* JADX INFO: renamed from: i */
    public final void m54233i(long j10, String str, xe3 xe3Var, int i10, int i11, String str2) {
        m54247w("paa", "pano_ts", j10, i10, i11, str, xe3Var, str2);
    }

    /* JADX INFO: renamed from: j */
    public final void m54234j(long j10, xe3 xe3Var, int i10, String str) {
        m54247w("pae", "paeo_ts", j10, i10, 0, null, xe3Var, str);
    }

    /* JADX INFO: renamed from: k */
    public final void m54235k(long j10, xe3 xe3Var, zze zzeVar, int i10, int i11, String str) {
        i22 i22VarM51083a = this.f54441a.m51083a();
        i22VarM51083a.m50570c(C11902a.f67838w, "pftla");
        i22VarM51083a.m50570c("pftlat_ts", Long.toString(j10));
        i22VarM51083a.m50570c("pftlaec", Integer.toString(zzeVar.zza));
        i22VarM51083a.m50570c("ad_format", xe3Var.m57818b());
        i22VarM51083a.m50570c("max_ads", Integer.toString(i10));
        i22VarM51083a.m50570c("cache_size", Integer.toString(i11));
        i22VarM51083a.m50570c("ad_unit_id", xe3Var.m57817a());
        i22VarM51083a.m50570c(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, xe3Var.m57819c());
        i22VarM51083a.m50570c(C11869f.f67393T, str);
        i22VarM51083a.m50571d();
    }

    /* JADX INFO: renamed from: l */
    public final void m54236l(long j10, EnumC16748c enumC16748c, int i10) {
        m54246v("pda", j10, null, null, enumC16748c, -1, -1, i10, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
    }

    /* JADX INFO: renamed from: m */
    public final void m54237m(long j10, String str, String str2, EnumC16748c enumC16748c, int i10, int i11) {
        m54246v("pd", j10, str, str2, enumC16748c, i10, i11, 1, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
    }

    /* JADX INFO: renamed from: n */
    public final void m54238n(EnumC16748c enumC16748c, long j10, int i10) {
        m54246v("pgcs", j10, null, null, enumC16748c, -1, -1, i10, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
    }

    /* JADX INFO: renamed from: o */
    public final void m54239o(long j10, String str, String str2, EnumC16748c enumC16748c, int i10, int i11) {
        m54246v("pgc", j10, str, str2, enumC16748c, i10, i11, 1, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
    }

    /* JADX INFO: renamed from: p */
    public final void m54240p(int i10, long j10, String str, String str2, EnumC16748c enumC16748c, int i11) {
        m54246v("pnav", j10, str, str2, enumC16748c, i11, i10, 1, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
    }

    /* JADX INFO: renamed from: q */
    public final void m54241q(long j10, String str, String str2, EnumC16748c enumC16748c, int i10, int i11, int i12, int i13) {
        m54248x("acmpa", j10, str, str2, enumC16748c, i10, i11, 0, i12, i13);
    }

    /* JADX INFO: renamed from: r */
    public final void m54242r(long j10, String str, String str2, EnumC16748c enumC16748c, int i10, int i11, int i12, int i13, int i14) {
        m54248x("acmpr", j10, str, str2, enumC16748c, i10, i11, i12, i13, i14);
    }

    /* JADX INFO: renamed from: s */
    public final void m54243s(long j10, int i10, int i11) {
        i22 i22VarM51083a = this.f54441a.m51083a();
        i22VarM51083a.m50570c(C11902a.f67838w, "acmlr");
        i22VarM51083a.m50570c("pat", Long.toString(j10));
        i22VarM51083a.m50570c("mpl", Integer.toString(i10));
        i22VarM51083a.m50570c("pas", Integer.toString(i11));
        i22VarM51083a.m50571d();
    }

    /* JADX INFO: renamed from: t */
    public final void m54244t(long j10, long j11, long j12, long j13, long j14) {
        i22 i22VarM51083a = this.f54441a.m51083a();
        i22VarM51083a.m50570c(C11902a.f67838w, "iic");
        i22VarM51083a.m50570c("pat", Long.toString(j10));
        i22VarM51083a.m50570c("bot", Long.toString(j11));
        i22VarM51083a.m50570c("cim", Long.toString(j12));
        i22VarM51083a.m50570c("mbot", Long.toString(j13));
        i22VarM51083a.m50570c("mim", Long.toString(j14));
        i22VarM51083a.m50571d();
    }

    /* JADX INFO: renamed from: u */
    public final void m54245u(long j10, EnumC16748c enumC16748c, String str, String str2, boolean z10) {
        i22 i22VarM51083a = this.f54441a.m51083a();
        i22VarM51083a.m50570c("poaca_ts", Long.toString(j10));
        i22VarM51083a.m50570c(C11902a.f67838w, true != z10 ? "poac" : "poact");
        i22VarM51083a.m50570c("ad_unit_id", str2);
        i22VarM51083a.m50570c(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, str);
        if (enumC16748c != null) {
            i22VarM51083a.m50570c("ad_format", enumC16748c.name().toLowerCase(Locale.ENGLISH));
        }
        i22VarM51083a.m50571d();
    }

    /* JADX INFO: renamed from: v */
    public final void m54246v(String str, long j10, String str2, String str3, EnumC16748c enumC16748c, int i10, int i11, int i12, String str4) {
        i22 i22VarM51083a = this.f54441a.m51083a();
        i22VarM51083a.m50570c(C11902a.f67838w, str);
        i22VarM51083a.m50570c("pat", Long.toString(j10));
        i22VarM51083a.m50570c("ad_format", enumC16748c.name().toLowerCase(Locale.ENGLISH));
        i22VarM51083a.m50570c("max_ads", Integer.toString(i10));
        i22VarM51083a.m50570c("cache_size", Integer.toString(i11));
        i22VarM51083a.m50570c("pas", Integer.toString(i12));
        i22VarM51083a.m50570c(C11869f.f67393T, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        i22VarM51083a.m50570c("ad_unit_id", str3);
        i22VarM51083a.m50570c(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, str2);
        i22VarM51083a.m50571d();
    }

    /* JADX INFO: renamed from: w */
    public final void m54247w(String str, String str2, long j10, int i10, int i11, String str3, xe3 xe3Var, String str4) {
        i22 i22VarM51083a = this.f54441a.m51083a();
        i22VarM51083a.m50570c(str2, Long.toString(j10));
        if (xe3Var != null) {
            i22VarM51083a.m50570c("ad_unit_id", xe3Var.m57817a());
            i22VarM51083a.m50570c("ad_format", xe3Var.m57818b());
            i22VarM51083a.m50570c(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, xe3Var.m57819c());
        }
        i22VarM51083a.m50570c(C11902a.f67838w, str);
        if (str3 != null) {
            i22VarM51083a.m50570c("gqi", str3);
        }
        if (i10 >= 0) {
            i22VarM51083a.m50570c("max_ads", Integer.toString(i10));
        }
        if (i11 >= 0) {
            i22VarM51083a.m50570c("cache_size", Integer.toString(i11));
        }
        i22VarM51083a.m50570c(C11869f.f67393T, str4);
        i22VarM51083a.m50571d();
    }

    /* JADX INFO: renamed from: x */
    public final void m54248x(String str, long j10, String str2, String str3, EnumC16748c enumC16748c, int i10, int i11, int i12, int i13, int i14) {
        i22 i22VarM51083a = this.f54441a.m51083a();
        i22VarM51083a.m50570c(C11902a.f67838w, str);
        i22VarM51083a.m50570c("pat", Long.toString(j10));
        i22VarM51083a.m50570c(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, str2);
        i22VarM51083a.m50570c("ad_unit_id", str3);
        i22VarM51083a.m50570c("max_ads", Integer.toString(i10));
        i22VarM51083a.m50570c("cache_size", Integer.toString(i11));
        i22VarM51083a.m50570c("tpcnt", Integer.toString(i13));
        i22VarM51083a.m50570c("mpl", Integer.toString(i14));
        if (enumC16748c != null) {
            i22VarM51083a.m50570c("ad_format", enumC16748c.name().toLowerCase(Locale.ENGLISH));
        }
        if (i12 > 0) {
            i22VarM51083a.m50570c("nptr", Integer.toString(i12));
        }
        i22VarM51083a.m50571d();
    }
}
