package com.baidu.navisdk.p159ui.chargelist;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6660b;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6656b extends RecyclerView.AbstractC1126h<e> {

    /* JADX INFO: renamed from: a */
    private ArrayList<C6660b> f31461a;

    /* JADX INFO: renamed from: b */
    private ArrayList<Integer> f31462b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    private c f31463c = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.b$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ e f31464a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C6660b f31465b;

        public a(e eVar, C6660b c6660b) {
            this.f31464a = eVar;
            this.f31465b = c6660b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (-1 == this.f31464a.getAdapterPosition()) {
                return;
            }
            C7411b.m39083r().mo21702a("20.0.18.2", this.f31465b.m33549b() + "");
            if (C6656b.this.f31463c != null) {
                HashSet hashSet = new HashSet();
                if (this.f31464a.getAdapterPosition() == 0) {
                    hashSet.add(Integer.valueOf(((C6660b) C6656b.this.f31461a.get(0)).m33549b()));
                    for (C6660b c6660b : C6656b.this.f31461a) {
                        if (c6660b.m33549b() != 0) {
                            c6660b.m33548a(false);
                        }
                    }
                } else {
                    C6660b c6660b2 = this.f31465b;
                    c6660b2.m33548a(!c6660b2.m33550c());
                    for (C6660b c6660b3 : C6656b.this.f31461a) {
                        if (c6660b3.m33550c()) {
                            hashSet.add(Integer.valueOf(c6660b3.m33549b()));
                        }
                    }
                }
                C6656b.this.f31463c.mo33500a(hashSet);
                C6656b.this.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.b$b */
    public class b extends e {
        public b(C6656b c6656b, View view) {
            super(c6656b, view);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.b$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo33500a(Set<Integer> set);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.b$d */
    public class d extends e {
        public d(C6656b c6656b, View view) {
            super(c6656b, view);
            this.f31467a = (TextView) view.findViewById(C4662R.id.bnavi_ele_type);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.b$e */
    public class e extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        TextView f31467a;

        public e(C6656b c6656b, View view) {
            super(view);
        }
    }

    public C6656b(Context context, ArrayList<C6660b> arrayList) {
        this.f31461a = new ArrayList<>();
        this.f31461a = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(e eVar, int i10) {
        C6660b c6660b = this.f31461a.get(i10);
        if (eVar.f31467a != null) {
            if (this.f31462b.size() <= 0) {
                eVar.f31467a.setText(c6660b.m33547a());
            } else {
                for (int i11 = 0; i11 < this.f31462b.size() - 1 && this.f31462b.get(i11).intValue() != c6660b.m33549b(); i11++) {
                    eVar.f31467a.setText(c6660b.m33547a());
                }
            }
            boolean zM33550c = c6660b.m33550c();
            TextView textView = eVar.f31467a;
            if (zM33550c) {
                textView.setSelected(true);
                eVar.f31467a.setBackgroundResource(C4662R.drawable.nsdk_energy_charge_tv_select);
                eVar.f31467a.setTextColor(Color.parseColor("#FF1FCCA1"));
            } else {
                textView.setSelected(false);
                eVar.f31467a.setBackgroundResource(C4662R.drawable.nsdk_energy_charge_tv_noselect);
                eVar.f31467a.setTextColor(Color.parseColor("#FF11141A"));
            }
        }
        eVar.itemView.setOnClickListener(new a(eVar, c6660b));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.f31461a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        return i10 == 0 ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public e onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return i10 == 0 ? new b(this, LayoutInflater.from(viewGroup.getContext()).inflate(C4662R.layout.bnav_layout_charge_list_filter_item_all, viewGroup, false)) : new d(this, LayoutInflater.from(viewGroup.getContext()).inflate(C4662R.layout.bnav_layout_charge_list_filter_item_other, viewGroup, false));
    }

    /* JADX INFO: renamed from: a */
    public void m33498a(c cVar) {
        this.f31463c = cVar;
    }
}
