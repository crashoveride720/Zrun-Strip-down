package com.baidu.navisdk.framework.interfaces;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.model.datastruct.AbstractC4903i;
import com.baidu.navisdk.model.datastruct.C4874b0;
import com.baidu.navisdk.model.datastruct.C4875c;
import com.baidu.navisdk.model.datastruct.C4901g;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.module.pronavi.model.C5245a;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.model.RGLineItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.l */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4704l extends InterfaceC4693i {

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.l$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo18823a(ArrayList<C4918x> arrayList);

        void onSearchExit();

        void onSearchFailed();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.l$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo18914a(int i10, RoutePlanNode routePlanNode, int i11);

        /* JADX INFO: renamed from: b */
        void mo18915b(int i10, RoutePlanNode routePlanNode, int i11);

        void onStart();
    }

    /* JADX INFO: renamed from: A */
    void mo19948A();

    /* JADX INFO: renamed from: C */
    void mo19949C();

    /* JADX INFO: renamed from: D */
    void mo19950D();

    /* JADX INFO: renamed from: E */
    void mo19951E();

    /* JADX INFO: renamed from: F */
    int mo19952F();

    /* JADX INFO: renamed from: G */
    void mo19953G();

    /* JADX INFO: renamed from: H */
    void mo19954H();

    /* JADX INFO: renamed from: J */
    boolean mo19955J();

    /* JADX INFO: renamed from: L */
    void mo19956L();

    /* JADX INFO: renamed from: N */
    long mo19957N();

    /* JADX INFO: renamed from: Q */
    boolean mo19958Q();

    /* JADX INFO: renamed from: S */
    String mo19959S();

    /* JADX INFO: renamed from: T */
    boolean mo19960T();

    /* JADX INFO: renamed from: U */
    boolean mo19961U();

    /* JADX INFO: renamed from: V */
    boolean mo19962V();

    /* JADX INFO: renamed from: W */
    void mo19963W();

    /* JADX INFO: renamed from: X */
    void mo19964X();

    /* JADX INFO: renamed from: Y */
    boolean mo19965Y();

    /* JADX INFO: renamed from: a */
    void mo19966a();

    /* JADX INFO: renamed from: a */
    void mo19967a(double d10);

    /* JADX INFO: renamed from: a */
    void mo19968a(int i10, int i11);

    /* JADX INFO: renamed from: a */
    void mo19969a(long j10, float f10, float f11, double d10, double d11, double d12, double d13, float f12);

    /* JADX INFO: renamed from: a */
    void mo19970a(Activity activity, String str, Bundle bundle);

    /* JADX INFO: renamed from: a */
    void mo19971a(a aVar);

    /* JADX INFO: renamed from: a */
    void mo19972a(b bVar);

    /* JADX INFO: renamed from: a */
    void mo19973a(RoutePlanNode routePlanNode);

    /* JADX INFO: renamed from: a */
    void mo19974a(C4875c c4875c);

    /* JADX INFO: renamed from: a */
    void mo19975a(C4906l c4906l);

    /* JADX INFO: renamed from: a */
    void mo19976a(String str, int i10);

    /* JADX INFO: renamed from: a */
    void mo19977a(String str, int i10, String str2);

    /* JADX INFO: renamed from: a */
    void mo19978a(String str, int i10, String str2, int i11);

    /* JADX INFO: renamed from: a */
    void mo19979a(ArrayList<C4874b0> arrayList);

    /* JADX INFO: renamed from: a */
    void mo19980a(List<RGLineItem> list);

    /* JADX INFO: renamed from: b */
    void mo19981b(int i10);

    /* JADX INFO: renamed from: b */
    void mo19982b(Activity activity, String str, Bundle bundle);

    /* JADX INFO: renamed from: b */
    void mo19983b(Message message);

    /* JADX INFO: renamed from: b */
    void mo19984b(String str);

    /* JADX INFO: renamed from: b */
    void mo19985b(ArrayList<AbstractC4903i> arrayList);

    /* JADX INFO: renamed from: b */
    long[] mo19986b(boolean z10);

    /* JADX INFO: renamed from: b0 */
    void mo19987b0();

    /* JADX INFO: renamed from: c */
    void mo19988c(int i10);

    /* JADX INFO: renamed from: c */
    void mo19989c(Activity activity, String str, Bundle bundle);

    /* JADX INFO: renamed from: c */
    void mo19990c(String str);

    /* JADX INFO: renamed from: c */
    void mo19991c(ArrayList<C5245a> arrayList);

    /* JADX INFO: renamed from: d */
    void mo19992d(int i10);

    /* JADX INFO: renamed from: d */
    void mo19993d(String str);

    /* JADX INFO: renamed from: d */
    void mo19994d(boolean z10);

    /* JADX INFO: renamed from: e */
    void mo19995e(int i10);

    /* JADX INFO: renamed from: e */
    void mo19996e(ArrayList<C4901g> arrayList);

    /* JADX INFO: renamed from: e */
    void mo19997e(boolean z10);

    /* JADX INFO: renamed from: e0 */
    Rect mo19998e0();

    /* JADX INFO: renamed from: f */
    void mo19999f(ArrayList<C5249e> arrayList);

    /* JADX INFO: renamed from: f */
    void mo20000f(boolean z10);

    /* JADX INFO: renamed from: g */
    void mo20001g();

    /* JADX INFO: renamed from: g */
    void mo20002g(int i10);

    /* JADX INFO: renamed from: h */
    void mo20003h(boolean z10);

    /* JADX INFO: renamed from: h0 */
    boolean mo20004h0();

    /* JADX INFO: renamed from: i */
    void mo20005i(int i10);

    /* JADX INFO: renamed from: i */
    void mo20006i(boolean z10);

    boolean isNodeClick();

    /* JADX INFO: renamed from: j */
    void mo20007j();

    /* JADX INFO: renamed from: j */
    void mo20008j(int i10);

    /* JADX INFO: renamed from: j */
    void mo20009j(boolean z10);

    /* JADX INFO: renamed from: j0 */
    boolean mo20010j0();

    /* JADX INFO: renamed from: k */
    boolean mo20011k();

    /* JADX INFO: renamed from: k0 */
    void mo20012k0();

    /* JADX INFO: renamed from: l */
    void mo20013l();

    /* JADX INFO: renamed from: l */
    void mo20014l(int i10);

    /* JADX INFO: renamed from: l0 */
    boolean mo20015l0();

    /* JADX INFO: renamed from: m */
    void mo20016m(int i10);

    /* JADX INFO: renamed from: m */
    boolean mo20017m();

    /* JADX INFO: renamed from: m0 */
    void mo20018m0();

    /* JADX INFO: renamed from: n */
    void mo20019n(int i10);

    /* JADX INFO: renamed from: n0 */
    b mo20020n0();

    /* JADX INFO: renamed from: o */
    void mo20021o(int i10);

    /* JADX INFO: renamed from: o0 */
    a mo20022o0();

    boolean onBackPressed();

    void onLocationChange(C4906l c4906l);

    void onNoNewRoute();

    void onRemainInfoUpdate(int i10, int i11);

    void onRoadNameUpdate(String str);

    /* JADX INFO: renamed from: p */
    boolean mo20023p();

    /* JADX INFO: renamed from: q */
    void mo20024q();

    /* JADX INFO: renamed from: q0 */
    boolean mo20025q0();

    /* JADX INFO: renamed from: r */
    void mo20026r();

    /* JADX INFO: renamed from: r0 */
    void mo20027r0();

    /* JADX INFO: renamed from: s */
    void mo20028s();

    /* JADX INFO: renamed from: s0 */
    void mo20029s0();

    /* JADX INFO: renamed from: t */
    void mo20030t();

    /* JADX INFO: renamed from: t0 */
    boolean mo20031t0();

    /* JADX INFO: renamed from: u */
    void mo20032u();

    /* JADX INFO: renamed from: v */
    void mo20033v();

    /* JADX INFO: renamed from: v0 */
    void mo20034v0();

    /* JADX INFO: renamed from: w */
    boolean mo20035w();

    /* JADX INFO: renamed from: w0 */
    void mo20036w0();

    /* JADX INFO: renamed from: x */
    void mo20037x();

    /* JADX INFO: renamed from: x0 */
    void mo20038x0();

    /* JADX INFO: renamed from: z */
    void mo20039z();
}
