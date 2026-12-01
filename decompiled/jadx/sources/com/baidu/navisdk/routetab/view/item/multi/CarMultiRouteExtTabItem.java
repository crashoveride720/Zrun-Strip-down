package com.baidu.navisdk.routetab.view.item.multi;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.widget.BNHorizontalForbidScrollView;
import com.baidu.navisdk.routetab.data.C6413a;
import com.baidu.navisdk.routetab.view.item.RouteTabItem;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.AbstractC8236i;
import com.zijun.voicelib.llm.LlmConfig;
import p327f9.InterfaceC13632f;

/* JADX INFO: loaded from: classes2.dex */
public class CarMultiRouteExtTabItem extends MultiRouteTabItem {

    /* JADX INFO: renamed from: A */
    private RelativeLayout f29624A;

    /* JADX INFO: renamed from: B */
    private RelativeLayout f29625B;

    /* JADX INFO: renamed from: C */
    private LinearLayout f29626C;

    /* JADX INFO: renamed from: D */
    private RelativeLayout f29627D;

    /* JADX INFO: renamed from: E */
    private LinearLayout f29628E;

    /* JADX INFO: renamed from: F */
    private TextView f29629F;

    /* JADX INFO: renamed from: G */
    private BNHorizontalForbidScrollView f29630G;

    /* JADX INFO: renamed from: w */
    private int f29631w;

    /* JADX INFO: renamed from: x */
    private int f29632x;

    /* JADX INFO: renamed from: y */
    private C6413a f29633y;

    /* JADX INFO: renamed from: z */
    private LinearLayout f29634z;

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.item.multi.CarMultiRouteExtTabItem$a */
    public class C6422a extends AbstractC8236i<Bitmap> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f29635a;

        public C6422a(Context context) {
            this.f29635a = context;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(Bitmap bitmap, GlideAnimation<? super Bitmap> glideAnimation) {
            if (bitmap == null) {
                ((RouteTabItem) CarMultiRouteExtTabItem.this).f29609g.setCompoundDrawables(null, null, null, null);
                ((RouteTabItem) CarMultiRouteExtTabItem.this).f29609g.invalidate();
                return;
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f29635a.getResources(), bitmap);
            int iMin = Math.min(bitmap.getHeight(), ScreenUtil.getInstance().dip2px(9));
            bitmapDrawable.setBounds(0, 0, (bitmap.getWidth() * iMin) / bitmap.getHeight(), iMin);
            bitmapDrawable.setColorFilter(((RouteTabItem) CarMultiRouteExtTabItem.this).f29609g.isSelected() ? new PorterDuffColorFilter(Color.parseColor("#3377FF"), PorterDuff.Mode.SRC_ATOP) : new PorterDuffColorFilter(Color.parseColor("#11131A"), PorterDuff.Mode.SRC_ATOP));
            ((RouteTabItem) CarMultiRouteExtTabItem.this).f29609g.setCompoundDrawables(bitmapDrawable, null, null, null);
            ((RouteTabItem) CarMultiRouteExtTabItem.this).f29609g.invalidate();
        }

        @Override // com.bumptech.glide.request.target.Target
        public abstract /* synthetic */ void onResourceReady(Object obj, InterfaceC13632f interfaceC13632f);
    }

    public CarMultiRouteExtTabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29631w = 0;
        this.f29632x = 4;
    }

    /* JADX INFO: renamed from: f */
    private void m31305f() {
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (!TextUtils.isEmpty(this.f29633y.m31247b()) && contextM20959a != null) {
            ComponentCallbacks2C8200b.m43549u(C4665a.m20958c().m20959a()).load(this.f29633y.m31247b()).asBitmap().into(new C6422a(contextM20959a));
        } else {
            this.f29609g.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f29609g.invalidate();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m31306g() {
        C6413a c6413a;
        if (this.f29629F == null || (c6413a = this.f29633y) == null || TextUtils.isEmpty(c6413a.m31246a())) {
            return;
        }
        this.f29629F.setText(this.f29633y.m31246a());
    }

    private int getTabItemPadding() {
        ScreenUtil screenUtil;
        int i10;
        if (isSelected()) {
            screenUtil = ScreenUtil.getInstance();
            i10 = 14;
        } else {
            screenUtil = ScreenUtil.getInstance();
            i10 = 9;
        }
        return screenUtil.dip2px(i10);
    }

    private int getTagIconWidth() {
        ImageView imageView = this.f29612j;
        return (imageView == null || imageView.getWidth() == 0) ? ScreenUtil.getInstance().dip2px(12) : this.f29612j.getWidth() + ScreenUtil.getInstance().dip2px(6);
    }

    /* JADX INFO: renamed from: h */
    private void m31307h() {
        C6413a c6413a = this.f29633y;
        if (c6413a != null) {
            if (this.f29607e != null && !TextUtils.isEmpty(c6413a.m31248c())) {
                this.f29607e.setText(this.f29633y.m31248c());
                boolean zEquals = "taxi".equals(this.f29633y.m31251f());
                TextView textView = this.f29607e;
                if (zEquals) {
                    textView.setTextColor(Color.parseColor("#FF6E52"));
                } else {
                    boolean zIsSelected = textView.isSelected();
                    TextView textView2 = this.f29607e;
                    if (zIsSelected) {
                        textView2.setTextColor(Color.parseColor("#3377FF"));
                    } else {
                        textView2.setTextColor(Color.parseColor("#11131A"));
                    }
                }
            }
            if (this.f29609g != null) {
                boolean zIsEmpty = TextUtils.isEmpty(this.f29633y.m31249d());
                TextView textView3 = this.f29609g;
                if (zIsEmpty) {
                    textView3.setVisibility(8);
                    return;
                }
                textView3.setVisibility(0);
                this.f29609g.setText(this.f29633y.m31249d());
                m31305f();
            }
        }
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public void mo31282a(boolean z10, int i10, float f10) {
        super.mo31282a(z10, i10, f10);
        this.f29612j.setVisibility(8);
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            TextView textView = this.f29606d;
            if (z10) {
                textView.setBackgroundResource(getTextBackgroundDrawable());
            } else {
                textView.setBackgroundResource(C4662R.drawable.nsdk_drawable_time_text_normal);
            }
        }
        TextView textView2 = this.f29609g;
        if (textView2 != null) {
            textView2.setSelected(z10);
        }
        TextView textView3 = this.f29607e;
        if (textView3 != null) {
            textView3.setSelected(z10);
        }
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem
    /* JADX INFO: renamed from: b */
    public int mo31309b(String str) {
        float tabItemPadding;
        int iDip2px;
        ImageView imageView;
        float fMeasureText = this.f29606d.getPaint().measureText(TextUtils.isEmpty(str) ? "" : str);
        if (this.f29606d == null) {
            return super.mo31309b(str);
        }
        if (isSelected() && (imageView = this.f29612j) != null && imageView.getVisibility() == 0) {
            tabItemPadding = fMeasureText + getTabItemPadding();
            iDip2px = getTagIconWidth();
        } else {
            tabItemPadding = fMeasureText + getTabItemPadding();
            iDip2px = ScreenUtil.getInstance().dip2px(2);
        }
        return (int) (tabItemPadding + iDip2px);
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem
    /* JADX INFO: renamed from: e */
    public void mo31310e() {
        if (isSelected()) {
            setPadding(ScreenUtil.getInstance().dip2px(7), ScreenUtil.getInstance().dip2px(5), ScreenUtil.getInstance().dip2px(7), ScreenUtil.getInstance().dip2px(5));
        } else {
            setPadding(ScreenUtil.getInstance().dip2px(7), ScreenUtil.getInstance().dip2px(5), ScreenUtil.getInstance().dip2px(2), ScreenUtil.getInstance().dip2px(5));
        }
    }

    public int getExtTabLayoutType() {
        return this.f29631w;
    }

    public int getExtTabState() {
        return this.f29632x;
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    public String getTAG() {
        return "CarMultiRouteExtTabItem";
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem
    public int getTabBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_tab_selected_bg;
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public int getTextBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_car_time_text_pressed;
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    public void initView() {
        super.initView();
        setGravity(16);
        this.f29634z = (LinearLayout) findViewById(C4662R.id.route_tab_loading_layout);
        this.f29624A = (RelativeLayout) findViewById(C4662R.id.route_tab_loading_expand_layout);
        this.f29625B = (RelativeLayout) findViewById(C4662R.id.route_tab_loading_hide_layout);
        this.f29626C = (LinearLayout) findViewById(C4662R.id.route_tab_retry_layout);
        this.f29627D = (RelativeLayout) findViewById(C4662R.id.route_tab_retry_hide_layout);
        this.f29628E = (LinearLayout) findViewById(C4662R.id.route_tab_retry_expend_layout);
        this.f29630G = (BNHorizontalForbidScrollView) findViewById(C4662R.id.route_tab_item_describe_layout);
        this.f29629F = (TextView) findViewById(C4662R.id.route_tab_item_describe_tv);
        this.f29612j.setVisibility(8);
    }

    public CarMultiRouteExtTabItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f29631w = 0;
        this.f29632x = 4;
    }

    @Override // com.baidu.navisdk.routetab.view.item.multi.MultiRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public int mo31274a() {
        return C4662R.layout.nsdk_layout_car_multi_route_ext_tabs_item;
    }

    /* JADX INFO: renamed from: a */
    public void m31308a(C6413a c6413a, boolean z10) {
        if (c6413a == null) {
            return;
        }
        this.f29633y = c6413a;
        m31300a(z10);
        m31307h();
        m31306g();
    }

    /* JADX INFO: renamed from: a */
    private void m31300a(boolean z10) {
        C6413a c6413a;
        if (this.f29606d == null || (c6413a = this.f29633y) == null || TextUtils.isEmpty(c6413a.m31250e())) {
            return;
        }
        this.f29606d.setText(this.f29633y.m31250e());
        TextView textView = this.f29606d;
        if (z10) {
            textView.setTextSize(1, 17.0f);
        } else {
            textView.setTextSize(1, 18.0f);
        }
    }
}
