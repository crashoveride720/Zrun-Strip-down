package com.baidu.navisdk.ugc.eventdetails.view;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6488a;
import com.baidu.navisdk.ugc.eventdetails.model.C6492b;
import com.baidu.navisdk.ugc.eventdetails.model.C6493c;
import com.baidu.navisdk.ugc.pictures.previews.ViewOnClickListenerC6531c;
import com.baidu.navisdk.ugc.utils.C6614e;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6501c implements InterfaceC6488a {

    /* JADX INFO: renamed from: A */
    private ViewOnClickListenerC6531c f30425A;

    /* JADX INFO: renamed from: a */
    private View f30426a;

    /* JADX INFO: renamed from: b */
    private ImageView f30427b;

    /* JADX INFO: renamed from: c */
    private TextView f30428c;

    /* JADX INFO: renamed from: d */
    private View f30429d;

    /* JADX INFO: renamed from: e */
    private TextView f30430e;

    /* JADX INFO: renamed from: f */
    private View f30431f;

    /* JADX INFO: renamed from: g */
    private TextView f30432g;

    /* JADX INFO: renamed from: h */
    private TextView f30433h;

    /* JADX INFO: renamed from: i */
    private ImageView f30434i;

    /* JADX INFO: renamed from: j */
    private View f30435j;

    /* JADX INFO: renamed from: k */
    private View f30436k;

    /* JADX INFO: renamed from: l */
    private BNRCEventDetailLabelsView f30437l;

    /* JADX INFO: renamed from: m */
    private View f30438m;

    /* JADX INFO: renamed from: n */
    private TextView f30439n;

    /* JADX INFO: renamed from: o */
    private ImageView f30440o;

    /* JADX INFO: renamed from: p */
    private ViewGroup f30441p;

    /* JADX INFO: renamed from: q */
    private View f30442q;

    /* JADX INFO: renamed from: r */
    private TextView f30443r;

    /* JADX INFO: renamed from: s */
    private ImageView f30444s;

    /* JADX INFO: renamed from: t */
    private View f30445t;

    /* JADX INFO: renamed from: u */
    private TextView f30446u;

    /* JADX INFO: renamed from: v */
    private ImageView f30447v;

    /* JADX INFO: renamed from: w */
    private View f30448w;

    /* JADX INFO: renamed from: x */
    private TextView f30449x;

    /* JADX INFO: renamed from: y */
    private TextView f30450y;

    /* JADX INFO: renamed from: z */
    private View f30451z;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.c$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6501c.this.f30425A == null) {
                C6501c.this.f30425A = new ViewOnClickListenerC6531c(null);
            }
            Object tag = view.getTag(C4662R.id.view_tag_first);
            if (tag == null || !(tag instanceof String)) {
                return;
            }
            C6501c.this.f30425A.m32552a(C4665a.m20958c().m20961b(), (String) tag, 4);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6488a
    /* JADX INFO: renamed from: a */
    public void mo31837a(C6492b c6492b, Context context) {
        boolean z10;
        String str;
        ImageView imageView;
        ImageView imageView2;
        if (c6492b == null) {
            return;
        }
        int i10 = c6492b.f30080a;
        boolean z11 = true;
        if (i10 <= 0 || (imageView2 = this.f30427b) == null) {
            z10 = false;
        } else {
            imageView2.setImageResource(i10);
            z10 = true;
        }
        if (z10 || this.f30427b == null) {
            z11 = z10;
        } else {
            boolean zIsEmpty = TextUtils.isEmpty(c6492b.f30081b);
            ImageView imageView3 = this.f30427b;
            if (zIsEmpty) {
                imageView3.setVisibility(8);
            } else {
                try {
                    imageView3.setVisibility(0);
                    if (context != null) {
                        ImageLoader.with(context).load(c6492b.f30081b).into(this.f30427b);
                    } else {
                        EnumC7268i enumC7268i = EnumC7268i.UGC;
                        if (enumC7268i.m38117c()) {
                            enumC7268i.m38116c("BNTrafficLightPanel", "updateData context == null");
                        }
                        C6614e.m33259a(c6492b.f30082c, this.f30427b, c6492b.f30081b);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    this.f30427b.setVisibility(8);
                    z11 = z10;
                }
            }
            z11 = z10;
        }
        if (z11 && (imageView = this.f30427b) != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            int dimensionPixelSize = (c6492b.f30082c != 4101 && c6492b.f30080a <= 0) ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_18dp) : -2;
            int i11 = dimensionPixelSize;
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(dimensionPixelSize, i11);
            } else {
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = i11;
            }
            this.f30427b.setLayoutParams(layoutParams);
        }
        if (this.f30428c != null) {
            boolean zIsEmpty2 = TextUtils.isEmpty(c6492b.f30083d);
            TextView textView = this.f30428c;
            if (zIsEmpty2) {
                textView.setVisibility(8);
            } else {
                textView.setText(c6492b.f30083d);
            }
        }
        if (this.f30430e != null) {
            boolean zIsEmpty3 = TextUtils.isEmpty(c6492b.f30084e);
            TextView textView2 = this.f30430e;
            if (zIsEmpty3) {
                textView2.setVisibility(8);
                this.f30429d.setVisibility(8);
            } else {
                textView2.setText(c6492b.f30084e);
            }
        }
        ImageView imageView4 = this.f30434i;
        if (imageView4 != null && this.f30435j != null) {
            imageView4.setTag(C4662R.id.view_tag_first, c6492b.f30085f);
            if (TextUtils.isEmpty(c6492b.f30085f)) {
                this.f30435j.setVisibility(8);
            } else {
                ImageLoader.with(context).load(c6492b.f30085f).into(this.f30434i);
                this.f30435j.setVisibility(0);
                this.f30434i.setVisibility(0);
            }
        }
        View view = this.f30431f;
        if (view != null) {
            view.setVisibility(8);
        }
        boolean z12 = c6492b.f30086g;
        ViewGroup viewGroup = this.f30441p;
        if (z12) {
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            View view2 = this.f30442q;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            View view3 = this.f30445t;
            if (view3 != null) {
                view3.setVisibility(4);
            }
            View view4 = this.f30448w;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            TextView textView3 = this.f30449x;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = this.f30450y;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
        } else if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (!TextUtils.isEmpty(c6492b.f30087h) && !TextUtils.isEmpty(c6492b.f30088i)) {
            str = c6492b.f30087h + " · " + c6492b.f30088i;
        } else if (TextUtils.isEmpty(c6492b.f30087h)) {
            str = !TextUtils.isEmpty(c6492b.f30088i) ? c6492b.f30088i : null;
        } else {
            str = c6492b.f30087h;
        }
        if (this.f30432g != null) {
            boolean zIsEmpty4 = TextUtils.isEmpty(str);
            TextView textView5 = this.f30432g;
            if (zIsEmpty4) {
                textView5.setVisibility(8);
            } else {
                textView5.setVisibility(0);
                this.f30432g.setText(str);
            }
        }
        TextView textView6 = this.f30433h;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        BNRCEventDetailLabelsView bNRCEventDetailLabelsView = this.f30437l;
        if (bNRCEventDetailLabelsView != null) {
            boolean zM32015a = bNRCEventDetailLabelsView.m32015a(c6492b.f30090k);
            View view5 = this.f30436k;
            if (view5 != null) {
                view5.setVisibility(zM32015a ? 0 : 8);
            }
        }
        C6493c.d dVar = c6492b.f30091l;
        if (dVar == null) {
            View view6 = this.f30438m;
            if (view6 != null) {
                view6.setVisibility(8);
                return;
            }
            return;
        }
        if (this.f30439n != null) {
            boolean zIsEmpty5 = TextUtils.isEmpty(dVar.f30154a);
            View view7 = this.f30438m;
            if (!zIsEmpty5) {
                if (view7 != null) {
                    view7.setVisibility(0);
                }
                this.f30439n.setText(Html.fromHtml(c6492b.f30091l.f30154a));
            } else if (view7 != null) {
                view7.setVisibility(8);
            }
        }
        if (this.f30440o != null) {
            int iM31987b = c6492b.f30091l.m31987b();
            ImageView imageView5 = this.f30440o;
            if (iM31987b > 0) {
                imageView5.setImageDrawable(C7080b.m37806f(iM31987b));
            } else {
                imageView5.setVisibility(8);
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6488a
    /* JADX INFO: renamed from: b */
    public void mo31838b(View.OnClickListener onClickListener) {
        View view = this.f30451z;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6488a
    public void onDestroy() {
        ViewOnClickListenerC6531c viewOnClickListenerC6531c = this.f30425A;
        if (viewOnClickListenerC6531c != null) {
            viewOnClickListenerC6531c.m32556c();
        }
        C7089k.m37849b(this.f30427b);
        C7089k.m37849b(this.f30440o);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6488a
    /* JADX INFO: renamed from: a */
    public View mo31835a(Context context) {
        View viewInflate = JarUtils.inflate(context, C4662R.layout.nsdk_layout_traffic_light_detail_fixed, null);
        this.f30426a = viewInflate;
        if (viewInflate == null) {
            return null;
        }
        this.f30427b = (ImageView) viewInflate.findViewById(C4662R.id.ic_event_type);
        this.f30428c = (TextView) this.f30426a.findViewById(C4662R.id.tv_event_type);
        this.f30429d = this.f30426a.findViewById(C4662R.id.details_event_type_line);
        this.f30430e = (TextView) this.f30426a.findViewById(C4662R.id.tv_event_time_stamp);
        this.f30431f = this.f30426a.findViewById(C4662R.id.view_avoid_congestion);
        this.f30432g = (TextView) this.f30426a.findViewById(C4662R.id.tv_event_address_and_distance);
        this.f30433h = (TextView) this.f30426a.findViewById(C4662R.id.tv_ugc_details_congestion_time);
        ImageView imageView = (ImageView) this.f30426a.findViewById(C4662R.id.ugc_event_details_realistic_img);
        this.f30434i = imageView;
        imageView.setOnClickListener(new a());
        this.f30435j = this.f30426a.findViewById(C4662R.id.ugc_event_details_realistic_img_container);
        this.f30436k = this.f30426a.findViewById(C4662R.id.ugc_event_details_content_layout);
        this.f30437l = (BNRCEventDetailLabelsView) this.f30426a.findViewById(C4662R.id.ugc_detail_labels_view);
        this.f30438m = this.f30426a.findViewById(C4662R.id.layout_pgc_source);
        this.f30439n = (TextView) this.f30426a.findViewById(C4662R.id.tv_event_reporter_pgc_name);
        this.f30440o = (ImageView) this.f30426a.findViewById(C4662R.id.iv_event_reporter_pgc_icon);
        this.f30441p = (ViewGroup) this.f30426a.findViewById(C4662R.id.nsdk_layout_ugc_useful_new);
        this.f30442q = this.f30426a.findViewById(C4662R.id.view_useful);
        this.f30443r = (TextView) this.f30426a.findViewById(C4662R.id.tv_useful);
        this.f30444s = (ImageView) this.f30426a.findViewById(C4662R.id.iv_useful);
        this.f30445t = this.f30426a.findViewById(C4662R.id.view_useless);
        this.f30446u = (TextView) this.f30426a.findViewById(C4662R.id.tv_useless);
        this.f30447v = (ImageView) this.f30426a.findViewById(C4662R.id.iv_useless);
        this.f30448w = this.f30426a.findViewById(C4662R.id.btn_container_new);
        this.f30449x = (TextView) this.f30426a.findViewById(C4662R.id.report_open);
        this.f30450y = (TextView) this.f30426a.findViewById(C4662R.id.try_to_avoid);
        this.f30451z = this.f30426a.findViewById(C4662R.id.ugc_detail_close_icon);
        return this.f30426a;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6488a
    /* JADX INFO: renamed from: a */
    public void mo31836a(View.OnClickListener onClickListener) {
        TextView textView = this.f30450y;
        if (textView != null) {
            if (onClickListener == null) {
                View view = this.f30448w;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            textView.setOnClickListener(onClickListener);
        }
    }
}
