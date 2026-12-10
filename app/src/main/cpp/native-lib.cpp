#include <jni.h>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_jericlangco_midiflux_MainActivity_nativeEngineStatus(
        JNIEnv *env,
        jobject /* thiz */) {
    return env->NewStringUTF(
        "Native audio bridge is ready. SoundFont synthesizer integration is next."
    );
}
