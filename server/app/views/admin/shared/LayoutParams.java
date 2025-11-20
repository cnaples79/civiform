package views.admin.shared;

import com.google.common.collect.ImmutableList;
import java.util.Optional;
import java.util.stream.Collectors;

import lombok.Builder;

/** This record contains values used by layout templates */
@Builder
public record LayoutParams(
    String pageTemplate,
    Boolean isWidescreen,
    String civiformImageTag,
    Boolean addNoIndexMetaTag,
    String favicon,
    Optional<String> measurementId,
    ImmutableList<String> stylesheets,
    ImmutableList<String> headScripts,
    ImmutableList<String> bodyScripts) {
  public String moduleOnly() {
    return headScripts().stream().filter(x -> x.contains("admin.bundle.js")).findFirst().get();
  }
  public ImmutableList<String> nonModuleOnly() {
    return headScripts().stream().filter(x -> !x.contains("admin.bundle.js")).collect(ImmutableList.toImmutableList());
  }

}
