package fr.rakambda.ftpfetcher.cli;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import java.nio.file.Path;

@SuppressWarnings("FieldMayBeFinal")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@NoArgsConstructor
public class FolderSettings{
	@JsonProperty("recursive")
	private boolean recursive = false;
	@JsonProperty("fileFilter")
	@NonNull
	private String fileFilter = ".*";
	@JsonProperty("localFolder")
	@NonNull
	private Path localFolder;
	@JsonProperty("ftpFolder")
	@NonNull
	private String ftpFolder;
	@JsonProperty("deleteOnSuccess")
	private boolean deleteOnSuccess = false;
	@JsonProperty("filePermissions")
	@Nullable
	private String filePermissions = null;
}
