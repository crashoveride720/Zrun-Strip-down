package com.baidu.navisdk.pronavi.logic.service.mutilmap;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.abtest.mpabtest.C4945b;
import com.baidu.navisdk.module.abtest.mpabtest.C4946c;
import com.baidu.navisdk.module.abtest.mpabtest.EnumC4944a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.pronavi.logic.func.multimap.RGMultiMapStateFunc;
import com.baidu.navisdk.pronavi.logic.func.multimap.enums.EnumC5769a;
import com.baidu.navisdk.pronavi.logic.func.multimap.enums.EnumC5770b;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5778a;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5779b;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5781d;
import com.baidu.navisdk.pronavi.logic.func.multimap.params.C5782e;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5851b;
import com.baidu.navisdk.pronavi.p139hd.hdnavi.C5631b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7266h;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.HashSet;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import org.json.JSONObject;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGMultiMapStateService<C extends C5758a> extends RGBaseLogicService<C> implements InterfaceC5848a {

    /* JADX INFO: renamed from: y */
    public static final C5842a f27926y = new C5842a(null);

    /* JADX INFO: renamed from: q */
    private int f27927q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC20227i f27928r;

    /* JADX INFO: renamed from: s */
    private RGMultiMapStateFunc<C> f27929s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC20227i f27930t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC20227i f27931u;

    /* JADX INFO: renamed from: v */
    private long f27932v;

    /* JADX INFO: renamed from: w */
    private final InterfaceC20227i f27933w;

    /* JADX INFO: renamed from: x */
    private EnumC5850a f27934x;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService$b */
    public /* synthetic */ class C5843b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27936a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f27937b;

        static {
            int[] iArr = new int[EnumC5850a.values().length];
            iArr[EnumC5850a.D3.ordinal()] = 1;
            iArr[EnumC5850a.SPLIT.ordinal()] = 2;
            f27936a = iArr;
            int[] iArr2 = new int[EnumC5851b.values().length];
            iArr2[EnumC5851b.ONE_MAP.ordinal()] = 1;
            f27937b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService$c */
    public static final class C5844c extends AbstractC15528u implements InterfaceC16556a<C5631b> {

        /* JADX INFO: renamed from: a */
        public static final C5844c f27938a = new C5844c();

        public C5844c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5631b invoke() {
            return new C5631b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService$d */
    public static final class C5845d extends AbstractC15528u implements InterfaceC16556a<Bundle> {

        /* JADX INFO: renamed from: a */
        public static final C5845d f27939a = new C5845d();

        public C5845d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Bundle invoke() {
            return new Bundle();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService$e */
    public static final class C5846e extends AbstractC15528u implements InterfaceC16556a<C5474o> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C f27940a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5846e(C c10) {
            super(0);
            this.f27940a = c10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5474o invoke() {
            return (C5474o) this.f27940a.m25951b(C5474o.class);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService$f */
    public static final class C5847f extends AbstractC15528u implements InterfaceC16556a<HashSet<String>> {

        /* JADX INFO: renamed from: a */
        public static final C5847f f27941a = new C5847f();

        public C5847f() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final HashSet<String> invoke() {
            return new HashSet<>(4, 1.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGMultiMapStateService(C c10) {
        super(c10);
        c10.getClass();
        this.f27927q = 1;
        this.f27928r = C20228j.m95603a(new C5846e(c10));
        this.f27930t = C20228j.m95603a(C5845d.f27939a);
        this.f27931u = C20228j.m95603a(C5844c.f27938a);
        this.f27933w = C20228j.m95603a(C5847f.f27941a);
        this.f27934x = m28504y();
    }

    /* JADX INFO: renamed from: A */
    private final Bundle m28484A() {
        return (Bundle) this.f27930t.getValue();
    }

    /* JADX INFO: renamed from: B */
    private final C5474o m28485B() {
        return (C5474o) this.f27928r.getValue();
    }

    /* JADX INFO: renamed from: C */
    private final HashSet<String> m28486C() {
        return (HashSet) this.f27933w.getValue();
    }

    /* JADX INFO: renamed from: D */
    private final boolean m28487D() {
        return ((C5758a) this.f22320i).m28076c(RGFSMTable.FsmState.BrowseMap) && m28485B().m26560d();
    }

    /* JADX INFO: renamed from: E */
    private final boolean m28488E() {
        if (!m28486C().isEmpty()) {
            return true;
        }
        if (!m21129l().m28076c(RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer)) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "isTempShieldHDNavi FsmState.NearbySearch or DynamicLayer");
        }
        return true;
    }

    /* JADX INFO: renamed from: F */
    private final void m28489F() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "restoreFunctions: ");
        }
    }

    /* JADX INFO: renamed from: G */
    private final void m28490G() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "shieldFunctions: ");
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28491a(C5474o.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onMultiMapChange: " + bVar);
        }
        int i10 = C5843b.f27936a[bVar.m26572c().ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (bVar.m26570b() != EnumC5850a.SPLIT && bVar.m26570b() != EnumC5850a.D3) {
                m28490G();
                ProNaviStatItem.m38884L().m38915h(C6929b0.m36405D().m36439i());
                JNIGuidanceControl.getInstance().setInCarLaneGuide(1);
            }
            if (C5843b.f27937b[bVar.m26573d().ordinal()] == 1) {
                m28496b(bVar.m26572c());
            }
        } else {
            if (bVar.m26570b() != EnumC5850a.D2 && bVar.m26570b() != EnumC5850a.INVALID) {
                m28489F();
                ProNaviStatItem.m38884L().m38914g(C6929b0.m36405D().m36439i());
                JNIGuidanceControl.getInstance().setExitCarLaneGuide(1);
            }
            if (C5843b.f27937b[bVar.m26573d().ordinal()] == 1) {
                m28496b(bVar.m26572c());
            }
        }
        C7411b c7411bM39083r = C7411b.m39083r();
        String str = "" + this.f27927q;
        C5842a c5842a = f27926y;
        c7411bM39083r.m39087a("11.0.2.1597", str, c5842a.m28513a(bVar.m26572c()), c5842a.m28513a(bVar.m26570b()));
    }

    /* JADX INFO: renamed from: b */
    private final void m28497b(String str, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "tempExitTo2DMap: " + str);
        }
        m28486C().add(str);
        m28485B().m26554a(EnumC5850a.D2, z10);
    }

    /* JADX INFO: renamed from: c */
    private final void m28500c(String str, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "tempExitTo3DMap: " + str + ", " + m28485B().m26564h());
        }
        if (m28485B().m26564h()) {
            m28486C().add(str);
            m28485B().m26554a(EnumC5850a.D3, z10);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m28501e(Message message) {
        boolean hdMapData;
        EnumC5850a enumC5850a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleLaneMsg: " + C7266h.m38093a(message));
        }
        boolean z10 = enumC7268i.m38120d() && message.arg2 == -3456;
        Bundle bundle = new Bundle();
        try {
            hdMapData = BNRouteGuider.getInstance().getHdMapData(bundle);
        } catch (Throwable th2) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c(this.f22318g, "handleLaneMsg getHdMapData exception:" + th2);
            }
            hdMapData = false;
        }
        if (z10) {
            hdMapData = true;
        }
        if (!hdMapData) {
            if (message.arg1 != 0) {
                return;
            }
            bundle.clear();
            bundle.putAll(m28484A());
            bundle.putInt("screenState", 0);
        }
        m28484A().clear();
        m28484A().putAll(bundle);
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(this.f22318g, "handleLaneMsg: " + bundle);
        }
        int i10 = m28484A().getInt("screenState", 0);
        if (z10) {
            i10 = message.arg1;
        }
        m28485B().m26553a(i10);
        if (i10 == 1) {
            boolean zM28488E = m28488E();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f27932v > 3000) {
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e(this.f22318g, "handleLaneMsg: preload， " + this.f27934x + ' ');
                }
                if (!m28487D() && !zM28488E && ((enumC5850a = this.f27934x) == EnumC5850a.SPLIT || enumC5850a == EnumC5850a.D3)) {
                    m28485B().m26556a(true);
                }
                m28505z().m27485b();
            }
            this.f27932v = jCurrentTimeMillis;
            return;
        }
        if (i10 != 2 && i10 != 3) {
            m28485B().m26556a(false);
            C5474o c5474oM28485B = m28485B();
            EnumC5851b enumC5851b = EnumC5851b.LANE;
            EnumC5850a enumC5850a2 = EnumC5850a.INVALID;
            c5474oM28485B.m26555a(enumC5851b, enumC5850a2);
            if (m28485B().m26558b() != enumC5850a2) {
                m28493a(this, enumC5850a2, m28484A(), false, 4, null);
                return;
            } else {
                if (enumC7268i3.m38117c()) {
                    enumC7268i3.m38116c(this.f22318g, "handleLaneMsg: last state == invalid");
                    return;
                }
                return;
            }
        }
        boolean zM28488E2 = m28488E();
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(this.f22318g, "handleLaneMsg default state: " + this.f27934x + ", " + zM28488E2);
        }
        m28485B().m26556a(false);
        if (zM28488E2 || m28487D()) {
            return;
        }
        m28485B().m26555a(EnumC5851b.LANE, this.f27934x);
        EnumC5850a enumC5850a3 = this.f27934x;
        if (enumC5850a3 == EnumC5850a.SPLIT || enumC5850a3 == EnumC5850a.D3) {
            m28493a(this, enumC5850a3, m28484A(), false, 4, null);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m28502f(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleOneMapMsg: " + C7266h.m38093a(message));
        }
    }

    /* JADX INFO: renamed from: y */
    private final EnumC5850a m28504y() {
        BNCommSettingManager bNCommSettingManager = BNCommSettingManager.getInstance();
        C5842a c5842a = f27926y;
        int userSetMultiMapState = bNCommSettingManager.getUserSetMultiMapState(c5842a.m28512a(m28071x(), m21129l().mo20781e()));
        if (!c5842a.m28514a(m21129l().mo20781e()) && userSetMultiMapState == 2) {
            userSetMultiMapState = 3;
        }
        return m28499c(userSetMultiMapState);
    }

    /* JADX INFO: renamed from: z */
    private final C5631b m28505z() {
        return (C5631b) this.f27931u.getValue();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        if (C7050b.m37609q()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "handleRouteGuideMsg: is ar navi");
                return;
            }
            return;
        }
        int i10 = message.what;
        if (i10 == 4483) {
            m28501e(message);
        } else {
            if (i10 != 4505) {
                return;
            }
            m28502f(message);
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGMultiMapStateService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4483};
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService$a */
    public static final class C5842a {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService$a$a */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f27935a;

            static {
                int[] iArr = new int[EnumC5850a.values().length];
                iArr[EnumC5850a.D3.ordinal()] = 1;
                iArr[EnumC5850a.SPLIT.ordinal()] = 2;
                f27935a = iArr;
            }
        }

        public /* synthetic */ C5842a(C15509j c15509j) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0081  */
        /* JADX WARN: Code duplicated, block: B:29:0x0089  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:54:0x0106  */
        /* JADX WARN: Code duplicated, block: B:57:0x010b  */
        /* JADX WARN: Code duplicated, block: B:59:0x0112 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:60:0x0114  */
        /* JADX WARN: Code duplicated, block: B:61:0x0116  */
        /* JADX WARN: Code duplicated, block: B:62:0x0118  */
        /* JADX WARN: Code duplicated, block: B:71:0x012f  */
        /* JADX WARN: Instruction removed from duplicated block: B:29:0x0089, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:47:0x00e8, please report this as an issue */
        /* JADX INFO: renamed from: a */
        public final int m28512a(boolean z10, Context context) {
            C4945b c4945b;
            EnumC7268i enumC7268i;
            Object objM22650b;
            Integer num;
            int i10;
            int iIntValue;
            C7269i0 c7269i0M22654b;
            Boolean boolValueOf;
            int i11 = z10 ? 2 : 3;
            C4946c c4946c = C4946c.f23714a;
            EnumC4944a enumC4944a = EnumC4944a.MapDefaultState;
            EnumC7268i enumC7268i2 = EnumC7268i.AB_TEST;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("MpAbTestDataCenter", "getAbValue --> abEnum = " + enumC4944a + ", context = null");
            }
            C20221e0 c20221e0 = null;
            if (c4946c.m22654b() == null) {
                c4946c.m22653a((C7269i0) null);
            }
            JSONObject jSONObjectM22651a = c4946c.m22651a();
            int i12 = 0;
            if (jSONObjectM22651a != null) {
                C4945b[] c4945bArrM22648a = enumC4944a.m22648a();
                int length = c4945bArrM22648a.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        c4945b = null;
                        break;
                    }
                    c4945b = c4945bArrM22648a[i13];
                    if (jSONObjectM22651a.opt(c4945b.m22649a()) != null) {
                        break;
                    }
                    i13++;
                }
                if (c4945b == null) {
                    c7269i0M22654b = C4946c.f23714a.m22654b();
                    if (c7269i0M22654b != null) {
                        boolValueOf = Boolean.valueOf(c7269i0M22654b.m38145c("mp_ab_data_enum_" + enumC4944a.name()));
                    } else {
                        boolValueOf = null;
                    }
                } else {
                    C7269i0 c7269i0M22654b2 = C4946c.f23714a.m22654b();
                    boolValueOf = c7269i0M22654b2 != null ? Boolean.valueOf(c7269i0M22654b2.m38143b("mp_ab_data_enum_" + enumC4944a.name(), c4945b.m22649a())) : null;
                    if (boolValueOf == null) {
                        c7269i0M22654b = C4946c.f23714a.m22654b();
                        if (c7269i0M22654b != null) {
                            boolValueOf = Boolean.valueOf(c7269i0M22654b.m38145c("mp_ab_data_enum_" + enumC4944a.name()));
                        } else {
                            boolValueOf = null;
                        }
                    }
                }
                if (boolValueOf == null) {
                }
                enumC7268i = EnumC7268i.AB_TEST;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("MpAbTestDataCenter", "getAbValue --> result = " + c4945b);
                }
                if (c4945b != null || (objM22650b = c4945b.m22650b()) == null || !(objM22650b instanceof Integer)) {
                    objM22650b = null;
                }
                num = (Integer) objM22650b;
                if (num != null) {
                    iIntValue = num.intValue();
                    if (iIntValue != 1) {
                        i11 = 0;
                    } else if (iIntValue != 2) {
                        i11 = 3;
                    } else {
                        i11 = 2;
                    }
                    c20221e0 = C20221e0.f100007a;
                }
                if (c20221e0 == null || (i10 = C5044f.m23195c().f24119c.f24320u0) < 0) {
                    i12 = i11;
                } else if (i10 != 0) {
                    i12 = i10 != 2 ? 3 : 2;
                }
                if (i12 == 2 || m28514a(context)) {
                    return i12;
                }
                return 3;
            }
            c4945b = null;
            C7269i0 c7269i0M22654b3 = C4946c.f23714a.m22654b();
            String strM38134a = c7269i0M22654b3 != null ? c7269i0M22654b3.m38134a("mp_ab_data_enum_" + enumC4944a.name(), (String) null) : null;
            for (C4945b c4945b2 : enumC4944a.m22648a()) {
                if (C15526s.m79938b(c4945b2.m22649a(), strM38134a)) {
                    c4945b = c4945b2;
                    break;
                }
            }
            C20221e0 c20221e1 = C20221e0.f100007a;
            enumC7268i = EnumC7268i.AB_TEST;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("MpAbTestDataCenter", "getAbValue --> result = " + c4945b);
            }
            if (c4945b != null) {
                objM22650b = null;
            } else {
                objM22650b = null;
            }
            num = (Integer) objM22650b;
            if (num != null) {
                iIntValue = num.intValue();
                if (iIntValue != 1) {
                    i11 = 0;
                } else if (iIntValue != 2) {
                    i11 = 3;
                } else {
                    i11 = 2;
                }
                c20221e0 = C20221e0.f100007a;
            }
            if (c20221e0 == null) {
                i12 = i11;
            } else {
                i12 = i11;
            }
            if (i12 == 2) {
            }
            return i12;
        }

        private C5842a() {
        }

        /* JADX INFO: renamed from: a */
        public final String m28513a(EnumC5850a enumC5850a) {
            enumC5850a.getClass();
            int i10 = a.f27935a[enumC5850a.ordinal()];
            if (i10 != 1) {
                return i10 != 2 ? "1" : "3";
            }
            return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m28514a(Context context) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMultiMapStateService", "isSupportSplitMap --> isCarLifeMode = " + C4627a.m20760i().m20768c() + ", isFromCarLink = " + C6784b.m34169g0().m34175E() + ", isICar = " + C6378a.f29433a.m31110k());
            }
            boolean z10 = false;
            if (!C4627a.m20760i().m20768c() && !C6784b.m34169g0().m34175E()) {
                if (!C6378a.f29433a.m31110k()) {
                    return true;
                }
                if (context == null) {
                    context = C4665a.m20958c().m20961b();
                }
                int widthPixels = ScreenUtil.getInstance().getWidthPixels();
                int heightPixels = ScreenUtil.getInstance().getHeightPixels();
                int iMin = Math.min(widthPixels, heightPixels);
                int iMax = Math.max(widthPixels, heightPixels);
                if (iMin > 0 && iMax > 0 && iMax / iMin < 2.5f) {
                    return true;
                }
                int iM37804d = C7080b.m37804d(C4662R.dimen.nsdk_rg_guide_panel_icar_land_height) + C7080b.m37804d(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_top) + C7080b.m37804d(C4662R.dimen.nsdk_rg_guide_panel_icar_lane_container_height) + ScreenUtil.getInstance().getStatusBarHeightFullScreen(context);
                int iM37804d2 = (C7080b.m37804d(C4662R.dimen.nsdk_rg_bottom_eta_height) + C7080b.m37804d(C4662R.dimen.nsdk_rg_bottom_btn_collect_view_height)) - C7080b.m37804d(C4662R.dimen.navi_dimens_9dp);
                float f10 = enumC7268i.m38120d() ? 0.5f : 0.7f;
                z10 = ((float) (iM37804d + iM37804d2)) <= ((float) iMin) * f10;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGMultiMapStateService", "isSupportSplitMap --> screenWidth = " + iMin + ", screenHeight = " + iMax + ", marginTop = " + iM37804d + ", marginBottom = " + iM37804d2 + ", isSupportSplitMap = " + z10 + ", ratio = " + f10);
                }
            }
            return z10;
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m28496b(EnumC5850a enumC5850a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "notifyMapOneMapStateChange: " + enumC5850a);
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        this.f27929s = (RGMultiMapStateFunc) m21978c("RGMultiMapStateFunc");
        super.mo19426d();
        m28485B().m26559c().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.logic.service.mutilmap.b
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGMultiMapStateService.m28492a(this.f27942a, (C5474o.b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private final int m28498c(EnumC5850a enumC5850a) {
        int i10 = C5843b.f27936a[enumC5850a.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? 0 : 2;
        }
        return 3;
    }

    /* JADX INFO: renamed from: c */
    private final EnumC5850a m28499c(int i10) {
        if (i10 == 2) {
            return EnumC5850a.SPLIT;
        }
        if (i10 != 3) {
            return EnumC5850a.D2;
        }
        return EnumC5850a.D3;
    }

    @Override // com.baidu.navisdk.pronavi.logic.service.mutilmap.InterfaceC5848a
    /* JADX INFO: renamed from: c */
    public void mo28511c() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onSizeChanged: ");
        }
        RGMultiMapStateFunc<C> rGMultiMapStateFunc = this.f27929s;
        if (rGMultiMapStateFunc != null) {
            rGMultiMapStateFunc.m28126t();
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.service.mutilmap.InterfaceC5848a
    /* JADX INFO: renamed from: a */
    public boolean mo28509a(EnumC5850a enumC5850a) {
        enumC5850a.getClass();
        return m28510a(enumC5850a, true);
    }

    /* JADX INFO: renamed from: a */
    public boolean m28510a(EnumC5850a enumC5850a, boolean z10) {
        enumC5850a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onUserUpdateCurrentState: " + this.f27934x + " -> " + enumC5850a + ", " + f27926y.m28514a(m21129l().mo20781e()) + ", " + z10);
        }
        if (enumC5850a == EnumC5850a.SPLIT && !f27926y.m28514a(m21129l().mo20781e())) {
            enumC5850a = EnumC5850a.D3;
        }
        this.f27934x = enumC5850a;
        BNCommSettingManager.getInstance().updateUserSetMultiMapState(m28498c(enumC5850a));
        BNRouteGuider.getInstance().setHdLaneMapScreenMode(m28498c(enumC5850a));
        boolean z11 = false;
        if (m28485B().m26564h() && z10) {
            C5474o.m26552a(m28485B(), enumC5850a, false, 2, null);
            z11 = true;
        }
        if (enumC5850a == EnumC5850a.D2 || enumC5850a == EnumC5850a.INVALID) {
            return true;
        }
        return z11;
    }

    @Override // com.baidu.navisdk.pronavi.logic.service.mutilmap.InterfaceC5848a
    /* JADX INFO: renamed from: a */
    public void mo28507a(int i10, C5779b c5779b, boolean z10) {
        EnumC5850a enumC5850aM26572c;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateCurrentOrientation: " + this.f27927q + " -> " + i10 + ", " + z10);
        }
        this.f27927q = i10;
        RGMultiMapStateFunc<C> rGMultiMapStateFunc = this.f27929s;
        if (rGMultiMapStateFunc != null) {
            RGMultiMapStateFunc.m28101a(rGMultiMapStateFunc, i10, c5779b, null, z10, 4, null);
        }
        if (m28485B().m26557a(EnumC5851b.LANE)) {
            C5474o.b value = m28485B().m26559c().getValue();
            if (value == null || (enumC5850aM26572c = value.m26572c()) == null) {
                enumC5850aM26572c = EnumC5850a.INVALID;
            }
            EnumC5850a enumC5850a = enumC5850aM26572c;
            if (enumC5850a == EnumC5850a.SPLIT || enumC5850a == EnumC5850a.D3) {
                m28493a(this, enumC5850a, new Bundle(m28484A()), false, 4, null);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.service.mutilmap.InterfaceC5848a
    /* JADX INFO: renamed from: a */
    public void mo28508a(boolean z10) {
        RGMultiMapStateFunc<C> rGMultiMapStateFunc = this.f27929s;
        if (rGMultiMapStateFunc != null) {
            RGMultiMapStateFunc.m28102a(rGMultiMapStateFunc, z10, null, 2, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0067  */
    /* JADX WARN: Code duplicated, block: B:15:0x007e  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:12:0x0067, please report this as an issue */
    @Override // com.baidu.navisdk.pronavi.logic.service.mutilmap.InterfaceC5848a
    /* JADX INFO: renamed from: a */
    public void mo28506a(int i10, C5474o.b bVar, C5779b c5779b, C5778a c5778a) {
        C5782e c5782e;
        C5782e c5782e2;
        EnumC7268i enumC7268i;
        RGMultiMapStateFunc<C> rGMultiMapStateFunc;
        bVar.getClass();
        int i11 = C5843b.f27936a[bVar.m26572c().ordinal()];
        if (i11 == 1) {
            c5782e = new C5782e(EnumC5770b.D3, new C5781d(EnumC5769a.LANE, new Bundle(m28484A())), i10, c5778a, c5779b);
        } else {
            if (i11 != 2) {
                c5782e2 = new C5782e(EnumC5770b.D2, new C5781d(EnumC5769a.LANE, null, 2, null), i10, c5778a, c5779b);
            } else {
                c5782e = new C5782e(EnumC5770b.SPLIT, new C5781d(EnumC5769a.LANE, new Bundle(m28484A())), i10, c5778a, c5779b);
            }
            enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "switchState: " + c5782e2);
            }
            rGMultiMapStateFunc = this.f27929s;
            if (rGMultiMapStateFunc != null) {
                rGMultiMapStateFunc.m28123a(c5782e2);
            }
        }
        c5782e2 = c5782e;
        enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "switchState: " + c5782e2);
        }
        rGMultiMapStateFunc = this.f27929s;
        if (rGMultiMapStateFunc != null) {
            rGMultiMapStateFunc.m28123a(c5782e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28492a(RGMultiMapStateService rGMultiMapStateService, C5474o.b bVar) {
        rGMultiMapStateService.getClass();
        bVar.getClass();
        rGMultiMapStateService.m28491a(bVar);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28493a(RGMultiMapStateService rGMultiMapStateService, EnumC5850a enumC5850a, Bundle bundle, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        rGMultiMapStateService.m28494a(enumC5850a, bundle, z10);
    }

    /* JADX INFO: renamed from: a */
    private final void m28494a(EnumC5850a enumC5850a, Bundle bundle, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "notifyMapLaneDataUpdate: " + enumC5850a + ", isPreload:" + z10 + ", " + bundle);
        }
        if (z10) {
            bundle.putInt("screenState", 1);
            RGMultiMapStateFunc<C> rGMultiMapStateFunc = this.f27929s;
            if (rGMultiMapStateFunc != null) {
                rGMultiMapStateFunc.m28120a(this.f27927q, bundle);
                return;
            }
            return;
        }
        bundle.putInt("screenState", m28498c(enumC5850a));
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "notifyMapLaneDataUpdate: " + bundle);
        }
        RGMultiMapStateFunc<C> rGMultiMapStateFunc2 = this.f27929s;
        if (rGMultiMapStateFunc2 != null) {
            rGMultiMapStateFunc2.m28122a(EnumC5769a.LANE, this.f27927q, bundle);
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f != 1) {
            switch (iM19143f) {
                case 524289:
                    String strM19140d = c4323a.m19140d("paramA");
                    strM19140d.getClass();
                    m28497b(strM19140d, c4323a.m19130a("paramB", true));
                    return null;
                case 524290:
                    String strM19140d2 = c4323a.m19140d("paramA");
                    strM19140d2.getClass();
                    m28500c(strM19140d2, c4323a.m19130a("paramB", true));
                    return null;
                case 524291:
                    String strM19140d3 = c4323a.m19140d("paramA");
                    strM19140d3.getClass();
                    m28495a(strM19140d3, c4323a.m19130a("paramB", true));
                    return null;
                case 524292:
                    RGMultiMapStateFunc<C> rGMultiMapStateFunc = this.f27929s;
                    if (rGMultiMapStateFunc != null) {
                        rGMultiMapStateFunc.m28125d(c4323a.m19130a("paramA", true));
                    }
                    return null;
                default:
                    return super.mo19154a(c4323a);
            }
        }
        return C4330h.m19157a().m19164b("resultA", Boolean.valueOf(m28510a(EnumC5850a.values()[c4323a.m19135c("paramA")], c4323a.m19130a("paramB", true))));
    }

    /* JADX INFO: renamed from: a */
    private final void m28495a(String str, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "restoreUserSettingMapIfNeed: " + str + ", " + m28486C() + ", " + this.f27934x);
        }
        if (m28486C().isEmpty()) {
            return;
        }
        m28486C().remove(str);
        if (m28486C().isEmpty()) {
            if (m28485B().m26564h()) {
                m28485B().m26554a(this.f27934x, z10);
            } else {
                m28485B().m26554a(EnumC5850a.INVALID, z10);
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m28505z().m27484a();
    }
}
