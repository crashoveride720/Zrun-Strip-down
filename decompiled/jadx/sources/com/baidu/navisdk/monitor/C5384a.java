package com.baidu.navisdk.monitor;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Printer;
import java.util.HashSet;

/* JADX INFO: renamed from: com.baidu.navisdk.monitor.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5384a {

    /* JADX INFO: renamed from: a */
    private boolean f26336a = false;

    /* JADX INFO: renamed from: b */
    private final HashSet<c> f26337b = new HashSet<>();

    /* JADX INFO: renamed from: c */
    private final Printer f26338c = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.monitor.a$a */
    public class a implements Printer {

        /* JADX INFO: renamed from: a */
        boolean f26339a = false;

        /* JADX INFO: renamed from: b */
        boolean f26340b = false;

        public a() {
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (!this.f26339a) {
                if (!TextUtils.isEmpty(str)) {
                    this.f26340b = str.charAt(0) == '>' || str.charAt(0) == '<';
                }
                this.f26339a = true;
            }
            if (this.f26340b) {
                C5384a.this.m25851a(!TextUtils.isEmpty(str) && str.charAt(0) == '>');
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.monitor.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C5384a f26342a = new C5384a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.monitor.a$c */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        boolean f26343a = false;

        /* JADX INFO: renamed from: a */
        public void mo25859a() {
            this.f26343a = false;
        }

        /* JADX INFO: renamed from: b */
        public void mo25860b() {
            this.f26343a = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25851a(boolean z10) {
        for (c cVar : this.f26337b) {
            if (z10) {
                if (!cVar.f26343a) {
                    cVar.mo25860b();
                }
            } else if (cVar.f26343a) {
                cVar.mo25859a();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static C5384a m25852d() {
        return b.f26342a;
    }

    /* JADX INFO: renamed from: b */
    public void m25855b() {
        if (!m25854a() || this.f26336a) {
            return;
        }
        this.f26336a = true;
        Looper.getMainLooper().setMessageLogging(this.f26338c);
    }

    /* JADX INFO: renamed from: c */
    public void m25857c() {
        if (m25854a() && this.f26336a) {
            this.f26336a = false;
            Looper.getMainLooper().setMessageLogging(null);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25856b(c cVar) {
        if (cVar == null) {
            return;
        }
        this.f26337b.remove(cVar);
        if (this.f26337b.isEmpty()) {
            m25857c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25853a(c cVar) {
        if (cVar == null) {
            return;
        }
        if (this.f26337b.isEmpty()) {
            m25855b();
        }
        this.f26337b.add(cVar);
    }

    /* JADX INFO: renamed from: a */
    public boolean m25854a() {
        return true;
    }
}
