package com.baidu.mapauto.auth.util;

import android.util.Log;
import com.baidu.mapauto.auth.base.InterfaceC3936e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class LogUtil implements InterfaceC3936e {
    private static volatile LogUtil sUtil;
    private Boolean openLog = Boolean.FALSE;
    private final List<WeakReference<InterfaceC3936e>> wrOutput = new ArrayList(10);

    private LogUtil() {
    }

    public static LogUtil getInstance() {
        if (sUtil == null) {
            synchronized (LogUtil.class) {
                try {
                    if (sUtil == null) {
                        sUtil = new LogUtil();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sUtil;
    }

    public void addOutput(InterfaceC3936e interfaceC3936e) {
        this.wrOutput.add(new WeakReference<>(interfaceC3936e));
    }

    @Override // com.baidu.mapauto.auth.base.InterfaceC3936e
    /* JADX INFO: renamed from: e */
    public void mo17296e(String str, String str2) {
        if (this.openLog.booleanValue()) {
            Log.e(str, str2);
            Iterator<WeakReference<InterfaceC3936e>> it = this.wrOutput.iterator();
            while (it.hasNext()) {
                InterfaceC3936e interfaceC3936e = it.next().get();
                if (interfaceC3936e == null) {
                    it.remove();
                } else {
                    interfaceC3936e.mo17296e(str, str2);
                }
            }
        }
    }

    @Override // com.baidu.mapauto.auth.base.InterfaceC3936e
    /* JADX INFO: renamed from: i */
    public void mo17297i(String str, String str2) {
        if (this.openLog.booleanValue()) {
            Log.i(str, str2);
            Iterator<WeakReference<InterfaceC3936e>> it = this.wrOutput.iterator();
            while (it.hasNext()) {
                InterfaceC3936e interfaceC3936e = it.next().get();
                if (interfaceC3936e == null) {
                    it.remove();
                } else {
                    interfaceC3936e.mo17297i(str, str2);
                }
            }
        }
    }

    public void openLog(Boolean bool) {
        this.openLog = Boolean.FALSE;
    }

    public void removeOutput(InterfaceC3936e interfaceC3936e) {
        Iterator<WeakReference<InterfaceC3936e>> it = this.wrOutput.iterator();
        while (it.hasNext()) {
            InterfaceC3936e interfaceC3936e2 = it.next().get();
            if (interfaceC3936e2 == null || interfaceC3936e2 == interfaceC3936e) {
                it.remove();
            }
        }
    }
}
