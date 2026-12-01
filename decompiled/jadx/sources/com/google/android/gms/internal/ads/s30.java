package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s30 {

    /* JADX INFO: renamed from: a */
    public final int f56185a;

    /* JADX INFO: renamed from: b */
    public final String f56186b;

    /* JADX INFO: renamed from: c */
    public final Object f56187c;

    /* JADX INFO: renamed from: d */
    public final Object f56188d;

    public /* synthetic */ s30(int i10, String str, Object obj, Object obj2, byte[] bArr) {
        this.f56185a = i10;
        this.f56186b = str;
        this.f56187c = obj;
        this.f56188d = obj2;
        C19327a0.m93450b().m55956a(this);
    }

    /* JADX INFO: renamed from: h */
    public static s30 m55426h(int i10, String str, int i11, int i12) {
        return new o30(1, str, Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* JADX INFO: renamed from: i */
    public static s30 m55427i(int i10, String str, long j10, long j11) {
        return new p30(1, str, Long.valueOf(j10), Long.valueOf(j11));
    }

    /* JADX INFO: renamed from: j */
    public static s30 m55428j(int i10, String str, float f10, float f11) {
        return new q30(1, str, Float.valueOf(f10), Float.valueOf(f11));
    }

    /* JADX INFO: renamed from: k */
    public static s30 m55429k(int i10, String str) {
        r30 r30Var = new r30(1, "gads:sdk_core_constants:experiment_id", null, null);
        C19327a0.m93450b().m55957b(r30Var);
        return r30Var;
    }

    /* JADX INFO: renamed from: l */
    public static s30 m55430l(int i10, String str) {
        r30 r30Var = new r30(1, "gads:sdk_core_constants_service:experiment_id", null, null);
        C19327a0.m93450b().m55958c(r30Var);
        return r30Var;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo53253a(Bundle bundle);

    /* JADX INFO: renamed from: b */
    public abstract void mo53254b(SharedPreferences.Editor editor, Object obj);

    /* JADX INFO: renamed from: c */
    public abstract Object mo53255c(JSONObject jSONObject);

    /* JADX INFO: renamed from: d */
    public abstract Object mo53256d(SharedPreferences sharedPreferences);

    /* JADX INFO: renamed from: e */
    public final String m55431e() {
        return this.f56186b;
    }

    /* JADX INFO: renamed from: f */
    public final Object m55432f() {
        return C19327a0.m93451c().m58500b() ? this.f56188d : this.f56187c;
    }

    /* JADX INFO: renamed from: g */
    public final Object m55433g() {
        return C19327a0.m93451c().m58502d(this);
    }

    /* JADX INFO: renamed from: m */
    public final int m55434m() {
        return this.f56185a;
    }
}
