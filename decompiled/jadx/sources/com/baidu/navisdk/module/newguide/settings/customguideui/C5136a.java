package com.baidu.navisdk.module.newguide.settings.customguideui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.customguideui.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5136a extends RecyclerView.AbstractC1126h<c> {

    /* JADX INFO: renamed from: a */
    private ArrayList<C5137b> f24741a;

    /* JADX INFO: renamed from: b */
    private b f24742b;

    /* JADX INFO: renamed from: c */
    private Context f24743c;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.customguideui.a$a */
    public class a implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f24744a;

        public a(c cVar) {
            this.f24744a = cVar;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            C5136a.this.m23900a(this.f24744a, z10);
            if (C5136a.this.f24742b != null) {
                C5136a.this.f24742b.mo23901a(this.f24744a.getAdapterPosition(), z10);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.customguideui.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo23901a(int i10, boolean z10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.customguideui.a$c */
    public static class c extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        TextView f24746a;

        /* JADX INFO: renamed from: b */
        CheckBox f24747b;

        /* JADX INFO: renamed from: c */
        ImageView f24748c;

        public c(View view) {
            super(view);
            this.f24746a = (TextView) view.findViewById(C4662R.id.custom_item_text);
            this.f24747b = (CheckBox) view.findViewById(C4662R.id.custom_item_image);
            this.f24748c = (ImageView) view.findViewById(C4662R.id.custom_item_stroke);
        }
    }

    public C5136a(ArrayList<C5137b> arrayList, Context context) {
        new ArrayList();
        this.f24741a = arrayList;
        this.f24743c = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ImageRecyclerView", "此处进入了onBindViewHolder方法");
            enumC7268i.m38122e("ImageRecyclerView before : ", this.f24741a.get(i10).toString());
        }
        cVar.f24746a.setText(this.f24741a.get(i10).m23905c());
        cVar.f24747b.setButtonDrawable(this.f24741a.get(i10).m23904b());
        boolean zM23903a = this.f24741a.get(i10).m23903a();
        m23900a(cVar, zM23903a);
        cVar.f24747b.setChecked(zM23903a);
        cVar.f24747b.setOnCheckedChangeListener(new a(cVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.f24741a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public c onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new c(C7080b.m37783a(this.f24743c, C4662R.layout.nsdk_custom_guide_item, viewGroup, false));
    }

    /* JADX INFO: renamed from: a */
    public void m23898a(b bVar) {
        this.f24742b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m23900a(c cVar, boolean z10) {
        if (z10) {
            cVar.f24748c.setVisibility(0);
        } else {
            cVar.f24748c.setVisibility(4);
        }
    }
}
