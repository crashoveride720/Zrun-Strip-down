package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import com.artillery.ctc.uitls.MemoryConstants;
import com.jieli.component.utils.SystemUtil;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4116c {

    /* JADX INFO: renamed from: a */
    private static final ExecutorService f20593a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b */
    private static int f20594b = -1;

    /* JADX INFO: renamed from: c */
    private static int f20595c = -1;

    /* JADX INFO: renamed from: d */
    private int f20596d;

    /* JADX INFO: renamed from: e */
    private int f20597e;

    /* JADX INFO: renamed from: f */
    private Context f20598f;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.c$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f20599a;

        public a(String str) {
            this.f20599a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int unused = C4116c.f20594b = C4116c.this.f20598f.getSharedPreferences("ad_auth", 0).getInt(this.f20599a, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.c$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f20601a;

        public b(String str) {
            this.f20601a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int unused = C4116c.f20595c = C4116c.this.f20598f.getSharedPreferences("ad_auth", 0).getInt(this.f20601a, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.c$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f20603a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f20604b;

        public c(String str, int i10) {
            this.f20603a = str;
            this.f20604b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4116c.this.f20598f.getSharedPreferences("ad_auth", 0).edit().putInt(this.f20603a, this.f20604b).apply();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.c$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f20606a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f20607b;

        public d(String str, int i10) {
            this.f20606a = str;
            this.f20607b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4116c.this.f20598f.getSharedPreferences("ad_auth", 0).edit().putInt(this.f20606a, this.f20607b).apply();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.util.c$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        private static final C4116c f20609a = new C4116c(null);
    }

    public /* synthetic */ C4116c(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    private int m17850a(String str) {
        if (this.f20598f == null) {
            return -101;
        }
        if (f20594b == -1) {
            f20593a.execute(new a(str));
        }
        return f20594b;
    }

    /* JADX INFO: renamed from: b */
    private int m17855b(String str) {
        if (this.f20598f == null) {
            return -101;
        }
        if (f20595c == -1) {
            f20593a.execute(new b(str));
        }
        return f20595c;
    }

    /* JADX INFO: renamed from: c */
    public void m17859c(int i10) {
        if (i10 == -1 && (i10 = m17850a("ad_key")) == -101) {
            return;
        }
        this.f20596d = i10;
        m17853a("ad_key", i10);
    }

    /* JADX INFO: renamed from: d */
    public void m17861d(int i10) {
        if (i10 == -1 && (i10 = m17855b("ad_key_user")) == -101) {
            return;
        }
        this.f20597e = i10;
        m17856b("ad_key_user", i10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m17863e() {
        int i10 = this.f20596d;
        return i10 >= 0 && (i10 & 65536) == 65536;
    }

    /* JADX INFO: renamed from: f */
    public boolean m17864f() {
        int i10 = this.f20596d;
        return i10 >= 0 && (i10 & MemoryConstants.f12967GB) == 1073741824;
    }

    /* JADX INFO: renamed from: g */
    public boolean m17865g() {
        int i10 = this.f20596d;
        return i10 >= 0 && (i10 & 1) == 1;
    }

    /* JADX INFO: renamed from: h */
    public boolean m17866h() {
        int i10 = this.f20597e;
        return i10 >= 0 && (i10 & 268435456) == 268435456;
    }

    /* JADX INFO: renamed from: i */
    public boolean m17867i() {
        int i10 = this.f20596d;
        return i10 >= 0 && (i10 & 1024) == 1024;
    }

    private C4116c() {
    }

    /* JADX INFO: renamed from: c */
    public boolean m17860c() {
        int i10 = this.f20596d;
        return i10 >= 0 && (i10 & 67108864) == 67108864;
    }

    /* JADX INFO: renamed from: d */
    public boolean m17862d() {
        int i10 = this.f20596d;
        return i10 >= 0 && (i10 & 134217728) == 134217728;
    }

    /* JADX INFO: renamed from: a */
    public static C4116c m17852a() {
        return e.f20609a;
    }

    /* JADX INFO: renamed from: b */
    private void m17856b(String str, int i10) {
        if (this.f20598f == null) {
            return;
        }
        f20595c = i10;
        f20593a.execute(new d(str, i10));
    }

    /* JADX INFO: renamed from: a */
    public void m17857a(Context context) {
        this.f20598f = context;
    }

    /* JADX INFO: renamed from: a */
    private void m17853a(String str, int i10) {
        if (this.f20598f == null) {
            return;
        }
        f20594b = i10;
        f20593a.execute(new c(str, i10));
    }

    /* JADX INFO: renamed from: b */
    public boolean m17858b() {
        int i10 = this.f20596d;
        return i10 >= 0 && (i10 & SystemUtil.FLAG_MUTABLE) == 33554432;
    }
}
