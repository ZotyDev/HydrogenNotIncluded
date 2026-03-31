{
  inputs = {
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";
    flake-utils.url = "github:numtide/flake-utils";
  };

  outputs = { self, nixpkgs, flake-utils }:
    flake-utils.lib.eachDefaultSystem (system:
      let
        pkgs = import nixpkgs { inherit system; };

        graphicsLibs = with pkgs; [
          libGL
          libGLU
          glfw
          mesa
          xorg.libX11
          xorg.libXrandr
          xorg.libXi
          xorg.libXcursor
          xorg.libXxf86vm
          xorg.libXext
        ];
      in
      {
        devShells.default = pkgs.mkShell {
          nativeBuildInputs = with pkgs; [
            jdk17
            gradle
          ];

          buildInputs = graphicsLibs;

          shellHook = ''
            export LD_LIBRARY_PATH=${pkgs.lib.makeLibraryPath graphicsLibs}:$LD_LIBRARY_PATH
            export JAVA_HOME=${pkgs.jdk17}
            echo "HNI dev shell ready — Java $(java -version 2>&1 | head -1)"
          '';
        };
      });
}
