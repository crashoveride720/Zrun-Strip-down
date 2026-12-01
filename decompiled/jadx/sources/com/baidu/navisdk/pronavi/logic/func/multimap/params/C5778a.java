package com.baidu.navisdk.pronavi.logic.func.multimap.params;

import android.animation.Animator;
import com.baidu.navisdk.pronavi.logic.func.multimap.interfaces.InterfaceC5776a;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.params.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5778a {

    /* JADX INFO: renamed from: a */
    private final int f27755a;

    /* JADX INFO: renamed from: b */
    private final ArrayList<Animator> f27756b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5776a f27757c;

    public /* synthetic */ C5778a(int i10, ArrayList arrayList, InterfaceC5776a interfaceC5776a, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? new ArrayList() : arrayList, (i11 & 4) != 0 ? null : interfaceC5776a);
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<Animator> m28199a() {
        return this.f27756b;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC5776a m28200b() {
        return this.f27757c;
    }

    /* JADX INFO: renamed from: c */
    public final int m28201c() {
        return this.f27755a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5778a)) {
            return false;
        }
        C5778a c5778a = (C5778a) obj;
        return this.f27755a == c5778a.f27755a && C15526s.m79938b(this.f27756b, c5778a.f27756b) && C15526s.m79938b(this.f27757c, c5778a.f27757c);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f27755a) * 31) + this.f27756b.hashCode()) * 31;
        InterfaceC5776a interfaceC5776a = this.f27757c;
        return iHashCode + (interfaceC5776a == null ? 0 : interfaceC5776a.hashCode());
    }

    public String toString() {
        return "AnimParams(time=" + this.f27755a + ", list=" + this.f27756b + ", listener=" + this.f27757c + ')';
    }

    public C5778a(int i10, ArrayList<Animator> arrayList, InterfaceC5776a interfaceC5776a) {
        arrayList.getClass();
        this.f27755a = i10;
        this.f27756b = arrayList;
        this.f27757c = interfaceC5776a;
    }

    public C5778a() {
        this(0, null, null, 7, null);
    }
}
