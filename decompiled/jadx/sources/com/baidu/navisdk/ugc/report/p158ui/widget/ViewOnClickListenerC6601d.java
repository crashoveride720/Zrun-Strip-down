package com.baidu.navisdk.ugc.report.p158ui.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.ugc.report.data.datarepository.C6560b;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d;
import com.baidu.navisdk.ugc.report.p158ui.InterfaceC6572a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6585i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.widget.d */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC6601d extends AbstractC6600c implements View.OnClickListener {

    /* JADX INFO: renamed from: B */
    private AbstractC6575d.c f31202B;

    /* JADX INFO: renamed from: d */
    private Context f31203d;

    /* JADX INFO: renamed from: e */
    private int f31204e;

    /* JADX INFO: renamed from: f */
    private int f31205f;

    /* JADX INFO: renamed from: g */
    private TextView f31206g;

    /* JADX INFO: renamed from: h */
    private LinearLayout f31207h;

    /* JADX INFO: renamed from: i */
    private View f31208i;

    /* JADX INFO: renamed from: j */
    private InterfaceC6572a f31209j;

    /* JADX INFO: renamed from: k */
    private int f31210k;

    /* JADX INFO: renamed from: l */
    private int f31211l;

    /* JADX INFO: renamed from: m */
    private int f31212m;

    /* JADX INFO: renamed from: n */
    private int f31213n;

    /* JADX INFO: renamed from: p */
    private ArrayList<TextView> f31215p;

    /* JADX INFO: renamed from: q */
    private ArrayList<C6560b> f31216q;

    /* JADX INFO: renamed from: r */
    private int f31217r;

    /* JADX INFO: renamed from: s */
    private int f31218s;

    /* JADX INFO: renamed from: t */
    private int f31219t;

    /* JADX INFO: renamed from: o */
    private float f31214o = 26.0f;

    /* JADX INFO: renamed from: u */
    private int f31220u = ScreenUtil.getInstance().dip2px(0.5f);

    /* JADX INFO: renamed from: v */
    private int f31221v = ScreenUtil.getInstance().dip2px(3);

    /* JADX INFO: renamed from: w */
    private int f31222w = C7080b.m37778a(C4662R.color.nsdk_cl_bg_a, true);

    /* JADX INFO: renamed from: x */
    private int f31223x = C7080b.m37778a(C4662R.color.nsdk_cl_link_ugc_a, true);

    /* JADX INFO: renamed from: y */
    private int f31224y = C7080b.m37778a(C4662R.color.nsdk_cl_bg_d, true);

    /* JADX INFO: renamed from: z */
    private boolean f31225z = false;

    /* JADX INFO: renamed from: A */
    private boolean f31201A = false;

    public ViewOnClickListenerC6601d(Context context, InterfaceC6572a interfaceC6572a, int i10, AbstractC6575d.c cVar, int i11, int i12) {
        this.f31203d = context;
        this.f31209j = interfaceC6572a;
        this.f31204e = i10;
        this.f31202B = cVar;
        this.f31210k = i12;
        m33142g();
    }

    /* JADX INFO: renamed from: a */
    private TextView m33136a(int i10, int i11, boolean z10) {
        TextView textView = new TextView(this.f31203d);
        textView.setTextSize(0, ScreenUtil.getInstance().dip2px(14));
        textView.setBackgroundDrawable(m33135a(false));
        textView.setTextColor(C7080b.m37778a(C4662R.color.nsdk_cl_text_ugc_a, true));
        textView.setGravity(17);
        textView.setOnClickListener(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i10, i11);
        if (!z10) {
            layoutParams.rightMargin = (int) this.f31214o;
        }
        layoutParams.gravity = 17;
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    /* JADX INFO: renamed from: b */
    private void m33137b(View view) {
        ArrayList<C6560b> arrayList;
        if (this.f31225z || (arrayList = this.f31216q) == null || arrayList.size() == 0) {
            return;
        }
        this.f31206g = (TextView) view.findViewById(C4662R.id.ugc_sub_lane_tv);
        this.f31207h = (LinearLayout) view.findViewById(C4662R.id.ugc_report_sub_item_content);
        this.f31208i = view.findViewById(C4662R.id.ugc_sub_detail_falg_tv);
        m33138b(this.f31201A);
        this.f31215p = new ArrayList<>();
        this.f31214o = ScreenUtil.getInstance().dip2px(13.0f);
        if (this.f31210k == 1) {
            this.f31213n = ScreenUtil.getInstance().dip2px(36);
        } else {
            this.f31213n = ScreenUtil.getInstance().dip2px(34);
        }
        if (this.f31211l != 0) {
            m33143h();
        }
    }

    /* JADX INFO: renamed from: c */
    private int m33139c(int i10) {
        ArrayList<C6560b> arrayList;
        if (i10 > 0 && (arrayList = this.f31216q) != null && !arrayList.isEmpty()) {
            for (int i11 = 0; i11 < this.f31216q.size(); i11++) {
                C6560b c6560b = this.f31216q.get(i11);
                if (c6560b != null && c6560b.f30834b == i10) {
                    return i11;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    private LinearLayout m33140d(int i10) {
        LinearLayout linearLayout = new LinearLayout(this.f31203d);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (i10 != this.f31219t - 1) {
            layoutParams.bottomMargin = ScreenUtil.getInstance().dip2px(5);
        }
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(0);
        int i11 = this.f31219t - 1;
        int i12 = i10 == i11 ? this.f31217r - (this.f31218s * i11) : this.f31218s;
        if (i12 == 0) {
            return null;
        }
        int i13 = i12 - 1;
        this.f31212m = (int) ((this.f31211l - (i13 * this.f31214o)) / i12);
        int i14 = 0;
        while (i14 < i12) {
            TextView textViewM33136a = m33136a(this.f31212m, this.f31213n, i14 == i13);
            textViewM33136a.setText(this.f31216q.get((i10 * i12) + i14).f30833a);
            this.f31215p.add(textViewM33136a);
            linearLayout.addView(textViewM33136a);
            i14++;
        }
        return linearLayout;
    }

    /* JADX INFO: renamed from: e */
    private void m33141e(int i10) {
        int i11 = 0;
        while (true) {
            ArrayList<TextView> arrayList = this.f31215p;
            if (arrayList == null || i11 >= arrayList.size()) {
                return;
            }
            ArrayList<TextView> arrayList2 = this.f31215p;
            if (i11 == i10) {
                arrayList2.get(i11).setBackgroundDrawable(m33135a(true));
                this.f31215p.get(i11).setTextColor(C7080b.m37778a(C4662R.color.nsdk_cl_link_ugc_a, true));
                this.f31215p.get(i11).setTag(new Object());
            } else {
                arrayList2.get(i11).setBackgroundDrawable(m33135a(false));
                this.f31215p.get(i11).setTextColor(C7080b.m37778a(C4662R.color.nsdk_cl_text_ugc_a, true));
                this.f31215p.get(i11).setTag(null);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m33142g() {
        int i10 = this.f31210k;
        int i11 = this.f31211l;
        if (i10 == 1) {
            this.f31211l = i11 - (JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_15dp) * 2);
        } else {
            this.f31211l = i11 - (JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_25dp) * 2);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m33143h() {
        LinearLayout linearLayout;
        ArrayList<C6560b> arrayList = this.f31216q;
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        int size = this.f31216q.size();
        this.f31217r = size;
        if (size % 3 == 1) {
            this.f31218s = 4;
        } else {
            this.f31218s = 3;
        }
        this.f31219t = (size / (this.f31218s + 1)) + 1;
        LinearLayout linearLayout2 = this.f31207h;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
        for (int i10 = 0; i10 < this.f31219t; i10++) {
            LinearLayout linearLayoutM33140d = m33140d(i10);
            if (linearLayoutM33140d != null && (linearLayout = this.f31207h) != null) {
                linearLayout.addView(linearLayoutM33140d);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m33144i() {
        InterfaceC6572a interfaceC6572a = this.f31209j;
        if (interfaceC6572a != null) {
            switch (this.f31204e) {
                case 2000:
                    this.f31216q = interfaceC6572a.mo32866m();
                    break;
                case 2001:
                    this.f31216q = interfaceC6572a.mo32863f();
                    break;
                case 2002:
                    this.f31216q = interfaceC6572a.mo32864h();
                    break;
            }
            this.f31205f = this.f31209j.mo32868q();
            this.f31201A = false;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m33145j() {
        TextView textView = this.f31206g;
        if (textView == null) {
            return;
        }
        switch (this.f31204e) {
            case 2000:
                textView.setText("车道信息");
                break;
            case 2001:
                int i10 = this.f31205f;
                if (i10 == 46) {
                    textView.setText("错误原因");
                } else if (i10 != 15) {
                    textView.setText("问题详情");
                } else {
                    textView.setText("正确限速");
                }
                break;
            case 2002:
                textView.setText("事件详情");
                break;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m33146k() {
        int iM33139c;
        int i10;
        int iM33139c2;
        int i11;
        int i12;
        InterfaceC6572a interfaceC6572a;
        C6569a c6569aMo32860c = C6585i.f31050B;
        if (c6569aMo32860c == null && (interfaceC6572a = this.f31209j) != null) {
            c6569aMo32860c = interfaceC6572a.mo32860c();
        }
        if (c6569aMo32860c != null) {
            iM33139c = c6569aMo32860c.f30932X;
            i10 = c6569aMo32860c.f30934Z;
            iM33139c2 = c6569aMo32860c.f30933Y;
            if (iM33139c == -1 && (i12 = c6569aMo32860c.f30913E) > 0) {
                iM33139c = m33139c(i12);
            }
            if (iM33139c2 == -1 && (i11 = c6569aMo32860c.f30915G) > 0) {
                iM33139c2 = m33139c(i11);
            }
        } else {
            iM33139c = -1;
            i10 = -1;
            iM33139c2 = -1;
        }
        switch (this.f31204e) {
            case 2000:
                if (iM33139c != -1) {
                    m33141e(iM33139c);
                    this.f31202B.mo32904a(iM33139c, this.f31204e);
                }
                break;
            case 2001:
                if (i10 != -1) {
                    m33141e(i10);
                    this.f31202B.mo32904a(i10, this.f31204e);
                }
                break;
            case 2002:
                if (iM33139c2 != -1) {
                    m33141e(iM33139c2);
                    this.f31202B.mo32904a(iM33139c2, this.f31204e);
                }
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        TextView textView = (TextView) view;
        int i10 = 0;
        while (true) {
            ArrayList<TextView> arrayList = this.f31215p;
            if (arrayList == null || i10 >= arrayList.size()) {
                return;
            }
            boolean zEquals = this.f31215p.get(i10).equals(textView);
            ArrayList<TextView> arrayList2 = this.f31215p;
            if (zEquals) {
                Object tag = arrayList2.get(i10).getTag();
                ArrayList<TextView> arrayList3 = this.f31215p;
                if (tag == null) {
                    arrayList3.get(i10).setBackgroundDrawable(m33135a(true));
                    this.f31215p.get(i10).setTextColor(C7080b.m37778a(C4662R.color.nsdk_cl_link_ugc_a, true));
                    this.f31202B.mo32904a(i10, this.f31204e);
                    this.f31215p.get(i10).setTag(new Object());
                } else {
                    arrayList3.get(i10).setBackgroundDrawable(m33135a(false));
                    this.f31215p.get(i10).setTextColor(C7080b.m37778a(C4662R.color.nsdk_cl_text_ugc_a, true));
                    this.f31202B.mo32904a(-1, this.f31204e);
                    this.f31215p.get(i10).setTag(null);
                }
            } else {
                arrayList2.get(i10).setBackgroundDrawable(m33135a(false));
                this.f31215p.get(i10).setTextColor(C7080b.m37778a(C4662R.color.nsdk_cl_text_ugc_a, true));
                this.f31215p.get(i10).setTag(null);
            }
            i10++;
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a
    /* JADX INFO: renamed from: a */
    public void mo33104a(Configuration configuration) {
        m33146k();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6600c
    /* JADX INFO: renamed from: a */
    public void mo33130a(View view) {
        m33144i();
        m33137b(view);
        m33145j();
        m33146k();
        this.f31225z = true;
    }

    /* JADX INFO: renamed from: a */
    private GradientDrawable m33135a(boolean z10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.f31221v);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setColor(this.f31224y);
        int i10 = this.f31220u;
        if (z10) {
            gradientDrawable.setStroke(i10, this.f31223x);
            return gradientDrawable;
        }
        gradientDrawable.setStroke(i10, this.f31222w);
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: b */
    private void m33138b(boolean z10) {
        View view = this.f31208i;
        if (view != null) {
            if (z10) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a
    /* JADX INFO: renamed from: b */
    public void mo33107b(int i10) {
        if (i10 == 0 || i10 != this.f31211l) {
            this.f31225z = false;
            this.f31211l = i10;
            m33142g();
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6600c
    /* JADX INFO: renamed from: d */
    public int mo33131d() {
        if (this.f31210k == 1) {
            return C4662R.layout.nsdk_layout_ugc_report_sub_detail_content_item_view;
        }
        return C4662R.layout.nsdk_layout_ugc_report_sub_detail_content_item_view_land;
    }
}
