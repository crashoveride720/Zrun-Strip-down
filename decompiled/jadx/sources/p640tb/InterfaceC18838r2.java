package p640tb;

import android.os.Bundle;
import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.metadata.Metadata;
import id.C14607u;
import id.C14612z;
import java.util.ArrayList;
import java.util.List;
import md.C15977z;
import p416jg.C14888k;
import p456ld.C15682c;
import p456ld.C15702m;
import p603rc.C18081q0;
import p679vb.C19292e;
import p755yc.C20609b;

/* JADX INFO: renamed from: tb.r2 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC18838r2 {

    /* JADX INFO: renamed from: tb.r2$b */
    public static final class b implements InterfaceC18790i {

        /* JADX INFO: renamed from: b */
        public static final b f95711b = new a().m91566e();

        /* JADX INFO: renamed from: c */
        public static final InterfaceC18790i.a<b> f95712c = new InterfaceC18790i.a() { // from class: tb.s2
            @Override // p640tb.InterfaceC18790i.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC18790i mo76066a(Bundle bundle) {
                return InterfaceC18838r2.b.m91559d(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public final C15702m f95713a;

        /* JADX INFO: renamed from: tb.r2$b$a */
        public static final class a {

            /* JADX INFO: renamed from: b */
            public static final int[] f95714b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30};

            /* JADX INFO: renamed from: a */
            public final C15702m.b f95715a = new C15702m.b();

            /* JADX INFO: renamed from: a */
            public a m91562a(int i10) {
                this.f95715a.m80570a(i10);
                return this;
            }

            /* JADX INFO: renamed from: b */
            public a m91563b(b bVar) {
                this.f95715a.m80571b(bVar.f95713a);
                return this;
            }

            /* JADX INFO: renamed from: c */
            public a m91564c(int... iArr) {
                this.f95715a.m80572c(iArr);
                return this;
            }

            /* JADX INFO: renamed from: d */
            public a m91565d(int i10, boolean z10) {
                this.f95715a.m80573d(i10, z10);
                return this;
            }

            /* JADX INFO: renamed from: e */
            public b m91566e() {
                return new b(this.f95715a.m80574e());
            }
        }

        public b(C15702m c15702m) {
            this.f95713a = c15702m;
        }

        /* JADX INFO: renamed from: d */
        public static b m91559d(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(m91560e(0));
            if (integerArrayList == null) {
                return f95711b;
            }
            a aVar = new a();
            for (int i10 = 0; i10 < integerArrayList.size(); i10++) {
                aVar.m91562a(integerArrayList.get(i10).intValue());
            }
            return aVar.m91566e();
        }

        /* JADX INFO: renamed from: e */
        private static String m91560e(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: renamed from: c */
        public boolean m91561c(int i10) {
            return this.f95713a.m80566a(i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f95713a.equals(((b) obj).f95713a);
            }
            return false;
        }

        public int hashCode() {
            return this.f95713a.hashCode();
        }
    }

    /* JADX INFO: renamed from: tb.r2$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final C15702m f95716a;

        public c(C15702m c15702m) {
            this.f95716a = c15702m;
        }

        /* JADX INFO: renamed from: a */
        public boolean m91567a(int i10) {
            return this.f95716a.m80566a(i10);
        }

        /* JADX INFO: renamed from: b */
        public boolean m91568b(int... iArr) {
            return this.f95716a.m80567b(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f95716a.equals(((c) obj).f95716a);
            }
            return false;
        }

        public int hashCode() {
            return this.f95716a.hashCode();
        }
    }

    /* JADX INFO: renamed from: tb.r2$d */
    public interface d {
        default void onAudioAttributesChanged(C19292e c19292e) {
        }

        default void onAudioSessionIdChanged(int i10) {
        }

        default void onAvailableCommandsChanged(b bVar) {
        }

        default void onCues(List<C20609b> list) {
        }

        default void onDeviceInfoChanged(C18825p c18825p) {
        }

        default void onDeviceVolumeChanged(int i10, boolean z10) {
        }

        default void onEvents(InterfaceC18838r2 interfaceC18838r2, c cVar) {
        }

        default void onIsLoadingChanged(boolean z10) {
        }

        default void onIsPlayingChanged(boolean z10) {
        }

        @Deprecated
        default void onLoadingChanged(boolean z10) {
        }

        default void onMaxSeekToPreviousPositionChanged(long j10) {
        }

        default void onMediaItemTransition(C18863x1 c18863x1, int i10) {
        }

        default void onMediaMetadataChanged(C18758b2 c18758b2) {
        }

        default void onMetadata(Metadata metadata) {
        }

        default void onPlayWhenReadyChanged(boolean z10, int i10) {
        }

        default void onPlaybackParametersChanged(C18833q2 c18833q2) {
        }

        default void onPlaybackStateChanged(int i10) {
        }

        default void onPlaybackSuppressionReasonChanged(int i10) {
        }

        default void onPlayerError(C18818n2 c18818n2) {
        }

        default void onPlayerErrorChanged(C18818n2 c18818n2) {
        }

        @Deprecated
        default void onPlayerStateChanged(boolean z10, int i10) {
        }

        default void onPlaylistMetadataChanged(C18758b2 c18758b2) {
        }

        @Deprecated
        default void onPositionDiscontinuity(int i10) {
        }

        default void onPositionDiscontinuity(e eVar, e eVar2, int i10) {
        }

        default void onRenderedFirstFrame() {
        }

        default void onRepeatModeChanged(int i10) {
        }

        default void onSeekBackIncrementChanged(long j10) {
        }

        default void onSeekForwardIncrementChanged(long j10) {
        }

        @Deprecated
        default void onSeekProcessed() {
        }

        default void onShuffleModeEnabledChanged(boolean z10) {
        }

        default void onSkipSilenceEnabledChanged(boolean z10) {
        }

        default void onSurfaceSizeChanged(int i10, int i11) {
        }

        default void onTimelineChanged(AbstractC18809l3 abstractC18809l3, int i10) {
        }

        default void onTrackSelectionParametersChanged(C14612z c14612z) {
        }

        @Deprecated
        default void onTracksChanged(C18081q0 c18081q0, C14607u c14607u) {
        }

        default void onTracksInfoChanged(C18834q3 c18834q3) {
        }

        default void onVideoSizeChanged(C15977z c15977z) {
        }

        default void onVolumeChanged(float f10) {
        }
    }

    /* JADX INFO: renamed from: tb.r2$e */
    public static final class e implements InterfaceC18790i {

        /* JADX INFO: renamed from: k */
        public static final InterfaceC18790i.a<e> f95717k = new InterfaceC18790i.a() { // from class: tb.t2
            @Override // p640tb.InterfaceC18790i.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC18790i mo76066a(Bundle bundle) {
                return InterfaceC18838r2.e.m91570b(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public final Object f95718a;

        /* JADX INFO: renamed from: b */
        @Deprecated
        public final int f95719b;

        /* JADX INFO: renamed from: c */
        public final int f95720c;

        /* JADX INFO: renamed from: d */
        public final C18863x1 f95721d;

        /* JADX INFO: renamed from: e */
        public final Object f95722e;

        /* JADX INFO: renamed from: f */
        public final int f95723f;

        /* JADX INFO: renamed from: g */
        public final long f95724g;

        /* JADX INFO: renamed from: h */
        public final long f95725h;

        /* JADX INFO: renamed from: i */
        public final int f95726i;

        /* JADX INFO: renamed from: j */
        public final int f95727j;

        public e(Object obj, int i10, C18863x1 c18863x1, Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this.f95718a = obj;
            this.f95719b = i10;
            this.f95720c = i10;
            this.f95721d = c18863x1;
            this.f95722e = obj2;
            this.f95723f = i11;
            this.f95724g = j10;
            this.f95725h = j11;
            this.f95726i = i12;
            this.f95727j = i13;
        }

        /* JADX INFO: renamed from: b */
        public static e m91570b(Bundle bundle) {
            return new e(null, bundle.getInt(m91571c(0), -1), (C18863x1) C15682c.m80466e(C18863x1.f95801i, bundle.getBundle(m91571c(1))), null, bundle.getInt(m91571c(2), -1), bundle.getLong(m91571c(3), -9223372036854775807L), bundle.getLong(m91571c(4), -9223372036854775807L), bundle.getInt(m91571c(5), -1), bundle.getInt(m91571c(6), -1));
        }

        /* JADX INFO: renamed from: c */
        private static String m91571c(int i10) {
            return Integer.toString(i10, 36);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f95720c == eVar.f95720c && this.f95723f == eVar.f95723f && this.f95724g == eVar.f95724g && this.f95725h == eVar.f95725h && this.f95726i == eVar.f95726i && this.f95727j == eVar.f95727j && C14888k.m77276a(this.f95718a, eVar.f95718a) && C14888k.m77276a(this.f95722e, eVar.f95722e) && C14888k.m77276a(this.f95721d, eVar.f95721d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return C14888k.m77277b(this.f95718a, Integer.valueOf(this.f95720c), this.f95721d, this.f95722e, Integer.valueOf(this.f95723f), Long.valueOf(this.f95724g), Long.valueOf(this.f95725h), Integer.valueOf(this.f95726i), Integer.valueOf(this.f95727j));
        }
    }

    /* JADX INFO: renamed from: A */
    List<C20609b> mo91519A();

    /* JADX INFO: renamed from: B */
    boolean mo91057B(int i10);

    /* JADX INFO: renamed from: C */
    C18834q3 mo91520C();

    /* JADX INFO: renamed from: D */
    Looper mo91521D();

    /* JADX INFO: renamed from: E */
    C14612z mo91522E();

    /* JADX INFO: renamed from: F */
    void mo91058F();

    /* JADX INFO: renamed from: G */
    void mo91523G(TextureView textureView);

    /* JADX INFO: renamed from: H */
    void mo91524H(int i10, long j10);

    /* JADX INFO: renamed from: I */
    b mo91525I();

    /* JADX INFO: renamed from: K */
    void mo91526K(boolean z10);

    /* JADX INFO: renamed from: L */
    long mo91527L();

    /* JADX INFO: renamed from: M */
    void mo91528M(TextureView textureView);

    /* JADX INFO: renamed from: N */
    C15977z mo91529N();

    /* JADX INFO: renamed from: O */
    void mo91530O(d dVar);

    /* JADX INFO: renamed from: P */
    long mo91531P();

    /* JADX INFO: renamed from: Q */
    void mo91532Q(d dVar);

    /* JADX INFO: renamed from: R */
    void mo91533R(int i10);

    /* JADX INFO: renamed from: S */
    void mo91534S(SurfaceView surfaceView);

    /* JADX INFO: renamed from: T */
    long mo91535T();

    /* JADX INFO: renamed from: U */
    void mo91059U();

    /* JADX INFO: renamed from: V */
    void mo91060V();

    /* JADX INFO: renamed from: W */
    C18758b2 mo91536W();

    /* JADX INFO: renamed from: X */
    long mo91537X();

    /* JADX INFO: renamed from: a */
    void mo91538a();

    /* JADX INFO: renamed from: b */
    boolean mo91539b();

    /* JADX INFO: renamed from: c */
    long mo91540c();

    /* JADX INFO: renamed from: d */
    C18818n2 mo91541d();

    /* JADX INFO: renamed from: e */
    C18833q2 mo91542e();

    /* JADX INFO: renamed from: g */
    void mo91543g(C18833q2 c18833q2);

    long getCurrentPosition();

    long getDuration();

    int getPlaybackState();

    /* JADX INFO: renamed from: h */
    void mo91544h(boolean z10);

    /* JADX INFO: renamed from: i */
    boolean mo91070i();

    boolean isPlaying();

    /* JADX INFO: renamed from: j */
    int mo91545j();

    /* JADX INFO: renamed from: k */
    boolean mo91071k();

    /* JADX INFO: renamed from: l */
    int mo91546l();

    /* JADX INFO: renamed from: m */
    AbstractC18809l3 mo91547m();

    /* JADX INFO: renamed from: n */
    boolean mo91548n();

    /* JADX INFO: renamed from: o */
    int mo91549o();

    /* JADX INFO: renamed from: p */
    boolean mo91072p();

    void pause();

    void play();

    /* JADX INFO: renamed from: q */
    int mo91550q();

    /* JADX INFO: renamed from: r */
    long mo91551r();

    void release();

    /* JADX INFO: renamed from: s */
    boolean mo91073s();

    void seekTo(long j10);

    /* JADX INFO: renamed from: t */
    int mo91552t();

    /* JADX INFO: renamed from: u */
    int mo91553u();

    /* JADX INFO: renamed from: v */
    boolean mo91554v();

    /* JADX INFO: renamed from: w */
    boolean mo91074w();

    /* JADX INFO: renamed from: x */
    void mo91555x(C14612z c14612z);

    /* JADX INFO: renamed from: y */
    void mo91556y(SurfaceView surfaceView);

    /* JADX INFO: renamed from: z */
    void mo91075z();
}
