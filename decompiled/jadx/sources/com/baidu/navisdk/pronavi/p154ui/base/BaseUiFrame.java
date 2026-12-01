package com.baidu.navisdk.pronavi.p154ui.base;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.pageframe.p135ui.BNStoreUiFrame;
import com.baidu.navisdk.pageframe.p135ui.C5407a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public class BaseUiFrame<C extends C5407a> extends BNStoreUiFrame<C> {

    /* JADX INFO: renamed from: s */
    private boolean f28200s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC20227i f28201t;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.base.BaseUiFrame$a */
    public static final class C5974a extends AbstractC15528u implements InterfaceC16556a<HashMap<String, Object>> {

        /* JADX INFO: renamed from: a */
        public static final C5974a f28202a = new C5974a();

        public C5974a() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final HashMap<String, Object> invoke() {
            return new HashMap<>(8, 1.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseUiFrame(String str, C c10, View view, boolean z10) {
        super(str, c10, view);
        str.getClass();
        c10.getClass();
        this.f28200s = z10;
        this.f28201t = C20228j.m95603a(C5974a.f28202a);
    }

    /* JADX INFO: renamed from: b */
    private final String m29068b(HashMap<String, Object> map) {
        StringBuilder sb2 = new StringBuilder();
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                sb2.append(entry.getKey());
                sb2.append("=");
                sb2.append(entry.getValue());
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: s */
    private final HashMap<String, Object> m29069s() {
        return (HashMap) this.f28201t.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m29071a(HashMap<String, Object> map, HashMap<String, Object> map2) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "handleNaviMapFun: " + m29068b(map));
        }
        m29069s().clear();
        if (map2 != null) {
            m29069s().putAll(map2);
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        mo29070a(map);
        m29069s().putAll(map);
    }

    /* JADX INFO: renamed from: c */
    public void mo26137c(BaseUiFrame<?> baseUiFrame) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f34618a;
            StringBuilder sb2 = new StringBuilder("onHideBefore4SwitchUiFrame: ");
            sb2.append(baseUiFrame != null ? baseUiFrame.m29073o() : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo26139d(BaseUiFrame<?> baseUiFrame) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f34618a;
            StringBuilder sb2 = new StringBuilder("onShow4SwitchUiFrame: ");
            sb2.append(baseUiFrame != null ? baseUiFrame.m29073o() : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo26140e(BaseUiFrame<?> baseUiFrame) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f34618a;
            StringBuilder sb2 = new StringBuilder("onShowAfter4SwitchUiFrame: ");
            sb2.append(baseUiFrame != null ? baseUiFrame.m29073o() : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo26141f(BaseUiFrame<?> baseUiFrame) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f34618a;
            StringBuilder sb2 = new StringBuilder("onShowBefore4SwitchUiFrame: ");
            sb2.append(baseUiFrame != null ? baseUiFrame.m29073o() : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: n */
    public HashMap<String, Object> mo26145n() {
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final String m29073o() {
        return this.f34619b;
    }

    /* JADX INFO: renamed from: p */
    public final HashMap<String, Object> m29074p() {
        HashMap<String, Object> map = new HashMap<>(8, 1.0f);
        map.putAll(m29069s());
        HashMap<String, Object> mapMo26145n = mo26145n();
        if (mapMo26145n != null) {
            map.putAll(mapMo26145n);
        }
        return map;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m29075q() {
        return this.f28200s;
    }

    /* JADX INFO: renamed from: r */
    public boolean m29076r() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void mo26136c(Configuration configuration) {
    }

    /* JADX INFO: renamed from: b */
    public void m29072b(BaseUiFrame<?> baseUiFrame) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f34618a;
            StringBuilder sb2 = new StringBuilder("onHideAfter4SwitchUiFrame: ");
            sb2.append(baseUiFrame != null ? baseUiFrame.m29073o() : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo26135a(BaseUiFrame<?> baseUiFrame) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f34618a;
            StringBuilder sb2 = new StringBuilder("onHide4SwitchUiFrame: ");
            sb2.append(baseUiFrame != null ? baseUiFrame.m29073o() : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo29070a(HashMap<String, Object> map) {
        map.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "handleNaviMapFunChange: " + m29068b(map));
        }
    }

    /* JADX INFO: renamed from: a */
    public ViewGroup mo26133a(Context context, int i10) {
        return null;
    }
}
