package com.umeng.logsdk;

import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.cache.CacheManager;
import com.efs.sdk.base.core.cache.IFileFilter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class UploadFileFilterCodeLog implements IFileFilter {

    /* JADX INFO: renamed from: a */
    private ULogConfigManager f68646a;

    /* JADX INFO: renamed from: b */
    private C12020b f68647b;

    /* JADX INFO: renamed from: c */
    private String f68648c;

    /* JADX INFO: renamed from: e */
    private String f68650e;

    /* JADX INFO: renamed from: g */
    private long f68652g;

    /* JADX INFO: renamed from: h */
    private long f68653h;

    /* JADX INFO: renamed from: d */
    private int f68649d = -1;

    /* JADX INFO: renamed from: f */
    private int f68651f = -1;

    /* JADX INFO: renamed from: a */
    private void m66031a() {
        Log.m44029i("UploadFileFilterCodeLog", "reset task.");
        this.f68647b = null;
        this.f68648c = null;
        this.f68649d = -1;
        this.f68650e = null;
        this.f68651f = -1;
        this.f68652g = 0L;
        this.f68653h = 0L;
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public boolean filter(File file) {
        StringBuilder sb2;
        String string;
        StringBuilder sb3;
        List<C12020b> taskList;
        if (this.f68647b == null) {
            ULogConfigManager uLogConfigManager = ULogManager.getULogConfigManager();
            this.f68646a = uLogConfigManager;
            if (uLogConfigManager != null && (taskList = uLogConfigManager.getTaskList()) != null && !taskList.isEmpty()) {
                for (int i10 = 0; i10 < taskList.size(); i10++) {
                    C12020b c12020b = taskList.get(i10);
                    this.f68647b = c12020b;
                    if (c12020b != null) {
                        int i11 = c12020b.f68672b;
                        this.f68649d = i11;
                        if (i11 == 0) {
                            this.f68648c = c12020b.f68671a;
                            this.f68650e = c12020b.f68674d;
                            this.f68651f = c12020b.f68673c;
                            this.f68652g = c12020b.f68675e;
                            this.f68653h = c12020b.f68676f;
                            break;
                        }
                        m66031a();
                    }
                }
            }
        }
        if (this.f68647b != null && this.f68649d == 0) {
            Log.m44029i("UploadFileFilterCodeLog", this.f68648c + ", " + this.f68650e + ", " + this.f68651f + ", " + this.f68652g + ", " + this.f68653h);
            String name = file.getName();
            LogDto logDtoCreateLogDtoByName = (TextUtils.isEmpty(name) || !name.startsWith(Constants.LOG_TYPE_CODELOGPERF)) ? FileUtil.createLogDtoByName(name) : FileUtil.createCodeLogDtoByName(name);
            if (logDtoCreateLogDtoByName == null) {
                CacheManager.getInstance().onChangeDtoError(file);
                return true;
            }
            long beginTime = logDtoCreateLogDtoByName.getBeginTime();
            logDtoCreateLogDtoByName.getEndTime();
            String did = logDtoCreateLogDtoByName.getDid();
            String uid = logDtoCreateLogDtoByName.getUid();
            if (beginTime >= this.f68652g && beginTime <= this.f68653h) {
                Log.m44029i("UploadFileFilterCodeLog", "task target type is " + this.f68651f);
                int i12 = this.f68651f;
                if (i12 == 1) {
                    if (TextUtils.isEmpty(this.f68650e) || TextUtils.isEmpty(did) || !this.f68650e.equals(did)) {
                        string = "taskTarget is " + this.f68650e + ", did is " + did;
                        Log.m44029i("UploadFileFilterCodeLog", string);
                    } else {
                        sb3 = new StringBuilder("task is ");
                    }
                } else if (i12 == 0) {
                    if (TextUtils.isEmpty(this.f68650e) || TextUtils.isEmpty(uid) || !this.f68650e.equals(uid)) {
                        sb2 = new StringBuilder("taskTarget is ");
                        sb2.append(this.f68650e);
                        sb2.append(", uid is ");
                        sb2.append(uid);
                    } else {
                        sb3 = new StringBuilder("task is ");
                    }
                }
                sb3.append(this.f68648c);
                sb3.append(", target is ");
                sb3.append(this.f68650e);
                sb3.append(", file time is ");
                sb3.append(beginTime);
                Log.m44029i("UploadFileFilterCodeLog", sb3.toString());
                return false;
            }
            sb2 = new StringBuilder("time is ");
            sb2.append(beginTime >= this.f68652g);
            sb2.append(", is ");
            sb2.append(beginTime <= this.f68653h);
            string = sb2.toString();
            Log.m44029i("UploadFileFilterCodeLog", string);
        }
        return true;
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public void finish() {
        ULogConfigManager uLogConfigManager;
        Log.m44029i("UploadFileFilterCodeLog", "clear task.");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.m44029i("UploadFileFilterCodeLog", "taskEndTime is " + this.f68653h + ", current time is " + jCurrentTimeMillis);
        if (this.f68653h > jCurrentTimeMillis) {
            Log.m44029i("UploadFileFilterCodeLog", "future task. not remove.");
            uLogConfigManager = this.f68646a;
            if (uLogConfigManager != null) {
                uLogConfigManager.removeTask(this.f68647b);
            }
        } else {
            ULogConfigManager uLogConfigManager2 = this.f68646a;
            if (uLogConfigManager2 != null) {
                uLogConfigManager2.reMoveTaskFroSP(this.f68648c);
                uLogConfigManager = this.f68646a;
                uLogConfigManager.removeTask(this.f68647b);
            }
        }
        m66031a();
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public boolean hasTask() {
        List<C12020b> taskList;
        ULogConfigManager uLogConfigManager = ULogManager.getULogConfigManager();
        if (uLogConfigManager != null && (taskList = uLogConfigManager.getTaskList()) != null && !taskList.isEmpty()) {
            for (int i10 = 0; i10 < taskList.size(); i10++) {
                C12020b c12020b = taskList.get(i10);
                if (c12020b != null && c12020b.f68672b == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.efs.sdk.base.core.cache.IFileFilter
    public void finish(boolean z10, boolean z11) {
    }
}
