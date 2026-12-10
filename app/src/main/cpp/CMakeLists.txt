cmake_minimum_required(VERSION 3.22.1)

project(midiflux LANGUAGES CXX)

add_library(
    midiflux
    SHARED
    native-lib.cpp
)

find_library(
    android-log
    log
)

target_compile_features(midiflux PRIVATE cxx_std_17)
target_link_libraries(midiflux ${android-log})
