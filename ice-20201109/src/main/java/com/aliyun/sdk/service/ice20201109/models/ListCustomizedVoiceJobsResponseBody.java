// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ice20201109.models;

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
 * {@link ListCustomizedVoiceJobsResponseBody} extends {@link TeaModel}
 *
 * <p>ListCustomizedVoiceJobsResponseBody</p>
 */
public class ListCustomizedVoiceJobsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListCustomizedVoiceJobsResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCustomizedVoiceJobsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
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
        private Data data; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListCustomizedVoiceJobsResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The response data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p><strong><strong><strong>3B-0E1A-586A-AC29-742247</strong></strong></strong></p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the operation is successful. Valid values:</p>
         * <ul>
         * <li>true: Successful.</li>
         * <li>false: Failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListCustomizedVoiceJobsResponseBody build() {
            return new ListCustomizedVoiceJobsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListCustomizedVoiceJobsResponseBody} extends {@link TeaModel}
     *
     * <p>ListCustomizedVoiceJobsResponseBody</p>
     */
    public static class CustomizedVoiceJobList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Gender")
        private String gender;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("JobId")
        private String jobId;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("Scenario")
        private String scenario;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("VoiceDesc")
        private String voiceDesc;

        @com.aliyun.core.annotation.NameInMap("VoiceId")
        private String voiceId;

        @com.aliyun.core.annotation.NameInMap("VoiceName")
        private String voiceName;

        private CustomizedVoiceJobList(Builder builder) {
            this.createTime = builder.createTime;
            this.gender = builder.gender;
            this.gmtCreate = builder.gmtCreate;
            this.jobId = builder.jobId;
            this.message = builder.message;
            this.scenario = builder.scenario;
            this.status = builder.status;
            this.type = builder.type;
            this.voiceDesc = builder.voiceDesc;
            this.voiceId = builder.voiceId;
            this.voiceName = builder.voiceName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CustomizedVoiceJobList create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return gender
         */
        public String getGender() {
            return this.gender;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return jobId
         */
        public String getJobId() {
            return this.jobId;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return scenario
         */
        public String getScenario() {
            return this.scenario;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return voiceDesc
         */
        public String getVoiceDesc() {
            return this.voiceDesc;
        }

        /**
         * @return voiceId
         */
        public String getVoiceId() {
            return this.voiceId;
        }

        /**
         * @return voiceName
         */
        public String getVoiceName() {
            return this.voiceName;
        }

        public static final class Builder {
            private String createTime; 
            private String gender; 
            private String gmtCreate; 
            private String jobId; 
            private String message; 
            private String scenario; 
            private String status; 
            private String type; 
            private String voiceDesc; 
            private String voiceId; 
            private String voiceName; 

            private Builder() {
            } 

            private Builder(CustomizedVoiceJobList model) {
                this.createTime = model.createTime;
                this.gender = model.gender;
                this.gmtCreate = model.gmtCreate;
                this.jobId = model.jobId;
                this.message = model.message;
                this.scenario = model.scenario;
                this.status = model.status;
                this.type = model.type;
                this.voiceDesc = model.voiceDesc;
                this.voiceId = model.voiceId;
                this.voiceName = model.voiceName;
            } 

            /**
             * <p>The time when the task was created.</p>
             * <ul>
             * <li>The time is displayed in UTC.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>2023-04-01T06:23:59Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The gender. Valid values:</p>
             * <ul>
             * <li>female: Female.</li>
             * <li>male: Male.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>female</p>
             */
            public Builder gender(String gender) {
                this.gender = gender;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2022-06-27T02:42:28Z</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The ID of the voice cloning task.</p>
             * 
             * <strong>example:</strong>
             * <p>2245ab99a7fd4116a4fd3f499b7a56c5</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The additional description of the status.</p>
             * 
             * <strong>example:</strong>
             * <p>Successful training</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The scenario. Valid values:</p>
             * <ul>
             * <li>story: Story.</li>
             * <li>interaction: Interaction.</li>
             * <li>navigation: Navigation.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>story</p>
             */
            public Builder scenario(String scenario) {
                this.scenario = scenario;
                return this;
            }

            /**
             * <p>The status of the task. Valid values:</p>
             * <ul>
             * <li>Initialization: Initialized.</li>
             * <li>AudioDetecting: Detecting audio.</li>
             * <li>PreTraining: Submitted for training and pending.</li>
             * <li>Training: Training.</li>
             * <li>Success: Training succeeded.</li>
             * <li>Fail: Training failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Success</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The type of the voice. Valid values:</p>
             * <ul>
             * <li>Basic: Basic Edition.</li>
             * <li>Standard: Standard Edition.</li>
             * <li>CosyVoice: CosyVoice Edition.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Standard</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The description of the voice.</p>
             * <ul>
             * <li>The description cannot exceed 256 characters in length.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>This is the description of this voice</p>
             */
            public Builder voiceDesc(String voiceDesc) {
                this.voiceDesc = voiceDesc;
                return this;
            }

            /**
             * <p>The ID of the voice.</p>
             * 
             * <strong>example:</strong>
             * <p>xiaozhuan</p>
             */
            public Builder voiceId(String voiceId) {
                this.voiceId = voiceId;
                return this;
            }

            /**
             * <p>The name of the voice, which is typically in Chinese.</p>
             * <ul>
             * <li>The name cannot exceed 32 characters in length.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Small Special</p>
             */
            public Builder voiceName(String voiceName) {
                this.voiceName = voiceName;
                return this;
            }

            public CustomizedVoiceJobList build() {
                return new CustomizedVoiceJobList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListCustomizedVoiceJobsResponseBody} extends {@link TeaModel}
     *
     * <p>ListCustomizedVoiceJobsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CustomizedVoiceJobList")
        private java.util.List<CustomizedVoiceJobList> customizedVoiceJobList;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private Data(Builder builder) {
            this.customizedVoiceJobList = builder.customizedVoiceJobList;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return customizedVoiceJobList
         */
        public java.util.List<CustomizedVoiceJobList> getCustomizedVoiceJobList() {
            return this.customizedVoiceJobList;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<CustomizedVoiceJobList> customizedVoiceJobList; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.customizedVoiceJobList = model.customizedVoiceJobList;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of voice cloning tasks.</p>
             */
            public Builder customizedVoiceJobList(java.util.List<CustomizedVoiceJobList> customizedVoiceJobList) {
                this.customizedVoiceJobList = customizedVoiceJobList;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>271</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
