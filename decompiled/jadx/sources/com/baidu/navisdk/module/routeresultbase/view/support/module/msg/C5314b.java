package com.baidu.navisdk.module.routeresultbase.view.support.module.msg;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.Comparator;
import java.util.PriorityQueue;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5314b {

    /* JADX INFO: renamed from: a */
    private Comparator<C5313a> f25985a = new Comparator() { // from class: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C5314b.m25375a((C5313a) obj, (C5313a) obj2);
        }
    };

    /* JADX INFO: renamed from: b */
    private final PriorityQueue<C5313a> f25986b = new PriorityQueue<>(10, this.f25985a);

    /* JADX INFO: renamed from: c */
    private C5313a f25987c;

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: b */
    private final boolean m25378b(C5313a c5313a) {
        if (m25386a(c5313a.m25363c())) {
            EnumC7268i.F_BASE.m38122e("BNMsgViewManager", "already in queue " + c5313a.m25361a());
            c5313a.m25361a();
        }
        return this.f25986b.add(c5313a);
    }

    /* JADX INFO: renamed from: c */
    private final C5313a m25380c(String str) {
        return new C5313a.a(str).m25374b();
    }

    /* JADX INFO: renamed from: d */
    private final boolean m25381d() {
        C5313a c5313a = this.f25987c;
        if (c5313a == null) {
            return false;
        }
        c5313a.m25364d();
        C5313a c5313a2 = this.f25987c;
        c5313a2.getClass();
        String strM25363c = c5313a2.m25363c();
        this.f25987c = null;
        return m25382d(strM25363c);
    }

    /* JADX INFO: renamed from: e */
    private final boolean m25383e() {
        C5313a c5313aM25377b = m25377b();
        if (c5313aM25377b == null) {
            Log.e("BNMsgViewManager", "the queue is empty");
            return false;
        }
        if (!c5313aM25377b.m25367g()) {
            if (c5313aM25377b == this.f25987c) {
                return false;
            }
            if (c5313aM25377b.m25365e()) {
                m25379c();
            }
            this.f25987c = c5313aM25377b;
            return c5313aM25377b.m25366f();
        }
        EnumC7268i.F_BASE.m38122e("BNMsgViewManager", "showNext timeout " + c5313aM25377b.m25363c());
        m25379c();
        m25383e();
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m25385a(C5313a c5313a) {
        if (!m25378b(c5313a)) {
            return false;
        }
        m25383e();
        return false;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    private final C5313a m25379c() {
        return this.f25986b.poll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final int m25375a(C5313a c5313a, C5313a c5313a2) {
        return c5313a2.m25362b() - c5313a.m25362b();
    }

    /* JADX INFO: renamed from: a */
    public final void m25384a() {
        m25381d();
        this.f25986b.clear();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m25386a(String str) {
        return this.f25986b.contains(m25380c(str));
    }

    /* JADX INFO: renamed from: d */
    private final boolean m25382d(String str) {
        C5313a c5313aM25380c;
        if (this.f25986b.isEmpty() || (c5313aM25380c = m25380c(str)) == null) {
            return false;
        }
        return this.f25986b.remove(c5313aM25380c);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m25387b(String str) {
        C5313a c5313a = this.f25987c;
        if (TextUtils.equals(c5313a != null ? c5313a.m25363c() : null, str)) {
            m25381d();
            m25383e();
            return true;
        }
        m25382d(str);
        m25383e();
        return true;
    }

    /* JADX INFO: renamed from: b */
    private final C5313a m25377b() {
        return this.f25986b.peek();
    }
}
