// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link CreateUserCloudAccessResponseBody} extends {@link TeaModel}
 *
 * <p>CreateUserCloudAccessResponseBody</p>
 */
public class CreateUserCloudAccessResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private String success;

    private CreateUserCloudAccessResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateUserCloudAccessResponseBody create() {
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
    public String getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private String success; 

        private Builder() {
        } 

        private Builder(CreateUserCloudAccessResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business status code for this call. <code>200</code> indicates that the call succeeded.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The third-party cloud access record returned after a successful call.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The result message for this call. <code>success</code> is returned if the call succeeds.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>f12ab3e8-76a9-4f2b-8c10-2d31ae479006</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call succeeded. <code>true</code> indicates success, and <code>false</code> indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(String success) {
            this.success = success;
            return this;
        }

        public CreateUserCloudAccessResponseBody build() {
            return new CreateUserCloudAccessResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateUserCloudAccessResponseBody} extends {@link TeaModel}
     *
     * <p>CreateUserCloudAccessResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CloudAccessDesc")
        private String cloudAccessDesc;

        @com.aliyun.core.annotation.NameInMap("CloudAccessId")
        private String cloudAccessId;

        @com.aliyun.core.annotation.NameInMap("CloudAccessKeyIdDigest")
        private String cloudAccessKeyIdDigest;

        @com.aliyun.core.annotation.NameInMap("CloudAccessSecretDigest")
        private String cloudAccessSecretDigest;

        @com.aliyun.core.annotation.NameInMap("CloudType")
        private String cloudType;

        @com.aliyun.core.annotation.NameInMap("CloudUserId")
        private String cloudUserId;

        @com.aliyun.core.annotation.NameInMap("KmsKeyRegion")
        private String kmsKeyRegion;

        @com.aliyun.core.annotation.NameInMap("KmsMainKeyId")
        private String kmsMainKeyId;

        private Data(Builder builder) {
            this.cloudAccessDesc = builder.cloudAccessDesc;
            this.cloudAccessId = builder.cloudAccessId;
            this.cloudAccessKeyIdDigest = builder.cloudAccessKeyIdDigest;
            this.cloudAccessSecretDigest = builder.cloudAccessSecretDigest;
            this.cloudType = builder.cloudType;
            this.cloudUserId = builder.cloudUserId;
            this.kmsKeyRegion = builder.kmsKeyRegion;
            this.kmsMainKeyId = builder.kmsMainKeyId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return cloudAccessDesc
         */
        public String getCloudAccessDesc() {
            return this.cloudAccessDesc;
        }

        /**
         * @return cloudAccessId
         */
        public String getCloudAccessId() {
            return this.cloudAccessId;
        }

        /**
         * @return cloudAccessKeyIdDigest
         */
        public String getCloudAccessKeyIdDigest() {
            return this.cloudAccessKeyIdDigest;
        }

        /**
         * @return cloudAccessSecretDigest
         */
        public String getCloudAccessSecretDigest() {
            return this.cloudAccessSecretDigest;
        }

        /**
         * @return cloudType
         */
        public String getCloudType() {
            return this.cloudType;
        }

        /**
         * @return cloudUserId
         */
        public String getCloudUserId() {
            return this.cloudUserId;
        }

        /**
         * @return kmsKeyRegion
         */
        public String getKmsKeyRegion() {
            return this.kmsKeyRegion;
        }

        /**
         * @return kmsMainKeyId
         */
        public String getKmsMainKeyId() {
            return this.kmsMainKeyId;
        }

        public static final class Builder {
            private String cloudAccessDesc; 
            private String cloudAccessId; 
            private String cloudAccessKeyIdDigest; 
            private String cloudAccessSecretDigest; 
            private String cloudType; 
            private String cloudUserId; 
            private String kmsKeyRegion; 
            private String kmsMainKeyId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.cloudAccessDesc = model.cloudAccessDesc;
                this.cloudAccessId = model.cloudAccessId;
                this.cloudAccessKeyIdDigest = model.cloudAccessKeyIdDigest;
                this.cloudAccessSecretDigest = model.cloudAccessSecretDigest;
                this.cloudType = model.cloudType;
                this.cloudUserId = model.cloudUserId;
                this.kmsKeyRegion = model.kmsKeyRegion;
                this.kmsMainKeyId = model.kmsMainKeyId;
            } 

            /**
             * <p>The description provided when the access record was created.</p>
             * 
             * <strong>example:</strong>
             * <p>AWS business monitoring access</p>
             */
            public Builder cloudAccessDesc(String cloudAccessDesc) {
                this.cloudAccessDesc = cloudAccessDesc;
                return this;
            }

            /**
             * <p>The ID assigned by CloudMonitor to the new access record.</p>
             * 
             * <strong>example:</strong>
             * <p>uoo5ql3lmh1hnbditdlpsl3026</p>
             */
            public Builder cloudAccessId(String cloudAccessId) {
                this.cloudAccessId = cloudAccessId;
                return this;
            }

            /**
             * <p>The desensitized display value of the third-party cloud AccessKey ID.</p>
             * 
             * <strong>example:</strong>
             * <p>AKI***LE</p>
             */
            public Builder cloudAccessKeyIdDigest(String cloudAccessKeyIdDigest) {
                this.cloudAccessKeyIdDigest = cloudAccessKeyIdDigest;
                return this;
            }

            /**
             * <p>The desensitized display value of the third-party cloud AccessKey Secret.</p>
             * 
             * <strong>example:</strong>
             * <p>wJa***EY</p>
             */
            public Builder cloudAccessSecretDigest(String cloudAccessSecretDigest) {
                this.cloudAccessSecretDigest = cloudAccessSecretDigest;
                return this;
            }

            /**
             * <p>The identifier of the third-party cloud vendor specified when the access record was created.</p>
             * 
             * <strong>example:</strong>
             * <p>aws</p>
             */
            public Builder cloudType(String cloudType) {
                this.cloudType = cloudType;
                return this;
            }

            /**
             * <p>The identifier of the third-party cloud user corresponding to this access record.</p>
             * 
             * <strong>example:</strong>
             * <p>123456</p>
             */
            public Builder cloudUserId(String cloudUserId) {
                this.cloudUserId = cloudUserId;
                return this;
            }

            /**
             * <p>The region ID of the Alibaba Cloud KMS master key used when the access record was created.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder kmsKeyRegion(String kmsKeyRegion) {
                this.kmsKeyRegion = kmsKeyRegion;
                return this;
            }

            /**
             * <p>The desensitized value of the Alibaba Cloud KMS master key ID used when the access record was created.</p>
             * 
             * <strong>example:</strong>
             * <p>d20***fe930</p>
             */
            public Builder kmsMainKeyId(String kmsMainKeyId) {
                this.kmsMainKeyId = kmsMainKeyId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
