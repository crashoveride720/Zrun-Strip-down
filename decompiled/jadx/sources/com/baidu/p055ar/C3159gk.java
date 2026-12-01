package com.baidu.p055ar;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.ihttp.IHttpResponse;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.ar.gk */
/* JADX INFO: loaded from: classes.dex */
public class C3159gk implements InterfaceC3156gh {
    private Context mContext;

    /* JADX INFO: renamed from: uM */
    private ConcurrentHashMap<String, a> f15010uM;
    private boolean isDebug = false;

    /* JADX INFO: renamed from: mh */
    private boolean f15009mh = false;

    /* JADX INFO: renamed from: uN */
    private String f15011uN = "";

    /* JADX INFO: renamed from: dm */
    private boolean f15007dm = false;

    /* JADX INFO: renamed from: dn */
    private boolean f15008dn = false;

    /* JADX INFO: renamed from: uO */
    private Thread f15012uO = new Thread(new Runnable() { // from class: com.baidu.ar.gk.2
        @Override // java.lang.Runnable
        public void run() {
            while (!C3159gk.this.f15008dn && !C3159gk.this.f15009mh) {
                if (C3159gk.this.f15010uM.entrySet().size() > 0) {
                    boolean zM13863eF = C3159gk.this.m13863eF();
                    C3159gk c3159gk = C3159gk.this;
                    if (zM13863eF) {
                        c3159gk.m13862eG();
                    } else {
                        c3159gk.f15011uN = "lostConnect";
                    }
                }
            }
        }
    });

    /* JADX INFO: renamed from: com.baidu.ar.gk$a */
    public static class a {

        /* JADX INFO: renamed from: uT */
        String f15018uT;

        /* JADX INFO: renamed from: uU */
        String f15019uU;

        /* JADX INFO: renamed from: uV */
        InterfaceC3157gi f15020uV;
    }

    /* JADX INFO: renamed from: b */
    private void m13858b(final String str, final String str2, final InterfaceC3157gi interfaceC3157gi) {
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        if (iHttpRequestNewRequest != null) {
            iHttpRequestNewRequest.setMethod("GET").setUrl(str).setBody((byte[]) null);
            iHttpRequestNewRequest.enqueue(new InterfaceC3120fa() { // from class: com.baidu.ar.gk.1
                @Override // com.baidu.p055ar.InterfaceC3120fa
                /* JADX INFO: renamed from: a */
                public void mo13235a(IHttpResponse iHttpResponse) {
                    try {
                        File file = new File(str2);
                        file.getParentFile().mkdirs();
                        InputStream stream = iHttpResponse.getStream();
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i10 = stream.read(bArr);
                            if (i10 <= 0) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i10);
                            }
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        stream.close();
                        if (file.exists()) {
                            interfaceC3157gi.mo13839aP(str);
                        }
                    } catch (IOException e10) {
                        e10.printStackTrace();
                        interfaceC3157gi.mo13840aQ(str);
                        C3159gk.this.mo13837a(str, str2, interfaceC3157gi);
                    }
                }

                @Override // com.baidu.p055ar.InterfaceC3120fa
                /* JADX INFO: renamed from: a */
                public void mo13234a(HttpException httpException) {
                    interfaceC3157gi.mo13840aQ(str);
                    C3159gk.this.mo13837a(str, str2, interfaceC3157gi);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eG */
    public void m13862eG() {
        Iterator<Map.Entry<String, a>> it = this.f15010uM.entrySet().iterator();
        while (it.hasNext()) {
            a value = it.next().getValue();
            m13858b(value.f15018uT, value.f15019uU, value.f15020uV);
            it.remove();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3156gh
    /* JADX INFO: renamed from: a */
    public void mo13837a(String str, String str2, InterfaceC3157gi interfaceC3157gi) {
        m13858b(str, str2, interfaceC3157gi);
    }

    /* JADX INFO: renamed from: eF */
    public boolean m13863eF() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.mContext.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            return activeNetworkInfo.isAvailable();
        }
        return false;
    }

    @Override // com.baidu.p055ar.InterfaceC3156gh
    /* JADX INFO: renamed from: h */
    public void mo13838h(Context context) {
        this.mContext = context;
        this.f15010uM = new ConcurrentHashMap<>();
    }

    @Override // com.baidu.p055ar.InterfaceC3156gh
    public void pause() {
        this.f15008dn = true;
        if (this.isDebug) {
            C3264kf.m14458b("OBRDownloader", "OBRDownloader stopAllTask");
        }
        this.f15011uN = "pause";
    }

    @Override // com.baidu.p055ar.InterfaceC3156gh
    public void release() {
        this.f15009mh = true;
        if (this.isDebug) {
            C3264kf.m14459c("OBRModule", "OBRDownloader release");
        }
        this.f15011uN = "release";
        HttpFactory.release();
    }

    @Override // com.baidu.p055ar.InterfaceC3156gh
    public void resume() {
        this.f15007dm = true;
        this.f15008dn = false;
        this.f15009mh = false;
        if ("resume".equals(this.f15011uN)) {
            return;
        }
        if (this.isDebug) {
            C3264kf.m14458b("OBRDownloader", "OBRDownloader resumeAllTask");
        }
        this.f15011uN = "resume";
    }

    @Override // com.baidu.p055ar.InterfaceC3156gh
    public void setDebug(boolean z10) {
        this.isDebug = z10;
    }
}
