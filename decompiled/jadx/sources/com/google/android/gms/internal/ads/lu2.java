package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.os.Bundle;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import se.C18476o;

/* JADX INFO: loaded from: classes4.dex */
public final class lu2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f52222a;

    public lu2(tf4 tf4Var) {
        this.f52222a = tf4Var;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f52222a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.ku2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                Bundle bundle = new Bundle();
                Runtime runtime = Runtime.getRuntime();
                bundle.putLong("runtime_free", runtime.freeMemory());
                bundle.putLong("runtime_max", runtime.maxMemory());
                bundle.putLong("runtime_total", runtime.totalMemory());
                bundle.putInt("web_view_count", C19070s.m92446l().m57516q());
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44168ug)).booleanValue()) {
                    ActivityManager.MemoryInfo memoryInfoM57497B = C19070s.m92446l().m57497B();
                    if (memoryInfoM57497B != null) {
                        if (C18476o.m89663h()) {
                            bundle.putLong("a_ad_mem", memoryInfoM57497B.advertisedMem);
                        }
                        bundle.putLong("a_total", memoryInfoM57497B.totalMem);
                        bundle.putLong("a_avai", memoryInfoM57497B.availMem);
                        bundle.putLong("a_threshold", memoryInfoM57497B.threshold);
                        bundle.putBoolean("a_is_low_mem", memoryInfoM57497B.lowMemory);
                    }
                    bundle.putLong("runtime_avai_processors", runtime.availableProcessors());
                }
                return new mu2(bundle);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 24;
    }
}
