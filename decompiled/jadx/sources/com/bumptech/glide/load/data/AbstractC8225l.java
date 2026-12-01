package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.EnumC8205g;
import java.io.FileNotFoundException;
import java.io.IOException;
import p477m8.EnumC15919a;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.l */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8225l<T> implements InterfaceC8217d<T> {

    /* JADX INFO: renamed from: a */
    public final Uri f39880a;

    /* JADX INFO: renamed from: b */
    public final ContentResolver f39881b;

    /* JADX INFO: renamed from: c */
    public T f39882c;

    public AbstractC8225l(ContentResolver contentResolver, Uri uri) {
        this.f39881b = contentResolver;
        this.f39880a = uri;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: b */
    public void mo43688b() {
        T t10 = this.f39882c;
        if (t10 != null) {
            try {
                mo43684c(t10);
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo43684c(T t10) throws IOException;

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
    public final void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super T> aVar) {
        try {
            T tMo43685f = mo43685f(this.f39880a, this.f39881b);
            this.f39882c = tMo43685f;
            aVar.mo43697f(tMo43685f);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e10);
            }
            aVar.mo43696c(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract T mo43685f(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;
}
