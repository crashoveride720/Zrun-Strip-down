package com.baidu.mapframework.nirvana.assets;

import com.baidu.mapframework.nirvana.ExceptionCallback;
import com.baidu.mapframework.nirvana.NirvanaFramework;
import com.baidu.mapframework.nirvana.Utils;
import com.baidu.mapframework.nirvana.module.Module;
import com.baidu.mapframework.nirvana.monitor.RecordType;
import com.baidu.mapframework.nirvana.schedule.ScheduleConfig;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class AssetsManager {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m17389b(AssetsTask assetsTask) {
        NirvanaFramework.getMonitor().markFinish(assetsTask);
    }

    public static void open(Module module, final AssetsTask assetsTask, ScheduleConfig scheduleConfig) {
        if (Utils.executeParamCheck(module, assetsTask, scheduleConfig)) {
            NirvanaFramework.getMonitor().markSubmit(RecordType.ASSETS, assetsTask, module, scheduleConfig);
            NirvanaFramework.getMonitor().markRunning(assetsTask);
            try {
                final InputStream inputStreamOpen = assetsTask.m17392b().getAssets().open(assetsTask.m17393c(), assetsTask.m17390a());
                assetsTask.m17391a(new InputStream() { // from class: com.baidu.mapframework.nirvana.assets.AssetsManager.1
                    @Override // java.io.InputStream
                    public int available() throws IOException {
                        return inputStreamOpen.available();
                    }

                    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                        AssetsManager.m17389b(assetsTask);
                        inputStreamOpen.close();
                    }

                    @Override // java.io.InputStream
                    public void mark(int i10) {
                        inputStreamOpen.mark(i10);
                    }

                    @Override // java.io.InputStream
                    public boolean markSupported() {
                        return inputStreamOpen.markSupported();
                    }

                    @Override // java.io.InputStream
                    public int read(byte[] bArr) throws IOException {
                        return inputStreamOpen.read(bArr);
                    }

                    @Override // java.io.InputStream
                    public synchronized void reset() throws IOException {
                        inputStreamOpen.reset();
                    }

                    @Override // java.io.InputStream
                    public long skip(long j10) throws IOException {
                        return inputStreamOpen.skip(j10);
                    }

                    @Override // java.io.InputStream
                    public int read(byte[] bArr, int i10, int i11) throws IOException {
                        return inputStreamOpen.read(bArr, i10, i11);
                    }

                    @Override // java.io.InputStream
                    public int read() throws IOException {
                        return inputStreamOpen.read();
                    }
                });
            } catch (Exception e10) {
                ExceptionCallback exceptionCallback = assetsTask.getExceptionCallback();
                if (exceptionCallback != null) {
                    exceptionCallback.onException(e10);
                } else {
                    NirvanaFramework.onUncaughtException("AssetsManager", e10);
                }
            }
        }
    }
}
