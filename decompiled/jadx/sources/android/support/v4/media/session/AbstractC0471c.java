package android.support.v4.media.session;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import androidx.media.AudioAttributesCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: android.support.v4.media.session.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0471c implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a */
    public final MediaController.Callback f1666a = new a(this);

    /* JADX INFO: renamed from: b */
    public InterfaceC0469a f1667b;

    /* JADX INFO: renamed from: android.support.v4.media.session.c$a */
    public static class a extends MediaController.Callback {

        /* JADX INFO: renamed from: a */
        public final WeakReference<AbstractC0471c> f1668a;

        public a(AbstractC0471c abstractC0471c) {
            this.f1668a = new WeakReference<>(abstractC0471c);
        }

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            AbstractC0471c abstractC0471c = this.f1668a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1735a(new C0472d(playbackInfo.getPlaybackType(), AudioAttributesCompat.m5390c(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onExtrasChanged(Bundle bundle) {
            MediaSessionCompat.m1684a(bundle);
            AbstractC0471c abstractC0471c = this.f1668a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1736b(bundle);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(MediaMetadata mediaMetadata) {
            AbstractC0471c abstractC0471c = this.f1668a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1737c(MediaMetadataCompat.fromMediaMetadata(mediaMetadata));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            AbstractC0471c abstractC0471c = this.f1668a.get();
            if (abstractC0471c == null || abstractC0471c.f1667b != null) {
                return;
            }
            abstractC0471c.m1738d(PlaybackStateCompat.fromPlaybackState(playbackState));
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueChanged(List<MediaSession.QueueItem> list) {
            AbstractC0471c abstractC0471c = this.f1668a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1739e(MediaSessionCompat.QueueItem.fromQueueItemList(list));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            AbstractC0471c abstractC0471c = this.f1668a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1740f(charSequence);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionDestroyed() {
            AbstractC0471c abstractC0471c = this.f1668a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1741g();
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            MediaSessionCompat.m1684a(bundle);
            AbstractC0471c abstractC0471c = this.f1668a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1742h(str, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.c$b */
    public static class b extends InterfaceC0469a.a {

        /* JADX INFO: renamed from: a */
        public final WeakReference<AbstractC0471c> f1669a;

        public b(AbstractC0471c abstractC0471c) {
            this.f1669a = new WeakReference<>(abstractC0471c);
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        /* JADX INFO: renamed from: D4 */
        public void mo1727D4(boolean z10) throws RemoteException {
            AbstractC0471c abstractC0471c = this.f1669a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1743i(11, Boolean.valueOf(z10), null);
            }
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        /* JADX INFO: renamed from: Q2 */
        public void mo1728Q2(int i10) throws RemoteException {
            AbstractC0471c abstractC0471c = this.f1669a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1743i(12, Integer.valueOf(i10), null);
            }
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        /* JADX INFO: renamed from: S4 */
        public void mo1729S4(boolean z10) throws RemoteException {
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        /* JADX INFO: renamed from: U5 */
        public void mo1730U5(PlaybackStateCompat playbackStateCompat) throws RemoteException {
            AbstractC0471c abstractC0471c = this.f1669a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1743i(2, playbackStateCompat, null);
            }
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        public void onEvent(String str, Bundle bundle) throws RemoteException {
            AbstractC0471c abstractC0471c = this.f1669a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1743i(1, str, bundle);
            }
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        public void onRepeatModeChanged(int i10) throws RemoteException {
            AbstractC0471c abstractC0471c = this.f1669a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1743i(9, Integer.valueOf(i10), null);
            }
        }

        @Override // android.support.v4.media.session.InterfaceC0469a
        /* JADX INFO: renamed from: s1 */
        public void mo1731s1() throws RemoteException {
            AbstractC0471c abstractC0471c = this.f1669a.get();
            if (abstractC0471c != null) {
                abstractC0471c.m1743i(13, null, null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1735a(C0472d c0472d) {
    }

    /* JADX INFO: renamed from: b */
    public void m1736b(Bundle bundle) {
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        m1743i(8, null, null);
    }

    /* JADX INFO: renamed from: c */
    public void m1737c(MediaMetadataCompat mediaMetadataCompat) {
    }

    /* JADX INFO: renamed from: d */
    public void m1738d(PlaybackStateCompat playbackStateCompat) {
    }

    /* JADX INFO: renamed from: e */
    public void m1739e(List<MediaSessionCompat.QueueItem> list) {
    }

    /* JADX INFO: renamed from: f */
    public void m1740f(CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: g */
    public void m1741g() {
    }

    /* JADX INFO: renamed from: h */
    public void m1742h(String str, Bundle bundle) {
    }

    /* JADX INFO: renamed from: i */
    public void m1743i(int i10, Object obj, Bundle bundle) {
    }
}
