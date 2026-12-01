package com.baidu.navisdk.p159ui.routeguide.utils;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7052d extends RecyclerView.AbstractC1126h<c> {

    /* JADX INFO: renamed from: a */
    private ArrayList<String> f34360a;

    /* JADX INFO: renamed from: b */
    private HashMap<String, InterfaceC7053e> f34361b;

    /* JADX INFO: renamed from: c */
    private b f34362c;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.d$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f34363a;

        public a(c cVar) {
            this.f34363a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7052d.this.f34362c.mo28843a(view, this.f34363a.getAdapterPosition());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.d$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo28843a(View view, int i10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.d$c */
    public class c extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        TextView f34365a;

        public c(C7052d c7052d, TextView textView) {
            super(textView);
            this.f34365a = textView;
        }
    }

    public C7052d(C7051c.f3<String, InterfaceC7053e> f3Var) {
        this.f34360a = new ArrayList<>();
        new HashMap();
        this.f34361b = f3Var;
        this.f34360a = f3Var.f34354a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i10) {
        cVar.f34365a.setText(m37675b().get(i10));
        if (this.f34362c != null) {
            cVar.f34365a.setOnClickListener(new a(cVar));
        }
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<String> m37675b() {
        return this.f34360a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return m37675b().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public c onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new c(this, (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C4662R.layout.nsdk_layout_rg_mapmode_debug_text, viewGroup, false));
    }

    /* JADX INFO: renamed from: a */
    public void m37673a(b bVar) {
        this.f34362c = bVar;
    }

    /* JADX INFO: renamed from: a */
    public HashMap<String, InterfaceC7053e> m37672a() {
        return this.f34361b;
    }
}
