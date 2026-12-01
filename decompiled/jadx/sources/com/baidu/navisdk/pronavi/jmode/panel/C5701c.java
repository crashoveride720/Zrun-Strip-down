package com.baidu.navisdk.pronavi.jmode.panel;

import android.os.Looper;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.framework.lifecycle.C4747a;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.C6759f;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.EnumC6760g;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5459b;
import com.baidu.navisdk.pronavi.jmode.asr.EnumC5684c;
import com.baidu.navisdk.pronavi.logic.service.asr.RGVirtualHumanService;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.panel.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5701c extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27515b = C20228j.m95603a(c.f27522a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f27516c = C20228j.m95603a(e.f27524a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27517d = C20228j.m95603a(b.f27521a);

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f27518e = C20228j.m95603a(d.f27523a);

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f27519f = C20228j.m95603a(f.f27525a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.panel.c$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27520a;

        static {
            int[] iArr = new int[EnumC6760g.values().length];
            iArr[EnumC6760g.INVALID.ordinal()] = 1;
            iArr[EnumC6760g.STOP.ordinal()] = 2;
            iArr[EnumC6760g.CANCEL.ordinal()] = 3;
            iArr[EnumC6760g.FINISH.ordinal()] = 4;
            iArr[EnumC6760g.CANCEL_ALL.ordinal()] = 5;
            f27520a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.panel.c$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C1014a0<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f27521a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1014a0<Boolean> invoke() {
            return new C1014a0<>(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.panel.c$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C1065y<EnumC5684c>> {

        /* JADX INFO: renamed from: a */
        public static final c f27522a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<EnumC5684c> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.panel.c$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C1014a0<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final d f27523a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1014a0<Boolean> invoke() {
            return new C1014a0<>(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.panel.c$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C1014a0<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final e f27524a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1014a0<Boolean> invoke() {
            return new C1014a0<>(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.panel.c$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C1014a0<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final f f27525a = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1014a0<Boolean> invoke() {
            return new C1014a0<>(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27837b(C5701c c5701c, C6759f c6759f) {
        c5701c.getClass();
        int i10 = a.f27520a[c6759f.m34055d().ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) {
            c5701c.m27839c(false);
        } else {
            c5701c.m27839c(true);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m27839c(boolean z10) {
        if (C15526s.m79938b(Boolean.valueOf(z10), m27856g().getValue())) {
            return;
        }
        m27856g().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: j */
    private final C1065y<EnumC5684c> m27844j() {
        return (C1065y) this.f27515b.getValue();
    }

    /* JADX INFO: renamed from: k */
    private final C1014a0<Boolean> m27845k() {
        return (C1014a0) this.f27518e.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final boolean m27846l() {
        return C15526s.m79938b(Looper.getMainLooper(), Looper.myLooper());
    }

    /* JADX INFO: renamed from: m */
    private final boolean m27847m() {
        C6759f value;
        C5978b c5978bM25963a = m25963a();
        EnumC6760g enumC6760gM34055d = null;
        C5459b c5459b = c5978bM25963a != null ? (C5459b) c5978bM25963a.m25968b(C5459b.class) : null;
        c5459b.getClass();
        C4747a<C6759f> c4747aM26402c = c5459b.m26402c();
        if (c4747aM26402c != null && (value = c4747aM26402c.getValue()) != null) {
            enumC6760gM34055d = value.m34055d();
        }
        int i10 = enumC6760gM34055d == null ? -1 : a.f27520a[enumC6760gM34055d.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    private final void m27848n() {
        if (m27847m()) {
            m27844j().setValue(EnumC5684c.IN_ASR);
            return;
        }
        Boolean value = m27854e().getValue();
        Boolean bool = Boolean.TRUE;
        if (C15526s.m79938b(value, bool)) {
            m27844j().setValue(EnumC5684c.SHOW_NOTIFICATION);
        } else if (C15526s.m79938b(m27845k().getValue(), bool)) {
            m27844j().setValue(EnumC5684c.ONLY_ACTION);
        } else {
            m27844j().setValue(EnumC5684c.HOLDING);
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo25965a(C5978b c5978b) {
        C5978b c5978bM25963a;
        C5459b c5459b;
        C4747a<C6759f> c4747aM26402c;
        super.mo25965a(c5978b);
        m27844j().setValue(EnumC5684c.HOLDING);
        C1065y<EnumC5684c> c1065yM27844j = m27844j();
        C5978b c5978bM25963a2 = m25963a();
        C5459b c5459b2 = c5978bM25963a2 != null ? (C5459b) c5978bM25963a2.m25968b(C5459b.class) : null;
        c5459b2.getClass();
        c1065yM27844j.addSource(c5459b2.m26402c(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.panel.e
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5701c.m27835a(this.f27546a, (C6759f) obj);
            }
        });
        m27844j().addSource(m27854e(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.panel.f
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5701c.m27836a(this.f27547a, (Boolean) obj);
            }
        });
        m27844j().addSource(m27845k(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.panel.g
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5701c.m27838b(this.f27548a, (Boolean) obj);
            }
        });
        if (m25963a() != null) {
            C5978b c5978bM25963a3 = m25963a();
            c5978bM25963a3.getClass();
            if (c5978bM25963a3.m29092N() == null || (c5978bM25963a = m25963a()) == null || (c5459b = (C5459b) c5978bM25963a.m25968b(C5459b.class)) == null || (c4747aM26402c = c5459b.m26402c()) == null) {
                return;
            }
            C5978b c5978bM25963a4 = m25963a();
            c5978bM25963a4.getClass();
            LifecycleOwner lifecycleOwnerM29092N = c5978bM25963a4.m29092N();
            lifecycleOwnerM29092N.getClass();
            c4747aM26402c.observe(lifecycleOwnerM29092N, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.panel.h
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5701c.m27837b(this.f27549a, (C6759f) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public final C1014a0<Boolean> m27853d() {
        return (C1014a0) this.f27517d.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final C1014a0<Boolean> m27854e() {
        return (C1014a0) this.f27516c.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC1063x<EnumC5684c> m27855f() {
        return m27844j();
    }

    /* JADX INFO: renamed from: g */
    public final C1014a0<Boolean> m27856g() {
        return (C1014a0) this.f27519f.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final void m27857h() {
    }

    /* JADX INFO: renamed from: i */
    public final void m27858i() {
        C5978b c5978bM25963a;
        RGVirtualHumanService rGVirtualHumanService;
        if (!C4820j.m21710e() || (c5978bM25963a = m25963a()) == null || (rGVirtualHumanService = (RGVirtualHumanService) c5978bM25963a.m25971e("RGVirtualHumanService")) == null) {
            return;
        }
        rGVirtualHumanService.m28307y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27838b(C5701c c5701c, Boolean bool) {
        c5701c.getClass();
        c5701c.m27848n();
    }

    /* JADX INFO: renamed from: b */
    public final void m27852b(boolean z10) {
        m27854e().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27835a(C5701c c5701c, C6759f c6759f) {
        c5701c.getClass();
        c5701c.m27848n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27836a(C5701c c5701c, Boolean bool) {
        c5701c.getClass();
        c5701c.m27848n();
    }

    /* JADX INFO: renamed from: a */
    public final void m27850a(String str) {
        C5978b c5978bM25963a;
        RGVirtualHumanService rGVirtualHumanService;
        str.getClass();
        if (!C4820j.m21710e() || (c5978bM25963a = m25963a()) == null || (rGVirtualHumanService = (RGVirtualHumanService) c5978bM25963a.m25971e("RGVirtualHumanService")) == null) {
            return;
        }
        rGVirtualHumanService.m28306d(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m27851a(boolean z10) {
        if (m27846l()) {
            m27845k().setValue(Boolean.valueOf(z10));
        } else {
            m27845k().postValue(Boolean.valueOf(z10));
        }
    }
}
