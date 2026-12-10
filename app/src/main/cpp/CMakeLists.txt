cmake_minimum_required(VERSION 3.22.1)

project(midiflux LANGUAGES CXX)

set(FLUIDSYNTH_ROOT "${CMAKE_CURRENT_SOURCE_DIR}/third_party/fluidsynth")

add_library(
    fluidsynth
    SHARED
    IMPORTED
)

set_target_properties(
    fluidsynth
    PROPERTIES
    IMPORTED_LOCATION "${FLUIDSYNTH_ROOT}/lib/${ANDROID_ABI}/libfluidsynth.so"
)

add_library(
    midiflux
    SHARED
    native-lib.cpp
)

target_include_directories(
    midiflux
    PRIVATE
    "${FLUIDSYNTH_ROOT}/include"
)

find_library(
    android-log
    log
)

target_compile_features(midiflux PRIVATE cxx_std_17)
target_link_libraries(midiflux PRIVATE fluidsynth ${android-log})
