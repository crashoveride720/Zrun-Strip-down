package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class hs0 {

    /* JADX INFO: renamed from: a */
    public final boolean f49444a;

    /* JADX INFO: renamed from: b */
    public final int f49445b;

    /* JADX INFO: renamed from: c */
    public final int f49446c;

    /* JADX INFO: renamed from: d */
    public final int f49447d;

    /* JADX INFO: renamed from: e */
    public final int f49448e;

    /* JADX INFO: renamed from: f */
    public final int f49449f;

    /* JADX INFO: renamed from: g */
    public final int f49450g;

    /* JADX INFO: renamed from: h */
    public final int f49451h;

    /* JADX INFO: renamed from: i */
    public final boolean f49452i;

    /* JADX INFO: renamed from: j */
    public final boolean f49453j;

    /* JADX INFO: renamed from: k */
    public final boolean f49454k;

    /* JADX INFO: renamed from: l */
    public final boolean f49455l;

    /* JADX INFO: renamed from: m */
    public final long f49456m;

    /* JADX INFO: renamed from: n */
    public final long f49457n;

    public hs0(String str) {
        JSONObject jSONObject = null;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
            }
        }
        this.f49444a = m50424a(jSONObject, "aggressive_media_codec_release", b40.f43385C0);
        this.f49445b = m50425b(jSONObject, "byte_buffer_precache_limit", b40.f44025n);
        this.f49446c = m50425b(jSONObject, "exo_cache_buffer_size", b40.f43348A);
        this.f49447d = m50425b(jSONObject, "exo_connect_timeout_millis", b40.f43953j);
        s30 s30Var = b40.f43936i;
        if (jSONObject != null) {
            try {
                jSONObject.getString("exo_player_version");
            } catch (JSONException unused2) {
            }
        }
        this.f49448e = m50425b(jSONObject, "exo_read_timeout_millis", b40.f43971k);
        this.f49449f = m50425b(jSONObject, "load_check_interval_bytes", b40.f43989l);
        this.f49450g = m50425b(jSONObject, "player_precache_limit", b40.f44007m);
        this.f49451h = m50425b(jSONObject, "socket_receive_buffer_size", b40.f44043o);
        this.f49452i = m50424a(jSONObject, "use_cache_data_source", b40.f44229y5);
        m50425b(jSONObject, "min_retry_count", b40.f44061p);
        this.f49453j = m50424a(jSONObject, "treat_load_exception_as_non_fatal", b40.f44097r);
        this.f49454k = m50424a(jSONObject, "enable_multiple_video_playback", b40.f43523K2);
        this.f49455l = m50424a(jSONObject, "use_range_http_data_source", b40.f43557M2);
        this.f49456m = m50426c(jSONObject, "range_http_data_source_high_water_mark", b40.f43574N2);
        this.f49457n = m50426c(jSONObject, "range_http_data_source_low_water_mark", b40.f43591O2);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m50424a(JSONObject jSONObject, String str, s30 s30Var) {
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue();
        if (jSONObject != null) {
            try {
                return jSONObject.getBoolean(str);
            } catch (JSONException unused) {
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: b */
    public static final int m50425b(JSONObject jSONObject, String str, s30 s30Var) {
        if (jSONObject != null) {
            try {
                return jSONObject.getInt(str);
            } catch (JSONException unused) {
            }
        }
        return ((Integer) C19327a0.m93451c().m58502d(s30Var)).intValue();
    }

    /* JADX INFO: renamed from: c */
    public static final long m50426c(JSONObject jSONObject, String str, s30 s30Var) {
        if (jSONObject != null) {
            try {
                return jSONObject.getLong(str);
            } catch (JSONException unused) {
            }
        }
        return ((Long) C19327a0.m93451c().m58502d(s30Var)).longValue();
    }
}
