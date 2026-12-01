package com.baidu.mshield.p102x0.p109h;

import android.content.Context;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.mshield.p102x0.p104d.p105h.AbstractC4184b;
import com.baidu.mshield.p102x0.p104d.p105h.C4186d;
import com.baidu.mshield.p114x6.EngineImpl;

/* JADX INFO: renamed from: com.baidu.mshield.x0.h.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4191a {

    /* JADX INFO: renamed from: a */
    public static volatile long f20818a;

    /* JADX INFO: renamed from: com.baidu.mshield.x0.h.a$a */
    public class a extends AbstractC4184b {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f20819b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f20820c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Context f20821d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f20822e;

        public a(C4191a c4191a, int i10, long j10, Context context, int i11) {
            this.f20819b = i10;
            this.f20820c = j10;
            this.f20821d = context;
            this.f20822e = i11;
        }

        @Override // com.baidu.mshield.p102x0.p104d.p105h.AbstractC4184b
        /* JADX INFO: renamed from: a */
        public void mo18238a() {
            try {
                if (this.f20819b != 1) {
                    EngineImpl.getInstance(this.f20821d).uccs(this.f20822e, this.f20819b);
                    return;
                }
                synchronized (C4191a.class) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (C4191a.f20818a == 0 || jCurrentTimeMillis - C4191a.f20818a >= this.f20820c) {
                            long unused = C4191a.f20818a = jCurrentTimeMillis;
                            EngineImpl.getInstance(this.f20821d).uccs(this.f20822e, this.f20819b);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C4179d.m18270a(th3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18346a(Context context, int i10, int i11, long j10) {
        C4186d.m18317b().m18319a(new a(this, i11, j10, context, i10));
    }
}
