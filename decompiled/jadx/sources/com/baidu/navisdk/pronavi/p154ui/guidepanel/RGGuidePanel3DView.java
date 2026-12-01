package com.baidu.navisdk.pronavi.p154ui.guidepanel;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.p159ui.widget.BNCommonProgressView;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5585a;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15509j;
import p687vo.C19606c0;

/* JADX INFO: loaded from: classes2.dex */
public final class RGGuidePanel3DView extends BNRelativeLayout {

    /* JADX INFO: renamed from: a */
    private FrameLayout f28679a;

    /* JADX INFO: renamed from: b */
    private FrameLayout f28680b;

    /* JADX INFO: renamed from: c */
    private View f28681c;

    /* JADX INFO: renamed from: d */
    private TextView f28682d;

    /* JADX INFO: renamed from: e */
    private View f28683e;

    /* JADX INFO: renamed from: f */
    private ImageView f28684f;

    /* JADX INFO: renamed from: g */
    private TextView f28685g;

    /* JADX INFO: renamed from: h */
    private TextView f28686h;

    /* JADX INFO: renamed from: i */
    private TextView f28687i;

    /* JADX INFO: renamed from: j */
    private TextView f28688j;

    /* JADX INFO: renamed from: k */
    private BNCommonProgressView f28689k;

    /* JADX INFO: renamed from: l */
    private boolean f28690l;

    static {
        new C6148a(null);
    }

    public RGGuidePanel3DView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C7080b.m37783a(context, C4662R.layout.nsdk_layout_rg_mapmode_guide_panel_3d_ll, this, true);
        initView();
    }

    /* JADX INFO: renamed from: b */
    private final void m30017b(C5585a c5585a) {
        View view = this.f28681c;
        if (view != null) {
            view.setVisibility(0);
        }
        TextView textView = this.f28682d;
        if (textView != null) {
            String strM27241m = c5585a.m27241m();
            if (strM27241m == null) {
                strM27241m = c5585a.m27240l();
            }
            textView.setText(strM27241m);
        }
        View view2 = this.f28683e;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        TextView textView2 = this.f28688j;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        FrameLayout frameLayout = this.f28679a;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.f28680b;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        BNCommonProgressView bNCommonProgressView = this.f28689k;
        if (bNCommonProgressView == null) {
            return;
        }
        bNCommonProgressView.setVisibility(8);
    }

    /* JADX INFO: renamed from: c */
    private final void m30018c(C5585a c5585a) {
        View view = this.f28681c;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.f28683e;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        ImageView imageView = this.f28684f;
        if (imageView != null) {
            imageView.setImageResource(c5585a.m27242n());
        }
        setDefaultMile(c5585a.m27220c());
        TextView textView = this.f28686h;
        if (textView != null) {
            textView.setText(c5585a.m27224d());
        }
        if (!this.f28690l) {
            TextView textView2 = this.f28688j;
            if (textView2 != null) {
                String strM27241m = c5585a.m27241m();
                if (strM27241m == null) {
                    strM27241m = c5585a.m27227e();
                }
                textView2.setText(strM27241m);
            }
            TextView textView3 = this.f28688j;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
        FrameLayout frameLayout = this.f28680b;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        BNCommonProgressView bNCommonProgressView = this.f28689k;
        if (bNCommonProgressView == null) {
            return;
        }
        bNCommonProgressView.setVisibility(0);
    }

    /* JADX INFO: renamed from: d */
    private final void m30019d(C5585a c5585a) {
        TextView textView = this.f28687i;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    /* JADX INFO: renamed from: e */
    private final void m30020e(C5585a c5585a) {
        View view = this.f28681c;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.f28683e;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        ImageView imageView = this.f28684f;
        if (imageView != null) {
            imageView.setImageResource(c5585a.m27242n());
        }
        setDefaultMile(c5585a.m27220c());
        TextView textView = this.f28686h;
        if (textView != null) {
            textView.setText(c5585a.m27224d());
        }
        if (!this.f28690l) {
            TextView textView2 = this.f28688j;
            if (textView2 != null) {
                String strM27241m = c5585a.m27241m();
                if (strM27241m == null) {
                    strM27241m = c5585a.m27227e();
                }
                textView2.setText(strM27241m);
            }
            TextView textView3 = this.f28688j;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
        FrameLayout frameLayout = this.f28680b;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        BNCommonProgressView bNCommonProgressView = this.f28689k;
        if (bNCommonProgressView == null) {
            return;
        }
        bNCommonProgressView.setVisibility(0);
    }

    private final int getMileViewWidth() {
        TextView textView = this.f28685g;
        int iM37843a = C7089k.m37843a(textView, String.valueOf(textView != null ? textView.getText() : null)) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_43dp);
        TextView textView2 = this.f28686h;
        return iM37843a + C7089k.m37843a(textView2, String.valueOf(textView2 != null ? textView2.getText() : null));
    }

    private final void initView() {
        this.f28679a = (FrameLayout) findViewById(C4662R.id.bn_rg_main_guide_car_container);
        this.f28680b = (FrameLayout) findViewById(C4662R.id.bn_rg_main_guide_bottom_container);
        this.f28681c = findViewById(C4662R.id.guide_3d_border_container);
        this.f28682d = (TextView) findViewById(C4662R.id.guide_3d_border_tv);
        this.f28683e = findViewById(C4662R.id.guide_3d_default_container);
        this.f28684f = (ImageView) findViewById(C4662R.id.turn_icon);
        this.f28685g = (TextView) findViewById(C4662R.id.guide_3d_default_mile);
        this.f28686h = (TextView) findViewById(C4662R.id.guide_3d_default_unit);
        this.f28687i = (TextView) findViewById(C4662R.id.guide_3d_default_label);
        this.f28688j = (TextView) findViewById(C4662R.id.bn_rg_main_guide_road_tv);
        this.f28689k = (BNCommonProgressView) findViewById(C4662R.id.bn_rg_main_guide_progress_view);
    }

    private final void setDefaultMile(String str) {
        boolean zM93816I = C19606c0.m93816I(str, "现在", false, 2, null);
        TextView textView = this.f28685g;
        if (zM93816I) {
            if (textView != null) {
                textView.setTextSize(0, JarUtils.getResources().getDimension(C4662R.dimen.navi_dimens_30dp));
            }
        } else if (textView != null) {
            textView.setTextSize(0, JarUtils.getResources().getDimension(C4662R.dimen.navi_dimens_40dp));
        }
        TextView textView2 = this.f28685g;
        if (textView2 == null) {
            return;
        }
        textView2.setText(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m30021a(float f10) {
        BNCommonProgressView bNCommonProgressView = this.f28689k;
        if (bNCommonProgressView != null) {
            bNCommonProgressView.setCurProgress(f10);
            bNCommonProgressView.setBackGroundPaintColor(new int[]{Color.parseColor("#33FFFFFF"), Color.parseColor("#00FFFFFF")});
            bNCommonProgressView.setContentPaintColor(new int[]{Color.parseColor("#0000D483"), Color.parseColor("#FF00D483"), Color.parseColor("#FF00D483")});
            bNCommonProgressView.invalidate();
        }
    }

    public final void setCarPointShow(boolean z10) {
        this.f28690l = z10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.RGGuidePanel3DView$a */
    public static final class C6148a {
        public /* synthetic */ C6148a(C15509j c15509j) {
            this();
        }

        private C6148a() {
        }
    }

    public RGGuidePanel3DView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RGGuidePanel3DView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m30023a(boolean z10) {
        this.f28690l = z10;
        View view = this.f28681c;
        if (view == null || view.getVisibility() != 0) {
            FrameLayout frameLayout = this.f28679a;
            if (z10) {
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                TextView textView = this.f28688j;
                if (textView == null) {
                    return;
                }
                textView.setVisibility(8);
                return;
            }
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            TextView textView2 = this.f28688j;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30022a(C5585a c5585a) {
        c5585a.getClass();
        int iM27209u = c5585a.m27209u();
        if (iM27209u == 0) {
            m30018c(c5585a);
        } else if (iM27209u == 1) {
            m30020e(c5585a);
        } else if (iM27209u == 2) {
            m30017b(c5585a);
        }
        m30019d(c5585a);
        m30021a(c5585a.m27208t());
    }
}
