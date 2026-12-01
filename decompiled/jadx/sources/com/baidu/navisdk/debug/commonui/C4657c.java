package com.baidu.navisdk.debug.commonui;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.debug.commonui.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4657c {

    /* JADX INFO: renamed from: a */
    private View f22204a = null;

    /* JADX INFO: renamed from: b */
    private Button f22205b = null;

    /* JADX INFO: renamed from: c */
    private TextView f22206c = null;

    /* JADX INFO: renamed from: d */
    private ListView f22207d = null;

    /* JADX INFO: renamed from: e */
    private d f22208e = null;

    /* JADX INFO: renamed from: f */
    private int f22209f = 1;

    /* JADX INFO: renamed from: g */
    private String f22210g = "";

    /* JADX INFO: renamed from: h */
    private InterfaceC4655a f22211h;

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.commonui.c$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C4657c.this.m20900c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.commonui.c$b */
    public class b implements View.OnTouchListener {
        public b(C4657c c4657c) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.commonui.c$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public String f22216a;

        /* JADX INFO: renamed from: b */
        public String f22217b;

        public e(String str, String str2) {
            this.f22216a = str;
            this.f22217b = str2;
        }
    }

    public C4657c(InterfaceC4655a interfaceC4655a) {
        this.f22211h = interfaceC4655a;
        m20895e();
    }

    /* JADX INFO: renamed from: e */
    private void m20895e() {
        View viewInflate = JarUtils.inflate(C4665a.m20958c().m20959a(), C4662R.layout.debug_common_layout, null);
        this.f22204a = viewInflate;
        this.f22205b = (Button) viewInflate.findViewById(C4662R.id.debug_refresh_btn);
        this.f22206c = (TextView) this.f22204a.findViewById(C4662R.id.debug_info_tv);
        this.f22207d = (ListView) this.f22204a.findViewById(C4662R.id.debug_key_value_lv);
        Button button = this.f22205b;
        if (button != null) {
            button.setOnClickListener(new a());
        }
        if (this.f22207d != null) {
            d dVar = new d();
            this.f22208e = dVar;
            this.f22207d.setAdapter((ListAdapter) dVar);
            this.f22207d.setOnTouchListener(new b(this));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20897a(String str, boolean z10) {
        if (this.f22206c == null || str == null) {
            return;
        }
        if (z10) {
            this.f22210g = "";
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f22209f;
        this.f22209f = i10 + 1;
        sb2.append(String.valueOf(i10));
        sb2.append("-");
        sb2.append(str);
        sb2.append("\n");
        sb2.append(this.f22210g);
        String string = sb2.toString();
        this.f22210g = string;
        this.f22206c.setText(string);
        if (this.f22209f > 9) {
            this.f22209f = 1;
            this.f22210g = "";
        }
    }

    /* JADX INFO: renamed from: b */
    public void m20899b() {
        this.f22204a.setVisibility(8);
    }

    /* JADX INFO: renamed from: c */
    public void m20900c() {
        InterfaceC4655a interfaceC4655a = this.f22211h;
        if (interfaceC4655a != null) {
            m20898a(interfaceC4655a.mo20886b());
            m20897a(this.f22211h.mo20885a(), false);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m20901d() {
        View view = this.f22204a;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.commonui.c$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public TextView f22213a;

        /* JADX INFO: renamed from: b */
        public TextView f22214b;

        private c() {
            this.f22213a = null;
            this.f22214b = null;
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.debug.commonui.c$d */
    public static class d extends BaseAdapter {

        /* JADX INFO: renamed from: a */
        private List<e> f22215a = new ArrayList();

        /* JADX INFO: renamed from: a */
        public e m20902a(int i10) {
            if (i10 < 0 || i10 >= this.f22215a.size()) {
                return null;
            }
            return this.f22215a.get(i10);
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f22215a.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            c cVar;
            if (view == null) {
                view = JarUtils.inflate(C4665a.m20958c().m20959a(), C4662R.layout.debug_common_listview_item, null);
                cVar = new c(null);
                cVar.f22213a = (TextView) view.findViewById(C4662R.id.debug_key_tv);
                cVar.f22214b = (TextView) view.findViewById(C4662R.id.debug_value_tv);
                view.setTag(cVar);
            } else {
                cVar = (c) view.getTag();
            }
            e eVarM20902a = m20902a(i10);
            if (eVarM20902a != null) {
                cVar.f22213a.setText(eVarM20902a.f22216a);
                cVar.f22214b.setText(eVarM20902a.f22217b);
                return view;
            }
            cVar.f22213a.setText("");
            cVar.f22214b.setText("");
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            return false;
        }

        /* JADX INFO: renamed from: a */
        public void m20903a(List<e> list) {
            this.f22215a.clear();
            if (list != null) {
                this.f22215a.addAll(list);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20898a(List<e> list) {
        d dVar = this.f22208e;
        if (dVar != null) {
            dVar.m20903a(list);
            this.f22208e.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: a */
    public View m20896a() {
        return this.f22204a;
    }
}
