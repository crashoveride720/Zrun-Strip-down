package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5786a;
import com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5787b;
import com.baidu.navisdk.pronavi.state.InterfaceC5944a;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RouteGuideFSM implements InterfaceC5786a {
    public static final String TAG = "RouteGuide_FSM";
    private static volatile RouteGuideFSM mInstance;
    private static String mLatestMap2DOr3DState;
    private WeakReference<InterfaceC5787b> interceptorRef;
    private String mCurrentEvent;
    private String mCurrentState;
    private ArrayList<InterfaceC5944a> mUiStateListeners;
    private boolean mInited = false;
    private String mCurrentGlassState = null;
    private final List<String> mBackStates = new ArrayList();
    private boolean mSetFullViewByUser = false;
    private final RGFSMFactory mFsmFactory = new RGFSMFactory();

    private RouteGuideFSM() {
        setInitialState(RGFSMTable.FsmState.SimpleGuide);
        RGFSMTable.initTransition();
    }

    private boolean backToState(String str) {
        int indexInBackStates = getIndexInBackStates(str);
        if (indexInBackStates < 0) {
            return false;
        }
        for (int size = this.mBackStates.size() - 1; size > indexInBackStates; size--) {
            this.mBackStates.remove(size);
        }
        return true;
    }

    private void clearUiStateListener() {
        ArrayList<InterfaceC5944a> arrayList = this.mUiStateListeners;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public static void destory() {
        if (mInstance != null) {
            synchronized (RouteGuideFSM.class) {
                try {
                    if (mInstance != null) {
                        mInstance.dispose();
                        mInstance = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private void dispose() {
        this.mInited = false;
        this.mCurrentGlassState = null;
        clearUiStateListener();
        RGFSMTable.destory();
    }

    private void dumpBackStates() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < this.mBackStates.size(); i10++) {
            stringBuffer.append("[");
            stringBuffer.append(this.mBackStates.get(i10));
            stringBuffer.append("] -> ");
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, stringBuffer.toString());
        }
    }

    private void filterInvalidState() {
        for (int size = this.mBackStates.size() - 1; size >= 1; size--) {
            if (RGFSMTable.FsmState.EnlargeRoadmap.equals(this.mBackStates.get(size)) && !C6938i.m36542u().m36568l()) {
                this.mBackStates.remove(size);
            }
        }
    }

    public static RouteGuideFSM getInstance() {
        if (mInstance == null) {
            synchronized (RouteGuideFSM.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new RouteGuideFSM();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mInstance;
    }

    private void logStateTransition(String str, String str2, String str3) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", (("FSM Transition:(" + str + ")") + "   -----  " + str2 + "  ----->   ") + "(" + str3 + ")");
        }
    }

    private void notifyEnterFsm(String str, String str2, Bundle bundle) {
        if (this.mUiStateListeners != null) {
            for (int i10 = 0; i10 < this.mUiStateListeners.size(); i10++) {
                if (this.mUiStateListeners.get(i10) != null) {
                    this.mUiStateListeners.get(i10).mo28898a(str, str2, bundle);
                }
            }
        }
    }

    private void notifyExitFsm(String str, String str2, Bundle bundle) {
        if (this.mUiStateListeners != null) {
            for (int i10 = 0; i10 < this.mUiStateListeners.size(); i10++) {
                if (this.mUiStateListeners.get(i10) != null) {
                    this.mUiStateListeners.get(i10).mo28901b(str, str2, bundle);
                }
            }
        }
    }

    private String popState() {
        if (this.mBackStates.size() == 1) {
            return null;
        }
        List<String> list = this.mBackStates;
        String strRemove = list.remove(list.size() - 1);
        filterInvalidState();
        return strRemove;
    }

    private void pushState(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (getTopState() == null || !getTopState().equals(str)) {
            this.mBackStates.add(str);
            this.mCurrentState = str;
        }
    }

    public void addUiStateListener(InterfaceC5944a interfaceC5944a) {
        if (this.mUiStateListeners == null) {
            this.mUiStateListeners = new ArrayList<>();
        }
        if (interfaceC5944a != null) {
            this.mUiStateListeners.add(interfaceC5944a);
        }
    }

    public void cacheBackMapState(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        this.mCurrentGlassState = str;
        if (RGFSMTable.FsmState.North2D.equals(str)) {
            mLatestMap2DOr3DState = RGFSMTable.FsmState.North2D;
        } else if (RGFSMTable.FsmState.Car3D.equals(str)) {
            mLatestMap2DOr3DState = RGFSMTable.FsmState.Car3D;
        }
    }

    public String getCurrentEvent() {
        return this.mCurrentEvent;
    }

    @Override // com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5786a
    public String getCurrentGlassState() {
        return this.mCurrentGlassState;
    }

    @Override // com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5786a
    public String getCurrentState() {
        return !C7283p0.m38228d(this.mCurrentState) ? this.mCurrentState : getTopState();
    }

    public int getIndexInBackStates(String str) {
        if (str != null && str.length() != 0) {
            for (int size = this.mBackStates.size() - 1; size >= 0; size--) {
                if (str.equals(this.mBackStates.get(size))) {
                    return size;
                }
            }
        }
        return -1;
    }

    public String getLastestMap2DOr3DStateFromLocal() {
        String str = (C6784b.m34169g0().m34247x() == 1 || C6784b.m34169g0().m34247x() == 3) ? RGFSMTable.FsmState.Car3D : RGFSMTable.FsmState.North2D;
        mLatestMap2DOr3DState = str;
        if (str.equals(RGFSMTable.FsmState.North2D)) {
            return RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D;
        }
        if (mLatestMap2DOr3DState.equals(RGFSMTable.FsmState.Car3D)) {
            return RGFSMTable.FsmEvent.BTN_CLICK_NORTH_2D;
        }
        return null;
    }

    public String getLatestMap2DOr3DState() {
        return mLatestMap2DOr3DState;
    }

    public String getSecondState() {
        if (this.mBackStates.size() <= 1) {
            return null;
        }
        List<String> list = this.mBackStates;
        return list.get(list.size() - 2);
    }

    public RGState getState(String str) {
        return this.mFsmFactory.obtainFsm(str);
    }

    public String getTopState() {
        if (this.mBackStates.size() <= 0) {
            return null;
        }
        List<String> list = this.mBackStates;
        return list.get(list.size() - 1);
    }

    public boolean isBaseState() {
        if (getTopState() != null) {
            return RGFSMTable.FsmState.SimpleGuide.equals(getTopState()) || RGFSMTable.FsmState.NaviReady.equals(getTopState()) || RGFSMTable.FsmState.EnlargeRoadmap.equals(getTopState()) || RGFSMTable.FsmState.Colladamap.equals(getTopState()) || RGFSMTable.FsmState.Voice.equals(getTopState()) || RGFSMTable.FsmState.ArriveDest.equals(getTopState()) || RGFSMTable.FsmState.NearbySearch.equals(getTopState()) || RGFSMTable.FsmState.DynamicLayer.equals(getTopState());
        }
        return false;
    }

    public final boolean isBrowseState() {
        return isTopState(RGFSMTable.FsmState.BrowseMap) || isTopState(RGFSMTable.FsmState.NearbySearch) || isTopState(RGFSMTable.FsmState.DynamicLayer) || isTopState(RGFSMTable.FsmState.ArriveDest);
    }

    public boolean isCurrentGlassState3DOr2D() {
        String str = this.mCurrentGlassState;
        if (str == null || str.length() == 0) {
            return false;
        }
        return this.mCurrentGlassState.equals(RGFSMTable.FsmState.North2D) || this.mCurrentGlassState.equals(RGFSMTable.FsmState.Car3D);
    }

    public boolean isEqualCurrentState(String... strArr) {
        if (strArr == null) {
            return false;
        }
        String currentState = getCurrentState();
        if (TextUtils.isEmpty(currentState)) {
            return false;
        }
        for (String str : strArr) {
            if (currentState.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean isSetFullViewByUser() {
        return this.mSetFullViewByUser;
    }

    public boolean isTopState(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return str.equals(getTopState());
    }

    @Override // com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5786a
    public void removeInterceptor(InterfaceC5787b interfaceC5787b) {
        if (interfaceC5787b == null || this.interceptorRef.get() != interfaceC5787b) {
            return;
        }
        this.interceptorRef = null;
    }

    @Override // com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5786a
    public void removeUiStateListener(InterfaceC5944a interfaceC5944a) {
        ArrayList<InterfaceC5944a> arrayList = this.mUiStateListeners;
        if (arrayList == null || interfaceC5944a == null) {
            return;
        }
        arrayList.remove(interfaceC5944a);
    }

    public synchronized boolean run(String str, Bundle bundle) {
        boolean z10;
        InterfaceC5787b interfaceC5787b;
        Bundle bundle2 = bundle;
        synchronized (this) {
            try {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(TAG, "run: mInited --> " + this.mInited);
                }
                if (!this.mInited) {
                    return false;
                }
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(TAG, "run START");
                }
                String str2 = (str.equals(RGFSMTable.FsmEvent.BTN_CLICK_HUD_ENTER) && BNSettingManager.getHudMirroShow()) ? RGFSMTable.FsmEvent.MSG_HUD_GOTO_MIRROR : str;
                String topState = getTopState();
                String lastestMap2DOr3DStateFromLocal = RGFSMTable.FsmEvent.BTN_CLICK_LOC_CAR.equals(str2) ? getLastestMap2DOr3DStateFromLocal() : str2;
                if (lastestMap2DOr3DStateFromLocal == null) {
                    lastestMap2DOr3DStateFromLocal = str2;
                }
                if (topState.equals(RGFSMTable.FsmState.HUDMirror) && lastestMap2DOr3DStateFromLocal.equals(RGFSMTable.FsmEvent.BTN_CLICK_BACK)) {
                    BNSettingManager.setHudMirroShow(true);
                    if (getSecondState() != null && getSecondState().equals(RGFSMTable.FsmState.HUD)) {
                        if (popState() == null) {
                            return false;
                        }
                        topState = getTopState();
                    }
                } else if (topState.equals(RGFSMTable.FsmState.HUD) && lastestMap2DOr3DStateFromLocal.equals(RGFSMTable.FsmEvent.BTN_CLICK_BACK)) {
                    BNSettingManager.setHudMirroShow(false);
                    if (getSecondState() != null && getSecondState().equals(RGFSMTable.FsmState.HUDMirror)) {
                        if (popState() == null) {
                            return false;
                        }
                        topState = getTopState();
                    }
                }
                String strQueryDestState = RGFSMTable.queryDestState(topState, lastestMap2DOr3DStateFromLocal);
                if (!lastestMap2DOr3DStateFromLocal.equals(RGFSMTable.FsmEvent.MSG_MIRROR_GOTO_HUD)) {
                    z10 = false;
                    if (lastestMap2DOr3DStateFromLocal.equals(RGFSMTable.FsmEvent.MSG_HUD_GOTO_MIRROR) && getSecondState() != null && getSecondState().equals(RGFSMTable.FsmState.HUDMirror)) {
                        strQueryDestState = RGFSMTable.FsmState.BACK;
                    }
                } else if (getSecondState() != null) {
                    z10 = false;
                    if (getSecondState().equals(RGFSMTable.FsmState.HUD)) {
                        strQueryDestState = RGFSMTable.FsmState.BACK;
                    }
                } else {
                    z10 = false;
                }
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(TAG, "RouteGuideFSM.run() srcState=" + topState + ", event=" + lastestMap2DOr3DStateFromLocal + ", destState=" + strQueryDestState);
                }
                WeakReference<InterfaceC5787b> weakReference = this.interceptorRef;
                if (weakReference != null && (interfaceC5787b = weakReference.get()) != null && interfaceC5787b.mo28264a(str2, bundle2, strQueryDestState)) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(TAG, "RouteGuideFSM.run() is interceptor srcState=" + topState + ", event=" + lastestMap2DOr3DStateFromLocal + ", destState=" + strQueryDestState);
                    }
                    strQueryDestState = null;
                }
                if (strQueryDestState == null) {
                    filterInvalidState();
                    dumpBackStates();
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(TAG, "run END2");
                    }
                    return z10;
                }
                this.mCurrentEvent = lastestMap2DOr3DStateFromLocal;
                String latestMap2DOr3DState = (RGFSMTable.FsmState.EnlargeRoadmap.equals(strQueryDestState) || RGFSMTable.FsmState.Colladamap.equals(strQueryDestState)) ? getLatestMap2DOr3DState() : this.mCurrentGlassState;
                if (!RGFSMTable.FsmState.BACK.equals(strQueryDestState)) {
                    backToState(strQueryDestState);
                } else {
                    if (popState() == null) {
                        return z10;
                    }
                    if (topState.equals(RGFSMTable.FsmState.Pip) && C6813d.m34556K().m34633l()) {
                        strQueryDestState = RGFSMTable.FsmState.IndoorPark;
                    } else {
                        strQueryDestState = (RGFSMTable.FsmEvent.MSG_COLLADA_HIDE.equals(lastestMap2DOr3DStateFromLocal) && C6938i.m36542u().m36568l()) ? RGFSMTable.FsmState.EnlargeRoadmap : getTopState();
                    }
                }
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(TAG, "RouteGuideFSM.run() srcState=" + topState + ", event=" + lastestMap2DOr3DStateFromLocal + ", destState=" + strQueryDestState + ", glassState=" + latestMap2DOr3DState);
                }
                if ((RGFSMTable.FsmState.DynamicLayer.equals(topState) || RGFSMTable.FsmState.NearbySearch.equals(topState)) && RGFSMTable.FsmState.Pip.equals(strQueryDestState)) {
                    popState();
                }
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                bundle2.putString(RGFSMTable.FsmParamsKey.RUN_EVENT, lastestMap2DOr3DStateFromLocal);
                RGState rGStateObtainFsm = this.mFsmFactory.obtainFsm(strQueryDestState);
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(TAG, "intercept -> destFsm = " + rGStateObtainFsm + ", destState = " + strQueryDestState);
                }
                if (rGStateObtainFsm.intercept(bundle2)) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(TAG, "RouteGuideFSM run destState :" + strQueryDestState + "has intercept event:" + lastestMap2DOr3DStateFromLocal);
                    }
                    return z10;
                }
                boolean zM36530a = C6936g.m36525g().m36530a();
                if (RGFSMTable.isGlassState(strQueryDestState)) {
                    cacheBackMapState(strQueryDestState);
                    rGStateObtainFsm.enter(bundle2);
                    rGStateObtainFsm.excute(bundle2);
                    notifyEnterFsm(topState, strQueryDestState, bundle2);
                    logStateTransition(topState, lastestMap2DOr3DStateFromLocal, strQueryDestState);
                } else {
                    if (strQueryDestState != null && strQueryDestState.length() > 0) {
                        this.mCurrentState = strQueryDestState;
                    }
                    if (topState == null || !topState.equals(strQueryDestState)) {
                        this.mFsmFactory.obtainFsm(topState).exit(bundle2);
                        notifyExitFsm(topState, strQueryDestState, bundle2);
                        rGStateObtainFsm.enter(bundle2);
                    }
                    rGStateObtainFsm.excute(bundle2);
                    pushState(strQueryDestState);
                    boolean z11 = bundle2.getBoolean(RGFSMTable.FsmParamsKey.IS_NEED_EXECUTE_GLASS_FMS, true);
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(TAG, "run: isNeedExecuteGlassFms:" + z11 + ",fullView:" + zM36530a);
                    }
                    if (latestMap2DOr3DState != null && latestMap2DOr3DState.length() > 0 && z11) {
                        RGState rGStateObtainFsm2 = this.mFsmFactory.obtainFsm(latestMap2DOr3DState);
                        if (RGFSMTable.FsmState.SimpleGuide.equals(strQueryDestState) || RGFSMTable.FsmState.Voice.equals(strQueryDestState) || RGFSMTable.FsmState.IndoorPark.equals(strQueryDestState)) {
                            if (RGFSMTable.FsmEvent.MSG_PORT_LAND_SCREEN_CHANGED.equals(lastestMap2DOr3DStateFromLocal)) {
                                if (zM36530a) {
                                    rGStateObtainFsm2 = this.mFsmFactory.obtainFsm(RGFSMTable.FsmState.Fullview);
                                    latestMap2DOr3DState = RGFSMTable.FsmState.Fullview;
                                }
                                rGStateObtainFsm2.enter(bundle2);
                                rGStateObtainFsm2.excute(bundle2);
                                cacheBackMapState(latestMap2DOr3DState);
                            } else if (isSetFullViewByUser()) {
                                RGState rGStateObtainFsm3 = this.mFsmFactory.obtainFsm(RGFSMTable.FsmState.Fullview);
                                rGStateObtainFsm3.enter(bundle2);
                                rGStateObtainFsm3.excute(bundle2);
                                cacheBackMapState(RGFSMTable.FsmState.Fullview);
                            } else {
                                rGStateObtainFsm2.enter(bundle2);
                                rGStateObtainFsm2.excute(bundle2);
                                cacheBackMapState(latestMap2DOr3DState);
                            }
                        } else if (RGFSMTable.FsmState.EnlargeRoadmap.equals(strQueryDestState) || RGFSMTable.FsmState.Colladamap.equals(strQueryDestState)) {
                            rGStateObtainFsm2.enter(bundle2);
                            rGStateObtainFsm2.excute(bundle2);
                            cacheBackMapState(latestMap2DOr3DState);
                        } else if ((RGFSMTable.FsmState.NearbySearch.equals(strQueryDestState) || RGFSMTable.FsmState.DynamicLayer.equals(strQueryDestState)) && !RGFSMTable.FsmEvent.MSG_PORT_LAND_SCREEN_CHANGED.equals(lastestMap2DOr3DStateFromLocal)) {
                            RGState rGStateObtainFsm4 = this.mFsmFactory.obtainFsm(RGFSMTable.FsmState.Fullview);
                            if (C6784b.m34169g0().m34179I()) {
                                bundle2.putString("destState", strQueryDestState);
                            }
                            rGStateObtainFsm4.enter(bundle2);
                            rGStateObtainFsm4.excute(bundle2);
                            cacheBackMapState(latestMap2DOr3DState);
                        }
                    }
                    notifyEnterFsm(topState, strQueryDestState, bundle2);
                    logStateTransition(topState, lastestMap2DOr3DStateFromLocal, strQueryDestState);
                }
                dumpBackStates();
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(TAG, "run END1");
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized void runFirstFullViewSate() {
        try {
            String topState = getTopState();
            RGState rGStateObtainFsm = this.mFsmFactory.obtainFsm(topState);
            WeakReference<InterfaceC5787b> weakReference = this.interceptorRef;
            boolean zMo28264a = (weakReference == null || weakReference.get() == null) ? false : this.interceptorRef.get().mo28264a("", null, topState);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "runFirstFullViewSate -> fsm = " + rGStateObtainFsm + ", getTopState() = " + topState);
            }
            if (zMo28264a) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(TAG, "runInitialState: isInterceptCurState");
                }
            } else {
                rGStateObtainFsm.enter();
                rGStateObtainFsm.excute();
                run(RGFSMTable.FsmEvent.BTN_CLICK_FULL_VIEW);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void runInitialState(Bundle bundle) {
        try {
            String topState = getTopState();
            RGState rGStateObtainFsm = this.mFsmFactory.obtainFsm(topState);
            WeakReference<InterfaceC5787b> weakReference = this.interceptorRef;
            boolean zMo28264a = (weakReference == null || weakReference.get() == null) ? false : this.interceptorRef.get().mo28264a("", null, topState);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("runInitialState -> bundle = ");
                sb2.append(bundle == null ? "null" : bundle.toString());
                sb2.append(", fsm = ");
                sb2.append(rGStateObtainFsm);
                sb2.append(", topState = ");
                sb2.append(topState);
                sb2.append(SystemInfoUtil.COMMA);
                sb2.append(zMo28264a);
                enumC7268i.m38122e(TAG, sb2.toString());
            }
            if (zMo28264a) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(TAG, "runInitialState: isInterceptCurState");
                }
            } else {
                rGStateObtainFsm.enter();
                rGStateObtainFsm.excute();
                run(RGFSMTable.FsmEvent.BTN_CLICK_LOC_CAR, bundle);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean runRemoveState(String str) {
        List<String> list = this.mBackStates;
        if (list == null || list.size() <= 0 || !this.mBackStates.contains(str)) {
            return false;
        }
        return this.mBackStates.remove(str);
    }

    @Override // com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5786a
    public void setFullViewByUser(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setFullViewByUser: " + z10);
        }
        this.mSetFullViewByUser = z10;
    }

    public synchronized void setInitialState(String str) {
        try {
            this.mBackStates.clear();
            this.mCurrentState = null;
            mLatestMap2DOr3DState = (C6784b.m34169g0().m34247x() == 1 || C6784b.m34169g0().m34247x() == 3) ? RGFSMTable.FsmState.Car3D : RGFSMTable.FsmState.North2D;
            pushState(str);
            this.mInited = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5786a
    public void setInterceptor(InterfaceC5787b interfaceC5787b) {
        if (interfaceC5787b == null) {
            this.interceptorRef = null;
        } else {
            this.interceptorRef = new WeakReference<>(interfaceC5787b);
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5786a
    public boolean run(String str) {
        return run(str, null);
    }
}
