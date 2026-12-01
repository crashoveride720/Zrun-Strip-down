package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new C0473a();
    final Handler mHandler;
    final boolean mLocal;
    InterfaceC0476a mReceiver;

    /* JADX INFO: renamed from: android.support.v4.os.ResultReceiver$a */
    public class C0473a implements Parcelable.Creator<ResultReceiver> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResultReceiver[] newArray(int i10) {
            return new ResultReceiver[i10];
        }
    }

    /* JADX INFO: renamed from: android.support.v4.os.ResultReceiver$b */
    public class BinderC0474b extends InterfaceC0476a.a {
        public BinderC0474b() {
        }

        @Override // android.support.v4.os.InterfaceC0476a
        /* JADX INFO: renamed from: E3 */
        public void mo1746E3(int i10, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.mHandler;
            if (handler != null) {
                handler.post(resultReceiver.new RunnableC0475c(i10, bundle));
            } else {
                resultReceiver.onReceiveResult(i10, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v4.os.ResultReceiver$c */
    public class RunnableC0475c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f1676a;

        /* JADX INFO: renamed from: b */
        public final Bundle f1677b;

        public RunnableC0475c(int i10, Bundle bundle) {
            this.f1676a = i10;
            this.f1677b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.onReceiveResult(this.f1676a, this.f1677b);
        }
    }

    public ResultReceiver(Parcel parcel) {
        this.mLocal = false;
        this.mHandler = null;
        this.mReceiver = InterfaceC0476a.a.m1747P(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void onReceiveResult(int i10, Bundle bundle) {
    }

    public void send(int i10, Bundle bundle) {
        if (this.mLocal) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.post(new RunnableC0475c(i10, bundle));
                return;
            } else {
                onReceiveResult(i10, bundle);
                return;
            }
        }
        InterfaceC0476a interfaceC0476a = this.mReceiver;
        if (interfaceC0476a != null) {
            try {
                interfaceC0476a.mo1746E3(i10, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        synchronized (this) {
            try {
                if (this.mReceiver == null) {
                    this.mReceiver = new BinderC0474b();
                }
                parcel.writeStrongBinder(this.mReceiver.asBinder());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ResultReceiver(Handler handler) {
        this.mLocal = true;
        this.mHandler = handler;
    }
}
