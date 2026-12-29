// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
 *
 * <p>ListKnowledgeBasesResponseBody</p>
 */
public class ListKnowledgeBasesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Long totalCount;

    private ListKnowledgeBasesResponseBody(Builder builder) {
        this.code = builder.code;
        this.httpStatusCode = builder.httpStatusCode;
        this.items = builder.items;
        this.maxResults = builder.maxResults;
        this.message = builder.message;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListKnowledgeBasesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String code; 
        private Integer httpStatusCode; 
        private java.util.List<Items> items; 
        private Integer maxResults; 
        private String message; 
        private String nextToken; 
        private String requestId; 
        private Boolean success; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListKnowledgeBasesResponseBody model) {
            this.code = model.code;
            this.httpStatusCode = model.httpStatusCode;
            this.items = model.items;
            this.maxResults = model.maxResults;
            this.message = model.message;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The stable result code.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The actual HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The list of knowledge bases returned on the current page.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The page size used for the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The description of the data masking result.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The token used to retrieve the next page of results. Pass the nextToken value from the previous response as is to continue pagination. An empty value indicates the end of pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJvZmZzZXQiOjIwfQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request tracking ID.</p>
         * 
         * <strong>example:</strong>
         * <p>01A00000-0000-0000-0000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of knowledge bases in the current workspace. Pagination ends when nextToken is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListKnowledgeBasesResponseBody build() {
            return new ListKnowledgeBasesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class PreprocessRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("removeUrlsAndEmails")
        private Boolean removeUrlsAndEmails;

        @com.aliyun.core.annotation.NameInMap("replaceConsecutiveWhitespace")
        private Boolean replaceConsecutiveWhitespace;

        private PreprocessRules(Builder builder) {
            this.removeUrlsAndEmails = builder.removeUrlsAndEmails;
            this.replaceConsecutiveWhitespace = builder.replaceConsecutiveWhitespace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PreprocessRules create() {
            return builder().build();
        }

        /**
         * @return removeUrlsAndEmails
         */
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        /**
         * @return replaceConsecutiveWhitespace
         */
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

        public static final class Builder {
            private Boolean removeUrlsAndEmails; 
            private Boolean replaceConsecutiveWhitespace; 

            private Builder() {
            } 

            private Builder(PreprocessRules model) {
                this.removeUrlsAndEmails = model.removeUrlsAndEmails;
                this.replaceConsecutiveWhitespace = model.replaceConsecutiveWhitespace;
            } 

            /**
             * <p>Specifies whether to remove URLs and email addresses during parsing.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder removeUrlsAndEmails(Boolean removeUrlsAndEmails) {
                this.removeUrlsAndEmails = removeUrlsAndEmails;
                return this;
            }

            /**
             * <p>Specifies whether to replace consecutive spaces, line breaks, and tabs with a single space.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder replaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
                this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
                return this;
            }

            public PreprocessRules build() {
                return new PreprocessRules(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class ChunkConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("headingLevel")
        private Integer headingLevel;

        @com.aliyun.core.annotation.NameInMap("maxChunkSize")
        @com.aliyun.core.annotation.Validation(maximum = 6000, minimum = 1)
        private Integer maxChunkSize;

        @com.aliyun.core.annotation.NameInMap("overlapSize")
        private Integer overlapSize;

        @com.aliyun.core.annotation.NameInMap("preprocessRules")
        private PreprocessRules preprocessRules;

        @com.aliyun.core.annotation.NameInMap("separator")
        @com.aliyun.core.annotation.Validation(maxLength = 32)
        private String separator;

        @com.aliyun.core.annotation.NameInMap("strategy")
        @com.aliyun.core.annotation.Validation(required = true)
        private String strategy;

        private ChunkConfiguration(Builder builder) {
            this.headingLevel = builder.headingLevel;
            this.maxChunkSize = builder.maxChunkSize;
            this.overlapSize = builder.overlapSize;
            this.preprocessRules = builder.preprocessRules;
            this.separator = builder.separator;
            this.strategy = builder.strategy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ChunkConfiguration create() {
            return builder().build();
        }

        /**
         * @return headingLevel
         */
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        /**
         * @return maxChunkSize
         */
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        /**
         * @return overlapSize
         */
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        /**
         * @return preprocessRules
         */
        public PreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        /**
         * @return separator
         */
        public String getSeparator() {
            return this.separator;
        }

        /**
         * @return strategy
         */
        public String getStrategy() {
            return this.strategy;
        }

        public static final class Builder {
            private Integer headingLevel; 
            private Integer maxChunkSize; 
            private Integer overlapSize; 
            private PreprocessRules preprocessRules; 
            private String separator; 
            private String strategy; 

            private Builder() {
            } 

            private Builder(ChunkConfiguration model) {
                this.headingLevel = model.headingLevel;
                this.maxChunkSize = model.maxChunkSize;
                this.overlapSize = model.overlapSize;
                this.preprocessRules = model.preprocessRules;
                this.separator = model.separator;
                this.strategy = model.strategy;
            } 

            /**
             * <p>The heading level. This parameter is required when the strategy is BY_HEADING. Valid values: an integer from 1 to 6. Headings at or above this level are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence chunking. Documents without headings fall back to intelligent chunking. This parameter is ignored for other strategies and validated by the backend based on the strategy.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder headingLevel(Integer headingLevel) {
                this.headingLevel = headingLevel;
                return this;
            }

            /**
             * <p>The maximum chunk size. Valid values: an integer from 1 to 6000. The unit is characters, not tokens, following the EB character length standard. If omitted, the server default value is used.</p>
             * 
             * <strong>example:</strong>
             * <p>512</p>
             */
            public Builder maxChunkSize(Integer maxChunkSize) {
                this.maxChunkSize = maxChunkSize;
                return this;
            }

            /**
             * <p>The overlap size in characters. This parameter takes effect only when the strategy is BY_LENGTH. Default value: 0. Valid values: an integer greater than or equal to 0 and less than the effective maxChunkSize. The chunk size after overlapping must not exceed the maximum chunk length. This parameter is ignored for other strategies and validated by the backend based on the strategy.</p>
             * 
             * <strong>example:</strong>
             * <p>40</p>
             */
            public Builder overlapSize(Integer overlapSize) {
                this.overlapSize = overlapSize;
                return this;
            }

            /**
             * <p>The text preprocessing rules applied before chunking.</p>
             */
            public Builder preprocessRules(PreprocessRules preprocessRules) {
                this.preprocessRules = preprocessRules;
                return this;
            }

            /**
             * <p>Required and non-empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole without using regular expressions. This parameter is ignored for other strategies.</p>
             * 
             * <strong>example:</strong>
             * <p>\n\n</p>
             */
            public Builder separator(String separator) {
                this.separator = separator;
                return this;
            }

            /**
             * <p>The saved chunking strategy. Valid values:</p>
             * <ul>
             * <li>AUTO: Automatic chunking.</li>
             * <li>BY_SEPARATOR: Chunking by separator.</li>
             * <li>BY_LENGTH: Chunking by length. This value is returned only for backward compatibility with historical configurations.</li>
             * <li>BY_HEADING: Chunking by heading. This value is returned only for backward compatibility with historical configurations.
             * Only AUTO and BY_SEPARATOR are accepted when you create or update a configuration.</li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>AUTO</p>
             */
            public Builder strategy(String strategy) {
                this.strategy = strategy;
                return this;
            }

            public ChunkConfiguration build() {
                return new ChunkConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class Encryption extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("coverageVersion")
        private String coverageVersion;

        @com.aliyun.core.annotation.NameInMap("keyStatus")
        private String keyStatus;

        @com.aliyun.core.annotation.NameInMap("maskedKeyId")
        private String maskedKeyId;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("protectedProcessingEnabled")
        private Boolean protectedProcessingEnabled;

        @com.aliyun.core.annotation.NameInMap("protectedSearchEnabled")
        private Boolean protectedSearchEnabled;

        @com.aliyun.core.annotation.NameInMap("scope")
        private String scope;

        private Encryption(Builder builder) {
            this.coverageVersion = builder.coverageVersion;
            this.keyStatus = builder.keyStatus;
            this.maskedKeyId = builder.maskedKeyId;
            this.mode = builder.mode;
            this.protectedProcessingEnabled = builder.protectedProcessingEnabled;
            this.protectedSearchEnabled = builder.protectedSearchEnabled;
            this.scope = builder.scope;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Encryption create() {
            return builder().build();
        }

        /**
         * @return coverageVersion
         */
        public String getCoverageVersion() {
            return this.coverageVersion;
        }

        /**
         * @return keyStatus
         */
        public String getKeyStatus() {
            return this.keyStatus;
        }

        /**
         * @return maskedKeyId
         */
        public String getMaskedKeyId() {
            return this.maskedKeyId;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return protectedProcessingEnabled
         */
        public Boolean getProtectedProcessingEnabled() {
            return this.protectedProcessingEnabled;
        }

        /**
         * @return protectedSearchEnabled
         */
        public Boolean getProtectedSearchEnabled() {
            return this.protectedSearchEnabled;
        }

        /**
         * @return scope
         */
        public String getScope() {
            return this.scope;
        }

        public static final class Builder {
            private String coverageVersion; 
            private String keyStatus; 
            private String maskedKeyId; 
            private String mode; 
            private Boolean protectedProcessingEnabled; 
            private Boolean protectedSearchEnabled; 
            private String scope; 

            private Builder() {
            } 

            private Builder(Encryption model) {
                this.coverageVersion = model.coverageVersion;
                this.keyStatus = model.keyStatus;
                this.maskedKeyId = model.maskedKeyId;
                this.mode = model.mode;
                this.protectedProcessingEnabled = model.protectedProcessingEnabled;
                this.protectedSearchEnabled = model.protectedSearchEnabled;
                this.scope = model.scope;
            } 

            /**
             * <p>The version of the verified coverage list.</p>
             * 
             * <strong>example:</strong>
             * <p>kb-customer-envelope-index-v1</p>
             */
            public Builder coverageVersion(String coverageVersion) {
                this.coverageVersion = coverageVersion;
                return this;
            }

            /**
             * <p>The key status returned by the current key probe. Valid values: AVAILABLE, ACCESS_DENIED, KEY_DISABLED, KEY_PENDING_DELETION, KEY_NOT_FOUND, and DEPENDENCY_UNAVAILABLE. If real-time probing is not performed, the value is PENDING_VERIFICATION.</p>
             * 
             * <strong>example:</strong>
             * <p>AVAILABLE</p>
             */
            public Builder keyStatus(String keyStatus) {
                this.keyStatus = keyStatus;
                return this;
            }

            /**
             * <p>The masked key ID returned for identification purposes.</p>
             * 
             * <strong>example:</strong>
             * <p>****b1c2d3</p>
             */
            public Builder maskedKeyId(String maskedKeyId) {
                this.maskedKeyId = maskedKeyId;
                return this;
            }

            /**
             * <p>The encryption mode. Valid values:</p>
             * <ul>
             * <li>NONE: Resource-level KMS encryption is disabled.</li>
             * <li>PLATFORM_MANAGED: Platform-managed encryption.</li>
             * <li>CUSTOMER_MANAGED: Customer-managed key encryption.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CUSTOMER_MANAGED</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>Specifies whether protected processing is enabled for the resource. The key is still verified before processing.</p>
             */
            public Builder protectedProcessingEnabled(Boolean protectedProcessingEnabled) {
                this.protectedProcessingEnabled = protectedProcessingEnabled;
                return this;
            }

            /**
             * <p>Specifies whether you can query published versions of the knowledge base through existing search portals. This is independent of the verification status of physical encryption for index replicas.</p>
             */
            public Builder protectedSearchEnabled(Boolean protectedSearchEnabled) {
                this.protectedSearchEnabled = protectedSearchEnabled;
                return this;
            }

            /**
             * <p>The encryption scope. This field is omitted when the mode is NONE. Valid values:</p>
             * <ul>
             * <li>UNVERIFIED: Coverage pending verification.</li>
             * <li>ORIGINALS_ONLY: Original files only.</li>
             * <li>ORIGINALS_AND_PROCESSING: Original files and processed artifacts.</li>
             * <li>OTS_BASE_TABLES_AND_OSS_BUCKET: Default encryption configuration for OTS base tables and OSS buckets.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ORIGINALS_ONLY</p>
             */
            public Builder scope(String scope) {
                this.scope = scope;
                return this;
            }

            public Encryption build() {
                return new Encryption(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class LastError extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        private LastError(Builder builder) {
            this.code = builder.code;
            this.message = builder.message;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LastError create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        public static final class Builder {
            private String code; 
            private String message; 

            private Builder() {
            } 

            private Builder(LastError model) {
                this.code = model.code;
                this.message = model.message;
            } 

            /**
             * <p>The stable product error code. Internal task identifiers, stack traces, and storage addresses are not returned.</p>
             * 
             * <strong>example:</strong>
             * <p>ProcessingFailed</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The desensitized error summary that can be displayed to users.</p>
             * 
             * <strong>example:</strong>
             * <p>File parsing failed</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            public LastError build() {
                return new LastError(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class MetadataSchema extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 64)
        private String name;

        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        @com.aliyun.core.annotation.NameInMap("value")
        @com.aliyun.core.annotation.Validation(maxLength = 255)
        private String value;

        @com.aliyun.core.annotation.NameInMap("valueMode")
        @com.aliyun.core.annotation.Validation(required = true)
        private String valueMode;

        private MetadataSchema(Builder builder) {
            this.name = builder.name;
            this.type = builder.type;
            this.value = builder.value;
            this.valueMode = builder.valueMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MetadataSchema create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        /**
         * @return valueMode
         */
        public String getValueMode() {
            return this.valueMode;
        }

        public static final class Builder {
            private String name; 
            private String type; 
            private String value; 
            private String valueMode; 

            private Builder() {
            } 

            private Builder(MetadataSchema model) {
                this.name = model.name;
                this.type = model.type;
                this.value = model.value;
                this.valueMode = model.valueMode;
            } 

            /**
             * <p>The name of the metadata field for the knowledge base in the workspace. The name must be unique within the same schema and cannot occupy system control fields.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>department</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The data type of the field. Valid values: STRING, LONG, DOUBLE, BOOLEAN, and DATETIME. Uploaded and updated string values are parsed by the backend based on this type. Nested objects are not accepted.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>STRING</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The fixed value or system variable name. Supported system variables include DOCUMENT_NAME, FILE_TYPE, FILE_SIZE, DOCUMENT_UPLOAD_TIME, SOURCE_TYPE, SOURCE_URI, and SOURCE_MODIFIED_TIME. In this operation, DOCUMENT_* refers to the original asset. The variable names are retained for EB compatibility.</p>
             * 
             * <strong>example:</strong>
             * <p>engineering</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            /**
             * <p>The value mode. Valid values: CONSTANT (indicates a constant; if the value is not empty, a fixed value is used, and if no value is configured, the value is assigned during upload) and SYSTEM_VARIABLE (indicates that the value is generated by the system and cannot be overwritten by users). The value mode cannot be modified after the schema is created.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>CONSTANT</p>
             */
            public Builder valueMode(String valueMode) {
                this.valueMode = valueMode;
                return this;
            }

            public MetadataSchema build() {
                return new MetadataSchema(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class Audio extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chunkStrategy")
        private String chunkStrategy;

        @com.aliyun.core.annotation.NameInMap("segmentSeconds")
        @com.aliyun.core.annotation.Validation(maximum = 600, minimum = 1)
        private Integer segmentSeconds;

        private Audio(Builder builder) {
            this.chunkStrategy = builder.chunkStrategy;
            this.segmentSeconds = builder.segmentSeconds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Audio create() {
            return builder().build();
        }

        /**
         * @return chunkStrategy
         */
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        /**
         * @return segmentSeconds
         */
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

        public static final class Builder {
            private String chunkStrategy; 
            private Integer segmentSeconds; 

            private Builder() {
            } 

            private Builder(Audio model) {
                this.chunkStrategy = model.chunkStrategy;
                this.segmentSeconds = model.segmentSeconds;
            } 

            /**
             * <p>The audio chunking strategy. Valid values:</p>
             * <ul>
             * <li>AUTO: Automatically chunks audio based on speech content.</li>
             * <li>FIXED_DURATION: Chunks audio by a fixed duration.
             * Default value: AUTO.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>FIXED_DURATION</p>
             */
            public Builder chunkStrategy(String chunkStrategy) {
                this.chunkStrategy = chunkStrategy;
                return this;
            }

            /**
             * <p>The audio chunk duration in seconds. Valid values: an integer from 1 to 600. This parameter is required only when chunkStrategy is set to FIXED_DURATION. Do not specify this parameter for automatic chunking.</p>
             * 
             * <strong>example:</strong>
             * <p>6</p>
             */
            public Builder segmentSeconds(Integer segmentSeconds) {
                this.segmentSeconds = segmentSeconds;
                return this;
            }

            public Audio build() {
                return new Audio(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class Image extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chunkStrategy")
        private String chunkStrategy;

        @com.aliyun.core.annotation.NameInMap("embeddingDimension")
        private Integer embeddingDimension;

        @com.aliyun.core.annotation.NameInMap("embeddingModel")
        private String embeddingModel;

        private Image(Builder builder) {
            this.chunkStrategy = builder.chunkStrategy;
            this.embeddingDimension = builder.embeddingDimension;
            this.embeddingModel = builder.embeddingModel;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Image create() {
            return builder().build();
        }

        /**
         * @return chunkStrategy
         */
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        /**
         * @return embeddingDimension
         */
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        /**
         * @return embeddingModel
         */
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public static final class Builder {
            private String chunkStrategy; 
            private Integer embeddingDimension; 
            private String embeddingModel; 

            private Builder() {
            } 

            private Builder(Image model) {
                this.chunkStrategy = model.chunkStrategy;
                this.embeddingDimension = model.embeddingDimension;
                this.embeddingModel = model.embeddingModel;
            } 

            /**
             * <p>AUTO indicates automatic slicing by the system. SINGLE_IMAGE indicates one slice per image. The default value is AUTO in intelligent mode and SINGLE_IMAGE in custom mode.</p>
             * 
             * <strong>example:</strong>
             * <p>SINGLE_IMAGE</p>
             */
            public Builder chunkStrategy(String chunkStrategy) {
                this.chunkStrategy = chunkStrategy;
                return this;
            }

            /**
             * <p>If omitted, the value is selected by the system. Current default value: 1024. qwen3-vl-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen2.5-vl-embedding supports 512, 768, 1024, and 2048. tongyi-embedding-vision-plus supports 64, 128, 256, 512, 1024, and 1152.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder embeddingDimension(Integer embeddingDimension) {
                this.embeddingDimension = embeddingDimension;
                return this;
            }

            /**
             * <p>The vector model shared by embedded images in documents and independent images. If omitted, the model is selected based on the region where the knowledge base is located. Select a model available in the current region.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3-vl-embedding</p>
             */
            public Builder embeddingModel(String embeddingModel) {
                this.embeddingModel = embeddingModel;
                return this;
            }

            public Image build() {
                return new Image(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class ChunkConfigurationPreprocessRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("removeUrlsAndEmails")
        private Boolean removeUrlsAndEmails;

        @com.aliyun.core.annotation.NameInMap("replaceConsecutiveWhitespace")
        private Boolean replaceConsecutiveWhitespace;

        private ChunkConfigurationPreprocessRules(Builder builder) {
            this.removeUrlsAndEmails = builder.removeUrlsAndEmails;
            this.replaceConsecutiveWhitespace = builder.replaceConsecutiveWhitespace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ChunkConfigurationPreprocessRules create() {
            return builder().build();
        }

        /**
         * @return removeUrlsAndEmails
         */
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        /**
         * @return replaceConsecutiveWhitespace
         */
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

        public static final class Builder {
            private Boolean removeUrlsAndEmails; 
            private Boolean replaceConsecutiveWhitespace; 

            private Builder() {
            } 

            private Builder(ChunkConfigurationPreprocessRules model) {
                this.removeUrlsAndEmails = model.removeUrlsAndEmails;
                this.replaceConsecutiveWhitespace = model.replaceConsecutiveWhitespace;
            } 

            /**
             * <p>Specifies whether to remove URLs and email addresses during parsing.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder removeUrlsAndEmails(Boolean removeUrlsAndEmails) {
                this.removeUrlsAndEmails = removeUrlsAndEmails;
                return this;
            }

            /**
             * <p>Specifies whether to replace consecutive spaces, line breaks, and tabs with a single space.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder replaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
                this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
                return this;
            }

            public ChunkConfigurationPreprocessRules build() {
                return new ChunkConfigurationPreprocessRules(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class TextChunkConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("headingLevel")
        private Integer headingLevel;

        @com.aliyun.core.annotation.NameInMap("maxChunkSize")
        @com.aliyun.core.annotation.Validation(maximum = 6000, minimum = 1)
        private Integer maxChunkSize;

        @com.aliyun.core.annotation.NameInMap("overlapSize")
        private Integer overlapSize;

        @com.aliyun.core.annotation.NameInMap("preprocessRules")
        private ChunkConfigurationPreprocessRules preprocessRules;

        @com.aliyun.core.annotation.NameInMap("separator")
        @com.aliyun.core.annotation.Validation(maxLength = 32)
        private String separator;

        @com.aliyun.core.annotation.NameInMap("strategy")
        private String strategy;

        private TextChunkConfiguration(Builder builder) {
            this.headingLevel = builder.headingLevel;
            this.maxChunkSize = builder.maxChunkSize;
            this.overlapSize = builder.overlapSize;
            this.preprocessRules = builder.preprocessRules;
            this.separator = builder.separator;
            this.strategy = builder.strategy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TextChunkConfiguration create() {
            return builder().build();
        }

        /**
         * @return headingLevel
         */
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        /**
         * @return maxChunkSize
         */
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        /**
         * @return overlapSize
         */
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        /**
         * @return preprocessRules
         */
        public ChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        /**
         * @return separator
         */
        public String getSeparator() {
            return this.separator;
        }

        /**
         * @return strategy
         */
        public String getStrategy() {
            return this.strategy;
        }

        public static final class Builder {
            private Integer headingLevel; 
            private Integer maxChunkSize; 
            private Integer overlapSize; 
            private ChunkConfigurationPreprocessRules preprocessRules; 
            private String separator; 
            private String strategy; 

            private Builder() {
            } 

            private Builder(TextChunkConfiguration model) {
                this.headingLevel = model.headingLevel;
                this.maxChunkSize = model.maxChunkSize;
                this.overlapSize = model.overlapSize;
                this.preprocessRules = model.preprocessRules;
                this.separator = model.separator;
                this.strategy = model.strategy;
            } 

            /**
             * <p>This parameter takes effect only when the strategy is BY_HEADING. The heading level ranges from 1 to 6. Headings with a level number less than or equal to this value are used as chunk boundaries.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder headingLevel(Integer headingLevel) {
                this.headingLevel = headingLevel;
                return this;
            }

            /**
             * <p>The maximum number of characters per chunk. Valid values: 1 to 6000. Default value: 512.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder maxChunkSize(Integer maxChunkSize) {
                this.maxChunkSize = maxChunkSize;
                return this;
            }

            /**
             * <p>This parameter takes effect only when the strategy is BY_LENGTH. The number of overlapping characters between adjacent chunks. The value must be greater than or equal to 0 and less than maxChunkSize. Default value: 0.</p>
             * 
             * <strong>example:</strong>
             * <p>40</p>
             */
            public Builder overlapSize(Integer overlapSize) {
                this.overlapSize = overlapSize;
                return this;
            }

            /**
             * <p>The text preprocessing rules applied before chunking.</p>
             */
            public Builder preprocessRules(ChunkConfigurationPreprocessRules preprocessRules) {
                this.preprocessRules = preprocessRules;
                return this;
            }

            /**
             * <p>Required and non-empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole without using regular expressions. This parameter is ignored for other strategies.</p>
             * 
             * <strong>example:</strong>
             * <p>\n\n</p>
             */
            public Builder separator(String separator) {
                this.separator = separator;
                return this;
            }

            /**
             * <p>If omitted, the default value is AUTO, which indicates automatic chunking based on content. BY_SEPARATOR indicates chunking by separator.</p>
             * 
             * <strong>example:</strong>
             * <p>AUTO</p>
             */
            public Builder strategy(String strategy) {
                this.strategy = strategy;
                return this;
            }

            public TextChunkConfiguration build() {
                return new TextChunkConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class Text extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chunkConfiguration")
        private TextChunkConfiguration chunkConfiguration;

        @com.aliyun.core.annotation.NameInMap("embeddingDimension")
        private Integer embeddingDimension;

        @com.aliyun.core.annotation.NameInMap("embeddingModel")
        private String embeddingModel;

        private Text(Builder builder) {
            this.chunkConfiguration = builder.chunkConfiguration;
            this.embeddingDimension = builder.embeddingDimension;
            this.embeddingModel = builder.embeddingModel;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Text create() {
            return builder().build();
        }

        /**
         * @return chunkConfiguration
         */
        public TextChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        /**
         * @return embeddingDimension
         */
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        /**
         * @return embeddingModel
         */
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public static final class Builder {
            private TextChunkConfiguration chunkConfiguration; 
            private Integer embeddingDimension; 
            private String embeddingModel; 

            private Builder() {
            } 

            private Builder(Text model) {
                this.chunkConfiguration = model.chunkConfiguration;
                this.embeddingDimension = model.embeddingDimension;
                this.embeddingModel = model.embeddingModel;
            } 

            /**
             * <p>Automatic chunking is used by default. Modifications apply to newly uploaded or reprocessed documents.</p>
             */
            public Builder chunkConfiguration(TextChunkConfiguration chunkConfiguration) {
                this.chunkConfiguration = chunkConfiguration;
                return this;
            }

            /**
             * <p>Default value: 1024. text-embedding-v3 supports 64, 128, 256, 512, 768, and 1024. text-embedding-v4 supports 64, 128, 256, 512, 768, 1024, 1536, and 2048. qwen3.7-text-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen3.7-text-embedding-flash supports 256, 512, 768, and 1024. It cannot be modified after creation.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder embeddingDimension(Integer embeddingDimension) {
                this.embeddingDimension = embeddingDimension;
                return this;
            }

            /**
             * <p>Optional in custom mode. If omitted, the default value is text-embedding-v4. Omit this parameter in intelligent mode. It cannot be modified after creation.</p>
             * 
             * <strong>example:</strong>
             * <p>text-embedding-v4</p>
             */
            public Builder embeddingModel(String embeddingModel) {
                this.embeddingModel = embeddingModel;
                return this;
            }

            public Text build() {
                return new Text(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class Video extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chunkStrategy")
        private String chunkStrategy;

        @com.aliyun.core.annotation.NameInMap("embeddingDimension")
        private Integer embeddingDimension;

        @com.aliyun.core.annotation.NameInMap("embeddingModel")
        private String embeddingModel;

        @com.aliyun.core.annotation.NameInMap("segmentSeconds")
        @com.aliyun.core.annotation.Validation(maximum = 600, minimum = 1)
        private Integer segmentSeconds;

        private Video(Builder builder) {
            this.chunkStrategy = builder.chunkStrategy;
            this.embeddingDimension = builder.embeddingDimension;
            this.embeddingModel = builder.embeddingModel;
            this.segmentSeconds = builder.segmentSeconds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Video create() {
            return builder().build();
        }

        /**
         * @return chunkStrategy
         */
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        /**
         * @return embeddingDimension
         */
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        /**
         * @return embeddingModel
         */
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        /**
         * @return segmentSeconds
         */
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

        public static final class Builder {
            private String chunkStrategy; 
            private Integer embeddingDimension; 
            private String embeddingModel; 
            private Integer segmentSeconds; 

            private Builder() {
            } 

            private Builder(Video model) {
                this.chunkStrategy = model.chunkStrategy;
                this.embeddingDimension = model.embeddingDimension;
                this.embeddingModel = model.embeddingModel;
                this.segmentSeconds = model.segmentSeconds;
            } 

            /**
             * <p>The video chunking strategy. Valid values:</p>
             * <ul>
             * <li>AUTO: Automatically chunks video based on video content. This is the default value.</li>
             * <li>FIXED_DURATION: Chunks video by a fixed duration. The last chunk retains the remaining duration.
             * Default value: AUTO.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AUTO</p>
             */
            public Builder chunkStrategy(String chunkStrategy) {
                this.chunkStrategy = chunkStrategy;
                return this;
            }

            /**
             * <p>If omitted, the value is selected by the system. Current default value: 1024. qwen3-vl-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen2.5-vl-embedding supports 512, 768, 1024, and 2048. tongyi-embedding-vision-plus supports 64, 128, 256, 512, 1024, and 1152.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder embeddingDimension(Integer embeddingDimension) {
                this.embeddingDimension = embeddingDimension;
                return this;
            }

            /**
             * <p>The embedding model used for video chunk frames. If omitted, the model is selected based on the region of the knowledge base. Select a model available in the current region.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3-vl-embedding</p>
             */
            public Builder embeddingModel(String embeddingModel) {
                this.embeddingModel = embeddingModel;
                return this;
            }

            /**
             * <p>The video chunk duration in seconds. Valid values: an integer from 1 to 600. This parameter is required only when chunkStrategy is set to FIXED_DURATION. Do not specify this parameter for automatic chunking.</p>
             * 
             * <strong>example:</strong>
             * <p>6</p>
             */
            public Builder segmentSeconds(Integer segmentSeconds) {
                this.segmentSeconds = segmentSeconds;
                return this;
            }

            public Video build() {
                return new Video(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class Multimodal extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("assetTypes")
        private java.util.List<String> assetTypes;

        @com.aliyun.core.annotation.NameInMap("audio")
        private Audio audio;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("image")
        private Image image;

        @com.aliyun.core.annotation.NameInMap("text")
        private Text text;

        @com.aliyun.core.annotation.NameInMap("video")
        private Video video;

        private Multimodal(Builder builder) {
            this.assetTypes = builder.assetTypes;
            this.audio = builder.audio;
            this.enabled = builder.enabled;
            this.image = builder.image;
            this.text = builder.text;
            this.video = builder.video;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Multimodal create() {
            return builder().build();
        }

        /**
         * @return assetTypes
         */
        public java.util.List<String> getAssetTypes() {
            return this.assetTypes;
        }

        /**
         * @return audio
         */
        public Audio getAudio() {
            return this.audio;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return image
         */
        public Image getImage() {
            return this.image;
        }

        /**
         * @return text
         */
        public Text getText() {
            return this.text;
        }

        /**
         * @return video
         */
        public Video getVideo() {
            return this.video;
        }

        public static final class Builder {
            private java.util.List<String> assetTypes; 
            private Audio audio; 
            private Boolean enabled; 
            private Image image; 
            private Text text; 
            private Video video; 

            private Builder() {
            } 

            private Builder(Multimodal model) {
                this.assetTypes = model.assetTypes;
                this.audio = model.audio;
                this.enabled = model.enabled;
                this.image = model.image;
                this.text = model.text;
                this.video = model.video;
            } 

            /**
             * <p>If multimodal capabilities are disabled, only DOCUMENT is allowed. If multimodal capabilities are enabled and this parameter is omitted or an empty array is passed, all four types (DOCUMENT, IMAGE, AUDIO, and VIDEO) are supported by default. If a non-empty array is passed, only the listed types can be uploaded, and duplicates are not allowed. Pass [&quot;DOCUMENT&quot;] to allow only documents, or [&quot;IMAGE&quot;] to allow only independent images. When multimodal capabilities are enabled and document uploads are allowed, omitting IMAGE does not affect the extraction and retrieval of embedded images in documents. This setting does not restrict query inputs. The response returns the actual allowed upload types.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;IMAGE&quot;,&quot;VIDEO&quot;]</p>
             */
            public Builder assetTypes(java.util.List<String> assetTypes) {
                this.assetTypes = assetTypes;
                return this;
            }

            /**
             * <p>The audio processing configuration. Settings are available only when AUDIO uploads are allowed. A text embedding model is used after audio transcription. Omit audio to use the default configurations.</p>
             */
            public Builder audio(Audio audio) {
                this.audio = audio;
                return this;
            }

            /**
             * <p>Specifies whether to enable multimodal capabilities. Default value: false. If set to false, only the document body is parsed, and images in the document are not extracted separately. If set to true, the processing and retrieval of document illustrations and independent media are supported. This parameter cannot be modified after creation.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>Applies to both embedded images in documents and independent images. Omit the image parameter when using the default configurations.</p>
             */
            public Builder image(Image image) {
                this.image = image;
                return this;
            }

            /**
             * <p>The text embedding model, dimension, and chunking configuration in custom mode. This parameter can be omitted during creation. This field is not returned in intelligent mode.</p>
             */
            public Builder text(Text text) {
                this.text = text;
                return this;
            }

            /**
             * <p>The video processing configuration. Settings are available only when VIDEO uploads are allowed. Omit video to use the default configurations.</p>
             */
            public Builder video(Video video) {
                this.video = video;
                return this;
            }

            public Multimodal build() {
                return new Multimodal(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class SearchConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("rankAlgorithm")
        private String rankAlgorithm;

        @com.aliyun.core.annotation.NameInMap("rerankEnabled")
        private Boolean rerankEnabled;

        @com.aliyun.core.annotation.NameInMap("rerankModel")
        private String rerankModel;

        @com.aliyun.core.annotation.NameInMap("rrfK")
        private Integer rrfK;

        @com.aliyun.core.annotation.NameInMap("topK")
        @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
        private Integer topK;

        @com.aliyun.core.annotation.NameInMap("vectorWeight")
        @com.aliyun.core.annotation.Validation(maximum = 1)
        private Double vectorWeight;

        private SearchConfiguration(Builder builder) {
            this.mode = builder.mode;
            this.rankAlgorithm = builder.rankAlgorithm;
            this.rerankEnabled = builder.rerankEnabled;
            this.rerankModel = builder.rerankModel;
            this.rrfK = builder.rrfK;
            this.topK = builder.topK;
            this.vectorWeight = builder.vectorWeight;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SearchConfiguration create() {
            return builder().build();
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return rankAlgorithm
         */
        public String getRankAlgorithm() {
            return this.rankAlgorithm;
        }

        /**
         * @return rerankEnabled
         */
        public Boolean getRerankEnabled() {
            return this.rerankEnabled;
        }

        /**
         * @return rerankModel
         */
        public String getRerankModel() {
            return this.rerankModel;
        }

        /**
         * @return rrfK
         */
        public Integer getRrfK() {
            return this.rrfK;
        }

        /**
         * @return topK
         */
        public Integer getTopK() {
            return this.topK;
        }

        /**
         * @return vectorWeight
         */
        public Double getVectorWeight() {
            return this.vectorWeight;
        }

        public static final class Builder {
            private String mode; 
            private String rankAlgorithm; 
            private Boolean rerankEnabled; 
            private String rerankModel; 
            private Integer rrfK; 
            private Integer topK; 
            private Double vectorWeight; 

            private Builder() {
            } 

            private Builder(SearchConfiguration model) {
                this.mode = model.mode;
                this.rankAlgorithm = model.rankAlgorithm;
                this.rerankEnabled = model.rerankEnabled;
                this.rerankModel = model.rerankModel;
                this.rrfK = model.rrfK;
                this.topK = model.topK;
                this.vectorWeight = model.vectorWeight;
            } 

            /**
             * <p>The retrieve mode. Valid values:</p>
             * <ul>
             * <li>KEYWORD: Keyword retrieve.</li>
             * <li>VECTOR: Vector retrieve.</li>
             * <li>HYBRID: Hybrid retrieve.
             * The request parameter takes precedence over the knowledge base configuration. If neither is configured, HYBRID is used.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>HYBRID</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The fusion algorithm. Valid values:</p>
             * <ul>
             * <li>RRF: Reciprocal rank fusion.</li>
             * <li>WEIGHTED: Weighted normalization fusion.
             * This parameter takes effect only when the search mode is HYBRID. Default value: RRF.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>RRF</p>
             */
            public Builder rankAlgorithm(String rankAlgorithm) {
                this.rankAlgorithm = rankAlgorithm;
                return this;
            }

            /**
             * <p>Specifies whether reranking is enabled by default. This parameter applies to all three search modes. The request parameter overrides this configuration if explicitly specified. If neither is configured, the value is false.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder rerankEnabled(Boolean rerankEnabled) {
                this.rerankEnabled = rerankEnabled;
                return this;
            }

            /**
             * <p>The reranking model. Valid values: qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. The request parameter takes precedence over this configuration. If neither is configured, qwen3-rerank is used.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3-rerank</p>
             */
            public Builder rerankModel(String rerankModel) {
                this.rerankModel = rerankModel;
                return this;
            }

            /**
             * <p>The k parameter for RRF. The value must be greater than 0. Default value: 60.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder rrfK(Integer rrfK) {
                this.rrfK = rrfK;
                return this;
            }

            /**
             * <p>The default number of results to return. Maximum value: 100. The request parameter takes precedence over the knowledge base configuration. If neither is configured, 10 is used. The actual number of results may be less than this value after permission and published version filtering.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder topK(Integer topK) {
                this.topK = topK;
                return this;
            }

            /**
             * <p>The vector path weight for WEIGHTED fusion. Default value: 0.7. The keyword path weight is 1 minus this value.</p>
             * 
             * <strong>example:</strong>
             * <p>0.7</p>
             */
            public Builder vectorWeight(Double vectorWeight) {
                this.vectorWeight = vectorWeight;
                return this;
            }

            public SearchConfiguration build() {
                return new SearchConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListKnowledgeBasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListKnowledgeBasesResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("assetTagsEnabled")
        private Boolean assetTagsEnabled;

        @com.aliyun.core.annotation.NameInMap("chunkConfiguration")
        @Deprecated
        private ChunkConfiguration chunkConfiguration;

        @com.aliyun.core.annotation.NameInMap("configurationMode")
        private String configurationMode;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("embeddingDimension")
        @Deprecated
        private Integer embeddingDimension;

        @com.aliyun.core.annotation.NameInMap("embeddingModel")
        @Deprecated
        private String embeddingModel;

        @com.aliyun.core.annotation.NameInMap("encryption")
        private Encryption encryption;

        @com.aliyun.core.annotation.NameInMap("knowledgeBaseId")
        private String knowledgeBaseId;

        @com.aliyun.core.annotation.NameInMap("lastError")
        private LastError lastError;

        @com.aliyun.core.annotation.NameInMap("metadataSchema")
        private java.util.List<MetadataSchema> metadataSchema;

        @com.aliyun.core.annotation.NameInMap("multimodal")
        private Multimodal multimodal;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("searchConfiguration")
        private SearchConfiguration searchConfiguration;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("tenantId")
        private String tenantId;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        private String updatedAt;

        @com.aliyun.core.annotation.NameInMap("workspaceId")
        private String workspaceId;

        private Items(Builder builder) {
            this.assetTagsEnabled = builder.assetTagsEnabled;
            this.chunkConfiguration = builder.chunkConfiguration;
            this.configurationMode = builder.configurationMode;
            this.createdAt = builder.createdAt;
            this.description = builder.description;
            this.embeddingDimension = builder.embeddingDimension;
            this.embeddingModel = builder.embeddingModel;
            this.encryption = builder.encryption;
            this.knowledgeBaseId = builder.knowledgeBaseId;
            this.lastError = builder.lastError;
            this.metadataSchema = builder.metadataSchema;
            this.multimodal = builder.multimodal;
            this.name = builder.name;
            this.regionId = builder.regionId;
            this.searchConfiguration = builder.searchConfiguration;
            this.status = builder.status;
            this.tenantId = builder.tenantId;
            this.updatedAt = builder.updatedAt;
            this.workspaceId = builder.workspaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return assetTagsEnabled
         */
        public Boolean getAssetTagsEnabled() {
            return this.assetTagsEnabled;
        }

        /**
         * @return chunkConfiguration
         */
        public ChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        /**
         * @return configurationMode
         */
        public String getConfigurationMode() {
            return this.configurationMode;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return embeddingDimension
         */
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        /**
         * @return embeddingModel
         */
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        /**
         * @return encryption
         */
        public Encryption getEncryption() {
            return this.encryption;
        }

        /**
         * @return knowledgeBaseId
         */
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        /**
         * @return lastError
         */
        public LastError getLastError() {
            return this.lastError;
        }

        /**
         * @return metadataSchema
         */
        public java.util.List<MetadataSchema> getMetadataSchema() {
            return this.metadataSchema;
        }

        /**
         * @return multimodal
         */
        public Multimodal getMultimodal() {
            return this.multimodal;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return searchConfiguration
         */
        public SearchConfiguration getSearchConfiguration() {
            return this.searchConfiguration;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return tenantId
         */
        public String getTenantId() {
            return this.tenantId;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        /**
         * @return workspaceId
         */
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        public static final class Builder {
            private Boolean assetTagsEnabled; 
            private ChunkConfiguration chunkConfiguration; 
            private String configurationMode; 
            private String createdAt; 
            private String description; 
            private Integer embeddingDimension; 
            private String embeddingModel; 
            private Encryption encryption; 
            private String knowledgeBaseId; 
            private LastError lastError; 
            private java.util.List<MetadataSchema> metadataSchema; 
            private Multimodal multimodal; 
            private String name; 
            private String regionId; 
            private SearchConfiguration searchConfiguration; 
            private String status; 
            private String tenantId; 
            private String updatedAt; 
            private String workspaceId; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.assetTagsEnabled = model.assetTagsEnabled;
                this.chunkConfiguration = model.chunkConfiguration;
                this.configurationMode = model.configurationMode;
                this.createdAt = model.createdAt;
                this.description = model.description;
                this.embeddingDimension = model.embeddingDimension;
                this.embeddingModel = model.embeddingModel;
                this.encryption = model.encryption;
                this.knowledgeBaseId = model.knowledgeBaseId;
                this.lastError = model.lastError;
                this.metadataSchema = model.metadataSchema;
                this.multimodal = model.multimodal;
                this.name = model.name;
                this.regionId = model.regionId;
                this.searchConfiguration = model.searchConfiguration;
                this.status = model.status;
                this.tenantId = model.tenantId;
                this.updatedAt = model.updatedAt;
                this.workspaceId = model.workspaceId;
            } 

            /**
             * <p>Specifies whether asset tags can be set and filtered by using the tags parameter of SearchKnowledgeBase.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder assetTagsEnabled(Boolean assetTagsEnabled) {
                this.assetTagsEnabled = assetTagsEnabled;
                return this;
            }

            /**
             * <p>The valid configuration with default values resolved. This configuration affects only subsequently uploaded or explicitly reprocessed assets.</p>
             */
            public Builder chunkConfiguration(ChunkConfiguration chunkConfiguration) {
                this.chunkConfiguration = chunkConfiguration;
                return this;
            }

            /**
             * <p>The configuration mode selected during creation. AUTO indicates intelligent configuration, and CUSTOM indicates custom configuration. The mode cannot be changed after creation.</p>
             * 
             * <strong>example:</strong>
             * <p>AUTO</p>
             */
            public Builder configurationMode(String configurationMode) {
                this.configurationMode = configurationMode;
                return this;
            }

            /**
             * <p>The creation time in ISO 8601 UTC format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-27T02:00:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>Product documentation</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The vector dimensions that actually take effect. Default value: 1024. It cannot be modified after creation.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder embeddingDimension(Integer embeddingDimension) {
                this.embeddingDimension = embeddingDimension;
                return this;
            }

            /**
             * <p>The name of the model that actually takes effect. It cannot be modified after creation. Default value: text-embedding-v4.</p>
             * 
             * <strong>example:</strong>
             * <p>text-embedding-v4</p>
             */
            public Builder embeddingModel(String embeddingModel) {
                this.embeddingModel = embeddingModel;
                return this;
            }

            /**
             * <p>The encryption configuration of the knowledge base. To query the real-time key usage status, call GetKnowledgeBase.</p>
             */
            public Builder encryption(Encryption encryption) {
                this.encryption = encryption;
                return this;
            }

            /**
             * <p>The stable knowledge base ID generated by the platform. It is persistently bound to the tenantId and workspaceId. Queries and modifications must verify all three identifiers simultaneously. Access based solely on the ID is not allowed.</p>
             * 
             * <strong>example:</strong>
             * <p>kb-001</p>
             */
            public Builder knowledgeBaseId(String knowledgeBaseId) {
                this.knowledgeBaseId = knowledgeBaseId;
                return this;
            }

            /**
             * <p>The desensitized error summary when a lifecycle operation fails.</p>
             */
            public Builder lastError(LastError lastError) {
                this.lastError = lastError;
                return this;
            }

            /**
             * <p>The metadata schema. It is determined upon creation and cannot be modified afterwards. It includes constant or system variable configurations.</p>
             */
            public Builder metadataSchema(java.util.List<MetadataSchema> metadataSchema) {
                this.metadataSchema = metadataSchema;
                return this;
            }

            /**
             * <p>In intelligent mode, only the multimodal switch enabled and the actually allowed file types assetTypes are returned. In custom mode, text configurations are returned through multimodal.text, and enabled image, audio, and video configurations are also returned. When creating a knowledge base, if any of embeddingModel, embeddingDimension, or chunkConfiguration is passed at the top level, the response also returns these three items at the top level. Updates do not change the return location.</p>
             */
            public Builder multimodal(Multimodal multimodal) {
                this.multimodal = multimodal;
                return this;
            }

            /**
             * <p>The display name of the knowledge base.</p>
             * 
             * <strong>example:</strong>
             * <p>product-docs</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The region where the knowledge base resides. This is consistent with the workspace to which the knowledge base belongs and is maintained by the server.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The valid search configuration with platform default values resolved. This configuration can be overridden by a single search request.</p>
             */
            public Builder searchConfiguration(SearchConfiguration searchConfiguration) {
                this.searchConfiguration = searchConfiguration;
                return this;
            }

            /**
             * <p>You can query the creation progress by using GetKnowledgeBase and ListKnowledgeBases. Creating indicates that the knowledge base is being created, Active indicates that the creation is successful, and CreateFailed indicates that the creation failed. A deletion acceptance response may return Deleting, DeleteFailed, or Deleted. After a deletion is accepted, GetKnowledgeBase returns that the resource does not exist, ListKnowledgeBases no longer displays the resource, and the system continues to clean up the resource in the background. For the cause of a creation failure, see lastError.</p>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The read-only tenant ownership. It is resolved by Magic based on the trusted gateway call identity and bound during creation. It matches the tenant of the associated workspace. Client-specified or modified values are not accepted.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder tenantId(String tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The creation time in ISO 8601 UTC format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-27T02:05:00Z</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            /**
             * <p>The AgentCore workspace to which the resource belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>ws-001</p>
             */
            public Builder workspaceId(String workspaceId) {
                this.workspaceId = workspaceId;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
