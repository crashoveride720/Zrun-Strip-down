package com.baidu.p055ar.baidumap;

import android.view.View;
import com.baidu.p055ar.ARType;
import com.baidu.p055ar.DuMixInput;
import com.baidu.p055ar.DuMixOutput;
import com.baidu.p055ar.InterfaceC3044cv;
import com.baidu.p055ar.ability.AbilityType;
import com.baidu.p055ar.arrender.FrameRenderListener;
import com.baidu.p055ar.arrender.IARRenderer;
import com.baidu.p055ar.arrender.IGLRenderer;
import com.baidu.p055ar.baidumap.bean.CommandDate;
import com.baidu.p055ar.baidumap.bean.CommandType;
import com.baidu.p055ar.lua.LuaMsgListener;
import com.baidu.p055ar.marker.IMarker;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public interface IMapDuMix extends View.OnTouchListener {
    void addFrameRenderListener(FrameRenderListener frameRenderListener);

    boolean addLuaMsgListener(LuaMsgListener luaMsgListener);

    void cancelAll();

    void cancelCaseDownload(String str);

    void changeOutputObject(Object obj, int i10, int i11);

    void changeOutputSize(int i10, int i11);

    void checkCaseUpdate(String str, InterfaceC3044cv interfaceC3044cv);

    void clearCase();

    void doCommand(CommandType commandType, CommandDate commandDate);

    void downloadCase(String str, CaseDownloadListener caseDownloadListener);

    IARRenderer getARRenderer();

    IGLRenderer getGLRenderer();

    IMarker getMarkerManager();

    void loadCase(String str);

    void loadCase(String str, ARType aRType);

    void loadCase(String str, String str2);

    void pause();

    void pauseScene();

    void release();

    void removeFrameRenderListener(FrameRenderListener frameRenderListener);

    boolean removeLuaMsgListener(LuaMsgListener luaMsgListener);

    void resume();

    void resumeScene();

    boolean sendLuaScript2Engine(String str);

    boolean sendMsg2Lua(HashMap<String, Object> map);

    void setCaseStateListener(CaseStateListener caseStateListener);

    void setLocationService(ILocationService iLocationService);

    void setup(DuMixInput duMixInput, DuMixOutput duMixOutput, MapDuMixCallback mapDuMixCallback);

    boolean startAbility(AbilityType abilityType, HashMap<String, Object> map);

    void startMarker();

    boolean stopAbility(AbilityType abilityType);

    void stopMarker();
}
