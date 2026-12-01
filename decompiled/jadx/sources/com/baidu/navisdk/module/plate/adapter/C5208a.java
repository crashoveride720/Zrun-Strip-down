package com.baidu.navisdk.module.plate.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.target.ImageLoaderCustomViewTarget;
import com.baidu.navisdk.module.plate.InterfaceC5211c;
import com.baidu.navisdk.module.plate.base.C5210a;
import com.baidu.navisdk.module.routepreference.C5264c;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5350b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNFlowLayout;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.ScreenUtil;
import java.util.List;
import p426k1.C15182h;

/* JADX INFO: renamed from: com.baidu.navisdk.module.plate.adapter.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5208a extends RecyclerView.AbstractC1126h<f> {

    /* JADX INFO: renamed from: a */
    private final Context f25389a;

    /* JADX INFO: renamed from: b */
    private int f25390b;

    /* JADX INFO: renamed from: c */
    private int f25391c;

    /* JADX INFO: renamed from: d */
    private int f25392d = 0;

    /* JADX INFO: renamed from: e */
    private e f25393e;

    /* JADX INFO: renamed from: f */
    private InterfaceC5211c f25394f;

    /* JADX INFO: renamed from: g */
    private List<C5210a> f25395g;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.adapter.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean zM38017d = C7257c0.m38017d(C5208a.this.f25389a);
            C5208a c5208a = C5208a.this;
            if (!zM38017d) {
                TipTool.onCreateToastDialog(c5208a.f25389a, "当前无网络，车牌限行不可用");
                return;
            }
            int i10 = c5208a.f25390b;
            C5208a c5208a2 = C5208a.this;
            if (i10 >= 10) {
                TipTool.onCreateToastDialog(c5208a2.f25389a, "添加车辆已达上限，请删除车辆后添加");
            } else if (c5208a2.f25393e != null) {
                C5208a.this.f25393e.mo24684a(C5208a.this.f25391c);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.adapter.a$b */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f25397a;

        public b(int i10) {
            this.f25397a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i10 = C5208a.this.f25392d;
            int i11 = this.f25397a;
            if (i10 == i11) {
                return;
            }
            C5208a.this.f25392d = i11;
            boolean zM38017d = C7257c0.m38017d(C5208a.this.f25389a);
            C5208a c5208a = C5208a.this;
            if (!zM38017d) {
                TipTool.onCreateToastDialog(c5208a.f25389a, "当前无网络，车牌限行不可用");
                return;
            }
            if (c5208a.f25393e != null) {
                C5208a.this.f25393e.mo24685a((C5210a) C5208a.this.f25395g.get(this.f25397a), C5208a.this.f25394f);
            }
            if (((C5210a) C5208a.this.f25395g.get(this.f25397a)).f25422j == 3) {
                C5350b.m25536f().mo25532b(true);
            } else {
                C5264c.m25052a(((C5210a) C5208a.this.f25395g.get(this.f25397a)).f25422j, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.adapter.a$c */
    public class c extends ImageLoaderCustomViewTarget<Drawable> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f25399a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ f f25400b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f25401c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C5208a c5208a, View view, int i10, f fVar, int i11) {
            super(view);
            this.f25399a = i10;
            this.f25400b = fVar;
            this.f25401c = i11;
        }

        @Override // com.baidu.navisdk.imageloader.target.ImageLoaderCustomViewTarget
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onImageLoaderResourceReady(Drawable drawable) {
            if (this.f25399a == ((Integer) this.f25400b.f25409f.getTag(C4662R.id.nsdk_limit_icon_tag)).intValue()) {
                this.f25400b.f25408e.setVisibility(8);
                this.f25400b.f25409f.setVisibility(0);
                this.f25400b.f25409f.setImageDrawable(drawable);
            }
        }

        @Override // com.baidu.navisdk.imageloader.target.ImageLoaderCustomViewTarget
        public void onImageLoaderLoadFailed(Drawable drawable) {
            if (this.f25399a == ((Integer) this.f25400b.f25409f.getTag(C4662R.id.nsdk_limit_icon_tag)).intValue()) {
                this.f25400b.f25409f.setVisibility(8);
                this.f25400b.f25408e.setVisibility(0);
                this.f25400b.f25408e.setImageResource(this.f25401c);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.adapter.a$d */
    public class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f25402a;

        public d(int i10) {
            this.f25402a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C5208a.this.f25393e == null || C5208a.this.f25395g == null) {
                return;
            }
            boolean zM38017d = C7257c0.m38017d(C5208a.this.f25389a);
            C5208a c5208a = C5208a.this;
            if (zM38017d) {
                c5208a.f25393e.mo24686a(((C5210a) C5208a.this.f25395g.get(this.f25402a)).f25413a);
            } else {
                TipTool.onCreateToastDialog(c5208a.f25389a, "当前无网络，请稍后再试");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.adapter.a$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo24684a(int i10);

        /* JADX INFO: renamed from: a */
        void mo24685a(C5210a c5210a, InterfaceC5211c interfaceC5211c);

        /* JADX INFO: renamed from: a */
        void mo24686a(String str);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.adapter.a$f */
    public static class f extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        private final TextView f25404a;

        /* JADX INFO: renamed from: b */
        private final BNFlowLayout f25405b;

        /* JADX INFO: renamed from: c */
        private final RelativeLayout f25406c;

        /* JADX INFO: renamed from: d */
        private final ImageView f25407d;

        /* JADX INFO: renamed from: e */
        private final ImageView f25408e;

        /* JADX INFO: renamed from: f */
        private final ImageView f25409f;

        /* JADX INFO: renamed from: g */
        private final ImageView f25410g;

        /* JADX INFO: renamed from: h */
        private final View f25411h;

        /* JADX INFO: renamed from: i */
        private final View f25412i;

        public f(View view) {
            super(view);
            this.f25404a = (TextView) view.findViewById(C4662R.id.plate_title);
            this.f25405b = (BNFlowLayout) view.findViewById(C4662R.id.plate_label);
            this.f25406c = (RelativeLayout) view.findViewById(C4662R.id.plate_btn_edit_layout);
            this.f25407d = (ImageView) view.findViewById(C4662R.id.plate_edit_btn);
            this.f25408e = (ImageView) view.findViewById(C4662R.id.plate_car_type_image);
            this.f25409f = (ImageView) view.findViewById(C4662R.id.plate_car_icon_image);
            this.f25411h = view.findViewById(C4662R.id.plate_edit_container);
            this.f25412i = view.findViewById(C4662R.id.plate_add_container);
            this.f25410g = (ImageView) view.findViewById(C4662R.id.plate_edit_add);
        }
    }

    public C5208a(Context context, int i10, int i11) {
        this.f25389a = context;
        this.f25390b = i10;
    }

    /* JADX INFO: renamed from: b */
    private String m24671b(C5210a c5210a) {
        if (c5210a == null) {
            return "";
        }
        int i10 = c5210a.f25422j;
        if (i10 == 3) {
            int i11 = c5210a.f25426n;
            if (i11 == 1) {
                return "汽油";
            }
            if (i11 == 2) {
                return "柴油";
            }
            if (i11 == 3) {
                return "纯电";
            }
            return i11 == 4 ? "混动" : "";
        }
        int i12 = c5210a.f25426n;
        if (i10 == 2) {
            if (i12 == 0) {
                return "油车";
            }
            return i12 == 1 ? "纯电" : "";
        }
        if (i12 == 0) {
            return "油车";
        }
        if (i12 == 1) {
            return "纯电";
        }
        return i12 == 2 ? "混动" : "";
    }

    /* JADX INFO: renamed from: c */
    private String m24674c(C5210a c5210a) {
        if (c5210a == null) {
            return "";
        }
        int i10 = c5210a.f25425m;
        if (i10 == 1) {
            return "微型";
        }
        if (i10 == 2) {
            return "轻型";
        }
        if (i10 == 3) {
            return "中型";
        }
        return i10 == 4 ? "重型" : "";
    }

    /* JADX INFO: renamed from: d */
    private boolean m24676d(C5210a c5210a) {
        if (c5210a == null) {
            return false;
        }
        int i10 = c5210a.f25422j;
        if (i10 == 3) {
            int i11 = c5210a.f25426n;
            return i11 == 3 || i11 == 4;
        }
        int i12 = c5210a.f25426n;
        if (i10 == 2) {
            return i12 == 1;
        }
        return i12 == 1 || i12 == 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(f fVar, int i10) {
        f fVar2;
        int adapterPosition = fVar.getAdapterPosition();
        int i11 = this.f25390b;
        if (i11 >= 1) {
            if (i11 == adapterPosition) {
                fVar.f25411h.setVisibility(8);
                fVar.f25412i.setVisibility(0);
                if (m24672b()) {
                    fVar.f25410g.setImageDrawable(C15182h.m78401f(this.f25389a.getResources(), C4662R.drawable.bnav_plate_energy_limit_setting_add, null));
                } else {
                    fVar.f25410g.setImageDrawable(C15182h.m78401f(this.f25389a.getResources(), C4662R.drawable.bnav_plate_limit_setting_add, null));
                }
                fVar.f25412i.setOnClickListener(new a());
                return;
            }
            fVar.f25412i.setVisibility(8);
            fVar.f25411h.setVisibility(0);
            fVar.f25411h.setOnClickListener(new b(adapterPosition));
            if (this.f25395g != null) {
                fVar.f25404a.setText(this.f25395g.get(adapterPosition).f25413a);
                if (this.f25395g.get(adapterPosition).f25424l == 1 && m24672b()) {
                    fVar.f25411h.setBackground(C15182h.m78401f(this.f25389a.getResources(), C4662R.drawable.bnav_plate_limit_energy_select_bg, null));
                    fVar.f25407d.setImageDrawable(C15182h.m78401f(this.f25389a.getResources(), C4662R.drawable.bnav_plate_limit_setting_energy_edit, null));
                } else if (this.f25395g.get(adapterPosition).f25421i != 1 || m24672b()) {
                    fVar.f25411h.setBackground(C15182h.m78401f(this.f25389a.getResources(), C4662R.drawable.bnav_plate_limit_setting_no_select_bg, null));
                    fVar.f25407d.setImageDrawable(C15182h.m78401f(this.f25389a.getResources(), C4662R.drawable.bnav_plate_limit_setting_edit_no_select, null));
                } else if (m24676d(this.f25395g.get(adapterPosition))) {
                    fVar.f25411h.setBackground(C15182h.m78401f(this.f25389a.getResources(), C4662R.drawable.bnav_plate_limit_energy_select_bg, null));
                    fVar.f25407d.setImageDrawable(C15182h.m78401f(this.f25389a.getResources(), C4662R.drawable.bnav_plate_limit_setting_energy_edit, null));
                } else {
                    fVar.f25411h.setBackground(C15182h.m78401f(this.f25389a.getResources(), C4662R.drawable.bnav_plate_limit_setting_select_bg, null));
                    fVar.f25407d.setImageDrawable(C15182h.m78401f(this.f25389a.getResources(), C4662R.drawable.bnav_plate_limit_setting_edit, null));
                }
                m24669a(fVar.f25405b, this.f25395g.get(adapterPosition));
                String strM24697a = this.f25395g.get(adapterPosition).m24697a();
                int i12 = C4662R.drawable.bnav_plate_limit_setting_car_image;
                int i13 = this.f25395g.get(adapterPosition).f25422j;
                List<C5210a> list = this.f25395g;
                if (i13 == 1) {
                    if (list.get(adapterPosition).f25423k == 1) {
                        i12 = C4662R.drawable.bnav_plate_limit_setting_pickup_image;
                    } else {
                        i12 = (this.f25395g.get(adapterPosition).f25426n == 1 || this.f25395g.get(adapterPosition).f25426n == 2) ? C4662R.drawable.bnav_plate_limit_setting_energy_image : C4662R.drawable.bnav_plate_limit_setting_car_image;
                    }
                } else if (list.get(adapterPosition).f25422j == 2) {
                    i12 = C4662R.drawable.bnav_plate_limit_setting_motor_image;
                } else if (this.f25395g.get(adapterPosition).f25422j == 3) {
                    i12 = C4662R.drawable.bnav_plate_limit_setting_truck_image;
                }
                int i14 = i12;
                fVar.f25409f.setTag(C4662R.id.nsdk_limit_icon_tag, Integer.valueOf(i10));
                fVar2 = fVar;
                ImageLoader.with(this.f25389a).load(strM24697a).into(new c(this, fVar.f25408e, i10, fVar2, i14));
            } else {
                fVar2 = fVar;
            }
            fVar2.f25406c.setOnClickListener(new d(adapterPosition));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.f25390b + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public f onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new f(LayoutInflater.from(this.f25389a).inflate(C4662R.layout.bnav_plate_limit_setting_panel_recycle_layout, viewGroup, false));
    }

    /* JADX INFO: renamed from: b */
    private boolean m24672b() {
        return this.f25391c == 1;
    }

    /* JADX INFO: renamed from: a */
    private void m24669a(BNFlowLayout bNFlowLayout, C5210a c5210a) {
        if (bNFlowLayout == null) {
            return;
        }
        bNFlowLayout.removeAllViews();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, ScreenUtil.getInstance().dip2px(4), 0);
        String strM24668a = m24668a(c5210a);
        String strM24671b = m24671b(c5210a);
        String strM24674c = m24674c(c5210a);
        boolean zM24676d = m24676d(c5210a);
        if (!TextUtils.isEmpty(strM24674c)) {
            bNFlowLayout.addView(m24667a(strM24674c, zM24676d), layoutParams);
        }
        if (!TextUtils.isEmpty(strM24671b)) {
            bNFlowLayout.addView(m24667a(strM24671b, zM24676d), layoutParams);
        }
        if (TextUtils.isEmpty(strM24668a)) {
            return;
        }
        bNFlowLayout.addView(m24667a(strM24668a, zM24676d), layoutParams);
    }

    /* JADX INFO: renamed from: a */
    private TextView m24667a(String str, boolean z10) {
        int iDip2px = ScreenUtil.getInstance().dip2px(5);
        int iDip2px2 = ScreenUtil.getInstance().dip2px(1);
        TextView textView = new TextView(this.f25389a);
        textView.setText(str);
        textView.setPadding(iDip2px, 0, iDip2px, iDip2px2);
        textView.setGravity(17);
        Context context = this.f25389a;
        if (z10) {
            textView.setTextAppearance(context, C4662R.style.NSDK_PlateLabel_Energy);
            textView.setBackground(C15182h.m78401f(this.f25389a.getResources(), C4662R.drawable.nsdk_result_ui_bg_plate_limit_energy_label, null));
            return textView;
        }
        textView.setTextAppearance(context, C4662R.style.NSDK_PlateLabel);
        textView.setBackground(C15182h.m78401f(this.f25389a.getResources(), C4662R.drawable.nsdk_result_ui_bg_plate_limit_label, null));
        return textView;
    }

    /* JADX INFO: renamed from: a */
    private String m24668a(C5210a c5210a) {
        return (c5210a != null && c5210a.f25427o == 1) ? "ETC" : "";
    }

    /* JADX INFO: renamed from: a */
    public void m24680a() {
        if (this.f25393e != null) {
            this.f25393e = null;
        }
        this.f25394f = null;
    }

    /* JADX INFO: renamed from: a */
    public void m24682a(List<C5210a> list) {
        this.f25395g = list;
        this.f25390b = list.size();
        this.f25392d = 0;
    }
}
