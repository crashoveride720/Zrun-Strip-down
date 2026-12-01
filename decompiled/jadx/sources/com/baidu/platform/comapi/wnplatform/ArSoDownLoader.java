package com.baidu.platform.comapi.wnplatform;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.baidu.p055ar.baidumap.DownloadListener;
import com.baidu.p055ar.baidumap.EglCoreDownloader;

/* JADX INFO: loaded from: classes3.dex */
public class ArSoDownLoader {

    /* JADX INFO: renamed from: b */
    private Context f37983b;

    /* JADX INFO: renamed from: c */
    private EglCoreDownloader f37984c;

    /* JADX INFO: renamed from: e */
    private ISoDownLoadCallBack f37986e;

    /* JADX INFO: renamed from: a */
    private boolean f37982a = false;

    /* JADX INFO: renamed from: d */
    private boolean f37985d = false;

    /* JADX INFO: renamed from: f */
    private Handler f37987f = new Handler() { // from class: com.baidu.platform.comapi.wnplatform.ArSoDownLoader.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                ArSoDownLoader.this.f37982a = true;
                return;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    ArSoDownLoader.this.f37982a = false;
                    ArSoDownLoader.this.f37986e.mo17199b();
                    return;
                }
                return;
            }
            Boolean bool = (Boolean) message.obj;
            ArSoDownLoader.this.f37982a = false;
            if (ArSoDownLoader.this.f37986e == null || !bool.booleanValue()) {
                return;
            }
            ArSoDownLoader.this.f37986e.mo17198a();
        }
    };

    public static class Holder {

        /* JADX INFO: renamed from: a */
        static final ArSoDownLoader f37990a = new ArSoDownLoader();

        private Holder() {
        }
    }

    public interface ISoDownLoadCallBack {
        /* JADX INFO: renamed from: a */
        void mo17198a();

        /* JADX INFO: renamed from: b */
        void mo17199b();
    }

    public class Msg {
    }

    /* JADX INFO: renamed from: a */
    public void m41892a(Context context, ISoDownLoadCallBack iSoDownLoadCallBack) {
        this.f37986e = iSoDownLoadCallBack;
        this.f37983b = context;
        if (context == null || this.f37982a) {
            return;
        }
        if (this.f37984c == null) {
            this.f37984c = EglCoreDownloader.getInstance(context);
        }
        this.f37984c.download(new DownloadListener() { // from class: com.baidu.platform.comapi.wnplatform.ArSoDownLoader.2
            @Override // com.baidu.p055ar.baidumap.DownloadListener
            public void onDownloadComplete(boolean z10) {
                if (ArSoDownLoader.this.f37987f == null || ArSoDownLoader.this.f37983b == null) {
                    return;
                }
                Message message = new Message();
                message.what = 1;
                message.obj = new Boolean(z10);
                ArSoDownLoader.this.f37987f.sendMessage(message);
            }

            @Override // com.baidu.p055ar.baidumap.DownloadListener
            public void onDownloadError(int i10, String str) {
                if (ArSoDownLoader.this.f37987f == null || ArSoDownLoader.this.f37983b == null) {
                    return;
                }
                Message message = new Message();
                message.what = 2;
                message.obj = str;
                ArSoDownLoader.this.f37987f.sendMessage(message);
            }

            @Override // com.baidu.p055ar.baidumap.DownloadListener
            public void onDownloadProcess(int i10) {
            }

            @Override // com.baidu.p055ar.baidumap.DownloadListener
            public void onDownloadStart(boolean z10) {
                if (ArSoDownLoader.this.f37987f != null) {
                    Message message = new Message();
                    message.what = 0;
                    ArSoDownLoader.this.f37987f.sendMessage(message);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static ArSoDownLoader m41888a() {
        return Holder.f37990a;
    }
}
