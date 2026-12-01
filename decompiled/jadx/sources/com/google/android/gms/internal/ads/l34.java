package com.google.android.gms.internal.ads;

import android.os.IBinder;
import com.baidu.p057b.C3582i;
import com.qix.library.command.CommandCode;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class l34 extends n44 {

    /* JADX INFO: renamed from: a */
    public IBinder f51798a;

    /* JADX INFO: renamed from: b */
    public String f51799b;

    /* JADX INFO: renamed from: c */
    public int f51800c;

    /* JADX INFO: renamed from: d */
    public float f51801d;

    /* JADX INFO: renamed from: e */
    public int f51802e;

    /* JADX INFO: renamed from: f */
    public String f51803f;

    /* JADX INFO: renamed from: g */
    public byte f51804g;

    @Override // com.google.android.gms.internal.ads.n44
    /* JADX INFO: renamed from: a */
    public final n44 mo52132a(IBinder iBinder) {
        if (iBinder != null) {
            this.f51798a = iBinder;
            return this;
        }
        C3582i.m15514a("Null windowToken");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.n44
    /* JADX INFO: renamed from: b */
    public final n44 mo52133b(String str) {
        this.f51799b = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.n44
    /* JADX INFO: renamed from: c */
    public final n44 mo52134c(int i10) {
        this.f51800c = i10;
        this.f51804g = (byte) (this.f51804g | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.n44
    /* JADX INFO: renamed from: d */
    public final n44 mo52135d(float f10) {
        this.f51801d = f10;
        this.f51804g = (byte) (this.f51804g | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.n44
    /* JADX INFO: renamed from: e */
    public final n44 mo52136e(int i10) {
        this.f51804g = (byte) (this.f51804g | 4);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.n44
    /* JADX INFO: renamed from: f */
    public final n44 mo52137f(int i10) {
        this.f51804g = (byte) (this.f51804g | 8);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.n44
    /* JADX INFO: renamed from: g */
    public final n44 mo52138g(int i10) {
        this.f51804g = (byte) (this.f51804g | 16);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.n44
    /* JADX INFO: renamed from: h */
    public final n44 mo52139h(int i10) {
        this.f51802e = i10;
        this.f51804g = (byte) (this.f51804g | CommandCode.COMMAND_SET_REAL_SYNCH);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.n44
    /* JADX INFO: renamed from: i */
    public final n44 mo52140i(String str) {
        this.f51803f = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.n44
    /* JADX INFO: renamed from: j */
    public final o44 mo52141j() {
        IBinder iBinder;
        if (this.f51804g == 63 && (iBinder = this.f51798a) != null) {
            return new m34(iBinder, this.f51799b, this.f51800c, this.f51801d, 0, 0, 0, null, this.f51802e, null, this.f51803f, null, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f51798a == null) {
            sb2.append(" windowToken");
        }
        if ((this.f51804g & 1) == 0) {
            sb2.append(" layoutGravity");
        }
        if ((this.f51804g & 2) == 0) {
            sb2.append(" layoutVerticalMargin");
        }
        if ((this.f51804g & 4) == 0) {
            sb2.append(" displayMode");
        }
        if ((this.f51804g & 8) == 0) {
            sb2.append(" triggerMode");
        }
        if ((this.f51804g & 16) == 0) {
            sb2.append(" theme");
        }
        if ((this.f51804g & CommandCode.COMMAND_SET_REAL_SYNCH) == 0) {
            sb2.append(" windowWidthPx");
        }
        C18248r0.m88772a("Missing required properties:".concat(sb2.toString()));
        return null;
    }
}
