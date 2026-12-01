package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class bs4 implements di4 {

    /* JADX INFO: renamed from: a */
    public final Map f44676a;

    /* JADX INFO: renamed from: b */
    public final Map f44677b;

    /* JADX INFO: renamed from: c */
    public final Map f44678c;

    /* JADX INFO: renamed from: d */
    public final Map f44679d;

    public /* synthetic */ bs4(as4 as4Var, byte[] bArr) {
        this.f44676a = new HashMap(as4Var.m46569e());
        this.f44677b = new HashMap(as4Var.m46570f());
        this.f44678c = new HashMap(as4Var.m46571g());
        this.f44679d = new HashMap(as4Var.m46572h());
    }

    @Override // com.google.android.gms.internal.ads.di4
    /* JADX INFO: renamed from: a */
    public final gh4 mo47267a(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        Map map = this.f44677b;
        String strM47805b = ci4Var.m47805b();
        if (map.containsKey(strM47805b)) {
            return ((aq4) map.get(strM47805b)).mo46424a(ci4Var, mi4Var);
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM47805b).length() + 47);
        sb2.append("No Key Parser for requested key type ");
        sb2.append(strM47805b);
        sb2.append(" available");
        throw new GeneralSecurityException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.di4
    /* JADX INFO: renamed from: b */
    public final ei4 mo47268b(yh4 yh4Var) throws GeneralSecurityException {
        Map map = this.f44678c;
        if (map.containsKey(yh4Var.getClass())) {
            return ((ir4) map.get(yh4Var.getClass())).mo49850a(yh4Var);
        }
        String strValueOf = String.valueOf(yh4Var.getClass());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39);
        sb2.append("No Key Format serializer for ");
        sb2.append(strValueOf);
        sb2.append(" available");
        throw new GeneralSecurityException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.di4
    /* JADX INFO: renamed from: c */
    public final ci4 mo47269c(gh4 gh4Var, mi4 mi4Var) throws GeneralSecurityException {
        Map map = this.f44676a;
        if (map.containsKey(gh4Var.getClass())) {
            return ((dq4) map.get(gh4Var.getClass())).mo47217a(gh4Var, mi4Var);
        }
        String strValueOf = String.valueOf(gh4Var.getClass());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 32);
        sb2.append("No Key serializer for ");
        sb2.append(strValueOf);
        sb2.append(" available");
        throw new GeneralSecurityException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.di4
    /* JADX INFO: renamed from: d */
    public final yh4 mo47270d(ei4 ei4Var) throws GeneralSecurityException {
        Map map = this.f44679d;
        String strM48740c = ei4Var.m48740c();
        if (map.containsKey(strM48740c)) {
            return ((fr4) map.get(strM48740c)).mo48335a(ei4Var);
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM48740c).length() + 54);
        sb2.append("No Parameters Parser for requested key type ");
        sb2.append(strM48740c);
        sb2.append(" available");
        throw new GeneralSecurityException(sb2.toString());
    }

    /* JADX INFO: renamed from: e */
    public final boolean m47271e(ci4 ci4Var) {
        return this.f44677b.containsKey(ci4Var.m47805b());
    }

    /* JADX INFO: renamed from: f */
    public final boolean m47272f(ei4 ei4Var) {
        return this.f44679d.containsKey(ei4Var.m48740c());
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Map m47273g() {
        return this.f44676a;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Map m47274h() {
        return this.f44677b;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Map m47275i() {
        return this.f44678c;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Map m47276j() {
        return this.f44679d;
    }
}
