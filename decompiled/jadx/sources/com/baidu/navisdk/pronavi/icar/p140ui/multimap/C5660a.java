package com.baidu.navisdk.pronavi.icar.p140ui.multimap;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.lifecycle.AbstractC1063x;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5584c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.pronavi.util.C6379b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5660a implements InterfaceC6249a {

    /* JADX INFO: renamed from: a */
    private final C5978b f27342a;

    /* JADX INFO: renamed from: b */
    private final int f27343b;

    /* JADX INFO: renamed from: c */
    private final int f27344c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27345d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f27346e;

    /* JADX INFO: renamed from: f */
    private final int f27347f;

    /* JADX INFO: renamed from: g */
    private final int f27348g;

    /* JADX INFO: renamed from: h */
    private final int f27349h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC20227i f27350i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC20227i f27351j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC20227i f27352k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC20227i f27353l;

    /* JADX INFO: renamed from: m */
    private final int f27354m;

    /* JADX INFO: renamed from: n */
    private final int f27355n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC20227i f27356o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC20227i f27357p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC20227i f27358q;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.a$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<Rect> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Rect invoke() {
            Rect rect = new Rect();
            try {
                Drawable drawable = JarUtils.getResources().getDrawable(C5660a.this.f27344c);
                if (!(drawable instanceof LayerDrawable)) {
                    if (drawable != null) {
                        drawable.getPadding(rect);
                        return rect;
                    }
                    return rect;
                }
                rect.top = 0;
                rect.left = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp);
                rect.right = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp);
                rect.bottom = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp);
                return rect;
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGNormalHDSize", "landBgPaddingRect exception: " + e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<Integer> {

        /* JADX INFO: renamed from: a */
        public static final b f27360a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(C7050b.m37584b(false) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_9dp));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<Integer> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_left_panel_margin_left) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left) + C5660a.this.f27354m);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.a$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<Integer> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(JarUtils.getResources().getDimensionPixelOffset(C6379b.f29442a.m31116b()) - (C5660a.this.f27354m * 2));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.a$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<Rect> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Rect invoke() {
            Rect rect = new Rect();
            try {
                Drawable drawable = JarUtils.getResources().getDrawable(C5660a.this.f27343b);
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

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.a$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<Integer> {

        /* JADX INFO: renamed from: a */
        public static final f f27364a = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf((int) (((double) C6378a.f29433a.m31099d()) * 0.33d));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.a$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<Integer> {

        /* JADX INFO: renamed from: a */
        public static final g f27365a = new g();

        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_eta_height));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.a$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<Integer> {

        /* JADX INFO: renamed from: a */
        public static final h f27366a = new h();

        public h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(C6378a.f29433a.m31101e());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.multimap.a$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a<Integer> {
        public i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf((C5660a.this.m27595m() + C5660a.this.m27596n()) - C5660a.this.m27594l().top);
        }
    }

    public C5660a(C5978b c5978b, Context context, int i10, int i11) {
        c5978b.getClass();
        context.getClass();
        this.f27342a = c5978b;
        this.f27343b = i10;
        this.f27344c = i11;
        EnumC20229k enumC20229k = EnumC20229k.NONE;
        this.f27345d = C20228j.m95604b(enumC20229k, new e());
        this.f27346e = C20228j.m95604b(enumC20229k, new a());
        this.f27347f = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_carlife_2d_map_port_radius_size);
        this.f27348g = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_carlife_2d_map_land_radius_size) - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_1dp);
        this.f27349h = C6378a.f29433a.m31100d(context) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_status_bar_add_height);
        this.f27350i = C20228j.m95604b(enumC20229k, h.f27366a);
        this.f27351j = C20228j.m95604b(enumC20229k, f.f27364a);
        this.f27352k = C20228j.m95604b(enumC20229k, g.f27365a);
        this.f27353l = C20228j.m95604b(enumC20229k, new i());
        this.f27354m = -m27590h().left;
        this.f27355n = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_6dp);
        this.f27356o = C20228j.m95604b(enumC20229k, new d());
        this.f27357p = C20228j.m95604b(enumC20229k, b.f27360a);
        this.f27358q = C20228j.m95604b(enumC20229k, new c());
    }

    /* JADX INFO: renamed from: h */
    private final Rect m27590h() {
        return (Rect) this.f27346e.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final int m27591i() {
        return ((Number) this.f27357p.getValue()).intValue();
    }

    /* JADX INFO: renamed from: j */
    private final int m27592j() {
        return ((Number) this.f27358q.getValue()).intValue();
    }

    /* JADX INFO: renamed from: k */
    private final int m27593k() {
        return ((Number) this.f27356o.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final Rect m27594l() {
        return (Rect) this.f27345d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final int m27595m() {
        return ((Number) this.f27351j.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final int m27596n() {
        return ((Number) this.f27352k.getValue()).intValue();
    }

    /* JADX INFO: renamed from: o */
    private final int m27597o() {
        return ((Number) this.f27350i.getValue()).intValue();
    }

    /* JADX INFO: renamed from: p */
    private final int m27598p() {
        return ((Number) this.f27353l.getValue()).intValue();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: a */
    public int mo27601a(boolean z10) {
        return z10 ? m27595m() : (C6378a.f29433a.m31101e() - m27591i()) - mo27605c();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: b */
    public int mo27604b(boolean z10) {
        return z10 ? m27598p() - this.f27347f : mo27601a(false);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: c */
    public int mo27605c() {
        Integer numValueOf;
        AbstractC1063x<Integer> abstractC1063xM27204f;
        int i10 = this.f27349h;
        C5584c c5584c = (C5584c) this.f27342a.mo25969c(C5584c.class);
        if (c5584c == null || (abstractC1063xM27204f = c5584c.m27204f()) == null || (numValueOf = abstractC1063xM27204f.getValue()) == null) {
            numValueOf = Integer.valueOf(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_land_height) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_top));
        }
        return i10 + numValueOf.intValue() + this.f27355n + m27590h().top;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: d */
    public int mo27607d() {
        return m27592j() + C6854a.m35415c().m35416a();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: f */
    public int mo27610f() {
        return m27591i();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: g */
    public int mo27611g() {
        return this.f27347f;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: e */
    public int mo27609e() {
        return m27598p();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: d */
    public int mo27608d(boolean z10) {
        return z10 ? m27597o() : m27593k();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: b */
    public int mo27603b() {
        return m27596n();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: a */
    public int mo27600a(int i10) {
        return this.f27349h + i10 + this.f27355n + m27590h().top;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: a */
    public int mo27602a(boolean z10, int i10) {
        if (z10) {
            return m27595m();
        }
        return (C6378a.f29433a.m31101e() - m27591i()) - mo27600a(i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: a */
    public int mo27599a() {
        return this.f27348g;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.multimap.p793interface.InterfaceC6249a
    /* JADX INFO: renamed from: c */
    public int mo27606c(boolean z10) {
        return z10 ? this.f27343b : this.f27344c;
    }
}
