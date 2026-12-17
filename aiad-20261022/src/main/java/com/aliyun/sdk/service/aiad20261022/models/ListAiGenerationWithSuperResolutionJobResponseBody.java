// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiad20261022.models;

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
 * {@link ListAiGenerationWithSuperResolutionJobResponseBody} extends {@link TeaModel}
 *
 * <p>ListAiGenerationWithSuperResolutionJobResponseBody</p>
 */
public class ListAiGenerationWithSuperResolutionJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Jobs")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Jobs> jobs;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("Total")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long total;

    private ListAiGenerationWithSuperResolutionJobResponseBody(Builder builder) {
        this.jobs = builder.jobs;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAiGenerationWithSuperResolutionJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobs
     */
    public java.util.List<Jobs> getJobs() {
        return this.jobs;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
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
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private java.util.List<Jobs> jobs; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Boolean success; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListAiGenerationWithSuperResolutionJobResponseBody model) {
            this.jobs = model.jobs;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.success = model.success;
            this.total = model.total;
        } 

        /**
         * <p>The tasks on the current page, sorted in descending order by creation time. An empty array is returned if no matching records are found.</p>
         * <p>This parameter is required.</p>
         */
        public Builder jobs(java.util.List<Jobs> jobs) {
            this.jobs = jobs;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The maximum number of tasks returned per page.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>6D3E1B7C-E307-5C00-A184-DFD5BC0EA564</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Check the task status for the execution result of the task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of tasks that match the filter conditions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListAiGenerationWithSuperResolutionJobResponseBody build() {
            return new ListAiGenerationWithSuperResolutionJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAiGenerationWithSuperResolutionJobResponseBody} extends {@link TeaModel}
     *
     * <p>ListAiGenerationWithSuperResolutionJobResponseBody</p>
     */
    public static class InputAssets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Index")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer index;

        @com.aliyun.core.annotation.NameInMap("MediaId")
        @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
        private String mediaId;

        @com.aliyun.core.annotation.NameInMap("Slot")
        @com.aliyun.core.annotation.Validation(required = true)
        private String slot;

        @com.aliyun.core.annotation.NameInMap("UploadRecordId")
        private String uploadRecordId;

        private InputAssets(Builder builder) {
            this.index = builder.index;
            this.mediaId = builder.mediaId;
            this.slot = builder.slot;
            this.uploadRecordId = builder.uploadRecordId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InputAssets create() {
            return builder().build();
        }

        /**
         * @return index
         */
        public Integer getIndex() {
            return this.index;
        }

        /**
         * @return mediaId
         */
        public String getMediaId() {
            return this.mediaId;
        }

        /**
         * @return slot
         */
        public String getSlot() {
            return this.slot;
        }

        /**
         * @return uploadRecordId
         */
        public String getUploadRecordId() {
            return this.uploadRecordId;
        }

        public static final class Builder {
            private Integer index; 
            private String mediaId; 
            private String slot; 
            private String uploadRecordId; 

            private Builder() {
            } 

            private Builder(InputAssets model) {
                this.index = model.index;
                this.mediaId = model.mediaId;
                this.slot = model.slot;
                this.uploadRecordId = model.uploadRecordId;
            } 

            /**
             * <p>The asset index. Indexes under the same purpose are unique.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder index(Integer index) {
                this.index = index;
                return this;
            }

            /**
             * <p>The ID of the asset used to generate the original video.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>d4eb4610c6f271f1a20de6e6c4586301</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The purpose of this asset in the video generation process.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>first_frame</p>
             */
            public Builder slot(String slot) {
                this.slot = slot;
                return this;
            }

            /**
             * <p>The ID of the upload record provided when the task is submitted.</p>
             * 
             * <strong>example:</strong>
             * <p>upl_ed0a64b584be4f97911a252435e4f3aa</p>
             */
            public Builder uploadRecordId(String uploadRecordId) {
                this.uploadRecordId = uploadRecordId;
                return this;
            }

            public InputAssets build() {
                return new InputAssets(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAiGenerationWithSuperResolutionJobResponseBody} extends {@link TeaModel}
     *
     * <p>ListAiGenerationWithSuperResolutionJobResponseBody</p>
     */
    public static class JobParams extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EnableAudio")
        private Boolean enableAudio;

        @com.aliyun.core.annotation.NameInMap("PromptExtend")
        private Boolean promptExtend;

        @com.aliyun.core.annotation.NameInMap("Seed")
        private Long seed;

        @com.aliyun.core.annotation.NameInMap("Watermark")
        private Boolean watermark;

        private JobParams(Builder builder) {
            this.enableAudio = builder.enableAudio;
            this.promptExtend = builder.promptExtend;
            this.seed = builder.seed;
            this.watermark = builder.watermark;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static JobParams create() {
            return builder().build();
        }

        /**
         * @return enableAudio
         */
        public Boolean getEnableAudio() {
            return this.enableAudio;
        }

        /**
         * @return promptExtend
         */
        public Boolean getPromptExtend() {
            return this.promptExtend;
        }

        /**
         * @return seed
         */
        public Long getSeed() {
            return this.seed;
        }

        /**
         * @return watermark
         */
        public Boolean getWatermark() {
            return this.watermark;
        }

        public static final class Builder {
            private Boolean enableAudio; 
            private Boolean promptExtend; 
            private Long seed; 
            private Boolean watermark; 

            private Builder() {
            } 

            private Builder(JobParams model) {
                this.enableAudio = model.enableAudio;
                this.promptExtend = model.promptExtend;
                this.seed = model.seed;
                this.watermark = model.watermark;
            } 

            /**
             * <p>Specifies whether to generate audio.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableAudio(Boolean enableAudio) {
                this.enableAudio = enableAudio;
                return this;
            }

            /**
             * <p>Specifies whether to automatically expand the prompt. This parameter applies only to the Wan 3.0 series.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder promptExtend(Boolean promptExtend) {
                this.promptExtend = promptExtend;
                return this;
            }

            /**
             * <p>The random seed. This parameter applies only to the Wan 3.0 series.</p>
             * 
             * <strong>example:</strong>
             * <p>58342031</p>
             */
            public Builder seed(Long seed) {
                this.seed = seed;
                return this;
            }

            /**
             * <p>Specifies whether to enable the model watermark when generating the original video.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder watermark(Boolean watermark) {
                this.watermark = watermark;
                return this;
            }

            public JobParams build() {
                return new JobParams(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAiGenerationWithSuperResolutionJobResponseBody} extends {@link TeaModel}
     *
     * <p>ListAiGenerationWithSuperResolutionJobResponseBody</p>
     */
    public static class Outputs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MediaId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String mediaId;

        @com.aliyun.core.annotation.NameInMap("MediaUrl")
        private String mediaUrl;

        private Outputs(Builder builder) {
            this.mediaId = builder.mediaId;
            this.mediaUrl = builder.mediaUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Outputs create() {
            return builder().build();
        }

        /**
         * @return mediaId
         */
        public String getMediaId() {
            return this.mediaId;
        }

        /**
         * @return mediaUrl
         */
        public String getMediaUrl() {
            return this.mediaUrl;
        }

        public static final class Builder {
            private String mediaId; 
            private String mediaUrl; 

            private Builder() {
            } 

            private Builder(Outputs model) {
                this.mediaId = model.mediaId;
                this.mediaUrl = model.mediaUrl;
            } 

            /**
             * <p>The media asset ID of the video after super-resolution.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>65a43af0d9e471f1bf8af6e7e57a6602</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The temporary playback or download URL of the final video. This field can be null if the URL is temporarily unavailable.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://media.example.com/video/65a43af0d9e471f1bf8af6e7e57a6602.mp4">https://media.example.com/video/65a43af0d9e471f1bf8af6e7e57a6602.mp4</a></p>
             */
            public Builder mediaUrl(String mediaUrl) {
                this.mediaUrl = mediaUrl;
                return this;
            }

            public Outputs build() {
                return new Outputs(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAiGenerationWithSuperResolutionJobResponseBody} extends {@link TeaModel}
     *
     * <p>ListAiGenerationWithSuperResolutionJobResponseBody</p>
     */
    public static class SuperResolution extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AlgoType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String algoType;

        @com.aliyun.core.annotation.NameInMap("Strength")
        private String strength;

        @com.aliyun.core.annotation.NameInMap("TargetResolution")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer targetResolution;

        private SuperResolution(Builder builder) {
            this.algoType = builder.algoType;
            this.strength = builder.strength;
            this.targetResolution = builder.targetResolution;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperResolution create() {
            return builder().build();
        }

        /**
         * @return algoType
         */
        public String getAlgoType() {
            return this.algoType;
        }

        /**
         * @return strength
         */
        public String getStrength() {
            return this.strength;
        }

        /**
         * @return targetResolution
         */
        public Integer getTargetResolution() {
            return this.targetResolution;
        }

        public static final class Builder {
            private String algoType; 
            private String strength; 
            private Integer targetResolution; 

            private Builder() {
            } 

            private Builder(SuperResolution model) {
                this.algoType = model.algoType;
                this.strength = model.strength;
                this.targetResolution = model.targetResolution;
            } 

            /**
             * <p>The effective super-resolution algorithm.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>pro</p>
             */
            public Builder algoType(String algoType) {
                this.algoType = algoType;
                return this;
            }

            /**
             * <p>The enhancement strength. This parameter has a value only for the pro algorithm.</p>
             * 
             * <strong>example:</strong>
             * <p>mid</p>
             */
            public Builder strength(String strength) {
                this.strength = strength;
                return this;
            }

            /**
             * <p>The target number of pixels for the short side of the final video.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2160</p>
             */
            public Builder targetResolution(Integer targetResolution) {
                this.targetResolution = targetResolution;
                return this;
            }

            public SuperResolution build() {
                return new SuperResolution(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAiGenerationWithSuperResolutionJobResponseBody} extends {@link TeaModel}
     *
     * <p>ListAiGenerationWithSuperResolutionJobResponseBody</p>
     */
    public static class Jobs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AspectRatio")
        @com.aliyun.core.annotation.Validation(required = true)
        private String aspectRatio;

        @com.aliyun.core.annotation.NameInMap("Duration")
        @com.aliyun.core.annotation.Validation(required = true, maximum = 45, minimum = 2)
        private Integer duration;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("GmtCreateTime")
        @com.aliyun.core.annotation.Validation(required = true)
        private String gmtCreateTime;

        @com.aliyun.core.annotation.NameInMap("InputAssets")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<InputAssets> inputAssets;

        @com.aliyun.core.annotation.NameInMap("JobId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String jobId;

        @com.aliyun.core.annotation.NameInMap("JobParams")
        @com.aliyun.core.annotation.Validation(required = true)
        private JobParams jobParams;

        @com.aliyun.core.annotation.NameInMap("JobType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String jobType;

        @com.aliyun.core.annotation.NameInMap("Model")
        @com.aliyun.core.annotation.Validation(required = true)
        private String model;

        @com.aliyun.core.annotation.NameInMap("Outputs")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Outputs> outputs;

        @com.aliyun.core.annotation.NameInMap("Prompt")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 10000, minLength = 1)
        private String prompt;

        @com.aliyun.core.annotation.NameInMap("Resolution")
        @com.aliyun.core.annotation.Validation(required = true)
        private String resolution;

        @com.aliyun.core.annotation.NameInMap("Status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        @com.aliyun.core.annotation.NameInMap("SuperResolution")
        @com.aliyun.core.annotation.Validation(required = true)
        private SuperResolution superResolution;

        private Jobs(Builder builder) {
            this.aspectRatio = builder.aspectRatio;
            this.duration = builder.duration;
            this.errorMessage = builder.errorMessage;
            this.gmtCreateTime = builder.gmtCreateTime;
            this.inputAssets = builder.inputAssets;
            this.jobId = builder.jobId;
            this.jobParams = builder.jobParams;
            this.jobType = builder.jobType;
            this.model = builder.model;
            this.outputs = builder.outputs;
            this.prompt = builder.prompt;
            this.resolution = builder.resolution;
            this.status = builder.status;
            this.superResolution = builder.superResolution;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Jobs create() {
            return builder().build();
        }

        /**
         * @return aspectRatio
         */
        public String getAspectRatio() {
            return this.aspectRatio;
        }

        /**
         * @return duration
         */
        public Integer getDuration() {
            return this.duration;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return gmtCreateTime
         */
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        /**
         * @return inputAssets
         */
        public java.util.List<InputAssets> getInputAssets() {
            return this.inputAssets;
        }

        /**
         * @return jobId
         */
        public String getJobId() {
            return this.jobId;
        }

        /**
         * @return jobParams
         */
        public JobParams getJobParams() {
            return this.jobParams;
        }

        /**
         * @return jobType
         */
        public String getJobType() {
            return this.jobType;
        }

        /**
         * @return model
         */
        public String getModel() {
            return this.model;
        }

        /**
         * @return outputs
         */
        public java.util.List<Outputs> getOutputs() {
            return this.outputs;
        }

        /**
         * @return prompt
         */
        public String getPrompt() {
            return this.prompt;
        }

        /**
         * @return resolution
         */
        public String getResolution() {
            return this.resolution;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return superResolution
         */
        public SuperResolution getSuperResolution() {
            return this.superResolution;
        }

        public static final class Builder {
            private String aspectRatio; 
            private Integer duration; 
            private String errorMessage; 
            private String gmtCreateTime; 
            private java.util.List<InputAssets> inputAssets; 
            private String jobId; 
            private JobParams jobParams; 
            private String jobType; 
            private String model; 
            private java.util.List<Outputs> outputs; 
            private String prompt; 
            private String resolution; 
            private String status; 
            private SuperResolution superResolution; 

            private Builder() {
            } 

            private Builder(Jobs model) {
                this.aspectRatio = model.aspectRatio;
                this.duration = model.duration;
                this.errorMessage = model.errorMessage;
                this.gmtCreateTime = model.gmtCreateTime;
                this.inputAssets = model.inputAssets;
                this.jobId = model.jobId;
                this.jobParams = model.jobParams;
                this.jobType = model.jobType;
                this.model = model.model;
                this.outputs = model.outputs;
                this.prompt = model.prompt;
                this.resolution = model.resolution;
                this.status = model.status;
                this.superResolution = model.superResolution;
            } 

            /**
             * <p>The aspect ratio setting of the original video.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>16:9</p>
             */
            public Builder aspectRatio(String aspectRatio) {
                this.aspectRatio = aspectRatio;
                return this;
            }

            /**
             * <p>The duration of the original video, in seconds.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder duration(Integer duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The English error message returned when the task fails.</p>
             * 
             * <strong>example:</strong>
             * <p>An external service is temporarily unavailable</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The time when the task was created, in ISO 8601 format with a time zone.</p>
             * <p>This parameter is required.</p>
             * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-17T06:45:35.068+00:00</p>
             */
            public Builder gmtCreateTime(String gmtCreateTime) {
                this.gmtCreateTime = gmtCreateTime;
                return this;
            }

            /**
             * <p>The assets used for this generation. An empty array is returned for text-to-video.</p>
             * <p>This parameter is required.</p>
             */
            public Builder inputAssets(java.util.List<InputAssets> inputAssets) {
                this.inputAssets = inputAssets;
                return this;
            }

            /**
             * <p>The ID of the task returned when the task is submitted.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>agsr_548b051341e04d39833554ff55f0fceb</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The model parameters used for this generation.</p>
             * <p>This parameter is required.</p>
             */
            public Builder jobParams(JobParams jobParams) {
                this.jobParams = jobParams;
                return this;
            }

            /**
             * <p>The actual generation method.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>image_to_video</p>
             */
            public Builder jobType(String jobType) {
                this.jobType = jobType;
                return this;
            }

            /**
             * <p>The model used to generate the original video.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>wan3.0-video-prime</p>
             */
            public Builder model(String model) {
                this.model = model;
                return this;
            }

            /**
             * <p>The list of final videos. It contains one video when the task status is Finished and an empty array in other states.</p>
             * <p>This parameter is required.</p>
             */
            public Builder outputs(java.util.List<Outputs> outputs) {
                this.outputs = outputs;
                return this;
            }

            /**
             * <p>The task prompt.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>A blue paper boat drifts slowly on the water surface, with the camera moving steadily forward</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>The resolution of the original video.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>720P</p>
             */
            public Builder resolution(String resolution) {
                this.resolution = resolution;
                return this;
            }

            /**
             * <p>The task status. Created indicates that the task is created. Executing indicates that the task is being processed. Finished indicates that the task is completed. Failed indicates that the task has failed.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Finished</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The actual configuration used for this super-resolution.</p>
             * <p>This parameter is required.</p>
             */
            public Builder superResolution(SuperResolution superResolution) {
                this.superResolution = superResolution;
                return this;
            }

            public Jobs build() {
                return new Jobs(this);
            } 

        } 

    }
}
