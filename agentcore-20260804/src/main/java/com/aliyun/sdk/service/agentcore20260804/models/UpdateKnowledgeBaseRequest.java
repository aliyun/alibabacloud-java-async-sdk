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
 * {@link UpdateKnowledgeBaseRequest} extends {@link RequestModel}
 *
 * <p>UpdateKnowledgeBaseRequest</p>
 */
public class UpdateKnowledgeBaseRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("knowledgeBaseId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String knowledgeBaseId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private UpdateKnowledgeBaseRequestBody body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private UpdateKnowledgeBaseRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.knowledgeBaseId = builder.knowledgeBaseId;
        this.body = builder.body;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateKnowledgeBaseRequest create() {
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
     * @return knowledgeBaseId
     */
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    /**
     * @return body
     */
    public UpdateKnowledgeBaseRequestBody getBody() {
        return this.body;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<UpdateKnowledgeBaseRequest, Builder> {
        private String workspaceId; 
        private String knowledgeBaseId; 
        private UpdateKnowledgeBaseRequestBody body; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(UpdateKnowledgeBaseRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.knowledgeBaseId = request.knowledgeBaseId;
            this.body = request.body;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The ID of the AgentCore workspace. The system resolves the tenant ID from the trusted gateway identity and verifies workspace ownership. A knowledge base is created or accessed within this tenant and workspace. Cross-tenant queries are not supported by using only the knowledge base ID.</p>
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
         * <p>The unique identifier of the knowledge base.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-2f5f9c5a8d0e4c3b</p>
         */
        public Builder knowledgeBaseId(String knowledgeBaseId) {
            this.putPathParameter("knowledgeBaseId", knowledgeBaseId);
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }

        /**
         * <p>The request body for updating a knowledge base. You must specify at least one field to update. Unspecified fields remain unchanged. To clear the description, pass an empty string to the description field. If the description field is omitted, the description is not modified.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(UpdateKnowledgeBaseRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        /**
         * <p>Optional. The client token for idempotency. If a retry is performed on the same knowledge base with the same client token and the same update content, the accepted result is returned without further modifications. If the content is different, an IdempotencyConflict error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-update-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public UpdateKnowledgeBaseRequest build() {
            return new UpdateKnowledgeBaseRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>UpdateKnowledgeBaseRequest</p>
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
     * {@link UpdateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>UpdateKnowledgeBaseRequest</p>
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
             * <p>The heading level used as chunk boundaries. This parameter is required when the strategy is set to BY_HEADING. Valid values: 1 to 6. Headings with a level less than or equal to this value are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence chunking. Documents without headings fall back to intelligent chunking. This parameter is ignored for other strategies and is validated by the backend based on the strategy.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder headingLevel(Integer headingLevel) {
                this.headingLevel = headingLevel;
                return this;
            }

            /**
             * <p>The maximum number of characters in a chunk. Valid values: 1 to 6000. The length is measured in characters rather than tokens. If omitted, the server-side default value is used.</p>
             * 
             * <strong>example:</strong>
             * <p>512</p>
             */
            public Builder maxChunkSize(Integer maxChunkSize) {
                this.maxChunkSize = maxChunkSize;
                return this;
            }

            /**
             * <p>The number of overlapping characters between adjacent chunks. This parameter takes effect only when the strategy is set to BY_LENGTH. The unit is characters. Default value: 0. Valid values: 0 to a value less than the effective maxChunkSize, ensuring that the total length after overlapping does not exceed the maximum chunk size. This parameter is ignored for other strategies and is validated by the backend based on the strategy.</p>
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
             * <p>The separator. This parameter is required and cannot be empty when the strategy is set to BY_SEPARATOR. The system matches the separator as a literal string without using regular expressions. This parameter is ignored for other strategies.</p>
             * 
             * <strong>example:</strong>
             * <p>\n\n</p>
             */
            public Builder separator(String separator) {
                this.separator = separator;
                return this;
            }

            /**
             * <p>The saved chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for backward compatibility with historical configurations. Only AUTO and BY_SEPARATOR are accepted when you create or update a configuration in the first phase.</p>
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
     * {@link UpdateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>UpdateKnowledgeBaseRequest</p>
     */
    public static class Image extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chunkStrategy")
        private String chunkStrategy;

        private Image(Builder builder) {
            this.chunkStrategy = builder.chunkStrategy;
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

        public static final class Builder {
            private String chunkStrategy; 

            private Builder() {
            } 

            private Builder(Image model) {
                this.chunkStrategy = model.chunkStrategy;
            } 

            /**
             * <p>The image chunking strategy. Valid values: AUTO (the system automatically chunks images) and SINGLE_IMAGE (each image is processed as a single chunk).</p>
             * 
             * <strong>example:</strong>
             * <p>SINGLE_IMAGE</p>
             */
            public Builder chunkStrategy(String chunkStrategy) {
                this.chunkStrategy = chunkStrategy;
                return this;
            }

            public Image build() {
                return new Image(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>UpdateKnowledgeBaseRequest</p>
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
     * {@link UpdateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>UpdateKnowledgeBaseRequest</p>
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
             * <p>The heading level used as chunk boundaries. This parameter takes effect only when the strategy is set to BY_HEADING. Valid values: 1 to 6. Headings with a level less than or equal to this value are used as chunk boundaries.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder headingLevel(Integer headingLevel) {
                this.headingLevel = headingLevel;
                return this;
            }

            /**
             * <p>The maximum number of characters in a chunk. Valid values: 1 to 6000. Default value: 512.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder maxChunkSize(Integer maxChunkSize) {
                this.maxChunkSize = maxChunkSize;
                return this;
            }

            /**
             * <p>The number of overlapping characters between adjacent chunks. This parameter takes effect only when the strategy is set to BY_LENGTH. Valid values: 0 to a value less than maxChunkSize. Default value: 0.</p>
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
             * <p>The separator. This parameter is required and cannot be empty when the strategy is set to BY_SEPARATOR. The system matches the separator as a literal string without using regular expressions. This parameter is ignored for other strategies.</p>
             * 
             * <strong>example:</strong>
             * <p>\n\n</p>
             */
            public Builder separator(String separator) {
                this.separator = separator;
                return this;
            }

            /**
             * <p>The chunking strategy. If omitted, the default value is AUTO, which chunks text automatically based on content. BY_SEPARATOR chunks text based on separators.</p>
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
     * {@link UpdateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>UpdateKnowledgeBaseRequest</p>
     */
    public static class Text extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chunkConfiguration")
        private TextChunkConfiguration chunkConfiguration;

        private Text(Builder builder) {
            this.chunkConfiguration = builder.chunkConfiguration;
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

        public static final class Builder {
            private TextChunkConfiguration chunkConfiguration; 

            private Builder() {
            } 

            private Builder(Text model) {
                this.chunkConfiguration = model.chunkConfiguration;
            } 

            /**
             * <p>The default chunking configuration for documents. This configuration can be modified only in custom mode.</p>
             */
            public Builder chunkConfiguration(TextChunkConfiguration chunkConfiguration) {
                this.chunkConfiguration = chunkConfiguration;
                return this;
            }

            public Text build() {
                return new Text(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>UpdateKnowledgeBaseRequest</p>
     */
    public static class Video extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chunkStrategy")
        private String chunkStrategy;

        @com.aliyun.core.annotation.NameInMap("segmentSeconds")
        @com.aliyun.core.annotation.Validation(maximum = 600, minimum = 1)
        private Integer segmentSeconds;

        private Video(Builder builder) {
            this.chunkStrategy = builder.chunkStrategy;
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

            private Builder(Video model) {
                this.chunkStrategy = model.chunkStrategy;
                this.segmentSeconds = model.segmentSeconds;
            } 

            /**
             * <p>The video chunking strategy. Valid values: AUTO (chunks videos automatically based on content) and FIXED_DURATION (chunks videos based on a fixed duration). If omitted, the current chunking strategy is retained.</p>
             * 
             * <strong>example:</strong>
             * <p>FIXED_DURATION</p>
             */
            public Builder chunkStrategy(String chunkStrategy) {
                this.chunkStrategy = chunkStrategy;
                return this;
            }

            /**
             * <p>The duration of each video segment, in seconds. Valid values: integers from 1 to 600. This parameter is required when the strategy is switched to FIXED_DURATION. If the current strategy is already FIXED_DURATION, you can modify this parameter independently. Do not specify this parameter when the strategy is set to AUTO.</p>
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
     * {@link UpdateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>UpdateKnowledgeBaseRequest</p>
     */
    public static class Multimodal extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("image")
        private Image image;

        @com.aliyun.core.annotation.NameInMap("text")
        private Text text;

        @com.aliyun.core.annotation.NameInMap("video")
        private Video video;

        private Multimodal(Builder builder) {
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
            private Image image; 
            private Text text; 
            private Video video; 

            private Builder() {
            } 

            private Builder(Multimodal model) {
                this.image = model.image;
                this.text = model.text;
                this.video = model.video;
            } 

            /**
             * <p>Modifies the chunking strategy for embedded and standalone images in documents.</p>
             */
            public Builder image(Image image) {
                this.image = image;
                return this;
            }

            /**
             * <p>Modifies the default text chunking configuration for documents.</p>
             */
            public Builder text(Text text) {
                this.text = text;
                return this;
            }

            /**
             * <p>The video processing configuration. You can modify the video chunking strategy or segment duration only when the assetTypes parameter of the knowledge base includes VIDEO.</p>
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
     * {@link UpdateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>UpdateKnowledgeBaseRequest</p>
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
             * <p>The retrieve mode. KEYWORD indicates keyword retrieve, VECTOR indicates vector retrieve, and HYBRID indicates hybrid retrieve. The request parameter takes precedence over the knowledge base configuration. If neither is configured, HYBRID is used.</p>
             * 
             * <strong>example:</strong>
             * <p>HYBRID</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The fusion algorithm. RRF indicates reciprocal rank fusion, and WEIGHTED indicates weighted normalization fusion. This parameter takes effect only when the search mode is HYBRID. The default value is RRF.</p>
             * 
             * <strong>example:</strong>
             * <p>RRF</p>
             */
            public Builder rankAlgorithm(String rankAlgorithm) {
                this.rankAlgorithm = rankAlgorithm;
                return this;
            }

            /**
             * <p>Specifies whether reranking is enabled by default. This parameter applies to all three search modes. If explicitly specified in the request, the request parameter overrides this configuration. If neither is configured, the default value is false.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder rerankEnabled(Boolean rerankEnabled) {
                this.rerankEnabled = rerankEnabled;
                return this;
            }

            /**
             * <p>The reranking model. Supported models include qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. The request parameter takes precedence over this configuration. If neither is configured, qwen3-rerank is used.</p>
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
             * <p>The default number of results to return. A maximum of 100 results can be returned. The request parameter takes precedence over the knowledge base configuration. If neither is configured, 10 is used. The actual number of returned results may be less than this value after filtering by permissions and published versions.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder topK(Integer topK) {
                this.topK = topK;
                return this;
            }

            /**
             * <p>The vector path weight for WEIGHTED. The default value is 0.7. The keyword path weight is 1 minus this value.</p>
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
     * {@link UpdateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>UpdateKnowledgeBaseRequest</p>
     */
    public static class UpdateKnowledgeBaseRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chunkConfiguration")
        @Deprecated
        private ChunkConfiguration chunkConfiguration;

        @com.aliyun.core.annotation.NameInMap("description")
        @com.aliyun.core.annotation.Validation(maxLength = 255)
        private String description;

        @com.aliyun.core.annotation.NameInMap("multimodal")
        private Multimodal multimodal;

        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(maxLength = 127)
        private String name;

        @com.aliyun.core.annotation.NameInMap("searchConfiguration")
        private SearchConfiguration searchConfiguration;

        private UpdateKnowledgeBaseRequestBody(Builder builder) {
            this.chunkConfiguration = builder.chunkConfiguration;
            this.description = builder.description;
            this.multimodal = builder.multimodal;
            this.name = builder.name;
            this.searchConfiguration = builder.searchConfiguration;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpdateKnowledgeBaseRequestBody create() {
            return builder().build();
        }

        /**
         * @return chunkConfiguration
         */
        public ChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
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
            private String description; 
            private Multimodal multimodal; 
            private String name; 
            private SearchConfiguration searchConfiguration; 

            private Builder() {
            } 

            private Builder(UpdateKnowledgeBaseRequestBody model) {
                this.chunkConfiguration = model.chunkConfiguration;
                this.description = model.description;
                this.multimodal = model.multimodal;
                this.name = model.name;
                this.searchConfiguration = model.searchConfiguration;
            } 

            /**
             * <p>The valid configuration with parsed default values. This configuration affects only subsequently uploaded or explicitly reprocessed assets.</p>
             */
            public Builder chunkConfiguration(ChunkConfiguration chunkConfiguration) {
                this.chunkConfiguration = chunkConfiguration;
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
             * <p>The multimodal configuration. This configuration can be modified only in custom mode (CUSTOM). Use multimodal.text.chunkConfiguration to set text chunking rules, multimodal.image.chunkStrategy to set the image chunking strategy, and multimodal.video.chunkStrategy and multimodal.video.segmentSeconds to set the video chunking strategy and segment duration.</p>
             */
            public Builder multimodal(Multimodal multimodal) {
                this.multimodal = multimodal;
                return this;
            }

            /**
             * <p>The updated name of the knowledge base.</p>
             * 
             * <strong>example:</strong>
             * <p>product-docs-v2</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Updates the default search configuration at the knowledge base level, which takes effect immediately for subsequent search requests. If omitted, the configuration is not modified.</p>
             */
            public Builder searchConfiguration(SearchConfiguration searchConfiguration) {
                this.searchConfiguration = searchConfiguration;
                return this;
            }

            public UpdateKnowledgeBaseRequestBody build() {
                return new UpdateKnowledgeBaseRequestBody(this);
            } 

        } 

    }
}
