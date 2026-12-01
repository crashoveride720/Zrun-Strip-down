package com.baidu.navisdk.ugc.eventdetails.view;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.ugc.eventdetails.control.C6482a;
import com.baidu.navisdk.ugc.eventdetails.model.C6491a;
import com.baidu.navisdk.ugc.eventdetails.model.C6493c;
import com.baidu.navisdk.ugc.pictures.previews.ViewOnClickListenerC6530b;
import com.baidu.navisdk.ugc.pictures.show.UgcDetailShowPicLayout;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.view.d */
/* JADX INFO: loaded from: classes2.dex */
public class C6502d extends AbstractViewOnClickListenerC6500b implements UgcDetailShowPicLayout.InterfaceC6532a {

    /* JADX INFO: renamed from: A0 */
    private UgcDetailShowPicLayout f30453A0;

    /* JADX INFO: renamed from: B0 */
    private ViewOnClickListenerC6530b f30454B0;

    /* JADX INFO: renamed from: x0 */
    private View f30455x0;

    /* JADX INFO: renamed from: y0 */
    private View f30456y0;

    /* JADX INFO: renamed from: z0 */
    private View f30457z0;

    public C6502d(Context context, int i10, C6491a c6491a, C6482a c6482a) {
        super(context, i10, c6491a, c6482a);
        C7411b.m39083r().m39087a("e.1.7", m32227t() + "", c6491a.m31867f() + "", null);
    }

    /* JADX INFO: renamed from: u */
    private void m32223u() {
        if (this.f30453A0 != null) {
            String[] strArr = this.f30350a.m31779k().f30112U;
            if (strArr == null || strArr.length == 0) {
                this.f30453A0.setVisibility(8);
                return;
            }
            this.f30453A0.m32559b(ScreenUtil.getInstance().getWidthPixels());
            this.f30453A0.setListener(this);
            this.f30453A0.setVisibility(0);
            this.f30453A0.m32560a(strArr);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m32224v() {
        int iM31868g = this.f30383q0.m31868g();
        if (iM31868g == 0) {
            View view = this.f30455x0;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (iM31868g == 1) {
            View view2 = this.f30456y0;
            if (view2 != null) {
                view2.setOnClickListener(this);
            }
            View view3 = this.f30457z0;
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        if (iM31868g == 2) {
            View view4 = this.f30457z0;
            if (view4 != null) {
                view4.setOnClickListener(this);
            }
            View view5 = this.f30456y0;
            if (view5 != null) {
                view5.setVisibility(8);
                return;
            }
            return;
        }
        if (iM31868g != 3) {
            return;
        }
        View view6 = this.f30456y0;
        if (view6 != null) {
            view6.setOnClickListener(this);
        }
        View view7 = this.f30457z0;
        if (view7 != null) {
            view7.setOnClickListener(this);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m32225w() {
        ViewGroup.LayoutParams layoutParams;
        int i10;
        Spanned spannedFromHtml = null;
        boolean z10 = false;
        boolean z11 = false;
        for (C6493c.d dVar : this.f30350a.m31779k().m31886B()) {
            if (dVar != null && !dVar.m31988c() && ((i10 = dVar.f30155b) == 0 || i10 == 1)) {
                spannedFromHtml = Html.fromHtml(dVar.f30154a);
                if (this.f30334K != null) {
                    boolean zIsEmpty = TextUtils.isEmpty(spannedFromHtml);
                    TextView textView = this.f30334K;
                    if (zIsEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(spannedFromHtml);
                    }
                }
                TextView textView2 = this.f30334K;
                if (textView2 != null && textView2.getVisibility() == 0) {
                    ImageView imageView = this.f30335L;
                    if (imageView != null && dVar.f30155b == 1) {
                        imageView.setVisibility(0);
                        this.f30335L.setImageDrawable(C7080b.m37806f(dVar.m31987b()));
                        z10 = true;
                    }
                    if (this.f30336M != null && !TextUtils.isEmpty(dVar.f30156c)) {
                        this.f30336M.setText(Html.fromHtml(dVar.f30156c));
                        this.f30336M.setVisibility(0);
                        z11 = true;
                    }
                }
            }
        }
        TextView textView3 = this.f30334K;
        if (textView3 == null || textView3.getVisibility() == 0) {
            if (z10 || z11 || spannedFromHtml == null || TextUtils.isEmpty(spannedFromHtml) || spannedFromHtml.length() >= 16) {
                if (z10 || !z11 || spannedFromHtml == null || TextUtils.isEmpty(spannedFromHtml) || spannedFromHtml.length() >= 12) {
                    if (!z10 || z11 || spannedFromHtml == null || TextUtils.isEmpty(spannedFromHtml) || spannedFromHtml.length() >= 12) {
                        View view = this.f30352b;
                        int measuredWidth = ((view != null ? view.getMeasuredWidth() : 0) - this.f30333J.getPaddingLeft()) - this.f30333J.getPaddingRight();
                        TextView textView4 = this.f30334K;
                        int iM37843a = C7089k.m37843a(textView4, textView4.getText().toString());
                        ImageView imageView2 = this.f30335L;
                        int dimensionPixelSize = (imageView2 == null || imageView2.getVisibility() != 0) ? iM37843a : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_14dp) + iM37843a;
                        TextView textView5 = this.f30336M;
                        if (textView5 != null && textView5.getVisibility() == 0) {
                            TextView textView6 = this.f30336M;
                            dimensionPixelSize += C7089k.m37843a(textView6, textView6.getText().toString());
                        }
                        TextView textView7 = this.f30392v;
                        if (textView7 != null && textView7.getVisibility() == 0) {
                            TextView textView8 = this.f30392v;
                            dimensionPixelSize = dimensionPixelSize + C7089k.m37843a(textView8, textView8.getText().toString()) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
                        }
                        EnumC7268i enumC7268i = EnumC7268i.UGC;
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("BNTruckUgcEventDetailsView", "updateUgcUserInfo totalWidth: " + measuredWidth + ", contentWidth:" + dimensionPixelSize);
                        }
                        if (dimensionPixelSize <= measuredWidth || (layoutParams = this.f30334K.getLayoutParams()) == null) {
                            return;
                        }
                        layoutParams.width = iM37843a - (dimensionPixelSize - measuredWidth);
                    }
                }
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.pictures.show.UgcDetailShowPicLayout.InterfaceC6532a
    /* JADX INFO: renamed from: a */
    public void mo32226a(int i10, String[] strArr) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTruckUgcEventDetailsView", "onClickPic(), index = " + i10 + " ,picPathArray = " + Arrays.toString(strArr));
        }
        if (this.f30454B0 == null) {
            this.f30454B0 = new ViewOnClickListenerC6530b();
        }
        ArrayList<String> arrayList = new ArrayList<>(strArr.length);
        Collections.addAll(arrayList, strArr);
        this.f30454B0.m32534a((ViewOnClickListenerC6530b.e) null, this);
        this.f30454B0.m32533a(this.f30350a.m31769d(), arrayList, 2, i10, false);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6500b, com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    /* JADX INFO: renamed from: b */
    public void mo31848b(Context context, int i10) {
        super.mo31848b(context, i10);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6500b
    /* JADX INFO: renamed from: f */
    public void mo32210f(boolean z10) {
        super.mo32210f(z10);
        int i10 = z10 ? 1 : 2;
        C7411b.m39083r().m39087a("e.1.a", m32227t() + "", this.f30383q0.m31867f() + "", i10 + "");
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6500b
    /* JADX INFO: renamed from: j */
    public void mo32212j() {
        super.mo32212j();
        this.f30455x0 = this.f30378o.findViewById(C4662R.id.event_detail_bottom_btn_layout);
        this.f30456y0 = this.f30378o.findViewById(C4662R.id.truck_ugc_add_via);
        this.f30457z0 = this.f30378o.findViewById(C4662R.id.truck_ugc_goto_here);
        this.f30453A0 = (UgcDetailShowPicLayout) this.f30378o.findViewById(C4662R.id.ugc_detail_show_pic_layout);
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6500b
    /* JADX INFO: renamed from: k */
    public int mo32213k() {
        return C4662R.layout.nsdk_layout_truck_ugc_detail_outline;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6500b
    /* JADX INFO: renamed from: m */
    public void mo32215m() {
        super.mo32215m();
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6500b, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        int id2 = view.getId();
        if (id2 == C4662R.id.truck_ugc_add_via) {
            C7411b.m39083r().m39087a("e.1.8", m32227t() + "", this.f30383q0.m31867f() + "", "1");
            this.f30350a.m31774f(3);
            return;
        }
        if (id2 == C4662R.id.truck_ugc_goto_here) {
            C7411b.m39083r().m39087a("e.1.8", m32227t() + "", this.f30383q0.m31867f() + "", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            this.f30350a.m31774f(4);
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6500b, com.baidu.navisdk.ugc.eventdetails.interfaces.InterfaceC6490c
    public void onDestroy() {
        super.onDestroy();
        UgcDetailShowPicLayout ugcDetailShowPicLayout = this.f30453A0;
        if (ugcDetailShowPicLayout != null) {
            ugcDetailShowPicLayout.mo32558a();
            this.f30453A0 = null;
        }
        ViewOnClickListenerC6530b viewOnClickListenerC6530b = this.f30454B0;
        if (viewOnClickListenerC6530b != null) {
            viewOnClickListenerC6530b.m32536b();
            this.f30454B0 = null;
        }
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6500b
    /* JADX INFO: renamed from: q */
    public boolean mo32218q() {
        return false;
    }

    @Override // com.baidu.navisdk.ugc.eventdetails.view.AbstractViewOnClickListenerC6500b
    /* JADX INFO: renamed from: r */
    public void mo32219r() {
        m32224v();
        super.mo32219r();
        if (this.f30390u != null) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f30350a.m31779k().f30113V);
            TextView textView = this.f30390u;
            if (zIsEmpty) {
                textView.setText(this.f30350a.m31779k().m31970y());
            } else {
                textView.setText(this.f30350a.m31779k().f30113V);
            }
        }
        m32223u();
        m32225w();
    }

    /* JADX INFO: renamed from: t */
    public int m32227t() {
        int i10 = this.f30383q0.f30060g;
        if (i10 == 1) {
            return 3;
        }
        if (i10 != 3) {
            return i10 != 8 ? 0 : 2;
        }
        return 1;
    }
}
