package com.zijun.zrun.p266ui.device.alarmClock;

import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1895sb;
import bm.AbstractC1964y2;
import com.baidu.android.common.util.DeviceId;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.alarmClock.SelectRingActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p269d.AbstractC12931v;
import p269d.C12934y;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p739xn.C20221e0;
import p765yn.AbstractC20787i0;
import p765yn.C20804s;
import to.C18910f;

/* JADX INFO: loaded from: classes5.dex */
public final class SelectRingActivity extends AbstractActivityC12349a<AbstractC1964y2> {

    /* JADX INFO: renamed from: h */
    public int f69888h;

    /* JADX INFO: renamed from: i */
    public int f69889i;

    /* JADX INFO: renamed from: K */
    public static C20221e0 m67272K(SelectRingActivity selectRingActivity, C19275e.a aVar) throws IllegalAccessException {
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
            int i10 = selectRingActivity.f69888h;
            int iM93083l = aVar.m93083l();
            ImageView imageView = abstractC1895sb.f8758A;
            if (i10 == iM93083l) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m67273M(SelectRingActivity selectRingActivity, C19275e c19275e, C19275e.a aVar, int i10) {
        aVar.getClass();
        selectRingActivity.f69888h = aVar.m93083l();
        c19275e.notifyDataSetChanged();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m67274N(SelectRingActivity selectRingActivity, AbstractC12931v abstractC12931v) {
        abstractC12931v.getClass();
        selectRingActivity.m67277Q();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m67275O(final SelectRingActivity selectRingActivity, final C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: gm.w
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(SelectRingActivity.m67276P((String) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(String.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(String.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(String.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: gm.x
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return SelectRingActivity.m67272K(this.f77646a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.week_cl, new InterfaceC16571p() { // from class: gm.y
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return SelectRingActivity.m67273M(this.f77647a, c19275e, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static int m67276P(String str, int i10) {
        str.getClass();
        return R.layout.item_week;
    }

    /* JADX INFO: renamed from: Q */
    public final void m67277Q() {
        Intent intent = new Intent();
        intent.putExtra("ring_value", this.f69888h);
        C20221e0 c20221e0 = C20221e0.f100007a;
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: renamed from: R */
    public final void m67278R(int i10) {
        this.f69889i = i10;
    }

    /* JADX INFO: renamed from: S */
    public final void m67279S(int i10) {
        this.f69888h = i10;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_select_ring;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.alarm_clock_ring);
        string.getClass();
        Toolbar toolbar = getMBind().f9092B.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        C18910f c18910f = new C18910f(0, this.f69889i - 1);
        ArrayList arrayList = new ArrayList(C20804s.m97735v(c18910f, 10));
        Iterator<Integer> it = c18910f.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC20787i0) it).nextInt();
            arrayList.add(getString(R.string.alarm_clock_ring) + (iNextInt + 1));
        }
        RecyclerView recyclerView = getMBind().f9091A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8220e(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), R.drawable.divider, null, false, 6, null), new InterfaceC16571p() { // from class: gm.u
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return SelectRingActivity.m67275O(this.f77644a, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(arrayList);
        C12934y.m69823b(getOnBackPressedDispatcher(), this, false, new InterfaceC16567l() { // from class: gm.v
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return SelectRingActivity.m67274N(this.f77645a, (AbstractC12931v) obj);
            }
        }, 2, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        m67277Q();
        return true;
    }
}
