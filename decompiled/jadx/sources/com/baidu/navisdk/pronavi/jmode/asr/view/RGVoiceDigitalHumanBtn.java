package com.baidu.navisdk.pronavi.jmode.asr.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.baidu.navisdk.comapi.tts.C4623e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.config.ImageDiskCacheStrategy;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.model.C5483x;
import com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGVoiceDigitalHumanBtn extends RelativeLayout implements InterfaceC5686b {

    /* JADX INFO: renamed from: a */
    private ImageView f27438a;

    /* JADX INFO: renamed from: b */
    private View f27439b;

    /* JADX INFO: renamed from: c */
    private boolean f27440c;

    /* JADX INFO: renamed from: d */
    private boolean f27441d;

    /* JADX INFO: renamed from: e */
    private boolean f27442e;

    /* JADX INFO: renamed from: f */
    private String f27443f;

    /* JADX INFO: renamed from: g */
    private String f27444g;

    /* JADX INFO: renamed from: h */
    private String f27445h;

    static {
        new C5688a(null);
    }

    public RGVoiceDigitalHumanBtn(Context context) {
        super(context);
        this.f27441d = true;
        this.f27442e = true;
        m27726b();
    }

    /* JADX INFO: renamed from: a */
    private final void m27724a(boolean z10, boolean z11) {
        String strM20749a = C4623e.f22099f.m20753a().m20749a(this.f27443f, "search_icon_png");
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGVoiceDigitalHumanBtn", "loadPng mDigitalHumanId:" + this.f27443f + ", path:" + strM20749a + ", " + z10);
        }
        if (strM20749a != null && strM20749a.length() != 0) {
            if (!C15526s.m79938b(this.f27444g, strM20749a) || !C15526s.m79938b(this.f27445h, this.f27443f)) {
                this.f27444g = strM20749a;
                this.f27445h = this.f27443f;
                ImageLoader.with(getContext()).load(strM20749a).rectRoundCorner(ScreenUtil.getInstance().dip2px(50)).placeHolder(z10 ? C4662R.drawable.bnav_ic_j_xd_wakeup : C4662R.drawable.bnav_ic_j_xd_unwakeup).error(z10 ? C4662R.drawable.bnav_ic_j_xd_wakeup : C4662R.drawable.bnav_ic_j_xd_unwakeup).diskCacheStrategy(ImageDiskCacheStrategy.RESULT).into(this.f27438a);
            }
            View view = this.f27439b;
            if (view != null) {
                view.setBackgroundResource(z10 ? C4662R.drawable.bnav_ic_digital_human_btn_bg_wakeup : C4662R.drawable.bnav_ic_digital_human_btn_bg_unwakeup);
                return;
            }
            return;
        }
        View view2 = this.f27439b;
        if (view2 != null) {
            view2.setBackground(null);
        }
        ImageView imageView = this.f27438a;
        if (z10) {
            if (imageView != null) {
                imageView.setImageResource(C4662R.drawable.bnav_ic_j_xd_wakeup);
            }
        } else if (imageView != null) {
            imageView.setImageResource(C4662R.drawable.bnav_ic_j_xd_unwakeup);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m27726b() {
        C7080b.m37782a(getContext(), C4662R.layout.bnav_voice_btn_digital_human, this);
        this.f27439b = findViewById(C4662R.id.digital_human_btn_layout);
        this.f27438a = (ImageView) findViewById(C4662R.id.icon);
        this.f27441d = C7080b.m37800b();
    }

    @Override // com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b
    public View getView() {
        return this;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.RGVoiceDigitalHumanBtn$a */
    public static final class C5688a {
        public /* synthetic */ C5688a(C15509j c15509j) {
            this();
        }

        private C5688a() {
        }
    }

    public RGVoiceDigitalHumanBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27441d = true;
        this.f27442e = true;
        m27726b();
    }

    public RGVoiceDigitalHumanBtn(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27441d = true;
        this.f27442e = true;
        m27726b();
    }

    @Override // com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b
    /* JADX INFO: renamed from: a */
    public void mo27710a(boolean z10) {
        if (this.f27441d != z10) {
            this.f27441d = z10;
            m27725a(this.f27442e, this.f27440c, z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b
    /* JADX INFO: renamed from: a */
    public void mo27711a(boolean z10, C5483x.a aVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGVoiceDigitalHumanBtn", "onStatusChange: " + z10 + ", " + aVar);
        }
        this.f27443f = aVar != null ? aVar.m26677a() : null;
        C5032a.m23099b().m23101a("xd_anim_count", 5);
        this.f27442e = z10;
        boolean z11 = this.f27440c;
        this.f27440c = true;
        m27725a(z10, true, this.f27441d);
    }

    /* JADX INFO: renamed from: a */
    private final void m27725a(boolean z10, boolean z11, boolean z12) {
        m27724a(z10, z12);
    }

    @Override // com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b
    /* JADX INFO: renamed from: a */
    public void mo27709a() {
        this.f27440c = true;
    }
}
