package com.baidu.navisdk.module.newguide.settings;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.settings.drag.C5139a;
import com.baidu.navisdk.module.newguide.settings.model.C5152e;
import com.baidu.navisdk.module.newguide.settings.p131i.InterfaceC5146a;
import com.baidu.navisdk.module.newguide.settings.viewholder.C5161a;
import com.baidu.navisdk.module.newguide.settings.viewholder.C5162b;
import com.baidu.navisdk.module.newguide.settings.viewholder.C5163c;
import com.baidu.navisdk.module.newguide.settings.viewholder.C5164d;
import com.baidu.navisdk.module.newguide.settings.viewholder.C5165e;
import com.baidu.navisdk.module.newguide.settings.viewholder.C5166f;
import com.baidu.navisdk.module.newguide.settings.viewholder.C5167g;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSwitchItem;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingNewTextRadioGroup;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.h */
/* JADX INFO: loaded from: classes2.dex */
public class C5144h extends RecyclerView.AbstractC1126h<c> implements C5139a.a {

    /* JADX INFO: renamed from: a */
    private ArrayList<C5152e> f24850a;

    /* JADX INFO: renamed from: c */
    private View.OnClickListener f24852c;

    /* JADX INFO: renamed from: d */
    private BNSettingNewTextRadioGroup.InterfaceC5374a f24853d;

    /* JADX INFO: renamed from: e */
    private a f24854e;

    /* JADX INFO: renamed from: f */
    private BNSettingExplainSwitchItem.InterfaceC5373c f24855f;

    /* JADX INFO: renamed from: g */
    private InterfaceC5146a f24856g;

    /* JADX INFO: renamed from: b */
    private boolean f24851b = false;

    /* JADX INFO: renamed from: h */
    private Map<String, b> f24857h = new HashMap();

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.h$a */
    public interface a {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.h$d */
    public static class d extends c {
        public d(View view) {
            super(view);
        }

        /* JADX INFO: renamed from: a */
        public void m24007a() {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            this.itemView.setVisibility(8);
        }
    }

    public C5144h(ArrayList<C5152e> arrayList, InterfaceC5146a interfaceC5146a) {
        this.f24850a = arrayList;
        this.f24856g = interfaceC5146a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onViewDetachedFromWindow(c cVar) {
        super.onViewDetachedFromWindow(cVar);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageAdapter", "onViewDetachedFromWindow: ");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(c cVar) {
        super.onViewRecycled(cVar);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageAdapter", "onViewRecycled: ");
        }
    }

    @Override // com.baidu.navisdk.module.newguide.settings.drag.C5139a.a
    /* JADX INFO: renamed from: c */
    public boolean mo23943c(int i10) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        ArrayList<C5152e> arrayList = this.f24850a;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        boolean z10 = this.f24851b;
        ArrayList<C5152e> arrayList = this.f24850a;
        return z10 ? arrayList.get(i10).f24884a + 100 : arrayList.get(i10).f24884a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public c onCreateViewHolder(ViewGroup viewGroup, int i10) {
        b c5163c;
        Context context = viewGroup.getContext();
        if (this.f24851b) {
            d dVar = new d(C7080b.m37783a(viewGroup.getContext(), C4662R.layout.nsdk_layout_rg_setting_group_title_item, viewGroup, false));
            Map<String, b> map = this.f24857h;
            StringBuilder sb2 = new StringBuilder();
            int i11 = i10 - 100;
            sb2.append(i11);
            sb2.append("SettingsGroupType");
            if (map.get(sb2.toString()) != null) {
                if (this.f24857h.get(i11 + "SettingsGroupType").mo24005a()) {
                    dVar.m24007a();
                }
            }
            return dVar;
        }
        if (i10 == 1) {
            return new C5166f(viewGroup.getContext(), C7080b.m37783a(viewGroup.getContext(), C4662R.layout.nsdk_layout_rg_setting_shortcut_item, viewGroup, false), this.f24855f, this.f24854e, this.f24856g);
        }
        if (i10 == 2) {
            c5163c = new C5163c(context, C7080b.m37783a(viewGroup.getContext(), C4662R.layout.nsdk_layout_rg_setting_navi_route_item, viewGroup, false), this.f24852c, this.f24854e, this.f24856g, this.f24855f);
        } else if (i10 == 3) {
            c5163c = new C5165e(C7080b.m37783a(viewGroup.getContext(), C4662R.layout.nsdk_layout_rg_setting_navi_voice_item, viewGroup, false), this.f24852c, this.f24853d, this.f24854e, this.f24856g);
        } else if (i10 == 4) {
            c5163c = new C5164d(C7080b.m37783a(viewGroup.getContext(), C4662R.layout.nsdk_layout_rg_setting_navi_show_item, viewGroup, false), this.f24855f, this.f24853d, this.f24854e, this.f24856g);
        } else {
            if (i10 == 6) {
                View viewM37783a = C7080b.m37783a(viewGroup.getContext(), C4662R.layout.nsdk_layout_rg_setting_ai_human_item, viewGroup, false);
                return new C5161a(viewM37783a.getContext(), viewM37783a, null, this.f24852c, this.f24853d, this.f24856g);
            }
            if (i10 == 7) {
                View viewM37783a2 = C7080b.m37783a(viewGroup.getContext(), C4662R.layout.nsdk_layout_rg_setting_navi_voice_square_item, viewGroup, false);
                return new C5167g(viewM37783a2.getContext(), viewM37783a2, null, this.f24852c, this.f24853d, this.f24856g);
            }
            c5163c = new C5162b(C7080b.m37783a(viewGroup.getContext(), C4662R.layout.nsdk_layout_rg_setting_navi_assist_func_item, viewGroup, false), this.f24852c, this.f24855f, this.f24853d, this.f24854e, this.f24856g);
        }
        this.f24857h.put(i10 + "SettingsGroupType", c5163c);
        return c5163c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsPageAdapter", "onDetachedFromRecyclerView: ");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.h$c */
    public static abstract class c extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        protected TextView f24858a;

        public c(View view) {
            super(view);
            this.f24858a = (TextView) view.findViewById(C4662R.id.bn_rg_setting_group_title_func);
        }

        /* JADX INFO: renamed from: a */
        public void mo24004a(C5152e c5152e) {
            int i10 = c5152e.f24884a;
            this.f24858a.setText(c5152e.f24885b);
        }

        /* JADX INFO: renamed from: a */
        public <T extends View> T m24006a(int i10) {
            return (T) this.itemView.findViewById(i10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.h$b */
    public static class b extends c {
        public b(int i10, View view, a aVar) {
            super(view);
            view.setTag(Integer.valueOf(i10));
        }

        @Override // com.baidu.navisdk.module.newguide.settings.C5144h.c
        /* JADX INFO: renamed from: a */
        public void mo24004a(C5152e c5152e) {
            super.mo24004a(c5152e);
            this.itemView.setTag(Integer.valueOf(c5152e.f24884a));
        }

        /* JADX INFO: renamed from: a */
        public boolean mo24005a() {
            return false;
        }
    }

    @Override // com.baidu.navisdk.module.newguide.settings.drag.C5139a.a
    /* JADX INFO: renamed from: a */
    public boolean mo23941a(int i10) {
        return true;
    }

    @Override // com.baidu.navisdk.module.newguide.settings.drag.C5139a.a
    /* JADX INFO: renamed from: b */
    public void mo23942b(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public void m23999a(View.OnClickListener onClickListener, BNSettingNewTextRadioGroup.InterfaceC5374a interfaceC5374a, a aVar, BNSettingExplainSwitchItem.InterfaceC5373c interfaceC5373c) {
        this.f24852c = onClickListener;
        this.f24853d = interfaceC5374a;
        this.f24855f = interfaceC5373c;
    }

    /* JADX INFO: renamed from: a */
    public void m24002a(ArrayList<C5152e> arrayList) {
        this.f24850a = arrayList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i10) {
        cVar.mo24004a(this.f24850a.get(i10));
    }

    @Override // com.baidu.navisdk.module.newguide.settings.drag.C5139a.a
    /* JADX INFO: renamed from: a */
    public void mo23940a(int i10, int i11) {
    }
}
