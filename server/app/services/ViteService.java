package services;

import com.typesafe.config.Config;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import play.Environment;
import controllers.AssetsFinder;
import javax.inject.Inject;
import javax.inject.Singleton;

import static com.google.common.base.Preconditions.checkNotNull;

@Singleton
@Slf4j
public class ViteService {
  @Getter
  private final boolean isViteEnabled;
  private final String viteDevServerUrl;
  private final AssetsFinder assetsFinder;

  @Inject
  public ViteService(Config config, Environment environment, AssetsFinder assetsFinder) {
    checkNotNull(config);

    boolean isDev = checkNotNull(environment).isDev();

    this.isViteEnabled = isDev && config.getBoolean("vite.enabled");
    this.viteDevServerUrl = config.getString("vite.devServerUrl");
    this.assetsFinder = checkNotNull(assetsFinder);
  }

  /**
   * Get URL for a JavaScript entry point
   * @param entryPoint - e.g., "applicant_entry_point" or "admin_entry_point"
   */
  public String jsUrl(String entryPoint) {
    if (isViteEnabled) {
      return viteDevServerUrl + "/app/assets/javascripts/" + entryPoint;
    }
    // Use AssetsFinder to get the asset path
    return assetsFinder.path(entryPoint);
  }

  public String jsUrlFullPath(String entryPoint) {
    if (isViteEnabled) {
      return viteDevServerUrl + "/" + entryPoint;
    }
    // Use AssetsFinder to get the asset path
    return assetsFinder.path(entryPoint);
  }
  /**
   * Get URL for a CSS file
   * @param cssPath - e.g., "styles.css" or "uswds/styles.scss"
   */
  public String cssUrl(String cssPath) {
    if (isViteEnabled) {
      return viteDevServerUrl + "/app/assets/stylesheets/" + cssPath;
    }

    return assetsFinder.path(cssPath);
//    // Extract filename without extension for production build
//    String filename = cssPath.contains("/")
//      ? cssPath.substring(cssPath.lastIndexOf("/") + 1)
//      : cssPath;
//    filename = filename.replaceAll("\\.(css|scss)$", "");
//    return assetsFinder.path("dist/" + filename + ".min.css");
  }

  /** Get URL for Vite Hot Module Replacement (HMR) client */
  public String viteClientUrl() {
    if (isViteEnabled) {
      return viteDevServerUrl + "/@vite/client";
    }

    return null;
  }

  /**
   * Get URL for any asset path
   * @param path - relative path from assets directory
   */
  public String path(String path) {
    if (isViteEnabled) {
      return viteDevServerUrl + "/" + path;
    }
    return assetsFinder.path("dist/" + path);
  }
}
