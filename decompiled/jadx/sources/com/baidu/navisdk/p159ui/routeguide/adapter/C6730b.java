package com.baidu.navisdk.p159ui.routeguide.adapter;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6951v;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6730b extends RecyclerView.AbstractC1126h<a> {

    /* JADX INFO: renamed from: a */
    private List<C6951v.a> f31874a;

    /* JADX INFO: renamed from: b */
    private final int f31875b;

    /* JADX INFO: renamed from: c */
    private final int f31876c;

    /* JADX INFO: renamed from: d */
    private final int f31877d;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.b$a */
    public class a extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        ImageView f31878a;

        /* JADX INFO: renamed from: b */
        TextView f31879b;

        /* JADX INFO: renamed from: c */
        TextView f31880c;

        /* JADX INFO: renamed from: d */
        TextView f31881d;

        /* JADX INFO: renamed from: e */
        TextView f31882e;

        /* JADX INFO: renamed from: f */
        View f31883f;

        /* JADX INFO: renamed from: g */
        View f31884g;

        public a(C6730b c6730b, View view) {
            super(view);
            this.f31878a = (ImageView) view.findViewById(C4662R.id.bnav_remain_stall_charge_iv);
            this.f31879b = (TextView) view.findViewById(C4662R.id.bnav_remain_stall_text);
            this.f31880c = (TextView) view.findViewById(C4662R.id.bnav_remain_stall_standard);
            this.f31881d = (TextView) view.findViewById(C4662R.id.bnav_remain_stall_power);
            this.f31882e = (TextView) view.findViewById(C4662R.id.bnav_floor);
            this.f31883f = view.findViewById(C4662R.id.bnav_progress);
            this.f31884g = view.findViewById(C4662R.id.bnav_remain_stall_progress_container);
        }

        /* JADX INFO: renamed from: a */
        public void m33876a(C6951v.a aVar) {
            ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) this.f31883f.getLayoutParams();
            float fM36831b = aVar.m36831b() / aVar.m36833d();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRemainStallAdapter", "itemData.getLeft()-->" + aVar.m36831b() + ", itemData.getTotal() = " + aVar.m36833d() + ", percent = " + fM36831b);
            }
            if (fM36831b > 1.0f) {
                fM36831b = 1.0f;
            }
            c0718b.f3346V = fM36831b;
            this.f31883f.setLayoutParams(c0718b);
            boolean zM36834e = aVar.m36834e();
            View view = this.f31884g;
            if (zM36834e) {
                C7080b.m37787a(view, C4662R.drawable.bn_bg_rg_remain_stall_item_progress_tesla);
            } else {
                C7080b.m37787a(view, C4662R.drawable.bn_bg_rg_remain_stall_item_progress);
            }
        }
    }

    public C6730b(List<C6951v.a> list) {
        this.f31874a = list;
        int iM37805e = C7080b.m37805e(C4662R.dimen.navi_dimens_2dp);
        this.f31877d = iM37805e;
        int iM37805e2 = C7080b.m37805e(C4662R.dimen.navi_dimens_28dp);
        int widthPixels = ScreenUtil.getInstance().getWidthPixels() - iM37805e2;
        this.f31876c = widthPixels;
        int iM37599g = C7050b.m37599g() - iM37805e2;
        this.f31875b = iM37599g;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRemainStallAdapter", "marginWidth-->" + iM37805e);
            enumC7268i.m38122e("RGRemainStallAdapter", "getLandLeftContentWidth-->" + C7050b.m37599g());
            enumC7268i.m38122e("RGRemainStallAdapter", "mVerticalRecyclerViewWidth-->" + widthPixels + ", mHorizonRecyclerViewWidth = " + iM37599g);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i10) {
        C6951v.a aVar2 = this.f31874a.get(i10);
        C6951v.b bVarM36830a = aVar2.m36830a();
        boolean zM36834e = aVar2.m36834e();
        if (zM36834e) {
            C7080b.m37787a(aVar.itemView, C4662R.drawable.nsdk_bg_remain_stall_item_tesla);
        } else {
            C7080b.m37787a(aVar.itemView, C4662R.drawable.nsdk_bg_remain_stall_item);
        }
        aVar.f31878a.setVisibility((!zM36834e || bVarM36830a == null) ? 8 : 0);
        aVar.f31880c.setVisibility((!zM36834e || bVarM36830a == null) ? 8 : 0);
        aVar.f31881d.setVisibility((!zM36834e || bVarM36830a == null) ? 8 : 0);
        if (zM36834e && bVarM36830a != null) {
            aVar.f31880c.setText(bVarM36830a.m36837c());
            String strM36835a = TextUtils.isEmpty(bVarM36830a.m36836b()) ? bVarM36830a.m36835a() : bVarM36830a.m36836b();
            boolean zIsEmpty = TextUtils.isEmpty(strM36835a);
            TextView textView = aVar.f31881d;
            if (zIsEmpty) {
                textView.setVisibility(8);
            } else {
                textView.setText(strM36835a);
            }
            if (TextUtils.isEmpty(bVarM36830a.m36836b())) {
                boolean zIsEmpty2 = TextUtils.isEmpty(bVarM36830a.m36835a());
                ImageView imageView = aVar.f31878a;
                if (zIsEmpty2) {
                    imageView.setVisibility(8);
                } else {
                    C7080b.m37789a(imageView, C4662R.drawable.nsdk_dest_remain_stall_item_slow_charge);
                }
            } else {
                C7080b.m37789a(aVar.f31878a, C4662R.drawable.nsdk_dest_remain_stall_item_fast_charge);
            }
        }
        aVar.f31882e.setText(aVar2.m36832c());
        String str = "已满";
        if (!zM36834e || bVarM36830a == null) {
            TextView textView2 = aVar.f31879b;
            if (aVar2.m36831b() > 0) {
                str = "空" + aVar2.m36831b();
            }
            textView2.setText(str);
            aVar.f31879b.setTextColor(aVar2.m36831b() <= 0 ? -45747 : -16072814);
        } else if (aVar2.m36831b() <= 0) {
            aVar.f31879b.setText("已满");
            aVar.f31879b.setTextColor(-45747);
        } else {
            String str2 = "空" + aVar2.m36831b();
            SpannableString spannableString = new SpannableString(str2 + WatchConstant.FAT_FS_ROOT + aVar2.m36833d());
            spannableString.setSpan(new ForegroundColorSpan(-16072814), 0, str2.length(), 0);
            C7080b.m37791a(aVar.f31879b, C4662R.color.bnav_park_tip_total_common_text_color);
            aVar.f31879b.setText(spannableString);
        }
        aVar.m33876a(aVar2);
        RecyclerView.C1135q c1135q = (RecyclerView.C1135q) aVar.itemView.getLayoutParams();
        boolean zM35163G0 = C6828x.m34987a().m35163G0();
        int i11 = zM35163G0 ? this.f31876c : this.f31875b;
        if (this.f31874a.size() == 1) {
            ((ViewGroup.MarginLayoutParams) c1135q).width = -1;
        } else if (this.f31874a.size() == 2) {
            ((ViewGroup.MarginLayoutParams) c1135q).width = (this.f31877d + i11) / 2;
        } else if (this.f31874a.size() == 3) {
            ((ViewGroup.MarginLayoutParams) c1135q).width = ((this.f31877d * 2) + i11) / 3;
        } else if (this.f31874a.size() > 3) {
            ((ViewGroup.MarginLayoutParams) c1135q).width = (((this.f31877d * 2) + i11) / 3) - C7080b.m37805e(C4662R.dimen.navi_dimens_5dp);
        }
        aVar.itemView.setLayoutParams(c1135q);
        if (i10 != 0) {
            ((ViewGroup.MarginLayoutParams) c1135q).leftMargin = -this.f31877d;
        } else {
            ((ViewGroup.MarginLayoutParams) c1135q).leftMargin = 0;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRemainStallAdapter", "isOrientationPortrait-->" + zM35163G0 + ", recyclerViewWidth = " + i11 + ", params.width = " + ((ViewGroup.MarginLayoutParams) c1135q).width);
        }
        aVar.itemView.setLayoutParams(c1135q);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        List<C6951v.a> list = this.f31874a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public a onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(this, C7080b.m37783a(C6784b.m34169g0().m34226e(), C4662R.layout.nsdk_layout_rg_remain_stall_item, viewGroup, false));
    }

    /* JADX INFO: renamed from: a */
    public void m33875a(List<C6951v.a> list) {
        this.f31874a = list;
        notifyDataSetChanged();
    }
}
