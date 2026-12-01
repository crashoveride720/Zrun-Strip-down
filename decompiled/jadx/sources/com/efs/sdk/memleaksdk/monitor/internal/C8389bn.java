package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bn */
/* JADX INFO: loaded from: classes3.dex */
public final class C8389bn extends AbstractC8398bw {

    /* JADX INFO: renamed from: a */
    final String f40819a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l<InterfaceC8368au, Boolean> f40820b;

    /* JADX INFO: renamed from: c */
    private final AbstractC8399bx f40821c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C8389bn(AbstractC8399bx abstractC8399bx, String str, InterfaceC16567l<? super InterfaceC8368au, Boolean> interfaceC16567l) {
        super((byte) 0);
        abstractC8399bx.getClass();
        str.getClass();
        interfaceC16567l.getClass();
        this.f40821c = abstractC8399bx;
        this.f40819a = str;
        this.f40820b = interfaceC16567l;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8398bw
    /* JADX INFO: renamed from: a */
    public AbstractC8399bx mo44397a() {
        return this.f40821c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8389bn)) {
            return false;
        }
        C8389bn c8389bn = (C8389bn) obj;
        return C15526s.m79938b(mo44397a(), c8389bn.mo44397a()) && C15526s.m79938b(this.f40819a, c8389bn.f40819a) && C15526s.m79938b(this.f40820b, c8389bn.f40820b);
    }

    public int hashCode() {
        AbstractC8399bx abstractC8399bxMo44397a = mo44397a();
        int iHashCode = (abstractC8399bxMo44397a != null ? abstractC8399bxMo44397a.hashCode() : 0) * 31;
        String str = this.f40819a;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        InterfaceC16567l<InterfaceC8368au, Boolean> interfaceC16567l = this.f40820b;
        return iHashCode2 + (interfaceC16567l != null ? interfaceC16567l.hashCode() : 0);
    }

    public String toString() {
        return "library leak: " + mo44397a();
    }
}
