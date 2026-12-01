package com.baidu.navisdk.p159ui.routeguide.p163ar;

import android.animation.AnimatorSet;
import android.view.ViewGroup;
import com.baidu.navisdk.framework.interfaces.pronavi.multinavi.InterfaceC4729a;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4721a;
import com.baidu.navisdk.module.p128ar.C4953c;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ar.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6732a implements InterfaceC4729a, InterfaceC5233a {

    /* JADX INFO: renamed from: a */
    private C4953c f31891a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f31892b;

    /* JADX INFO: renamed from: c */
    private int f31893c;

    /* JADX INFO: renamed from: d */
    private ArrayList<Object> f31894d;

    /* JADX INFO: renamed from: e */
    private ArrayList<InterfaceC4721a> f31895e;

    /* JADX INFO: renamed from: f */
    private ArrayList<Object> f31896f;

    /* JADX INFO: renamed from: g */
    private final int f31897g;

    /* JADX INFO: renamed from: h */
    private final int f31898h;

    /* JADX INFO: renamed from: i */
    private AnimatorSet f31899i;

    /* JADX INFO: renamed from: j */
    private C6734c f31900j;

    /* JADX INFO: renamed from: k */
    private C6736e f31901k;

    /* JADX INFO: renamed from: l */
    private C6733b f31902l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC20227i f31903m;

    /* JADX INFO: renamed from: n */
    private c f31904n;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ar.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        public static final b f31905a = new b();

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ar.a$b$a */
        public static final class a {
        }

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ar.a$c */
    public static final class c {
        public c() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ar.a$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C6735d> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C6735d invoke() {
            C6735d c6735d = new C6735d();
            c6735d.f22391e = C6732a.this.f31898h;
            c6735d.f22390d = C6732a.this.f31897g;
            return c6735d;
        }
    }

    static {
        new a(null);
    }

    public C6732a() {
        C6378a c6378a = C6378a.f29433a;
        this.f31897g = c6378a.m31099d() / 3;
        this.f31898h = c6378a.m31099d() / 3;
        C20228j.m95603a(b.f31905a);
        this.f31903m = C20228j.m95604b(EnumC20229k.NONE, new d());
        this.f31904n = new c();
    }

    /* JADX INFO: renamed from: b */
    private final void m33884b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNArController", "onDestroy: " + z10);
        }
        if (z10) {
            m33885d();
        }
        C6733b c6733b = this.f31902l;
        if (c6733b != null) {
            c6733b.m33891a();
            throw null;
        }
        C4953c c4953c = this.f31891a;
        if (c4953c != null) {
            c4953c.m22665a();
            throw null;
        }
        this.f31891a = null;
        C6736e c6736e = this.f31901k;
        if (c6736e != null) {
            c6736e.m33893a();
            throw null;
        }
        this.f31901k = null;
        C6734c c6734c = this.f31900j;
        if (c6734c != null) {
            c6734c.m33892a(C6828x.m34987a().m35163G0());
            throw null;
        }
        this.f31900j = null;
        m33887f();
        this.f31893c = 0;
        m33888g().f22389c = this.f31893c;
        m33886e();
        ArrayList<Object> arrayList = this.f31896f;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f31892b = null;
        m33889h();
    }

    /* JADX INFO: renamed from: d */
    private final void m33885d() {
        AnimatorSet animatorSet = this.f31899i;
        if (animatorSet == null || !animatorSet.isRunning()) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNArController", "cancelAnimator: ");
        }
        AnimatorSet animatorSet2 = this.f31899i;
        animatorSet2.getClass();
        animatorSet2.cancel();
        this.f31899i = null;
    }

    /* JADX INFO: renamed from: e */
    private final void m33886e() {
        ArrayList<Object> arrayList = this.f31894d;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<InterfaceC4721a> arrayList2 = this.f31895e;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m33887f() {
        m33890i();
        C4953c c4953c = this.f31891a;
        if (c4953c == null) {
            this.f31891a = null;
        } else {
            c4953c.m22666b();
            throw null;
        }
    }

    /* JADX INFO: renamed from: g */
    private final C4723c m33888g() {
        return (C4723c) this.f31903m.getValue();
    }

    /* JADX INFO: renamed from: h */
    private final void m33889h() {
        ProNaviStatItem.m38884L().m38931y();
        ProNaviStatItem.m38884L().m38930x();
        ProNaviStatItem.m38884L().m38929w();
    }

    /* JADX INFO: renamed from: i */
    private final void m33890i() {
        C4953c c4953c = this.f31891a;
        if (c4953c == null) {
            return;
        }
        c4953c.m22667c();
        throw null;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.multinavi.InterfaceC4731c
    /* JADX INFO: renamed from: a */
    public void mo21340a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNArController", "destroy");
        }
        m33884b(true);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.multinavi.InterfaceC4729a
    /* JADX INFO: renamed from: c */
    public boolean mo21337c() {
        int i10 = this.f31893c;
        return (i10 == 0 || i10 == -1) ? false : true;
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.ar.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.multinavi.InterfaceC4729a
    /* JADX INFO: renamed from: a */
    public int mo21336a(boolean z10) {
        return z10 ? this.f31897g : this.f31898h;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.multinavi.InterfaceC4731c
    /* JADX INFO: renamed from: b */
    public C4723c mo21341b() {
        return m33888g();
    }
}
