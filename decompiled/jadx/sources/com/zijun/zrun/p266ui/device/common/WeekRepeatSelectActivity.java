package com.zijun.zrun.p266ui.device.common;

import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1836o4;
import bm.AbstractC1895sb;
import com.baidu.android.common.util.DeviceId;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.common.WeekRepeatSelectActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p269d.AbstractC12931v;
import p269d.C12934y;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p739xn.C20221e0;
import p765yn.C20803r;
import p789zl.C21328y0;

/* JADX INFO: loaded from: classes5.dex */
public final class WeekRepeatSelectActivity extends AbstractActivityC12349a<AbstractC1836o4> {

    /* JADX INFO: renamed from: h */
    public int f70049h;

    /* JADX INFO: renamed from: K */
    public static int m67428K(String str, int i10) {
        str.getClass();
        return R.layout.item_week;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m67429M(WeekRepeatSelectActivity weekRepeatSelectActivity, AbstractC12931v abstractC12931v) {
        abstractC12931v.getClass();
        weekRepeatSelectActivity.m67433Q();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m67430N(WeekRepeatSelectActivity weekRepeatSelectActivity, C19275e c19275e, C19275e.a aVar, int i10) {
        aVar.getClass();
        C21328y0.a aVar2 = C21328y0.f103277a;
        weekRepeatSelectActivity.f70049h = aVar2.m99422r(weekRepeatSelectActivity.f70049h, aVar.m93083l(), aVar2.m99411g(weekRepeatSelectActivity.f70049h, aVar.m93083l()) == 1 ? 0 : 1);
        c19275e.notifyItemChanged(aVar.m93083l());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m67431O(final WeekRepeatSelectActivity weekRepeatSelectActivity, final C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: lm.c
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(WeekRepeatSelectActivity.m67428K((String) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(String.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(String.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(String.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: lm.d
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return WeekRepeatSelectActivity.m67432P(this.f84035a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.week_cl, new InterfaceC16571p() { // from class: lm.e
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return WeekRepeatSelectActivity.m67430N(this.f84036a, c19275e, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m67432P(WeekRepeatSelectActivity weekRepeatSelectActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        AbstractC1895sb abstractC1895sb = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1895sb.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1895sb)) {
                    objInvoke = null;
                }
                AbstractC1895sb abstractC1895sb2 = (AbstractC1895sb) objInvoke;
                aVar.m93086o(abstractC1895sb2);
                abstractC1895sb = abstractC1895sb2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1895sb = (AbstractC1895sb) (interfaceC18964aM93084m instanceof AbstractC1895sb ? interfaceC18964aM93084m : null);
        }
        if (abstractC1895sb != null) {
            abstractC1895sb.f8760C.setText((CharSequence) aVar.m93082k());
            abstractC1895sb.f8758A.setVisibility(C21328y0.f103277a.m99411g(weekRepeatSelectActivity.f70049h, aVar.m93083l()) == 1 ? 0 : 8);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Q */
    private final void m67433Q() {
        Intent intent = new Intent();
        intent.putExtra("repeat_value", this.f70049h);
        C20221e0 c20221e0 = C20221e0.f100007a;
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: renamed from: R */
    public final List<String> m67434R() {
        String string = getString(R.string.mon);
        string.getClass();
        String string2 = getString(R.string.tue);
        string2.getClass();
        String string3 = getString(R.string.wed);
        string3.getClass();
        String string4 = getString(R.string.thu);
        string4.getClass();
        String string5 = getString(R.string.fri);
        string5.getClass();
        String string6 = getString(R.string.sat);
        string6.getClass();
        String string7 = getString(R.string.sun);
        string7.getClass();
        return C20803r.m97730q(string, string2, string3, string4, string5, string6, string7);
    }

    /* JADX INFO: renamed from: S */
    public final void m67435S(int i10) {
        this.f70049h = i10;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_week_repeat_select;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.alarm_clock_repeat);
        string.getClass();
        Toolbar toolbar = getMBind().f8506B.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        RecyclerView recyclerView = getMBind().f8505A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8220e(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), R.drawable.divider, null, false, 6, null), new InterfaceC16571p() { // from class: lm.a
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return WeekRepeatSelectActivity.m67431O(this.f84033a, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(m67434R());
        C12934y.m69823b(getOnBackPressedDispatcher(), this, false, new InterfaceC16567l() { // from class: lm.b
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return WeekRepeatSelectActivity.m67429M(this.f84034a, (AbstractC12931v) obj);
            }
        }, 2, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        m67433Q();
        return true;
    }
}
