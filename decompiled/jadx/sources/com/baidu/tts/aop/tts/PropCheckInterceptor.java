package com.baidu.tts.aop.tts;

import com.baidu.tts.EnumC8088q2;
import com.baidu.tts.aop.AInterceptor;
import com.baidu.tts.aop.AInterceptorHandler;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.tts.client.SynthesizerTool;
import com.baidu.tts.tools.FileUtil;
import com.baidu.tts.tools.PropUtil;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class PropCheckInterceptor extends AInterceptor {
    @Override // com.baidu.tts.aop.AInterceptor
    /* JADX INFO: renamed from: a */
    public Object mo42845a(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        LoggerProxy.m42870d("PropCheckInterceptor", "method name: " + name);
        if ("setParam".equals(name)) {
            String strName = ((EnumC8088q2) objArr[0]).name();
            if (LoggerProxy.needPrint(2) && PropUtil.needOfflineTag()) {
                if (SpeechSynthesizer.PARAM_TTS_TEXT_MODEL_FILE.equals(strName)) {
                    LoggerProxy.m42870d("PropCheckInterceptor", "offline-textModelInfo: " + SynthesizerTool.getModelInfo((String) objArr[1]));
                } else if (SpeechSynthesizer.PARAM_TTS_SPEECH_MODEL_FILE.equals(strName)) {
                    LoggerProxy.m42870d("PropCheckInterceptor", "offline-speechModelInfo: " + SynthesizerTool.getModelInfo((String) objArr[1]));
                }
            }
        } else if (LoggerProxy.needPrint(2)) {
            if (PropUtil.needOfflineTag()) {
                LoggerProxy.setNativeLogLevel(6);
                FileUtil.createDir("/sdcard/bds-tts/");
                LoggerProxy.saveNativeLogFile("/sdcard/bds-tts/bdtts_engine.log");
                LoggerProxy.m42870d("PropCheckInterceptor", "offline-engineInfo: " + SynthesizerTool.getEngineInfo());
            }
            if (PropUtil.needSaveLog()) {
                LoggerProxy.setModeDevelop();
                LoggerProxy.m42870d("PropCheckInterceptor", "setModeDevelop");
            }
        }
        return AInterceptorHandler.DEFAULT;
    }

    @Override // com.baidu.tts.aop.AInterceptor
    /* JADX INFO: renamed from: a */
    public void mo42846a() {
        this.f38519a.add("setMode");
        this.f38519a.add("setParam");
        this.f38519a.add("speak");
        this.f38519a.add("synthesize");
    }
}
