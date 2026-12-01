package com.baidu.navisdk.module.plate.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.model.datastruct.C4876c0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class BNPassportView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private TextView f25451a;

    /* JADX INFO: renamed from: b */
    private TextView f25452b;

    /* JADX INFO: renamed from: c */
    private String f25453c;

    /* JADX INFO: renamed from: d */
    private String f25454d;

    /* JADX INFO: renamed from: e */
    private final ArrayList<String> f25455e;

    /* JADX INFO: renamed from: f */
    private final HashMap<String, ArrayList<C4876c0>> f25456f;

    /* JADX INFO: renamed from: g */
    private final Comparator<C4876c0> f25457g;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.BNPassportView$a */
    public class C5216a implements Comparator<C4876c0> {
        public C5216a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C4876c0 c4876c0, C4876c0 c4876c1) {
            if (TextUtils.isEmpty(BNPassportView.this.f25454d)) {
                int iM21085p = C4666b.m21085p();
                boolean z10 = c4876c0.f23076h == iM21085p;
                if (z10 != (c4876c1.f23076h == iM21085p)) {
                    return z10 ? -1 : 1;
                }
            }
            int iCompare = Integer.compare(c4876c1.m22051a(), c4876c0.m22051a());
            return iCompare != 0 ? iCompare : Integer.compare(Integer.parseInt(c4876c0.f23069a.substring(1)), Integer.parseInt(c4876c1.f23069a.substring(1)));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.BNPassportView$b */
    public class C5217b {
        public C5217b() {
        }
    }

    public BNPassportView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f25455e = new ArrayList<>();
        this.f25456f = new HashMap<>();
        this.f25457g = new C5216a();
        m24708a(context);
        m24710b();
    }

    /* JADX INFO: renamed from: a */
    private void m24709a(C4876c0 c4876c0) {
        if (c4876c0 == null) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f25454d);
            TextView textView = this.f25451a;
            if (zIsEmpty) {
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else if (textView != null) {
                textView.setVisibility(0);
                this.f25451a.setText("绑定通行证，路线更精准");
            }
            TextView textView2 = this.f25452b;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            C7411b.m39083r().m39087a("45.0.18.1777", this.f25453c, TextUtils.isEmpty(this.f25454d) ? "0" : "1", "4");
            return;
        }
        TextView textView3 = this.f25451a;
        if (textView3 != null) {
            textView3.setVisibility(0);
            this.f25451a.setText(c4876c0.f23075g);
        }
        TextView textView4 = this.f25452b;
        if (textView4 != null) {
            textView4.setVisibility(0);
            this.f25452b.setText(c4876c0.m22052b());
            setStatusTextStyle(c4876c0.m22051a());
        }
        C7411b.m39083r().m39087a("45.0.18.1777", this.f25453c, TextUtils.isEmpty(this.f25454d) ? "0" : "1", c4876c0.m22051a() + "");
    }

    /* JADX INFO: renamed from: b */
    private void m24711b(String str) {
        ArrayList<C4876c0> arrayList = this.f25456f.get(str);
        if (arrayList == null || arrayList.isEmpty()) {
            m24709a((C4876c0) null);
            return;
        }
        if (EnumC7268i.CAR_PLATE.m38120d()) {
            Iterator<C4876c0> it = arrayList.iterator();
            while (it.hasNext()) {
                EnumC7268i.CAR_PLATE.m38122e("PassportInfo: ", it.next().toString());
            }
        }
        if (TextUtils.isEmpty(this.f25454d) || !str.equals(this.f25454d)) {
            Collections.sort(arrayList, this.f25457g);
            m24709a(arrayList.get(0));
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            for (int i11 = 0; i11 < this.f25455e.size(); i11++) {
                if (Objects.equals(arrayList.get(i10).f23069a, this.f25455e.get(i11))) {
                    arrayList2.add(arrayList.get(i10));
                }
            }
        }
        if (arrayList2.isEmpty()) {
            m24709a((C4876c0) null);
        } else {
            Collections.sort(arrayList2, this.f25457g);
            m24709a((C4876c0) arrayList2.get(0));
        }
    }

    private void setStatusTextStyle(int i10) {
        TextView textView = this.f25452b;
        if (textView != null) {
            if (i10 == 2) {
                textView.setTextColor(Color.parseColor("#3377FF"));
                this.f25452b.setBackground(m24706a(Color.parseColor("#E6EEFF")));
            } else if (i10 == 3) {
                textView.setTextColor(Color.parseColor("#0EB38A"));
                this.f25452b.setBackground(m24706a(Color.parseColor("#F0FCF9")));
            } else {
                textView.setTextColor(Color.parseColor("#FF8000"));
                this.f25452b.setBackground(m24706a(Color.parseColor("#FFF2E6")));
            }
        }
    }

    public BNPassportView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public BNPassportView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m24708a(Context context) {
        LayoutInflater.from(context).inflate(C4662R.layout.bnav_plate_limit_passport_layout, (ViewGroup) this, true);
        this.f25451a = (TextView) findViewById(C4662R.id.tv_pp_name);
        this.f25452b = (TextView) findViewById(C4662R.id.tv_pp_status);
    }

    /* JADX INFO: renamed from: a */
    private GradientDrawable m24706a(int i10) {
        int iDip2px = ScreenUtil.getInstance().dip2px(2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(iDip2px);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: a */
    public void m24713a(String str) {
        m24711b(str);
    }

    /* JADX INFO: renamed from: a */
    public void m24712a() {
        this.f25454d = null;
        this.f25456f.clear();
        this.f25455e.clear();
    }

    /* JADX INFO: renamed from: b */
    private void m24710b() {
        new C5217b();
    }
}
