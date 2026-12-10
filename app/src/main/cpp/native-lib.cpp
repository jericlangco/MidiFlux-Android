#include <jni.h>
#include <fluidsynth.h>

#include <mutex>

namespace {
std::mutex gSynthMutex;
fluid_synth_t *gSynth = nullptr;
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_jericlangco_midiflux_MainActivity_nativeEngineStatus(
        JNIEnv *env,
        jobject /* thiz */) {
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

extern "C"
JNIEXPORT void JNICALL
Java_com_jericlangco_midiflux_MainActivity_nativeShutdown(
        JNIEnv * /* env */,
        jobject /* thiz */) {
    std::lock_guard<std::mutex> lock(gSynthMutex);
    if (gSynth != nullptr) {
        delete_fluid_synth(gSynth);
        gSynth = nullptr;
    }
}
