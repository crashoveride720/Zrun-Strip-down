package org.repackage.p542a.p543a.p544a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: org.repackage.a.a.a.a */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17363a extends IInterface {

    /* JADX INFO: renamed from: org.repackage.a.a.a.a$a */
    public static abstract class a extends Binder implements InterfaceC17363a {

        /* JADX INFO: renamed from: org.repackage.a.a.a.a$a$a, reason: collision with other inner class name */
        public static class C21757a implements InterfaceC17363a {

            /* JADX INFO: renamed from: a */
            public IBinder f88605a;

            public C21757a(IBinder iBinder) {
                this.f88605a = iBinder;
            }

            /* JADX INFO: renamed from: a */
            public String m84817a(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f88605a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f88605a;
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC17363a m84816a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC17363a)) ? new C21757a(iBinder) : (InterfaceC17363a) iInterfaceQueryLocalInterface;
        }
    }
}
