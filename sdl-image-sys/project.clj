(defproject org.jank-lang.commons/sdl-image-sys "2026.10-1"
  :description "Raw package for SDL_image"
  :url "https://github.com/jank-lang/commons"
  :license {:name "zlib"
            :url  "https://github.com/libsdl-org/SDL_image/blob/main/LICENSE.txt"}
  :plugins [[org.jank-lang/lein-jank "2026.10-1"]]
  :middleware [leiningen.jank/middleware]
  :build-dependencies [[org.jank-lang.commons/jank-build "2026.10-1"]]
  :dependencies [[org.jank-lang.commons/sdl-sys "2026.10-1"]]
  :verbatim-paths ["lib/SDL_image/LICENSE.txt"
                   "lib/SDL_image/CMakeLists.txt"
                   "lib/SDL_image/cmake"
                   "lib/SDL_image/include"
                   "lib/SDL_image/src"])
