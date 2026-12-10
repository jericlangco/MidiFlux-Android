#include <jni.h>
#include <fluidsynth.h>

#include <mutex>

namespace {
std::mutex gSynthMutex;
fluid_synth_t *gSynth = nullptr;

jstring nativeEngineStatus(JNIEnv *env, jobject /* thiz */) {
    std::lock_guard<std::mutex> lock(gSynthMutex);

    if (gSynth == nullptr) {
        fluid_settings_t *settings = new_fluid_settings();
        if (settings == nullptr) {
            return env->NewStringUTF("FluidSynth initialization failed: settings unavailable.");
        }

        fluid_settings_setnum(settings, "synth.sample-rate", 44100.0);
        gSynth = new_fluid_synth(settings);
        delete_fluid_settings(settings);

        if (gSynth == nullptr) {
            return env->NewStringUTF("FluidSynth initialization failed: synthesizer unavailable.");
        }
    }

    return env->NewStringUTF(
        "FluidSynth 2.6.3 initialized. Native synthesizer is ready; SoundFont loading and audio playback are next."
    );
}

void nativeShutdown(JNIEnv * /* env */, jobject /* thiz */) {
    std::lock_guard<std::mutex> lock(gSynthMutex);
    if (gSynth != nullptr) {
        delete_fluid_synth(gSynth);
        gSynth = nullptr;
    }
}
}

JNIEXPORT jint JNICALL JNI_OnLoad(JavaVM *vm, void * /* reserved */) {
    JNIEnv *env = nullptr;
    if (vm->GetEnv(reinterpret_cast<void **>(&env), JNI_VERSION_1_6) != JNI_OK) {
        return JNI_ERR;
    }

    jclass activityClass = env->FindClass("com/jericlangco/midiflux/MainActivity");
    if (activityClass == nullptr) {
        return JNI_ERR;
    }

    const JNINativeMethod methods[] = {
        {
            const_cast<char *>("nativeEngineStatus"),
            const_cast<char *>("()Ljava/lang/String;"),
            reinterpret_cast<void *>(nativeEngineStatus)
        },
        {
            const_cast<char *>("nativeShutdown"),
            const_cast<char *>("()V"),
            reinterpret_cast<void *>(nativeShutdown)
        }
    };

    const jint result = env->RegisterNatives(
        activityClass,
        methods,
        sizeof(methods) / sizeof(methods[0])
    );
    env->DeleteLocalRef(activityClass);

    return result == JNI_OK ? JNI_VERSION_1_6 : JNI_ERR;
}
