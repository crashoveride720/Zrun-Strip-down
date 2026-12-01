package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.extensions.impl.advanced.ImageProcessorImpl;
import androidx.camera.extensions.impl.advanced.ImageReferenceImpl;
import androidx.camera.extensions.impl.advanced.OutputSurfaceConfigurationImpl;
import androidx.camera.extensions.impl.advanced.OutputSurfaceImpl;
import androidx.camera.extensions.impl.advanced.RequestProcessorImpl;
import androidx.camera.extensions.impl.advanced.SessionProcessorImpl;
import androidx.lifecycle.C1014a0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p022b0.AbstractC1341a2;
import p022b0.AbstractC1346b2;
import p022b0.C1399o;
import p022b0.C1434w2;
import p022b0.InterfaceC1382j2;
import p022b0.InterfaceC1406p2;
import p022b0.InterfaceC1420t0;
import p022b0.InterfaceC1431w;
import p547p0.C17378d;
import p630t1.C18595i;

/* JADX INFO: loaded from: classes.dex */
public class AdvancedSessionProcessor extends AbstractC0685g {

    public static class CallbackAdapter implements InterfaceC1382j2.a {
        private final RequestProcessorImpl.Callback mCallback;

        public CallbackAdapter(RequestProcessorImpl.Callback callback) {
            this.mCallback = callback;
        }

        private RequestProcessorImpl.Request getImplRequest(InterfaceC1382j2.b bVar) {
            C18595i.m90001a(bVar instanceof RequestAdapter);
            return ((RequestAdapter) bVar).getImplRequest();
        }

        @Override // p022b0.InterfaceC1382j2.a
        public void onCaptureBufferLost(InterfaceC1382j2.b bVar, long j10, int i10) {
            this.mCallback.onCaptureBufferLost(getImplRequest(bVar), j10, i10);
        }

        @Override // p022b0.InterfaceC1382j2.a
        public void onCaptureCompleted(InterfaceC1382j2.b bVar, InterfaceC1431w interfaceC1431w) {
            CaptureResult captureResultMo3169e = interfaceC1431w.mo3169e();
            C18595i.m90002b(captureResultMo3169e instanceof TotalCaptureResult, "CaptureResult in cameraCaptureResult is not a TotalCaptureResult");
            this.mCallback.onCaptureCompleted(getImplRequest(bVar), (TotalCaptureResult) captureResultMo3169e);
        }

        @Override // p022b0.InterfaceC1382j2.a
        public void onCaptureFailed(InterfaceC1382j2.b bVar, C1399o c1399o) {
            Object objMo7486a = c1399o.mo7486a();
            C18595i.m90002b(objMo7486a instanceof CaptureFailure, "CameraCaptureFailure does not contain CaptureFailure.");
            this.mCallback.onCaptureFailed(getImplRequest(bVar), (CaptureFailure) objMo7486a);
        }

        @Override // p022b0.InterfaceC1382j2.a
        public void onCaptureProgressed(InterfaceC1382j2.b bVar, InterfaceC1431w interfaceC1431w) {
            CaptureResult captureResultMo3169e = interfaceC1431w.mo3169e();
            C18595i.m90002b(captureResultMo3169e != null, "Cannot get CaptureResult from the cameraCaptureResult ");
            this.mCallback.onCaptureProgressed(getImplRequest(bVar), captureResultMo3169e);
        }

        @Override // p022b0.InterfaceC1382j2.a
        public void onCaptureSequenceAborted(int i10) {
            this.mCallback.onCaptureSequenceAborted(i10);
        }

        @Override // p022b0.InterfaceC1382j2.a
        public void onCaptureSequenceCompleted(int i10, long j10) {
            this.mCallback.onCaptureSequenceCompleted(i10, j10);
        }

        @Override // p022b0.InterfaceC1382j2.a
        public void onCaptureStarted(InterfaceC1382j2.b bVar, long j10, long j11) {
            this.mCallback.onCaptureStarted(getImplRequest(bVar), j10, j11);
        }
    }

    public static class ExtensionMetadataMonitor {
        private final C1014a0<Integer> mCurrentExtensionTypeLiveData;
        private final C1014a0<Integer> mExtensionStrengthLiveData;

        public ExtensionMetadataMonitor(C1014a0<Integer> c1014a0, C1014a0<Integer> c1014a1) {
            this.mCurrentExtensionTypeLiveData = c1014a0;
            this.mExtensionStrengthLiveData = c1014a1;
        }

        private int convertExtensionMode(int i10) {
            if (i10 == 0) {
                return 5;
            }
            if (i10 == 1) {
                return 4;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 != 3) {
                return i10 != 4 ? 0 : 3;
            }
            return 2;
        }

        public void checkExtensionMetadata(Map<CaptureResult.Key, Object> map) {
            Object obj;
            Object obj2;
            if (Build.VERSION.SDK_INT >= 34) {
                if (this.mCurrentExtensionTypeLiveData != null && (obj2 = map.get(CaptureResult.EXTENSION_CURRENT_TYPE)) != null) {
                    Integer num = (Integer) obj2;
                    if (!Objects.equals(this.mCurrentExtensionTypeLiveData.getValue(), Integer.valueOf(convertExtensionMode(num.intValue())))) {
                        this.mCurrentExtensionTypeLiveData.postValue(Integer.valueOf(convertExtensionMode(num.intValue())));
                    }
                }
                if (this.mExtensionStrengthLiveData == null || (obj = map.get(CaptureResult.EXTENSION_STRENGTH)) == null || Objects.equals(this.mExtensionStrengthLiveData.getValue(), obj)) {
                    return;
                }
                this.mExtensionStrengthLiveData.postValue((Integer) obj);
            }
        }
    }

    public static class ImageProcessorAdapter {
        private final ImageProcessorImpl mImpl;

        public ImageProcessorAdapter(ImageProcessorImpl imageProcessorImpl) {
            this.mImpl = imageProcessorImpl;
        }

        public void onNextImageAvailable(int i10, long j10, InterfaceC0682d interfaceC0682d, String str) {
            this.mImpl.onNextImageAvailable(i10, j10, new ImageReferenceImplAdapter(interfaceC0682d), str);
        }
    }

    public static class ImageReferenceImplAdapter implements ImageReferenceImpl {
        private final InterfaceC0682d mImageReference;

        public ImageReferenceImplAdapter(InterfaceC0682d interfaceC0682d) {
            this.mImageReference = interfaceC0682d;
        }

        public boolean decrement() {
            return this.mImageReference.m3164b();
        }

        public Image get() {
            return this.mImageReference.get();
        }

        public boolean increment() {
            return this.mImageReference.m3163a();
        }
    }

    public static class OutputSurfaceConfigurationImplAdapter implements OutputSurfaceConfigurationImpl {
        private final OutputSurfaceImpl mAnalysisOutputSurface;
        private final OutputSurfaceImpl mCaptureOutputSurface;
        private final OutputSurfaceImpl mPostviewOutputSurface;
        private final OutputSurfaceImpl mPreviewOutputSurface;

        public OutputSurfaceConfigurationImplAdapter(AbstractC1346b2 abstractC1346b2) {
            this.mPreviewOutputSurface = new OutputSurfaceImplAdapter(abstractC1346b2.mo7197e());
            this.mCaptureOutputSurface = new OutputSurfaceImplAdapter(abstractC1346b2.mo7195c());
            this.mAnalysisOutputSurface = abstractC1346b2.mo7194b() != null ? new OutputSurfaceImplAdapter(abstractC1346b2.mo7194b()) : null;
            this.mPostviewOutputSurface = abstractC1346b2.mo7196d() != null ? new OutputSurfaceImplAdapter(abstractC1346b2.mo7196d()) : null;
        }

        public OutputSurfaceImpl getImageAnalysisOutputSurface() {
            return this.mAnalysisOutputSurface;
        }

        public OutputSurfaceImpl getImageCaptureOutputSurface() {
            return this.mCaptureOutputSurface;
        }

        public OutputSurfaceImpl getPostviewOutputSurface() {
            return this.mPostviewOutputSurface;
        }

        public OutputSurfaceImpl getPreviewOutputSurface() {
            return this.mPreviewOutputSurface;
        }
    }

    public static class OutputSurfaceImplAdapter implements OutputSurfaceImpl {
        private final AbstractC1341a2 mOutputSurface;

        public OutputSurfaceImplAdapter(AbstractC1341a2 abstractC1341a2) {
            this.mOutputSurface = abstractC1341a2;
        }

        public int getImageFormat() {
            return this.mOutputSurface.mo7180b();
        }

        public Size getSize() {
            return this.mOutputSurface.mo7181c();
        }

        public Surface getSurface() {
            return this.mOutputSurface.mo7182d();
        }
    }

    public static class RequestAdapter implements InterfaceC1382j2.b {
        private final RequestProcessorImpl.Request mImplRequest;
        private final InterfaceC1420t0 mParameters;
        private final List<Integer> mTargetOutputConfigIds;
        private final int mTemplateId;

        public RequestAdapter(RequestProcessorImpl.Request request) {
            this.mImplRequest = request;
            ArrayList arrayList = new ArrayList();
            Iterator it = request.getTargetOutputConfigIds().iterator();
            while (it.hasNext()) {
                arrayList.add((Integer) it.next());
            }
            this.mTargetOutputConfigIds = arrayList;
            C17378d.b bVar = new C17378d.b();
            for (CaptureRequest.Key key : request.getParameters().keySet()) {
                bVar.m84975b(key, request.getParameters().get(key));
            }
            this.mParameters = bVar.m84974a();
            this.mTemplateId = request.getTemplateId().intValue();
        }

        public RequestProcessorImpl.Request getImplRequest() {
            return this.mImplRequest;
        }

        @Override // p022b0.InterfaceC1382j2.b
        public InterfaceC1420t0 getParameters() {
            return this.mParameters;
        }

        @Override // p022b0.InterfaceC1382j2.b
        public List<Integer> getTargetOutputConfigIds() {
            return this.mTargetOutputConfigIds;
        }

        @Override // p022b0.InterfaceC1382j2.b
        public int getTemplateId() {
            return this.mTemplateId;
        }
    }

    public static class SessionProcessorImplCaptureCallbackAdapter implements SessionProcessorImpl.CaptureCallback {
        private final InterfaceC1406p2.a mCaptureCallback;
        private final ExtensionMetadataMonitor mExtensionMetadataMonitor;
        private long mOnCaptureStartedTimestamp;
        private final C1434w2 mTagBundle;
        private boolean mWillReceiveOnCaptureCompleted;

        public SessionProcessorImplCaptureCallbackAdapter(InterfaceC1406p2.a aVar, C1434w2 c1434w2, ExtensionMetadataMonitor extensionMetadataMonitor, boolean z10) {
            this.mOnCaptureStartedTimestamp = -1L;
            this.mCaptureCallback = aVar;
            this.mTagBundle = c1434w2;
            this.mExtensionMetadataMonitor = extensionMetadataMonitor;
            this.mWillReceiveOnCaptureCompleted = z10;
        }

        public void onCaptureCompleted(long j10, int i10, Map<CaptureResult.Key, Object> map) {
            ExtensionMetadataMonitor extensionMetadataMonitor = this.mExtensionMetadataMonitor;
            if (extensionMetadataMonitor != null) {
                extensionMetadataMonitor.checkExtensionMetadata(map);
            }
            if (this.mWillReceiveOnCaptureCompleted) {
                this.mCaptureCallback.mo7509e(j10, i10, new C0683e(j10, this.mTagBundle, map));
                this.mCaptureCallback.mo7505a(i10);
            }
        }

        public void onCaptureFailed(int i10) {
            this.mCaptureCallback.mo7506b(i10);
        }

        public void onCaptureProcessProgressed(int i10) {
            this.mCaptureCallback.onCaptureProcessProgressed(i10);
        }

        public void onCaptureProcessStarted(int i10) {
            this.mCaptureCallback.mo7508d(i10);
        }

        public void onCaptureSequenceAborted(int i10) {
            this.mCaptureCallback.onCaptureSequenceAborted(i10);
        }

        public void onCaptureSequenceCompleted(int i10) {
            if (this.mWillReceiveOnCaptureCompleted) {
                return;
            }
            InterfaceC1406p2.a aVar = this.mCaptureCallback;
            long j10 = this.mOnCaptureStartedTimestamp;
            aVar.mo7509e(j10, i10, new C0683e(j10, this.mTagBundle, Collections.EMPTY_MAP));
            this.mCaptureCallback.mo7505a(i10);
        }

        public void onCaptureStarted(int i10, long j10) {
            this.mOnCaptureStartedTimestamp = j10;
            this.mCaptureCallback.mo7507c(i10, j10);
        }

        public SessionProcessorImplCaptureCallbackAdapter(InterfaceC1406p2.a aVar, C1434w2 c1434w2, boolean z10) {
            this(aVar, c1434w2, null, z10);
        }
    }

    public class RequestProcessorImplAdapter implements RequestProcessorImpl {
        private final InterfaceC1382j2 mRequestProcessor;
        final /* synthetic */ AdvancedSessionProcessor this$0;

        public RequestProcessorImplAdapter(AdvancedSessionProcessor advancedSessionProcessor, InterfaceC1382j2 interfaceC1382j2) {
            this.mRequestProcessor = interfaceC1382j2;
        }

        public void abortCaptures() {
            this.mRequestProcessor.mo7372b();
        }

        public void setImageProcessor(int i10, ImageProcessorImpl imageProcessorImpl) {
            new ImageProcessorAdapter(imageProcessorImpl);
            throw null;
        }

        public int setRepeating(RequestProcessorImpl.Request request, RequestProcessorImpl.Callback callback) {
            return this.mRequestProcessor.mo7375e(new RequestAdapter(request), new CallbackAdapter(callback));
        }

        public void stopRepeating() {
            this.mRequestProcessor.mo7371a();
        }

        public int submit(List<RequestProcessorImpl.Request> list, RequestProcessorImpl.Callback callback) {
            ArrayList arrayList = new ArrayList();
            Iterator<RequestProcessorImpl.Request> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new RequestAdapter(it.next()));
            }
            return this.mRequestProcessor.mo7373c(arrayList, new CallbackAdapter(callback));
        }

        public int submit(RequestProcessorImpl.Request request, RequestProcessorImpl.Callback callback) {
            return this.mRequestProcessor.mo7374d(new RequestAdapter(request), new CallbackAdapter(callback));
        }
    }
}
