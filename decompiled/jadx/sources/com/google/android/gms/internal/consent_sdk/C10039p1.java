package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.util.Log;
import android.webkit.WebSettings;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;
import java.util.Scanner;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.p1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10039p1 {

    /* JADX INFO: renamed from: b */
    public final Application f62000b;

    /* JADX INFO: renamed from: c */
    public final C9979m1 f62001c;

    /* JADX INFO: renamed from: d */
    public final Executor f62002d;

    /* JADX INFO: renamed from: e */
    public final boolean f62003e;

    /* JADX INFO: renamed from: f */
    public final AtomicReference f62004f = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: g */
    public final AtomicReference f62005g = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: h */
    public final AtomicReference f62006h = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: i */
    public final AtomicReference f62007i = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: j */
    public final AtomicReference f62008j = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: k */
    public final AtomicReference f62009k = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: l */
    public final AtomicReference f62010l = new AtomicReference(new ArrayDeque());

    /* JADX INFO: renamed from: a */
    public final AtomicReference f61999a = new AtomicReference(null);

    public C10039p1(C9816e c9816e, Application application, Executor executor, C9979m1 c9979m1, boolean z10) {
        this.f62003e = z10;
        this.f62000b = application;
        this.f62001c = c9979m1;
        this.f62002d = executor;
    }

    /* JADX INFO: renamed from: b */
    public final void m59234b(String str) {
        m59245m((Queue) this.f62007i.get(), 10, 11, str);
    }

    /* JADX INFO: renamed from: c */
    public final void m59235c() {
        ((Queue) this.f62007i.get()).add(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: d */
    public final void m59236d(String str) {
        m59245m((Queue) this.f62005g.get(), 4, 5, str);
    }

    /* JADX INFO: renamed from: e */
    public final void m59237e(String str) {
        m59245m((Queue) this.f62006h.get(), 6, 7, str);
    }

    /* JADX INFO: renamed from: f */
    public final void m59238f() {
        ((Queue) this.f62006h.get()).add(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: g */
    public final void m59239g(String str) {
        m59245m((Queue) this.f62004f.get(), 8, 9, str);
    }

    /* JADX INFO: renamed from: h */
    public final void m59240h() {
        ((Queue) this.f62004f.get()).add(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: i */
    public final void m59241i() {
        ((Queue) this.f62008j.get()).add(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: j */
    public final void m59242j() {
        m59245m((Queue) this.f62008j.get(), 3, 2, null);
    }

    /* JADX INFO: renamed from: k */
    public final void m59243k(String str) {
        this.f61999a.set(str);
    }

    /* JADX INFO: renamed from: l */
    public final void m59244l() {
        String str = (String) this.f61999a.get();
        if (str == null) {
            Log.w("UserMessagingPlatform", "Metrics reporting URL is not set yet.");
            return;
        }
        AtomicReference atomicReference = this.f62009k;
        int size = ((Queue) atomicReference.get()).size();
        for (int i10 = 0; i10 < size; i10++) {
            C9886h7 c9886h7 = (C9886h7) ((Queue) atomicReference.get()).poll();
            if (c9886h7 != null) {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URI(str).toURL().openConnection();
                    httpURLConnection.setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent(this.f62000b));
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(30000);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/protobuf");
                    c9886h7.m59174b(httpURLConnection.getOutputStream());
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200 && responseCode != 204) {
                        Log.w("UserMessagingPlatform", "Fail to ping metrics reporting URL: Http error code - " + responseCode + ".\n" + (httpURLConnection.getErrorStream() != null ? new Scanner(httpURLConnection.getErrorStream()).useDelimiter("\\A").next() : null));
                        ((Queue) atomicReference.get()).add(c9886h7);
                    }
                } catch (IOException e10) {
                    Log.w("UserMessagingPlatform", "Fail to ping metrics reporting URL: ".concat(String.valueOf(e10.getMessage())));
                    ((Queue) this.f62009k.get()).add(c9886h7);
                } catch (URISyntaxException e11) {
                    Log.w("UserMessagingPlatform", "Metrics reporting URL " + str + " is not valid: " + e11.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m59245m(Queue queue, int i10, int i11, String str) {
        Long l10 = (Long) queue.poll();
        if (l10 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - l10.longValue();
            if (str != null) {
                i10 = i11;
            }
            AtomicReference atomicReference = this.f62009k;
            ((Queue) atomicReference.get()).add(this.f62001c.m59194a(i10, str, jCurrentTimeMillis));
            if (this.f62003e) {
                ((ArrayDeque) this.f62010l.get()).addAll((Collection) atomicReference.get());
            }
            this.f62002d.execute(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.o1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f61981a.m59244l();
                }
            });
        }
    }
}
