package com.baidu.navisdk.ugc.report.p158ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.ScreenUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class UgcReportLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private Context f31173a;

    /* JADX INFO: renamed from: b */
    private LinkedHashMap<Integer, AbstractC6598a> f31174b;

    /* JADX INFO: renamed from: c */
    private ArrayList<AbstractC6598a> f31175c;

    public UgcReportLayout(Context context) {
        super(context);
        m33093a(context);
    }

    private int getScreenOrientation() {
        Activity activityM20961b = C4665a.m20958c().m20961b();
        if (activityM20961b != null) {
            return activityM20961b.getResources().getConfiguration().orientation;
        }
        Context context = this.f31173a;
        if (context != null) {
            return context.getResources().getConfiguration().orientation;
        }
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public void m33097a(AbstractC6598a abstractC6598a, boolean z10, int i10) {
        LinkedHashMap<Integer, AbstractC6598a> linkedHashMap = this.f31174b;
        if (linkedHashMap == null || this.f31175c == null || linkedHashMap.containsKey(Integer.valueOf(i10))) {
            return;
        }
        abstractC6598a.f31176a = i10;
        this.f31175c.add(abstractC6598a);
        this.f31174b.put(Integer.valueOf(i10), abstractC6598a);
        if (z10) {
            m33101d();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m33099b() {
        ArrayList<AbstractC6598a> arrayList = this.f31175c;
        if (arrayList != null) {
            Iterator<AbstractC6598a> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo33106b();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m33100c() {
        ArrayList<AbstractC6598a> arrayList = this.f31175c;
        if (arrayList != null) {
            Iterator<AbstractC6598a> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo33108c();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m33101d() {
        removeAllViews();
        ArrayList<AbstractC6598a> arrayList = this.f31175c;
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int i10 = 20;
        if (getScreenOrientation() == 2) {
            layoutParams.topMargin = ScreenUtil.getInstance().dip2px(12);
            if (this.f31175c.size() >= 3) {
                i10 = 8;
            } else if (this.f31175c.size() >= 2) {
                i10 = 14;
            }
            layoutParams.bottomMargin = ScreenUtil.getInstance().dip2px(i10);
        } else {
            layoutParams.topMargin = ScreenUtil.getInstance().dip2px(17);
            layoutParams.bottomMargin = ScreenUtil.getInstance().dip2px(20);
        }
        setLayoutParams(layoutParams);
        Iterator<AbstractC6598a> it = this.f31175c.iterator();
        while (it.hasNext()) {
            addView(it.next().mo33102a(this.f31173a));
        }
    }

    public ArrayList<AbstractC6598a> getCardViewList() {
        return this.f31175c;
    }

    public LinkedHashMap<Integer, AbstractC6598a> getCardViewMap() {
        return this.f31174b;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        ArrayList<AbstractC6598a> arrayList = this.f31175c;
        if (arrayList != null) {
            Iterator<AbstractC6598a> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo33104a(configuration);
            }
        }
    }

    public void setLayoutWidth(int i10) {
        ArrayList<AbstractC6598a> arrayList = this.f31175c;
        if (arrayList != null) {
            Iterator<AbstractC6598a> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo33107b(i10);
            }
        }
    }

    public void setTipsMayi(boolean z10) {
    }

    public UgcReportLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m33093a(context);
    }

    public UgcReportLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m33093a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m33096a(AbstractC6598a abstractC6598a, int i10) {
        m33097a(abstractC6598a, false, i10);
    }

    /* JADX INFO: renamed from: a */
    private void m33093a(Context context) {
        setOrientation(1);
        this.f31173a = context;
        this.f31175c = new ArrayList<>();
        this.f31174b = new LinkedHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public void m33094a() {
        this.f31175c = new ArrayList<>();
        this.f31174b = new LinkedHashMap<>();
        m33101d();
    }

    /* JADX INFO: renamed from: a */
    public void m33095a(int i10, int i11, Intent intent) {
        ArrayList<AbstractC6598a> arrayList = this.f31175c;
        if (arrayList != null) {
            Iterator<AbstractC6598a> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo33103a(i10, i11, intent);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m33098a(int i10) {
        ArrayList<AbstractC6598a> arrayList = this.f31175c;
        if (arrayList == null) {
            return false;
        }
        for (AbstractC6598a abstractC6598a : arrayList) {
            if (abstractC6598a != null && abstractC6598a.mo33105a(i10)) {
                return true;
            }
        }
        return false;
    }
}
