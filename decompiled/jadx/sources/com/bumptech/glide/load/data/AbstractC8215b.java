package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.EnumC8205g;
import java.io.IOException;
import p477m8.EnumC15919a;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8215b<T> implements InterfaceC8217d<T> {

    /* JADX INFO: renamed from: a */
    public final String f39856a;

    /* JADX INFO: renamed from: b */
    public final AssetManager f39857b;

    /* JADX INFO: renamed from: c */
    public T f39858c;

    public AbstractC8215b(AssetManager assetManager, String str) {
        this.f39857b = assetManager;
        this.f39856a = str;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: b */
    public void mo43688b() {
        T t10 = this.f39858c;
        if (t10 == null) {
            return;
        }
        try {
            mo43689c(t10);
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo43689c(T t10) throws IOException;

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: d */
    public EnumC15919a mo43690d() {
        return EnumC15919a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: e */
    public void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super T> aVar) {
        try {
            T tMo43692f = mo43692f(this.f39857b, this.f39856a);
            this.f39858c = tMo43692f;
            aVar.mo43697f(tMo43692f);
        } catch (IOException e10) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e10);
            }
            aVar.mo43696c(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract T mo43692f(AssetManager assetManager, String str) throws IOException;
}
