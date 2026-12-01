package com.google.android.gms.internal.ads;

import android.content.Context;
import com.baidu.p055ar.C3007c0;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.k3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9139k3 implements kc0 {

    /* JADX INFO: renamed from: a */
    public final la0 f51103a = new C9102j3(false);

    public C9139k3(boolean z10) {
    }

    @Override // com.google.android.gms.internal.ads.kc0
    /* JADX INFO: renamed from: a */
    public final ce0 mo51597a(Context context, y15 y15Var, vk5 vk5Var, dd0 dd0Var, Executor executor, long j10, boolean z10) {
        try {
            ((kc0) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(la0.class).newInstance(this.f51103a)).mo51597a(context, y15Var, vk5Var, dd0Var, executor, 0L, false);
            return null;
        } catch (Exception e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }
}
