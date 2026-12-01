package com.baidu.navisdk.module.newguide.recommendvoice;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.module.newguide.settings.C5147j;
import com.baidu.navisdk.module.newguide.settings.shortcut.beans.C5155a;
import com.baidu.navisdk.module.newguide.settings.viewholder.C5166f;
import com.baidu.navisdk.p159ui.flip.BNSectorFlipView;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.recommendvoice.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5131a {

    /* JADX INFO: renamed from: e */
    private static final int f24699e = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_40dp);

    /* JADX INFO: renamed from: a */
    private BNSectorFlipView f24700a;

    /* JADX INFO: renamed from: b */
    private c f24701b;

    /* JADX INFO: renamed from: c */
    private C5132b f24702c;

    /* JADX INFO: renamed from: d */
    private C5132b.b f24703d;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.recommendvoice.a$b */
    public class b implements C5132b.b {
        public b(C5131a c5131a) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.recommendvoice.a$c */
    public static class c extends BNSectorFlipView.AbstractC6704a<d> {
        @Override // com.baidu.navisdk.p159ui.flip.BNSectorFlipView.AbstractC6704a
        /* JADX INFO: renamed from: a */
        public d mo23790a(ViewGroup viewGroup) {
            return new d(C7080b.m37783a(viewGroup.getContext(), C4662R.layout.nsdk_layout_rg_setting_voice_flip_item, viewGroup, false));
        }

        @Override // com.baidu.navisdk.p159ui.flip.BNSectorFlipView.AbstractC6704a
        /* JADX INFO: renamed from: b */
        public void mo23788b(BNSectorFlipView.AbstractC6706c abstractC6706c) {
        }

        @Override // com.baidu.navisdk.p159ui.flip.BNSectorFlipView.AbstractC6704a
        /* JADX INFO: renamed from: c */
        public void mo23789c(BNSectorFlipView.AbstractC6706c abstractC6706c) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.recommendvoice.a$e */
    public static class e extends C5166f.f {

        /* JADX INFO: renamed from: b */
        private BNSectorFlipView f24707b;

        /* JADX INFO: renamed from: c */
        private ImageView f24708c;

        public e(View view) {
            super(view);
            if (view instanceof BNSectorFlipView) {
                this.f24707b = (BNSectorFlipView) view;
                this.f24708c = (ImageView) view.findViewById(C4662R.id.bnav_v_img_text_bubble);
            }
        }

        @Override // com.baidu.navisdk.module.newguide.settings.viewholder.C5166f.f
        /* JADX INFO: renamed from: a */
        public void mo23793a(C5155a c5155a) {
            super.mo23793a(c5155a);
            C5147j.m24022a(c5155a.f24890b, this.f24708c);
            BNSectorFlipView bNSectorFlipView = this.f24707b;
            if (bNSectorFlipView != null) {
                bNSectorFlipView.m33743a();
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGPlaySuperVoice", "update: " + c5155a);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m23781b() {
        if (this.f24703d == null) {
            this.f24703d = new b(this);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m23782c() {
        C7008c c7008cM34236m;
        if (this.f24702c != null || (c7008cM34236m = C6784b.m34169g0().m34236m()) == null) {
            return;
        }
        this.f24702c = c7008cM34236m.m37254j();
    }

    /* JADX INFO: renamed from: d */
    private void m23783d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGPlaySuperVoice", "showDefault: ");
        }
        BNSectorFlipView bNSectorFlipView = this.f24700a;
        if (bNSectorFlipView != null) {
            bNSectorFlipView.m33743a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23785a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGPlaySuperVoice", "handleSettingPageStatusChange: " + z10);
        }
        if (z10 && !C7259d0.m38034b(C4665a.m20958c().m20959a())) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGPlaySuperVoice", "onAnimStatue: network not available");
            }
            m23783d();
            return;
        }
        m23782c();
        if (this.f24702c == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGPlaySuperVoice", "handleSettingPageStatusChange: mVoicePlayController == null");
            }
            m23783d();
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGPlaySuperVoice", "handleSettingPageStatusChange mFlipView: " + this.f24700a);
        }
        if (!z10) {
            BNSectorFlipView bNSectorFlipView = this.f24700a;
            if (bNSectorFlipView != null) {
                bNSectorFlipView.m33746c();
                return;
            }
            return;
        }
        if (!this.f24702c.m23799a()) {
            m23781b();
            this.f24702c.m23798a(this.f24703d);
            m23783d();
        } else {
            BNSectorFlipView bNSectorFlipView2 = this.f24700a;
            if (bNSectorFlipView2 != null) {
                bNSectorFlipView2.m33745b();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.recommendvoice.a$a */
    public class a extends c {
        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.flip.BNSectorFlipView.AbstractC6704a
        /* JADX INFO: renamed from: a */
        public boolean mo23787a(BNSectorFlipView.AbstractC6706c abstractC6706c) {
            ImageView imageView;
            return (!(abstractC6706c instanceof d) || (imageView = ((d) abstractC6706c).f24706c) == null || imageView.getDrawable() == null) ? false : true;
        }

        @Override // com.baidu.navisdk.module.newguide.recommendvoice.C5131a.c, com.baidu.navisdk.p159ui.flip.BNSectorFlipView.AbstractC6704a
        /* JADX INFO: renamed from: b */
        public void mo23788b(BNSectorFlipView.AbstractC6706c abstractC6706c) {
            super.mo23788b(abstractC6706c);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGPlaySuperVoice", "onBindDefault: ");
            }
            if (abstractC6706c instanceof d) {
                ((d) abstractC6706c).m23792a(C5132b.f24709e.m23803a());
            }
        }

        @Override // com.baidu.navisdk.module.newguide.recommendvoice.C5131a.c, com.baidu.navisdk.p159ui.flip.BNSectorFlipView.AbstractC6704a
        /* JADX INFO: renamed from: c */
        public void mo23789c(BNSectorFlipView.AbstractC6706c abstractC6706c) {
            super.mo23789c(abstractC6706c);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGPlaySuperVoice", "onBindViewHolder: ");
            }
            if (C5131a.this.f24702c != null && (abstractC6706c instanceof d) && C5131a.this.f24702c.m23802d()) {
                ((d) abstractC6706c).m23792a(C5131a.this.f24702c.m23800b());
            }
        }

        @Override // com.baidu.navisdk.p159ui.flip.BNSectorFlipView.AbstractC6704a
        /* JADX INFO: renamed from: a */
        public int mo23786a() {
            if (C5131a.this.f24702c == null) {
                return 0;
            }
            return C5131a.this.f24702c.m23801c();
        }
    }

    /* JADX INFO: renamed from: a */
    public e m23784a(ViewGroup viewGroup, View.OnClickListener onClickListener) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGPlaySuperVoice", "createViewHolder: ");
        }
        View viewM37783a = C7080b.m37783a(viewGroup.getContext(), C4662R.layout.nsdk_layout_rg_setting_shortcut_voice_item, viewGroup, false);
        viewM37783a.setOnClickListener(onClickListener);
        if (this.f24701b == null) {
            this.f24701b = new a();
        }
        BNSectorFlipView bNSectorFlipView = (BNSectorFlipView) viewM37783a;
        this.f24700a = bNSectorFlipView;
        bNSectorFlipView.m33744a(3000L, 500L);
        this.f24700a.setAdapter(this.f24701b);
        return new e(viewM37783a);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.recommendvoice.a$d */
    public static class d extends BNSectorFlipView.AbstractC6706c {

        /* JADX INFO: renamed from: b */
        private final TextView f24705b;

        /* JADX INFO: renamed from: c */
        private final ImageView f24706c;

        public d(View view) {
            super(view);
            this.f24706c = (ImageView) view.findViewById(C4662R.id.bn_voice_flip_icon);
            this.f24705b = (TextView) view.findViewById(C4662R.id.bn_voice_flip_title);
        }

        /* JADX INFO: renamed from: a */
        public void m23792a(C5132b.c cVar) {
            TextView textView;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGPlaySuperVoice", "update: " + cVar);
            }
            if (cVar == null || (textView = this.f24705b) == null || this.f24706c == null) {
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("RGPlaySuperVoice", "update: param == null");
                    return;
                }
                return;
            }
            textView.setText(cVar.m23806c());
            boolean zIsEmpty = TextUtils.isEmpty(cVar.m23805b());
            ImageView imageView = this.f24706c;
            if (zIsEmpty) {
                imageView.setImageResource(cVar.m23804a());
            } else {
                ImageLoader.with(imageView.getContext()).load(cVar.m23805b()).override(C5131a.f24699e, C5131a.f24699e).centerCrop().rectRoundCorner(ScreenUtil.getInstance().dip2px(14)).into(this.f24706c);
            }
            this.f24706c.setPadding(cVar.m23807d(), cVar.m23807d(), cVar.m23807d(), cVar.m23807d());
        }
    }
}
