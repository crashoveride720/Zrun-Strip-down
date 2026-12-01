package com.baidu.navisdk.pronavi.jmode.p144ui.devicestate;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.BNDrawableTextView;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5504d;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5507g;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5508h;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.devicestate.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5725a {

    /* JADX INFO: renamed from: a */
    private final C5978b f27589a;

    /* JADX INFO: renamed from: b */
    private View f27590b;

    /* JADX INFO: renamed from: c */
    private TextView f27591c;

    /* JADX INFO: renamed from: d */
    private ViewGroup f27592d;

    /* JADX INFO: renamed from: e */
    private ImageView f27593e;

    /* JADX INFO: renamed from: f */
    private ImageView f27594f;

    /* JADX INFO: renamed from: g */
    private BNDrawableTextView f27595g;

    static {
        new a(null);
    }

    public C5725a(C5978b c5978b) {
        c5978b.getClass();
        this.f27589a = c5978b;
    }

    /* JADX INFO: renamed from: a */
    public final View m27929a(ViewGroup viewGroup, int i10) {
        C5978b c5978b = this.f27589a;
        View viewInflate = JarUtils.inflate(c5978b != null ? c5978b.mo20774a() : null, C4662R.layout.nsdk_layout_rg_jmodel_device_state, viewGroup, false);
        this.f27590b = viewInflate;
        if (viewInflate != null) {
            this.f27592d = (ViewGroup) viewInflate.findViewById(C4662R.id.bnav_rg_sg_satelite_panel);
            this.f27591c = (TextView) viewInflate.findViewById(C4662R.id.bnav_rg_sg_satelite_num);
            this.f27593e = (ImageView) viewInflate.findViewById(C4662R.id.bnav_rg_sg_satelite_icon);
            this.f27594f = (ImageView) viewInflate.findViewById(C4662R.id.bnav_rg_sg_volume_icon);
            this.f27595g = (BNDrawableTextView) viewInflate.findViewById(C4662R.id.bnav_rg_vdr_signal_view);
        }
        return this.f27590b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.devicestate.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27930a(C5504d c5504d) {
        C20221e0 c20221e0;
        ViewGroup viewGroup;
        if (c5504d != null) {
            ImageView imageView = this.f27593e;
            if (imageView != null) {
                imageView.setImageResource(c5504d.m26839a());
            }
            TextView textView = this.f27591c;
            if (textView != null) {
                textView.setTextColor(c5504d.m26848d());
            }
            TextView textView2 = this.f27591c;
            if (textView2 != null) {
                textView2.setText(c5504d.m26846c());
            }
            ViewGroup viewGroup2 = this.f27592d;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(c5504d.m26850f() ? 0 : 8);
            }
            c20221e0 = C20221e0.f100007a;
        } else {
            c20221e0 = null;
        }
        if (c20221e0 != null || (viewGroup = this.f27592d) == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    public final void m27932a(C5508h c5508h) {
        C20221e0 c20221e0;
        ImageView imageView;
        if (c5508h != null) {
            ImageView imageView2 = this.f27594f;
            if (imageView2 != null) {
                imageView2.setImageResource(c5508h.m26864a());
            }
            ImageView imageView3 = this.f27594f;
            if (imageView3 != null) {
                imageView3.setVisibility(c5508h.m26867b() ? 0 : 8);
            }
            c20221e0 = C20221e0.f100007a;
        } else {
            c20221e0 = null;
        }
        if (c20221e0 != null || (imageView = this.f27594f) == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    public final void m27931a(C5507g c5507g) {
        C20221e0 c20221e0;
        BNDrawableTextView bNDrawableTextView;
        if (c5507g != null) {
            BNDrawableTextView bNDrawableTextView2 = this.f27595g;
            if (bNDrawableTextView2 != null) {
                bNDrawableTextView2.setText(c5507g.m26854a());
            }
            BNDrawableTextView bNDrawableTextView3 = this.f27595g;
            if (bNDrawableTextView3 != null) {
                bNDrawableTextView3.setVisibility(c5507g.m26863e() ? 0 : 8);
            }
            c20221e0 = C20221e0.f100007a;
        } else {
            c20221e0 = null;
        }
        if (c20221e0 != null || (bNDrawableTextView = this.f27595g) == null) {
            return;
        }
        bNDrawableTextView.setVisibility(8);
    }
}
