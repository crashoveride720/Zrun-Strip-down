package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class va5 implements hb5 {

    /* JADX INFO: renamed from: a */
    public final ra5 f58390a;

    /* JADX INFO: renamed from: b */
    public final tb5 f58391b;

    /* JADX INFO: renamed from: c */
    public final boolean f58392c;

    /* JADX INFO: renamed from: d */
    public final u85 f58393d;

    public va5(tb5 tb5Var, u85 u85Var, ra5 ra5Var) {
        this.f58391b = tb5Var;
        this.f58392c = ra5Var instanceof f95;
        this.f58393d = u85Var;
        this.f58390a = ra5Var;
    }

    /* JADX INFO: renamed from: j */
    public static va5 m56895j(tb5 tb5Var, u85 u85Var, ra5 ra5Var) {
        return new va5(tb5Var, u85Var, ra5Var);
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: a */
    public final int mo50301a(Object obj) {
        int iM58168h;
        int iNumberOfLeadingZeros;
        int i10;
        int iM56505h = ((l95) obj).zzt.m56505h();
        if (!this.f58392c) {
            return iM56505h;
        }
        nb5 nb5Var = ((f95) obj).zza.f60156a;
        int size = nb5Var.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Map.Entry entryM53373b = nb5Var.m53373b(i12);
            x85 x85VarM51767a = ((kb5) entryM53373b).m51767a();
            Object value = entryM53373b.getValue();
            if (x85VarM51767a.zzc() != gc5.MESSAGE || x85VarM51767a.mo49664j() || x85VarM51767a.mo49663i()) {
                iM58168h = y85.m58168h(x85VarM51767a, value);
            } else {
                if (value instanceof aa5) {
                    int iMo49665k = ((kb5) entryM53373b).m51767a().mo49665k();
                    int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(8) * 9;
                    int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(16) * 9;
                    int iNumberOfLeadingZeros4 = (352 - (Integer.numberOfLeadingZeros(iMo49665k) * 9)) >>> 6;
                    int iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(24) * 9;
                    int iM46139b = ((aa5) value).m46139b();
                    int i13 = (352 - iNumberOfLeadingZeros2) >>> 6;
                    i10 = i13 + i13 + ((352 - iNumberOfLeadingZeros3) >>> 6) + iNumberOfLeadingZeros4;
                    iNumberOfLeadingZeros = ((352 - iNumberOfLeadingZeros5) >>> 6) + ((352 - (Integer.numberOfLeadingZeros(iM46139b) * 9)) >>> 6) + iM46139b;
                } else {
                    int iMo49665k2 = ((kb5) entryM53373b).m51767a().mo49665k();
                    int iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(8) * 9;
                    int iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(16) * 9;
                    int iNumberOfLeadingZeros8 = (352 - (Integer.numberOfLeadingZeros(iMo49665k2) * 9)) >>> 6;
                    iNumberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(24) * 9)) >>> 6) + o85.m53760c((ra5) value);
                    int i14 = (352 - iNumberOfLeadingZeros6) >>> 6;
                    i10 = i14 + i14 + ((352 - iNumberOfLeadingZeros7) >>> 6) + iNumberOfLeadingZeros8;
                }
                iM58168h = i10 + iNumberOfLeadingZeros;
            }
            i11 += iM58168h;
        }
        return iM56505h + i11;
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: b */
    public final void mo50302b(Object obj, byte[] bArr, int i10, int i11, p75 p75Var) throws IOException {
        l95 l95Var = (l95) obj;
        if (l95Var.zzt == ub5.m56498a()) {
            l95Var.zzt = ub5.m56499b();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: c */
    public final int mo50303c(Object obj) {
        int iHashCode = ((l95) obj).zzt.hashCode();
        return this.f58392c ? (iHashCode * 53) + ((f95) obj).zza.f60156a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: d */
    public final void mo50304d(Object obj, j85 j85Var, t85 t85Var) throws IOException {
        vb5.m56919j(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: e */
    public final boolean mo50305e(Object obj) {
        return ((f95) obj).zza.m58173d();
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: f */
    public final void mo50306f(Object obj, Object obj2) {
        jb5.m51230f(this.f58391b, obj, obj2);
        if (this.f58392c) {
            jb5.m51229e(this.f58393d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: g */
    public final void mo50307g(Object obj) {
        ((l95) obj).zzt.m56501d();
        ((f95) obj).zza.m58171b();
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: h */
    public final void mo50308h(Object obj, p85 p85Var) throws IOException {
        Iterator itM58172c = ((f95) obj).zza.m58172c();
        while (itM58172c.hasNext()) {
            Map.Entry entry = (Map.Entry) itM58172c.next();
            x85 x85Var = (x85) entry.getKey();
            if (x85Var.zzc() != gc5.MESSAGE || x85Var.mo49664j() || x85Var.mo49663i()) {
                C18248r0.m88772a("Found invalid MessageSet item.");
                return;
            } else if (entry instanceof y95) {
                p85Var.m54153I(x85Var.mo49665k(), ((y95) entry).m58176a().m46140c());
            } else {
                p85Var.m54153I(x85Var.mo49665k(), entry.getValue());
            }
        }
        ((l95) obj).zzt.m56503f(p85Var);
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: i */
    public final boolean mo50309i(Object obj, Object obj2) {
        if (!((l95) obj).zzt.equals(((l95) obj2).zzt)) {
            return false;
        }
        if (this.f58392c) {
            return ((f95) obj).zza.equals(((f95) obj2).zza);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.hb5
    /* JADX INFO: renamed from: k */
    public final Object mo50310k() {
        ra5 ra5Var = this.f58390a;
        return ra5Var instanceof l95 ? ((l95) ra5Var).m52198L() : ra5Var.mo52157a().mo48125W();
    }
}
