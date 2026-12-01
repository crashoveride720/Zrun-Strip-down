package com.baidu.navisdk.routetab.view.item.vertical;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.routetab.data.C6413a;
import com.baidu.navisdk.routetab.view.item.RouteTabItem;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.AbstractC8236i;
import p327f9.InterfaceC13632f;

/* JADX INFO: loaded from: classes2.dex */
public class CarRouteExtTabVerticalItem extends SingleRouteTabVerticalItem {

    /* JADX INFO: renamed from: A */
    private LinearLayout f29644A;

    /* JADX INFO: renamed from: B */
    private LinearLayout f29645B;

    /* JADX INFO: renamed from: C */
    private TextView f29646C;

    /* JADX INFO: renamed from: x */
    private int f29647x;

    /* JADX INFO: renamed from: y */
    private int f29648y;

    /* JADX INFO: renamed from: z */
    private C6413a f29649z;

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.item.vertical.CarRouteExtTabVerticalItem$a */
    public class C6423a extends AbstractC8236i<Bitmap> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f29650a;

        public C6423a(Context context) {
            this.f29650a = context;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(Bitmap bitmap, GlideAnimation<? super Bitmap> glideAnimation) {
            if (bitmap == null) {
                ((RouteTabItem) CarRouteExtTabVerticalItem.this).f29609g.setCompoundDrawables(null, null, null, null);
                ((RouteTabItem) CarRouteExtTabVerticalItem.this).f29609g.invalidate();
                return;
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f29650a.getResources(), bitmap);
            int iMin = Math.min(bitmap.getHeight(), ScreenUtil.getInstance().dip2px(9));
            bitmapDrawable.setBounds(0, 0, (bitmap.getWidth() * iMin) / bitmap.getHeight(), iMin);
            bitmapDrawable.setColorFilter(((RouteTabItem) CarRouteExtTabVerticalItem.this).f29609g.isSelected() ? new PorterDuffColorFilter(Color.parseColor("#3377FF"), PorterDuff.Mode.SRC_ATOP) : new PorterDuffColorFilter(Color.parseColor("#11131A"), PorterDuff.Mode.SRC_ATOP));
            ((RouteTabItem) CarRouteExtTabVerticalItem.this).f29609g.setCompoundDrawables(bitmapDrawable, null, null, null);
            ((RouteTabItem) CarRouteExtTabVerticalItem.this).f29609g.invalidate();
        }

        @Override // com.bumptech.glide.request.target.Target
        public abstract /* synthetic */ void onResourceReady(Object obj, InterfaceC13632f interfaceC13632f);
    }

    public CarRouteExtTabVerticalItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29647x = 0;
        this.f29648y = 4;
    }

    /* JADX INFO: renamed from: a */
    private void m31319a(boolean z10) {
        C6413a c6413a;
        if (this.f29606d == null || (c6413a = this.f29649z) == null || TextUtils.isEmpty(c6413a.m31250e())) {
            return;
        }
        this.f29606d.setText(this.f29649z.m31250e());
    }

    /* JADX INFO: renamed from: e */
    private void m31324e() {
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (!TextUtils.isEmpty(this.f29649z.m31247b()) && contextM20959a != null) {
            ComponentCallbacks2C8200b.m43549u(C4665a.m20958c().m20959a()).load(this.f29649z.m31247b()).asBitmap().into(new C6423a(contextM20959a));
        } else {
            this.f29609g.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f29609g.invalidate();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m31325f() {
        C6413a c6413a;
        if (this.f29646C == null || (c6413a = this.f29649z) == null || TextUtils.isEmpty(c6413a.m31246a())) {
            return;
        }
        this.f29646C.setText(this.f29649z.m31246a());
    }

    /* JADX INFO: renamed from: g */
    private void m31326g() {
        C6413a c6413a = this.f29649z;
        if (c6413a != null) {
            if (this.f29607e != null && !TextUtils.isEmpty(c6413a.m31248c())) {
                this.f29607e.setText(this.f29649z.m31248c());
                boolean zEquals = "taxi".equals(this.f29649z.m31251f());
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
                boolean zIsEmpty = TextUtils.isEmpty(this.f29649z.m31249d());
                TextView textView3 = this.f29609g;
                if (zIsEmpty) {
                    textView3.setVisibility(8);
                    return;
                }
                textView3.setVisibility(0);
                this.f29609g.setText(this.f29649z.m31249d());
                m31324e();
            }
        }
    }

    public int getExtTabLayoutType() {
        return this.f29647x;
    }

    public int getExtTabState() {
        return this.f29648y;
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    public String getTAG() {
        return "CarRouteExtTabVerticalItem";
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem
    public int getTabBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_tab_vertical_selected_bg;
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public int getTextBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_car_time_text_pressed;
    }

    @Override // com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    public void initView() {
        super.initView();
        this.f29644A = (LinearLayout) findViewById(C4662R.id.route_tab_loading_layout);
        this.f29645B = (LinearLayout) findViewById(C4662R.id.route_tab_retry_layout);
        this.f29646C = (TextView) findViewById(C4662R.id.route_tab_item_describe_tv);
    }

    public CarRouteExtTabVerticalItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f29647x = 0;
        this.f29648y = 4;
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public int mo31274a() {
        return C4662R.layout.nsdk_layout_car_route_ext_tabs_vertical_item;
    }

    /* JADX INFO: renamed from: a */
    public void m31327a(C6413a c6413a, boolean z10) {
        if (c6413a == null) {
            return;
        }
        this.f29649z = c6413a;
        m31319a(z10);
        m31326g();
        m31325f();
        m31317d();
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public void mo31282a(boolean z10, int i10, float f10) {
        super.mo31282a(z10, i10, f10);
        TextView textView = this.f29609g;
        if (textView != null) {
            textView.setSelected(z10);
        }
        TextView textView2 = this.f29607e;
        if (textView2 != null) {
            textView2.setSelected(z10);
        }
    }
}
