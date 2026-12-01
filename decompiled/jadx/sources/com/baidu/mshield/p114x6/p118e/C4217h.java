package com.baidu.mshield.p114x6.p118e;

import android.content.Context;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.mshield.p114x6.p119f.p120m.AbstractC4230a;
import com.baidu.mshield.p114x6.p119f.p120m.C4232c;

/* JADX INFO: renamed from: com.baidu.mshield.x6.e.h */
/* JADX INFO: loaded from: classes2.dex */
public class C4217h {

    /* JADX INFO: renamed from: a */
    public static C4217h f20894a = null;

    /* JADX INFO: renamed from: b */
    public static volatile boolean f20895b = false;

    /* JADX INFO: renamed from: c */
    public static volatile boolean f20896c = false;

    /* JADX INFO: renamed from: d */
    public static int f20897d;

    /* JADX INFO: renamed from: e */
    public Context f20898e;

    /* JADX INFO: renamed from: com.baidu.mshield.x6.e.h$a */
    public class a extends AbstractC4230a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f20899b;

        public a(int i10) {
            this.f20899b = i10;
        }

        @Override // com.baidu.mshield.p114x6.p119f.p120m.AbstractC4230a
        /* JADX INFO: renamed from: a */
        public void mo18603a() {
            new C4212c(C4217h.this.f20898e, this.f20899b).m18582b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mshield.x6.e.h$b */
    public class b extends AbstractC4230a {
        public b() {
        }

        @Override // com.baidu.mshield.p114x6.p119f.p120m.AbstractC4230a
        /* JADX INFO: renamed from: a */
        public void mo18603a() {
            new C4213d(C4217h.this.f20898e).m18583a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mshield.x6.e.h$c */
    public class c extends AbstractC4230a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f20902b;

        public c(int i10) {
            this.f20902b = i10;
        }

        @Override // com.baidu.mshield.p114x6.p119f.p120m.AbstractC4230a
        /* JADX INFO: renamed from: a */
        public void mo18603a() {
            new C4214e(C4217h.this.f20898e, this.f20902b).m18585a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mshield.x6.e.h$d */
    public class d extends AbstractC4230a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f20904b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f20905c;

        public d(int i10, int i11) {
            this.f20904b = i10;
            this.f20905c = i11;
        }

        @Override // com.baidu.mshield.p114x6.p119f.p120m.AbstractC4230a
        /* JADX INFO: renamed from: a */
        public void mo18603a() {
            new C4214e(C4217h.this.f20898e, this.f20904b, this.f20905c).m18585a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mshield.x6.e.h$e */
    public class e extends AbstractC4230a {
        public e() {
        }

        @Override // com.baidu.mshield.p114x6.p119f.p120m.AbstractC4230a
        /* JADX INFO: renamed from: a */
        public void mo18603a() {
            new C4211b(C4217h.this.f20898e).m18580a();
        }
    }

    public C4217h(Context context) {
        this.f20898e = context;
    }

    /* JADX INFO: renamed from: a */
    public void m18601a(int i10, boolean z10) {
        try {
            if (f20896c) {
                return;
            }
            f20896c = true;
            C4204b c4204b = new C4204b(this.f20898e);
            if (z10 || !C4223f.m18644c().equals(c4204b.m18466c())) {
                C4232c.m18672b().m18674a(new a(i10));
            } else {
                f20896c = false;
            }
        } catch (Throwable th2) {
            f20896c = false;
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18602b() {
        try {
            C4232c.m18672b().m18674a(new b());
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C4217h m18597a(Context context) {
        try {
            if (f20894a == null) {
                f20894a = new C4217h(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f20894a;
    }

    /* JADX INFO: renamed from: a */
    public void m18599a(int i10) {
        try {
            C4232c.m18672b().m18674a(new c(i10));
            m18601a(5, false);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18600a(int i10, int i11) {
        try {
            C4232c.m18672b().m18674a(new d(i10, i11));
            m18601a(5, false);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18598a() {
        try {
            C4232c.m18672b().m18674a(new e());
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }
}
