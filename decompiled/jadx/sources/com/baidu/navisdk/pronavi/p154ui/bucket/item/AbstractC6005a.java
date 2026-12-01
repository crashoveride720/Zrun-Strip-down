package com.baidu.navisdk.pronavi.p154ui.bucket.item;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.UIMsg;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6005a extends BNBucketItem {

    /* JADX INFO: renamed from: a */
    protected C5978b f28270a;

    /* JADX INFO: renamed from: b */
    protected LifecycleOwner f28271b;

    /* JADX INFO: renamed from: c */
    private String[] f28272c;

    /* JADX INFO: renamed from: d */
    protected int f28273d;

    /* JADX INFO: renamed from: e */
    protected int f28274e;

    /* JADX INFO: renamed from: f */
    protected InterfaceC5953a f28275f;

    /* JADX INFO: renamed from: g */
    public boolean f28276g;

    /* JADX INFO: renamed from: h */
    private View.OnLayoutChangeListener f28277h;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.a$a */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (i17 - i15 == i13 - i11 || !AbstractC6005a.this.isVisible()) {
                return;
            }
            AbstractC6005a.this.m29250z();
        }
    }

    public AbstractC6005a(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c6002c.f28258a, c6002c.f28260c, c6002c.f28261d);
        this.f28276g = false;
        this.f28270a = c5978b;
        this.f28271b = lifecycleOwner;
        this.f28273d = c6002c.f28264g;
        this.f28274e = c6002c.f28265h;
        setItemLocation(c6002c.f28263f);
        setType(c6002c.f28259b);
        setPriorityForGone(c6002c.f28266i);
        setGroupMaxCount(c6002c.f28262e);
        setSupportPriorityGone(c6002c.f28267j);
        setMutex4TopPriorityShowed(c6002c.f28268k);
        setMutex4LowPriorityShowed(c6002c.f28269l);
    }

    /* JADX INFO: renamed from: A */
    private void m29245A() {
        if (this.f28277h == null || getView() == null) {
            return;
        }
        getView().removeOnLayoutChangeListener(this.f28277h);
    }

    /* JADX INFO: renamed from: d */
    private boolean m29247d(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38120d()) {
            return true;
        }
        enumC7268i.m38122e(mo28708d(), "isNeedMiniView: " + i10 + SystemInfoUtil.COMMA + this.f28274e);
        return true;
    }

    /* JADX INFO: renamed from: x */
    private void m29248x() {
        if (this.f28277h == null) {
            this.f28277h = new a();
        } else {
            m29245A();
        }
        if (getView() != null) {
            getView().addOnLayoutChangeListener(this.f28277h);
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m29249y() {
        if (this.f28272c == null) {
            this.f28272c = mo28710q();
        }
        if (this.f28272c == null) {
            return false;
        }
        String strM26197m = this.f28270a.m26197m();
        for (String str : this.f28272c) {
            if (str.equals(strM26197m)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m29250z() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "notifyUpdateRoadConditionHeight: ");
        }
        C5978b c5978b = this.f28270a;
        if (c5978b != null) {
            c5978b.m20786j().m19141e("RGBucketGroupComponent").m19123a(UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD).m19126a();
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10);

    /* JADX INFO: renamed from: a */
    public boolean m29257a(String... strArr) {
        if (strArr == null) {
            return false;
        }
        String strM26198n = this.f28270a.m26198n();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "isCurrentGlassState: " + strM26198n);
        }
        if (TextUtils.isEmpty(strM26198n)) {
            return false;
        }
        for (String str : strArr) {
            if (strM26198n.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_margin_left);
        return i10 != 2 ? dimensionPixelSize + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_left) : dimensionPixelSize;
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo28706c(int i10);

    /* JADX INFO: renamed from: c */
    public InterfaceC7030a m29261c() {
        return this.f28270a.m26210z();
    }

    /* JADX INFO: renamed from: e */
    public boolean mo29262e() {
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m29263f() {
        InterfaceC4704l interfaceC4704lM26208x = this.f28270a.m26208x();
        return interfaceC4704lM26208x != null && interfaceC4704lM26208x.mo19965Y();
    }

    /* JADX INFO: renamed from: g */
    public boolean mo29264g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public boolean m29265h() {
        InterfaceC4704l interfaceC4704lM26208x = this.f28270a.m26208x();
        return interfaceC4704lM26208x != null && interfaceC4704lM26208x.mo20023p();
    }

    /* JADX INFO: renamed from: i */
    public boolean m29266i() {
        InterfaceC4704l interfaceC4704lM26208x = this.f28270a.m26208x();
        return interfaceC4704lM26208x != null && interfaceC4704lM26208x.mo19962V();
    }

    /* JADX INFO: renamed from: j */
    public boolean m29267j() {
        InterfaceC4704l interfaceC4704lM26208x = this.f28270a.m26208x();
        return interfaceC4704lM26208x != null && interfaceC4704lM26208x.mo20035w();
    }

    /* JADX INFO: renamed from: k */
    public boolean mo29268k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo29269l() {
        return false;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void loadBucketItem(ViewGroup viewGroup, int i10, Context context) {
        super.loadBucketItem(viewGroup, i10, context);
        boolean zM29247d = m29247d(i10);
        this.f28276g = zM29247d;
        View viewMo28704a = mo28704a(viewGroup, i10, context, zM29247d);
        setView(viewMo28704a);
        m29252a(viewMo28704a, mo28705b(i10, this.f28274e));
        m29253a(viewMo28704a, mo28707c(i10, this.f28274e), mo28703a(i10, this.f28274e));
        mo28835a(i10);
        if (mo28709p()) {
            m29248x();
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean mo29270m() {
        return false;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo29271n() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public boolean m29272o() {
        View view = getView();
        return view != null && view.isShown();
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onDestroy() {
        m29245A();
        super.onDestroy();
        this.f28275f = null;
        mo28712u();
        this.f28277h = null;
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onRefreshViewStyle(int i10) {
        super.onRefreshViewStyle(i10);
        m29252a(getView(), mo28705b(i10, this.f28274e));
        m29253a(getView(), mo28707c(i10, this.f28274e), mo28703a(i10, this.f28274e));
        mo28835a(i10);
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public int onVisibility(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "RGBucketBaseItem onVisibility: " + i10 + SystemInfoUtil.COMMA + toString());
        }
        if (isGoneByPriority()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo28708d(), "onVisibility: isGoneByPriority");
            }
            return 8;
        }
        int i11 = this.f28273d;
        if (i11 != 0 && i10 != i11) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo28708d(), "onVisibility mShowedOrientation: " + this.f28273d + ", " + i10);
            }
            return 8;
        }
        if (!mo29270m() && this.f28270a.m26184I()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo28708d(), "onVisibility base: is mock navi ");
            }
            return 8;
        }
        if (m29249y()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo28708d(), "onVisibility base: is isHideInState: " + m29258b());
            }
            return 8;
        }
        String strM26197m = this.f28270a.m26197m();
        if (!mo29271n() && (RGFSMTable.FsmState.IndoorPark.equals(strM26197m) || RGFSMTable.FsmState.IndoorParkBrowse.equals(strM26197m) || RGFSMTable.FsmState.IndoorParkChoose.equals(strM26197m))) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo28708d(), "onVisibility base: is park ");
            }
            return 8;
        }
        if (!mo29269l() && this.f28270a.m26180E()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo28708d(), "onVisibility: isARNavi");
            }
            return 8;
        }
        if (!mo29264g() || !this.f28270a.m29099U()) {
            return mo28706c(i10);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "onVisibility: is3DMapNavi");
        }
        return 8;
    }

    /* JADX INFO: renamed from: p */
    public boolean mo28709p() {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return null;
    }

    /* JADX INFO: renamed from: r */
    public void mo28711r() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "onBindVM: ");
        }
    }

    /* JADX INFO: renamed from: s */
    public void mo29273s() {
    }

    /* JADX INFO: renamed from: t */
    public void mo29274t() {
    }

    @Override // com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public String toString() {
        return "RGBucketBaseItem{" + C7050b.m37580a(getId()) + SystemInfoUtil.COLON + super.toString() + ",bucketLocation:" + this.f28274e + '}';
    }

    /* JADX INFO: renamed from: u */
    public void mo28712u() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "onUnbindVM: ");
        }
    }

    /* JADX INFO: renamed from: v */
    public boolean m29275v() {
        return mo29256a(new Integer[0]);
    }

    /* JADX INFO: renamed from: w */
    public boolean m29276w() {
        return mo29256a(1);
    }

    /* JADX INFO: renamed from: c */
    public int mo28707c(int i10, int i11) {
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m29259b(int i10) {
        return i10 != 2;
    }

    /* JADX INFO: renamed from: b */
    public String m29258b() {
        return this.f28270a.m26197m();
    }

    /* JADX INFO: renamed from: b */
    public boolean m29260b(String... strArr) {
        return this.f28270a.m26194c(strArr);
    }

    /* JADX INFO: renamed from: d */
    public String mo28708d() {
        return getClass().getName();
    }

    /* JADX INFO: renamed from: a */
    public void mo29255a(boolean z10) {
    }

    /* JADX INFO: renamed from: a */
    public boolean mo29256a(Integer... numArr) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void mo28835a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "changeItemSize: " + i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public int mo28703a(int i10, int i11) {
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public View mo29251a() {
        return getView();
    }

    /* JADX INFO: renamed from: a */
    public void m29252a(View view, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        if (this.f28274e == 1) {
            marginLayoutParams.rightMargin = i10;
            marginLayoutParams.leftMargin = 0;
        } else {
            marginLayoutParams.leftMargin = i10;
            marginLayoutParams.rightMargin = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29253a(View view, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        marginLayoutParams.topMargin = i10;
        marginLayoutParams.bottomMargin = i11;
    }

    /* JADX INFO: renamed from: a */
    public void mo29254a(String str, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28708d(), "enterFSMState: " + str2 + "->" + str);
        }
    }
}
