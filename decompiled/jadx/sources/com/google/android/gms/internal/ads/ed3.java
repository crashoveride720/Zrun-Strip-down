package com.google.android.gms.internal.ads;

import ae.AbstractC0204x;
import ae.C0201u;
import ae.EnumC0200t;
import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ed3 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0204x f46898a;

    /* JADX INFO: renamed from: b */
    public final C0201u f46899b;

    /* JADX INFO: renamed from: c */
    public final uf4 f46900c;

    /* JADX INFO: renamed from: d */
    public final fd3 f46901d;

    /* JADX INFO: renamed from: e */
    public final iy0 f46902e;

    public ed3(AbstractC0204x abstractC0204x, C0201u c0201u, uf4 uf4Var, fd3 fd3Var, iy0 iy0Var) {
        this.f46898a = abstractC0204x;
        this.f46899b = c0201u;
        this.f46900c = uf4Var;
        this.f46901d = fd3Var;
        this.f46902e = iy0Var;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m48672a(String str) {
        if (str != null) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43900g)).booleanValue() || !str.isEmpty()) {
                try {
                    return m48676e(str, 0L, 1);
                } catch (NullPointerException | RejectedExecutionException unused) {
                    return jf4.m51318a(EnumC0200t.PERMANENT_FAILURE);
                }
            }
        }
        return jf4.m51318a(EnumC0200t.PERMANENT_FAILURE);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceFutureC16850n m48673b(int i10, long j10, String str, EnumC0200t enumC0200t) {
        if (enumC0200t != EnumC0200t.RETRIABLE_FAILURE) {
            return jf4.m51318a(enumC0200t);
        }
        AbstractC0204x abstractC0204x = this.f46898a;
        long jMo899b = abstractC0204x.mo899b();
        if (i10 != 1) {
            jMo899b = (long) (abstractC0204x.mo900c() * j10);
        }
        return m48676e(str, jMo899b, i10 + 1);
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceFutureC16850n m48676e(final String str, final long j10, final int i10) {
        final String string;
        AbstractC0204x abstractC0204x = this.f46898a;
        if (i10 > abstractC0204x.mo898a()) {
            fd3 fd3Var = this.f46901d;
            if (fd3Var == null || !abstractC0204x.mo901d()) {
                return jf4.m51318a(EnumC0200t.RETRIABLE_FAILURE);
            }
            fd3Var.m49194a(str, "", 2);
            return jf4.m51318a(EnumC0200t.BUFFERED);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43875ea)).booleanValue()) {
            Uri uri = Uri.parse(str);
            String encodedQuery = uri.getEncodedQuery();
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            builderClearQuery.appendQueryParameter("pa", Integer.toString(i10));
            String strValueOf = String.valueOf(builderClearQuery.build());
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + String.valueOf(encodedQuery).length());
            sb2.append(strValueOf);
            sb2.append("&");
            sb2.append(encodedQuery);
            string = sb2.toString();
        } else {
            string = str;
        }
        pe4 pe4Var = new pe4() { // from class: com.google.android.gms.internal.ads.dd3
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f45899a.m48673b(i10, j10, str, (EnumC0200t) obj);
            }
        };
        uf4 uf4Var = this.f46900c;
        return j10 == 0 ? jf4.m51327j(uf4Var.submit(new Callable() { // from class: com.google.android.gms.internal.ads.cd3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f45256a.m48675d(string);
            }
        }), pe4Var, uf4Var) : jf4.m51327j(uf4Var.schedule(new Callable() { // from class: com.google.android.gms.internal.ads.bd3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f44405a.m48674c(string);
            }
        }, j10, TimeUnit.MILLISECONDS), pe4Var, uf4Var);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final EnumC0200t m48675d(String str) {
        iy0 iy0Var;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44198wa)).booleanValue() || (iy0Var = this.f46902e) == null || (!C19070s.m92441g().m98855S(str) && !C19070s.m92441g().m98856T(str))) {
            return this.f46899b.m919b(str, null);
        }
        String strM50972b = iy0Var.m50972b();
        HashMap map = new HashMap();
        if (strM50972b != null) {
            map.put((String) C19327a0.m93451c().m58502d(b40.f44216xa), strM50972b);
        }
        return this.f46899b.m919b(str, map);
    }
}
