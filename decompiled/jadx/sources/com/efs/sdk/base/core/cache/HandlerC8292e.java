package com.efs.sdk.base.core.cache;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.config.remote.C8296b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p241c.p242a.C8279c;
import com.efs.sdk.base.core.p241c.p242a.C8280d;
import com.efs.sdk.base.core.p244d.C8306f;
import com.efs.sdk.base.core.util.C8311a;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.C8318a;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.efs.sdk.base.core.cache.e */
/* JADX INFO: loaded from: classes3.dex */
public final class HandlerC8292e extends Handler implements InterfaceC8291d {

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap<String, a> f40123a;

    /* JADX INFO: renamed from: b */
    private C8280d f40124b;

    /* JADX INFO: renamed from: c */
    private C8279c f40125c;

    /* JADX INFO: renamed from: com.efs.sdk.base.core.cache.e$a */
    public static class a extends FileOutputStream {

        /* JADX INFO: renamed from: a */
        long f40126a;

        /* JADX INFO: renamed from: b */
        File f40127b;

        public a(File file) {
            super(file);
            this.f40127b = file;
            this.f40126a = System.currentTimeMillis();
        }
    }

    public HandlerC8292e() {
        super(C8318a.f40248a.getLooper());
        this.f40123a = new ConcurrentHashMap<>();
        this.f40124b = new C8280d();
        this.f40125c = new C8279c();
    }

    /* JADX INFO: renamed from: b */
    private a m43965b(LogDto logDto) {
        File file;
        a aVar;
        Throwable th2;
        if (this.f40123a.containsKey(logDto.getLogType())) {
            return this.f40123a.get(logDto.getLogType());
        }
        if (Constants.LOG_TYPE_CODELOGPERF.equals(logDto.getLogType())) {
            file = new File(C8311a.m44048g(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), FileUtil.getCodelogFileName(logDto));
        } else {
            file = new File(C8311a.m44047f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), FileUtil.getFileName(logDto));
        }
        try {
            aVar = new a(file);
            try {
                a aVarPutIfAbsent = this.f40123a.putIfAbsent(logDto.getLogType(), aVar);
                if (aVarPutIfAbsent != null) {
                    FileUtil.safeClose(aVar);
                    FileUtil.delete(file);
                    return aVarPutIfAbsent;
                }
                if (Constants.LOG_TYPE_CODELOGPERF.equals(logDto.getLogType())) {
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = logDto.getLogType();
                    messageObtain.what = 1;
                    sendMessage(messageObtain);
                } else {
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.obj = logDto.getLogType();
                    messageObtain2.what = 1;
                    sendMessageDelayed(messageObtain2, m43964b(logDto.getLogType()));
                }
                if (!"wa".equalsIgnoreCase(logDto.getLogType())) {
                    C8306f.a.f40205a.f40203c.m44009b();
                }
                return aVar;
            } catch (Throwable th3) {
                th2 = th3;
                th2.printStackTrace();
            }
        } catch (Throwable th4) {
            aVar = null;
            th2 = th4;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m43966c(String str) {
        a aVar;
        if (this.f40123a.containsKey(str) && (aVar = this.f40123a.get(str)) != null) {
            try {
                aVar.flush();
                FileUtil.safeClose(aVar);
                Log.m44029i("RecordLogCacheProcessor", "save file, type is ".concat(String.valueOf(str)));
                mo43960a(aVar.f40127b);
                this.f40123a.remove(str);
                if ("wa".equalsIgnoreCase(str)) {
                    return;
                }
                C8306f.a.f40205a.f40203c.m44010c();
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                } finally {
                    this.f40123a.remove(str);
                    if (!"wa".equalsIgnoreCase(str)) {
                        C8306f.a.f40205a.f40203c.m44010c();
                    }
                }
            }
        }
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC8291d
    /* JADX INFO: renamed from: a */
    public final void mo43960a(File file) {
        String fileName;
        File fileM44049h;
        String name = file.getName();
        LogDto logDtoCreateLogDtoByName = (TextUtils.isEmpty(name) || !name.startsWith(Constants.LOG_TYPE_CODELOGPERF)) ? FileUtil.createLogDtoByName(name) : FileUtil.createCodeLogDtoByName(name);
        if (logDtoCreateLogDtoByName == null) {
            CacheManager.getInstance().onChangeDtoError(file);
            return;
        }
        if (!m43963a(logDtoCreateLogDtoByName, file) || logDtoCreateLogDtoByName.getData() == null || logDtoCreateLogDtoByName.getData().length <= 0) {
            CacheManager.getInstance().onChangeDtoError(file);
            return;
        }
        if (Constants.LOG_TYPE_CODELOGPERF.equals(logDtoCreateLogDtoByName.getLogType())) {
            fileName = FileUtil.getCodelogFileName(logDtoCreateLogDtoByName);
            fileM44049h = C8311a.m44050i(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        } else {
            fileName = FileUtil.getFileName(logDtoCreateLogDtoByName);
            fileM44049h = C8311a.m44049h(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        }
        File file2 = new File(fileM44049h, fileName);
        Log.m44029i("RecordLogCacheProcessor", "upload file, name is ".concat(String.valueOf(name)));
        FileUtil.write(file2, logDtoCreateLogDtoByName.getData());
        FileUtil.delete(file);
    }

    /* JADX INFO: Removed unreachable split cross block B:29:0x0093 */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 0) {
            if (i10 != 1) {
                return;
            }
            Object obj = message.obj;
            if (obj instanceof String) {
                m43966c(obj.toString());
                return;
            }
            return;
        }
        LogDto logDto = (LogDto) message.obj;
        for (int i11 = 0; i11 < 3; i11++) {
            try {
                a aVarM43965b = m43965b(logDto);
                if (aVarM43965b == null) {
                    Log.m44037w("efs.cache", "writer is null for type " + logDto.getLogType());
                    return;
                }
                if (aVarM43965b.getChannel().position() + ((long) logDto.getData().length) > 819200) {
                    m43966c(logDto.getLogType());
                    aVarM43965b = m43965b(logDto);
                    if (aVarM43965b == null) {
                        Log.m44037w("efs.cache", "writer is null for type " + logDto.getLogType());
                        return;
                    }
                }
                aVarM43965b.write(EncodeUtil.base64Encode(logDto.getData()));
                aVarM43965b.write("\n".getBytes());
                return;
            } catch (Throwable th2) {
                Log.m44026e("efs.cache", "cache file error", th2);
            }
        }
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC8291d
    /* JADX INFO: renamed from: a */
    public final boolean mo43962a(File file, LogDto logDto) {
        if (!logDto.isCp()) {
            mo43960a(file);
            return false;
        }
        if (!file.exists()) {
            return false;
        }
        logDto.setFile(file);
        logDto.setSendImediately(true);
        logDto.setLogBodyType(1);
        return true;
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC8291d
    /* JADX INFO: renamed from: a */
    public final void mo43961a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = str;
        messageObtain.what = 1;
        sendMessage(messageObtain);
    }

    @Override // com.efs.sdk.base.core.cache.InterfaceC8291d
    /* JADX INFO: renamed from: a */
    public final void mo43959a(LogDto logDto) {
        Message messageObtain = Message.obtain();
        messageObtain.obj = logDto;
        messageObtain.what = 0;
        sendMessage(messageObtain);
    }

    /* JADX INFO: renamed from: a */
    private boolean m43963a(LogDto logDto, File file) {
        BufferedReader bufferedReader;
        StringBuilder sb2 = new StringBuilder();
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader2);
                try {
                    for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                        String strBase64DecodeToStr = EncodeUtil.base64DecodeToStr(line.getBytes());
                        if (!TextUtils.isEmpty(strBase64DecodeToStr)) {
                            sb2.append(strBase64DecodeToStr);
                            sb2.append("\n");
                        }
                    }
                    logDto.setData(sb2.toString().getBytes());
                    logDto.setSendImediately(true);
                    this.f40125c.mo43947a(logDto);
                    logDto.setFile(file);
                    FileUtil.safeClose(bufferedReader);
                    FileUtil.safeClose(fileReader2);
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    fileReader = fileReader2;
                    try {
                        Log.m44026e("efs.cache", "local decode error", th);
                        return false;
                    } finally {
                        FileUtil.safeClose(bufferedReader);
                        FileUtil.safeClose(fileReader);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static long m43964b(String str) {
        Map<String, String> mapM43995c = C8296b.m43978a().m43995c();
        String strConcat = "record_accumulation_time_".concat(String.valueOf(str));
        if (!mapM43995c.containsKey(strConcat)) {
            return 60000L;
        }
        String str2 = mapM43995c.get(strConcat);
        if (TextUtils.isEmpty(str2)) {
            return 60000L;
        }
        try {
            return Math.max(Long.parseLong(str2) * 1000, 1000L);
        } catch (Throwable th2) {
            Log.m44026e("efs.cache", "get cache interval error", th2);
            return 60000L;
        }
    }
}
