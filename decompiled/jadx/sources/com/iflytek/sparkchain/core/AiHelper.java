package com.iflytek.sparkchain.core;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.iflytek.sparkchain.core.media.player.PcmPlayer;
import com.iflytek.sparkchain.core.media.record.IFlyAudioManager;
import com.iflytek.sparkchain.media.PcmPlayerHelper;
import com.iflytek.sparkchain.media.RecorderHelper;
import com.iflytek.sparkchain.media.record.InterfaceC10797b;
import com.iflytek.sparkchain.media.record.PcmRecorder;
import com.iflytek.sparkchain.media.speech.SpeechError;
import com.jieli.component.audio.AudioConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class AiHelper extends BaseLibrary implements AiAbilityApi {
    private static final String AIKit_VERSION = "2.0";
    private static final int HANDLE_EMPTY = 8305;
    private static final String TAG = "AiHelper";
    protected static Handler handler;
    private final ChatListener chatListener;
    private int contextId;
    private AtomicBoolean isRecord;
    private final AiResponseListener listener;
    private final HashMap<String, AiListener> listeners;
    private AiResponseListener userListener;
    private ChatListener usrChatListener;
    private SparseArray usrContextMap;

    public static class Holder {
        private static final AiHelper instance = new AiHelper();

        private Holder() {
        }
    }

    static {
        try {
            System.loadLibrary("SparkChain");
            System.loadLibrary("spark");
        } catch (Exception e10) {
            Log.e(TAG, "loadLibrary:" + e10.toString());
        }
        handler = new Handler(Looper.getMainLooper());
    }

    private AiHelper() {
        this.usrContextMap = new SparseArray();
        this.contextId = 0;
        this.isRecord = new AtomicBoolean(false);
        this.listeners = new HashMap<>();
        this.usrChatListener = null;
        this.chatListener = new ChatListener() { // from class: com.iflytek.sparkchain.core.AiHelper.3
            @Override // com.iflytek.sparkchain.core.ChatListener
            public void onChatError(AIChatHandle aIChatHandle, int i10, String str) {
                if (AiHelper.this.usrChatListener != null) {
                    AiHelper.this.usrChatListener.onChatError(aIChatHandle, i10, str);
                }
                AiHelper.this.usrContextMap.remove(aIChatHandle.getUsrContextIndex());
            }

            @Override // com.iflytek.sparkchain.core.ChatListener
            public void onChatOutput(AIChatHandle aIChatHandle, String str, String str2, String str3, int i10) {
                if (AiHelper.this.usrChatListener != null) {
                    AiHelper.this.usrChatListener.onChatOutput(aIChatHandle, str, str2, str3, i10);
                }
            }

            @Override // com.iflytek.sparkchain.core.ChatListener
            public void onChatToken(AIChatHandle aIChatHandle, int i10, int i11, int i12) {
                if (AiHelper.this.usrChatListener != null) {
                    AiHelper.this.usrChatListener.onChatToken(aIChatHandle, i10, i11, i12);
                }
                AiHelper.this.usrContextMap.remove(aIChatHandle.getUsrContextIndex());
            }
        };
        this.userListener = null;
        this.listener = new AiResponseListener() { // from class: com.iflytek.sparkchain.core.AiHelper.4
            @Override // com.iflytek.sparkchain.core.AiResponseListener
            public void onError(String str, int i10, int i11, String str2, Object obj) {
                AiListener aiListener = (AiListener) AiHelper.this.listeners.get(str);
                if (aiListener != null) {
                    aiListener.onError(i10, i11, str2, obj);
                } else if (AiHelper.this.userListener != null) {
                    AiHelper.this.userListener.onError(str, i10, i11, str2, obj);
                }
            }

            @Override // com.iflytek.sparkchain.core.AiResponseListener
            public void onEvent(String str, int i10, int i11, List<AiResponse> list, Object obj) {
                AiListener aiListener = (AiListener) AiHelper.this.listeners.get(str);
                if (aiListener != null) {
                    aiListener.onEvent(i10, i11, list, obj);
                } else if (AiHelper.this.userListener != null) {
                    AiHelper.this.userListener.onEvent(str, i10, i11, list, obj);
                }
            }

            @Override // com.iflytek.sparkchain.core.AiResponseListener
            public void onResult(String str, int i10, List<AiResponse> list, Object obj) {
                AiListener aiListener = (AiListener) AiHelper.this.listeners.get(str);
                if (aiListener != null) {
                    aiListener.onResult(i10, list, obj);
                } else if (AiHelper.this.userListener != null) {
                    AiHelper.this.userListener.onResult(str, i10, list, obj);
                }
            }
        };
    }

    private int genUsrContextId(Object obj) {
        int i10;
        if (obj == null) {
            return 0;
        }
        synchronized (Holder.instance) {
            i10 = this.contextId + 1;
            this.contextId = i10;
            this.usrContextMap.put(i10, obj);
        }
        return i10;
    }

    public static AiHelper getInst() {
        return Holder.instance;
    }

    public native int aiKitCodec(String str, String str2, int i10, String str3, int i11);

    public native int aikitAsyncChat(Object obj, String str, int i10, long j10);

    public native int aikitEnd(int i10, int i11);

    public native int aikitEndChat(int i10, int i11);

    public native int aikitEngineInit(String str, long j10);

    public native int aikitEngineInitNoParams(String str);

    public native int aikitEngineUnInit(String str);

    public native int aikitFreeAbility(String str);

    public native JniCallback.JniAuthTimer aikitGetAuthLeftTime(String str);

    public native int aikitLoadData(String str, long j10);

    public native int aikitLoadDataSpeakable(String str, long j10);

    public int aikitLoadDataSpeakable(String str, AiRequest aiRequest) {
        return aikitLoadDataSpeakable(str, aiRequest.getHandle());
    }

    public native int aikitOneShot(String str, long j10, long j11, int i10);

    public native int aikitOneShotAsync(String str, long j10);

    public native JniCallback.JniOutput aikitOneShotSync(String str, long j10, int i10);

    public native int aikitPreProcess(String str, long j10);

    public native int aikitRead(String str, int i10);

    public native JniCallback.JniOutput aikitReadSync(String str, int i10);

    public native int aikitSetBoolConfig(String str, boolean z10);

    public native int aikitSetConfig(String str, String str2);

    public native int aikitSetDoubleConfig(String str, double d10);

    public native int aikitSetIntConfig(String str, int i10);

    public native int aikitSetLogInfo(int i10, int i11, String str);

    public native int aikitSetLogLevel(int i10);

    public native int aikitSetLogMode(int i10);

    public native int aikitSetLogPath(String str);

    public native int aikitSetMemoryMode(String str, int i10);

    public native int aikitSpecifyDataSet(String str, String str2, int[] iArr);

    public native int[] aikitStart(String str, long j10, int i10);

    public native int[] aikitStartChat(Object obj, int i10, long j10);

    public native int[] aikitStartNoParam(String str, int i10);

    public native int aikitUnLoadData(String str, String str2, int i10);

    public native int aikitWrite(long j10, int i10);

    public native int aikitWriteChat(String str, int i10);

    public int asyncChat(ChatParam chatParam, String str, Object obj) {
        if (chatParam == null) {
            return -1;
        }
        return aikitAsyncChat(chatParam, str, genUsrContextId(obj), chatParam.getParamListHandle());
    }

    public int codeC(String str, String str2, CodeType codeType, AudioType audioType, int i10) {
        return aiKitCodec(str, str2, codeType.getValue(), audioType.getValue(), i10);
    }

    public native void delBuilder(long j10);

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int end(AiHandle aiHandle) {
        if (this.isRecord.get()) {
            this.isRecord.set(false);
            RecorderHelper.getInst().stop();
            return 0;
        }
        if (aiHandle == null) {
            return HANDLE_EMPTY;
        }
        this.usrContextMap.remove(aiHandle.getI());
        return aikitEnd(aiHandle.getId(), aiHandle.getI());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int engineInit(String str, AiRequest aiRequest) {
        return aikitEngineInit(str, aiRequest.getHandle());
    }

    @Deprecated
    public int engineInitNoParams(String str) {
        return engineInit(str);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int engineUnInit(String str) {
        return aikitEngineUnInit(str);
    }

    public int freeAbility(String str) {
        return aikitFreeAbility(str);
    }

    public JniCallback.JniAuthTimer getAuthLeftTime(String str) {
        return aikitGetAuthLeftTime(str);
    }

    public ChatListener getChatListener() {
        return this.chatListener;
    }

    public native int getContextId(int i10);

    public String getDeviceID() {
        return Auth.m61735c().m61742b();
    }

    public Handler getHandler() {
        return handler;
    }

    public String getLibraryPath(String str) {
        return JniCallback.m61749gp(str);
    }

    public AiResponseListener getListener() {
        return this.listener;
    }

    public Object getUsrContext(int i10) {
        return this.usrContextMap.get(i10);
    }

    public native void header(long j10);

    @Deprecated
    public void initPlayer(Context context) {
        PcmPlayerHelper.getInst().initPlayer(context);
    }

    public native void inputClear(long j10);

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int loadData(String str, AiRequest aiRequest) {
        return aikitLoadData(str, aiRequest.getHandle());
    }

    public native void newBoolean(long j10, String str, boolean z10);

    public native void newBuffer(long j10, String str, byte[] bArr, int i10, int i11, int i12);

    public native void newBuilder(long j10, String str, long j11);

    public native void newCustom(long j10, String str, byte[] bArr, int i10, int i11, int i12);

    public native void newDesc(long j10, String str, long j11);

    public native void newDirectBuffer(long j10, String str, ByteBuffer byteBuffer, int i10, int i11, int i12, int i13);

    public native void newDouble(long j10, String str, double d10);

    public native void newInteger(long j10, String str, int i10);

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int oneShot(String str, AiRequest aiRequest, AiRequest aiRequest2, Object obj) {
        return aikitOneShot(str, aiRequest.getHandle(), aiRequest2.getHandle(), genUsrContextId(obj));
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int oneShotAsync(String str, AiRequest aiRequest) {
        return aikitOneShotAsync(str, aiRequest.getHandle());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public AiOutput oneShotSync(String str, AiRequest aiRequest, Object obj) {
        JniCallback.JniOutput jniOutputAikitOneShotSync = aikitOneShotSync(str, aiRequest.getHandle(), genUsrContextId(obj));
        if (jniOutputAikitOneShotSync == null) {
            return null;
        }
        AiOutput aiOutput = new AiOutput();
        int i10 = jniOutputAikitOneShotSync.code;
        aiOutput.code = i10;
        if (i10 == 0) {
            aiOutput.data = jniOutputAikitOneShotSync.formatData();
        }
        return aiOutput;
    }

    public native void paramClear(long j10);

    @Deprecated
    public void pausePlay() {
        PcmPlayerHelper.getInst().pause();
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int preProcess(String str, AiRequest aiRequest) {
        return aikitPreProcess(str, aiRequest.getHandle());
    }

    @Deprecated
    public void rePercent(int i10) {
        PcmPlayerHelper.getInst().resetPercent(i10);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int read(String str, AiHandle aiHandle) {
        return aiHandle == null ? HANDLE_EMPTY : aikitRead(str, aiHandle.getId());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public AiOutput readSync(String str, AiHandle aiHandle) {
        AiOutput aiOutput = new AiOutput();
        if (aiHandle == null) {
            aiOutput.code = HANDLE_EMPTY;
            return aiOutput;
        }
        JniCallback.JniOutput jniOutputAikitReadSync = aikitReadSync(str, aiHandle.getId());
        if (jniOutputAikitReadSync.code == 0) {
            aiOutput.data = jniOutputAikitReadSync.formatData();
        }
        return aiOutput;
    }

    public AiHandle record(final String str, final AiHandle aiHandle, final RecorderHelper.Params params, final String str2, Object obj) {
        this.isRecord.set(true);
        RecorderHelper.getInst().init(params, new InterfaceC10797b() { // from class: com.iflytek.sparkchain.core.AiHelper.2
            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onBuffer(byte[] bArr, int i10, int i11) {
                AiRequest.Builder builder = AiRequest.builder();
                builder.dataStatus(DataStatus.BEGIN);
                builder.audio(str2, bArr);
                int iWrite = AiHelper.this.write(builder.build(), aiHandle);
                if (iWrite != 0) {
                    Log.d("AIKIT", "write failure " + iWrite);
                    if (params.getListener() != null) {
                        params.getListener().onError(AiHelper.HANDLE_EMPTY, "write failure " + iWrite);
                        return;
                    }
                    return;
                }
                int i12 = AiHelper.this.read(str, aiHandle);
                if (i12 != 0) {
                    Log.d("AIKIT", "read failure " + i12);
                    if (params.getListener() != null) {
                        params.getListener().onError(i12, "read failure " + i12);
                    }
                }
            }

            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onDecibel(int i10) {
                if (params.getListener() != null) {
                    params.getListener().onDecibel(i10);
                }
            }

            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onError(SpeechError speechError) {
                AiHelper.this.isRecord.set(false);
                Log.d("AIKIT", "record failure " + speechError.toString());
                if (params.getListener() != null) {
                    params.getListener().onError(speechError.getErrorCode(), "record failure " + speechError.toString());
                }
            }

            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onRelease() {
                if (aiHandle == null) {
                    Log.d("AIKIT", "end failure 8305");
                    if (params.getListener() != null) {
                        params.getListener().onError(AiHelper.HANDLE_EMPTY, "end failure 8305");
                        return;
                    }
                    return;
                }
                AiHelper.this.usrContextMap.remove(aiHandle.getI());
                int iEnd = AiHelper.this.end(aiHandle);
                if (iEnd != 0) {
                    Log.d("AIKIT", "end failure " + iEnd);
                    if (params.getListener() != null) {
                        params.getListener().onError(iEnd, "end failure " + iEnd);
                    }
                }
            }

            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onStart(boolean z10) {
            }
        });
        return aiHandle;
    }

    public void registerChatListener(ChatListener chatListener) {
        this.usrChatListener = chatListener;
    }

    @Override // com.iflytek.sparkchain.core.BaseLibrary
    public void registerListener(AiResponseListener aiResponseListener) {
        Log.i("aikitLog", "AiHelper.registerListener：" + aiResponseListener);
        this.userListener = aiResponseListener;
    }

    @Deprecated
    public void resetBuffer(int i10) {
        PcmPlayerHelper.getInst().resetBuffer(i10);
    }

    @Deprecated
    public void resumePlay() {
        PcmPlayerHelper.getInst().resume();
    }

    public native void service(long j10, String str);

    public native void serviceParam(long j10, String str, long j11);

    public int setAbilityUrl(String str, String str2) {
        try {
            return setConfig("AseUrl", new AiUrl.Builder().url(str2).build().toJson(str));
        } catch (Exception e10) {
            Log.e(TAG, e10.toString());
            return 0;
        }
    }

    public int setConfig(String str, double d10) {
        return aikitSetDoubleConfig(str, d10);
    }

    public int setLogInfo(LogLvl logLvl, int i10, String str) {
        return aikitSetLogInfo(logLvl.getValue(), i10, str);
    }

    public int setLogLevel(LogLvl logLvl) {
        return aikitSetLogLevel(logLvl.getValue());
    }

    public int setLogMode(int i10) {
        return aikitSetLogMode(i10);
    }

    public int setLogPath(String str) {
        return aikitSetLogPath(str);
    }

    public int setMemoryMode(String str, int i10) {
        return aikitSetMemoryMode(str, i10);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int specifyDataSet(String str, String str2, int[] iArr) {
        return aikitSpecifyDataSet(str, str2, iArr);
    }

    public AIChatHandle start(ChatParam chatParam, Object obj) {
        if (chatParam == null) {
            return null;
        }
        long paramListHandle = chatParam.getParamListHandle();
        int iGenUsrContextId = genUsrContextId(obj);
        int[] iArrAikitStartChat = aikitStartChat(chatParam, iGenUsrContextId, paramListHandle);
        if (iArrAikitStartChat[0] != 0) {
            return null;
        }
        AIChatHandle aIChatHandle = new AIChatHandle(obj, "AIKit-Spark", iArrAikitStartChat[1]);
        aIChatHandle.setUsrContextIndex(iGenUsrContextId);
        return aIChatHandle;
    }

    @Deprecated
    public int startPlay(PcmPlayer.PcmPlayerListener pcmPlayerListener) {
        return PcmPlayerHelper.getInst().startPlay(pcmPlayerListener);
    }

    @Deprecated
    public void stopPlay() {
        PcmPlayerHelper.getInst().stop();
    }

    public void stopRecord() {
        if (this.isRecord.get()) {
            this.isRecord.set(false);
            RecorderHelper.getInst().stop();
        }
    }

    public native void ttsDestroy(int i10);

    public void ttsObjDestroy(final int i10) {
        handler.postDelayed(new Runnable() { // from class: com.iflytek.sparkchain.core.AiHelper.5
            @Override // java.lang.Runnable
            public void run() {
                Log.v("AEE", "ttsDestroy:sid:" + i10);
                AiHelper.this.ttsDestroy(i10);
            }
        }, 1000L);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int unLoadData(String str, String str2, int i10) {
        return aikitUnLoadData(str, str2, i10);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int write(AiRequest aiRequest, AiHandle aiHandle) {
        return aiHandle == null ? HANDLE_EMPTY : aikitWrite(aiRequest.getHandle(), aiHandle.getId());
    }

    @Deprecated
    public void writeDateToPlayer(ArrayList<byte[]> arrayList, int i10, int i11) {
        PcmPlayerHelper.getInst().write(arrayList, i10, i11);
    }

    public int setConfig(String str, int i10) {
        return aikitSetIntConfig(str, i10);
    }

    public int setConfig(String str, String str2) {
        return aikitSetConfig(str, str2);
    }

    public int setConfig(String str, boolean z10) {
        return aikitSetBoolConfig(str, z10);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int engineInit(String str) {
        return aikitEngineInitNoParams(str);
    }

    public int write(AIChatHandle aIChatHandle, String str) {
        return aIChatHandle == null ? HANDLE_EMPTY : aikitWriteChat(str, aIChatHandle.getHandleId());
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public int oneShot(String str, AiRequest aiRequest, Object obj) {
        return aikitOneShot(str, aiRequest.getHandle(), aiRequest.getHandle(), genUsrContextId(obj));
    }

    public void registerListener(AuthListener authListener) {
        Auth.m61735c().m61740a(authListener);
    }

    public void registerListener(AuthListener authListener, AiResponseListener aiResponseListener) {
        registerListener(authListener);
        registerListener(aiResponseListener);
    }

    public AiHandle record(String str, final AiHandle aiHandle, final PcmRecorder.Builder builder, final AiRequest.Builder builder2, final String str2, Object obj) {
        this.isRecord.set(true);
        IFlyAudioManager.getInst().initPcmRecorder(builder, new com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener() { // from class: com.iflytek.sparkchain.core.AiHelper.1
            private int index = 0;
            private byte[] endBuffer = new byte[0];

            @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener
            public void onDecibel(int i10) {
                if (builder.getDecibelListener() != null) {
                    builder.getDecibelListener().onDecibel(i10);
                }
            }

            @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener
            public void onError(com.iflytek.sparkchain.core.media.speech.SpeechError speechError) {
                AiHelper.this.isRecord.set(false);
                Log.d("AEE", "record failure " + speechError.toString());
                if (builder.getDecibelListener() != null) {
                    builder.getDecibelListener().onError(speechError.getErrorCode(), "record failure " + speechError.toString());
                }
            }

            @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener
            public void onRecordBuffer(byte[] bArr, int i10, int i11) {
                int i12;
                int i13 = this.index;
                AiRequest.Builder builder3 = builder2;
                if (i13 > 0) {
                    builder3.dataStatus(DataStatus.CONTINUE);
                    i12 = 1;
                } else {
                    builder3.dataStatus(DataStatus.BEGIN);
                    i12 = 0;
                }
                builder2.audio(str2, bArr);
                builder2.param("status", i12);
                AiRequest.Builder builder4 = builder2;
                builder4.desc(AudioConfig.DIR_AUDIO, builder4);
                int iWrite = AiHelper.this.write(builder2.build(), aiHandle);
                if (iWrite == 0) {
                    this.endBuffer = bArr;
                    this.index++;
                    return;
                }
                Log.d("AEE", "write failure " + iWrite + SystemInfoUtil.COMMA + this.index);
                if (builder.getDecibelListener() != null) {
                    builder.getDecibelListener().onError(iWrite, "write failure " + iWrite);
                }
            }

            @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener
            public void onRecordReleased() {
                if (aiHandle == null) {
                    Log.d("AEE", "end failure 8305");
                    if (builder.getDecibelListener() != null) {
                        builder.getDecibelListener().onError(AiHelper.HANDLE_EMPTY, "end failure 8305");
                        return;
                    }
                    return;
                }
                Log.d("AEE", "record onRecordReleased:" + this);
                builder2.dataStatus(DataStatus.END);
                builder2.audio(str2, this.endBuffer);
                builder2.param("status", 2);
                AiRequest.Builder builder3 = builder2;
                builder3.desc(AudioConfig.DIR_AUDIO, builder3);
                int iWrite = AiHelper.this.write(builder2.build(), aiHandle);
                if (iWrite == 0) {
                    Log.v("AEE", "record " + this.index + " write成功:" + this);
                    return;
                }
                Log.d("AEE", "最后一帧 failure " + iWrite);
                if (builder.getDecibelListener() != null) {
                    builder.getDecibelListener().onError(iWrite, "最后一帧 failure " + iWrite);
                }
            }

            @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener
            public void onRecordStarted(boolean z10) {
                Log.d("AEE", "record onRecordStarted:" + this);
            }
        });
        return aiHandle;
    }

    public void registerListener(String str, AiListener aiListener) {
        this.listeners.put(str, aiListener);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    @Deprecated
    public AiHandle record(String str, AiHandle aiHandle, PcmRecorder.Builder builder, String str2, Object obj) {
        return record(str, aiHandle, RecorderHelper.genFrom(builder), str2, obj);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public AiHandle start(String str, AiRequest aiRequest, Object obj) {
        int iGenUsrContextId = genUsrContextId(obj);
        int[] iArrAikitStart = aikitStart(str, aiRequest == null ? -1L : aiRequest.getHandle(), iGenUsrContextId);
        return new AiHandle(iArrAikitStart[0], iArrAikitStart[1], iGenUsrContextId);
    }

    @Override // com.iflytek.sparkchain.core.AiAbilityApi
    public AiHandle start(String str, Object obj) {
        int iGenUsrContextId = genUsrContextId(obj);
        int[] iArrAikitStartNoParam = aikitStartNoParam(str, iGenUsrContextId);
        return new AiHandle(iArrAikitStartNoParam[0], iArrAikitStartNoParam[1], iGenUsrContextId);
    }

    public int end(AIChatHandle aIChatHandle) {
        if (aIChatHandle == null) {
            return HANDLE_EMPTY;
        }
        this.usrContextMap.remove(aIChatHandle.getUsrContextIndex());
        return aikitEndChat(aIChatHandle.getHandleId(), aIChatHandle.getUsrContextIndex());
    }
}
