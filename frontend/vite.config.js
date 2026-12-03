import { defineConfig } from "vite";
import { viteStaticCopy } from "vite-plugin-static-copy";
import { configDefaults } from "vitest/config";

const cesiumSource = "node_modules/cesium/Build/Cesium";
const cesiumBaseUrl = "cesiumStatic";

export default defineConfig({
  test: {
    exclude: [...configDefaults.exclude, "**/node_modules_dev/**"],
  },
  define: {
    CESIUM_BASE_URL: JSON.stringify(`/${cesiumBaseUrl}`),
  },
  plugins: [
    viteStaticCopy({
      targets: [
        {
          src: `${cesiumSource}/ThirdParty/**/*`,
          dest: cesiumBaseUrl,
          rename: { stripBase: 4 },
        },
        {
          src: `${cesiumSource}/Workers/**/*`,
          dest: cesiumBaseUrl,
          rename: { stripBase: 4 },
        },
        {
          src: `${cesiumSource}/Assets/**/*`,
          dest: cesiumBaseUrl,
          rename: { stripBase: 4 },
        },
        {
          src: `${cesiumSource}/Widgets/**/*`,
          dest: cesiumBaseUrl,
          rename: { stripBase: 4 },
        },
        { src: "resources/**/*", dest: "" },
      ],
    }),
  ],
});
