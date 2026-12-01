package com.baidu.navisdk.pronavi.icar.p140ui.fixedbtn.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.p159ui.alphaanim.C6645a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.carlife.controller.ViewOnKeyListenerC6121a;
import com.baidu.navisdk.util.common.C7264g;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class RGICarBottomFixedBtnView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private C6645a f27318a;

    /* JADX INFO: renamed from: b */
    private ImageView f27319b;

    /* JADX INFO: renamed from: c */
    private int f27320c;

    /* JADX INFO: renamed from: d */
    private boolean f27321d;

    static {
        new C5646a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGICarBottomFixedBtnView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f27320c = -100;
        C7080b.m37783a(context, C4662R.layout.bnav_rg_icar_bottom_fixed_btn_layout, this, true);
        ImageView imageView = (ImageView) findViewById(C4662R.id.rg_bottom_fixed_btn_image);
        this.f27319b = imageView;
        if (imageView != null) {
            ImageView imageView2 = this.f27319b;
            imageView2.getClass();
            this.f27318a = new C6645a(this, imageView2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27530a(int i10, int i11) {
        C6645a c6645a;
        C6645a c6645a2;
        Activity activityM34220c;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGICarBottomFixedBtnView", "setIcon resID = " + i10 + " cur dat style is " + C7080b.m37800b());
        }
        C6784b c6784bM34169g0 = C6784b.m34169g0();
        boolean z10 = true;
        if (c6784bM34169g0 == null || (activityM34220c = c6784bM34169g0.m34220c()) == null || !activityM34220c.isDestroyed()) {
            int i12 = this.f27320c;
            if (i12 == i10 || (i10 != -100 && i12 != -100)) {
                z10 = false;
            }
            this.f27320c = i10;
            if (this.f27321d && z10 && (c6645a2 = this.f27318a) != null) {
                c6645a2.m33391c();
            }
            if (i10 == -100) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGICarBottomFixedBtnView", "setIcon: set search_gif, cur dat style is " + C7080b.m37800b());
                }
                C7080b.m37786a(this.f27319b);
                ImageLoader.with(getContext()).load(C7080b.m37800b() ? "https://lbsnavi.cdn.bcebos.com/base/online/20230406141653/route_exploring_day@3x.gif" : "https://lbsnavi.cdn.bcebos.com/base/online/20230406164553/route_exploring_night@3x.gif").error(C4662R.drawable.nsdk_drawable_common_ic_route_search).into(this.f27319b);
            } else {
                ImageView imageView = this.f27319b;
                if (i11 == 0) {
                    C7080b.m37789a(imageView, i10);
                } else if (imageView != null) {
                    imageView.setImageDrawable(C7264g.m38081a(JarUtils.getResources().getDrawable(i10), C7080b.m37796b(i11)));
                }
            }
            if (ViewOnKeyListenerC6121a.m29847f().m29852b()) {
                setBackground(C7080b.m37806f(C4662R.drawable.carlife_bg_item_selector));
            }
            if (this.f27321d && z10 && (c6645a = this.f27318a) != null) {
                c6645a.m33392d();
            }
        }
    }

    public final void setNeedAnimation(boolean z10) {
        this.f27321d = z10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.RGICarBottomFixedBtnView$a */
    public static final class C5646a {
        public /* synthetic */ C5646a(C15509j c15509j) {
            this();
        }

        private C5646a() {
        }
    }

    public /* synthetic */ RGICarBottomFixedBtnView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGICarBottomFixedBtnView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
