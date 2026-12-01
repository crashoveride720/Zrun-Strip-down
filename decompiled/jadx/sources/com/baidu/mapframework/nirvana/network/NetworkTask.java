package com.baidu.mapframework.nirvana.network;

import com.baidu.mapframework.nirvana.NirvanaTask;
import org.apache.http.client.methods.HttpUriRequest;

/* JADX INFO: loaded from: classes2.dex */
public final class NetworkTask extends NirvanaTask {

    /* JADX INFO: renamed from: c */
    Runnable f20185c;

    public NetworkTask(String str, HttpUriRequest httpUriRequest, IResponseHandler iResponseHandler, Runnable runnable) {
        this.f20185c = runnable;
    }
}
