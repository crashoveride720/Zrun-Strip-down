package com.efs.sdk.base.core.config;

import android.content.Context;
import android.os.Message;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.efs.sdk.base.observer.IEfsReporterObserver;
import com.efs.sdk.base.processor.action.ILogEncryptAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class GlobalEnvStruct {

    /* JADX INFO: renamed from: a */
    private String f40128a;

    /* JADX INFO: renamed from: b */
    private String f40129b;

    /* JADX INFO: renamed from: i */
    private String f40136i;
    public Context mAppContext;

    /* JADX INFO: renamed from: q */
    private ILogEncryptAction f40144q;

    /* JADX INFO: renamed from: c */
    private boolean f40130c = true;

    /* JADX INFO: renamed from: d */
    private boolean f40131d = false;

    /* JADX INFO: renamed from: e */
    private boolean f40132e = true;

    /* JADX INFO: renamed from: f */
    private boolean f40133f = false;

    /* JADX INFO: renamed from: g */
    private Boolean f40134g = null;

    /* JADX INFO: renamed from: h */
    private boolean f40135h = false;

    /* JADX INFO: renamed from: j */
    private String f40137j = "";

    /* JADX INFO: renamed from: k */
    private String f40138k = "";

    /* JADX INFO: renamed from: l */
    private boolean f40139l = false;

    /* JADX INFO: renamed from: m */
    private boolean f40140m = false;
    public long configRefreshDelayMills = 5000;

    /* JADX INFO: renamed from: n */
    private long f40141n = 10000;

    /* JADX INFO: renamed from: o */
    private long f40142o = 10000;

    /* JADX INFO: renamed from: p */
    private Map<String, String> f40143p = new HashMap(5);

    /* JADX INFO: renamed from: r */
    private ConcurrentHashMap<Integer, List<ValueCallback<Pair<Message, Message>>>> f40145r = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: s */
    private List<IEfsReporterObserver> f40146s = new ArrayList(5);

    public void addConfigObserver(IEfsReporterObserver iEfsReporterObserver) {
        if (this.f40146s.contains(iEfsReporterObserver)) {
            return;
        }
        this.f40146s.add(iEfsReporterObserver);
    }

    public void addPublicParams(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        HashMap map2 = new HashMap(this.f40143p);
        map2.putAll(map);
        this.f40143p = map2;
    }

    public String getAppid() {
        return this.f40128a;
    }

    public List<ValueCallback<Pair<Message, Message>>> getCallback(int i10) {
        return (!this.f40145r.containsKey(Integer.valueOf(i10)) || this.f40145r.get(Integer.valueOf(i10)) == null) ? Collections.EMPTY_LIST : this.f40145r.get(Integer.valueOf(i10));
    }

    public List<IEfsReporterObserver> getEfsReporterObservers() {
        return this.f40146s;
    }

    public String getLogDid() {
        return this.f40138k;
    }

    public ILogEncryptAction getLogEncryptAction() {
        return this.f40144q;
    }

    public long getLogSendDelayMills() {
        return this.f40141n;
    }

    public long getLogSendIntervalMills() {
        return this.f40142o;
    }

    public String getLogUid() {
        return this.f40137j;
    }

    public Map<String, String> getPublicParamMap() {
        Map<String, String> map = this.f40143p;
        return map == null ? Collections.EMPTY_MAP : map;
    }

    public String getSecret() {
        return this.f40129b;
    }

    public String getUid() {
        return this.f40136i;
    }

    public boolean isDebug() {
        return this.f40133f;
    }

    public boolean isEnablePaBackup() {
        return this.f40131d;
    }

    public boolean isEnableSendLog() {
        return this.f40132e;
    }

    public boolean isEnableWaStat() {
        return this.f40130c;
    }

    public boolean isIntl() {
        return this.f40140m;
    }

    public boolean isOpenCodeLog() {
        return this.f40139l;
    }

    public boolean isPrintLogDetail() {
        return this.f40135h;
    }

    public void registerCallback(int i10, ValueCallback<Pair<Message, Message>> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        List<ValueCallback<Pair<Message, Message>>> linkedList = this.f40145r.get(Integer.valueOf(i10));
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.f40145r.putIfAbsent(Integer.valueOf(i10), linkedList);
        }
        linkedList.add(valueCallback);
    }

    public void setAppid(String str) {
        this.f40128a = str;
    }

    public void setDebug(boolean z10) {
        this.f40133f = z10;
    }

    public void setEnablePaBackup(boolean z10) {
        this.f40131d = z10;
    }

    public void setEnableSendLog(boolean z10) {
        this.f40132e = z10;
    }

    public void setEnableWaStat(boolean z10) {
        this.f40130c = z10;
    }

    public void setIsIntl(boolean z10) {
        this.f40140m = z10;
    }

    public void setLogDid(String str) {
        this.f40138k = str;
    }

    public void setLogEncryptAction(ILogEncryptAction iLogEncryptAction) {
        this.f40144q = iLogEncryptAction;
    }

    public void setLogUid(String str) {
        this.f40137j = str;
    }

    public void setOpenCodeLog(boolean z10) {
        this.f40139l = z10;
    }

    public void setPrintLogDetail(boolean z10) {
        this.f40135h = z10;
    }

    public void setSecret(String str) {
        this.f40129b = str;
    }

    public void setUid(String str) {
        this.f40136i = str;
    }
}
