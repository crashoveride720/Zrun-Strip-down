package com.baidu.navisdk.pronavi.icar.p140ui.fixedbtn.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.pronavi.p154ui.carlife.controller.ViewOnKeyListenerC6121a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes2.dex */
public final class RGBottomFixedBtnLayout extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f27298a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27299b;

    /* JADX INFO: renamed from: c */
    private final int f27300c;

    /* JADX INFO: renamed from: d */
    private final int f27301d;

    /* JADX INFO: renamed from: e */
    private InterfaceC5640b f27302e;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.RGBottomFixedBtnLayout$b */
    public interface InterfaceC5640b {
        void onClickItem(int i10, View view);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.RGBottomFixedBtnLayout$c */
    public static final class C5641c extends AbstractC15528u implements InterfaceC16556a<ArrayList<C5647a>> {

        /* JADX INFO: renamed from: a */
        public static final C5641c f27303a = new C5641c();

        public C5641c() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final ArrayList<C5647a> invoke() {
            return new ArrayList<>(5);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.RGBottomFixedBtnLayout$d */
    public static final class C5642d extends AbstractC15528u implements InterfaceC16556a<ArrayList<RGICarBottomFixedBtnView>> {

        /* JADX INFO: renamed from: a */
        public static final C5642d f27304a = new C5642d();

        public C5642d() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final ArrayList<RGICarBottomFixedBtnView> invoke() {
            return new ArrayList<>(5);
        }
    }

    static {
        new C5639a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGBottomFixedBtnLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        context.getClass();
        this.f27298a = C20228j.m95603a(C5641c.f27303a);
        this.f27299b = C20228j.m95603a(C5642d.f27304a);
        this.f27300c = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_bottom_fixed_btn_size);
        this.f27301d = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_bottom_fixed_refresh_btn_size);
        setOrientation(0);
        setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RGBottomFixedBtnLayout.m27508a(view);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private final RGICarBottomFixedBtnView m27507a(C5647a c5647a, int i10) {
        LinearLayout.LayoutParams layoutParams;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomFixedBtnLayout", "createItem: " + c5647a + ", " + i10);
        }
        RGICarBottomFixedBtnView rGICarBottomFixedBtnView = (i10 < 0 || i10 >= getMItemView().size()) ? null : getMItemView().get(i10);
        if (rGICarBottomFixedBtnView == null) {
            Context context = getContext();
            context.getClass();
            RGICarBottomFixedBtnView rGICarBottomFixedBtnView2 = new RGICarBottomFixedBtnView(context, null, 0, 6, null);
            if (c5647a.m27534c() == 2) {
                int i11 = this.f27301d;
                layoutParams = new LinearLayout.LayoutParams(i11, i11);
            } else {
                int i12 = this.f27300c;
                layoutParams = new LinearLayout.LayoutParams(i12, i12);
            }
            layoutParams.weight = 10.0f;
            layoutParams.gravity = 16;
            rGICarBottomFixedBtnView2.setLayoutParams(layoutParams);
            getMItemView().add(i10, rGICarBottomFixedBtnView2);
            rGICarBottomFixedBtnView = rGICarBottomFixedBtnView2;
        }
        rGICarBottomFixedBtnView.setTag(Integer.valueOf(c5647a.m27534c()));
        if (C15526s.m79938b(rGICarBottomFixedBtnView.getTag(), 1)) {
            rGICarBottomFixedBtnView.setNeedAnimation(true);
            ViewOnKeyListenerC6121a.m29847f().m29849a(rGICarBottomFixedBtnView);
        }
        rGICarBottomFixedBtnView.setOnClickListener(this);
        rGICarBottomFixedBtnView.m27530a(c5647a.m27531a(), c5647a.m27533b());
        if (C15526s.m79938b(rGICarBottomFixedBtnView.getTag(), 2)) {
            ViewOnKeyListenerC6121a.m29847f().m29851b(rGICarBottomFixedBtnView);
        }
        return rGICarBottomFixedBtnView;
    }

    private final ArrayList<C5647a> getMItemList() {
        return (ArrayList) this.f27298a.getValue();
    }

    private final ArrayList<RGICarBottomFixedBtnView> getMItemView() {
        return (ArrayList) this.f27299b.getValue();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC5640b interfaceC5640b = this.f27302e;
        if (interfaceC5640b != null) {
            if (view == null) {
                interfaceC5640b = null;
            }
            if (interfaceC5640b != null) {
                view.getClass();
                Object tag = view.getTag();
                if (tag != null) {
                    interfaceC5640b.onClickItem(((Integer) tag).intValue(), view);
                } else {
                    C3582i.m15514a("null cannot be cast to non-null type kotlin.Int");
                }
            }
        }
    }

    public final void setOnClickItem(InterfaceC5640b interfaceC5640b) {
        interfaceC5640b.getClass();
        this.f27302e = interfaceC5640b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.fixedbtn.view.RGBottomFixedBtnLayout$a */
    public static final class C5639a {
        public /* synthetic */ C5639a(C15509j c15509j) {
            this();
        }

        private C5639a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGBottomFixedBtnLayout(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        context.getClass();
    }

    public /* synthetic */ RGBottomFixedBtnLayout(Context context, AttributeSet attributeSet, int i10, int i11, int i12, C15509j c15509j) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGBottomFixedBtnLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX INFO: renamed from: a */
    public final void m27512a(ArrayList<C5647a> arrayList) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomFixedBtnLayout", "updateItem: " + arrayList);
        }
        if (arrayList == null) {
            return;
        }
        removeAllViews();
        getMItemList().clear();
        getMItemList().addAll(arrayList);
        int i10 = 0;
        for (Object obj : getMItemList()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            addView(m27507a((C5647a) obj, i10));
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27511a(C5647a c5647a) {
        RGICarBottomFixedBtnView rGICarBottomFixedBtnView;
        c5647a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomFixedBtnLayout", "updateItem: " + c5647a);
        }
        Iterator<C5647a> it = getMItemList().iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (it.next().m27534c() == c5647a.m27534c()) {
                break;
            } else {
                i10++;
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGBottomFixedBtnLayout", "updateItem: " + i10);
        }
        if (i10 < 0 || i10 >= getMItemView().size() || (rGICarBottomFixedBtnView = (RGICarBottomFixedBtnView) C20771a0.m97535a0(getMItemView(), i10)) == null) {
            return;
        }
        rGICarBottomFixedBtnView.m27530a(c5647a.m27531a(), c5647a.m27533b());
    }

    /* JADX INFO: renamed from: a */
    public final View m27510a(int i10) {
        Object obj;
        Iterator<T> it = getMItemView().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            RGICarBottomFixedBtnView rGICarBottomFixedBtnView = (RGICarBottomFixedBtnView) next;
            Object tag = rGICarBottomFixedBtnView != null ? rGICarBottomFixedBtnView.getTag() : null;
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null && num.intValue() == i10) {
                obj = next;
                break;
            }
        }
        return (View) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27508a(View view) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomFixedBtnLayout", "onclick: ");
        }
    }
}
