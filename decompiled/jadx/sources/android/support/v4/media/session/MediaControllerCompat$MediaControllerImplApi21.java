package android.support.v4.media.session;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import p382i1.C14443i;
import p634t5.C18690a;

/* JADX INFO: loaded from: classes.dex */
public class MediaControllerCompat$MediaControllerImplApi21 {

    /* JADX INFO: renamed from: a */
    public final Object f1657a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC0471c> f1658b;

    /* JADX INFO: renamed from: c */
    public HashMap<AbstractC0471c, BinderC0459a> f1659c;

    /* JADX INFO: renamed from: d */
    public final MediaSessionCompat.Token f1660d;

    public static class ExtraBinderRequestResultReceiver extends ResultReceiver {

        /* JADX INFO: renamed from: a */
        public WeakReference<MediaControllerCompat$MediaControllerImplApi21> f1661a;

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i10, Bundle bundle) {
            MediaControllerCompat$MediaControllerImplApi21 mediaControllerCompat$MediaControllerImplApi21 = this.f1661a.get();
            if (mediaControllerCompat$MediaControllerImplApi21 == null || bundle == null) {
                return;
            }
            synchronized (mediaControllerCompat$MediaControllerImplApi21.f1657a) {
                mediaControllerCompat$MediaControllerImplApi21.f1660d.setExtraBinder(InterfaceC0470b.a.m1733P(C14443i.m75416a(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                mediaControllerCompat$MediaControllerImplApi21.f1660d.setSession2Token(C18690a.m90716b(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                mediaControllerCompat$MediaControllerImplApi21.m1677a();
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a */
    public static class BinderC0459a extends AbstractC0471c.b {
        public BinderC0459a(AbstractC0471c abstractC0471c) {
            super(abstractC0471c);
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        /* JADX INFO: renamed from: B1 */
        public void mo1678B1(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        /* JADX INFO: renamed from: G3 */
        public void mo1679G3(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        /* JADX INFO: renamed from: U4 */
        public void mo1680U4(CharSequence charSequence) throws RemoteException {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        /* JADX INFO: renamed from: f4 */
        public void mo1681f4(Bundle bundle) throws RemoteException {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        /* JADX INFO: renamed from: r2 */
        public void mo1682r2() throws RemoteException {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        /* JADX INFO: renamed from: s2 */
        public void mo1683s2(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
            throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1677a() {
        if (this.f1660d.getExtraBinder() == null) {
            return;
        }
        for (AbstractC0471c abstractC0471c : this.f1658b) {
            BinderC0459a binderC0459a = new BinderC0459a(abstractC0471c);
            this.f1659c.put(abstractC0471c, binderC0459a);
            abstractC0471c.f1667b = binderC0459a;
            try {
                this.f1660d.getExtraBinder().mo1732N3(binderC0459a);
                abstractC0471c.m1743i(13, null, null);
            } catch (RemoteException e10) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e10);
            }
        }
        this.f1658b.clear();
    }
}
