package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.uz */
/* JADX INFO: loaded from: classes4.dex */
public final class C9545uz {

    /* JADX INFO: renamed from: a */
    public final byte[] f58241a;

    /* JADX INFO: renamed from: b */
    public int f58242b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9582vz f58243c;

    public /* synthetic */ C9545uz(C9582vz c9582vz, byte[] bArr, byte[] bArr2) {
        Objects.requireNonNull(c9582vz);
        this.f58243c = c9582vz;
        this.f58241a = bArr;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m56803a() {
        this.f58243c.m57199a().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.tz
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f57465a.m56805c();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final C9545uz m56804b(int i10) {
        this.f58242b = i10;
        return this;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final synchronized void m56805c() {
        try {
            C9582vz c9582vz = this.f58243c;
            if (c9582vz.f58817b) {
                c9582vz.f58816a.mo51500J2(this.f58241a);
                c9582vz.f58816a.mo51497B(0);
                c9582vz.f58816a.mo51501N(this.f58242b);
                c9582vz.f58816a.mo51502n2(null);
                c9582vz.f58816a.mo51498G0();
            }
        } catch (RemoteException e10) {
            C0195o.m903b("Clearcut log failed", e10);
        }
    }
}
