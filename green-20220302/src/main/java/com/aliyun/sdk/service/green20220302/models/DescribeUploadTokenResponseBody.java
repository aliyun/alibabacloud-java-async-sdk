// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.green20220302.models;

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
 * {@link DescribeUploadTokenResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeUploadTokenResponseBody</p>
 */
public class DescribeUploadTokenResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private Integer code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Msg")
    private String msg;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeUploadTokenResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.msg = builder.msg;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUploadTokenResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public Integer getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return msg
     */
    public String getMsg() {
        return this.msg;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Integer code; 
        private Data data; 
        private String msg; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeUploadTokenResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.msg = model.msg;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The return code. A value of 200 indicates success.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(Integer code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The response message for the request.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAA-BBBB-CCCCC-DDDD-EEEEEEEE****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeUploadTokenResponseBody build() {
            return new DescribeUploadTokenResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeUploadTokenResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeUploadTokenResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessKeyId")
        private String accessKeyId;

        @com.aliyun.core.annotation.NameInMap("AccessKeySecret")
        private String accessKeySecret;

        @com.aliyun.core.annotation.NameInMap("BucketName")
        private String bucketName;

        @com.aliyun.core.annotation.NameInMap("Expiration")
        private Integer expiration;

        @com.aliyun.core.annotation.NameInMap("FileNamePrefix")
        private String fileNamePrefix;

        @com.aliyun.core.annotation.NameInMap("OssInternalEndPoint")
        private String ossInternalEndPoint;

        @com.aliyun.core.annotation.NameInMap("OssInternetEndPoint")
        private String ossInternetEndPoint;

        @com.aliyun.core.annotation.NameInMap("SecurityToken")
        private String securityToken;

        private Data(Builder builder) {
            this.accessKeyId = builder.accessKeyId;
            this.accessKeySecret = builder.accessKeySecret;
            this.bucketName = builder.bucketName;
            this.expiration = builder.expiration;
            this.fileNamePrefix = builder.fileNamePrefix;
            this.ossInternalEndPoint = builder.ossInternalEndPoint;
            this.ossInternetEndPoint = builder.ossInternetEndPoint;
            this.securityToken = builder.securityToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return accessKeyId
         */
        public String getAccessKeyId() {
            return this.accessKeyId;
        }

        /**
         * @return accessKeySecret
         */
        public String getAccessKeySecret() {
            return this.accessKeySecret;
        }

        /**
         * @return bucketName
         */
        public String getBucketName() {
            return this.bucketName;
        }

        /**
         * @return expiration
         */
        public Integer getExpiration() {
            return this.expiration;
        }

        /**
         * @return fileNamePrefix
         */
        public String getFileNamePrefix() {
            return this.fileNamePrefix;
        }

        /**
         * @return ossInternalEndPoint
         */
        public String getOssInternalEndPoint() {
            return this.ossInternalEndPoint;
        }

        /**
         * @return ossInternetEndPoint
         */
        public String getOssInternetEndPoint() {
            return this.ossInternetEndPoint;
        }

        /**
         * @return securityToken
         */
        public String getSecurityToken() {
            return this.securityToken;
        }

        public static final class Builder {
            private String accessKeyId; 
            private String accessKeySecret; 
            private String bucketName; 
            private Integer expiration; 
            private String fileNamePrefix; 
            private String ossInternalEndPoint; 
            private String ossInternetEndPoint; 
            private String securityToken; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.accessKeyId = model.accessKeyId;
                this.accessKeySecret = model.accessKeySecret;
                this.bucketName = model.bucketName;
                this.expiration = model.expiration;
                this.fileNamePrefix = model.fileNamePrefix;
                this.ossInternalEndPoint = model.ossInternalEndPoint;
                this.ossInternetEndPoint = model.ossInternetEndPoint;
                this.securityToken = model.securityToken;
            } 

            /**
             * <p>The AccessKey ID of the temporary credential for file upload.</p>
             * 
             * <strong>example:</strong>
             * <p>STS.NUEUjvDqMuvH6oQA1TXxxH4wVR</p>
             */
            public Builder accessKeyId(String accessKeyId) {
                this.accessKeyId = accessKeyId;
                return this;
            }

            /**
             * <p>The AccessKey secret of the temporary credential.</p>
             * 
             * <strong>example:</strong>
             * <p>wJalrXUtnFEMIK7MDENGbPxRfiCYEXAMPLEKEY</p>
             */
            public Builder accessKeySecret(String accessKeySecret) {
                this.accessKeySecret = accessKeySecret;
                return this;
            }

            /**
             * <p>The name of the bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>oss-cip-shanghai</p>
             */
            public Builder bucketName(String bucketName) {
                this.bucketName = bucketName;
                return this;
            }

            /**
             * <p>The expiration time.</p>
             * 
             * <strong>example:</strong>
             * <p>1720577200</p>
             */
            public Builder expiration(Integer expiration) {
                this.expiration = expiration;
                return this;
            }

            /**
             * <p>The file name prefix.</p>
             * 
             * <strong>example:</strong>
             * <p>upload/1xxb89/</p>
             */
            public Builder fileNamePrefix(String fileNamePrefix) {
                this.fileNamePrefix = fileNamePrefix;
                return this;
            }

            /**
             * <p>The internal endpoint of OSS.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://oss-cn-shanghai-internal.aliyuncs.com">https://oss-cn-shanghai-internal.aliyuncs.com</a></p>
             */
            public Builder ossInternalEndPoint(String ossInternalEndPoint) {
                this.ossInternalEndPoint = ossInternalEndPoint;
                return this;
            }

            /**
             * <p>The public endpoint of OSS.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://oss-cn-shanghai.aliyuncs.com">https://oss-cn-shanghai.aliyuncs.com</a></p>
             */
            public Builder ossInternetEndPoint(String ossInternetEndPoint) {
                this.ossInternetEndPoint = ossInternetEndPoint;
                return this;
            }

            /**
             * <p>The security token of the temporary credential for file upload.</p>
             * 
             * <strong>example:</strong>
             * <p>CAISrgJ1q6Ft5B2yfSjIr5EXAMPLETOKEN</p>
             */
            public Builder securityToken(String securityToken) {
                this.securityToken = securityToken;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
