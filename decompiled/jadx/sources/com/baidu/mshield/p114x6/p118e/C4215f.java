package com.baidu.mshield.p114x6.p118e;

import android.content.Context;
import com.baidu.mshield.p088b.p089a.C4129d;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.mshield.p114x6.p119f.HandlerThreadC4220c;

/* JADX INFO: renamed from: com.baidu.mshield.x6.e.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4215f {

    /* JADX INFO: renamed from: a */
    public static volatile C4215f f20889a;

    /* JADX INFO: renamed from: b */
    public final Context f20890b;

    /* JADX INFO: renamed from: c */
    public final Runnable f20891c = new a();

    /* JADX INFO: renamed from: com.baidu.mshield.x6.e.f$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C4215f c4215f = C4215f.this;
                c4215f.m18591a(c4215f.f20890b);
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        }
    }

    public C4215f(Context context) {
        this.f20890b = context;
    }

    /* JADX INFO: renamed from: b */
    public static C4215f m18589b(Context context) {
        if (f20889a == null) {
            synchronized (C4215f.class) {
                try {
                    if (f20889a == null) {
                        f20889a = new C4215f(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f20889a;
    }

    /* JADX INFO: renamed from: a */
    public final void m18591a(Context context) {
        try {
            if (C4129d.m17946b(context)) {
                C4134a.m17965a(" doDelayWork ");
                C4204b c4204b = new C4204b(context);
                if (!C4223f.m18644c().equals(c4204b.m18466c())) {
                    C4217h.m18597a(context).m18601a(1, true);
                }
                if (c4204b.m18507n() || C4217h.f20895b) {
                    return;
                }
                C4217h.m18597a(context).m18599a(4);
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m18590a(long j10) {
        try {
            C4134a.m17965a("startCheckDelayTime=" + j10);
            HandlerThreadC4220c.m18620b().postDelayed(this.f20891c, j10);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }
}
