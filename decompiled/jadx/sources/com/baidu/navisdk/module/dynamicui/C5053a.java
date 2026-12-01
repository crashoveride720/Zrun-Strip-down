package com.baidu.navisdk.module.dynamicui;

import android.app.Activity;
import android.content.Context;
import com.baidu.baidumaps.mystique.MystiqueEngine;
import com.baidu.baidumaps.mystique.base.MystiqueCallback;
import com.baidu.baidumaps.mystique.base.log.MystiqueLogCallback;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4757e;
import com.baidu.navisdk.module.dynamicui.bubble.C5056b;
import com.baidu.navisdk.module.dynamicui.bubble.C5057c;
import com.baidu.navisdk.module.dynamicui.dialog.C5062b;
import com.baidu.navisdk.module.dynamicui.dialog.DialogC5063c;
import com.baidu.navisdk.module.dynamicui.model.C5075b;
import com.baidu.navisdk.module.dynamicui.p129i.InterfaceC5072b;
import com.baidu.navisdk.skyeye.event.C6437b;
import com.baidu.navisdk.skyeye.event.C6441f;
import com.baidu.navisdk.skyeye.event.C6442g;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import java.util.Map;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import org.json.JSONException;
import org.json.JSONObject;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5053a {

    /* JADX INFO: renamed from: f */
    public static final b f24456f = new b(null);

    /* JADX INFO: renamed from: g */
    private static final InterfaceC20227i<C5053a> f24457g = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, a.f24463a);

    /* JADX INFO: renamed from: a */
    private DialogC5063c f24458a;

    /* JADX INFO: renamed from: b */
    private C5057c f24459b;

    /* JADX INFO: renamed from: c */
    private boolean f24460c;

    /* JADX INFO: renamed from: d */
    private C4751a.a f24461d;

    /* JADX INFO: renamed from: e */
    private boolean f24462e;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.a$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C5053a> {

        /* JADX INFO: renamed from: a */
        public static final a f24463a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5053a invoke() {
            return new C5053a(null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.a$c */
    public static final class c implements MystiqueLogCallback {
        public c(String str, String str2) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.a$d */
    public static final class d implements C4751a.a {
        public d() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if (obj instanceof C6441f) {
                C5053a.this.f24460c = true;
                return;
            }
            if (obj instanceof C6442g) {
                if (((C6442g) obj).f29735a == 256) {
                    C5053a.this.f24460c = true;
                }
            } else if (obj instanceof C6437b) {
                C5053a.this.f24460c = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.a$e */
    public static final class e implements MystiqueCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f24465a;

        public e(C5053a c5053a, Activity activity, C5056b c5056b) {
            this.f24465a = activity;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.a$f */
    public static final class f implements MystiqueCallback {
        public f(C5053a c5053a, Context context, C5062b c5062b) {
        }
    }

    private C5053a() {
        this.f24461d = new d();
    }

    /* JADX INFO: renamed from: b */
    private final void m23290b(MystiqueEngine mystiqueEngine, String str, String str2) {
        if (mystiqueEngine == null) {
            return;
        }
        mystiqueEngine.registerClickHandler(NavigationLuaField.NAVI_LUA_NPC_CLOSE, new C5069g(this, str, str2));
        mystiqueEngine.registerClickHandler("target_style", new C5069g(this, str, str2));
        for (Map.Entry<String, InterfaceC5072b> entry : C5054b.m23304b().m23305a().entrySet()) {
            String key = entry.getKey();
            mystiqueEngine.registerClickHandler(key, new C5070h(this, str, str2, key, entry.getValue()));
        }
    }

    /* JADX INFO: renamed from: c */
    private static final void m23293c(C5053a c5053a, String str, String str2, String str3, String str4) {
        C5075b c5075b = new C5075b(c5053a.f24458a, str, str2, str3, str4);
        C7411b.m39083r().m39087a("28.6.9.1344", C5059c.f24474a.m23314a(str, str2), "target_style", c5075b.m23356a().m23360c());
        DialogC5063c dialogC5063c = c5053a.f24458a;
        if (dialogC5063c == null) {
            return;
        }
        dialogC5063c.m23317a(c5075b.m23356a().m23359b());
        throw null;
    }

    /* JADX INFO: renamed from: g */
    private final void m23295g() {
        C4751a.m21395a().m21400a(this.f24461d, C4757e.class, C6441f.class, C6442g.class, C6437b.class);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m23297a(Activity activity, C5056b c5056b) {
        EnumC7268i enumC7268i = EnumC7268i.DYNA_DATA;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("DynamicUICreator", "showBubble, context = " + activity + " model = " + c5056b);
        }
        if (!c5056b.m23352a().m23313a()) {
            return false;
        }
        String strM23332a = C5067e.m23329b().m23332a(c5056b.m23353b(), c5056b.m23355c());
        MystiqueEngine mystiqueEngineWith = MystiqueEngine.with(activity);
        try {
            m23286a(mystiqueEngineWith, c5056b.m23353b(), c5056b.m23355c());
            m23295g();
            mystiqueEngineWith.inflate(new JSONObject(strM23332a), ScreenUtil.getInstance().getWidthPixels(), m23296a(), new e(this, activity, c5056b), m23285a(c5056b.m23353b(), c5056b.m23355c()));
            return true;
        } catch (JSONException e10) {
            EnumC7268i.DYNA_DATA.m38116c("DynamicUICreator", "show fail ,e = " + e10);
            e10.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m23301d() {
        return this.f24462e;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m23302e() {
        return m23301d() || m23300c();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.a$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C5053a m23303a() {
            return (C5053a) C5053a.f24457g.getValue();
        }

        private b() {
        }
    }

    public /* synthetic */ C5053a(C15509j c15509j) {
        this();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m23300c() {
        C5057c c5057c = this.f24459b;
        if (c5057c == null) {
            return false;
        }
        c5057c.m23311b();
        throw null;
    }

    /* JADX INFO: renamed from: b */
    private static final void m23292b(C5053a c5053a, String str, String str2, String str3, String str4) {
        C7411b.m39083r().m39087a("28.6.9.1344", C5059c.f24474a.m23314a(str, str2), NavigationLuaField.NAVI_LUA_NPC_CLOSE, new C5075b(c5053a.f24458a, str, str2, str3, str4).m23356a().m23360c());
        DialogC5063c dialogC5063c = c5053a.f24458a;
        if (dialogC5063c != null) {
            dialogC5063c.dismiss();
        }
    }

    /* JADX INFO: renamed from: b */
    private static final void m23291b(C5053a c5053a, String str, String str2, String str3, InterfaceC5072b interfaceC5072b, String str4, String str5) {
        DialogC5063c dialogC5063c;
        C5075b c5075b = new C5075b(c5053a.f24458a, str, str2, str4, str5);
        C7411b.m39083r().m39087a("28.6.9.1344", C5059c.f24474a.m23314a(str, str2), str3, c5075b.m23356a().m23360c());
        interfaceC5072b.mo23351a(c5075b);
        if (!c5075b.m23356a().m23361d() || (dialogC5063c = c5053a.f24458a) == null) {
            return;
        }
        dialogC5063c.dismiss();
    }

    /* JADX INFO: renamed from: b */
    public final void m23299b() {
        DialogC5063c dialogC5063c = this.f24458a;
        if (dialogC5063c != null) {
            dialogC5063c.dismiss();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m23298a(Context context, C5062b c5062b) {
        EnumC7268i enumC7268i = EnumC7268i.DYNA_DATA;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("DynamicUICreator", "showDialog, context = " + context + " model = " + c5062b);
        }
        this.f24462e = true;
        String strM23332a = C5067e.m23329b().m23332a(c5062b.m23353b(), c5062b.m23355c());
        MystiqueEngine mystiqueEngineWith = MystiqueEngine.with(context);
        try {
            m23290b(mystiqueEngineWith, c5062b.m23353b(), c5062b.m23355c());
            m23295g();
            mystiqueEngineWith.inflate(new JSONObject(strM23332a), -1, -1, new f(this, context, c5062b), m23285a(c5062b.m23353b(), c5062b.m23355c()));
        } catch (JSONException e10) {
            EnumC7268i.DYNA_DATA.m38116c("DynamicUICreator", "show fail ,e = " + e10);
            this.f24462e = false;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private final MystiqueLogCallback m23285a(String str, String str2) {
        return new c(str, str2);
    }

    /* JADX INFO: renamed from: a */
    private final void m23286a(MystiqueEngine mystiqueEngine, String str, String str2) {
        if (mystiqueEngine == null) {
            return;
        }
        mystiqueEngine.registerClickHandler(NavigationLuaField.NAVI_LUA_NPC_CLOSE, new C5069g(this, str, str2));
        for (Map.Entry<String, InterfaceC5072b> entry : C5054b.m23304b().m23305a().entrySet()) {
            String key = entry.getKey();
            mystiqueEngine.registerClickHandler(key, new C5070h(this, str, str2, key, entry.getValue()));
        }
    }

    /* JADX INFO: renamed from: a */
    private static final void m23288a(C5053a c5053a, String str, String str2, String str3, String str4) {
        C7411b.m39083r().m39087a("28.6.9.1344", C5059c.f24474a.m23314a(str, str2), NavigationLuaField.NAVI_LUA_NPC_CLOSE, new C5075b(c5053a.f24459b, str, str2, str3, str4).m23356a().m23360c());
        C5057c c5057c = c5053a.f24459b;
        if (c5057c == null) {
            return;
        }
        c5057c.m23310a();
        throw null;
    }

    /* JADX INFO: renamed from: a */
    private static final void m23287a(C5053a c5053a, String str, String str2, String str3, InterfaceC5072b interfaceC5072b, String str4, String str5) {
        C5057c c5057c;
        C5075b c5075b = new C5075b(c5053a.f24459b, str, str2, str4, str5);
        C7411b.m39083r().m39087a("28.6.9.1344", C5059c.f24474a.m23314a(str, str2), str3, c5075b.m23356a().m23360c());
        interfaceC5072b.mo23351a(c5075b);
        if (!c5075b.m23356a().m23361d() || (c5057c = c5053a.f24459b) == null) {
            return;
        }
        c5057c.m23310a();
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final int m23296a() {
        return ScreenUtil.getInstance().getAbsoluteHeight() - ScreenUtil.getInstance().getStatusBarHeightFullScreen(C4665a.m20958c().m20961b());
    }
}
