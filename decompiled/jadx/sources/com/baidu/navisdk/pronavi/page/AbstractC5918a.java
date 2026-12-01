package com.baidu.navisdk.pronavi.page;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.framework.interfaces.InterfaceC4702j;
import com.baidu.navisdk.logicframe.C4861b;
import com.baidu.navisdk.logicframe.LogicFrame;
import com.baidu.navisdk.pageframe.p135ui.C5407a;
import com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame;
import com.baidu.navisdk.uiframe.framework.C7246a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;
import p765yn.C20786i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.page.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5918a<U extends BaseUiFrame<?>, L extends LogicFrame<?>> implements InterfaceC4702j {

    /* JADX INFO: renamed from: a */
    private U f28090a;

    /* JADX INFO: renamed from: b */
    private L f28091b;

    /* JADX INFO: renamed from: c */
    private Activity f28092c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f28093d = C20228j.m95603a(b.f28094a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.page.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C20786i<BaseUiFrame<?>>> {

        /* JADX INFO: renamed from: a */
        public static final b f28094a = new b();

        public b() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final C20786i<BaseUiFrame<?>> invoke() {
            return new C20786i<>(4);
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m28770a(BaseUiFrame<?> baseUiFrame, BaseUiFrame<?> baseUiFrame2) {
        if (baseUiFrame2 == null) {
            return;
        }
        if (baseUiFrame == null || !baseUiFrame2.m29076r()) {
            baseUiFrame2.m29071a(baseUiFrame2.m29074p(), (HashMap<String, Object>) null);
            return;
        }
        HashMap<String, Object> mapM29074p = baseUiFrame.m29074p();
        HashMap<String, Object> mapM29074p2 = baseUiFrame2.m29074p();
        HashMap<String, Object> map = new HashMap<>(8, 1.0f);
        HashMap<String, Object> map2 = mapM29074p.isEmpty() ? null : new HashMap<>(mapM29074p);
        for (Map.Entry<String, Object> entry : mapM29074p2.entrySet()) {
            if (map2 == null || !map2.containsKey(entry.getKey())) {
                map.put(entry.getKey(), entry.getValue());
            } else if (!C15526s.m79938b(map2.get(entry.getKey()), entry.getValue())) {
                map.put(entry.getKey(), entry.getValue());
                map2.remove(entry.getKey());
            }
        }
        baseUiFrame2.m29071a(map, map2);
    }

    /* JADX INFO: renamed from: a */
    public abstract L mo28771a();

    /* JADX INFO: renamed from: b */
    public abstract U mo28775b();

    /* JADX INFO: renamed from: b */
    public final boolean m28776b(String str) {
        str.getClass();
        BaseUiFrame<?> baseUiFrameM97602q = m28782h().m97602q();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("isCurShowedUiFrame: ");
            sb2.append(str);
            sb2.append(", ");
            sb2.append(baseUiFrameM97602q != null ? baseUiFrameM97602q.m29073o() : null);
            enumC7268i.m38122e("AbsBNPage", sb2.toString());
        }
        if (baseUiFrameM97602q == null) {
            return false;
        }
        return C15526s.m79938b(baseUiFrameM97602q.m29073o(), str);
    }

    /* JADX INFO: renamed from: c */
    public final Activity m28777c() {
        return this.f28092c;
    }

    /* JADX INFO: renamed from: d */
    public C4861b mo28778d() {
        L l10 = this.f28091b;
        if (l10 != null) {
            return (C4861b) l10.m21129l();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final L m28779e() {
        return this.f28091b;
    }

    /* JADX INFO: renamed from: f */
    public C7246a mo28780f() {
        U u10 = this.f28090a;
        if (u10 != null) {
            return (C5407a) u10.mo26138d();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final U m28781g() {
        return this.f28090a;
    }

    /* JADX INFO: renamed from: h */
    public final C20786i<BaseUiFrame<?>> m28782h() {
        return (C20786i) this.f28093d.getValue();
    }

    /* JADX INFO: renamed from: i */
    public boolean mo28783i() {
        BaseUiFrame<?> baseUiFrameM97602q = m28782h().m97602q();
        if (baseUiFrameM97602q != null) {
            return baseUiFrameM97602q.mo28853g();
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final void m28784j() {
        BaseUiFrame<?> next;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("AbsBNPage", "switchMainUiFrame: ");
        }
        BaseUiFrame<?> baseUiFrameM97602q = m28782h().m97602q();
        if (baseUiFrameM97602q == null || !baseUiFrameM97602q.m29075q()) {
            m28782h().removeFirst();
            Iterator<BaseUiFrame<?>> it = m28782h().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!next.m29075q());
            BaseUiFrame<?> baseUiFrame = next;
            if (baseUiFrameM97602q != null) {
                baseUiFrameM97602q.mo26137c(baseUiFrame);
            }
            if (baseUiFrame != null) {
                baseUiFrame.mo26141f(baseUiFrameM97602q);
            }
            if (baseUiFrameM97602q != null) {
                baseUiFrameM97602q.mo26135a(baseUiFrame);
                baseUiFrameM97602q.mo28905j();
            }
            if (baseUiFrame != null) {
                baseUiFrame.mo26139d(baseUiFrameM97602q);
                baseUiFrame.start();
                baseUiFrame.resume();
            }
            m28770a(baseUiFrameM97602q, baseUiFrame);
            if (baseUiFrameM97602q != null) {
                baseUiFrameM97602q.stop();
                baseUiFrameM97602q.m29072b(baseUiFrame);
                baseUiFrameM97602q.destroy();
            }
            if (baseUiFrame != null) {
                baseUiFrame.mo26140e(baseUiFrameM97602q);
            }
            for (BaseUiFrame<?> baseUiFrame2 : m28782h()) {
                if (!baseUiFrame2.m29075q()) {
                    baseUiFrame2.destroy();
                }
            }
            m28782h().clear();
            if (baseUiFrame != null) {
                m28782h().add(baseUiFrame);
            }
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onDestroy() {
        Iterator<BaseUiFrame<?>> it = m28782h().iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        L l10 = this.f28091b;
        if (l10 != null) {
            l10.destroy();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onPause() {
        Iterator<BaseUiFrame<?>> it = m28782h().iterator();
        while (it.hasNext()) {
            it.next().pause();
        }
        L l10 = this.f28091b;
        if (l10 != null) {
            l10.pause();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onResume() {
        BaseUiFrame<?> baseUiFrameM97602q = m28782h().m97602q();
        if (baseUiFrameM97602q != null) {
            baseUiFrameM97602q.resume();
        }
        L l10 = this.f28091b;
        if (l10 != null) {
            l10.resume();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStart() {
        BaseUiFrame<?> baseUiFrameM97602q = m28782h().m97602q();
        if (baseUiFrameM97602q != null) {
            baseUiFrameM97602q.start();
        }
        L l10 = this.f28091b;
        if (l10 != null) {
            l10.start();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStop() {
        Iterator<BaseUiFrame<?>> it = m28782h().iterator();
        while (it.hasNext()) {
            it.next().mo28908m();
        }
        L l10 = this.f28091b;
        if (l10 != null) {
            l10.stop();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.page.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public void mo21221a(Context context, Bundle bundle) {
        if (context != null) {
            this.f28092c = (Activity) context;
            L l10 = (L) mo28771a();
            this.f28091b = l10;
            l10.getClass();
            l10.create();
            U u10 = (U) mo28775b();
            this.f28090a = u10;
            if (u10 != null) {
                m28782h().add(u10);
                return;
            }
            return;
        }
        C3582i.m15514a("null cannot be cast to non-null type android.app.Activity");
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public View mo21220a(Activity activity, Bundle bundle, View view) {
        U u10 = this.f28090a;
        u10.getClass();
        u10.create();
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m28773a(Configuration configuration, ViewGroup viewGroup) {
        viewGroup.getClass();
        BaseUiFrame<?> baseUiFrameM97602q = m28782h().m97602q();
        if (baseUiFrameM97602q != null) {
            baseUiFrameM97602q.mo26134a(configuration, viewGroup);
        }
        m28769a(configuration);
    }

    /* JADX INFO: renamed from: a */
    private final void m28769a(Configuration configuration) {
        BaseUiFrame<?> baseUiFrameM97602q = m28782h().m97602q();
        for (BaseUiFrame<?> baseUiFrame : m28782h()) {
            if (!C15526s.m79938b(baseUiFrameM97602q, baseUiFrame)) {
                baseUiFrame.mo26135a((BaseUiFrame<?>) null);
                baseUiFrame.mo26136c(configuration);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m28772a(int i10, BaseUiFrame<?> baseUiFrame) {
        baseUiFrame.getClass();
        BaseUiFrame<?> baseUiFrameM97602q = m28782h().m97602q();
        if (baseUiFrameM97602q != null) {
            baseUiFrameM97602q.mo26137c(baseUiFrame);
        }
        baseUiFrame.mo26141f(baseUiFrameM97602q);
        if (baseUiFrameM97602q != null) {
            baseUiFrameM97602q.mo26135a(baseUiFrame);
            baseUiFrameM97602q.pause();
        }
        baseUiFrame.mo26139d(baseUiFrameM97602q);
        baseUiFrame.create();
        baseUiFrame.start();
        baseUiFrame.resume();
        m28782h().addFirst(baseUiFrame);
        m28770a(baseUiFrameM97602q, baseUiFrame);
        if (baseUiFrameM97602q != null) {
            baseUiFrameM97602q.stop();
            baseUiFrameM97602q.m29072b(baseUiFrame);
            if (!baseUiFrameM97602q.m29075q()) {
                baseUiFrameM97602q.destroy();
                m28782h().remove(baseUiFrameM97602q);
            }
        }
        baseUiFrame.mo26140e(baseUiFrameM97602q);
    }

    /* JADX INFO: renamed from: a */
    public final void m28774a(boolean z10) {
        for (BaseUiFrame<?> baseUiFrame : m28782h()) {
            RGUiFrame rGUiFrame = baseUiFrame instanceof RGUiFrame ? (RGUiFrame) baseUiFrame : null;
            if (rGUiFrame != null) {
                rGUiFrame.mo28899a(z10);
            }
        }
    }
}
