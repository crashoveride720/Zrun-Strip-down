package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class w64 {

    /* JADX INFO: renamed from: a */
    public final u54 f58937a;

    /* JADX INFO: renamed from: b */
    public final boolean f58938b;

    /* JADX INFO: renamed from: c */
    public final v64 f58939c;

    public w64(v64 v64Var, boolean z10, u54 u54Var, int i10) {
        this.f58939c = v64Var;
        this.f58938b = z10;
        this.f58937a = u54Var;
    }

    /* JADX INFO: renamed from: a */
    public static w64 m57262a(final u54 u54Var) {
        return new w64(new v64() { // from class: com.google.android.gms.internal.ads.t64
            @Override // com.google.android.gms.internal.ads.v64
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Iterator mo54974a(w64 w64Var, CharSequence charSequence) {
                return new n64(w64Var, charSequence, u54Var);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static w64 m57263b(Pattern pattern) {
        final z54 z54Var = new z54(pattern);
        g64.m49635f(!((y54) z54Var.mo57253a("")).f60104a.matches(), "The pattern may not match the empty string: %s", z54Var);
        return new w64(new v64() { // from class: com.google.android.gms.internal.ads.r64
            @Override // com.google.android.gms.internal.ads.v64
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Iterator mo54974a(w64 w64Var, CharSequence charSequence) {
                return new o64(w64Var, charSequence, z54Var.mo57253a(charSequence));
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static w64 m57264c(int i10) {
        final int i11 = 4000;
        return new w64(new v64(i11) { // from class: com.google.android.gms.internal.ads.s64
            @Override // com.google.android.gms.internal.ads.v64
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Iterator mo54974a(w64 w64Var, CharSequence charSequence) {
                return new p64(w64Var, charSequence, 4000);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final w64 m57265d() {
        return new w64(this.f58939c, true, this.f58937a, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: e */
    public final w64 m57266e(u54 u54Var) {
        u54Var.getClass();
        return new w64(this.f58939c, this.f58938b, u54Var, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: f */
    public final Iterable m57267f(CharSequence charSequence) {
        charSequence.getClass();
        return new q64(this, charSequence);
    }

    /* JADX INFO: renamed from: g */
    public final List m57268g(CharSequence charSequence) {
        charSequence.getClass();
        Iterator itM57269h = m57269h(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itM57269h.hasNext()) {
            arrayList.add((String) itM57269h.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ u54 m57270i() {
        return this.f58937a;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean m57271j() {
        return this.f58938b;
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final Iterator m57269h(CharSequence charSequence) {
        return this.f58939c.mo54974a(this, charSequence);
    }

    public w64(v64 v64Var) {
        this(v64Var, false, s54.f56250b, Integer.MAX_VALUE);
    }
}
