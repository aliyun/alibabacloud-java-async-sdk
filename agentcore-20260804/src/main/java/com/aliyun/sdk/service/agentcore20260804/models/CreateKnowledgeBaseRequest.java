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
 * {@link CreateKnowledgeBaseRequest} extends {@link RequestModel}
 *
 * <p>CreateKnowledgeBaseRequest</p>
 */
public class CreateKnowledgeBaseRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private CreateKnowledgeBaseRequestBody body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private CreateKnowledgeBaseRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.body = builder.body;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateKnowledgeBaseRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return body
     */
    public CreateKnowledgeBaseRequestBody getBody() {
        return this.body;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateKnowledgeBaseRequest, Builder> {
        private String workspaceId; 
        private CreateKnowledgeBaseRequestBody body; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateKnowledgeBaseRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.body = request.body;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>Magic resolves the tenantId from the trusted gateway call identity and verifies workspace ownership. The knowledge base is created or accessed within this tenant and workspace. You cannot query the knowledge base across tenants solely by using the knowledgeBaseId.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-2f5f9c5a8d0e4c3b</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The request parameters for creating a knowledge base.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(CreateKnowledgeBaseRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        /**
         * <p>The optional idempotency token for the creation request. If provided, it must be a non-blank string with a maximum length of 128 characters. Within the same workspace, the same token and identical request return the original result, while a different request returns IdempotencyConflict. If not provided, each call is processed as a new request, and idempotency across request retries is not guaranteed. Creation with the same name is still subject to the name uniqueness constraint.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-create-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public CreateKnowledgeBaseRequest build() {
            return new CreateKnowledgeBaseRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The heading level. This parameter is required when the strategy is BY_HEADING. Valid values: 1 to 6. Headings with a level less than or equal to this value are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence chunking. Documents without headings fall back to intelligent chunking. This parameter is ignored for other strategies and is validated by the backend based on the strategy.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder headingLevel(Integer headingLevel) {
                this.headingLevel = headingLevel;
                return this;
            }

            /**
             * <p>The maximum chunk size. Valid values: 1 to 6000 characters. This parameter uses the character length metric of EB, not the token count. If omitted, the server-side default value is used.</p>
             * 
             * <strong>example:</strong>
             * <p>512</p>
             */
            public Builder maxChunkSize(Integer maxChunkSize) {
                this.maxChunkSize = maxChunkSize;
                return this;
            }

            /**
             * <p>The overlap size in characters. This parameter takes effect only when the strategy is BY_LENGTH. Default value: 0. The valid value must be greater than or equal to 0 and less than the valid maxChunkSize, ensuring that the chunk size does not exceed the maximum limit after overlapping. This parameter is ignored for other strategies and is validated by the backend based on the strategy.</p>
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
             * <p>The separator. This parameter is required and cannot be empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole without using regular expressions. This parameter is ignored for other strategies.</p>
             * 
             * <strong>example:</strong>
             * <p>\n\n</p>
             */
            public Builder separator(String separator) {
                this.separator = separator;
                return this;
            }

            /**
             * <p>The saved chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for backward compatibility with historical configurations. Only AUTO and BY_SEPARATOR are accepted when creating or updating configurations in the current phase.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
     */
    public static class Encryption extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("kmsInstanceRef")
        @com.aliyun.core.annotation.Validation(maxLength = 128)
        private String kmsInstanceRef;

        @com.aliyun.core.annotation.NameInMap("kmsKeyId")
        @com.aliyun.core.annotation.Validation(maxLength = 256)
        private String kmsKeyId;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        private Encryption(Builder builder) {
            this.kmsInstanceRef = builder.kmsInstanceRef;
            this.kmsKeyId = builder.kmsKeyId;
            this.mode = builder.mode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Encryption create() {
            return builder().build();
        }

        /**
         * @return kmsInstanceRef
         */
        public String getKmsInstanceRef() {
            return this.kmsInstanceRef;
        }

        /**
         * @return kmsKeyId
         */
        public String getKmsKeyId() {
            return this.kmsKeyId;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        public static final class Builder {
            private String kmsInstanceRef; 
            private String kmsKeyId; 
            private String mode; 

            private Builder() {
            } 

            private Builder(Encryption model) {
                this.kmsInstanceRef = model.kmsInstanceRef;
                this.kmsKeyId = model.kmsKeyId;
                this.mode = model.mode;
            } 

            /**
             * <p>The ID of the KMS instance. Provide this parameter only when the KMS instance to which the bound key belongs needs to be explicitly located.</p>
             * 
             * <strong>example:</strong>
             * <p>kst-example</p>
             */
            public Builder kmsInstanceRef(String kmsInstanceRef) {
                this.kmsInstanceRef = kmsInstanceRef;
                return this;
            }

            /**
             * <p>Key ID of the customer-managed key. This parameter is required when you select a customer-managed key. The value must be key ID or ARN of an immutable KMS key in the same account and region.</p>
             * 
             * <strong>example:</strong>
             * <p>key-example</p>
             */
            public Builder kmsKeyId(String kmsKeyId) {
                this.kmsKeyId = kmsKeyId;
                return this;
            }

            /**
             * <p>The encryption pattern. NONE indicates that resource-level KMS encryption is not enabled and the default configurations of the shared OSS bucket are used. PLATFORM_MANAGED indicates platform-managed encryption. CUSTOMER_MANAGED indicates customer-managed keys. You can pass the key parameter only in the CUSTOMER_MANAGED pattern.</p>
             * 
             * <strong>example:</strong>
             * <p>NONE</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            public Encryption build() {
                return new Encryption(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The name of the metadata field for the knowledge base within the workspace. It must be unique within the same schema and cannot occupy system-controlled fields.</p>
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
             * <p>The type of the field. Valid values: STRING, LONG, DOUBLE, BOOLEAN, or DATETIME. Uploaded and updated string values are parsed by the backend according to this type. Nested objects are not accepted.</p>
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
             * <p>The fixed value or system variable name. The following variables are retained: DOCUMENT_NAME, FILE_TYPE, FILE_SIZE, DOCUMENT_UPLOAD_TIME, SOURCE_TYPE, SOURCE_URI, and SOURCE_MODIFIED_TIME. DOCUMENT_* refers to the original asset in this operation, and the variable names are retained for EB compatibility.</p>
             * 
             * <strong>example:</strong>
             * <p>engineering</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            /**
             * <p>Specifies the value mode. Valid values:</p>
             * <ul>
             * <li>CONSTANT: Indicates a constant. If the value is not empty, a fixed value is used. If no value is configured, the value is assigned during upload.</li>
             * <li>SYSTEM_VARIABLE: Indicates that the value is generated by the system and cannot be overwritten by the customer.
             * The mode cannot be modified after the schema is created.</li>
             * </ul>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The audio slicing strategy. AUTO indicates automatic slicing based on speech content. FIXED_DURATION indicates slicing by fixed duration. Default value: AUTO.</p>
             * 
             * <strong>example:</strong>
             * <p>FIXED_DURATION</p>
             */
            public Builder chunkStrategy(String chunkStrategy) {
                this.chunkStrategy = chunkStrategy;
                return this;
            }

            /**
             * <p>The duration of each audio slice in seconds. Valid values: integers from 1 to 600. This parameter is required only when chunkStrategy is set to FIXED_DURATION. Do not pass this parameter when automatic slicing is used.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The image slicing strategy. AUTO indicates automatic slicing by the system. SINGLE_IMAGE indicates one slice per image. Default value in intelligent mode: AUTO. Default value in custom mode: SINGLE_IMAGE.</p>
             * 
             * <strong>example:</strong>
             * <p>SINGLE_IMAGE</p>
             */
            public Builder chunkStrategy(String chunkStrategy) {
                this.chunkStrategy = chunkStrategy;
                return this;
            }

            /**
             * <p>The image embedding dimension. If omitted, the value is selected by the system. Current default value: 1024. qwen3-vl-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen2.5-vl-embedding supports 512, 768, 1024, and 2048. tongyi-embedding-vision-plus supports 64, 128, 256, 512, 1024, and 1152.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder embeddingDimension(Integer embeddingDimension) {
                this.embeddingDimension = embeddingDimension;
                return this;
            }

            /**
             * <p>The embedding model shared by embedded images in documents and standalone images. If omitted, the model is selected based on the region of the knowledge base. Select a model available in the current region.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The heading level for chunking. This parameter takes effect only when the strategy is BY_HEADING. Valid values: 1 to 6. Headings with a level less than or equal to this value are used as chunk boundaries.</p>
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
             * <p>The number of overlapping characters between adjacent chunks. This parameter takes effect only when the strategy is BY_LENGTH. The value must be greater than or equal to 0 and less than maxChunkSize. Default value: 0.</p>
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
             * <p>The separator. This parameter is required and cannot be empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole without using regular expressions. This parameter is ignored for other strategies.</p>
             * 
             * <strong>example:</strong>
             * <p>\n\n</p>
             */
            public Builder separator(String separator) {
                this.separator = separator;
                return this;
            }

            /**
             * <p>The chunking strategy. If omitted, the default value is AUTO, which chunks content automatically. BY_SEPARATOR indicates chunking by separator.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The text chunking configuration. By default, automatic chunking is used. Modifications apply to newly uploaded or reprocessed documents.</p>
             */
            public Builder chunkConfiguration(TextChunkConfiguration chunkConfiguration) {
                this.chunkConfiguration = chunkConfiguration;
                return this;
            }

            /**
             * <p>The text embedding dimension. Default value: 1024. text-embedding-v3 supports 64, 128, 256, 512, 768, and 1024. text-embedding-v4 supports 64, 128, 256, 512, 768, 1024, 1536, and 2048. qwen3.7-text-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen3.7-text-embedding-flash supports 256, 512, 768, and 1024. This parameter cannot be modified after creation.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder embeddingDimension(Integer embeddingDimension) {
                this.embeddingDimension = embeddingDimension;
                return this;
            }

            /**
             * <p>The text embedding model. This parameter is optional in custom mode. If omitted, the default value is text-embedding-v4. Omit this parameter in intelligent mode. This parameter cannot be modified after creation.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The video slicing strategy. Default value: AUTO, which slices video content automatically. When explicitly set to FIXED_DURATION, the video is sliced by fixed duration, and the last slice retains the remaining duration.</p>
             * 
             * <strong>example:</strong>
             * <p>AUTO</p>
             */
            public Builder chunkStrategy(String chunkStrategy) {
                this.chunkStrategy = chunkStrategy;
                return this;
            }

            /**
             * <p>The image embedding dimension. If omitted, the value is selected by the system. Current default value: 1024. qwen3-vl-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen2.5-vl-embedding supports 512, 768, 1024, and 2048. tongyi-embedding-vision-plus supports 64, 128, 256, 512, 1024, and 1152.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder embeddingDimension(Integer embeddingDimension) {
                this.embeddingDimension = embeddingDimension;
                return this;
            }

            /**
             * <p>The embedding model used for video slice frames. If omitted, the model is selected based on the region of the knowledge base. Select a model available in the current region.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3-vl-embedding</p>
             */
            public Builder embeddingModel(String embeddingModel) {
                this.embeddingModel = embeddingModel;
                return this;
            }

            /**
             * <p>The duration of each video slice in seconds. This parameter is required only when chunkStrategy is set to FIXED_DURATION. Valid values: integers from 1 to 600. Do not pass this parameter when automatic slicing is used.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The allowed file types for upload. When multimodal is disabled, only DOCUMENT is allowed. When multimodal is enabled and this parameter is omitted or an empty array is passed, all four types (DOCUMENT, IMAGE, AUDIO, and VIDEO) are supported by default. If a non-empty array is passed, only the listed types can be uploaded, and duplicates are not allowed. Pass [&quot;DOCUMENT&quot;] to allow only documents, or [&quot;IMAGE&quot;] to allow only standalone images. When multimodal is enabled and document uploads are allowed, omitting IMAGE does not affect the extraction and retrieval of embedded images in documents. This setting does not restrict query inputs. The response returns the actual allowed upload types.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;IMAGE&quot;,&quot;VIDEO&quot;]</p>
             */
            public Builder assetTypes(java.util.List<String> assetTypes) {
                this.assetTypes = assetTypes;
                return this;
            }

            /**
             * <p>The audio processing configuration. Settings can be configured only when AUDIO uploads are allowed. After audio transcription, the text embedding model is used. Omit the audio parameter to use the default configurations.</p>
             */
            public Builder audio(Audio audio) {
                this.audio = audio;
                return this;
            }

            /**
             * <p>Specifies whether multimodal is enabled. Default value: false. If set to false, only the document body is parsed, and images in the document are not extracted separately. If set to true, the processing and retrieval of document illustrations and standalone media are supported. This parameter cannot be modified after creation.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The image processing configuration. This configuration applies to both embedded images in documents and standalone images. Omit the image parameter to use the default configurations.</p>
             */
            public Builder image(Image image) {
                this.image = image;
                return this;
            }

            /**
             * <p>The text embedding model, dimensions, and chunking configuration in custom mode. This parameter can be omitted during creation. This field is not returned in intelligent mode.</p>
             */
            public Builder text(Text text) {
                this.text = text;
                return this;
            }

            /**
             * <p>The video processing configuration. Settings can be configured only when VIDEO uploads are allowed. Omit the video parameter to use the default configurations.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The search mode. KEYWORD indicates keyword retrieval, VECTOR indicates vector retrieval, and HYBRID indicates hybrid retrieval. The value specified in the request takes precedence over the knowledge base configuration. If neither is specified, HYBRID is used.</p>
             * 
             * <strong>example:</strong>
             * <p>HYBRID</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The rank fusion algorithm. RRF indicates reciprocal rank fusion, and WEIGHTED indicates weighted normalized fusion. This parameter takes effect only when the search mode is HYBRID. The default value is RRF.</p>
             * 
             * <strong>example:</strong>
             * <p>RRF</p>
             */
            public Builder rankAlgorithm(String rankAlgorithm) {
                this.rankAlgorithm = rankAlgorithm;
                return this;
            }

            /**
             * <p>Specifies whether to enable reranking by default. This parameter applies to all three search modes. The value explicitly specified in the request overrides this configuration. If neither is specified, the default value is false.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder rerankEnabled(Boolean rerankEnabled) {
                this.rerankEnabled = rerankEnabled;
                return this;
            }

            /**
             * <p>The reranking model. Supported models include qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. The value specified in the request takes precedence over this configuration. If neither is specified, qwen3-rerank is used.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3-rerank</p>
             */
            public Builder rerankModel(String rerankModel) {
                this.rerankModel = rerankModel;
                return this;
            }

            /**
             * <p>The k parameter for RRF. The default value is 60. The value must be greater than 0.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder rrfK(Integer rrfK) {
                this.rrfK = rrfK;
                return this;
            }

            /**
             * <p>The default number of results to return. A maximum of 100 results can be returned. The value specified in the request takes precedence over the knowledge base configuration. If neither is specified, 10 is used. The actual number of returned results may be less than this value after permission and published version filtering.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder topK(Integer topK) {
                this.topK = topK;
                return this;
            }

            /**
             * <p>The vector weight for the WEIGHTED algorithm. The default value is 0.7. The keyword weight is 1 minus this value.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
     */
    public static class CreateKnowledgeBaseRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chunkConfiguration")
        @Deprecated
        private ChunkConfiguration chunkConfiguration;

        @com.aliyun.core.annotation.NameInMap("configurationMode")
        private String configurationMode;

        @com.aliyun.core.annotation.NameInMap("description")
        @com.aliyun.core.annotation.Validation(maxLength = 255)
        private String description;

        @com.aliyun.core.annotation.NameInMap("embeddingDimension")
        @Deprecated
        private Integer embeddingDimension;

        @com.aliyun.core.annotation.NameInMap("embeddingModel")
        @Deprecated
        private String embeddingModel;

        @com.aliyun.core.annotation.NameInMap("encryption")
        private Encryption encryption;

        @com.aliyun.core.annotation.NameInMap("metadataSchema")
        private java.util.List<MetadataSchema> metadataSchema;

        @com.aliyun.core.annotation.NameInMap("multimodal")
        private Multimodal multimodal;

        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 127)
        private String name;

        @com.aliyun.core.annotation.NameInMap("searchConfiguration")
        private SearchConfiguration searchConfiguration;

        private CreateKnowledgeBaseRequestBody(Builder builder) {
            this.chunkConfiguration = builder.chunkConfiguration;
            this.configurationMode = builder.configurationMode;
            this.description = builder.description;
            this.embeddingDimension = builder.embeddingDimension;
            this.embeddingModel = builder.embeddingModel;
            this.encryption = builder.encryption;
            this.metadataSchema = builder.metadataSchema;
            this.multimodal = builder.multimodal;
            this.name = builder.name;
            this.searchConfiguration = builder.searchConfiguration;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateKnowledgeBaseRequestBody create() {
            return builder().build();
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
         * @return searchConfiguration
         */
        public SearchConfiguration getSearchConfiguration() {
            return this.searchConfiguration;
        }

        public static final class Builder {
            private ChunkConfiguration chunkConfiguration; 
            private String configurationMode; 
            private String description; 
            private Integer embeddingDimension; 
            private String embeddingModel; 
            private Encryption encryption; 
            private java.util.List<MetadataSchema> metadataSchema; 
            private Multimodal multimodal; 
            private String name; 
            private SearchConfiguration searchConfiguration; 

            private Builder() {
            } 

            private Builder(CreateKnowledgeBaseRequestBody model) {
                this.chunkConfiguration = model.chunkConfiguration;
                this.configurationMode = model.configurationMode;
                this.description = model.description;
                this.embeddingDimension = model.embeddingDimension;
                this.embeddingModel = model.embeddingModel;
                this.encryption = model.encryption;
                this.metadataSchema = model.metadataSchema;
                this.multimodal = model.multimodal;
                this.name = model.name;
                this.searchConfiguration = model.searchConfiguration;
            } 

            /**
             * <p>The valid configuration with parsed default values. This configuration affects only subsequently newly uploaded or explicitly reprocessed assets.</p>
             */
            public Builder chunkConfiguration(ChunkConfiguration chunkConfiguration) {
                this.chunkConfiguration = chunkConfiguration;
                return this;
            }

            /**
             * <p>Specifies the configuration mode of the knowledge base. Valid values:</p>
             * <ul>
             * <li>AUTO: The system selects the model, dimensions, chunking, and retrieval strategies. You can specify the multimodal switch, upload type, metadata, and number of returned results.</li>
             * <li>CUSTOM: You can configure each parameter individually.
             * If omitted, CUSTOM is used. The mode cannot be changed after creation.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AUTO</p>
             */
            public Builder configurationMode(String configurationMode) {
                this.configurationMode = configurationMode;
                return this;
            }

            /**
             * <p>The description of the knowledge base.</p>
             * 
             * <strong>example:</strong>
             * <p>Product documentation knowledge base</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>If omitted, the default model dimension of 1024 is used. text-embedding-v3 supports 64, 128, 256, 512, 768, and 1024. text-embedding-v4 supports 64, 128, 256, 512, 768, 1024, 1536, and 2048. qwen3.7-text-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen3.7-text-embedding-flash supports 256, 512, 768, and 1024. The dimension cannot be modified after creation.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder embeddingDimension(Integer embeddingDimension) {
                this.embeddingDimension = embeddingDimension;
                return this;
            }

            /**
             * <p>Only the listed Model Studio Qwen series models are supported. If omitted, the default value is text-embedding-v4. The model cannot be modified after creation. To change the model, you must rebuild the knowledge base.</p>
             * 
             * <strong>example:</strong>
             * <p>text-embedding-v4</p>
             */
            public Builder embeddingModel(String embeddingModel) {
                this.embeddingModel = embeddingModel;
                return this;
            }

            /**
             * <p>The data encryption configuration. When creating a knowledge base, you can choose no encryption, platform-managed encryption, or customer-managed keys. If the encryption parameter is omitted, the default value is NONE, which means KMS encryption is not enabled for the knowledge base. The customer-managed key must belong to the same account and region as the workspace.</p>
             */
            public Builder encryption(Encryption encryption) {
                this.encryption = encryption;
                return this;
            }

            /**
             * <p>Declares the metadata fields that can be used by assets. The fields cannot be modified after creation. If omitted, user metadata is not used.</p>
             */
            public Builder metadataSchema(java.util.List<MetadataSchema> metadataSchema) {
                this.metadataSchema = metadataSchema;
                return this;
            }

            /**
             * <p>The multimodal configuration. If multimodal is omitted or enabled is set to false, only document uploads and text queries are supported, and images in documents are ignored. Images, audio, and video can be configured only when enabled is explicitly set to true. When enabled, images in documents are extracted by default, and you can upload documents, images, audio, and video. If assetTypes is omitted or an empty array is passed, all four types are supported. TEXT, IMAGE, AUDIO, and VIDEO queries are not restricted by assetTypes. In intelligent mode, only enabled and assetTypes can be set. In custom mode, you can configure each content type separately by using text, image, audio, and video. The switch, upload types, embedding model, and dimensions cannot be modified after creation.</p>
             */
            public Builder multimodal(Multimodal multimodal) {
                this.multimodal = multimodal;
                return this;
            }

            /**
             * <p>The name of the knowledge base within the workspace.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>product-docs</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The default search configuration at the knowledge base level. It takes effect when the corresponding parameters are not specified in the search request and can be modified by calling UpdateKnowledgeBase.</p>
             */
            public Builder searchConfiguration(SearchConfiguration searchConfiguration) {
                this.searchConfiguration = searchConfiguration;
                return this;
            }

            public CreateKnowledgeBaseRequestBody build() {
                return new CreateKnowledgeBaseRequestBody(this);
            } 

        } 

    }
}
