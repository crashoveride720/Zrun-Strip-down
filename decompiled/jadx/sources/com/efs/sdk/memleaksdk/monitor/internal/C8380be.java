package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.be */
/* JADX INFO: loaded from: classes3.dex */
public final class C8380be extends AbstractC8398bw {

    /* JADX INFO: renamed from: a */
    private final AbstractC8399bx f40764a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8380be(AbstractC8399bx abstractC8399bx) {
        super((byte) 0);
        abstractC8399bx.getClass();
        this.f40764a = abstractC8399bx;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8398bw
    /* JADX INFO: renamed from: a */
    public AbstractC8399bx mo44397a() {
        return this.f40764a;
    }

    public String toString() {
        return "ignored ref: " + mo44397a();
    }
}
