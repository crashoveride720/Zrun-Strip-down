package com.jieli.jl_rcsp.task;

import android.content.Context;
import android.net.Uri;
import com.baidu.p057b.C3582i;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.util.JLFileIOUtil;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class UriTransferTask extends TransferTask {

    /* JADX INFO: renamed from: g */
    public final Context f65173g;

    /* JADX INFO: renamed from: h */
    public final String f65174h;

    /* JADX INFO: renamed from: i */
    public final String f65175i;

    public UriTransferTask(Context context, RcspOpImpl rcspOpImpl, String str, String str2, TransferTask.Param param) {
        super(rcspOpImpl, "", param);
        if (context == null) {
            C3582i.m15514a("Context can not be null.");
            throw null;
        }
        setPath(context.getExternalCacheDir() + File.separator + str2);
        this.f65174h = str;
        this.f65175i = str2;
        this.f65173g = context;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m62607n() {
        try {
            InputStream inputStreamOpenInputStream = this.f65173g.getContentResolver().openInputStream(Uri.parse(this.f65174h));
            JLFileIOUtil.isToFile(getPath(), inputStreamOpenInputStream);
            inputStreamOpenInputStream.close();
            if (isRun()) {
                return;
            }
            super.start();
        } catch (IOException e10) {
            e10.printStackTrace();
            onError(4097, "Failed to read file . uri = " + this.f65174h);
        }
    }

    @Override // com.jieli.jl_rcsp.task.TransferTask
    public void release() {
        super.release();
        File file = new File(getPath());
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // com.jieli.jl_rcsp.task.TransferTask, com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (new File(getPath()).exists()) {
            super.start();
        } else {
            new Thread(new Runnable() { // from class: com.jieli.jl_rcsp.task.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f65230a.m62607n();
                }
            }).start();
        }
    }
}
