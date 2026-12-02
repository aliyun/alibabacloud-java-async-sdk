// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cas20200407.models;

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
 * {@link UploadUserCertificateResponseBody} extends {@link TeaModel}
 *
 * <p>UploadUserCertificateResponseBody</p>
 */
public class UploadUserCertificateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CertId")
    private Long certId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ResourceId")
    private String resourceId;

    @com.aliyun.core.annotation.NameInMap("UploadInstanceId")
    private Long uploadInstanceId;

    @com.aliyun.core.annotation.NameInMap("UploadInstanceInstanceId")
    private String uploadInstanceInstanceId;

    private UploadUserCertificateResponseBody(Builder builder) {
        this.certId = builder.certId;
        this.requestId = builder.requestId;
        this.resourceId = builder.resourceId;
        this.uploadInstanceId = builder.uploadInstanceId;
        this.uploadInstanceInstanceId = builder.uploadInstanceInstanceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UploadUserCertificateResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return certId
     */
    public Long getCertId() {
        return this.certId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return resourceId
     */
    public String getResourceId() {
        return this.resourceId;
    }

    /**
     * @return uploadInstanceId
     */
    public Long getUploadInstanceId() {
        return this.uploadInstanceId;
    }

    /**
     * @return uploadInstanceInstanceId
     */
    public String getUploadInstanceInstanceId() {
        return this.uploadInstanceInstanceId;
    }

    public static final class Builder {
        private Long certId; 
        private String requestId; 
        private String resourceId; 
        private Long uploadInstanceId; 
        private String uploadInstanceInstanceId; 

        private Builder() {
        } 

        private Builder(UploadUserCertificateResponseBody model) {
            this.certId = model.certId;
            this.requestId = model.requestId;
            this.resourceId = model.resourceId;
            this.uploadInstanceId = model.uploadInstanceId;
            this.uploadInstanceInstanceId = model.uploadInstanceInstanceId;
        } 

        /**
         * <p>The certificate ID.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        public Builder certId(Long certId) {
            this.certId = certId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>BDB81BA2-E1F5-4D08-A2DD-4BE2BF44C90E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The instance ID of the certificate to be operated on.</p>
         * 
         * <strong>example:</strong>
         * <p>cas-upload-xki1d0</p>
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * <p>The primary key of the upload instance.</p>
         * 
         * <strong>example:</strong>
         * <p>888</p>
         */
        public Builder uploadInstanceId(Long uploadInstanceId) {
            this.uploadInstanceId = uploadInstanceId;
            return this;
        }

        /**
         * <p>The identifier of the upload instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cas-upload-566ecc695fe349829e29</p>
         */
        public Builder uploadInstanceInstanceId(String uploadInstanceInstanceId) {
            this.uploadInstanceInstanceId = uploadInstanceInstanceId;
            return this;
        }

        public UploadUserCertificateResponseBody build() {
            return new UploadUserCertificateResponseBody(this);
        } 

    } 

}
