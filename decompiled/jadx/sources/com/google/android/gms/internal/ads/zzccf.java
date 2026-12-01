package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p657ud.C19070s;
import p781zd.C21183m1;
import pe.C17456b;
import se.C18472k;

/* JADX INFO: loaded from: classes4.dex */
public final class zzccf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzccf> CREATOR = new am0();
    ParcelFileDescriptor zza;
    private Parcelable zzb = null;
    private boolean zzc = true;

    public zzccf(ParcelFileDescriptor parcelFileDescriptor) {
        this.zza = parcelFileDescriptor;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        final ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream;
        if (this.zza == null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                this.zzb.writeToParcel(parcelObtain, 0);
                final byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                ParcelFileDescriptor parcelFileDescriptor = null;
                try {
                    ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                    autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptorArrCreatePipe[1]);
                    try {
                        kq0.f51517a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zl0
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() throws Throwable {
                                Parcelable.Creator<zzccf> creator = zzccf.CREATOR;
                                byte[] bArr = bArrMarshall;
                                OutputStream outputStream = autoCloseOutputStream;
                                DataOutputStream dataOutputStream = null;
                                try {
                                    try {
                                        DataOutputStream dataOutputStream2 = new DataOutputStream(outputStream);
                                        try {
                                            dataOutputStream2.writeInt(bArr.length);
                                            dataOutputStream2.write(bArr);
                                            C18472k.m89649a(dataOutputStream2);
                                        } catch (IOException e10) {
                                            e = e10;
                                            dataOutputStream = dataOutputStream2;
                                            int i11 = C21183m1.f102850b;
                                            C0195o.m905d("Error transporting the ad response", e);
                                            C19070s.m92446l().m57511l(e, "LargeParcelTeleporter.pipeData.1");
                                            if (dataOutputStream == null) {
                                                C18472k.m89649a(outputStream);
                                            } else {
                                                C18472k.m89649a(dataOutputStream);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            dataOutputStream = dataOutputStream2;
                                            if (dataOutputStream == null) {
                                                C18472k.m89649a(outputStream);
                                            } else {
                                                C18472k.m89649a(dataOutputStream);
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e11) {
                                        e = e11;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        });
                        parcelFileDescriptor = parcelFileDescriptorArrCreatePipe[0];
                    } catch (IOException e10) {
                        e = e10;
                        int i11 = C21183m1.f102850b;
                        C0195o.m905d("Error transporting the ad response", e);
                        C19070s.m92446l().m57511l(e, "LargeParcelTeleporter.pipeData.2");
                        C18472k.m89649a(autoCloseOutputStream);
                    }
                } catch (IOException e11) {
                    e = e11;
                    autoCloseOutputStream = null;
                }
                this.zza = parcelFileDescriptor;
            } catch (Throwable th2) {
                parcelObtain.recycle();
                throw th2;
            }
        }
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85401x(parcel, 2, this.zza, i10, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final SafeParcelable zza(Parcelable.Creator creator) {
        if (this.zzc) {
            if (this.zza == null) {
                int i10 = C21183m1.f102850b;
                C0195o.m904c("File descriptor is empty, returning null.");
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(this.zza));
            try {
                try {
                    int i11 = dataInputStream.readInt();
                    byte[] bArr = new byte[i11];
                    dataInputStream.readFully(bArr, 0, i11);
                    C18472k.m89649a(dataInputStream);
                    Parcel parcelObtain = Parcel.obtain();
                    try {
                        parcelObtain.unmarshall(bArr, 0, i11);
                        parcelObtain.setDataPosition(0);
                        this.zzb = (Parcelable) creator.createFromParcel(parcelObtain);
                        parcelObtain.recycle();
                        this.zzc = false;
                    } catch (Throwable th2) {
                        parcelObtain.recycle();
                        throw th2;
                    }
                } catch (IOException e10) {
                    int i12 = C21183m1.f102850b;
                    C0195o.m905d("Could not read from parcel file descriptor", e10);
                    C18472k.m89649a(dataInputStream);
                    return null;
                }
            } catch (Throwable th3) {
                C18472k.m89649a(dataInputStream);
                throw th3;
            }
        }
        return (SafeParcelable) this.zzb;
    }
}
