// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sddp20260120.models;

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
 * {@link DetectOssObjectResponseBody} extends {@link TeaModel}
 *
 * <p>DetectOssObjectResponseBody</p>
 */
public class DetectOssObjectResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Result")
    private Result result;

    @com.aliyun.core.annotation.NameInMap("ResultId")
    private String resultId;

    @com.aliyun.core.annotation.NameInMap("State")
    private String state;

    private DetectOssObjectResponseBody(Builder builder) {
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.result = builder.result;
        this.resultId = builder.resultId;
        this.state = builder.state;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DetectOssObjectResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return result
     */
    public Result getResult() {
        return this.result;
    }

    /**
     * @return resultId
     */
    public String getResultId() {
        return this.resultId;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    public static final class Builder {
        private String errorMessage; 
        private String requestId; 
        private Result result; 
        private String resultId; 
        private String state; 

        private Builder() {
        } 

        private Builder(DetectOssObjectResponseBody model) {
            this.errorMessage = model.errorMessage;
            this.requestId = model.requestId;
            this.result = model.result;
            this.resultId = model.resultId;
            this.state = model.state;
        } 

        /**
         * <p>The reason for the detection failure. This parameter is returned when State is FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>The file scan timed out. Please submit a new scan.</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The unique identifier of the API request, which is used to troubleshoot request issues. A new request ID is generated for each call.</p>
         * 
         * <strong>example:</strong>
         * <p>8D293EB5-36A9-4C53-A71F-CC78D749E3AD</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The detection result of a single OSS object. This parameter is returned only when State is SUCCESS.</p>
         */
        public Builder result(Result result) {
            this.result = result;
            return this;
        }

        /**
         * <p>The ID of the detection result. Multiple queries for the same task share this ID. Pass it as ResultId in the next call.</p>
         * 
         * <strong>example:</strong>
         * <p>832bce4f-2bb5-40cb-9777-b4502ac955af</p>
         */
        public Builder resultId(String resultId) {
            this.resultId = resultId;
            return this;
        }

        /**
         * <p>The status of the task. PROCESSING indicates that the task is being processed and you can continue to query. SUCCESS indicates that the detection is successful and you can read Result. FAILED indicates that the detection failed and you can view ErrorMessage.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        public DetectOssObjectResponseBody build() {
            return new DetectOssObjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DetectOssObjectResponseBody} extends {@link TeaModel}
     *
     * <p>DetectOssObjectResponseBody</p>
     */
    public static class SensitiveData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Category")
        private String category;

        @com.aliyun.core.annotation.NameInMap("Count")
        private Long count;

        @com.aliyun.core.annotation.NameInMap("Data")
        private java.util.List<String> data;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("SensitiveLevel")
        private Long sensitiveLevel;

        private SensitiveData(Builder builder) {
            this.category = builder.category;
            this.count = builder.count;
            this.data = builder.data;
            this.description = builder.description;
            this.id = builder.id;
            this.sensitiveLevel = builder.sensitiveLevel;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SensitiveData create() {
            return builder().build();
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return count
         */
        public Long getCount() {
            return this.count;
        }

        /**
         * @return data
         */
        public java.util.List<String> getData() {
            return this.data;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return sensitiveLevel
         */
        public Long getSensitiveLevel() {
            return this.sensitiveLevel;
        }

        public static final class Builder {
            private String category; 
            private Long count; 
            private java.util.List<String> data; 
            private String description; 
            private Long id; 
            private Long sensitiveLevel; 

            private Builder() {
            } 

            private Builder(SensitiveData model) {
                this.category = model.category;
                this.count = model.count;
                this.data = model.data;
                this.description = model.description;
                this.id = model.id;
                this.sensitiveLevel = model.sensitiveLevel;
            } 

            /**
             * <p>The category of the data matched by the rule. If no category name is returned, this field is an empty string.</p>
             * 
             * <strong>example:</strong>
             * <p>Device identifier</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>The number of times the rule is matched in the object, which may be greater than the number of samples in the Data array.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder count(Long count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The list of samples matched by the rule, which may contain the original sensitive text. Avoid recording samples directly in logs.</p>
             */
            public Builder data(java.util.List<String> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The name of the matched detection rule.</p>
             * 
             * <strong>example:</strong>
             * <p>MAC address</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the matched detection rule.</p>
             * 
             * <strong>example:</strong>
             * <p>2675</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The sensitivity level of the data matched by the rule. For the overall risk level of the object, see RiskLevelId.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder sensitiveLevel(Long sensitiveLevel) {
                this.sensitiveLevel = sensitiveLevel;
                return this;
            }

            public SensitiveData build() {
                return new SensitiveData(this);
            } 

        } 

    }
    /**
     * 
     * {@link DetectOssObjectResponseBody} extends {@link TeaModel}
     *
     * <p>DetectOssObjectResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BucketName")
        private String bucketName;

        @com.aliyun.core.annotation.NameInMap("Category")
        private Long category;

        @com.aliyun.core.annotation.NameInMap("FileCategoryCode")
        private Long fileCategoryCode;

        @com.aliyun.core.annotation.NameInMap("FileMd5")
        private String fileMd5;

        @com.aliyun.core.annotation.NameInMap("IsSensitive")
        private Boolean isSensitive;

        @com.aliyun.core.annotation.NameInMap("MimeType")
        private String mimeType;

        @com.aliyun.core.annotation.NameInMap("ObjectKey")
        private String objectKey;

        @com.aliyun.core.annotation.NameInMap("RiskLevelId")
        private Long riskLevelId;

        @com.aliyun.core.annotation.NameInMap("RuleCount")
        private Integer ruleCount;

        @com.aliyun.core.annotation.NameInMap("SensitiveCount")
        private Integer sensitiveCount;

        @com.aliyun.core.annotation.NameInMap("SensitiveData")
        private java.util.List<SensitiveData> sensitiveData;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Long size;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private Long templateId;

        private Result(Builder builder) {
            this.bucketName = builder.bucketName;
            this.category = builder.category;
            this.fileCategoryCode = builder.fileCategoryCode;
            this.fileMd5 = builder.fileMd5;
            this.isSensitive = builder.isSensitive;
            this.mimeType = builder.mimeType;
            this.objectKey = builder.objectKey;
            this.riskLevelId = builder.riskLevelId;
            this.ruleCount = builder.ruleCount;
            this.sensitiveCount = builder.sensitiveCount;
            this.sensitiveData = builder.sensitiveData;
            this.size = builder.size;
            this.templateId = builder.templateId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return bucketName
         */
        public String getBucketName() {
            return this.bucketName;
        }

        /**
         * @return category
         */
        public Long getCategory() {
            return this.category;
        }

        /**
         * @return fileCategoryCode
         */
        public Long getFileCategoryCode() {
            return this.fileCategoryCode;
        }

        /**
         * @return fileMd5
         */
        public String getFileMd5() {
            return this.fileMd5;
        }

        /**
         * @return isSensitive
         */
        public Boolean getIsSensitive() {
            return this.isSensitive;
        }

        /**
         * @return mimeType
         */
        public String getMimeType() {
            return this.mimeType;
        }

        /**
         * @return objectKey
         */
        public String getObjectKey() {
            return this.objectKey;
        }

        /**
         * @return riskLevelId
         */
        public Long getRiskLevelId() {
            return this.riskLevelId;
        }

        /**
         * @return ruleCount
         */
        public Integer getRuleCount() {
            return this.ruleCount;
        }

        /**
         * @return sensitiveCount
         */
        public Integer getSensitiveCount() {
            return this.sensitiveCount;
        }

        /**
         * @return sensitiveData
         */
        public java.util.List<SensitiveData> getSensitiveData() {
            return this.sensitiveData;
        }

        /**
         * @return size
         */
        public Long getSize() {
            return this.size;
        }

        /**
         * @return templateId
         */
        public Long getTemplateId() {
            return this.templateId;
        }

        public static final class Builder {
            private String bucketName; 
            private Long category; 
            private Long fileCategoryCode; 
            private String fileMd5; 
            private Boolean isSensitive; 
            private String mimeType; 
            private String objectKey; 
            private Long riskLevelId; 
            private Integer ruleCount; 
            private Integer sensitiveCount; 
            private java.util.List<SensitiveData> sensitiveData; 
            private Long size; 
            private Long templateId; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.bucketName = model.bucketName;
                this.category = model.category;
                this.fileCategoryCode = model.fileCategoryCode;
                this.fileMd5 = model.fileMd5;
                this.isSensitive = model.isSensitive;
                this.mimeType = model.mimeType;
                this.objectKey = model.objectKey;
                this.riskLevelId = model.riskLevelId;
                this.ruleCount = model.ruleCount;
                this.sensitiveCount = model.sensitiveCount;
                this.sensitiveData = model.sensitiveData;
                this.size = model.size;
                this.templateId = model.templateId;
            } 

            /**
             * <p>The name of the bucket where the detected object is located.</p>
             * 
             * <strong>example:</strong>
             * <p>example-bucket</p>
             */
            public Builder bucketName(String bucketName) {
                this.bucketName = bucketName;
                return this;
            }

            /**
             * <p>The ID of the file format determined by the detection engine.</p>
             * 
             * <strong>example:</strong>
             * <p>800021</p>
             */
            public Builder category(Long category) {
                this.category = category;
                return this;
            }

            /**
             * <p>The code of the category to which the file belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder fileCategoryCode(Long fileCategoryCode) {
                this.fileCategoryCode = fileCategoryCode;
                return this;
            }

            /**
             * <p>The MD5 digest of the file content.</p>
             * 
             * <strong>example:</strong>
             * <p>b8910f32add4d36365979687032deaf2</p>
             */
            public Builder fileMd5(String fileMd5) {
                this.fileMd5 = fileMd5;
                return this;
            }

            /**
             * <p>Indicates whether the object contains sensitive data. A value of true indicates that sensitive data is detected. A value of false indicates that no sensitive data is detected.</p>
             */
            public Builder isSensitive(Boolean isSensitive) {
                this.isSensitive = isSensitive;
                return this;
            }

            /**
             * <p>The MIME type of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>text/csv</p>
             */
            public Builder mimeType(String mimeType) {
                this.mimeType = mimeType;
                return this;
            }

            /**
             * <p>The full name of the detected object, including the directory prefix.</p>
             * 
             * <strong>example:</strong>
             * <p>examples/devices.csv</p>
             */
            public Builder objectKey(String objectKey) {
                this.objectKey = objectKey;
                return this;
            }

            /**
             * <p>The ID of the object risk level evaluated by the detection template.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder riskLevelId(Long riskLevelId) {
                this.riskLevelId = riskLevelId;
                return this;
            }

            /**
             * <p>The number of different detection rules matched by the object.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder ruleCount(Integer ruleCount) {
                this.ruleCount = ruleCount;
                return this;
            }

            /**
             * <p>The total number of sensitive data samples returned by all rule hits. For the actual number of hits for each rule, see the corresponding Count.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder sensitiveCount(Integer sensitiveCount) {
                this.sensitiveCount = sensitiveCount;
                return this;
            }

            /**
             * <p>The detection details of the rule hits, including the number of hits and samples.</p>
             */
            public Builder sensitiveData(java.util.List<SensitiveData> sensitiveData) {
                this.sensitiveData = sensitiveData;
                return this;
            }

            /**
             * <p>The size of the object, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>5321</p>
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The ID of the template actually used for this detection.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder templateId(Long templateId) {
                this.templateId = templateId;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
}
