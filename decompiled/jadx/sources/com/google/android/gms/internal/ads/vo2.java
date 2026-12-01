package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.RoundedCorner;
import android.view.WindowInsets;
import com.zijun.voicelib.llm.LlmConfig;
import p447l1.C15613h;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class vo2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final ww2 f58669a;

    /* JADX INFO: renamed from: b */
    public final t53 f58670b;

    /* JADX INFO: renamed from: c */
    public final Context f58671c;

    /* JADX INFO: renamed from: d */
    public final wp0 f58672d;

    public vo2(br2 br2Var, t53 t53Var, Context context, wp0 wp0Var) {
        this.f58669a = br2Var;
        this.f58670b = t53Var;
        this.f58671c = context;
        this.f58672d = wp0Var;
    }

    /* JADX INFO: renamed from: b */
    public static final int m57053b(WindowInsets windowInsets, int i10) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(i10);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static final int m57054c(int i10, float f10) {
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            return 0;
        }
        return (int) Math.ceil(i10 / f10);
    }

    /* JADX INFO: renamed from: d */
    public static final C15613h m57055d(C15613h c15613h, float f10) {
        return f10 == LlmConfig.TEMPERATURE_MIN ? C15613h.f83543e : C15613h.m80136b((int) Math.ceil(c15613h.f83544a / f10), (int) Math.ceil(c15613h.f83545b / f10), (int) Math.ceil(c15613h.f83546c / f10), (int) Math.ceil(c15613h.f83547d / f10));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v1 com.google.android.gms.internal.ads.wo2, still in use, count: 4, list:
          (r3v1 com.google.android.gms.internal.ads.wo2) from 0x02d9: MOVE (r19v0 com.google.android.gms.internal.ads.wo2) = (r3v1 com.google.android.gms.internal.ads.wo2)
          (r3v1 com.google.android.gms.internal.ads.wo2) from 0x01a5: MOVE (r19v4 com.google.android.gms.internal.ads.wo2) = (r3v1 com.google.android.gms.internal.ads.wo2)
          (r3v1 com.google.android.gms.internal.ads.wo2) from 0x01ce: MOVE (r19v5 com.google.android.gms.internal.ads.wo2) = (r3v1 com.google.android.gms.internal.ads.wo2)
          (r3v1 com.google.android.gms.internal.ads.wo2) from 0x0180: MOVE (r19v7 com.google.android.gms.internal.ads.wo2) = (r3v1 com.google.android.gms.internal.ads.wo2)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ com.google.android.gms.internal.ads.wo2 m57056a(com.google.android.gms.internal.ads.gx2 r22) {
        /*
            Method dump skipped, instruction units count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.vo2.m57056a(com.google.android.gms.internal.ads.gx2):com.google.android.gms.internal.ads.wo2");
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return jf4.m51328k(this.f58669a.mo46735k(), new x54() { // from class: com.google.android.gms.internal.ads.po2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return this.f54582a.m57056a((gx2) obj);
            }
        }, kq0.f51524h);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 7;
    }
}
