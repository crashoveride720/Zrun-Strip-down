package com.google.android.material.carousel;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p333ff.C13670a;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.material.carousel.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C10327b {

    /* JADX INFO: renamed from: a */
    public final float f62610a;

    /* JADX INFO: renamed from: b */
    public final List<c> f62611b;

    /* JADX INFO: renamed from: c */
    public final int f62612c;

    /* JADX INFO: renamed from: d */
    public final int f62613d;

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final float f62614a;

        /* JADX INFO: renamed from: b */
        public final float f62615b;

        /* JADX INFO: renamed from: d */
        public c f62617d;

        /* JADX INFO: renamed from: e */
        public c f62618e;

        /* JADX INFO: renamed from: c */
        public final List<c> f62616c = new ArrayList();

        /* JADX INFO: renamed from: f */
        public int f62619f = -1;

        /* JADX INFO: renamed from: g */
        public int f62620g = -1;

        /* JADX INFO: renamed from: h */
        public float f62621h = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: i */
        public int f62622i = -1;

        public b(float f10, float f11) {
            this.f62614a = f10;
            this.f62615b = f11;
        }

        /* JADX INFO: renamed from: j */
        public static float m60067j(float f10, float f11, int i10, int i11) {
            return (f10 - (i10 * f11)) + (i11 * f11);
        }

        /* JADX INFO: renamed from: a */
        public b m60068a(float f10, float f11, float f12) {
            return m60071d(f10, f11, f12, false, true);
        }

        /* JADX INFO: renamed from: b */
        public b m60069b(float f10, float f11, float f12) {
            return m60070c(f10, f11, f12, false);
        }

        /* JADX INFO: renamed from: c */
        public b m60070c(float f10, float f11, float f12, boolean z10) {
            return m60071d(f10, f11, f12, z10, false);
        }

        /* JADX INFO: renamed from: d */
        public b m60071d(float f10, float f11, float f12, boolean z10, boolean z11) {
            float fAbs;
            float f13 = f12 / 2.0f;
            float f14 = f10 - f13;
            float f15 = f13 + f10;
            float f16 = this.f62615b;
            if (f15 > f16) {
                fAbs = Math.abs(f15 - Math.max(f15 - f12, f16));
            } else {
                fAbs = LlmConfig.TEMPERATURE_MIN;
                if (f14 < LlmConfig.TEMPERATURE_MIN) {
                    fAbs = Math.abs(f14 - Math.min(f14 + f12, LlmConfig.TEMPERATURE_MIN));
                }
            }
            return m60072e(f10, f11, f12, z10, z11, fAbs);
        }

        /* JADX INFO: renamed from: e */
        public b m60072e(float f10, float f11, float f12, boolean z10, boolean z11, float f13) {
            return m60073f(f10, f11, f12, z10, z11, f13, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        }

        /* JADX INFO: renamed from: f */
        public b m60073f(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, float f15) {
            if (f12 <= LlmConfig.TEMPERATURE_MIN) {
                return this;
            }
            if (z11) {
                if (z10) {
                    C16412h0.m82600a("Anchor keylines cannot be focal.");
                    return null;
                }
                int i10 = this.f62622i;
                if (i10 != -1 && i10 != 0) {
                    C16412h0.m82600a("Anchor keylines must be either the first or last keyline.");
                    return null;
                }
                this.f62622i = this.f62616c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f10, f11, f12, z11, f13, f14, f15);
            c cVar2 = this.f62617d;
            if (z10) {
                if (cVar2 == null) {
                    this.f62617d = cVar;
                    this.f62619f = this.f62616c.size();
                }
                if (this.f62620g != -1 && this.f62616c.size() - this.f62620g > 1) {
                    C16412h0.m82600a("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                    return null;
                }
                if (f12 != this.f62617d.f62626d) {
                    C16412h0.m82600a("Keylines that are marked as focal must all have the same masked item size.");
                    return null;
                }
                this.f62618e = cVar;
                this.f62620g = this.f62616c.size();
            } else {
                if (cVar2 == null && cVar.f62626d < this.f62621h) {
                    C16412h0.m82600a("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                    return null;
                }
                if (this.f62618e != null && cVar.f62626d > this.f62621h) {
                    C16412h0.m82600a("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                    return null;
                }
            }
            this.f62621h = cVar.f62626d;
            this.f62616c.add(cVar);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m60074g(float f10, float f11, float f12, int i10) {
            return m60075h(f10, f11, f12, i10, false);
        }

        /* JADX INFO: renamed from: h */
        public b m60075h(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > LlmConfig.TEMPERATURE_MIN) {
                for (int i11 = 0; i11 < i10; i11++) {
                    m60070c((i11 * f12) + f10, f11, f12, z10);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: i */
        public C10327b m60076i() {
            if (this.f62617d == null) {
                C18248r0.m88772a("There must be a keyline marked as focal.");
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f62616c.size(); i10++) {
                c cVar = this.f62616c.get(i10);
                arrayList.add(new c(m60067j(this.f62617d.f62624b, this.f62614a, this.f62619f, i10), cVar.f62624b, cVar.f62625c, cVar.f62626d, cVar.f62627e, cVar.f62628f, cVar.f62629g, cVar.f62630h));
            }
            return new C10327b(this.f62614a, arrayList, this.f62619f, this.f62620g);
        }
    }

    public C10327b(float f10, List<c> list, int i10, int i11) {
        this.f62610a = f10;
        this.f62611b = Collections.unmodifiableList(list);
        this.f62612c = i10;
        this.f62613d = i11;
    }

    /* JADX INFO: renamed from: m */
    public static C10327b m60053m(C10327b c10327b, C10327b c10327b2, float f10) {
        if (c10327b.m60060f() != c10327b2.m60060f()) {
            C16412h0.m82600a("Keylines being linearly interpolated must have the same item size.");
            return null;
        }
        List<c> listM60061g = c10327b.m60061g();
        List<c> listM60061g2 = c10327b2.m60061g();
        if (listM60061g.size() != listM60061g2.size()) {
            C16412h0.m82600a("Keylines being linearly interpolated must have the same number of keylines.");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < c10327b.m60061g().size(); i10++) {
            arrayList.add(c.m60077a(listM60061g.get(i10), listM60061g2.get(i10), f10));
        }
        return new C10327b(c10327b.m60060f(), arrayList, C13670a.m72988c(c10327b.m60056b(), c10327b2.m60056b(), f10), C13670a.m72988c(c10327b.m60063i(), c10327b2.m60063i(), f10));
    }

    /* JADX INFO: renamed from: n */
    public static C10327b m60054n(C10327b c10327b, float f10) {
        b bVar = new b(c10327b.m60060f(), f10);
        float f11 = (f10 - c10327b.m60064j().f62624b) - (c10327b.m60064j().f62626d / 2.0f);
        int size = c10327b.m60061g().size() - 1;
        while (size >= 0) {
            c cVar = c10327b.m60061g().get(size);
            bVar.m60071d((cVar.f62626d / 2.0f) + f11, cVar.f62625c, cVar.f62626d, size >= c10327b.m60056b() && size <= c10327b.m60063i(), cVar.f62627e);
            f11 += cVar.f62626d;
            size--;
        }
        return bVar.m60076i();
    }

    /* JADX INFO: renamed from: a */
    public c m60055a() {
        return this.f62611b.get(this.f62612c);
    }

    /* JADX INFO: renamed from: b */
    public int m60056b() {
        return this.f62612c;
    }

    /* JADX INFO: renamed from: c */
    public c m60057c() {
        return this.f62611b.get(0);
    }

    /* JADX INFO: renamed from: d */
    public c m60058d() {
        for (int i10 = 0; i10 < this.f62611b.size(); i10++) {
            c cVar = this.f62611b.get(i10);
            if (!cVar.f62627e) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public List<c> m60059e() {
        return this.f62611b.subList(this.f62612c, this.f62613d + 1);
    }

    /* JADX INFO: renamed from: f */
    public float m60060f() {
        return this.f62610a;
    }

    /* JADX INFO: renamed from: g */
    public List<c> m60061g() {
        return this.f62611b;
    }

    /* JADX INFO: renamed from: h */
    public c m60062h() {
        return this.f62611b.get(this.f62613d);
    }

    /* JADX INFO: renamed from: i */
    public int m60063i() {
        return this.f62613d;
    }

    /* JADX INFO: renamed from: j */
    public c m60064j() {
        List<c> list = this.f62611b;
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: k */
    public c m60065k() {
        for (int size = this.f62611b.size() - 1; size >= 0; size--) {
            c cVar = this.f62611b.get(size);
            if (!cVar.f62627e) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public int m60066l() {
        Iterator<c> it = this.f62611b.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().f62627e) {
                i10++;
            }
        }
        return this.f62611b.size() - i10;
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final float f62623a;

        /* JADX INFO: renamed from: b */
        public final float f62624b;

        /* JADX INFO: renamed from: c */
        public final float f62625c;

        /* JADX INFO: renamed from: d */
        public final float f62626d;

        /* JADX INFO: renamed from: e */
        public final boolean f62627e;

        /* JADX INFO: renamed from: f */
        public final float f62628f;

        /* JADX INFO: renamed from: g */
        public final float f62629g;

        /* JADX INFO: renamed from: h */
        public final float f62630h;

        public c(float f10, float f11, float f12, float f13, boolean z10, float f14, float f15, float f16) {
            this.f62623a = f10;
            this.f62624b = f11;
            this.f62625c = f12;
            this.f62626d = f13;
            this.f62627e = z10;
            this.f62628f = f14;
            this.f62629g = f15;
            this.f62630h = f16;
        }

        /* JADX INFO: renamed from: a */
        public static c m60077a(c cVar, c cVar2, float f10) {
            return new c(C13670a.m72986a(cVar.f62623a, cVar2.f62623a, f10), C13670a.m72986a(cVar.f62624b, cVar2.f62624b, f10), C13670a.m72986a(cVar.f62625c, cVar2.f62625c, f10), C13670a.m72986a(cVar.f62626d, cVar2.f62626d, f10));
        }

        public c(float f10, float f11, float f12, float f13) {
            this(f10, f11, f12, f13, false, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        }
    }
}
