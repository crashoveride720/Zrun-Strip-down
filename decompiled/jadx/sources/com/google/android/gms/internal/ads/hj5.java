package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class hj5 implements fm5 {

    /* JADX INFO: renamed from: p */
    public static final m94 f49316p = m94.m52740w("file", "content", "data", "android.resource", "rawresource", "asset");

    /* JADX INFO: renamed from: a */
    public final C9615wu f49317a;

    /* JADX INFO: renamed from: b */
    public final C9539ut f49318b;

    /* JADX INFO: renamed from: c */
    public final C8951f1 f49319c;

    /* JADX INFO: renamed from: d */
    public final long f49320d;

    /* JADX INFO: renamed from: e */
    public final long f49321e;

    /* JADX INFO: renamed from: f */
    public final long f49322f;

    /* JADX INFO: renamed from: g */
    public final long f49323g;

    /* JADX INFO: renamed from: h */
    public final long f49324h;

    /* JADX INFO: renamed from: i */
    public final long f49325i;

    /* JADX INFO: renamed from: j */
    public final long f49326j;

    /* JADX INFO: renamed from: k */
    public final long f49327k;

    /* JADX INFO: renamed from: l */
    public final long f49328l;

    /* JADX INFO: renamed from: m */
    public final p94 f49329m;

    /* JADX INFO: renamed from: n */
    public final ConcurrentHashMap f49330n;

    /* JADX INFO: renamed from: o */
    public long f49331o;

    public hj5() {
        C8951f1 c8951f1 = new C8951f1(true, 65536, 0);
        p94 p94VarM54186a = p94.m54186a();
        this.f49317a = new C9615wu();
        this.f49318b = new C9539ut();
        this.f49319c = c8951f1;
        this.f49320d = m93.m52699T(50000L);
        this.f49321e = m93.m52699T(1000L);
        this.f49322f = m93.m52699T(50000L);
        this.f49323g = m93.m52699T(50000L);
        this.f49324h = m93.m52699T(1000L);
        this.f49325i = m93.m52699T(1000L);
        this.f49326j = m93.m52699T(2000L);
        this.f49327k = m93.m52699T(1000L);
        this.f49328l = m93.m52699T(0L);
        this.f49330n = new ConcurrentHashMap();
        this.f49329m = p94.m54188c(p94VarM54186a);
        this.f49331o = -1L;
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m50367s(boolean z10) {
        return z10;
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: a */
    public final void mo49377a(oq5 oq5Var) {
        long id2 = Thread.currentThread().getId();
        long j10 = this.f49331o;
        g64.m49638i(j10 == -1 || j10 == id2, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.f49331o = id2;
        ConcurrentHashMap concurrentHashMap = this.f49330n;
        gj5 gj5Var = (gj5) concurrentHashMap.get(oq5Var);
        if (gj5Var == null) {
            concurrentHashMap.put(oq5Var, new gj5());
        } else {
            gj5Var.f48386a++;
        }
        gj5 gj5Var2 = (gj5) concurrentHashMap.get(oq5Var);
        gj5Var2.getClass();
        int iM50370m = m50370m(oq5Var);
        if (iM50370m == -1) {
            iM50370m = 13107200;
        }
        gj5Var2.f48388c = iM50370m;
        gj5Var2.f48387b = false;
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: b */
    public final long mo49378b(oq5 oq5Var) {
        return this.f49328l;
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: c */
    public final InterfaceC9659y0 mo49379c(oq5 oq5Var) {
        return new fj5(this, oq5Var);
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: d */
    public final void mo49380d(em5 em5Var, n06 n06Var, InterfaceC9248n0[] interfaceC9248n0Arr) {
        ConcurrentHashMap concurrentHashMap = this.f49330n;
        oq5 oq5Var = em5Var.f47027a;
        int iM50370m = m50370m(oq5Var);
        gj5 gj5Var = (gj5) concurrentHashMap.get(oq5Var);
        gj5Var.getClass();
        if (iM50370m == -1) {
            boolean zM50373p = m50373p(em5Var);
            int length = interfaceC9248n0Arr.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = 13107200;
                if (i10 < length) {
                    InterfaceC9248n0 interfaceC9248n0 = interfaceC9248n0Arr[i10];
                    if (interfaceC9248n0 != null) {
                        switch (interfaceC9248n0.mo50510k().f60525c) {
                            case -1:
                            case 1:
                                break;
                            case 0:
                                i12 = 144310272;
                                break;
                            case 2:
                                i12 = !zM50373p ? 131072000 : 19660800;
                                break;
                            case 3:
                            case 5:
                            default:
                                i12 = 131072;
                                break;
                            case 4:
                                i12 = 26214400;
                                break;
                        }
                        i11 += i12;
                    }
                    i10++;
                } else {
                    String str = m93.f52494a;
                    iM50370m = Math.max(13107200, Math.min(i11, 210239488));
                }
            }
        }
        gj5Var.f48388c = iM50370m;
        m50372o();
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: e */
    public final boolean mo49381e(oq5 oq5Var) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: f */
    public final void mo49382f(oq5 oq5Var) {
        m50371n(oq5Var);
        if (this.f49330n.isEmpty()) {
            this.f49331o = -1L;
        }
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: g */
    public final boolean mo49383g(oq5 oq5Var, AbstractC9653xv abstractC9653xv, iy5 iy5Var, long j10) {
        Iterator it = this.f49330n.values().iterator();
        while (it.hasNext()) {
            if (((gj5) it.next()).f48387b) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: h */
    public final void mo49384h(oq5 oq5Var) {
        m50371n(oq5Var);
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: i */
    public final boolean mo49385i(em5 em5Var) {
        long jMin;
        boolean z10;
        boolean z11 = em5Var.f47033g;
        long j10 = em5Var.f47031e;
        float f10 = em5Var.f47032f;
        boolean zM50373p = m50373p(em5Var);
        long jM52705Z = m93.m52705Z(j10, f10);
        if (z11) {
            if (zM50373p) {
                jMin = this.f49327k;
                z10 = true;
            } else {
                jMin = this.f49326j;
                z10 = false;
            }
        } else if (zM50373p) {
            jMin = this.f49325i;
            z10 = true;
        } else {
            jMin = this.f49324h;
            z10 = false;
        }
        long j11 = em5Var.f47034h;
        if (j11 != -9223372036854775807L) {
            jMin = Math.min(j11 / 2, jMin);
        }
        if (jMin <= 0 || jM52705Z >= jMin) {
            return true;
        }
        if (!m50367s(z10)) {
            oq5 oq5Var = em5Var.f47027a;
            if (m50374q(oq5Var) >= m50375r(oq5Var)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.fm5
    /* JADX INFO: renamed from: j */
    public final boolean mo49386j(em5 em5Var) {
        ConcurrentHashMap concurrentHashMap = this.f49330n;
        oq5 oq5Var = em5Var.f47027a;
        gj5 gj5Var = (gj5) concurrentHashMap.get(oq5Var);
        gj5Var.getClass();
        int iM50374q = m50374q(oq5Var);
        int iM50375r = m50375r(oq5Var);
        boolean z10 = false;
        if (oq5Var.equals(oq5.f54019c)) {
            return iM50374q < iM50375r;
        }
        boolean zM50373p = m50373p(em5Var);
        long jMin = zM50373p ? this.f49321e : this.f49320d;
        long j10 = zM50373p ? this.f49323g : this.f49322f;
        float f10 = em5Var.f47032f;
        if (f10 > 1.0f) {
            jMin = Math.min(m93.m52704Y(jMin, f10), j10);
        }
        long j11 = em5Var.f47031e;
        if (j11 < Math.max(jMin, 500000L)) {
            boolean zM50367s = m50367s(zM50373p);
            Runtime runtime = Runtime.getRuntime();
            long jMaxMemory = runtime.maxMemory();
            boolean z11 = runtime.totalMemory() < jMaxMemory || runtime.freeMemory() + ((long) this.f49319c.m49014f()) >= jMaxMemory / 25;
            if (!zM50367s ? iM50374q < iM50375r : !(!z11 && iM50374q >= iM50375r)) {
                z10 = true;
            }
            gj5Var.f48387b = z10;
            if (!z10 && zM50367s && !z11) {
                t82.m56034b("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
            }
            if (!gj5Var.f48387b && j11 < 500000) {
                t82.m56035c("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j11 >= j10 || iM50374q >= iM50375r) {
            gj5Var.f48387b = false;
        }
        return gj5Var.f48387b;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C8951f1 m50368k() {
        return this.f49319c;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ConcurrentHashMap m50369l() {
        return this.f49330n;
    }

    /* JADX INFO: renamed from: m */
    public final int m50370m(oq5 oq5Var) {
        Integer num = (Integer) this.f49329m.get(oq5Var.f54020a);
        if (num == null || num.intValue() == -1) {
            return -1;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: n */
    public final void m50371n(oq5 oq5Var) {
        ConcurrentHashMap concurrentHashMap = this.f49330n;
        gj5 gj5Var = (gj5) concurrentHashMap.get(oq5Var);
        if (gj5Var != null) {
            int i10 = gj5Var.f48386a - 1;
            gj5Var.f48386a = i10;
            if (i10 == 0) {
                concurrentHashMap.remove(oq5Var);
                m50372o();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m50372o() {
        ConcurrentHashMap concurrentHashMap = this.f49330n;
        boolean zIsEmpty = concurrentHashMap.isEmpty();
        C8951f1 c8951f1 = this.f49319c;
        if (zIsEmpty) {
            c8951f1.m49011c();
            return;
        }
        Iterator it = concurrentHashMap.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += ((gj5) it.next()).f48388c;
        }
        c8951f1.m49012d(i10);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m50373p(em5 em5Var) {
        AbstractC9653xv abstractC9653xv = em5Var.f47028b;
        C9216m5 c9216m5 = abstractC9653xv.mo47403b(abstractC9653xv.mo57868o(em5Var.f47029c.f50140a, this.f49318b).f58076c, this.f49317a, 0L).f59355c.f54286b;
        if (c9216m5 == null) {
            return false;
        }
        String scheme = c9216m5.f52437a.getScheme();
        return TextUtils.isEmpty(scheme) || f49316p.contains(scheme);
    }

    /* JADX INFO: renamed from: q */
    public final int m50374q(oq5 oq5Var) {
        gj5 gj5Var = (gj5) this.f49330n.get(oq5Var);
        gj5Var.getClass();
        return gj5Var.m49749c() * 65536;
    }

    /* JADX INFO: renamed from: r */
    public final int m50375r(oq5 oq5Var) {
        gj5 gj5Var = (gj5) this.f49330n.get(oq5Var);
        gj5Var.getClass();
        return gj5Var.f48388c;
    }
}
