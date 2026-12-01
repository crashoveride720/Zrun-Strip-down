package com.google.android.gms.internal.consent_sdk;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.hi */
/* JADX INFO: loaded from: classes4.dex */
public final class C9897hi extends AbstractC9916ii {
    public C9897hi(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: a */
    public final double mo59100a(Object obj, long j10) {
        return Double.longBitsToDouble(this.f61853a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: b */
    public final float mo59101b(Object obj, long j10) {
        return Float.intBitsToFloat(this.f61853a.getInt(obj, j10));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.google.android.gms.internal.consent_sdk.ji.n(java.lang.Object, long, boolean):void
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:80)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:50)
        Caused by: java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1685)
        	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1660)
        	at jadx.core.dex.instructions.args.SSAVar.removeUse(SSAVar.java:139)
        	at jadx.core.dex.instructions.args.SSAVar.use(SSAVar.java:132)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:514)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:100)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:517)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1415)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1424)
        	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:89)
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:78)
        	... 1 more
        */
    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: c */
    public final void mo59102c(java.lang.Object r2, long r3, boolean r5) {
        /*
            r1 = this;
            boolean r0 = com.google.android.gms.internal.consent_sdk.C9936ji.f61883h
            if (r0 == 0) goto L8
            com.google.android.gms.internal.consent_sdk.C9936ji.m59154n(r2, r3, r5)
            return
        L8:
            com.google.android.gms.internal.consent_sdk.C9936ji.m59155o(r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.consent_sdk.C9897hi.mo59102c(java.lang.Object, long, boolean):void");
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: d */
    public final void mo59103d(Object obj, long j10, byte b10) {
        if (C9936ji.f61883h) {
            C9936ji.m59144d(obj, j10, b10);
        } else {
            C9936ji.m59145e(obj, j10, b10);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: e */
    public final void mo59104e(Object obj, long j10, double d10) {
        this.f61853a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: f */
    public final void mo59105f(Object obj, long j10, float f10) {
        this.f61853a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9916ii
    /* JADX INFO: renamed from: g */
    public final boolean mo59106g(Object obj, long j10) {
        return C9936ji.f61883h ? C9936ji.m59165y(obj, j10) : C9936ji.m59166z(obj, j10);
    }
}
