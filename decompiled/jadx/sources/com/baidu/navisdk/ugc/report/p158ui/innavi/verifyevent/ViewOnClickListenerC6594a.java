package com.baidu.navisdk.ugc.report.p158ui.innavi.verifyevent;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.RGMMCountDownCloseView;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.AbstractC6577a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6583g;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.verifyevent.a */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC6594a extends AbstractC6577a implements View.OnClickListener {

    /* JADX INFO: renamed from: d */
    private RGMMCountDownCloseView f31142d;

    /* JADX INFO: renamed from: e */
    private TextView f31143e;

    /* JADX INFO: renamed from: f */
    private TextView f31144f;

    /* JADX INFO: renamed from: g */
    private View f31145g;

    /* JADX INFO: renamed from: h */
    private View f31146h;

    /* JADX INFO: renamed from: i */
    private View f31147i;

    /* JADX INFO: renamed from: j */
    private String f31148j;

    /* JADX INFO: renamed from: k */
    private String f31149k;

    public ViewOnClickListenerC6594a(InterfaceC6583g interfaceC6583g, C6595b c6595b) {
        super(interfaceC6583g, c6595b);
        this.f31148j = c6595b.f31154e;
        this.f31149k = c6595b.f31152c;
    }

    /* JADX INFO: renamed from: a */
    public View m33090a(Context context) {
        View viewM37782a = C7080b.m37782a(context, C4662R.layout.nsdk_layout_ugc_event_passer_verify_layout, (ViewGroup) null);
        if (viewM37782a == null) {
            return null;
        }
        this.f31143e = (TextView) viewM37782a.findViewById(C4662R.id.tv_title);
        this.f31144f = (TextView) viewM37782a.findViewById(C4662R.id.tv_second_title);
        this.f31145g = viewM37782a.findViewById(C4662R.id.ugc_event_verify_no_exist_btn);
        this.f31146h = viewM37782a.findViewById(C4662R.id.ugc_event_verify_exist_btn);
        this.f31147i = viewM37782a.findViewById(C4662R.id.ugc_event_verify_add_progress_btn);
        this.f31142d = (RGMMCountDownCloseView) viewM37782a.findViewById(C4662R.id.count_down_close_view);
        this.f31145g.setOnClickListener(this);
        this.f31146h.setOnClickListener(this);
        this.f31147i.setOnClickListener(this);
        this.f31142d.setClickListener(this);
        if (!TextUtils.isEmpty(this.f31149k)) {
            this.f31143e.setText(C7080b.m37785a(C4662R.string.nsdk_ugc_event_verify_panel_title, this.f31149k));
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.f31148j);
        TextView textView = this.f31144f;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(this.f31148j);
            this.f31144f.setVisibility(0);
        }
        mo32916a(10L);
        return viewM37782a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == C4662R.id.ugc_event_verify_add_progress_btn) {
            m32917a(AbstractC6577a.a.CLICK_ADD_PROGRESS);
            return;
        }
        if (id2 == C4662R.id.ugc_event_verify_no_exist_btn) {
            m32917a(AbstractC6577a.a.CLICK_NONE_EXIST);
        } else if (id2 == C4662R.id.ugc_event_verify_exist_btn) {
            m32917a(AbstractC6577a.a.CLICK_EXIST);
        } else if (id2 == C4662R.id.count_down_close_view) {
            m32917a(AbstractC6577a.a.CLICK_CLOSE);
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.AbstractC6577a, com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6579c
    /* JADX INFO: renamed from: a */
    public void mo32916a(long j10) {
        RGMMCountDownCloseView rGMMCountDownCloseView = this.f31142d;
        if (rGMMCountDownCloseView != null) {
            rGMMCountDownCloseView.updateCountDownTime((int) j10);
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6579c
    /* JADX INFO: renamed from: a */
    public boolean mo32920a(Context context, ViewGroup viewGroup) {
        View viewM33090a = m33090a(context);
        if (viewM33090a == null) {
            return false;
        }
        viewGroup.removeAllViews();
        viewGroup.addView(viewM33090a, new ViewGroup.LayoutParams(-1, -1));
        return true;
    }
}
