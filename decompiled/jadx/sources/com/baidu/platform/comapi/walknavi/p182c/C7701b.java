package com.baidu.platform.comapi.walknavi.p182c;

import android.annotation.TargetApi;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.bikenavi.C3594R;
import com.baidu.platform.comapi.wnplatform.p223p.C7854e;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.c.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7701b extends C7702c {

    /* JADX INFO: renamed from: g */
    public int f37353g;

    /* JADX INFO: renamed from: h */
    public String f37354h;

    /* JADX INFO: renamed from: i */
    private String f37355i;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.c.b$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        private int f37356a;

        public a(int i10) {
            this.f37356a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Object tag;
            if (view == null || (tag = view.getTag()) == null || !(tag instanceof C7702c.a)) {
                return;
            }
            String item = C7701b.this.getItem(this.f37356a) != null ? C7701b.this.getItem(this.f37356a) : "";
            C7701b c7701b = C7701b.this;
            c7701b.f37354h = item;
            c7701b.f37355i = "";
            C7701b c7701b2 = C7701b.this;
            c7701b2.f37353g = this.f37356a;
            C7854e.m42312a(item, c7701b2.f37361d, true);
            C7701b.this.notifyDataSetChanged();
        }
    }

    public C7701b(ArrayList<String> arrayList) {
        super(arrayList);
        this.f37353g = -1;
    }

    @TargetApi(16)
    /* JADX INFO: renamed from: b */
    private void m41136b(String str, C7702c.a aVar, int i10) {
        if (this.f37353g != i10) {
            aVar.f37366c.setTextColor(-13488081);
            return;
        }
        if (getCount() == 1) {
            aVar.f37364a.setBackground(C7865a.m42371a(this.f37363f, C3594R.drawable.wsdk_bmbar_all_bac_press));
        } else if (i10 == 0) {
            if (this.f37360c) {
                aVar.f37364a.setBackground(C7865a.m42371a(this.f37363f, C3594R.drawable.wsdk_bmbar_middle_bac_press));
            } else {
                aVar.f37364a.setBackground(C7865a.m42371a(this.f37363f, C3594R.drawable.wsdk_bmbar_up_bac_press));
            }
        } else if (i10 != getCount() - 1 || this.f37360c) {
            aVar.f37364a.setBackground(C7865a.m42371a(this.f37363f, C3594R.drawable.wsdk_bmbar_middle_bac_press));
        } else {
            aVar.f37364a.setBackground(C7865a.m42371a(this.f37363f, C3594R.drawable.wsdk_bmbar_down_bac_press));
        }
        aVar.f37366c.setTextColor(-1);
        this.f37354h = getItem(this.f37353g);
    }

    /* JADX INFO: renamed from: a */
    public int m41137a() {
        String str = this.f37355i;
        for (int i10 = 0; i10 < getCount(); i10++) {
            if (TextUtils.equals(str, getItem(i10))) {
                this.f37353g = i10;
            }
        }
        return this.f37353g;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        C7702c.a aVar;
        String item = getItem(i10);
        if (item == null) {
            return null;
        }
        if (view == null) {
            view = C7865a.m42372a(this.f37363f, C3594R.layout.wsdk_bm_bar_item_indoor_a, null);
            view.setClickable(false);
            aVar = new C7702c.a();
            aVar.f37366c = (TextView) view.findViewById(C3594R.id.name);
            aVar.f37364a = view.findViewById(C3594R.id.bar_item);
            aVar.f37365b = (ImageView) view.findViewById(C3594R.id.indoor_loc_sanjiao);
            view.setTag(aVar);
        } else {
            aVar = (C7702c.a) view.getTag();
        }
        m41141a(i10, view, aVar);
        aVar.f37367d = null;
        aVar.f37368e = null;
        aVar.f37364a.setTag(aVar);
        aVar.f37364a.setOnClickListener(new a(i10));
        aVar.f37366c.setText(item);
        m41135a(item, aVar, i10);
        return view;
    }

    /* JADX INFO: renamed from: a */
    private void m41135a(String str, C7702c.a aVar, int i10) {
        m41138a(aVar);
        m41136b(str, aVar, i10);
    }

    /* JADX INFO: renamed from: a */
    public void m41138a(C7702c.a aVar) {
        if (this.f37360c) {
            return;
        }
        aVar.f37366c.setTextSize(1, 9.0f);
    }

    /* JADX INFO: renamed from: b */
    public void m41139b(String str) {
        this.f37355i = str;
    }
}
