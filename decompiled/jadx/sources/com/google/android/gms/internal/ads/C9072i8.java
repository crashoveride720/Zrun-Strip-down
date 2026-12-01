package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.i8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9072i8 extends C9254n5 {
    public C9072i8(final C9292o6 c9292o6, int i10, long j10, long j11) {
        long j12;
        Objects.requireNonNull(c9292o6);
        InterfaceC9104j5 interfaceC9104j5 = new InterfaceC9104j5() { // from class: com.google.android.gms.internal.ads.g8
            @Override // com.google.android.gms.internal.ads.InterfaceC9104j5
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ long mo49653a(long j13) {
                return c9292o6.m53744b(j13);
            }
        };
        C9034h8 c9034h8 = new C9034h8(c9292o6, i10, null);
        long jM53743a = c9292o6.m53743a();
        long j13 = c9292o6.f53687j;
        int i11 = c9292o6.f53681d;
        if (i11 > 0) {
            j12 = ((((long) i11) + ((long) c9292o6.f53680c)) / 2) + 1;
        } else {
            int i12 = c9292o6.f53678a;
            int i13 = c9292o6.f53679b;
            long j14 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            if (i12 == i13 && i12 > 0) {
                j14 = i12;
            }
            j12 = 64 + (((j14 * ((long) c9292o6.f53684g)) * ((long) c9292o6.f53685h)) / 8);
        }
        super(interfaceC9104j5, c9034h8, jM53743a, 0L, j13, j10, j11, j12, Math.max(6, c9292o6.f53680c));
    }
}
