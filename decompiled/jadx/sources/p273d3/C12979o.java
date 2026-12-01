package p273d3;

import android.media.LoudnessCodecController;
import android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener;
import android.media.MediaCodec;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import p518og.C16853q;
import p631t2.C18598a;

/* JADX INFO: renamed from: d3.o */
/* JADX INFO: loaded from: classes.dex */
public final class C12979o {

    /* JADX INFO: renamed from: a */
    public final HashSet<MediaCodec> f73425a;

    /* JADX INFO: renamed from: b */
    public final b f73426b;

    /* JADX INFO: renamed from: c */
    public LoudnessCodecController f73427c;

    /* JADX INFO: renamed from: d3.o$a */
    public class a implements LoudnessCodecController$OnLoudnessCodecUpdateListener {
        public a() {
        }

        public Bundle onLoudnessCodecUpdate(MediaCodec mediaCodec, Bundle bundle) {
            return C12979o.this.f73426b.mo70040a(bundle);
        }
    }

    /* JADX INFO: renamed from: d3.o$b */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final b f73429a = new b() { // from class: d3.p
            @Override // p273d3.C12979o.b
            /* JADX INFO: renamed from: a */
            public final Bundle mo70040a(Bundle bundle) {
                return C12979o.b.m70039b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        static /* synthetic */ Bundle m70039b(Bundle bundle) {
            return bundle;
        }

        /* JADX INFO: renamed from: a */
        Bundle mo70040a(Bundle bundle);
    }

    public C12979o(b bVar) {
        this.f73425a = new HashSet<>();
        this.f73426b = bVar;
    }

    /* JADX INFO: renamed from: b */
    public void m70035b(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController = this.f73427c;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            C18598a.m90018g(this.f73425a.add(mediaCodec));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m70036c() {
        this.f73425a.clear();
        LoudnessCodecController loudnessCodecController = this.f73427c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m70037d(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!this.f73425a.remove(mediaCodec) || (loudnessCodecController = this.f73427c) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    /* JADX INFO: renamed from: e */
    public void m70038e(int i10) {
        LoudnessCodecController loudnessCodecController = this.f73427c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f73427c = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i10, C16853q.m84205a(), new a());
        this.f73427c = loudnessCodecControllerCreate;
        Iterator<MediaCodec> it = this.f73425a.iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec(it.next())) {
                it.remove();
            }
        }
    }

    public C12979o() {
        this(b.f73429a);
    }
}
