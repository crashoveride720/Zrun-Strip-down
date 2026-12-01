package com.baidu.navisdk.pronavi.p154ui.multimap;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6241a implements InterfaceC6249a {

    /* JADX INFO: renamed from: a */
    private final Context f29016a;

    /* JADX INFO: renamed from: b */
    private final int f29017b;

    /* JADX INFO: renamed from: c */
    private final int f29018c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f29019d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f29020e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f29021f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f29022g;

    /* JADX INFO: renamed from: h */
    private final int f29023h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC20227i f29024i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC20227i f29025j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC20227i f29026k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC20227i f29027l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC20227i f29028m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC20227i f29029n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC20227i f29030o;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.a$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<Rect> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Rect invoke() {
            Rect rect = new Rect();
            try {
                Drawable drawable = JarUtils.getResources().getDrawable(C6241a.this.f29018c);
                if (drawable != null) {
                    drawable.getPadding(rect);
                    return rect;
                }
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGNormalHDSize", "landBgPaddingRect exception: " + e10);
                }
            }
            return rect;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<Integer> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf((C6378a.f29433a.m31101e() - C6241a.this.m30504k()) - C6241a.this.m30506m());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<Integer> {

        /* JADX INFO: renamed from: a */
        public static final c f29033a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_eta_height_land));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.a$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<Integer> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(C6854a.m35415c().m35416a() + C6241a.this.f29023h);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.a$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<Integer> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(C6378a.f29433a.m31100d(C6241a.this.m30513h()) + (JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_96dp) / 2));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.a$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<Integer> {
        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_land_left_panel_width_new) - (C6241a.this.f29023h * 2));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.a$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<Rect> {
        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Rect invoke() {
            Rect rect = new Rect();
            try {
                Drawable drawable = JarUtils.getResources().getDrawable(C6241a.this.f29017b);
                if (drawable != null) {
                    drawable.getPadding(rect);
                    return rect;
                }
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGNormalHDSize", "portBgPaddingRect exception: " + e10);
                }
            }
            return rect;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.a$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<Integer> {

        /* JADX INFO: renamed from: a */
        public static final h f29038a = new h();

        public h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf((int) (((double) C6378a.f29433a.m31099d()) * 0.33d));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.a$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a<Integer> {

        /* JADX INFO: renamed from: a */
        public static final i f29039a = new i();

        public i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_eta_height));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.a$j */
    public static final class j extends AbstractC15528u implements InterfaceC16556a<Integer> {

        /* JADX INFO: renamed from: a */
        public static final j f29040a = new j();

        public j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(C6378a.f29433a.m31101e());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multimap.a$k */
    public static final class k extends AbstractC15528u implements InterfaceC16556a<Integer> {
        public k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf((C6241a.this.m30509p() + C6241a.this.m30510q()) - C6241a.this.m30508o().top);
        }
    }

    public C6241a(Context context, int i10, int i11) {
        context.getClass();
        this.f29016a = context;
        this.f29017b = i10;
        this.f29018c = i11;
        EnumC20229k enumC20229k = EnumC20229k.NONE;
        this.f29019d = C20228j.m95604b(enumC20229k, new g());
        this.f29020e = C20228j.m95604b(enumC20229k, new a());
        this.f29021f = C20228j.m95604b(enumC20229k, j.f29040a);
        this.f29022g = C20228j.m95604b(enumC20229k, h.f29038a);
        this.f29023h = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_land_3d_guide_panel_padding_h) - m30502i().left;
        this.f29024i = C20228j.m95604b(enumC20229k, new f());
        this.f29025j = C20228j.m95604b(enumC20229k, new b());
        this.f29026k = C20228j.m95604b(enumC20229k, i.f29039a);
        this.f29027l = C20228j.m95604b(enumC20229k, c.f29033a);
        this.f29028m = C20228j.m95604b(enumC20229k, new e());
        this.f29029n = C20228j.m95604b(enumC20229k, new d());
        this.f29030o = C20228j.m95604b(enumC20229k, new k());
    }

    /* JADX INFO: renamed from: i */
    private final Rect m30502i() {
        return (Rect) this.f29020e.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final int m30503j() {
        return ((Number) this.f29025j.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final int m30504k() {
        return ((Number) this.f29027l.getValue()).intValue();
    }

    /* JADX INFO: renamed from: l */
    private final int m30505l() {
        return ((Number) this.f29029n.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final int m30506m() {
        return ((Number) this.f29028m.getValue()).intValue();
    }

    /* JADX INFO: renamed from: n */
    private final int m30507n() {
        return ((Number) this.f29024i.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final Rect m30508o() {
        return (Rect) this.f29019d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final int m30509p() {
        return ((Number) this.f29022g.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final int m30510q() {
        return ((Number) this.f29026k.getValue()).intValue();
    }

    /* JADX INFO: renamed from: r */
    private final int m30511r() {
        return ((Number) this.f29021f.getValue()).intValue();
    }

    /* JADX INFO: renamed from: s */
    private final int m30512s() {
        return ((Number) this.f29030o.getValue()).intValue();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: a */
    public int mo27601a(boolean z10) {
        return z10 ? m30509p() : m30503j();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: b */
    public int mo27604b(boolean z10) {
        return z10 ? m30512s() - mo27611g() : m30503j();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: c */
    public int mo27606c(boolean z10) {
        return z10 ? this.f29017b : this.f29018c;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: d */
    public int mo27608d(boolean z10) {
        return z10 ? m30511r() : m30507n();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: g */
    public int mo27611g() {
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_16dp);
    }

    /* JADX INFO: renamed from: h */
    public final Context m30513h() {
        return this.f29016a;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: e */
    public int mo27609e() {
        return m30512s();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: f */
    public int mo27610f() {
        return m30504k();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: c */
    public int mo27605c() {
        return m30506m();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: a */
    public int mo27599a() {
        return InterfaceC6249a.a.m30514a(this);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: a */
    public int mo27600a(int i10) {
        return InterfaceC6249a.a.m30515a(this, i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: d */
    public int mo27607d() {
        return m30505l();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: a */
    public int mo27602a(boolean z10, int i10) {
        return InterfaceC6249a.a.m30516a(this, z10, i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: b */
    public int mo27603b() {
        return m30510q();
    }
}
