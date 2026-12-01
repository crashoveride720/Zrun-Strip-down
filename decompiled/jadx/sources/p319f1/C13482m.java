package p319f1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import p294e1.C13246f;

/* JADX INFO: renamed from: f1.m */
/* JADX INFO: loaded from: classes.dex */
public class C13482m {

    /* JADX INFO: renamed from: h */
    public static int f75490h;

    /* JADX INFO: renamed from: c */
    public AbstractC13485p f75493c;

    /* JADX INFO: renamed from: d */
    public AbstractC13485p f75494d;

    /* JADX INFO: renamed from: f */
    public int f75496f;

    /* JADX INFO: renamed from: g */
    public int f75497g;

    /* JADX INFO: renamed from: a */
    public int f75491a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f75492b = false;

    /* JADX INFO: renamed from: e */
    public ArrayList<AbstractC13485p> f75495e = new ArrayList<>();

    public C13482m(AbstractC13485p abstractC13485p, int i10) {
        this.f75493c = null;
        this.f75494d = null;
        int i11 = f75490h;
        this.f75496f = i11;
        f75490h = i11 + 1;
        this.f75493c = abstractC13485p;
        this.f75494d = abstractC13485p;
        this.f75497g = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m72154a(AbstractC13485p abstractC13485p) {
        this.f75495e.add(abstractC13485p);
        this.f75494d = abstractC13485p;
    }

    /* JADX INFO: renamed from: b */
    public long m72155b(C13246f c13246f, int i10) {
        long jMo72114j;
        int i11;
        AbstractC13485p abstractC13485p = this.f75493c;
        if (abstractC13485p instanceof C13472c) {
            if (((C13472c) abstractC13485p).f75520f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(abstractC13485p instanceof C13481l)) {
                return 0L;
            }
        } else if (!(abstractC13485p instanceof C13483n)) {
            return 0L;
        }
        C13475f c13475f = (i10 == 0 ? c13246f.f74505e : c13246f.f74507f).f75522h;
        C13475f c13475f2 = (i10 == 0 ? c13246f.f74505e : c13246f.f74507f).f75523i;
        boolean zContains = abstractC13485p.f75522h.f75474l.contains(c13475f);
        boolean zContains2 = this.f75493c.f75523i.f75474l.contains(c13475f2);
        long jMo72114j2 = this.f75493c.mo72114j();
        if (zContains && zContains2) {
            long jM72157d = m72157d(this.f75493c.f75522h, 0L);
            long jM72156c = m72156c(this.f75493c.f75523i, 0L);
            long j10 = jM72157d - jMo72114j2;
            AbstractC13485p abstractC13485p2 = this.f75493c;
            int i12 = abstractC13485p2.f75523i.f75468f;
            if (j10 >= (-i12)) {
                j10 += (long) i12;
            }
            int i13 = abstractC13485p2.f75522h.f75468f;
            long j11 = ((-jM72156c) - jMo72114j2) - ((long) i13);
            if (j11 >= i13) {
                j11 -= (long) i13;
            }
            float fM71166s = abstractC13485p2.f75516b.m71166s(i10);
            float f10 = fM71166s > LlmConfig.TEMPERATURE_MIN ? (long) ((j11 / fM71166s) + (j10 / (1.0f - fM71166s))) : 0L;
            long j12 = ((long) ((f10 * fM71166s) + 0.5f)) + jMo72114j2 + ((long) ((f10 * (1.0f - fM71166s)) + 0.5f));
            AbstractC13485p abstractC13485p3 = this.f75493c;
            jMo72114j = ((long) abstractC13485p3.f75522h.f75468f) + j12;
            i11 = abstractC13485p3.f75523i.f75468f;
        } else {
            if (zContains) {
                C13475f c13475f3 = this.f75493c.f75522h;
                return Math.max(m72157d(c13475f3, c13475f3.f75468f), ((long) this.f75493c.f75522h.f75468f) + jMo72114j2);
            }
            AbstractC13485p abstractC13485p4 = this.f75493c;
            if (zContains2) {
                C13475f c13475f4 = abstractC13485p4.f75523i;
                return Math.max(-m72156c(c13475f4, c13475f4.f75468f), ((long) (-this.f75493c.f75523i.f75468f)) + jMo72114j2);
            }
            jMo72114j = ((long) abstractC13485p4.f75522h.f75468f) + abstractC13485p4.mo72114j();
            i11 = this.f75493c.f75523i.f75468f;
        }
        return jMo72114j - ((long) i11);
    }

    /* JADX INFO: renamed from: c */
    public final long m72156c(C13475f c13475f, long j10) {
        AbstractC13485p abstractC13485p = c13475f.f75466d;
        if (abstractC13485p instanceof C13480k) {
            return j10;
        }
        int size = c13475f.f75473k.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC13473d interfaceC13473d = c13475f.f75473k.get(i10);
            if (interfaceC13473d instanceof C13475f) {
                C13475f c13475f2 = (C13475f) interfaceC13473d;
                if (c13475f2.f75466d != abstractC13485p) {
                    jMin = Math.min(jMin, m72156c(c13475f2, ((long) c13475f2.f75468f) + j10));
                }
            }
        }
        if (c13475f != abstractC13485p.f75523i) {
            return jMin;
        }
        long jMo72114j = j10 - abstractC13485p.mo72114j();
        return Math.min(Math.min(jMin, m72156c(abstractC13485p.f75522h, jMo72114j)), jMo72114j - ((long) abstractC13485p.f75522h.f75468f));
    }

    /* JADX INFO: renamed from: d */
    public final long m72157d(C13475f c13475f, long j10) {
        AbstractC13485p abstractC13485p = c13475f.f75466d;
        if (abstractC13485p instanceof C13480k) {
            return j10;
        }
        int size = c13475f.f75473k.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC13473d interfaceC13473d = c13475f.f75473k.get(i10);
            if (interfaceC13473d instanceof C13475f) {
                C13475f c13475f2 = (C13475f) interfaceC13473d;
                if (c13475f2.f75466d != abstractC13485p) {
                    jMax = Math.max(jMax, m72157d(c13475f2, ((long) c13475f2.f75468f) + j10));
                }
            }
        }
        if (c13475f != abstractC13485p.f75522h) {
            return jMax;
        }
        long jMo72114j = j10 + abstractC13485p.mo72114j();
        return Math.max(Math.max(jMax, m72157d(abstractC13485p.f75523i, jMo72114j)), jMo72114j - ((long) abstractC13485p.f75523i.f75468f));
    }
}
