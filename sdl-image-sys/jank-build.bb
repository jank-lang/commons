(require '[babashka.fs :as fs]
         '[jank.build.cmake :refer [cmake]]
         '[jank.build.util :as util])

(let [base-sdl (get-in *input* [:inputs "org.jank-lang.commons/sdl-sys"])
      src-dir  (str (fs/path (:src-dir *input*) "lib" "SDL_image"))
      input    (assoc *input* 
                      :src-dir src-dir
                      :build-dir "build-sdl3-image")]
  (cmake input {:defines {"CMAKE_PREFIX_PATH"    base-sdl
                          "CMAKE_INSTALL_LIBDIR" "lib"
                          "SDLIMAGE_SAMPLES"     false}})
  (util/include-dir "include")
  (util/link-dir "lib")
  (util/link-library "SDL3_image"))
