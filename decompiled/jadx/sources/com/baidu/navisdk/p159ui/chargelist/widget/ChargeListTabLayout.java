package com.baidu.navisdk.p159ui.chargelist.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.config.ImageDiskCacheStrategy;
import com.baidu.navisdk.model.datastruct.chargestation.C4881e;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import com.bumptech.glide.request.target.AbstractC8230c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p327f9.InterfaceC13632f;
import p510o8.AbstractC16711j;

/* JADX INFO: loaded from: classes3.dex */
public final class ChargeListTabLayout extends BNRelativeLayout {

    /* JADX INFO: renamed from: a */
    private RelativeLayout f31629a;

    /* JADX INFO: renamed from: b */
    private ImageView f31630b;

    /* JADX INFO: renamed from: c */
    private TextView f31631c;

    /* JADX INFO: renamed from: d */
    private TextView f31632d;

    /* JADX INFO: renamed from: e */
    private TextView f31633e;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.widget.ChargeListTabLayout$a */
    public static final class C6685a extends AbstractC8230c<Drawable> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f31634a;

        public C6685a(View view) {
            this.f31634a = view;
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadCleared(Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public abstract /* synthetic */ void onResourceReady(Object obj, InterfaceC13632f interfaceC13632f);
    }

    public /* synthetic */ ChargeListTabLayout(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m33708a(C4881e c4881e, boolean z10) {
        c4881e.getClass();
        RelativeLayout relativeLayout = this.f31629a;
        TextView textView = null;
        if (relativeLayout == null) {
            C15526s.m79949m("mContainerLayout");
            relativeLayout = null;
        }
        m33706a(relativeLayout, m33703a(c4881e.m22193c()));
        ImageView imageView = this.f31630b;
        if (imageView == null) {
            C15526s.m79949m("mBatteryImg");
            imageView = null;
        }
        m33707a(imageView, m33704a(c4881e.m22193c(), c4881e.m22192b()));
        TextView textView2 = this.f31631c;
        if (textView2 == null) {
            C15526s.m79949m("mChargeInfoTitle");
            textView2 = null;
        }
        textView2.setText(Html.fromHtml(c4881e.m22034a()));
        TextView textView3 = this.f31632d;
        if (textView3 == null) {
            C15526s.m79949m("mChargeInfoDes");
            textView3 = null;
        }
        textView3.setText(Html.fromHtml(c4881e.m22194d()));
        TextView textView4 = this.f31633e;
        if (textView4 == null) {
            C15526s.m79949m("mChargeInfoMore");
        } else {
            textView = textView4;
        }
        textView.setVisibility(z10 ? 8 : 0);
    }

    public final void setContainerClickListener(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        RelativeLayout relativeLayout = this.f31629a;
        if (relativeLayout == null) {
            C15526s.m79949m("mContainerLayout");
            relativeLayout = null;
        }
        relativeLayout.setOnClickListener(onClickListener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargeListTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargeListTabLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChargeListTabLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        m33705a(context);
    }

    /* JADX INFO: renamed from: a */
    private final void m33705a(Context context) {
        LayoutInflater.from(context).inflate(C4662R.layout.bnav_layout_charge_list_tab, (ViewGroup) this, true);
        View viewFindViewById = findViewById(C4662R.id.charge_list_tab_container);
        viewFindViewById.getClass();
        this.f31629a = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(C4662R.id.charge_list_tab_battery);
        viewFindViewById2.getClass();
        this.f31630b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(C4662R.id.charge_list_tab_info_title);
        viewFindViewById3.getClass();
        this.f31631c = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(C4662R.id.charge_list_tab_info_des);
        viewFindViewById4.getClass();
        this.f31632d = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(C4662R.id.charge_list_tab_more);
        viewFindViewById5.getClass();
        this.f31633e = (TextView) viewFindViewById5;
    }

    /* JADX INFO: renamed from: a */
    private final String m33703a(int i10) {
        if (i10 != 2) {
            return i10 != 3 ? "https://lbsnavi.cdn.bcebos.com/base/online/20211229113452/nsdk_ne_bottom_tip_green_bg.png" : "https://lbsnavi.cdn.bcebos.com/base/online/20211215102009/nsdk_ne_bottom_tip_bg_red.png";
        }
        return "https://lbsnavi.cdn.bcebos.com/base/online/20211215102025/nsdk_ne_bottom_tip_bg_yellow.png";
    }

    /* JADX INFO: renamed from: a */
    private final void m33706a(View view, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        ComponentCallbacks2C8200b.m43549u(getContext()).m43646o(str).m71613g(AbstractC16711j.f86786d).m43603A0(new C6685a(view));
    }

    /* JADX INFO: renamed from: a */
    private final void m33707a(ImageView imageView, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        ImageLoader.with(getContext()).load(str).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).into(imageView);
    }

    /* JADX INFO: renamed from: a */
    private final String m33704a(int i10, int i11) {
        return C5044f.m23195c().f24106R.m23138a(i11).m23140a(i10);
    }
}
