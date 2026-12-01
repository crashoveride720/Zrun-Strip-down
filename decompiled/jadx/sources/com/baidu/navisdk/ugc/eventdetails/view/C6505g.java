package com.baidu.navisdk.ugc.eventdetails.view;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.C0724d;
import androidx.constraintlayout.widget.ConstraintLayout;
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

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.g */
/* JADX INFO: loaded from: classes2.dex */
public class C6505g implements InterfaceC6488a {

    /* JADX INFO: renamed from: A */
    private ViewOnClickListenerC6531c f30523A;

    /* JADX INFO: renamed from: a */
    private View f30524a;

    /* JADX INFO: renamed from: b */
    private ConstraintLayout f30525b;

    /* JADX INFO: renamed from: c */
    private ImageView f30526c;

    /* JADX INFO: renamed from: d */
    private TextView f30527d;

    /* JADX INFO: renamed from: e */
    private TextView f30528e;

    /* JADX INFO: renamed from: f */
    private View f30529f;

    /* JADX INFO: renamed from: g */
    private TextView f30530g;

    /* JADX INFO: renamed from: h */
    private TextView f30531h;

    /* JADX INFO: renamed from: i */
    private ImageView f30532i;

    /* JADX INFO: renamed from: j */
    private View f30533j;

    /* JADX INFO: renamed from: k */
    private View f30534k;

    /* JADX INFO: renamed from: l */
    private BNRCEventDetailLabelsView f30535l;

    /* JADX INFO: renamed from: m */
    private View f30536m;

    /* JADX INFO: renamed from: n */
    private TextView f30537n;

    /* JADX INFO: renamed from: o */
    private ImageView f30538o;

    /* JADX INFO: renamed from: p */
    private ViewGroup f30539p;

    /* JADX INFO: renamed from: q */
    private View f30540q;

    /* JADX INFO: renamed from: r */
    private TextView f30541r;

    /* JADX INFO: renamed from: s */
    private ImageView f30542s;

    /* JADX INFO: renamed from: t */
    private View f30543t;

    /* JADX INFO: renamed from: u */
    private TextView f30544u;

    /* JADX INFO: renamed from: v */
    private ImageView f30545v;

    /* JADX INFO: renamed from: w */
    private View f30546w;

    /* JADX INFO: renamed from: x */
    private TextView f30547x;

    /* JADX INFO: renamed from: y */
    private TextView f30548y;

    /* JADX INFO: renamed from: z */
    private View f30549z;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.g$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6505g.this.f30523A == null) {
                C6505g.this.f30523A = new ViewOnClickListenerC6531c(null);
            }
            Object tag = view.getTag(C4662R.id.view_tag_first);
            if (tag == null || !(tag instanceof String)) {
                return;
            }
            C6505g.this.f30523A.m32552a(C4665a.m20958c().m20961b(), (String) tag, 4);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6488a
    /* JADX INFO: renamed from: a */
    public void mo31837a(C6492b c6492b, Context context) {
        String str;
        ImageView imageView;
        if (c6492b == null) {
            return;
        }
        int i10 = c6492b.f30080a;
        if (i10 > 0 && (imageView = this.f30526c) != null) {
            imageView.setImageResource(i10);
        } else if (this.f30526c != null) {
            boolean zIsEmpty = TextUtils.isEmpty(c6492b.f30081b);
            ImageView imageView2 = this.f30526c;
            if (zIsEmpty) {
                imageView2.setVisibility(8);
                m32275a();
            } else {
                try {
                    imageView2.setVisibility(0);
                    if (context != null) {
                        ImageLoader.with(context).load(c6492b.f30081b).into(this.f30526c);
                    } else {
                        EnumC7268i enumC7268i = EnumC7268i.UGC;
                        if (enumC7268i.m38117c()) {
                            enumC7268i.m38116c("BNUgcFixedPanel", "updateData context == null");
                        }
                        C6614e.m33259a(c6492b.f30082c, this.f30526c, c6492b.f30081b);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    this.f30526c.setVisibility(8);
                    m32275a();
                }
            }
        }
        if (this.f30527d != null) {
            boolean zIsEmpty2 = TextUtils.isEmpty(c6492b.f30083d);
            TextView textView = this.f30527d;
            if (zIsEmpty2) {
                textView.setVisibility(8);
            } else {
                textView.setText(c6492b.f30083d);
            }
        }
        if (this.f30528e != null) {
            boolean zIsEmpty3 = TextUtils.isEmpty(c6492b.f30084e);
            TextView textView2 = this.f30528e;
            if (zIsEmpty3) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(c6492b.f30084e);
            }
        }
        ImageView imageView3 = this.f30532i;
        if (imageView3 != null && this.f30533j != null) {
            imageView3.setTag(C4662R.id.view_tag_first, c6492b.f30085f);
            if (TextUtils.isEmpty(c6492b.f30085f)) {
                this.f30533j.setVisibility(8);
            } else {
                ImageLoader.with(context).load(c6492b.f30085f).into(this.f30532i);
                this.f30533j.setVisibility(0);
                this.f30532i.setVisibility(0);
            }
        }
        View view = this.f30529f;
        if (view != null) {
            view.setVisibility(8);
        }
        boolean z10 = c6492b.f30086g;
        ViewGroup viewGroup = this.f30539p;
        if (z10) {
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            View view2 = this.f30540q;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            View view3 = this.f30543t;
            if (view3 != null) {
                view3.setVisibility(4);
            }
            View view4 = this.f30546w;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            TextView textView3 = this.f30547x;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = this.f30548y;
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
        if (this.f30530g != null) {
            boolean zIsEmpty4 = TextUtils.isEmpty(str);
            TextView textView5 = this.f30530g;
            if (zIsEmpty4) {
                textView5.setVisibility(8);
            } else {
                textView5.setVisibility(0);
                this.f30530g.setText(str);
            }
        }
        TextView textView6 = this.f30531h;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        BNRCEventDetailLabelsView bNRCEventDetailLabelsView = this.f30535l;
        if (bNRCEventDetailLabelsView != null) {
            boolean zM32015a = bNRCEventDetailLabelsView.m32015a(c6492b.f30090k);
            View view5 = this.f30534k;
            if (view5 != null) {
                view5.setVisibility(zM32015a ? 0 : 8);
            }
        }
        C6493c.d dVar = c6492b.f30091l;
        if (dVar == null) {
            View view6 = this.f30536m;
            if (view6 != null) {
                view6.setVisibility(8);
                return;
            }
            return;
        }
        if (this.f30537n != null) {
            boolean zIsEmpty5 = TextUtils.isEmpty(dVar.f30154a);
            View view7 = this.f30536m;
            if (!zIsEmpty5) {
                if (view7 != null) {
                    view7.setVisibility(0);
                }
                this.f30537n.setText(Html.fromHtml(c6492b.f30091l.f30154a));
            } else if (view7 != null) {
                view7.setVisibility(8);
            }
        }
        if (this.f30538o != null) {
            int iM31987b = c6492b.f30091l.m31987b();
            ImageView imageView4 = this.f30538o;
            if (iM31987b > 0) {
                imageView4.setImageDrawable(C7080b.m37806f(iM31987b));
            } else {
                imageView4.setVisibility(8);
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6488a
    /* JADX INFO: renamed from: b */
    public void mo31838b(View.OnClickListener onClickListener) {
        View view = this.f30549z;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6488a
    public void onDestroy() {
        ViewOnClickListenerC6531c viewOnClickListenerC6531c = this.f30523A;
        if (viewOnClickListenerC6531c != null) {
            viewOnClickListenerC6531c.m32556c();
        }
        C7089k.m37849b(this.f30526c);
        C7089k.m37849b(this.f30538o);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6488a
    /* JADX INFO: renamed from: a */
    public View mo31835a(Context context) {
        View viewInflate = JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_detail_outline_fixed, null);
        this.f30524a = viewInflate;
        if (viewInflate == null) {
            return null;
        }
        this.f30525b = (ConstraintLayout) viewInflate.findViewById(C4662R.id.layout_event_type);
        this.f30526c = (ImageView) this.f30524a.findViewById(C4662R.id.ic_event_type);
        this.f30527d = (TextView) this.f30524a.findViewById(C4662R.id.tv_event_type);
        this.f30528e = (TextView) this.f30524a.findViewById(C4662R.id.tv_event_time_stamp);
        this.f30529f = this.f30524a.findViewById(C4662R.id.view_avoid_congestion);
        this.f30530g = (TextView) this.f30524a.findViewById(C4662R.id.tv_event_address_and_distance);
        this.f30531h = (TextView) this.f30524a.findViewById(C4662R.id.tv_ugc_details_congestion_time);
        ImageView imageView = (ImageView) this.f30524a.findViewById(C4662R.id.ugc_event_details_realistic_img);
        this.f30532i = imageView;
        imageView.setOnClickListener(new a());
        this.f30533j = this.f30524a.findViewById(C4662R.id.ugc_event_details_realistic_img_container);
        this.f30534k = this.f30524a.findViewById(C4662R.id.ugc_event_details_content_layout);
        this.f30535l = (BNRCEventDetailLabelsView) this.f30524a.findViewById(C4662R.id.ugc_detail_labels_view);
        this.f30536m = this.f30524a.findViewById(C4662R.id.layout_pgc_source);
        this.f30537n = (TextView) this.f30524a.findViewById(C4662R.id.tv_event_reporter_pgc_name);
        this.f30538o = (ImageView) this.f30524a.findViewById(C4662R.id.iv_event_reporter_pgc_icon);
        this.f30539p = (ViewGroup) this.f30524a.findViewById(C4662R.id.nsdk_layout_ugc_useful_new);
        this.f30540q = this.f30524a.findViewById(C4662R.id.view_useful);
        this.f30541r = (TextView) this.f30524a.findViewById(C4662R.id.tv_useful);
        this.f30542s = (ImageView) this.f30524a.findViewById(C4662R.id.iv_useful);
        this.f30543t = this.f30524a.findViewById(C4662R.id.view_useless);
        this.f30544u = (TextView) this.f30524a.findViewById(C4662R.id.tv_useless);
        this.f30545v = (ImageView) this.f30524a.findViewById(C4662R.id.iv_useless);
        this.f30546w = this.f30524a.findViewById(C4662R.id.btn_container_new);
        this.f30547x = (TextView) this.f30524a.findViewById(C4662R.id.report_open);
        this.f30548y = (TextView) this.f30524a.findViewById(C4662R.id.try_to_avoid);
        this.f30549z = this.f30524a.findViewById(C4662R.id.ugc_detail_close_icon);
        return this.f30524a;
    }

    /* JADX INFO: renamed from: a */
    private void m32275a() {
        C0724d c0724d = new C0724d();
        c0724d.m3609o(this.f30525b);
        c0724d.m3612r(this.f30527d.getId(), 1, 0, 1);
        c0724d.m3604i(this.f30525b);
        ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) this.f30527d.getLayoutParams();
        c0718b.setMarginStart(0);
        c0718b.setMargins(0, 0, 0, 0);
        this.f30527d.setLayoutParams(c0718b);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6488a
    /* JADX INFO: renamed from: a */
    public void mo31836a(View.OnClickListener onClickListener) {
        TextView textView = this.f30548y;
        if (textView != null) {
            if (onClickListener == null) {
                View view = this.f30546w;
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
