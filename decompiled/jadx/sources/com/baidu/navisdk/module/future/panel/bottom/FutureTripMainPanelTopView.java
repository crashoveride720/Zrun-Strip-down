package com.baidu.navisdk.module.future.panel.bottom;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.ArrayList;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class FutureTripMainPanelTopView extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private ArrayList<C5083d> f24531a;

    /* JADX INFO: renamed from: b */
    private ArrayList<C5082c> f24532b;

    /* JADX INFO: renamed from: c */
    private InterfaceC5081b f24533c;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.panel.bottom.FutureTripMainPanelTopView$b */
    public interface InterfaceC5081b {
        /* JADX INFO: renamed from: a */
        String m23378a(int i10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.panel.bottom.FutureTripMainPanelTopView$d */
    public static class C5083d {

        /* JADX INFO: renamed from: a */
        int f24540a;

        /* JADX INFO: renamed from: b */
        int f24541b;

        private C5083d() {
        }
    }

    public FutureTripMainPanelTopView(Context context) {
        super(context);
        this.f24531a = new ArrayList<>(2);
        this.f24532b = new ArrayList<>(2);
        C5083d c5083d = new C5083d();
        c5083d.f24540a = C4662R.string.nsdk_future_trip_depart_time;
        c5083d.f24541b = C4662R.drawable.bn_route_search_input_start_circle_big;
        C5083d c5083d2 = new C5083d();
        c5083d2.f24540a = C4662R.string.nsdk_future_trip_arrive_time;
        c5083d2.f24541b = C4662R.drawable.bn_route_search_input_end_circle_big;
        this.f24531a.add(0, c5083d);
        this.f24531a.add(1, c5083d2);
        m23373b();
    }

    /* JADX INFO: renamed from: a */
    private void m23372a(C5082c c5082c, int i10) {
        View viewFindViewById = findViewById(i10);
        c5082c.m23380a(viewFindViewById);
        c5082c.m23384b((ImageView) viewFindViewById.findViewById(C4662R.id.desc_img));
        c5082c.m23385b((TextView) viewFindViewById.findViewById(C4662R.id.desc));
        c5082c.m23387c((TextView) viewFindViewById.findViewById(C4662R.id.time));
        c5082c.m23382a((TextView) viewFindViewById.findViewById(C4662R.id.date));
        c5082c.m23381a((ImageView) viewFindViewById.findViewById(C4662R.id.arrow));
    }

    /* JADX INFO: renamed from: b */
    private void m23373b() {
        LayoutInflater.from(getContext()).inflate(C4662R.layout.nsdk_layout_future_trip_main_panel_top, this);
        C5082c c5082c = new C5082c();
        C5082c c5082c2 = new C5082c();
        m23372a(c5082c, C4662R.id.left_timing_layout);
        m23372a(c5082c2, C4662R.id.right_timing_layout);
        setDividerDrawable(getResources().getDrawable(C4662R.drawable.bnav_bg_future_trip_timing_panel_divider));
        setOrientation(0);
        setShowDividers(2);
        this.f24532b.add(0, c5082c);
        this.f24532b.add(1, c5082c2);
        m23375c();
    }

    /* JADX INFO: renamed from: c */
    private void m23375c() {
        for (int i10 = 0; i10 < this.f24532b.size(); i10++) {
            C5082c c5082c = this.f24532b.get(i10);
            c5082c.m23389e().setOnClickListener(this);
            c5082c.m23383b().setText(this.f24531a.get(i10).f24540a);
            c5082c.m23386c().setBackgroundResource(this.f24531a.get(i10).f24541b);
        }
        m23376a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC5081b interfaceC5081b = this.f24533c;
        if (interfaceC5081b == null) {
            if (LogUtil.LOGGABLE) {
                C18248r0.m88772a("mActionListener should not be null!!!");
            }
        } else {
            String strM23378a = interfaceC5081b.m23378a(view.getId() == C4662R.id.left_timing_layout ? 0 : 1);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("FutureTripMainPanelTopView", "onClick,ret->" + strM23378a);
            }
        }
    }

    public void setActionListener(InterfaceC5081b interfaceC5081b) {
        this.f24533c = interfaceC5081b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.panel.bottom.FutureTripMainPanelTopView$c */
    public static class C5082c {

        /* JADX INFO: renamed from: a */
        private View f24534a;

        /* JADX INFO: renamed from: b */
        private ImageView f24535b;

        /* JADX INFO: renamed from: c */
        private TextView f24536c;

        /* JADX INFO: renamed from: d */
        private TextView f24537d;

        /* JADX INFO: renamed from: e */
        private TextView f24538e;

        /* JADX INFO: renamed from: f */
        private ImageView f24539f;

        private C5082c() {
        }

        /* JADX INFO: renamed from: a */
        public C5082c m23380a(View view) {
            this.f24534a = view;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C5082c m23384b(ImageView imageView) {
            this.f24535b = imageView;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final ImageView m23386c() {
            return this.f24535b;
        }

        /* JADX INFO: renamed from: d */
        public final TextView m23388d() {
            return this.f24537d;
        }

        /* JADX INFO: renamed from: e */
        public final View m23389e() {
            return this.f24534a;
        }

        /* JADX INFO: renamed from: a */
        public final TextView m23379a() {
            return this.f24538e;
        }

        /* JADX INFO: renamed from: b */
        public final TextView m23383b() {
            return this.f24536c;
        }

        /* JADX INFO: renamed from: c */
        public C5082c m23387c(TextView textView) {
            this.f24537d = textView;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C5082c m23382a(TextView textView) {
            this.f24538e = textView;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C5082c m23385b(TextView textView) {
            this.f24536c = textView;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C5082c m23381a(ImageView imageView) {
            this.f24539f = imageView;
            return this;
        }
    }

    public FutureTripMainPanelTopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24531a = new ArrayList<>(2);
        this.f24532b = new ArrayList<>(2);
        C5083d c5083d = new C5083d();
        c5083d.f24540a = C4662R.string.nsdk_future_trip_depart_time;
        c5083d.f24541b = C4662R.drawable.bn_route_search_input_start_circle_big;
        C5083d c5083d2 = new C5083d();
        c5083d2.f24540a = C4662R.string.nsdk_future_trip_arrive_time;
        c5083d2.f24541b = C4662R.drawable.bn_route_search_input_end_circle_big;
        this.f24531a.add(0, c5083d);
        this.f24531a.add(1, c5083d2);
        m23373b();
    }

    /* JADX INFO: renamed from: a */
    public final void m23377a(int i10, String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        ArrayList<C5082c> arrayList = this.f24532b;
        if (zIsEmpty) {
            arrayList.get(i10).m23388d().setText("--:--");
        } else {
            arrayList.get(i10).m23388d().setText(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m23376a() {
        m23374b(1, "");
        m23377a(1, "--:--");
        m23374b(0, "");
        m23377a(0, "--:--");
    }

    /* JADX INFO: renamed from: b */
    private final void m23374b(int i10, String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        ArrayList<C5082c> arrayList = this.f24532b;
        if (zIsEmpty) {
            arrayList.get(i10).m23379a().setVisibility(8);
        } else {
            arrayList.get(i10).m23379a().setVisibility(0);
            this.f24532b.get(i10).m23379a().setText(str);
        }
    }

    public FutureTripMainPanelTopView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f24531a = new ArrayList<>(2);
        this.f24532b = new ArrayList<>(2);
        C5083d c5083d = new C5083d();
        c5083d.f24540a = C4662R.string.nsdk_future_trip_depart_time;
        c5083d.f24541b = C4662R.drawable.bn_route_search_input_start_circle_big;
        C5083d c5083d2 = new C5083d();
        c5083d2.f24540a = C4662R.string.nsdk_future_trip_arrive_time;
        c5083d2.f24541b = C4662R.drawable.bn_route_search_input_end_circle_big;
        this.f24531a.add(0, c5083d);
        this.f24531a.add(1, c5083d2);
        m23373b();
    }
}
