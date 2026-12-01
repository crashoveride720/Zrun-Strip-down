package com.baidu.p055ar;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.digital.IDigital;
import com.baidu.p055ar.filter.FilterNode;
import com.baidu.p055ar.filter.FilterParam;
import com.baidu.p055ar.libloader.ILibLoader;
import com.baidu.p055ar.lua.LuaMsgListener;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.baidu.ar.c */
/* JADX INFO: loaded from: classes.dex */
class C3006c {

    /* JADX INFO: renamed from: B */
    private Looper f14375B;

    /* JADX INFO: renamed from: C */
    private a f14376C;

    /* JADX INFO: renamed from: D */
    private DefaultParams f14377D;

    /* JADX INFO: renamed from: E */
    private C3151gc f14378E;

    /* JADX INFO: renamed from: F */
    private C3140fs f14379F;

    /* JADX INFO: renamed from: G */
    private C2980bb f14380G;

    /* JADX INFO: renamed from: H */
    private C3063dh f14381H;

    /* JADX INFO: renamed from: I */
    private InterfaceC3125fe f14382I;

    /* JADX INFO: renamed from: M */
    private ARProxyManager f14386M;

    /* JADX INFO: renamed from: N */
    private List<Integer> f14387N;

    /* JADX INFO: renamed from: O */
    private InterfaceC3141ft f14388O;

    /* JADX INFO: renamed from: P */
    private List<String> f14389P;

    /* JADX INFO: renamed from: Q */
    private LuaMsgListener f14390Q;

    /* JADX INFO: renamed from: R */
    private List<String> f14391R;

    /* JADX INFO: renamed from: S */
    private LuaMsgListener f14392S;

    /* JADX INFO: renamed from: U */
    private final List<String> f14394U;

    /* JADX INFO: renamed from: V */
    private List<String> f14395V;

    /* JADX INFO: renamed from: W */
    private C3427p f14396W;

    /* JADX INFO: renamed from: aa */
    private boolean f14397aa;

    /* JADX INFO: renamed from: ab */
    private C3101ej f14398ab;

    /* JADX INFO: renamed from: ac */
    private AbstractC3049d.a f14399ac;

    /* JADX INFO: renamed from: ad */
    private InterfaceC2985bf f14400ad;
    private Context mContext;

    /* JADX INFO: renamed from: J */
    private ConcurrentHashMap<String, String> f14383J = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: K */
    private ConcurrentHashMap<String, String> f14384K = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: L */
    private ConcurrentHashMap<String, AbstractC3049d> f14385L = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: T */
    private List<String> f14393T = new ArrayList();

    /* JADX INFO: renamed from: com.baidu.ar.c$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 1001:
                        c cVar = (c) message.obj;
                        C3006c.this.m13246a(cVar.mClassName, cVar.f14414ah, cVar.f14415ai, cVar.f14413ag, cVar.f14416aj, cVar.f14417ak);
                        break;
                    case 1002:
                        b bVar = (b) message.obj;
                        C3006c.this.m13245a(bVar.mClassName, bVar.f14411ag);
                        break;
                    case 1003:
                        d dVar = (d) message.obj;
                        C3006c.this.m13244a(dVar.mClassName, dVar.f14419aj, dVar.f14420ak);
                        break;
                }
            } catch (Exception e10) {
                C3264kf.m14458b("AbilityManager", "handleMessage Exception: " + e10.getMessage());
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.c$b */
    public class b {

        /* JADX INFO: renamed from: ag */
        HashMap<String, Object> f14411ag;
        String mClassName;

        public b(String str, HashMap<String, Object> map) {
            this.mClassName = str;
            this.f14411ag = map;
        }
    }

    public C3006c(Context context, Looper looper, DefaultParams defaultParams, C3427p c3427p, C3101ej c3101ej) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f14394U = copyOnWriteArrayList;
        this.f14395V = new ArrayList();
        this.f14397aa = true;
        this.mContext = context;
        this.f14375B = looper;
        this.f14376C = new a(looper);
        this.f14377D = defaultParams;
        setMdlModelPath(defaultParams.getMdlAlgoModelPath());
        this.f14386M = new ARProxyManager();
        this.f14396W = c3427p;
        this.f14398ab = c3101ej;
        m13269m();
        copyOnWriteArrayList.add("ability_common_filter");
        m13270n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m13251b(HashMap<String, Object> map) {
        String str = (String) map.get("event_name");
        C3264kf.m14459c("AbilityManager", "operateAbilityByEvent eventName = " + str);
        if (!"ability_operation".equals(str)) {
            String str2 = C3315m.f15683ey.get(str);
            if (!TextUtils.isEmpty(str2)) {
                startAbility(str2, map);
                return;
            }
            String str3 = C3315m.f15684ez.get(str);
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            stopAbility(str3);
            return;
        }
        String str4 = (String) map.get("ability_name");
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        String str5 = (String) map.get("ability_action");
        if (NavigationLuaField.NAVI_LUA_NPC_OPEN.equals(str5)) {
            startAbility(str4, map);
            return;
        }
        if (NavigationLuaField.NAVI_LUA_NPC_CLOSE.equals(str5)) {
            stopAbility(str4);
        } else if ("adjust".equals(str5)) {
            adjustAbility(str4, map);
        } else if ("query".equals(str5)) {
            m13268l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m13254c(HashMap<String, Object> map) {
        C3101ej c3101ej;
        FilterNode filterNode;
        if ("ability_operation".equals((String) map.get("event_name"))) {
            String str = (String) map.get("ability_name");
            if (TextUtils.isEmpty(str) || !C3315m.f15682ex.contains(str)) {
                return;
            }
            C3264kf.m14459c("AbilityManager", "operateFilterState abilityName = " + str);
            String str2 = (String) map.get("ability_action");
            if (NavigationLuaField.NAVI_LUA_NPC_OPEN.equals(str2) && NavigationLuaField.NAVI_LUA_NPC_CLOSE.equals(str2)) {
                boolean zEquals = NavigationLuaField.NAVI_LUA_NPC_OPEN.equals(str2);
                if (this.f14398ab != null) {
                    if ("ability_makeup_filter".equals(str)) {
                        c3101ej = this.f14398ab;
                        filterNode = FilterNode.makeupFilter;
                    } else if ("ability_face_filter".equals(str)) {
                        c3101ej = this.f14398ab;
                        filterNode = FilterNode.faceFilter;
                    } else {
                        if (!"ability_beauty_filter".equals(str)) {
                            if ("ability_lut_filter".equals(str)) {
                                c3101ej = this.f14398ab;
                                filterNode = FilterNode.lutFilter;
                            }
                            this.f14398ab.m13656dD();
                        }
                        c3101ej = this.f14398ab;
                        filterNode = FilterNode.skinFilter;
                    }
                    c3101ej.m13650a(filterNode, zEquals);
                    this.f14398ab.m13656dD();
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m13265j() {
        DefaultParams defaultParams = this.f14377D;
        if (defaultParams != null && defaultParams.isDigitalArEnable()) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("socket_enable", Integer.valueOf(this.f14377D.isDigitalSocketEnable() ? 1 : 0));
            map.put("socket_url", this.f14377D.getDigitalSocketUrl());
            map.put(HttpConstants.HTTP_APP_ID, this.f14377D.getDigitalUnitAppId());
            map.put("app_key", this.f14377D.getDigitalUnitAppKey());
            startAbility("ability_digital", map);
            IDigital digitalAR = getARProxyManager().getDigitalAR();
            if (digitalAR != null) {
                digitalAR.initDigital(map);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m13267k() {
        if (this.f14379F == null) {
            return;
        }
        this.f14387N = Arrays.asList(301, 303);
        InterfaceC3141ft interfaceC3141ft = new InterfaceC3141ft() { // from class: com.baidu.ar.c.3
            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: a */
            public void mo13283a(int i10, int i11, HashMap<String, Object> map) {
                C3006c.this.m13238a(i10, map);
            }

            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: q */
            public List<Integer> mo13284q() {
                return C3006c.this.f14387N;
            }
        };
        this.f14388O = interfaceC3141ft;
        this.f14379F.m13746c(interfaceC3141ft);
        this.f14389P = Arrays.asList("id");
        this.f14390Q = new LuaMsgListener() { // from class: com.baidu.ar.c.4
            @Override // com.baidu.p055ar.lua.LuaMsgListener
            public List<String> getMsgKeyListened() {
                return C3006c.this.f14389P;
            }

            @Override // com.baidu.p055ar.lua.LuaMsgListener
            public void onLuaMessage(HashMap<String, Object> map) {
                C3006c.this.m13247a(map);
            }
        };
        this.f14379F.m13748ei().addLuaMsgListener(this.f14390Q);
        this.f14391R = Arrays.asList("event_name");
        this.f14392S = new LuaMsgListener() { // from class: com.baidu.ar.c.5
            @Override // com.baidu.p055ar.lua.LuaMsgListener
            public List<String> getMsgKeyListened() {
                return C3006c.this.f14391R;
            }

            @Override // com.baidu.p055ar.lua.LuaMsgListener
            public void onLuaMessage(HashMap<String, Object> map) {
                C3006c.this.m13251b(map);
                C3006c.this.m13254c(map);
            }
        };
        this.f14379F.m13748ei().addLuaMsgListener(this.f14392S);
    }

    /* JADX INFO: renamed from: l */
    private void m13268l() {
        if (this.f14379F != null) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("ability_name", this.f14394U);
            this.f14379F.m13745b(1902, map);
        }
    }

    /* JADX INFO: renamed from: m */
    private void m13269m() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ClassLoader classLoader = getClass().getClassLoader();
        for (Map.Entry<String, String> entry : C3315m.f15681ew.entrySet()) {
            if (C3276kr.m14519a(entry.getValue(), classLoader)) {
                this.f14383J.put(entry.getKey(), entry.getValue());
            }
        }
        this.f14384K.putAll(C3315m.f15680eB);
        C3264kf.m14466u("AbilityManager", "initSupportedARClasses mSupportedARClasses = " + this.f14383J.values());
        C3264kf.m14459c("AbilityManager", "initSupportedARClasses time cost = " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* JADX INFO: renamed from: n */
    private void m13270n() {
        this.f14399ac = new AbstractC3049d.a() { // from class: com.baidu.ar.c.6
            @Override // com.baidu.p055ar.AbstractC3049d.a
            /* JADX INFO: renamed from: a */
            public boolean mo13285a(String str, InterfaceC3061df interfaceC3061df) {
                if (C3006c.this.f14384K == null || !C3006c.this.f14384K.containsKey(str)) {
                    return false;
                }
                String str2 = (String) C3006c.this.f14384K.get(str);
                if (TextUtils.isEmpty(str2) || C3006c.this.f14376C == null) {
                    return false;
                }
                C3006c.this.f14376C.sendMessage(C3006c.this.f14376C.obtainMessage(1003, C3006c.this.new d(str2, str, interfaceC3061df)));
                return true;
            }
        };
    }

    /* JADX INFO: renamed from: o */
    private void m13271o() {
        InterfaceC2985bf interfaceC2985bf = new InterfaceC2985bf() { // from class: com.baidu.ar.c.7
            @Override // com.baidu.p055ar.InterfaceC2985bf
            /* JADX INFO: renamed from: b */
            public void mo13156b(boolean z10) {
                Iterator it = C3006c.this.f14385L.values().iterator();
                while (it.hasNext()) {
                    ((AbstractC3049d) it.next()).m13397b(z10);
                }
            }
        };
        this.f14400ad = interfaceC2985bf;
        this.f14380G.setCameraSwitchListener(interfaceC2985bf);
    }

    /* JADX INFO: renamed from: p */
    private List<String> m13272p() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f14393T.iterator();
        while (it.hasNext()) {
            String str = this.f14383J.get(it.next());
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m13273a(ARType aRType) {
        ARType aRType2 = ARType.FACE;
        if (aRType == aRType2) {
            if (C3285l.m14568s("ability_face_model")) {
                if (this.f14377D.isUseFaceFilter()) {
                    m13261h("ability_face_model");
                }
            }
        }
        m13280i();
        this.f14398ab.m13654c(FilterParam.SkinFilter.whiten.getFilterNode().getNodeName(), aRType == aRType2 || this.f14377D.isUseBeautyFilter());
        String str = C3315m.f15679eA.get(aRType);
        if (!TextUtils.isEmpty(str)) {
            String str2 = this.f14383J.get(str);
            if (!TextUtils.isEmpty(str2) && this.f14385L.get(str2) != null) {
                this.f14385L.get(str2).m13400k(str);
            }
            if (!this.f14394U.contains(str) && aRType != ARType.IMU && !TextUtils.isEmpty(str2) && this.f14376C != null) {
                this.f14394U.add(str);
                c cVar = new c(str2, str, false, (HashMap<String, Object>) null);
                a aVar = this.f14376C;
                aVar.sendMessage(aVar.obtainMessage(1001, cVar));
            }
        }
    }

    public boolean adjustAbility(String str, HashMap<String, Object> map) {
        if (!this.f14394U.contains(str)) {
            C3264kf.m14458b("AbilityManager", "adjustAbility abilityType = " + str + " not start!!!");
            return false;
        }
        if (this.f14376C == null) {
            return false;
        }
        b bVar = new b(this.f14383J.get(str), map);
        a aVar = this.f14376C;
        aVar.sendMessage(aVar.obtainMessage(1002, bVar));
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void m13278g() {
        if (this.f14377D == null) {
            return;
        }
        this.f14393T.clear();
        this.f14394U.clear();
        this.f14394U.add("ability_common_filter");
        List<String> list = this.f14395V;
        if (list != null && list.size() > 0) {
            this.f14394U.addAll(this.f14395V);
        }
        if (this.f14377D.isUseFaceFilter() && C3285l.m14569t("ability_face_filter")) {
            this.f14393T.add("ability_face_filter");
            C3101ej c3101ej = this.f14398ab;
            if (c3101ej != null) {
                c3101ej.m13654c(FilterParam.SkinFilter.whiten.getFilterNode().getNodeName(), true);
                this.f14398ab.m13650a(FilterNode.faceFilter, true);
            }
            if (this.f14397aa) {
                this.f14397aa = false;
                StatisticApi.onEventDebounce(StatisticConstants.EVENT_FILTER_ADJUST, 200L, "");
                StatisticApi.onEventDebounce(StatisticConstants.EVENT_BEAUTIFY_ADJUST, 200L, "");
            }
        }
        if (this.f14377D.isUseMakeupFilter()) {
            if (C3285l.m14569t("ability_makeup_filter")) {
                this.f14393T.add("ability_makeup_filter");
            }
            C3101ej c3101ej2 = this.f14398ab;
            if (c3101ej2 != null) {
                c3101ej2.m13650a(FilterNode.makeupFilter, true);
            }
        }
        ArrayList arrayList = new ArrayList();
        if (this.f14393T.contains("ability_face_filter")) {
            arrayList.add("ability_face_filter");
        }
        if (this.f14393T.contains("ability_makeup_filter")) {
            arrayList.add("ability_makeup_filter");
        }
        if (arrayList.size() > 0) {
            m13248a(arrayList);
        }
        DefaultParams defaultParams = this.f14377D;
        if (defaultParams != null) {
            String renderPipeline = defaultParams.getRenderPipeline();
            if (TextUtils.isEmpty(renderPipeline) || !renderPipeline.contains(FilterNode.highlightFilter.getNodeName())) {
                return;
            }
            this.f14376C.postDelayed(new Runnable() { // from class: com.baidu.ar.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C3006c.this.f14398ab != null) {
                        C3006c.this.f14398ab.m13657dE();
                    }
                }
            }, 100L);
        }
    }

    public ARProxyManager getARProxyManager() {
        return this.f14386M;
    }

    public List<String> getActiveAbilities() {
        return this.f14394U;
    }

    public List<String> getSupportedAbilities() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, String>> it = this.f14383J.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public void m13279h() {
        ARProxyManager aRProxyManager = this.f14386M;
        if (aRProxyManager != null) {
            aRProxyManager.m12746f();
        }
        ArrayList<String> arrayList = new ArrayList();
        List<String> listM13272p = m13272p();
        for (String str : this.f14394U) {
            String str2 = !TextUtils.isEmpty(str) ? this.f14383J.get(str) : null;
            if (!TextUtils.isEmpty(str2) && !listM13272p.contains(str2) && !arrayList.contains(str2)) {
                arrayList.add(str2);
            }
        }
        m13278g();
        if (this.f14376C != null) {
            for (String str3 : arrayList) {
                if (!m13266j(str3)) {
                    a aVar = this.f14376C;
                    aVar.sendMessage(aVar.obtainMessage(1003, new d(str3)));
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m13280i() {
        C3101ej c3101ej = this.f14398ab;
        if (c3101ej != null) {
            c3101ej.m13650a(FilterNode.faceFilter, false);
            this.f14398ab.m13650a(FilterNode.makeupFilter, false);
        }
        ARProxyManager aRProxyManager = this.f14386M;
        if (aRProxyManager != null) {
            aRProxyManager.m12746f();
        }
        Iterator<String> it = this.f14394U.iterator();
        while (it.hasNext()) {
            m13263i(it.next());
        }
        this.f14394U.clear();
        this.f14394U.add("ability_common_filter");
        List<String> list = this.f14395V;
        if (list != null && list.size() > 0) {
            this.f14394U.addAll(this.f14395V);
        }
        if (this.f14376C != null) {
            for (Map.Entry<String, AbstractC3049d> entry : this.f14385L.entrySet()) {
                if (!m13266j(entry.getKey())) {
                    a aVar = this.f14376C;
                    aVar.sendMessage(aVar.obtainMessage(1003, new d(entry.getKey())));
                }
            }
        }
    }

    public boolean isAbilityActive(String str) {
        return this.f14394U.contains(str);
    }

    public boolean isAbilitySupported(String str) {
        return this.f14383J.get(str) != null;
    }

    public void onCaseCreate(String str) {
        m13265j();
        if (this.f14385L.isEmpty()) {
            return;
        }
        for (AbstractC3049d abstractC3049d : this.f14385L.values()) {
            C3264kf.m14459c("AbilityManager", "onCaseCreate casePath = " + str);
            abstractC3049d.onCaseCreate(str);
        }
    }

    public void onCaseDestroy() {
        if (this.f14385L.isEmpty()) {
            return;
        }
        Iterator<AbstractC3049d> it = this.f14385L.values().iterator();
        while (it.hasNext()) {
            it.next().onCaseDestroy();
        }
    }

    public void pause() {
        if (this.f14385L.isEmpty()) {
            return;
        }
        Iterator<AbstractC3049d> it = this.f14385L.values().iterator();
        while (it.hasNext()) {
            it.next().pause();
        }
    }

    public void release() {
        ARProxyManager aRProxyManager = this.f14386M;
        if (aRProxyManager != null) {
            aRProxyManager.release();
            this.f14386M = null;
        }
        Iterator<AbstractC3049d> it = this.f14385L.values().iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.f14385L.clear();
        this.f14383J.clear();
        C3140fs c3140fs = this.f14379F;
        if (c3140fs != null && c3140fs.m13748ei() != null) {
            this.f14379F.m13747d(this.f14388O);
            this.f14379F.m13748ei().removeLuaMsgListener(this.f14390Q);
            this.f14379F.m13748ei().removeLuaMsgListener(this.f14392S);
            this.f14379F = null;
            this.f14388O = null;
            this.f14390Q = null;
            this.f14392S = null;
        }
        this.f14387N = null;
        this.f14389P = null;
        this.f14391R = null;
        InterfaceC3125fe interfaceC3125fe = this.f14382I;
        if (interfaceC3125fe != null) {
            interfaceC3125fe.destroy();
            this.f14382I = null;
        }
        C3063dh c3063dh = this.f14381H;
        if (c3063dh != null) {
            c3063dh.release();
            this.f14381H = null;
        }
        List<String> list = this.f14395V;
        if (list != null) {
            list.clear();
            this.f14395V = null;
        }
        this.mContext = null;
        this.f14375B = null;
        this.f14377D = null;
        this.f14378E = null;
        this.f14398ab = null;
        this.f14380G = null;
        if (this.f14396W != null) {
            this.f14396W = null;
        }
    }

    public void resume() {
        if (this.f14385L.isEmpty()) {
            return;
        }
        Iterator<AbstractC3049d> it = this.f14385L.values().iterator();
        while (it.hasNext()) {
            it.next().resume();
        }
    }

    public void setMdlModelPath(String str) {
        if (this.f14378E == null) {
            this.f14378E = new C3151gc();
        }
        this.f14378E.m13825a(str, this.mContext);
    }

    public boolean startAbility(String str, HashMap<String, Object> map) {
        return m13275a(str, map, false);
    }

    public boolean stopAbility(String str) {
        return m13277a(str, false);
    }

    /* JADX INFO: renamed from: com.baidu.ar.c$d */
    public class d {

        /* JADX INFO: renamed from: aj */
        String f14419aj;

        /* JADX INFO: renamed from: ak */
        InterfaceC3061df f14420ak;
        String mClassName;

        public d(String str, String str2, InterfaceC3061df interfaceC3061df) {
            this.mClassName = str;
            this.f14419aj = str2;
            this.f14420ak = interfaceC3061df;
        }

        public d(String str) {
            this.mClassName = str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.c$c */
    public class c {

        /* JADX INFO: renamed from: ag */
        HashMap<String, Object> f14413ag;

        /* JADX INFO: renamed from: ah */
        List<String> f14414ah;

        /* JADX INFO: renamed from: ai */
        boolean f14415ai;

        /* JADX INFO: renamed from: aj */
        String f14416aj;

        /* JADX INFO: renamed from: ak */
        InterfaceC3061df f14417ak;
        String mClassName;

        public c(String str, String str2, boolean z10, HashMap<String, Object> map) {
            this.mClassName = str;
            ArrayList arrayList = new ArrayList();
            this.f14414ah = arrayList;
            arrayList.add(str2);
            this.f14415ai = z10;
            this.f14413ag = map;
        }

        public c(String str, List<String> list, boolean z10, HashMap<String, Object> map) {
            this.mClassName = str;
            this.f14414ah = list;
            this.f14415ai = z10;
            this.f14413ag = map;
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m13266j(String str) {
        List<String> list;
        if (TextUtils.isEmpty(str) || (list = this.f14395V) == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.equals(this.f14383J.get(it.next()))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private void m13261h(String str) {
        if (this.f14394U.contains(str)) {
            C3264kf.m14459c("AbilityManager", "enableAbility() abilityName " + str + " has enabled!!!");
            return;
        }
        this.f14394U.add(str);
        if ((str.equals("ability_makeup_filter") || str.equals("ability_face_filter")) && this.f14377D.isUseMakeupFilter()) {
            this.f14394U.add("ability_makeup_filter");
        }
    }

    /* JADX INFO: renamed from: i */
    private void m13263i(String str) {
        ConcurrentHashMap<String, AbstractC3049d> concurrentHashMap;
        AbstractC3049d abstractC3049d;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ConcurrentHashMap<String, String> concurrentHashMap2 = this.f14383J;
        if (concurrentHashMap2 != null) {
            String str2 = concurrentHashMap2.get(str);
            if (!TextUtils.isEmpty(str2) && (concurrentHashMap = this.f14385L) != null && (abstractC3049d = concurrentHashMap.get(str2)) != null) {
                abstractC3049d.m13401l(str);
            }
        }
        if (this.f14394U.contains(str)) {
            if (str.equals("ability_makeup_filter") || str.equals("ability_face_filter")) {
                this.f14394U.remove("ability_makeup_filter");
            }
            this.f14394U.remove(str);
            return;
        }
        C3264kf.m14459c("AbilityManager", "disableAbility() abilityName " + str + " has disabled!!!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13238a(int i10, HashMap<String, Object> map) {
        if (i10 == 301) {
            if (this.f14385L == null || !this.f14394U.contains("ability_image_track")) {
                startAbility("ability_imu", map);
                return;
            }
            return;
        }
        if (i10 != 303) {
            return;
        }
        if (this.f14385L == null || !this.f14394U.contains("ability_image_track")) {
            stopAbility("ability_imu");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m13274a(C3140fs c3140fs, C2980bb c2980bb) {
        this.f14379F = c3140fs;
        this.f14380G = c2980bb;
        c2980bb.setEnabledAbilities(this.f14394U);
        m13271o();
        this.f14381H = new C3063dh(c2980bb, this.f14375B);
        InterfaceC3125fe interfaceC3125feM13074c = C2967b.m13074c();
        this.f14382I = interfaceC3125feM13074c;
        if (interfaceC3125feM13074c != null) {
            try {
                interfaceC3125feM13074c.setContext(this.mContext);
            } catch (Exception e10) {
                C3264kf.m14458b("AbilityManager", "setup exception: " + e10.getMessage());
                e10.printStackTrace();
                return;
            }
        }
        m13267k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13244a(String str, String str2, InterfaceC3061df interfaceC3061df) {
        if (TextUtils.isEmpty(str)) {
            C3264kf.m14458b("AbilityManager", "destroyAbility error!!! arClassName is empty!!!");
            return;
        }
        AbstractC3049d abstractC3049d = this.f14385L.get(str);
        if (abstractC3049d == null) {
            C3264kf.m14458b("AbilityManager", "destroyAbility error!!! As arClassName = " + str + " not active!!!");
            return;
        }
        if (TextUtils.isEmpty(str2) || interfaceC3061df == null) {
            abstractC3049d.m13402r();
        } else {
            abstractC3049d.m13398c(str2, interfaceC3061df);
        }
        if (abstractC3049d.m13403s()) {
            ARProxyManager aRProxyManager = this.f14386M;
            if (aRProxyManager != null && aRProxyManager.m12745d(str)) {
                this.f14386M.m12747f(str);
            }
            this.f14385L.remove(str);
            abstractC3049d.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13245a(String str, HashMap<String, Object> map) {
        AbstractC3049d abstractC3049d = this.f14385L.get(str);
        if (abstractC3049d != null) {
            abstractC3049d.adjust(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13246a(String str, List<String> list, boolean z10, HashMap<String, Object> map, String str2, InterfaceC3061df interfaceC3061df) {
        String str3;
        if (C3285l.m14567r(str)) {
            AbstractC3049d abstractC3049dM13258g = this.f14385L.get(str);
            if (abstractC3049dM13258g != null) {
                C3264kf.m14459c("AbilityManager", "createARAbility arClassName = " + str + " ARAbility exist!!!");
                if (list != null) {
                    if (z10) {
                        abstractC3049dM13258g.m13402r();
                    }
                    abstractC3049dM13258g.m13396b(list);
                }
                abstractC3049dM13258g.adjust(map);
            } else {
                abstractC3049dM13258g = m13258g(str);
                if (abstractC3049dM13258g == null) {
                    str3 = "createARAbility createARAbility error!!!";
                } else {
                    if (list != null) {
                        abstractC3049dM13258g.m13396b(list);
                    }
                    if (!TextUtils.isEmpty(this.f14377D.getFaceAlgoModelPath())) {
                        abstractC3049dM13258g.setFaceModelPath(this.f14377D.getFaceAlgoModelPath());
                    }
                    abstractC3049dM13258g.setMdlConfigParams(this.f14378E);
                    abstractC3049dM13258g.setup(map);
                }
            }
            if (TextUtils.isEmpty(str2) || interfaceC3061df == null) {
                return;
            }
            abstractC3049dM13258g.m13395b(str2, interfaceC3061df);
            return;
        }
        str3 = "checkARTypeAuth error!!!";
        C3264kf.m14458b("AbilityManager", str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public void m13247a(HashMap<String, Object> map) {
        boolean z10;
        String str;
        int iM13014a = C2956as.m13014a(map.get("id"), -1);
        boolean z11 = C2956as.m13014a(map.get(NavigationLuaField.NAVI_LUA_NPC_OPEN), -1) == 1;
        C3264kf.m14459c("AbilityManager", "operateAbilityById id = " + iM13014a + " && open = " + z11);
        if (iM13014a != 5001) {
            if (iM13014a == 5011) {
                str = "ability_image_segmentation";
            } else if (iM13014a == 3005) {
                str = "ability_logo_recognition";
                z10 = true;
            } else {
                z10 = iM13014a != 3006 ? z11 : false;
                str = null;
            }
            if (str != null) {
                if (z10) {
                    startAbility(str, map);
                } else {
                    stopAbility(str);
                }
            }
        }
        str = "ability_gesture";
        z10 = z11;
        if (str != null) {
            if (z10) {
                startAbility(str, map);
            } else {
                stopAbility(str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13248a(final List<String> list) {
        C3135fn.prepareCaseRes(ARType.FACE, null, null, new ILibLoader.InterfaceC3295a() { // from class: com.baidu.ar.c.2
            @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3295a
            /* JADX INFO: renamed from: a */
            public void mo13281a(ARType aRType, String str, String str2) {
                C3006c.this.f14394U.addAll(C3006c.this.f14393T);
                String str3 = (String) C3006c.this.f14383J.get("ability_face_filter");
                if (TextUtils.isEmpty(str3) || C3006c.this.f14376C == null) {
                    return;
                }
                Object obj = C3006c.this.f14385L.get(str3);
                C3006c c3006c = C3006c.this;
                if (obj == null) {
                    C3006c.this.f14376C.sendMessage(C3006c.this.f14376C.obtainMessage(1001, c3006c.new c(str3, (List<String>) list, true, (HashMap<String, Object>) null)));
                } else {
                    ((AbstractC3049d) c3006c.f14385L.get(str3)).m13402r();
                    ((AbstractC3049d) C3006c.this.f14385L.get(str3)).m13396b(list);
                }
            }

            @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3295a
            /* JADX INFO: renamed from: a */
            public void mo13282a(DuMixErrorType duMixErrorType, String str) {
                C3264kf.m14458b("AbilityManager", "startDefaultFaceAbility error!!! errorType = " + duMixErrorType.toString() + " && error message = " + str);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public boolean m13275a(String str, HashMap<String, Object> map, boolean z10) {
        StringBuilder sb2;
        String str2;
        if (C3285l.m14568s(str)) {
            if (z10 && !this.f14395V.contains(str)) {
                this.f14395V.add(str);
            }
            if (!this.f14394U.contains(str)) {
                String str3 = this.f14383J.get(str);
                if (!TextUtils.isEmpty(str3)) {
                    m13261h(str);
                    if (this.f14376C != null) {
                        c cVar = new c(str3, str, false, map);
                        a aVar = this.f14376C;
                        aVar.sendMessage(aVar.obtainMessage(1001, cVar));
                        return true;
                    }
                }
                return false;
            }
            sb2 = new StringBuilder("startAbility abilityType = ");
            sb2.append(str);
            str2 = " is exist!!!";
        } else {
            sb2 = new StringBuilder("startAbility abilityType = ");
            sb2.append(str);
            str2 = " is no authorization!!!";
        }
        sb2.append(str2);
        C3264kf.m14458b("AbilityManager", sb2.toString());
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m13276a(String str, List<String> list, String str2) {
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || !C3276kr.m14519a(str, getClass().getClassLoader())) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f14383J.put(it.next(), str);
        }
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        this.f14384K.put(str2, str);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m13277a(String str, boolean z10) {
        a aVar;
        if (z10 && this.f14395V.contains(str)) {
            this.f14395V.remove(str);
        }
        m13263i(str);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f14394U.iterator();
        while (it.hasNext()) {
            String str2 = this.f14383J.get(it.next());
            if (!TextUtils.isEmpty(str2) && !arrayList.contains(str2)) {
                arrayList.add(str2);
            }
        }
        String str3 = this.f14383J.get(str);
        if (arrayList.contains(str3) || (aVar = this.f14376C) == null) {
            return false;
        }
        aVar.sendMessage(aVar.obtainMessage(1003, new d(str3)));
        return true;
    }

    /* JADX INFO: renamed from: g */
    private AbstractC3049d m13258g(String str) {
        AbstractC3049d abstractC3049d = (AbstractC3049d) C3276kr.m14520cq(str);
        if (abstractC3049d == null) {
            C3264kf.m14458b("AbilityManager", "createARAbility error!!!");
            return null;
        }
        this.f14385L.put(str, abstractC3049d);
        abstractC3049d.m13380a(this.mContext, this.f14375B);
        abstractC3049d.m13382a(this.f14381H, this.f14380G, this.f14398ab);
        abstractC3049d.m13387a(this.f14379F);
        abstractC3049d.m13385a(this.f14382I);
        abstractC3049d.m13381a(this.f14399ac);
        C3427p c3427p = this.f14396W;
        if (c3427p != null) {
            abstractC3049d.m13390a(c3427p.m14984aq());
        }
        ARProxyManager aRProxyManager = this.f14386M;
        if (aRProxyManager != null && aRProxyManager.m12745d(str)) {
            this.f14386M.m12744a(abstractC3049d, str);
        }
        return abstractC3049d;
    }
}
