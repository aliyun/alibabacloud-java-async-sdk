// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpDetectOssObjectResponseBody} extends {@link TeaModel}
 *
 * <p>SddpDetectOssObjectResponseBody</p>
 */
public class SddpDetectOssObjectResponseBody extends TeaModel {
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

    private SddpDetectOssObjectResponseBody(Builder builder) {
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.result = builder.result;
        this.resultId = builder.resultId;
        this.state = builder.state;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpDetectOssObjectResponseBody create() {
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

        private Builder(SddpDetectOssObjectResponseBody model) {
            this.errorMessage = model.errorMessage;
            this.requestId = model.requestId;
            this.result = model.result;
            this.resultId = model.resultId;
            this.state = model.state;
        } 

        /**
         * <p>The cause returned when the identification task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The file scan timed out. Please submit a new scan.</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can use the ID to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The single-file identification results. This parameter is returned only when State is SUCCESS.</p>
         */
        public Builder result(Result result) {
            this.result = result;
            return this;
        }

        /**
         * <p>The result ID of the identification task. Pass this ID back as the ResultId request parameter when you query the results.</p>
         * 
         * <strong>example:</strong>
         * <p>6ba7b811-9dad-41d1-80b4-00c04fd430c8</p>
         */
        public Builder resultId(String resultId) {
            this.resultId = resultId;
            return this;
        }

        /**
         * <p>The asynchronous status of the single-file identification task. This status determines whether to continue querying the results. Valid values:</p>
         * <ul>
         * <li><code>PROCESSING</code>: The task is submitted or being processed. Retain the ResultId and continue to query the results by using the same region, bucket, and object name.</li>
         * <li><code>SUCCESS</code>: The identification task is complete. Read Result to obtain the hit data and risk level.</li>
         * <li><code>FAILED</code>: The identification task failed. Read ErrorMessage and check object access or file format, or resubmit the task based on the cause.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PROCESSING</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        public SddpDetectOssObjectResponseBody build() {
            return new SddpDetectOssObjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SddpDetectOssObjectResponseBody} extends {@link TeaModel}
     *
     * <p>SddpDetectOssObjectResponseBody</p>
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
             * <p>The data category of the hit entry.</p>
             * 
             * <strong>example:</strong>
             * <p>Email</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>The number of times the rule is hit.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder count(Long count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The hit samples returned for the entry.</p>
             */
            public Builder data(java.util.List<String> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The description of the hit data category or rule.</p>
             * 
             * <strong>example:</strong>
             * <p>Email address</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the identification rule associated with the hit entry.</p>
             * 
             * <strong>example:</strong>
             * <p>2601</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The sensitivity level of the hit entry.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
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
     * {@link SddpDetectOssObjectResponseBody} extends {@link TeaModel}
     *
     * <p>SddpDetectOssObjectResponseBody</p>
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
             * <p>The name of the OSS bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>example-archive</p>
             */
            public Builder bucketName(String bucketName) {
                this.bucketName = bucketName;
                return this;
            }

            /**
             * <p>The file format ID determined by the identification engine.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder category(Long category) {
                this.category = category;
                return this;
            }

            /**
             * <p>The file category code. You can call SddpListFileCategories to obtain this code.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder fileCategoryCode(Long fileCategoryCode) {
                this.fileCategoryCode = fileCategoryCode;
                return this;
            }

            /**
             * <p>The MD5 digest of the object content.</p>
             * 
             * <strong>example:</strong>
             * <p>57a449cbbe0cdd5ce7ef446aa96fbda1</p>
             */
            public Builder fileMd5(String fileMd5) {
                this.fileMd5 = fileMd5;
                return this;
            }

            /**
             * <p>Specifies whether sensitive data is identified. A value of true indicates that sensitive data is identified.</p>
             */
            public Builder isSensitive(Boolean isSensitive) {
                this.isSensitive = isSensitive;
                return this;
            }

            /**
             * <p>The MIME type of the object.</p>
             * 
             * <strong>example:</strong>
             * <p>application/pdf</p>
             */
            public Builder mimeType(String mimeType) {
                this.mimeType = mimeType;
                return this;
            }

            /**
             * <p>The full name of the object, including the directory prefix. The object key is case-sensitive.</p>
             * 
             * <strong>example:</strong>
             * <p>reports/2026/summary.pdf</p>
             */
            public Builder objectKey(String objectKey) {
                this.objectKey = objectKey;
                return this;
            }

            /**
             * <p>The risk level ID. ID <code>1</code> corresponds to <code>S0</code>, and IDs <code>2</code> to <code>11</code> correspond to <code>S1</code> to <code>S10</code> in sequence. A larger number indicates a higher risk level.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder riskLevelId(Long riskLevelId) {
                this.riskLevelId = riskLevelId;
                return this;
            }

            /**
             * <p>The number of identification rules hit by the object.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder ruleCount(Integer ruleCount) {
                this.ruleCount = ruleCount;
                return this;
            }

            /**
             * <p>The number of sensitive data entries hit in the object.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder sensitiveCount(Integer sensitiveCount) {
                this.sensitiveCount = sensitiveCount;
                return this;
            }

            /**
             * <p>The hit sensitive data entries, including the identification rules and hit information.</p>
             */
            public Builder sensitiveData(java.util.List<SensitiveData> sensitiveData) {
                this.sensitiveData = sensitiveData;
                return this;
            }

            /**
             * <p>The size of the object. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The ID of the identification template used for OSS.</p>
             * 
             * <strong>example:</strong>
             * <p>99</p>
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
