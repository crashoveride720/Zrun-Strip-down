package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3007c0;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class mh4 {

    /* JADX INFO: renamed from: a */
    public final List f52618a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public ch4 f52619b;

    /* JADX INFO: renamed from: c */
    public final Map f52620c;

    /* JADX INFO: renamed from: d */
    public boolean f52621d;

    public mh4() {
        this.f52619b = xo4.f59830b.mo57495k() ? null : m52833e();
        this.f52620c = new HashMap();
        this.f52621d = false;
    }

    /* JADX INFO: renamed from: e */
    public static ch4 m52833e() {
        try {
            return li4.m52300a();
        } catch (GeneralSecurityException e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final mh4 m52834a(kh4 kh4Var) {
        if (kh4Var.m51816h() != null) {
            C18248r0.m88772a("Entry has already been added to a KeysetHandle.Builder");
            return null;
        }
        if (kh4Var.m51811c()) {
            m52837d();
        }
        kh4Var.m51817i(this);
        this.f52618a.add(kh4Var);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final mh4 m52835b(ch4 ch4Var) {
        this.f52619b = ch4Var;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final sh4 m52836c() throws GeneralSecurityException {
        int i10;
        byte[] bArr = null;
        if (this.f52621d) {
            C3558d.m15416a("KeysetHandle.Builder#build must only be called once");
            return null;
        }
        this.f52621d = true;
        List<kh4> list = this.f52618a;
        ArrayList arrayList = new ArrayList(list.size());
        int i11 = 0;
        while (i11 < list.size() - 1) {
            int i12 = i11 + 1;
            if (((kh4) list.get(i11)).m51815g() == lh4.f51992a && ((kh4) list.get(i12)).m51815g() != lh4.f51992a) {
                C3558d.m15416a("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                return null;
            }
            i11 = i12;
        }
        HashSet hashSet = new HashSet();
        Integer num = null;
        for (kh4 kh4Var : list) {
            kh4Var.m51813e();
            if (kh4Var.m51815g() == null) {
                C3558d.m15416a("No ID was set (with withFixedId or withRandomId)");
                return null;
            }
            int i13 = 3;
            if (kh4Var.m51815g() == lh4.f51992a) {
                int i14 = 0;
                while (true) {
                    if (i14 != 0 && !hashSet.contains(Integer.valueOf(i14))) {
                        break;
                    }
                    int i15 = fs4.f47730a;
                    i14 = 0;
                    while (i14 == 0) {
                        byte[] bArrM58786a = zr4.m58786a(4);
                        i14 = (bArrM58786a[3] & 255) | ((bArrM58786a[0] & 255) << 24) | ((bArrM58786a[1] & 255) << 16) | ((bArrM58786a[2] & 255) << 8);
                    }
                }
                i10 = i14;
            } else {
                kh4Var.m51815g();
                i10 = 0;
            }
            Integer numValueOf = Integer.valueOf(i10);
            if (hashSet.contains(numValueOf)) {
                int i16 = i10;
                StringBuilder sb2 = new StringBuilder(String.valueOf(i16).length() + 31);
                sb2.append("Id ");
                sb2.append(i16);
                sb2.append(" is used twice in the keyset");
                throw new GeneralSecurityException(sb2.toString());
            }
            hashSet.add(numValueOf);
            if (this.f52619b == null) {
                C3558d.m15416a("Cannot build keyset: a target Configuration is required to generate a key from Parameters. Use Builder#setConfiguration.");
                return null;
            }
            gh4 gh4VarM55283c = rq4.m55280a().m55283c(kh4Var.m51814f(), true != kh4Var.m51814f().mo46318a() ? null : numValueOf);
            ih4 ih4VarM51813e = kh4Var.m51813e();
            ih4 ih4Var = ih4.f49918b;
            if (!ih4Var.equals(ih4VarM51813e)) {
                if (ih4.f49919c.equals(ih4VarM51813e)) {
                    i13 = 4;
                } else {
                    if (!ih4.f49920d.equals(ih4VarM51813e)) {
                        C18248r0.m88772a("Unknown key status");
                        return null;
                    }
                    i13 = 5;
                }
            }
            ph4 ph4Var = new ph4(gh4VarM55283c, i13, i10, kh4Var.m51811c(), false, ph4.f54494h, null);
            if (kh4Var.m51811c()) {
                if (num != null) {
                    C3558d.m15416a("Two primaries were set");
                    return null;
                }
                if (kh4Var.m51813e() != ih4Var) {
                    C3558d.m15416a("Primary key is not enabled");
                    return null;
                }
                num = numValueOf;
            }
            arrayList.add(ph4Var);
        }
        if (num != null) {
            return sh4.m55683i(new sh4(arrayList, this.f52620c, bArr));
        }
        C3558d.m15416a("No primary was set");
        return null;
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final void m52837d() {
        Iterator it = this.f52618a.iterator();
        while (it.hasNext()) {
            ((kh4) it.next()).m51812d(false);
        }
    }
}
