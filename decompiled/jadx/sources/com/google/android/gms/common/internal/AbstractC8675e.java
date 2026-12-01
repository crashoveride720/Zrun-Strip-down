package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.C8646c;
import com.google.android.gms.common.api.AbstractC8628f;
import com.google.android.gms.common.api.C8623a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import p516oe.InterfaceC16783d;
import p516oe.InterfaceC16804k;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8675e<T extends IInterface> extends AbstractC8669c<T> implements C8623a.f {

    /* JADX INFO: renamed from: F */
    public final C8672d f42314F;

    /* JADX INFO: renamed from: G */
    public final Set<Scope> f42315G;

    /* JADX INFO: renamed from: H */
    public final Account f42316H;

    @VisibleForTesting
    public AbstractC8675e(Context context, Looper looper, AbstractC8678f abstractC8678f, C8646c c8646c, int i10, C8672d c8672d, InterfaceC16783d interfaceC16783d, InterfaceC16804k interfaceC16804k) {
        super(context, looper, abstractC8678f, c8646c, i10, interfaceC16783d == null ? null : new C8718y(interfaceC16783d), interfaceC16804k != null ? new C8720z(interfaceC16804k) : null, c8672d.m45757h());
        this.f42314F = c8672d;
        this.f42316H = c8672d.m45750a();
        this.f42315G = m45767f0(c8672d.m45752c());
    }

    @Override // com.google.android.gms.common.api.C8623a.f
    /* JADX INFO: renamed from: e */
    public Set<Scope> mo45610e() {
        return mo45609d() ? this.f42315G : Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: e0 */
    public Set<Scope> m45766e0(Set<Scope> set) {
        return set;
    }

    /* JADX INFO: renamed from: f0 */
    public final Set<Scope> m45767f0(Set<Scope> set) {
        Set<Scope> setM45766e0 = m45766e0(set);
        Iterator<Scope> it = setM45766e0.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                C18248r0.m88772a("Expanding scopes is not permitted, use implied scopes instead");
                return null;
            }
        }
        return setM45766e0;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: p */
    public final Account mo45733p() {
        return this.f42316H;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: r */
    public final Executor mo45735r() {
        return null;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: x */
    public final Set<Scope> mo45741x() {
        return this.f42315G;
    }

    public AbstractC8675e(Context context, Looper looper, int i10, C8672d c8672d, InterfaceC16783d interfaceC16783d, InterfaceC16804k interfaceC16804k) {
        this(context, looper, AbstractC8678f.m45770a(context), C8646c.m45644m(), i10, c8672d, (InterfaceC16783d) C8690k.m45797i(interfaceC16783d), (InterfaceC16804k) C8690k.m45797i(interfaceC16804k));
    }

    @Deprecated
    public AbstractC8675e(Context context, Looper looper, int i10, C8672d c8672d, AbstractC8628f.a aVar, AbstractC8628f.b bVar) {
        this(context, looper, i10, c8672d, (InterfaceC16783d) aVar, (InterfaceC16804k) bVar);
    }
}
