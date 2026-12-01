package com.baidu.navisdk.module.routeresultbase.view.support.module.msg;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.nplatform.comapi.MapItem;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p490n6.C16412h0;
import p687vo.C19606c0;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5313a {

    /* JADX INFO: renamed from: a */
    private Context f25975a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f25976b;

    /* JADX INFO: renamed from: c */
    private View f25977c;

    /* JADX INFO: renamed from: d */
    private String f25978d;

    /* JADX INFO: renamed from: g */
    private int f25981g;

    /* JADX INFO: renamed from: e */
    private long f25979e = -1;

    /* JADX INFO: renamed from: f */
    private int f25980f = -1;

    /* JADX INFO: renamed from: h */
    private boolean f25982h = true;

    /* JADX INFO: renamed from: i */
    private boolean f25983i = true;

    static {
        new b(null);
    }

    /* JADX INFO: renamed from: c */
    public final String m25363c() {
        String str = this.f25978d;
        if (str != null) {
            return str;
        }
        C15526s.m79949m(MapItem.KEY_CLICK_TAG);
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m25364d() {
        ViewGroup viewGroup = this.f25976b;
        if (viewGroup == null) {
            return false;
        }
        viewGroup.removeAllViews();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m25365e() {
        return this.f25982h;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C5313a)) {
            return false;
        }
        String strM25363c = ((C5313a) obj).m25363c();
        if (TextUtils.isEmpty(strM25363c)) {
            return false;
        }
        String str = this.f25978d;
        if (str == null) {
            C15526s.m79949m(MapItem.KEY_CLICK_TAG);
            str = null;
        }
        if (C19606c0.m93815H(strM25363c, str, true)) {
            return true;
        }
        return super.equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m25366f() {
        ViewGroup viewGroup = this.f25976b;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            if (this.f25977c != null) {
                ViewGroup viewGroup2 = this.f25976b;
                viewGroup2.getClass();
                viewGroup2.addView(this.f25977c);
                View view = this.f25977c;
                view.getClass();
                view.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m25367g() {
        return this.f25980f >= 0 && SystemClock.elapsedRealtime() - this.f25979e > ((long) this.f25980f);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.a$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m25362b() {
        return this.f25981g;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.msg.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private C5313a f25984a;

        public a(String str) {
            C5313a c5313a = new C5313a();
            this.f25984a = c5313a;
            c5313a.f25978d = str;
        }

        /* JADX INFO: renamed from: a */
        public final a m25370a(ViewGroup viewGroup) {
            if (viewGroup == null) {
                C16412h0.m82600a("container is null");
                return null;
            }
            if (this.f25984a.f25975a == null) {
                this.f25984a.f25975a = viewGroup.getContext();
            }
            this.f25984a.f25976b = viewGroup;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m25373b(boolean z10) {
            this.f25984a.f25982h = z10;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C5313a m25374b() {
            return this.f25984a;
        }

        /* JADX INFO: renamed from: a */
        public final a m25371a(boolean z10) {
            this.f25984a.f25983i = z10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m25369a(View view) {
            if (view != null) {
                this.f25984a.f25977c = view;
                return this;
            }
            C16412h0.m82600a("please set a valid view");
            return null;
        }

        /* JADX INFO: renamed from: a */
        public final a m25368a(int i10) {
            this.f25984a.f25981g = i10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C5313a m25372a() {
            this.f25984a.f25979e = SystemClock.elapsedRealtime();
            return this.f25984a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m25361a() {
        return this.f25983i;
    }
}
