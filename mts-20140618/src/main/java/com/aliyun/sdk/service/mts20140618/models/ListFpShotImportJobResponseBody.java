// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mts20140618.models;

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
 * {@link ListFpShotImportJobResponseBody} extends {@link TeaModel}
 *
 * <p>ListFpShotImportJobResponseBody</p>
 */
public class ListFpShotImportJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FpShotImportJobList")
    private java.util.List<FpShotImportJobList> fpShotImportJobList;

    @com.aliyun.core.annotation.NameInMap("NonExistIds")
    private java.util.List<String> nonExistIds;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListFpShotImportJobResponseBody(Builder builder) {
        this.fpShotImportJobList = builder.fpShotImportJobList;
        this.nonExistIds = builder.nonExistIds;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListFpShotImportJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fpShotImportJobList
     */
    public java.util.List<FpShotImportJobList> getFpShotImportJobList() {
        return this.fpShotImportJobList;
    }

    /**
     * @return nonExistIds
     */
    public java.util.List<String> getNonExistIds() {
        return this.nonExistIds;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<FpShotImportJobList> fpShotImportJobList; 
        private java.util.List<String> nonExistIds; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListFpShotImportJobResponseBody model) {
            this.fpShotImportJobList = model.fpShotImportJobList;
            this.nonExistIds = model.nonExistIds;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The text fingerprint import jobs.</p>
         */
        public Builder fpShotImportJobList(java.util.List<FpShotImportJobList> fpShotImportJobList) {
            this.fpShotImportJobList = fpShotImportJobList;
            return this;
        }

        /**
         * <p>The list of non-existent job IDs. This parameter is not returned if no data is found.</p>
         */
        public Builder nonExistIds(java.util.List<String> nonExistIds) {
            this.nonExistIds = nonExistIds;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>25818875-5F78-4A13-BEF6-D7393642CA58</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListFpShotImportJobResponseBody build() {
            return new ListFpShotImportJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListFpShotImportJobResponseBody} extends {@link TeaModel}
     *
     * <p>ListFpShotImportJobResponseBody</p>
     */
    public static class FpShotImportJobList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("FinishTime")
        private String finishTime;

        @com.aliyun.core.annotation.NameInMap("FpDBId")
        private String fpDBId;

        @com.aliyun.core.annotation.NameInMap("FpImportConfig")
        private String fpImportConfig;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Input")
        private String input;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("PipelineId")
        private String pipelineId;

        @com.aliyun.core.annotation.NameInMap("ProcessMessage")
        private String processMessage;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UserData")
        private String userData;

        private FpShotImportJobList(Builder builder) {
            this.code = builder.code;
            this.createTime = builder.createTime;
            this.finishTime = builder.finishTime;
            this.fpDBId = builder.fpDBId;
            this.fpImportConfig = builder.fpImportConfig;
            this.id = builder.id;
            this.input = builder.input;
            this.message = builder.message;
            this.pipelineId = builder.pipelineId;
            this.processMessage = builder.processMessage;
            this.status = builder.status;
            this.userData = builder.userData;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotImportJobList create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return finishTime
         */
        public String getFinishTime() {
            return this.finishTime;
        }

        /**
         * @return fpDBId
         */
        public String getFpDBId() {
            return this.fpDBId;
        }

        /**
         * @return fpImportConfig
         */
        public String getFpImportConfig() {
            return this.fpImportConfig;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return input
         */
        public String getInput() {
            return this.input;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return pipelineId
         */
        public String getPipelineId() {
            return this.pipelineId;
        }

        /**
         * @return processMessage
         */
        public String getProcessMessage() {
            return this.processMessage;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return userData
         */
        public String getUserData() {
            return this.userData;
        }

        public static final class Builder {
            private String code; 
            private String createTime; 
            private String finishTime; 
            private String fpDBId; 
            private String fpImportConfig; 
            private String id; 
            private String input; 
            private String message; 
            private String pipelineId; 
            private String processMessage; 
            private String status; 
            private String userData; 

            private Builder() {
            } 

            private Builder(FpShotImportJobList model) {
                this.code = model.code;
                this.createTime = model.createTime;
                this.finishTime = model.finishTime;
                this.fpDBId = model.fpDBId;
                this.fpImportConfig = model.fpImportConfig;
                this.id = model.id;
                this.input = model.input;
                this.message = model.message;
                this.pipelineId = model.pipelineId;
                this.processMessage = model.processMessage;
                this.status = model.status;
                this.userData = model.userData;
            } 

            /**
             * <p>The error code of the import job.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The time when the job was created. The time is displayed in UTC and follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-06-30T00:33:18Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The time when the job was completed. The time is displayed in UTC and follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-06-30T00:34:02Z</p>
             */
            public Builder finishTime(String finishTime) {
                this.finishTime = finishTime;
                return this;
            }

            /**
             * <p>The ID of the fingerprint library.</p>
             * 
             * <strong>example:</strong>
             * <p>2288c6ca184c0e47098a5b665e2a12****</p>
             */
            public Builder fpDBId(String fpDBId) {
                this.fpDBId = fpDBId;
                return this;
            }

            /**
             * <p>The import configurations.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;&quot;</p>
             */
            public Builder fpImportConfig(String fpImportConfig) {
                this.fpImportConfig = fpImportConfig;
                return this;
            }

            /**
             * <p>The ID of the import job.</p>
             * 
             * <strong>example:</strong>
             * <p>25bacf2824614bcf9273dc0744db****</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The input file.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Bucket&quot;:&quot;mts-example****&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;test-0828/video/test.mp4&quot;}</p>
             */
            public Builder input(String input) {
                this.input = input;
                return this;
            }

            /**
             * <p>The error message of the import job.</p>
             * 
             * <strong>example:</strong>
             * <p>Success</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The ID of the MPS queue.</p>
             * 
             * <strong>example:</strong>
             * <p>ebb51ee30f0b49aba959823fa991****</p>
             */
            public Builder pipelineId(String pipelineId) {
                this.pipelineId = pipelineId;
                return this;
            }

            /**
             * <p>The processing message of the import job.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://testbucket.oss-cn-shanghai.aliyuncs.com/932ajjw***32ssoj_importResult.txt">http://testbucket.oss-cn-shanghai.aliyuncs.com/932ajjw***32ssoj_importResult.txt</a></p>
             */
            public Builder processMessage(String processMessage) {
                this.processMessage = processMessage;
                return this;
            }

            /**
             * <p>The status of the import job. Valid values:</p>
             * <ul>
             * <li><p>Processing: The job is being processed.</p>
             * </li>
             * <li><p>Fail: The job failed.</p>
             * </li>
             * <li><p>Success: The job succeeded.</p>
             * </li>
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
             * <p>The custom user data.</p>
             * 
             * <strong>example:</strong>
             * <p>001</p>
             */
            public Builder userData(String userData) {
                this.userData = userData;
                return this;
            }

            public FpShotImportJobList build() {
                return new FpShotImportJobList(this);
            } 

        } 

    }
}
