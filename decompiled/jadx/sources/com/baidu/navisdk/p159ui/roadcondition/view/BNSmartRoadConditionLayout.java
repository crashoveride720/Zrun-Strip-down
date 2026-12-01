package com.baidu.navisdk.p159ui.roadcondition.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.module.pronavi.model.C5248d;
import com.baidu.navisdk.p159ui.roadcondition.C6714a;
import com.baidu.navisdk.p159ui.roadcondition.C6715b;
import com.baidu.navisdk.p159ui.roadcondition.p162i.InterfaceC6716a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.p159ui.widget.BNStrokeTextView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BNSmartRoadConditionLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: a */
    private BNStrokeTextView f31781a;

    /* JADX INFO: renamed from: b */
    private BNRoadConditionView f31782b;

    /* JADX INFO: renamed from: c */
    private FrameLayout f31783c;

    /* JADX INFO: renamed from: d */
    private int f31784d;

    /* JADX INFO: renamed from: e */
    private int f31785e;

    /* JADX INFO: renamed from: f */
    private int f31786f;

    /* JADX INFO: renamed from: g */
    private int f31787g;

    /* JADX INFO: renamed from: h */
    private int f31788h;

    /* JADX INFO: renamed from: i */
    private int f31789i;

    /* JADX INFO: renamed from: j */
    private View.OnClickListener f31790j;

    /* JADX INFO: renamed from: k */
    private ArrayList<C6714a> f31791k;

    /* JADX INFO: renamed from: l */
    private InterfaceC6716a f31792l;

    /* JADX INFO: renamed from: m */
    private List<C5248d> f31793m;

    /* JADX INFO: renamed from: n */
    private List<C6715b> f31794n;

    /* JADX INFO: renamed from: o */
    private View.OnLayoutChangeListener f31795o;

    /* JADX INFO: renamed from: p */
    private AbstractRunnableC7425b f31796p;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.roadcondition.view.BNSmartRoadConditionLayout$a */
    public class ViewOnClickListenerC6718a implements View.OnClickListener {
        public ViewOnClickListenerC6718a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSmartRoadConditionLay", "mTypeDescText onClick: ");
            }
            BNSmartRoadConditionLayout.this.m33815e(1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.roadcondition.view.BNSmartRoadConditionLayout$b */
    public class ViewOnClickListenerC6719b implements View.OnClickListener {
        public ViewOnClickListenerC6719b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BNSmartRoadConditionLayout.this.m33815e(2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.roadcondition.view.BNSmartRoadConditionLayout$c */
    public class ViewOnClickListenerC6720c implements View.OnClickListener {
        public ViewOnClickListenerC6720c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BNSmartRoadConditionLayout.this.m33801a(view);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.roadcondition.view.BNSmartRoadConditionLayout$d */
    public class ViewOnLayoutChangeListenerC6721d implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.roadcondition.view.BNSmartRoadConditionLayout$d$a */
        public class a extends AbstractRunnableC7425b {
            public a(String str) {
                super(str);
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                if (BNSmartRoadConditionLayout.this.f31782b != null) {
                    BNSmartRoadConditionLayout.this.f31782b.m33789a();
                }
                BNSmartRoadConditionLayout.this.m33817f(4);
            }
        }

        public ViewOnLayoutChangeListenerC6721d() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (i13 - i11 != i17 - i15) {
                EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNSmartRoadConditionLay", "jam-onLayoutChange: " + i13 + ", " + i11 + SystemInfoUtil.COLON + i17 + ", " + i15);
                }
                if (BNSmartRoadConditionLayout.this.f31796p != null) {
                    C7424a.m39130a(BNSmartRoadConditionLayout.this.f31796p);
                }
                if (BNSmartRoadConditionLayout.this.f31796p == null) {
                    BNSmartRoadConditionLayout.this.f31796p = new a("JamIconLayout");
                }
                C7424a.m39137c(BNSmartRoadConditionLayout.this.f31796p);
            }
        }
    }

    public BNSmartRoadConditionLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m33824a(context);
        m33816f();
    }

    /* JADX INFO: renamed from: a */
    private void m33800a(int i10, int i11, int i12, int i13) {
        BNSmartRoadConditionLayout bNSmartRoadConditionLayout;
        int i14;
        int i15;
        int i16;
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "updateShowedJamModel: " + i10 + ",updateSource: " + i11 + ",labelMinPadding: " + i12 + ",roadViewHeight: " + i13);
        }
        List<C6715b> list = this.f31794n;
        if (list != null && !list.isEmpty()) {
            int i17 = 0;
            C6715b c6715b = null;
            if (i11 != 2) {
                ArrayList arrayList = new ArrayList(this.f31794n);
                this.f31794n.clear();
                for (int i18 = 0; i18 < arrayList.size(); i18++) {
                    C6715b c6715b2 = (C6715b) arrayList.get(i18);
                    if (c6715b2 != null && c6715b2.m33765a() && c6715b2.f31727g) {
                        arrayList.remove(i18);
                        c6715b = c6715b2;
                        break;
                    }
                }
                if (c6715b != null) {
                    int iM33805b = m33805b(c6715b.f31722b);
                    c6715b.f31723c = iM33805b - this.f31788h;
                    int i19 = iM33805b - this.f31786f;
                    c6715b.f31725e = i19;
                    boolean zM33804a = m33804a(i10, c6715b.f31722b, i19, i12, i13);
                    bNSmartRoadConditionLayout = this;
                    i14 = i10;
                    i15 = i12;
                    i16 = i13;
                    if (zM33804a) {
                        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                        if (enumC7268i2.m38120d()) {
                            enumC7268i2.m38122e("BNSmartRoadConditionLay", "updateShowedJamModel 碰撞掉2: " + c6715b);
                        }
                    } else {
                        bNSmartRoadConditionLayout.f31794n.add(c6715b);
                    }
                } else {
                    bNSmartRoadConditionLayout = this;
                    i14 = i10;
                    i15 = i12;
                    i16 = i13;
                }
                while (i17 < arrayList.size()) {
                    C6715b c6715b3 = (C6715b) arrayList.get(i17);
                    if (c6715b3 != null && c6715b3.m33765a()) {
                        int iM33805b2 = m33805b(c6715b3.f31722b);
                        c6715b3.f31723c = iM33805b2 - bNSmartRoadConditionLayout.f31788h;
                        int i20 = iM33805b2 - bNSmartRoadConditionLayout.f31786f;
                        c6715b3.f31725e = i20;
                        if (bNSmartRoadConditionLayout.m33804a(i14, c6715b3.f31722b, i20, i15, i16)) {
                            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                            if (enumC7268i3.m38120d()) {
                                enumC7268i3.m38122e("BNSmartRoadConditionLay", "updateShowedJamModel 碰撞掉1: " + c6715b3 + ",roadViewHeight:" + i16);
                            }
                        } else {
                            bNSmartRoadConditionLayout.f31794n.add(c6715b3);
                        }
                    }
                    i17++;
                }
                return;
            }
            while (i17 < this.f31794n.size()) {
                C6715b c6715b4 = this.f31794n.get(i17);
                if (c6715b4 != null && c6715b4.m33765a() && c6715b4.f31727g) {
                    c6715b = c6715b4;
                    break;
                }
                i17++;
            }
            this.f31794n.clear();
            if (c6715b != null && m33811c(c6715b.f31722b)) {
                this.f31794n.add(c6715b);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m33808b(int i10) {
        int i11;
        int i12;
        int i13;
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "calculateOptimalJam: " + i10);
        }
        List<C5248d> list = this.f31793m;
        if (list == null || list.isEmpty()) {
            List<C6715b> list2 = this.f31794n;
            if (list2 != null) {
                list2.clear();
            }
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("BNSmartRoadConditionLay", "calculateOptimalJam: mJamModelList is empty ");
            }
            return true;
        }
        BNRoadConditionView bNRoadConditionView = this.f31782b;
        if (bNRoadConditionView == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("BNSmartRoadConditionLay", "calculateOptimalJam: mRoadConditionView = null");
            }
            List<C6715b> list3 = this.f31794n;
            if (list3 != null) {
                list3.clear();
            }
            return true;
        }
        int showJamIconHeight = bNRoadConditionView.getShowJamIconHeight();
        int iMin = Math.min(showJamIconHeight / this.f31785e, 3);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "calculateOptimalJam canShowLabelCount: " + iMin + ",showLabelTotalHeight: " + showJamIconHeight + ",roadViewHeight:" + this.f31782b.getViewHeight());
        }
        if (enumC7268i.m38117c() && showJamIconHeight <= 0) {
            enumC7268i.m38115c("calculateOptimalJam canShowLabelCount1: " + iMin + ",showLabelTotalHeight: " + showJamIconHeight + ",roadViewHeight:" + this.f31782b.getViewHeight());
        }
        if (iMin <= 0) {
            List<C6715b> list4 = this.f31794n;
            if (list4 != null) {
                list4.clear();
            }
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38117c()) {
                enumC7268i3.m38116c("BNSmartRoadConditionLay", "calculateOptimalJam: canShowLabelCount == 0");
            }
            return true;
        }
        int viewHeight = this.f31782b.getViewHeight();
        int carCurrentAddDist = this.f31782b.getCarCurrentAddDist();
        int iM33797a = m33797a(showJamIconHeight, this.f31785e);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "calculateOptimalJam carAddDist: " + carCurrentAddDist + ", labelViewMinPadding:" + iM33797a + ",showLabelTotalHeight: " + showJamIconHeight);
        }
        int showedJamLabelCount = getShowedJamLabelCount();
        m33800a(carCurrentAddDist, i10, iM33797a, viewHeight);
        if (i10 == 3 && showedJamLabelCount != getShowedJamLabelCount()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSmartRoadConditionLay", "calculateOptimalJam 由于驶过导致最近拥堵的优先级变高");
            }
            m33818g();
        }
        if (this.f31794n == null) {
            this.f31794n = new ArrayList(3);
        }
        int i14 = 0;
        while (i14 < this.f31793m.size()) {
            if (this.f31794n.size() >= iMin) {
                EnumC7268i enumC7268i4 = EnumC7268i.COMMON_UI;
                if (!enumC7268i4.m38120d()) {
                    break;
                }
                enumC7268i4.m38122e("BNSmartRoadConditionLay", "calculateOptimalJam: " + this.f31794n.size() + ", index:" + i14);
                break;
            }
            C5248d c5248d = this.f31793m.get(i14);
            if (c5248d == null || !c5248d.m24844c()) {
                i11 = viewHeight;
                i12 = carCurrentAddDist;
                i13 = iM33797a;
                EnumC7268i enumC7268i5 = EnumC7268i.COMMON_UI;
                if (enumC7268i5.m38120d()) {
                    enumC7268i5.m38122e("BNSmartRoadConditionLay", "calculateOptimalJam: jamModel invalid");
                }
            } else {
                int iM33805b = m33805b(c5248d);
                i11 = viewHeight;
                i12 = carCurrentAddDist;
                i13 = iM33797a;
                if (m33804a(i12, c5248d, iM33805b - this.f31786f, i13, i11)) {
                    EnumC7268i enumC7268i6 = EnumC7268i.COMMON_UI;
                    if (enumC7268i6.m38120d()) {
                        enumC7268i6.m38122e("BNSmartRoadConditionLay", "calculateOptimalJam: 碰撞掉： " + i14 + ", " + c5248d + ",showMarginBottom: " + iM33805b + ",mBigLabelHalfHeight: " + this.f31786f + ",roadConditionHeight: " + i11 + ",labelViewMinPadding: " + i13);
                    }
                } else {
                    C6715b c6715b = new C6715b();
                    c6715b.m33764a(c5248d);
                    c6715b.f31723c = iM33805b - this.f31788h;
                    c6715b.f31724d = this.f31789i;
                    c6715b.f31726f = this.f31787g;
                    c6715b.f31725e = iM33805b - this.f31786f;
                    this.f31794n.add(c6715b);
                }
            }
            i14++;
            carCurrentAddDist = i12;
            iM33797a = i13;
            viewHeight = i11;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private C6715b m33810c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "getClickJamModel: " + i10);
        }
        List<C6715b> list = this.f31794n;
        if (list != null && !list.isEmpty()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSmartRoadConditionLay", "getClickJamModel: " + Arrays.toString(this.f31794n.toArray()));
            }
            for (C6715b c6715b : this.f31794n) {
                if (c6715b != null && c6715b.m33765a() && c6715b.f31722b.f25598f == i10) {
                    return c6715b;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private C6714a m33812d(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "loadJamLabelView index:" + i10);
        }
        if (this.f31791k == null) {
            this.f31791k = new ArrayList<>(3);
        }
        C6714a c6714a = i10 < this.f31791k.size() ? this.f31791k.get(i10) : null;
        if (c6714a != null) {
            return c6714a;
        }
        C6714a c6714a2 = new C6714a();
        View viewM33820a = m33820a(getContext(), C4662R.layout.bn_layout_rg_road_condition_jam_label, (ViewGroup) this.f31783c, false, false);
        c6714a2.f31717a = viewM33820a;
        TextView textView = (TextView) viewM33820a.findViewById(C4662R.id.bn_rg_road_jam_label_distance);
        c6714a2.f31718b = textView;
        c6714a2.f31719c = (ImageView) viewM33820a.findViewById(C4662R.id.bn_rg_road_jam_label_type);
        textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_text_padding_end), textView.getPaddingBottom());
        this.f31791k.add(c6714a2);
        return c6714a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m33815e(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "handlerSwitchType: ");
        }
        if (C7086h.m37839a()) {
            return;
        }
        BNRoadConditionView bNRoadConditionView = this.f31782b;
        int i11 = 0;
        if (bNRoadConditionView != null) {
            i11 = bNRoadConditionView.getType() == 0 ? 1 : 0;
            m33823a(i11);
            InterfaceC6716a interfaceC6716a = this.f31792l;
            if (interfaceC6716a != null) {
                interfaceC6716a.mo33766a(i10, i11);
            }
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "handlerSwitchType currentType: " + i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m33817f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "updateAllJamLabel updateSource: " + i10);
        }
        if (this.f31783c == null) {
            return;
        }
        List<C5248d> list = this.f31793m;
        if (list == null || list.isEmpty()) {
            this.f31783c.removeAllViews();
            List<C6715b> list2 = this.f31794n;
            if (list2 != null) {
                list2.clear();
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSmartRoadConditionLay", "updateJamLabel: jamModelList is empty");
                return;
            }
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "updateJamLabel: " + Arrays.toString(this.f31793m.toArray()));
        }
        boolean zM33808b = m33808b(i10);
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BNSmartRoadConditionLay", "updateAllJamLabel calculateOptimalJam result: " + zM33808b);
        }
        if (!zM33808b) {
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("BNSmartRoadConditionLay", "updateAllJamLabel: not need update");
                return;
            }
            return;
        }
        List<C6715b> list3 = this.f31794n;
        if (list3 == null || list3.isEmpty()) {
            this.f31783c.removeAllViews();
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("BNSmartRoadConditionLay", "updateJamLabel: mShowJamModelList is empty");
                return;
            }
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "updateAllJamLabel mShowedJamModelList size: " + this.f31794n.size());
        }
        m33813d();
        int i11 = 0;
        for (C6715b c6715b : this.f31794n) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("BNSmartRoadConditionLay", "updateJamLabel: " + c6715b);
            }
            if (c6715b != null && c6715b.m33765a()) {
                C6714a c6714aM33812d = m33812d(i11);
                if (c6714aM33812d.m33760a(c6715b, this.f31783c)) {
                    c6715b.f31721a = c6714aM33812d;
                    c6714aM33812d.f31717a.setOnClickListener(this.f31790j);
                    c6714aM33812d.f31717a.requestLayout();
                }
                i11++;
            }
        }
        ArrayList<C6714a> arrayList = this.f31791k;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i11 < size) {
                C6714a c6714a = this.f31791k.get(i11);
                if (c6714a != null) {
                    c6714a.m33763c();
                }
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m33818g() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "updateJamPriority: ");
        }
        List<C5248d> list = this.f31793m;
        if (list == null || list.isEmpty() || this.f31793m.size() < 2) {
            return;
        }
        C5248d c5248d = null;
        int i10 = -1;
        for (int i11 = 0; i11 < this.f31793m.size(); i11++) {
            List<C5248d> list2 = this.f31793m;
            if (c5248d == null) {
                c5248d = list2.get(i11);
                i10 = i11;
            } else {
                C5248d c5248d2 = list2.get(i11);
                if (c5248d2 != null && c5248d2.f25596d < c5248d.f25596d) {
                    i10 = i11;
                    c5248d = c5248d2;
                }
            }
        }
        if (i10 < 0 || i10 >= this.f31793m.size()) {
            return;
        }
        this.f31793m.add(0, this.f31793m.remove(i10));
    }

    private int getShowedJamLabelCount() {
        List<C6715b> list = this.f31794n;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    private void m33819h() {
        BNRoadConditionView bNRoadConditionView = this.f31782b;
        if (bNRoadConditionView == null || this.f31781a == null) {
            return;
        }
        this.f31781a.setText(bNRoadConditionView.getType() == 1 ? "剩余" : "全程");
    }

    public int getRoadConditionHeight() {
        BNRoadConditionView bNRoadConditionView = this.f31782b;
        if (bNRoadConditionView != null) {
            return bNRoadConditionView.getViewHeight();
        }
        return 0;
    }

    public View getRoadConditionView() {
        return this.f31782b;
    }

    public int getRoadConditionWidth() {
        return this.f31784d;
    }

    public void setClickListener(InterfaceC6716a interfaceC6716a) {
        this.f31792l = interfaceC6716a;
    }

    public BNSmartRoadConditionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNSmartRoadConditionLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: e */
    private void m33814e() {
        if (this.f31795o == null) {
            this.f31795o = new ViewOnLayoutChangeListenerC6721d();
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m33811c(C5248d c5248d) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "isContainJamArray: " + c5248d);
        }
        List<C5248d> list = this.f31793m;
        if (list != null && !list.isEmpty()) {
            for (C5248d c5248d2 : this.f31793m) {
                if (c5248d2 != null && c5248d2.m24843b(c5248d)) {
                    c5248d.m24840a(c5248d2);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m33830c() {
        BNStrokeTextView bNStrokeTextView = this.f31781a;
        if (bNStrokeTextView != null) {
            bNStrokeTextView.setStrokeColor(C7080b.m37796b(C4662R.color.bn_road_condition_desc_stroke_color));
            this.f31781a.setTextColor(C7080b.m37796b(C4662R.color.bn_road_condition_desc_color));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m33813d() {
        if (this.f31790j == null) {
            this.f31790j = new ViewOnClickListenerC6720c();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m33816f() {
        this.f31784d = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_road_condition_bar_width);
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_icon_big_width);
        int dimensionPixelSize2 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_big_height);
        this.f31785e = dimensionPixelSize2;
        this.f31786f = dimensionPixelSize2 / 2;
        this.f31787g = (this.f31784d - dimensionPixelSize) / 2;
        int dimensionPixelSize3 = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_icon_normal_width);
        this.f31788h = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.bn_rg_road_condition_label_normal_height) / 2;
        this.f31789i = (this.f31784d - dimensionPixelSize3) / 2;
    }

    /* JADX INFO: renamed from: a */
    public void m33824a(Context context) {
        m33820a(context, C4662R.layout.nsdk_layout_rg_road_condition_view, (ViewGroup) this, true, false);
        this.f31781a = (BNStrokeTextView) findViewById(C4662R.id.bn_rg_roadcondition_type_desc);
        this.f31782b = (BNRoadConditionView) findViewById(C4662R.id.bnav_rg_cp_roadconditionbar);
        this.f31783c = (FrameLayout) findViewById(C4662R.id.bn_rg_roadcondition_icon_layout);
        this.f31781a.setOnClickListener(new ViewOnClickListenerC6718a());
        this.f31782b.setOnClickListener(new ViewOnClickListenerC6719b());
        m33819h();
        m33830c();
        m33814e();
        this.f31783c.addOnLayoutChangeListener(this.f31795o);
    }

    /* JADX INFO: renamed from: a */
    public void m33827a(List<C5248d> list) {
        this.f31793m = list;
        m33817f(2);
    }

    /* JADX INFO: renamed from: a */
    public void m33822a(double d10) {
        BNRoadConditionView bNRoadConditionView = this.f31782b;
        if (bNRoadConditionView != null) {
            bNRoadConditionView.m33790a(d10);
            m33817f(3);
            this.f31782b.invalidate();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33823a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "updateRoadConditionType: " + i10);
        }
        BNRoadConditionView bNRoadConditionView = this.f31782b;
        if (bNRoadConditionView != null) {
            bNRoadConditionView.m33795c(i10);
            this.f31782b.invalidate();
            m33819h();
            m33817f(1);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33825a(Rect rect) {
        BNRoadConditionView bNRoadConditionView = this.f31782b;
        if (bNRoadConditionView != null) {
            bNRoadConditionView.getGlobalVisibleRect(rect);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33821a() {
        AbstractRunnableC7425b abstractRunnableC7425b = this.f31796p;
        if (abstractRunnableC7425b != null) {
            C7424a.m39130a(abstractRunnableC7425b);
            this.f31796p = null;
        }
        FrameLayout frameLayout = this.f31783c;
        if (frameLayout != null) {
            frameLayout.removeOnLayoutChangeListener(this.f31795o);
            this.f31783c.removeAllViews();
            this.f31783c = null;
        }
        BNStrokeTextView bNStrokeTextView = this.f31781a;
        if (bNStrokeTextView != null) {
            bNStrokeTextView.setOnClickListener(null);
        }
        BNRoadConditionView bNRoadConditionView = this.f31782b;
        if (bNRoadConditionView != null) {
            bNRoadConditionView.setOnClickListener(null);
            this.f31782b.m33792b();
            this.f31782b = null;
        }
        ArrayList<C6714a> arrayList = this.f31791k;
        if (arrayList != null) {
            Iterator<C6714a> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().m33758a();
            }
            this.f31791k.clear();
        }
        this.f31790j = null;
        this.f31792l = null;
    }

    /* JADX INFO: renamed from: a */
    private int m33797a(int i10, int i11) {
        return 5;
    }

    /* JADX INFO: renamed from: a */
    private boolean m33804a(int i10, C5248d c5248d, int i11, int i12, int i13) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "isCollision: ");
        }
        if (i11 < 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSmartRoadConditionLay", "isCollision: marginBottom < 0");
            }
            return true;
        }
        if (this.f31785e + i11 > i13) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSmartRoadConditionLay", "isCollision 超出路况条：" + i11 + ",mBigLabelHeight: " + this.f31785e + ",roadConditionHeight: " + i13);
            }
            return true;
        }
        if (c5248d.m24841a(i10)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSmartRoadConditionLay", "isCollision: 车标驶到拥堵路段");
            }
            return true;
        }
        if (this.f31782b.m33793b(i11)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSmartRoadConditionLay", "isCollision: 车标压盖");
            }
            return true;
        }
        if (m33809b(i11, i12)) {
            return false;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "isCollision: padding 不对");
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public View m33820a(Context context, int i10, ViewGroup viewGroup, boolean z10, boolean z11) {
        if (z11) {
            return C7080b.m37783a(context, i10, viewGroup, z10);
        }
        return LayoutInflater.from(context).inflate(i10, viewGroup, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m33801a(View view) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "handlerClickLabel: " + view);
        }
        if (this.f31792l != null) {
            C6715b c6715bM33810c = m33810c(((Integer) view.getTag()).intValue());
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSmartRoadConditionLay", "handlerClickLabel: " + c6715bM33810c);
            }
            if (c6715bM33810c == null || !this.f31792l.mo33767a(c6715bM33810c.f31722b)) {
                return;
            }
            c6715bM33810c.f31727g = true;
            C6714a c6714a = c6715bM33810c.f31721a;
            if (c6714a != null) {
                c6714a.m33759a(c6715bM33810c);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33826a(C5248d c5248d) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "showBigLabel: " + c5248d);
        }
        List<C6715b> list = this.f31794n;
        if (list == null || list.isEmpty() || c5248d == null) {
            return;
        }
        for (C6715b c6715b : this.f31794n) {
            if (c5248d.m24843b(c6715b.f31722b)) {
                c6715b.f31727g = true;
                c6715b.f31721a.m33759a(c6715b);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m33829b(List<C4912r> list) {
        if (this.f31782b != null) {
            if (list != null && !list.isEmpty()) {
                this.f31782b.m33791a(list);
            } else {
                this.f31782b.m33796d();
            }
            this.f31782b.invalidate();
        }
    }

    /* JADX INFO: renamed from: b */
    private int m33805b(C5248d c5248d) {
        BNRoadConditionView bNRoadConditionView = this.f31782b;
        if (bNRoadConditionView == null || c5248d == null) {
            return -1;
        }
        return bNRoadConditionView.m33788a(c5248d.m24839a());
    }

    /* JADX INFO: renamed from: b */
    private boolean m33809b(int i10, int i11) {
        List<C6715b> list = this.f31794n;
        if (list != null && !list.isEmpty()) {
            int i12 = i11 + this.f31785e;
            Iterator<C6715b> it = this.f31794n.iterator();
            while (it.hasNext()) {
                if (Math.abs(i10 - it.next().f31723c) < i12) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m33828b() {
        C6714a c6714a;
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSmartRoadConditionLay", "resetBigLabel: ");
        }
        List<C6715b> list = this.f31794n;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C6715b c6715b : this.f31794n) {
            if (c6715b != null && (c6714a = c6715b.f31721a) != null && c6715b.f31727g) {
                c6715b.f31727g = false;
                c6714a.m33761b(c6715b);
            }
        }
    }
}
