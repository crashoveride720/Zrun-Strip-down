package com.baidu.navisdk.ugc.report.p158ui.innavi.main;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.widget.ugc.BNUgcReportFixBannerView;
import com.baidu.navisdk.ugc.replenishdetails.UgcReplenishDetailsTipsLayout;
import com.baidu.navisdk.ugc.report.data.datarepository.C6560b;
import com.baidu.navisdk.ugc.report.data.datarepository.C6561c;
import com.baidu.navisdk.ugc.utils.C6614e;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.ugc.utils.C6624o;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.widget.naviimageloader.C7445c;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.e */
/* JADX INFO: loaded from: classes2.dex */
public class C6581e extends RecyclerView.AbstractC1126h<c> {

    /* JADX INFO: renamed from: a */
    private Context f31013a;

    /* JADX INFO: renamed from: b */
    private InterfaceC6583g f31014b;

    /* JADX INFO: renamed from: c */
    private int f31015c;

    /* JADX INFO: renamed from: d */
    private ArrayList<C6560b> f31016d;

    /* JADX INFO: renamed from: e */
    private ArrayList<C6560b> f31017e;

    /* JADX INFO: renamed from: f */
    private ArrayList<C6560b> f31018f;

    /* JADX INFO: renamed from: g */
    private int f31019g;

    /* JADX INFO: renamed from: h */
    private int f31020h;

    /* JADX INFO: renamed from: i */
    private LayoutInflater f31021i;

    /* JADX INFO: renamed from: j */
    f f31022j;

    /* JADX INFO: renamed from: k */
    int f31023k = 0;

    /* JADX INFO: renamed from: l */
    int f31024l = 0;

    /* JADX INFO: renamed from: m */
    int f31025m = 0;

    /* JADX INFO: renamed from: n */
    ArrayList<Integer> f31026n;

    /* JADX INFO: renamed from: o */
    private boolean f31027o;

    /* JADX INFO: renamed from: p */
    private boolean f31028p;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.e$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6560b f31029a;

        public a(C6581e c6581e, C6560b c6560b) {
            this.f31029a = c6560b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6560b c6560b = this.f31029a;
            if (c6560b == null || !c6560b.f30840h) {
                C7411b c7411bM39083r = C7411b.m39083r();
                String strM33266a = C6615f.f31298a.m33266a();
                C6560b c6560b2 = this.f31029a;
                c7411bM39083r.m39087a("8.8.8.4", strM33266a, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, (c6560b2 == null || !c6560b2.f30840h) ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("url", "https://newclient.map.baidu.com/client/incentive/duiba/getautourl");
            bundle.putBoolean("h5title", false);
            bundle.putInt("h5Type", 1);
            C4666b.m20999a(15, (Object) bundle);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.e$b */
    public class b extends GridLayoutManager.AbstractC1109c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ GridLayoutManager f31030a;

        public b(GridLayoutManager gridLayoutManager) {
            this.f31030a = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC1109c
        public int getSpanSize(int i10) {
            int itemViewType = C6581e.this.getItemViewType(i10);
            if (itemViewType == 1 || itemViewType == 5 || itemViewType == 6) {
                return 1;
            }
            return this.f31030a.m5837o();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.e$c */
    public class c extends RecyclerView.AbstractC1122d0 {
        public c(C6581e c6581e, View view) {
            super(view);
        }

        /* JADX INFO: renamed from: a */
        public void mo32930a(C6560b c6560b) {
        }

        /* JADX INFO: renamed from: a */
        public void mo32931a(String str) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.e$e */
    public class e extends c {
        public e(C6581e c6581e, View view) {
            super(c6581e, view);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.e$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo32934a(UgcReplenishDetailsTipsLayout ugcReplenishDetailsTipsLayout);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.e$g */
    public class g extends c {

        /* JADX INFO: renamed from: a */
        TextView f31033a;

        public g(C6581e c6581e, View view) {
            super(c6581e, view);
            this.f31033a = (TextView) view.findViewById(C4662R.id.ugc_navi_report_subtitle);
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6581e.c
        /* JADX INFO: renamed from: a */
        public void mo32931a(String str) {
            this.f31033a.setText(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.e$h */
    public class h extends c {

        /* JADX INFO: renamed from: a */
        TextView f31034a;

        /* JADX INFO: renamed from: b */
        ImageView f31035b;

        /* JADX INFO: renamed from: c */
        int f31036c;

        /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.e$h$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C6581e.this.f31014b != null) {
                    C6581e.this.f31014b.mo32944a(h.this.f31036c);
                }
            }
        }

        public h(View view) {
            super(C6581e.this, view);
            this.f31035b = (ImageView) view.findViewById(C4662R.id.ugc_report_child_iview);
            this.f31034a = (TextView) view.findViewById(C4662R.id.ugc_report_child_tview);
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6581e.c
        /* JADX INFO: renamed from: a */
        public void mo32930a(C6560b c6560b) {
            this.f31036c = c6560b.f30834b;
            C6624o.m33298a(this.itemView, this.f31035b, 872415231);
            this.itemView.setOnClickListener(new a());
            String strM32726d = C6561c.m32726d(c6560b.f30834b);
            if (TextUtils.isEmpty(strM32726d)) {
                if (C6581e.this.f31014b.mo32959r().m32761f(this.f31036c)) {
                    C6614e.m33260a(this.f31036c, this.f31035b);
                } else {
                    C6614e.m33262c(c6560b.f30834b, this.f31035b);
                }
            } else if (C4820j.m21710e()) {
                ImageLoader.with(C6581e.this.f31013a).load(strM32726d).into(this.f31035b);
            } else {
                C7445c.m39191d().m39195a(strM32726d, this.f31035b);
            }
            this.f31034a.setText(c6560b.f30833a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.e$i */
    public class i extends c {

        /* JADX INFO: renamed from: a */
        UgcReplenishDetailsTipsLayout f31039a;

        public i(C6581e c6581e, UgcReplenishDetailsTipsLayout ugcReplenishDetailsTipsLayout) {
            super(c6581e, ugcReplenishDetailsTipsLayout);
            this.f31039a = ugcReplenishDetailsTipsLayout;
        }

        /* JADX INFO: renamed from: a */
        public UgcReplenishDetailsTipsLayout m32935a() {
            return this.f31039a;
        }
    }

    public C6581e(InterfaceC6583g interfaceC6583g, Context context, int i10, boolean z10) {
        this.f31019g = 0;
        this.f31020h = 0;
        this.f31013a = context;
        this.f31014b = interfaceC6583g;
        this.f31015c = i10;
        this.f31028p = z10;
        this.f31021i = LayoutInflater.from(context);
        if (interfaceC6583g != null) {
            this.f31016d = interfaceC6583g.mo32953d();
            this.f31017e = interfaceC6583g.mo32957l();
            this.f31018f = interfaceC6583g.mo32962v();
            ArrayList<C6560b> arrayList = this.f31016d;
            this.f31019g = arrayList == null ? 0 : arrayList.size();
            ArrayList<C6560b> arrayList2 = this.f31017e;
            this.f31020h = arrayList2 != null ? arrayList2.size() : 0;
        }
        m32923a();
    }

    /* JADX INFO: renamed from: a */
    private void m32923a() {
        ArrayList<Integer> arrayList;
        ArrayList<Integer> arrayList2;
        ArrayList<Integer> arrayList3 = this.f31026n;
        if (arrayList3 != null) {
            arrayList3.clear();
        } else {
            this.f31026n = new ArrayList<>();
        }
        int i10 = this.f31019g;
        int i11 = this.f31020h;
        ArrayList<C6560b> arrayList4 = this.f31018f;
        int size = arrayList4 == null ? 0 : arrayList4.size();
        int i12 = i10 + i11 + size;
        boolean z10 = (i12 == i10 || i12 == size || i12 == i11) ? false : true;
        if (this.f31027o || C5044f.m23195c().f24110V.f24384b) {
            this.f31026n.add(4);
        }
        if (i10 > 0) {
            if (z10) {
                this.f31026n.add(3);
            }
            int i13 = 0;
            while (true) {
                int i14 = this.f31019g;
                arrayList2 = this.f31026n;
                if (i13 >= i14) {
                    break;
                }
                arrayList2.add(6);
                i13++;
            }
            arrayList2.add(2);
        }
        if (i11 > 0) {
            if (z10) {
                this.f31026n.add(3);
            }
            for (int i15 = 0; i15 < this.f31020h; i15++) {
                this.f31026n.add(1);
            }
            if (z10) {
                this.f31026n.add(2);
            }
        }
        if (size > 0) {
            this.f31026n.add(3);
            for (int i16 = 0; i16 < size; i16++) {
                this.f31026n.add(5);
            }
        }
        for (int i17 = 0; i17 < this.f31026n.size(); i17++) {
            if (this.f31026n.get(i17).intValue() == 6) {
                this.f31023k = i17;
                break;
            }
        }
        for (int i18 = 0; i18 < this.f31026n.size(); i18++) {
            if (this.f31026n.get(i18).intValue() == 5) {
                this.f31024l = i18;
                break;
            }
        }
        for (int i19 = 0; i19 < this.f31026n.size(); i19++) {
            if (this.f31026n.get(i19).intValue() == 1) {
                this.f31025m = i19;
                break;
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38120d() || (arrayList = this.f31026n) == null || arrayList.size() <= 0) {
            return;
        }
        enumC7268i.m38122e("NaviUgcReportItemRecyclerAdapter", "typeOrderList的长度为" + this.f31026n.size() + "元素分别为：");
        for (int i20 = 0; i20 < this.f31026n.size(); i20++) {
            EnumC7268i.PRO_NAV.m38122e("NaviUgcReportItemRecyclerAdapter", "typeOrderList第" + i20 + "个元素为 ：" + this.f31026n.get(i20));
        }
    }

    /* JADX INFO: renamed from: b */
    private String m32925b(int i10) {
        int i11 = this.f31019g;
        if (i11 > 0) {
            if (i10 < i11) {
                return "货车相关";
            }
            if (i10 <= i11 || i10 >= this.f31020h + i11) {
                return i10 > i11 + this.f31020h ? "道路相关" : "";
            }
            return "路况相关";
        }
        if (i11 != 0) {
            return "";
        }
        int i12 = this.f31020h;
        if (i10 < i12) {
            return "路况相关";
        }
        return i10 > i12 ? "道路相关" : "";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        ArrayList<Integer> arrayList = this.f31026n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviUgcReportItemRecyclerAdapter", "总数为：" + getItemCount());
        }
        ArrayList<Integer> arrayList = this.f31026n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.get(i10).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.AbstractC1134p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.m5846x(new b(gridLayoutManager));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public c onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 == 2) {
            return new e(this, this.f31021i.inflate(C4662R.layout.nsdk_layout_ugc_navi_report_line_layout, viewGroup, false));
        }
        if (i10 == 1 || i10 == 5 || i10 == 6) {
            int i11 = this.f31015c;
            LayoutInflater layoutInflater = this.f31021i;
            return new h(i11 == 1 ? layoutInflater.inflate(C4662R.layout.nsdk_layout_ugc_report_child_gride_item, viewGroup, false) : layoutInflater.inflate(C4662R.layout.nsdk_layout_ugc_report_child_gride_item_land, viewGroup, false));
        }
        if (i10 == 3) {
            return new g(this, this.f31021i.inflate(C4662R.layout.nsdk_layout_ugc_navi_report_subtitle_layout, viewGroup, false));
        }
        if (this.f31027o) {
            return new i(this, new UgcReplenishDetailsTipsLayout(viewGroup.getContext()));
        }
        BNUgcReportFixBannerView bNUgcReportFixBannerView = new BNUgcReportFixBannerView(viewGroup.getContext());
        C7411b.m39083r().m39086a("8.8.8.4", C6615f.f31298a.m33266a(), "1");
        return new d(this, bNUgcReportFixBannerView);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.e$d */
    public class d extends c {

        /* JADX INFO: renamed from: a */
        private BNUgcReportFixBannerView f31032a;

        public d(C6581e c6581e, BNUgcReportFixBannerView bNUgcReportFixBannerView) {
            super(c6581e, bNUgcReportFixBannerView);
            this.f31032a = bNUgcReportFixBannerView;
        }

        /* JADX INFO: renamed from: a */
        public void m32933a(View.OnClickListener onClickListener) {
            BNUgcReportFixBannerView bNUgcReportFixBannerView = this.f31032a;
            if (bNUgcReportFixBannerView != null) {
                bNUgcReportFixBannerView.setBannerClickListener(onClickListener);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m32932a(int i10) {
            BNUgcReportFixBannerView bNUgcReportFixBannerView = this.f31032a;
            if (bNUgcReportFixBannerView != null) {
                bNUgcReportFixBannerView.setRightArrowVisibility(i10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32929a(boolean z10) {
        this.f31027o = z10;
        m32923a();
    }

    /* JADX INFO: renamed from: a */
    public void m32927a(f fVar) {
        this.f31022j = fVar;
    }

    /* JADX INFO: renamed from: a */
    public void m32928a(ArrayList<C6560b> arrayList) {
        this.f31017e = arrayList;
        this.f31020h = arrayList.size();
        m32923a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviUgcReportItemRecyclerAdapter", "item总数为 : " + getItemCount());
            enumC7268i.m38122e("NaviUgcReportItemRecyclerAdapter", "类型为：" + getItemViewType(i10));
        }
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 1 || itemViewType == 5 || itemViewType == 6) {
            C6560b c6560bM32921a = m32921a(i10);
            if (c6560bM32921a != null) {
                cVar.mo32930a(c6560bM32921a);
                return;
            }
            return;
        }
        if (itemViewType == 3) {
            String strM32925b = m32925b(i10);
            if (strM32925b != null) {
                cVar.mo32931a(strM32925b);
                return;
            }
            return;
        }
        if (itemViewType == 4) {
            if (cVar instanceof i) {
                UgcReplenishDetailsTipsLayout ugcReplenishDetailsTipsLayoutM32935a = ((i) cVar).m32935a();
                f fVar = this.f31022j;
                if (fVar != null) {
                    fVar.mo32934a(ugcReplenishDetailsTipsLayoutM32935a);
                    return;
                }
                return;
            }
            if (cVar instanceof d) {
                C6560b c6560bM32921a2 = m32921a(i10);
                d dVar = (d) cVar;
                dVar.m32933a(new a(this, c6560bM32921a2));
                dVar.m32932a((c6560bM32921a2 == null || !c6560bM32921a2.f30840h) ? 8 : 0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private C6560b m32921a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NaviUgcReportItemRecyclerAdapter", "firstIndexOfTruckItem为:" + this.f31023k);
            enumC7268i.m38122e("NaviUgcReportItemRecyclerAdapter", "firstIndexOfRoadItem为:" + this.f31025m);
            enumC7268i.m38122e("NaviUgcReportItemRecyclerAdapter", "firstIndexOfMayiItem为:" + this.f31024l);
        }
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 6) {
            return this.f31016d.get(i10 - this.f31023k);
        }
        if (itemViewType == 1) {
            return this.f31017e.get(i10 - this.f31025m);
        }
        if (itemViewType == 5) {
            return this.f31018f.get(i10 - this.f31024l);
        }
        if (itemViewType != 4) {
            return null;
        }
        C6560b c6560b = new C6560b();
        if (this.f31028p) {
            c6560b.f30840h = true;
            return c6560b;
        }
        c6560b.f30840h = false;
        return c6560b;
    }
}
