package com.baidu.navisdk.p159ui.routeguide.module.diyspeak;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseExpandableListAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6958b extends BaseExpandableListAdapter {

    /* JADX INFO: renamed from: b */
    private Context f33883b;

    /* JADX INFO: renamed from: a */
    private C6962f.a[] f33882a = null;

    /* JADX INFO: renamed from: c */
    private long f33884c = -1;

    /* JADX INFO: renamed from: d */
    private InterfaceC6959c f33885d = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.b$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6962f.c f33886a;

        public a(C6962f.c cVar) {
            this.f33886a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6958b.this.f33885d != null) {
                C6958b.this.f33885d.mo36920a(this.f33886a.f33930c);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.b$b */
    public class b implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6962f.d f33888a;

        public b(C6962f.d dVar) {
            this.f33888a = dVar;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            C6958b c6958b;
            int length = this.f33888a.f33934b.length;
            int i10 = 0;
            while (true) {
                c6958b = C6958b.this;
                if (i10 >= length) {
                    break;
                }
                c6958b.f33884c = C6967k.m36988a(c6958b.f33884c, this.f33888a.f33934b[i10].f33924b, !z10 ? 1 : 0);
                i10++;
            }
            if (c6958b.f33885d != null) {
                C6958b.this.f33885d.mo36919a();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.b$c */
    public class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6962f.c f33890a;

        public c(C6962f.c cVar) {
            this.f33890a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6958b.this.f33885d != null) {
                C6958b.this.f33885d.mo36920a(this.f33890a.f33930c);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.b$d */
    public class d implements RadioGroup.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6962f.d f33892a;

        public d(C6962f.d dVar) {
            this.f33892a = dVar;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            C6958b c6958b = C6958b.this;
            long j10 = c6958b.f33884c;
            C6962f.b bVar = this.f33892a.f33934b[i10];
            c6958b.f33884c = C6967k.m36989a(j10, bVar.f33924b, bVar.f33926d);
            if (C6958b.this.f33885d != null) {
                C6958b.this.f33885d.mo36921b();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.b$e */
    public class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6962f.c f33894a;

        public e(C6962f.c cVar) {
            this.f33894a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6958b.this.f33885d != null) {
                C6958b.this.f33885d.mo36920a(this.f33894a.f33930c);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.b$f */
    public class f implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6962f.d f33896a;

        public f(C6962f.d dVar) {
            this.f33896a = dVar;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            int id2 = compoundButton.getId();
            C6958b c6958b = C6958b.this;
            c6958b.f33884c = C6967k.m36988a(c6958b.f33884c, this.f33896a.f33934b[id2].f33924b, !z10 ? 1 : 0);
            if (C6958b.this.f33885d != null) {
                C6958b.this.f33885d.mo36919a();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.b$g */
    public static class g {

        /* JADX INFO: renamed from: a */
        public TextView f33898a;

        /* JADX INFO: renamed from: b */
        public ImageView f33899b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.module.diyspeak.b$h */
    public static class h {

        /* JADX INFO: renamed from: a */
        public TextView f33900a;

        /* JADX INFO: renamed from: b */
        public ImageView f33901b;

        /* JADX INFO: renamed from: c */
        public CheckBox f33902c;
    }

    public C6958b(Context context) {
        this.f33883b = context;
    }

    /* JADX INFO: renamed from: a */
    private View m36908a(View view) {
        h hVar = new h();
        LinearLayout linearLayout = new LinearLayout(this.f33883b);
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, ScreenUtil.getInstance().dip2px(46)));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textView = new TextView(this.f33883b);
        hVar.f33900a = textView;
        linearLayout.addView(textView);
        textView.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_text_a));
        textView.setTextSize(0, C7080b.m37804d(C4662R.dimen.navi_dimens_13dp));
        ImageView imageView = new ImageView(this.f33883b);
        hVar.f33901b = imageView;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = C7080b.m37804d(C4662R.dimen.navi_dimens_4dp);
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(C4662R.drawable.nsdk_drawable_diyspeak_preview);
        linearLayout.addView(imageView);
        View view2 = new View(this.f33883b);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 1);
        layoutParams2.weight = 1.0f;
        linearLayout.addView(view2, layoutParams2);
        CheckBox checkBox = new CheckBox(this.f33883b);
        hVar.f33902c = checkBox;
        linearLayout.addView(checkBox);
        checkBox.setButtonDrawable(R.color.transparent);
        checkBox.setBackgroundResource(R.color.transparent);
        checkBox.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_rg_circle_checkbox_selector_big), (Drawable) null);
        checkBox.setCompoundDrawablePadding(C7080b.m37804d(C4662R.dimen.navi_dimens_20dp));
        checkBox.setText("  ");
        linearLayout.setTag(hVar);
        return linearLayout;
    }

    /* JADX INFO: renamed from: b */
    private View m36912b(View view, int i10, int i11) {
        C6962f.c cVar = this.f33882a[i10].f33922b[i11];
        LinearLayout linearLayout = new LinearLayout(this.f33883b);
        boolean z10 = true;
        linearLayout.setOrientation(1);
        int i12 = -1;
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        linearLayout.setPadding(0, C7080b.m37804d(C4662R.dimen.navi_dimens_16dp), 0, C7080b.m37804d(C4662R.dimen.navi_dimens_20dp));
        LinearLayout linearLayout2 = new LinearLayout(this.f33883b);
        linearLayout.addView(linearLayout2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textView = new TextView(this.f33883b);
        textView.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_text_a));
        textView.setTextSize(0, C7080b.m37804d(C4662R.dimen.navi_dimens_13dp));
        linearLayout2.addView(textView);
        textView.setText((i11 + 1) + "." + cVar.f33929b);
        if (!TextUtils.isEmpty(cVar.f33930c)) {
            ImageView imageView = new ImageView(this.f33883b);
            imageView.setImageResource(C4662R.drawable.nsdk_drawable_diyspeak_preview);
            linearLayout2.addView(imageView);
            imageView.setOnClickListener(new e(cVar));
        }
        int length = cVar.f33932e.length;
        int i13 = 0;
        while (i13 < length) {
            C6962f.d dVar = cVar.f33932e[i13];
            TextView textView2 = new TextView(this.f33883b);
            textView2.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_text_f));
            textView2.setTextSize(0, C7080b.m37804d(C4662R.dimen.navi_dimens_12dp));
            textView2.setText(dVar.f33933a);
            textView2.setPadding(0, C7080b.m37804d(C4662R.dimen.navi_dimens_17dp), 0, 0);
            linearLayout.addView(textView2);
            LinearLayout linearLayout3 = new LinearLayout(this.f33883b);
            linearLayout3.setOrientation(0);
            linearLayout3.setGravity(16);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i12, -2);
            layoutParams.topMargin = C7080b.m37804d(C4662R.dimen.navi_dimens_10dp);
            linearLayout3.setLayoutParams(layoutParams);
            int length2 = dVar.f33934b.length;
            int i14 = 0;
            while (i14 < length2) {
                CheckBox checkBox = new CheckBox(this.f33883b);
                linearLayout3.addView(checkBox);
                if (i14 != length2 - 1) {
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    checkBox.setLayoutParams(layoutParams2);
                    layoutParams2.rightMargin = C7080b.m37804d(C4662R.dimen.navi_dimens_18dp);
                }
                checkBox.setId(i14);
                checkBox.setButtonDrawable(R.color.transparent);
                checkBox.setBackgroundResource(R.color.transparent);
                checkBox.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_rg_rectangle_checkbox_selector), (Drawable) null);
                checkBox.setCompoundDrawablePadding(C7080b.m37804d(C4662R.dimen.navi_dimens_2dp));
                checkBox.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_text_f));
                checkBox.setTextSize(0, C7080b.m37804d(C4662R.dimen.navi_dimens_13dp));
                checkBox.setText(dVar.f33934b[i14].f33927e);
                checkBox.setTag(dVar.f33934b[i14]);
                if (dVar.f33934b[i14].f33923a) {
                    checkBox.setChecked(z10);
                    checkBox.setEnabled(false);
                } else {
                    checkBox.setEnabled(z10);
                    checkBox.setChecked(C6967k.m36990a(this.f33884c, dVar.f33934b[i14].f33924b));
                }
                checkBox.setOnCheckedChangeListener(new f(dVar));
                i14++;
                length = length;
                z10 = true;
            }
            linearLayout.addView(linearLayout3);
            i13++;
            z10 = true;
            i12 = -1;
        }
        return linearLayout;
    }

    /* JADX INFO: renamed from: c */
    private View m36913c(View view, int i10, int i11) {
        C6962f.c cVar = this.f33882a[i10].f33922b[i11];
        LinearLayout linearLayout = new LinearLayout(this.f33883b);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        linearLayout.setPadding(0, C7080b.m37804d(C4662R.dimen.navi_dimens_16dp), 0, C7080b.m37804d(C4662R.dimen.navi_dimens_17dp));
        LinearLayout linearLayout2 = new LinearLayout(this.f33883b);
        linearLayout.addView(linearLayout2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textView = new TextView(this.f33883b);
        textView.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_text_a));
        textView.setTextSize(0, C7080b.m37804d(C4662R.dimen.navi_dimens_13dp));
        linearLayout2.addView(textView);
        textView.setText((i11 + 1) + "." + cVar.f33929b);
        if (!TextUtils.isEmpty(cVar.f33930c)) {
            ImageView imageView = new ImageView(this.f33883b);
            imageView.setImageResource(C4662R.drawable.nsdk_drawable_diyspeak_preview);
            linearLayout2.addView(imageView);
            imageView.setOnClickListener(new c(cVar));
        }
        C6962f.d dVar = cVar.f33932e[0];
        LinearLayout linearLayout3 = new LinearLayout(this.f33883b);
        linearLayout.addView(linearLayout3);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        int length = dVar.f33934b.length;
        RadioGroup radioGroup = new RadioGroup(this.f33883b);
        radioGroup.setOrientation(0);
        radioGroup.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout3.addView(radioGroup);
        for (int i12 = 0; i12 < length; i12++) {
            RadioButton radioButton = new RadioButton(this.f33883b);
            radioGroup.addView(radioButton);
            if (i12 != length - 1) {
                RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(0, 1);
                layoutParams.weight = 1.0f;
                View view2 = new View(this.f33883b);
                view2.setLayoutParams(layoutParams);
                radioGroup.addView(view2);
            }
            radioButton.setId(i12);
            radioButton.setClickable(true);
            radioButton.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_text_f));
            radioButton.setTextSize(0, C7080b.m37804d(C4662R.dimen.navi_dimens_13dp));
            radioButton.setButtonDrawable(R.color.transparent);
            radioButton.setBackgroundResource(R.color.transparent);
            radioButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_rg_circle_checkbox_selector), (Drawable) null);
            radioButton.setCompoundDrawablePadding(C7080b.m37804d(C4662R.dimen.navi_dimens_2dp));
            radioButton.setText(dVar.f33934b[i12].f33927e);
            long j10 = this.f33884c;
            C6962f.b bVar = dVar.f33934b[i12];
            if (C6967k.m36992b(j10, bVar.f33924b, bVar.f33926d)) {
                radioGroup.check(i12);
            }
        }
        radioGroup.setOnCheckedChangeListener(new d(dVar));
        return linearLayout;
    }

    /* JADX INFO: renamed from: d */
    private View m36914d(View view, int i10, int i11) {
        int i12 = this.f33882a[i10].f33922b[i11].f33928a;
        if (i12 == 1) {
            View viewM36908a = m36908a(view);
            m36910a(viewM36908a, i10, i11);
            return viewM36908a;
        }
        if (i12 == 2) {
            return m36913c(view, i10, i11);
        }
        if (i12 == 3) {
            return m36912b(view, i10, i11);
        }
        return null;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i10, int i11) {
        C6962f.a[] aVarArr = this.f33882a;
        if (aVarArr != null) {
            return aVarArr[i10].f33922b[i11];
        }
        return null;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i10, int i11) {
        return i11;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i10, int i11, boolean z10, View view, ViewGroup viewGroup) {
        return m36914d(view, i10, i11);
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i10) {
        C6962f.a[] aVarArr = this.f33882a;
        if (aVarArr != null) {
            return aVarArr[i10].f33922b.length;
        }
        return 0;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i10) {
        C6962f.a[] aVarArr = this.f33882a;
        if (aVarArr != null) {
            return aVarArr[i10];
        }
        return null;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        C6962f.a[] aVarArr = this.f33882a;
        if (aVarArr != null) {
            return aVarArr.length;
        }
        return 0;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i10) {
        return i10;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i10, boolean z10, View view, ViewGroup viewGroup) {
        if (view == null) {
            g gVar = new g();
            LinearLayout linearLayout = new LinearLayout(this.f33883b);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            TextView textView = new TextView(this.f33883b);
            textView.setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_text_a));
            textView.setTextSize(0, C7080b.m37804d(C4662R.dimen.navi_dimens_17dp));
            linearLayout.addView(textView);
            gVar.f33898a = textView;
            View view2 = new View(this.f33883b);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 1);
            layoutParams.weight = 1.0f;
            linearLayout.addView(view2, layoutParams);
            ImageView imageView = new ImageView(this.f33883b);
            imageView.setImageResource(C4662R.drawable.nsdk_nearby_search_up_arrow);
            imageView.setPadding(0, 0, C7080b.m37804d(C4662R.dimen.navi_dimens_3dp), 0);
            linearLayout.addView(imageView);
            gVar.f33899b = imageView;
            linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, C7080b.m37804d(C4662R.dimen.navi_dimens_52dp)));
            linearLayout.setTag(gVar);
            view = linearLayout;
        }
        g gVar2 = (g) view.getTag();
        gVar2.f33898a.setText(this.f33882a[i10].f33921a);
        ImageView imageView2 = gVar2.f33899b;
        if (z10) {
            imageView2.setImageResource(C4662R.drawable.nsdk_nearby_search_up_arrow);
            return view;
        }
        imageView2.setImageResource(C4662R.drawable.nsdk_nearby_search_down_arrow);
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i10, int i11) {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m36918a(C6962f.a[] aVarArr) {
        this.f33882a = aVarArr;
    }

    /* JADX INFO: renamed from: a */
    public void m36916a(long j10) {
        if (this.f33884c == j10) {
            return;
        }
        this.f33884c = j10;
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: a */
    public long m36915a() {
        return this.f33884c;
    }

    /* JADX INFO: renamed from: a */
    public void m36917a(InterfaceC6959c interfaceC6959c) {
        this.f33885d = interfaceC6959c;
    }

    /* JADX INFO: renamed from: a */
    private void m36910a(View view, int i10, int i11) {
        C6962f.c cVar = this.f33882a[i10].f33922b[i11];
        h hVar = (h) view.getTag();
        String strConcat = (i11 + 1) + "." + cVar.f33929b;
        if (cVar.f33931d) {
            strConcat = strConcat.concat("(必选)");
        }
        hVar.f33900a.setText(strConcat);
        boolean zIsEmpty = TextUtils.isEmpty(cVar.f33930c);
        ImageView imageView = hVar.f33901b;
        if (!zIsEmpty) {
            imageView.setVisibility(0);
            hVar.f33901b.setOnClickListener(new a(cVar));
        } else {
            imageView.setVisibility(8);
        }
        boolean z10 = cVar.f33931d;
        CheckBox checkBox = hVar.f33902c;
        if (z10) {
            checkBox.setChecked(true);
            hVar.f33902c.setEnabled(false);
            return;
        }
        checkBox.setEnabled(true);
        C6962f.d dVar = cVar.f33932e[0];
        int length = dVar.f33934b.length;
        boolean zM36990a = false;
        for (int i12 = 0; i12 < length; i12++) {
            zM36990a = C6967k.m36990a(this.f33884c, dVar.f33934b[i12].f33924b);
            if (zM36990a) {
                break;
            }
        }
        hVar.f33902c.setChecked(zM36990a);
        hVar.f33902c.setOnCheckedChangeListener(new b(dVar));
    }
}
