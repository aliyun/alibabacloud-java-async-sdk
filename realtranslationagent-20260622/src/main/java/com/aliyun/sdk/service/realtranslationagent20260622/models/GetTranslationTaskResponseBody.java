// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.realtranslationagent20260622.models;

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
 * {@link GetTranslationTaskResponseBody} extends {@link TeaModel}
 *
 * <p>GetTranslationTaskResponseBody</p>
 */
public class GetTranslationTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetTranslationTaskResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTranslationTaskResponseBody create() {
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
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetTranslationTaskResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The response code.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The business data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>EDD51FD8-93E0-5161-BCA6-38A8393F26D9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetTranslationTaskResponseBody build() {
            return new GetTranslationTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetTranslationTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetTranslationTaskResponseBody</p>
     */
    public static class VideoOutput extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CustomSubtitleCueCount")
        private Integer customSubtitleCueCount;

        @com.aliyun.core.annotation.NameInMap("CustomSubtitleEnabled")
        private Boolean customSubtitleEnabled;

        @com.aliyun.core.annotation.NameInMap("DubbingEnabled")
        private Boolean dubbingEnabled;

        @com.aliyun.core.annotation.NameInMap("LipSyncEnabled")
        private Boolean lipSyncEnabled;

        @com.aliyun.core.annotation.NameInMap("SourceSubtitleErased")
        private Boolean sourceSubtitleErased;

        @com.aliyun.core.annotation.NameInMap("SubtitleContent")
        private String subtitleContent;

        @com.aliyun.core.annotation.NameInMap("SubtitleEnabled")
        private Boolean subtitleEnabled;

        @com.aliyun.core.annotation.NameInMap("SubtitleFileEnabled")
        private Boolean subtitleFileEnabled;

        @com.aliyun.core.annotation.NameInMap("SubtitlePosition")
        private String subtitlePosition;

        private VideoOutput(Builder builder) {
            this.customSubtitleCueCount = builder.customSubtitleCueCount;
            this.customSubtitleEnabled = builder.customSubtitleEnabled;
            this.dubbingEnabled = builder.dubbingEnabled;
            this.lipSyncEnabled = builder.lipSyncEnabled;
            this.sourceSubtitleErased = builder.sourceSubtitleErased;
            this.subtitleContent = builder.subtitleContent;
            this.subtitleEnabled = builder.subtitleEnabled;
            this.subtitleFileEnabled = builder.subtitleFileEnabled;
            this.subtitlePosition = builder.subtitlePosition;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VideoOutput create() {
            return builder().build();
        }

        /**
         * @return customSubtitleCueCount
         */
        public Integer getCustomSubtitleCueCount() {
            return this.customSubtitleCueCount;
        }

        /**
         * @return customSubtitleEnabled
         */
        public Boolean getCustomSubtitleEnabled() {
            return this.customSubtitleEnabled;
        }

        /**
         * @return dubbingEnabled
         */
        public Boolean getDubbingEnabled() {
            return this.dubbingEnabled;
        }

        /**
         * @return lipSyncEnabled
         */
        public Boolean getLipSyncEnabled() {
            return this.lipSyncEnabled;
        }

        /**
         * @return sourceSubtitleErased
         */
        public Boolean getSourceSubtitleErased() {
            return this.sourceSubtitleErased;
        }

        /**
         * @return subtitleContent
         */
        public String getSubtitleContent() {
            return this.subtitleContent;
        }

        /**
         * @return subtitleEnabled
         */
        public Boolean getSubtitleEnabled() {
            return this.subtitleEnabled;
        }

        /**
         * @return subtitleFileEnabled
         */
        public Boolean getSubtitleFileEnabled() {
            return this.subtitleFileEnabled;
        }

        /**
         * @return subtitlePosition
         */
        public String getSubtitlePosition() {
            return this.subtitlePosition;
        }

        public static final class Builder {
            private Integer customSubtitleCueCount; 
            private Boolean customSubtitleEnabled; 
            private Boolean dubbingEnabled; 
            private Boolean lipSyncEnabled; 
            private Boolean sourceSubtitleErased; 
            private String subtitleContent; 
            private Boolean subtitleEnabled; 
            private Boolean subtitleFileEnabled; 
            private String subtitlePosition; 

            private Builder() {
            } 

            private Builder(VideoOutput model) {
                this.customSubtitleCueCount = model.customSubtitleCueCount;
                this.customSubtitleEnabled = model.customSubtitleEnabled;
                this.dubbingEnabled = model.dubbingEnabled;
                this.lipSyncEnabled = model.lipSyncEnabled;
                this.sourceSubtitleErased = model.sourceSubtitleErased;
                this.subtitleContent = model.subtitleContent;
                this.subtitleEnabled = model.subtitleEnabled;
                this.subtitleFileEnabled = model.subtitleFileEnabled;
                this.subtitlePosition = model.subtitlePosition;
            } 

            /**
             * <p>The number of custom subtitle cues. This parameter is returned only when custom subtitles are enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder customSubtitleCueCount(Integer customSubtitleCueCount) {
                this.customSubtitleCueCount = customSubtitleCueCount;
                return this;
            }

            /**
             * <p>Specifies whether custom subtitles are used.</p>
             */
            public Builder customSubtitleEnabled(Boolean customSubtitleEnabled) {
                this.customSubtitleEnabled = customSubtitleEnabled;
                return this;
            }

            /**
             * <p>Specifies whether to generate dubbing in the target language.</p>
             */
            public Builder dubbingEnabled(Boolean dubbingEnabled) {
                this.dubbingEnabled = dubbingEnabled;
                return this;
            }

            /**
             * <p>Specifies whether lip sync is enabled for the current task.</p>
             */
            public Builder lipSyncEnabled(Boolean lipSyncEnabled) {
                this.lipSyncEnabled = lipSyncEnabled;
                return this;
            }

            /**
             * <p>Specifies whether to erase the original subtitles in the video.</p>
             */
            public Builder sourceSubtitleErased(Boolean sourceSubtitleErased) {
                this.sourceSubtitleErased = sourceSubtitleErased;
                return this;
            }

            /**
             * <p>Specifies whether to display only the translated text or bilingual subtitles.</p>
             * 
             * <strong>example:</strong>
             * <p>TARGET</p>
             */
            public Builder subtitleContent(String subtitleContent) {
                this.subtitleContent = subtitleContent;
                return this;
            }

            /**
             * <p>Specifies whether to display subtitles on the screen.</p>
             */
            public Builder subtitleEnabled(Boolean subtitleEnabled) {
                this.subtitleEnabled = subtitleEnabled;
                return this;
            }

            /**
             * <p>Specifies whether to deliver additional SRT and ASS subtitle files.</p>
             */
            public Builder subtitleFileEnabled(Boolean subtitleFileEnabled) {
                this.subtitleFileEnabled = subtitleFileEnabled;
                return this;
            }

            /**
             * <p>The position of the subtitles.</p>
             * 
             * <strong>example:</strong>
             * <p>BOTTOM</p>
             */
            public Builder subtitlePosition(String subtitlePosition) {
                this.subtitlePosition = subtitlePosition;
                return this;
            }

            public VideoOutput build() {
                return new VideoOutput(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTranslationTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetTranslationTaskResponseBody</p>
     */
    public static class Config extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SecurityLevel")
        private String securityLevel;

        @com.aliyun.core.annotation.NameInMap("SourceLanguage")
        private String sourceLanguage;

        @com.aliyun.core.annotation.NameInMap("Style")
        private String style;

        @com.aliyun.core.annotation.NameInMap("TargetLanguage")
        private String targetLanguage;

        @com.aliyun.core.annotation.NameInMap("Template")
        private String template;

        @com.aliyun.core.annotation.NameInMap("VideoOutput")
        private VideoOutput videoOutput;

        private Config(Builder builder) {
            this.securityLevel = builder.securityLevel;
            this.sourceLanguage = builder.sourceLanguage;
            this.style = builder.style;
            this.targetLanguage = builder.targetLanguage;
            this.template = builder.template;
            this.videoOutput = builder.videoOutput;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Config create() {
            return builder().build();
        }

        /**
         * @return securityLevel
         */
        public String getSecurityLevel() {
            return this.securityLevel;
        }

        /**
         * @return sourceLanguage
         */
        public String getSourceLanguage() {
            return this.sourceLanguage;
        }

        /**
         * @return style
         */
        public String getStyle() {
            return this.style;
        }

        /**
         * @return targetLanguage
         */
        public String getTargetLanguage() {
            return this.targetLanguage;
        }

        /**
         * @return template
         */
        public String getTemplate() {
            return this.template;
        }

        /**
         * @return videoOutput
         */
        public VideoOutput getVideoOutput() {
            return this.videoOutput;
        }

        public static final class Builder {
            private String securityLevel; 
            private String sourceLanguage; 
            private String style; 
            private String targetLanguage; 
            private String template; 
            private VideoOutput videoOutput; 

            private Builder() {
            } 

            private Builder(Config model) {
                this.securityLevel = model.securityLevel;
                this.sourceLanguage = model.sourceLanguage;
                this.style = model.style;
                this.targetLanguage = model.targetLanguage;
                this.template = model.template;
                this.videoOutput = model.videoOutput;
            } 

            /**
             * <p>The confidentiality level. Valid values:</p>
             * <ul>
             * <li>public: Standard confidentiality.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>public</p>
             */
            public Builder securityLevel(String securityLevel) {
                this.securityLevel = securityLevel;
                return this;
            }

            /**
             * <p>The source language of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>zh</p>
             */
            public Builder sourceLanguage(String sourceLanguage) {
                this.sourceLanguage = sourceLanguage;
                return this;
            }

            /**
             * <p>The translation style. This parameter takes effect only when the translated file is a PPT file. Valid values:</p>
             * <ul>
             * <li>normal: Standard. The original information is fully preserved.</li>
             * <li>minimal: Concise. The information is more concise and the layout is more visually appealing.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>minimal</p>
             */
            public Builder style(String style) {
                this.style = style;
                return this;
            }

            /**
             * <p>The target language.</p>
             * 
             * <strong>example:</strong>
             * <p>en</p>
             */
            public Builder targetLanguage(String targetLanguage) {
                this.targetLanguage = targetLanguage;
                return this;
            }

            /**
             * <p>The translation template. Valid values:</p>
             * <ul>
             * <li>common: General.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>common</p>
             */
            public Builder template(String template) {
                this.template = template;
                return this;
            }

            /**
             * <p>The video subtitle and dubbing options. This parameter takes effect only for video tasks.</p>
             */
            public Builder videoOutput(VideoOutput videoOutput) {
                this.videoOutput = videoOutput;
                return this;
            }

            public Config build() {
                return new Config(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTranslationTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetTranslationTaskResponseBody</p>
     */
    public static class ExtractedTerms extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SourceTerm")
        private String sourceTerm;

        @com.aliyun.core.annotation.NameInMap("TargetTerm")
        private String targetTerm;

        private ExtractedTerms(Builder builder) {
            this.sourceTerm = builder.sourceTerm;
            this.targetTerm = builder.targetTerm;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExtractedTerms create() {
            return builder().build();
        }

        /**
         * @return sourceTerm
         */
        public String getSourceTerm() {
            return this.sourceTerm;
        }

        /**
         * @return targetTerm
         */
        public String getTargetTerm() {
            return this.targetTerm;
        }

        public static final class Builder {
            private String sourceTerm; 
            private String targetTerm; 

            private Builder() {
            } 

            private Builder(ExtractedTerms model) {
                this.sourceTerm = model.sourceTerm;
                this.targetTerm = model.targetTerm;
            } 

            /**
             * <p>The source term.</p>
             * 
             * <strong>example:</strong>
             * <p>Puppy</p>
             */
            public Builder sourceTerm(String sourceTerm) {
                this.sourceTerm = sourceTerm;
                return this;
            }

            /**
             * <p>The target term.</p>
             * 
             * <strong>example:</strong>
             * <p>dog</p>
             */
            public Builder targetTerm(String targetTerm) {
                this.targetTerm = targetTerm;
                return this;
            }

            public ExtractedTerms build() {
                return new ExtractedTerms(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTranslationTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetTranslationTaskResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AgentRequestId")
        private String agentRequestId;

        @com.aliyun.core.annotation.NameInMap("AgentSessionId")
        private String agentSessionId;

        @com.aliyun.core.annotation.NameInMap("AgentTraceId")
        private String agentTraceId;

        @com.aliyun.core.annotation.NameInMap("BaseTaskId")
        private String baseTaskId;

        @com.aliyun.core.annotation.NameInMap("Config")
        private Config config;

        @com.aliyun.core.annotation.NameInMap("CostCredits")
        private Double costCredits;

        @com.aliyun.core.annotation.NameInMap("CostTime")
        private Long costTime;

        @com.aliyun.core.annotation.NameInMap("CreditsDeducted")
        private Boolean creditsDeducted;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("EstimatedCostCredits")
        private Double estimatedCostCredits;

        @com.aliyun.core.annotation.NameInMap("EstimatedTime")
        private Long estimatedTime;

        @com.aliyun.core.annotation.NameInMap("ExtractedTerms")
        private java.util.List<ExtractedTerms> extractedTerms;

        @com.aliyun.core.annotation.NameInMap("FailureCode")
        private String failureCode;

        @com.aliyun.core.annotation.NameInMap("FileFormat")
        private String fileFormat;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("FinishedAt")
        private String finishedAt;

        @com.aliyun.core.annotation.NameInMap("Fonts")
        private java.util.Map<String, java.util.List<String>> fonts;

        @com.aliyun.core.annotation.NameInMap("FullPreviewAllowed")
        private Boolean fullPreviewAllowed;

        @com.aliyun.core.annotation.NameInMap("OrgId")
        private String orgId;

        @com.aliyun.core.annotation.NameInMap("OriginalFileName")
        private String originalFileName;

        @com.aliyun.core.annotation.NameInMap("PageCount")
        private Long pageCount;

        @com.aliyun.core.annotation.NameInMap("Progress")
        private Integer progress;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("TaskType")
        private String taskType;

        @com.aliyun.core.annotation.NameInMap("WordCount")
        private Long wordCount;

        @com.aliyun.core.annotation.NameInMap("WorkSpaceId")
        private String workSpaceId;

        private Data(Builder builder) {
            this.agentRequestId = builder.agentRequestId;
            this.agentSessionId = builder.agentSessionId;
            this.agentTraceId = builder.agentTraceId;
            this.baseTaskId = builder.baseTaskId;
            this.config = builder.config;
            this.costCredits = builder.costCredits;
            this.costTime = builder.costTime;
            this.creditsDeducted = builder.creditsDeducted;
            this.errorMessage = builder.errorMessage;
            this.estimatedCostCredits = builder.estimatedCostCredits;
            this.estimatedTime = builder.estimatedTime;
            this.extractedTerms = builder.extractedTerms;
            this.failureCode = builder.failureCode;
            this.fileFormat = builder.fileFormat;
            this.fileName = builder.fileName;
            this.finishedAt = builder.finishedAt;
            this.fonts = builder.fonts;
            this.fullPreviewAllowed = builder.fullPreviewAllowed;
            this.orgId = builder.orgId;
            this.originalFileName = builder.originalFileName;
            this.pageCount = builder.pageCount;
            this.progress = builder.progress;
            this.status = builder.status;
            this.taskId = builder.taskId;
            this.taskType = builder.taskType;
            this.wordCount = builder.wordCount;
            this.workSpaceId = builder.workSpaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return agentRequestId
         */
        public String getAgentRequestId() {
            return this.agentRequestId;
        }

        /**
         * @return agentSessionId
         */
        public String getAgentSessionId() {
            return this.agentSessionId;
        }

        /**
         * @return agentTraceId
         */
        public String getAgentTraceId() {
            return this.agentTraceId;
        }

        /**
         * @return baseTaskId
         */
        public String getBaseTaskId() {
            return this.baseTaskId;
        }

        /**
         * @return config
         */
        public Config getConfig() {
            return this.config;
        }

        /**
         * @return costCredits
         */
        public Double getCostCredits() {
            return this.costCredits;
        }

        /**
         * @return costTime
         */
        public Long getCostTime() {
            return this.costTime;
        }

        /**
         * @return creditsDeducted
         */
        public Boolean getCreditsDeducted() {
            return this.creditsDeducted;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return estimatedCostCredits
         */
        public Double getEstimatedCostCredits() {
            return this.estimatedCostCredits;
        }

        /**
         * @return estimatedTime
         */
        public Long getEstimatedTime() {
            return this.estimatedTime;
        }

        /**
         * @return extractedTerms
         */
        public java.util.List<ExtractedTerms> getExtractedTerms() {
            return this.extractedTerms;
        }

        /**
         * @return failureCode
         */
        public String getFailureCode() {
            return this.failureCode;
        }

        /**
         * @return fileFormat
         */
        public String getFileFormat() {
            return this.fileFormat;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return finishedAt
         */
        public String getFinishedAt() {
            return this.finishedAt;
        }

        /**
         * @return fonts
         */
        public java.util.Map<String, java.util.List<String>> getFonts() {
            return this.fonts;
        }

        /**
         * @return fullPreviewAllowed
         */
        public Boolean getFullPreviewAllowed() {
            return this.fullPreviewAllowed;
        }

        /**
         * @return orgId
         */
        public String getOrgId() {
            return this.orgId;
        }

        /**
         * @return originalFileName
         */
        public String getOriginalFileName() {
            return this.originalFileName;
        }

        /**
         * @return pageCount
         */
        public Long getPageCount() {
            return this.pageCount;
        }

        /**
         * @return progress
         */
        public Integer getProgress() {
            return this.progress;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return taskType
         */
        public String getTaskType() {
            return this.taskType;
        }

        /**
         * @return wordCount
         */
        public Long getWordCount() {
            return this.wordCount;
        }

        /**
         * @return workSpaceId
         */
        public String getWorkSpaceId() {
            return this.workSpaceId;
        }

        public static final class Builder {
            private String agentRequestId; 
            private String agentSessionId; 
            private String agentTraceId; 
            private String baseTaskId; 
            private Config config; 
            private Double costCredits; 
            private Long costTime; 
            private Boolean creditsDeducted; 
            private String errorMessage; 
            private Double estimatedCostCredits; 
            private Long estimatedTime; 
            private java.util.List<ExtractedTerms> extractedTerms; 
            private String failureCode; 
            private String fileFormat; 
            private String fileName; 
            private String finishedAt; 
            private java.util.Map<String, java.util.List<String>> fonts; 
            private Boolean fullPreviewAllowed; 
            private String orgId; 
            private String originalFileName; 
            private Long pageCount; 
            private Integer progress; 
            private String status; 
            private String taskId; 
            private String taskType; 
            private Long wordCount; 
            private String workSpaceId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.agentRequestId = model.agentRequestId;
                this.agentSessionId = model.agentSessionId;
                this.agentTraceId = model.agentTraceId;
                this.baseTaskId = model.baseTaskId;
                this.config = model.config;
                this.costCredits = model.costCredits;
                this.costTime = model.costTime;
                this.creditsDeducted = model.creditsDeducted;
                this.errorMessage = model.errorMessage;
                this.estimatedCostCredits = model.estimatedCostCredits;
                this.estimatedTime = model.estimatedTime;
                this.extractedTerms = model.extractedTerms;
                this.failureCode = model.failureCode;
                this.fileFormat = model.fileFormat;
                this.fileName = model.fileName;
                this.finishedAt = model.finishedAt;
                this.fonts = model.fonts;
                this.fullPreviewAllowed = model.fullPreviewAllowed;
                this.orgId = model.orgId;
                this.originalFileName = model.originalFileName;
                this.pageCount = model.pageCount;
                this.progress = model.progress;
                this.status = model.status;
                this.taskId = model.taskId;
                this.taskType = model.taskType;
                this.wordCount = model.wordCount;
                this.workSpaceId = model.workSpaceId;
            } 

            /**
             * <p>The request ID of the agent platform for document body translation. This value is empty if not obtained. It is different from the RequestId of the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>mq-408cc8807278e81cdfab3940af825d03ecc33aa2d9d35d95f57bac406587</p>
             */
            public Builder agentRequestId(String agentRequestId) {
                this.agentRequestId = agentRequestId;
                return this;
            }

            /**
             * <p>The session ID of the agent used for document body translation. This value is empty if not obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>word-62199-1797410206185</p>
             */
            public Builder agentSessionId(String agentSessionId) {
                this.agentSessionId = agentSessionId;
                return this;
            }

            /**
             * <p>The trace ID of the agent platform for document body translation. This value is empty if not obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>cc8e9885-a08c-393a-b9cf-eea9a37a0f74</p>
             */
            public Builder agentTraceId(String agentTraceId) {
                this.agentTraceId = agentTraceId;
                return this;
            }

            /**
             * <p>The ID of the previously submitted translation task. This parameter is passed when a translation task is resubmitted.</p>
             * 
             * <strong>example:</strong>
             * <p>f9c35b0453b</p>
             */
            public Builder baseTaskId(String baseTaskId) {
                this.baseTaskId = baseTaskId;
                return this;
            }

            /**
             * <p>The translation configuration.</p>
             */
            public Builder config(Config config) {
                this.config = config;
                return this;
            }

            /**
             * <p>The number of credits consumed by the current task.</p>
             * 
             * <strong>example:</strong>
             * <p>2.5510</p>
             */
            public Builder costCredits(Double costCredits) {
                this.costCredits = costCredits;
                return this;
            }

            /**
             * <p>The time consumed in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>43</p>
             */
            public Builder costTime(Long costTime) {
                this.costTime = costTime;
                return this;
            }

            /**
             * <p>Specifies whether the credits for the task have been confirmed and deducted.</p>
             */
            public Builder creditsDeducted(Boolean creditsDeducted) {
                this.creditsDeducted = creditsDeducted;
                return this;
            }

            /**
             * <p>The error message when the task fails.</p>
             * 
             * <strong>example:</strong>
             * <p>error</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The estimated number of credits to be consumed.</p>
             * 
             * <strong>example:</strong>
             * <p>2.5510</p>
             */
            public Builder estimatedCostCredits(Double estimatedCostCredits) {
                this.estimatedCostCredits = estimatedCostCredits;
                return this;
            }

            /**
             * <p>The estimated translation time in <strong>seconds</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>40000</p>
             */
            public Builder estimatedTime(Long estimatedTime) {
                this.estimatedTime = estimatedTime;
                return this;
            }

            /**
             * <p>The terms used in the current task.</p>
             */
            public Builder extractedTerms(java.util.List<ExtractedTerms> extractedTerms) {
                this.extractedTerms = extractedTerms;
                return this;
            }

            /**
             * <p>The failure code. This parameter has a value only when the task is blocked due to no human voice detected. The value is VIDEO_NO_SPEECH.</p>
             * 
             * <strong>example:</strong>
             * <p>VIDEO_NO_SPEECH</p>
             */
            public Builder failureCode(String failureCode) {
                this.failureCode = failureCode;
                return this;
            }

            /**
             * <p>The parsed file format.</p>
             * 
             * <strong>example:</strong>
             * <p>PPTX</p>
             */
            public Builder fileFormat(String fileFormat) {
                this.fileFormat = fileFormat;
                return this;
            }

            /**
             * <p>The file name.</p>
             * 
             * <strong>example:</strong>
             * <p>translated_a_file.pptx</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The task completion time. The value is a 13-digit timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1774147442</p>
             */
            public Builder finishedAt(String finishedAt) {
                this.finishedAt = finishedAt;
                return this;
            }

            /**
             * <p>The languages that support font modification and their corresponding font lists. The key of the map indicates the language. Currently supported languages include English, French, Indonesian, and Japanese.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *     &quot;default&quot;: [
             *         &quot;Arial&quot;,
             *         &quot;Calibri&quot;,
             *         &quot;Times New Roman&quot;
             *     ],
             *     &quot;ja&quot;: [
             *         &quot;MS Mincho&quot;,
             *         &quot;Yu Mincho&quot;,
             *         &quot;Meiryo&quot;
             *     ],
             *     &quot;en&quot;: [
             *         &quot;Times New Roman&quot;,
             *         &quot;Calibri&quot;,
             *         &quot;Arial&quot;
             *     ],
             *     &quot;id&quot;: [
             *         &quot;Arial&quot;,
             *         &quot;Calibri&quot;,
             *         &quot;Times New Roman&quot;
             *     ],
             *     &quot;fr&quot;: [
             *         &quot;Calibri&quot;,
             *         &quot;Arial&quot;,
             *         &quot;Marianne&quot;
             *     ]
             * }</p>
             */
            public Builder fonts(java.util.Map<String, java.util.List<String>> fonts) {
                this.fonts = fonts;
                return this;
            }

            /**
             * <p>Specifies whether a full preview of the translated text is allowed. In scenarios such as free retranslation, a full preview is allowed even if no fees have been deducted.</p>
             */
            public Builder fullPreviewAllowed(Boolean fullPreviewAllowed) {
                this.fullPreviewAllowed = fullPreviewAllowed;
                return this;
            }

            /**
             * <p>The ID of the organization.</p>
             * 
             * <strong>example:</strong>
             * <p>org_e5b74*****9c94209</p>
             */
            public Builder orgId(String orgId) {
                this.orgId = orgId;
                return this;
            }

            /**
             * <p>The source file URL.</p>
             * 
             * <strong>example:</strong>
             * <p>translated_a_file.pptx</p>
             */
            public Builder originalFileName(String originalFileName) {
                this.originalFileName = originalFileName;
                return this;
            }

            /**
             * <p>The page count of the uploaded file.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder pageCount(Long pageCount) {
                this.pageCount = pageCount;
                return this;
            }

            /**
             * <p>The progress percentage.</p>
             * 
             * <strong>example:</strong>
             * <p>90</p>
             */
            public Builder progress(Integer progress) {
                this.progress = progress;
                return this;
            }

            /**
             * <p>The task status.</p>
             * 
             * <strong>example:</strong>
             * <p>PROCESSING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the translation task.</p>
             * 
             * <strong>example:</strong>
             * <p>f9c35b0453b</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The task type. Valid values:</p>
             * <ul>
             * <li>DOCUMENT: Document.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>DOCUMENT</p>
             */
            public Builder taskType(String taskType) {
                this.taskType = taskType;
                return this;
            }

            /**
             * <p>The word count of the uploaded document.</p>
             * 
             * <strong>example:</strong>
             * <p>1600</p>
             */
            public Builder wordCount(Long wordCount) {
                this.wordCount = wordCount;
                return this;
            }

            /**
             * <p>The ID of the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>c2b898f******c985c</p>
             */
            public Builder workSpaceId(String workSpaceId) {
                this.workSpaceId = workSpaceId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
